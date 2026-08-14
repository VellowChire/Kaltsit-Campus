package com.taobao.accs.net;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.DataFrameCb;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.IAuth;
import anet.channel.ISessionListener;
import anet.channel.RequestCb;
import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.SessionInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.bytes.ByteArray;
import anet.channel.entity.ConnType;
import anet.channel.entity.Event;
import anet.channel.entity.EventCb;
import anet.channel.heartbeat.IHeartbeat;
import anet.channel.request.Request;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.StrategyTemplate;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.MonitorItemConstants;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.anythink.core.common.p115b.C4541e;
import com.anythink.core.common.p117d.C4559i;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.asp.APreferencesManager;
import com.taobao.accs.base.AccsConnectStateListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.accs.data.Message;
import com.taobao.accs.dispatch.IntentDispatch;
import com.taobao.accs.init.Launcher_InitAgooLifecycle;
import com.taobao.accs.p1451ut.monitor.AccsForegroundMonitor;
import com.taobao.accs.p1451ut.monitor.ConnectionMonitor;
import com.taobao.accs.p1451ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.p1451ut.monitor.TrafficsMonitor;
import com.taobao.accs.p1451ut.statistics.MonitorStatistic;
import com.taobao.accs.p1451ut.statistics.ReceiveMsgStat;
import com.taobao.accs.utl.ABAdapter;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.ForeBackManager;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.utils.IPCUtils;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class InAppConnection extends BaseConnection implements DataFrameCb {
    private static final int RESEND_CONNECTED_DELAY = 0;
    private static final int RESEND_DELAY = 2000;
    private static final String TAG = "InAppConn_";
    public static long lastPingTimeMill;
    private ScheduledFuture accsHeartBeatFuture;
    private Runnable accsHeartBeatTask;
    private long accsHeartbeatInterval;
    private volatile boolean connected;
    private IHeartbeat heartbeatWrapper;
    private volatile boolean innerConnected;
    private boolean isErrorConnectionCommitted;
    private long lastCheckConnectTimeInMill;
    private boolean mRunning;
    private Set<String> mSessionRegistered;
    private Runnable mTryStartServiceRunable;
    private ISessionListener sessionListener;
    private SmartHeartbeatImpl smartHeartbeat;
    private ScheduledFuture wcTask;
    private static final Map<String, String> retryIdMap = new LinkedHashMap<String, String>() { // from class: com.taobao.accs.net.InAppConnection.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, String> entry) {
            return size() > 200;
        }
    };
    private static EventCb sessionEventCb = new EventCb() { // from class: com.taobao.accs.net.InAppConnection.12
        @Override // anet.channel.entity.EventCb
        public void onEvent(Session session, int i, Event event) {
            if (i == 128) {
                ALog.m78456e(InAppConnection.TAG, "ping succ", new Object[0]);
                long unused = InAppConnection.lastReceiveTimeInMill = SystemClock.elapsedRealtime();
                InAppConnection.lastPingTimeMill = 0L;
            } else if (i == 2048) {
                ALog.m78456e(InAppConnection.TAG, "ping timeout", new Object[0]);
            }
        }
    };
    private static long onForeTimeInMill = 0;
    private static long foreOnlineTotalTimesInMill = 0;
    private static long lastOnlineTimeInMill = 0;
    private static long lastReceiveTimeInMill = 0;

    @Override // com.taobao.accs.net.BaseConnection
    public int getChannelState() {
        return 1;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public MonitorStatistic updateMonitorInfo() {
        return null;
    }

    public InAppConnection(Context context, int i, String str) {
        super(context, i, str);
        this.mRunning = true;
        this.accsHeartbeatInterval = C12930bg.f54279s;
        this.connected = true;
        this.innerConnected = false;
        this.accsHeartBeatTask = new Runnable() { // from class: com.taobao.accs.net.InAppConnection.2
            @Override // java.lang.Runnable
            public void run() {
                ALog.m78454d(InAppConnection.this.getTag(), "sendAccsHeartbeatMessage", new Object[0]);
                try {
                    ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(null, null, new JsonUtility.JsonObjectBuilder().put("dataType", "pingreq").put("timeInterval", Long.valueOf(InAppConnection.this.accsHeartbeatInterval)).build().toString().getBytes(SymbolExpUtil.CHARSET_UTF8), UUID.randomUUID().toString());
                    accsRequest.setTarget("accs-iot");
                    accsRequest.setTargetServiceName("sal");
                    InAppConnection inAppConnection = InAppConnection.this;
                    InAppConnection.this.sendMessage(Message.buildRequest(inAppConnection.mContext, inAppConnection.getHost(null), InAppConnection.this.getTag(), InAppConnection.this.mConfig.getStoreId(), InAppConnection.this.mContext.getPackageName(), Constants.TARGET_SERVICE, accsRequest, true), true);
                } catch (Exception e) {
                    ALog.m78455e(InAppConnection.this.getTag(), "send accs heartbeat message", e, new Object[0]);
                }
            }
        };
        this.sessionListener = new ISessionListener() { // from class: com.taobao.accs.net.InAppConnection.3
            @Override // anet.channel.ISessionListener
            public void onConnectionChanged(Intent intent) {
                if (intent == null) {
                    ALog.m78456e(InAppConnection.this.getTag(), "onConnectionChanged", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "null");
                    return;
                }
                Context context2 = GlobalClientInfo.getContext();
                boolean booleanExtra = intent.getBooleanExtra(Constants.KEY_CONNECT_AVAILABLE, false);
                String stringExtra = intent.getStringExtra("host");
                ALog.m78456e(InAppConnection.this.getTag(), "onConnectionChanged", "currentHost", "https://" + InAppConnection.this.mConfig.getInappHost(), "changeHost", stringExtra, "state", Boolean.valueOf(booleanExtra), "process", IPCUtils.getCurrentProcessName(), "hash", Integer.valueOf(InAppConnection.this.hashCode()));
                if (("https://" + InAppConnection.this.mConfig.getInappHost()).equals(stringExtra)) {
                    InAppConnection inAppConnection = InAppConnection.this;
                    inAppConnection.innerConnected = inAppConnection.connected = booleanExtra;
                    HeartbeatManager.getInstance(context2).set();
                    InAppConnection.this.monitorFakeConn();
                    InAppConnection.this.monitorWrongConn(booleanExtra);
                    onConnectionChangedImpl(context2, booleanExtra, intent);
                }
            }

            private void onConnectionChangedImpl(Context context2, boolean z, Intent intent) {
                boolean z2;
                if (OrangeAdapter.isChannelModeEnable() && UtilityImpl.isMainProcessAlive(InAppConnection.this.mContext) && !AwcnConfig.isSendConnectInfoByService()) {
                    z2 = true;
                    AwcnConfig.setSendConnectInfoByService(true);
                } else {
                    z2 = false;
                }
                innerConnChanged(context2, z);
                String stringExtra = intent.getStringExtra("host");
                int intExtra = intent.getIntExtra("errorCode", -1);
                String stringExtra2 = intent.getStringExtra(Constants.KEY_ERROR_DETAIL);
                boolean booleanExtra = intent.getBooleanExtra(Constants.KEY_TYPE_INAPP, false);
                boolean booleanExtra2 = intent.getBooleanExtra(Constants.KEY_CENTER_HOST, false);
                TaoBaseService.ConnectInfo connectInfo = z ? new TaoBaseService.ConnectInfo(stringExtra, booleanExtra, booleanExtra2) : new TaoBaseService.ConnectInfo(stringExtra, booleanExtra, booleanExtra2, intExtra, stringExtra2);
                connectInfo.connected = z;
                InAppConnection.this.notifyConnectionChanged2Main(context2, z);
                if (ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
                    InAppConnection.this.notifyConnectionChangedListener(connectInfo, z2);
                } else {
                    ALog.m78456e(InAppConnection.this.getTag(), "onConnectionChanged not allow to notify", new Object[0]);
                    SessionCenter.getInstance(InAppConnection.this.mConfig.getAppKey()).unregisterAccsSessionListener(InAppConnection.this.sessionListener);
                }
            }

            private void innerConnChanged(Context context2, boolean z) {
                if (!z) {
                    InAppConnection.foreOnlineTotalTimesInMill += InAppConnection.lastReceiveTimeInMill - InAppConnection.lastOnlineTimeInMill;
                    long unused = InAppConnection.lastReceiveTimeInMill = InAppConnection.lastOnlineTimeInMill = 0L;
                } else {
                    AwcnConfig.setAccsReconnectionDelayPeriod(10000);
                    long unused2 = InAppConnection.lastReceiveTimeInMill = InAppConnection.lastOnlineTimeInMill = SystemClock.elapsedRealtime();
                    Collection<Message> unhandledMessages = InAppConnection.this.mMessageHandler.getUnhandledMessages();
                    List<String> upRetryServiceIds = OrangeAdapter.getUpRetryServiceIds(context2);
                    if (unhandledMessages != null && upRetryServiceIds != null && !upRetryServiceIds.isEmpty()) {
                        for (Message message : unhandledMessages) {
                            if (!message.isAck && !message.isTimeOut()) {
                                String str2 = message.serviceId;
                                if (!TextUtils.isEmpty(str2) && upRetryServiceIds.contains(str2) && !InAppConnection.retryIdMap.containsKey(message.getDataId()) && SystemClock.elapsedRealtime() - message.getSendTime() >= C3774b.f5560a) {
                                    InAppConnection.this.reSend(message, 0);
                                    InAppConnection.retryIdMap.put(message.getDataId(), null);
                                }
                            }
                        }
                    }
                }
                if (z && UtilityImpl.isMainProcess(context2)) {
                    Launcher_InitAgooLifecycle.monitorConnected();
                }
            }
        };
        this.isErrorConnectionCommitted = false;
        this.wcTask = null;
        this.mTryStartServiceRunable = new Runnable() { // from class: com.taobao.accs.net.InAppConnection.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    InAppConnection inAppConnection = InAppConnection.this;
                    if (inAppConnection.mContext == null || TextUtils.isEmpty(inAppConnection.getAppkey())) {
                        return;
                    }
                    ALog.m78457i(InAppConnection.this.getTag(), "mTryStartServiceRunable bindapp", new Object[0]);
                    InAppConnection.this.startChannelService();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        this.mSessionRegistered = Collections.synchronizedSet(new HashSet());
        this.heartbeatWrapper = new IHeartbeat() { // from class: com.taobao.accs.net.InAppConnection.11
            @Override // anet.channel.heartbeat.IHeartbeat
            public void reSchedule() {
            }

            @Override // anet.channel.heartbeat.IHeartbeat
            public void start(Session session) {
                if (InAppConnection.this.smartHeartbeat != null) {
                    InAppConnection.this.smartHeartbeat.start(session);
                }
            }

            @Override // anet.channel.heartbeat.IHeartbeat
            public void stop() {
                if (InAppConnection.this.smartHeartbeat != null) {
                    InAppConnection.this.smartHeartbeat.stop();
                }
            }
        };
        ThreadPoolExecutorFactory.getScheduledExecutor().schedule(this.mTryStartServiceRunable, C4559i.l.f11441c, TimeUnit.MILLISECONDS);
    }

    public InAppConnection(Context context, int i, String str, int i2) {
        super(context, i, str);
        this.mRunning = true;
        this.accsHeartbeatInterval = C12930bg.f54279s;
        this.connected = true;
        this.innerConnected = false;
        this.accsHeartBeatTask = new Runnable() { // from class: com.taobao.accs.net.InAppConnection.2
            @Override // java.lang.Runnable
            public void run() {
                ALog.m78454d(InAppConnection.this.getTag(), "sendAccsHeartbeatMessage", new Object[0]);
                try {
                    ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(null, null, new JsonUtility.JsonObjectBuilder().put("dataType", "pingreq").put("timeInterval", Long.valueOf(InAppConnection.this.accsHeartbeatInterval)).build().toString().getBytes(SymbolExpUtil.CHARSET_UTF8), UUID.randomUUID().toString());
                    accsRequest.setTarget("accs-iot");
                    accsRequest.setTargetServiceName("sal");
                    InAppConnection inAppConnection = InAppConnection.this;
                    InAppConnection.this.sendMessage(Message.buildRequest(inAppConnection.mContext, inAppConnection.getHost(null), InAppConnection.this.getTag(), InAppConnection.this.mConfig.getStoreId(), InAppConnection.this.mContext.getPackageName(), Constants.TARGET_SERVICE, accsRequest, true), true);
                } catch (Exception e) {
                    ALog.m78455e(InAppConnection.this.getTag(), "send accs heartbeat message", e, new Object[0]);
                }
            }
        };
        this.sessionListener = new ISessionListener() { // from class: com.taobao.accs.net.InAppConnection.3
            @Override // anet.channel.ISessionListener
            public void onConnectionChanged(Intent intent) {
                if (intent == null) {
                    ALog.m78456e(InAppConnection.this.getTag(), "onConnectionChanged", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "null");
                    return;
                }
                Context context2 = GlobalClientInfo.getContext();
                boolean booleanExtra = intent.getBooleanExtra(Constants.KEY_CONNECT_AVAILABLE, false);
                String stringExtra = intent.getStringExtra("host");
                ALog.m78456e(InAppConnection.this.getTag(), "onConnectionChanged", "currentHost", "https://" + InAppConnection.this.mConfig.getInappHost(), "changeHost", stringExtra, "state", Boolean.valueOf(booleanExtra), "process", IPCUtils.getCurrentProcessName(), "hash", Integer.valueOf(InAppConnection.this.hashCode()));
                if (("https://" + InAppConnection.this.mConfig.getInappHost()).equals(stringExtra)) {
                    InAppConnection inAppConnection = InAppConnection.this;
                    inAppConnection.innerConnected = inAppConnection.connected = booleanExtra;
                    HeartbeatManager.getInstance(context2).set();
                    InAppConnection.this.monitorFakeConn();
                    InAppConnection.this.monitorWrongConn(booleanExtra);
                    onConnectionChangedImpl(context2, booleanExtra, intent);
                }
            }

            private void onConnectionChangedImpl(Context context2, boolean z, Intent intent) {
                boolean z2;
                if (OrangeAdapter.isChannelModeEnable() && UtilityImpl.isMainProcessAlive(InAppConnection.this.mContext) && !AwcnConfig.isSendConnectInfoByService()) {
                    z2 = true;
                    AwcnConfig.setSendConnectInfoByService(true);
                } else {
                    z2 = false;
                }
                innerConnChanged(context2, z);
                String stringExtra = intent.getStringExtra("host");
                int intExtra = intent.getIntExtra("errorCode", -1);
                String stringExtra2 = intent.getStringExtra(Constants.KEY_ERROR_DETAIL);
                boolean booleanExtra = intent.getBooleanExtra(Constants.KEY_TYPE_INAPP, false);
                boolean booleanExtra2 = intent.getBooleanExtra(Constants.KEY_CENTER_HOST, false);
                TaoBaseService.ConnectInfo connectInfo = z ? new TaoBaseService.ConnectInfo(stringExtra, booleanExtra, booleanExtra2) : new TaoBaseService.ConnectInfo(stringExtra, booleanExtra, booleanExtra2, intExtra, stringExtra2);
                connectInfo.connected = z;
                InAppConnection.this.notifyConnectionChanged2Main(context2, z);
                if (ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
                    InAppConnection.this.notifyConnectionChangedListener(connectInfo, z2);
                } else {
                    ALog.m78456e(InAppConnection.this.getTag(), "onConnectionChanged not allow to notify", new Object[0]);
                    SessionCenter.getInstance(InAppConnection.this.mConfig.getAppKey()).unregisterAccsSessionListener(InAppConnection.this.sessionListener);
                }
            }

            private void innerConnChanged(Context context2, boolean z) {
                if (!z) {
                    InAppConnection.foreOnlineTotalTimesInMill += InAppConnection.lastReceiveTimeInMill - InAppConnection.lastOnlineTimeInMill;
                    long unused = InAppConnection.lastReceiveTimeInMill = InAppConnection.lastOnlineTimeInMill = 0L;
                } else {
                    AwcnConfig.setAccsReconnectionDelayPeriod(10000);
                    long unused2 = InAppConnection.lastReceiveTimeInMill = InAppConnection.lastOnlineTimeInMill = SystemClock.elapsedRealtime();
                    Collection<Message> unhandledMessages = InAppConnection.this.mMessageHandler.getUnhandledMessages();
                    List<String> upRetryServiceIds = OrangeAdapter.getUpRetryServiceIds(context2);
                    if (unhandledMessages != null && upRetryServiceIds != null && !upRetryServiceIds.isEmpty()) {
                        for (Message message : unhandledMessages) {
                            if (!message.isAck && !message.isTimeOut()) {
                                String str2 = message.serviceId;
                                if (!TextUtils.isEmpty(str2) && upRetryServiceIds.contains(str2) && !InAppConnection.retryIdMap.containsKey(message.getDataId()) && SystemClock.elapsedRealtime() - message.getSendTime() >= C3774b.f5560a) {
                                    InAppConnection.this.reSend(message, 0);
                                    InAppConnection.retryIdMap.put(message.getDataId(), null);
                                }
                            }
                        }
                    }
                }
                if (z && UtilityImpl.isMainProcess(context2)) {
                    Launcher_InitAgooLifecycle.monitorConnected();
                }
            }
        };
        this.isErrorConnectionCommitted = false;
        this.wcTask = null;
        this.mTryStartServiceRunable = new Runnable() { // from class: com.taobao.accs.net.InAppConnection.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    InAppConnection inAppConnection = InAppConnection.this;
                    if (inAppConnection.mContext == null || TextUtils.isEmpty(inAppConnection.getAppkey())) {
                        return;
                    }
                    ALog.m78457i(InAppConnection.this.getTag(), "mTryStartServiceRunable bindapp", new Object[0]);
                    InAppConnection.this.startChannelService();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        this.mSessionRegistered = Collections.synchronizedSet(new HashSet());
        this.heartbeatWrapper = new IHeartbeat() { // from class: com.taobao.accs.net.InAppConnection.11
            @Override // anet.channel.heartbeat.IHeartbeat
            public void reSchedule() {
            }

            @Override // anet.channel.heartbeat.IHeartbeat
            public void start(Session session) {
                if (InAppConnection.this.smartHeartbeat != null) {
                    InAppConnection.this.smartHeartbeat.start(session);
                }
            }

            @Override // anet.channel.heartbeat.IHeartbeat
            public void stop() {
                if (InAppConnection.this.smartHeartbeat != null) {
                    InAppConnection.this.smartHeartbeat.stop();
                }
            }
        };
        setForeBackState(i2);
        ThreadPoolExecutorFactory.getScheduledExecutor().schedule(this.mTryStartServiceRunable, C4559i.l.f11441c, TimeUnit.MILLISECONDS);
    }

    @Override // com.taobao.accs.net.BaseConnection
    public synchronized void start() {
        ALog.m78456e(getTag(), "start", new Object[0]);
        if (ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
            this.mRunning = true;
            initAwcn(this.mContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void monitorFakeConn() {
        if (this.connected || BaseConnection.state != 1 || !UtilityImpl.isNetworkConnected(this.mContext) || lastPingTimeMill <= 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - lastPingTimeMill;
        if (jElapsedRealtime < 10000 || jElapsedRealtime > 11000) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(MonitorItemConstants.WS_MONITOR_TITLE_CONN);
        sb.append(ConnectionServiceManager.getInstance().isAllWeather() ? "_aw" : "");
        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_FAKE_CONN, sb.toString(), 0.0d);
        ALog.m78456e(getTag(), "fake connection", "isAllWeather", Boolean.valueOf(ConnectionServiceManager.getInstance().isAllWeather()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046 A[Catch: Exception -> 0x003e, TRY_LEAVE, TryCatch #0 {Exception -> 0x003e, blocks: (B:7:0x0009, B:10:0x0014, B:12:0x001e, B:14:0x0028, B:17:0x0040, B:19:0x0046), top: B:24:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void monitorWrongConn(boolean z) {
        ScheduledFuture scheduledFuture;
        if (this.isErrorConnectionCommitted) {
            return;
        }
        if (!z) {
            try {
                if (ForeBackManager.getManager().getState() == 0) {
                    this.lastCheckConnectTimeInMill = 0L;
                    scheduledFuture = this.wcTask;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(true);
                        this.wcTask = null;
                    }
                } else if (UtilityImpl.isNetworkConnected(GlobalClientInfo.getContext())) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (this.lastCheckConnectTimeInMill == 0) {
                        this.lastCheckConnectTimeInMill = jElapsedRealtime;
                        this.wcTask = ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.net.InAppConnection.4
                            @Override // java.lang.Runnable
                            public void run() {
                                if (!InAppConnection.this.mRunning || InAppConnection.this.isConnected() || InAppConnection.this.lastCheckConnectTimeInMill <= 0 || SystemClock.elapsedRealtime() - InAppConnection.this.lastCheckConnectTimeInMill <= 12000) {
                                    return;
                                }
                                ALog.m78456e(InAppConnection.TAG, "connection error ", new Object[0]);
                                AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_FAKE_CONN, BaseMonitor.ARG_NET_FINE_NO_CONNECT, 0.0d);
                                InAppConnection.this.isErrorConnectionCommitted = true;
                            }
                        }, 10L, TimeUnit.SECONDS);
                    }
                }
            } catch (Exception e) {
                ALog.m78455e(getTag(), "monitorWrongConn error", e, new Object[0]);
            }
        } else {
            this.lastCheckConnectTimeInMill = 0L;
            scheduledFuture = this.wcTask;
            if (scheduledFuture != null) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyConnectionChanged2Main(Context context, boolean z) {
        if (UtilityImpl.isChannelProcess(context) && UtilityImpl.isMainProcessAlive(context)) {
            ALog.m78456e(getTag(), "notifyConnectionChanged2Main", new Object[0]);
            Intent intent = new Intent(Constants.ACTION_CHANNEL_CONNECTION_CHANGED);
            intent.setClassName(context.getPackageName(), AdapterUtilityImpl.msgService);
            intent.putExtra("c", z);
            IntentDispatch.dispatchIntent(context, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyConnectionChangedListener(TaoBaseService.ConnectInfo connectInfo, boolean z) {
        for (AccsConnectStateListener accsConnectStateListener : getAccsConnectStateListenerArrayList()) {
            try {
                if (connectInfo.connected) {
                    accsConnectStateListener.onConnected(connectInfo);
                } else {
                    accsConnectStateListener.onDisconnected(connectInfo);
                }
            } catch (Exception e) {
                ALog.m78455e(getTag(), "onConnectionChanged callback error", e, new Object[0]);
            }
        }
        if (z) {
            ALog.m78454d(TAG, "handBroadCastMsg ACTION_CONNECT_INFO in sessionListener", connectInfo);
            Intent intent = new Intent(Constants.ACTION_CONNECT_INFO);
            intent.setPackage(this.mContext.getPackageName());
            intent.putExtra(Constants.KEY_CONNECT_INFO, connectInfo);
            this.mContext.sendBroadcast(intent);
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void sendMessage(final Message message, boolean z) {
        if (checkCurProcessIsAllowed2SendMessage(message, z)) {
            if (!this.mRunning || message == null) {
                ALog.m78456e(getTag(), "not running or msg null! " + this.mRunning, new Object[0]);
                return;
            }
            start();
            try {
                if (ThreadPoolExecutorFactory.getSendScheduledExecutor().getQueue().size() > 1000) {
                    throw new RejectedExecutionException("accs");
                }
                if (ALog.isPrintLog(ALog.Level.D) || Constants.IMPAAS.equals(message.serviceId)) {
                    ALog.m78456e(getTag(), "sendMessage schedule", "dataId", message.getDataId());
                }
                ScheduledFuture<?> scheduledFutureSchedule = ThreadPoolExecutorFactory.getSendScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.net.InAppConnection.5
                    /* JADX WARN: Removed duplicated region for block: B:66:0x023c  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void run() throws Exception {
                        String str;
                        String string;
                        Session throwsException;
                        if (message.getNetPermanceMonitor() != null) {
                            message.getNetPermanceMonitor().onTakeFromQueue();
                        }
                        int type = message.getType();
                        boolean z2 = false;
                        try {
                            if (ALog.isPrintLog(ALog.Level.D) || Constants.IMPAAS.equals(message.serviceId)) {
                                ALog.m78456e(InAppConnection.this.getTag(), "sendMessage start", "dataId", message.getDataId(), "type", Message.MsgType.name(type));
                            }
                            if (type == 1) {
                                Message message2 = message;
                                if (message2.host == null) {
                                    InAppConnection.this.mMessageHandler.onResult(message2, -5);
                                } else {
                                    SessionCenter sessionCenter = SessionCenter.getInstance(InAppConnection.this.mConfig.getAppKey());
                                    InAppConnection.this.registerSessionInfo(sessionCenter, message.host.getHost(), InAppConnection.this.mConfig.isKeepalive());
                                    try {
                                        throwsException = AccsSessionCenter.getThrowsException(sessionCenter, message.host.toString(), ConnType.TypeLevel.SPDY, OrangeAdapter.getConnectTimeout(InAppConnection.this.mContext));
                                        string = null;
                                    } catch (Exception e) {
                                        ALog.m78455e(InAppConnection.this.getTag(), "get session null", e, new Object[0]);
                                        string = e.toString();
                                        throwsException = null;
                                    }
                                    if (throwsException != null) {
                                        Message message3 = message;
                                        InAppConnection inAppConnection = InAppConnection.this;
                                        byte[] bArrBuild = message3.build(inAppConnection.mContext, inAppConnection.mConnectionType, Boolean.valueOf(BaseConnection.state == 1));
                                        if ("accs".equals(message.serviceId) || Constants.IMPAAS.equals(message.serviceId) || message.isForeBgMessage()) {
                                            String tag = InAppConnection.this.getTag();
                                            Object[] objArr = new Object[10];
                                            objArr[0] = "dataId";
                                            objArr[1] = message.getDataId();
                                            objArr[2] = "command";
                                            Message message4 = message;
                                            objArr[3] = message4.command;
                                            objArr[4] = "host";
                                            objArr[5] = message4.host;
                                            objArr[6] = DinamicConstant.LENGTH_PREFIX;
                                            objArr[7] = Integer.valueOf(bArrBuild == null ? 0 : bArrBuild.length);
                                            objArr[8] = "utdid";
                                            objArr[9] = InAppConnection.this.mUtdid;
                                            ALog.m78456e(tag, "sendMessage", objArr);
                                        }
                                        message.setSendTime(SystemClock.elapsedRealtime());
                                        Objects.requireNonNull(bArrBuild);
                                        if (bArrBuild.length > 49152 && message.command.intValue() != 102) {
                                            InAppConnection.this.mMessageHandler.onResult(message, -4);
                                        } else {
                                            InAppConnection.this.mMessageHandler.onSend(message);
                                            Message message5 = message;
                                            int id = message5.isAck ? -message5.getMsgId().getId() : message5.getMsgId().getId();
                                            if (message.isAck) {
                                                InAppConnection.this.mAckMessage.put(Integer.valueOf(id), message);
                                            }
                                            throwsException.sendCustomFrame(id, bArrBuild, 200);
                                            if (OrangeAdapter.normalChangesEnabled() && message.isForeBgMessage()) {
                                                AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_FORE_BG, message.getTarget(), 0.0d);
                                            }
                                            if (message.getNetPermanceMonitor() != null) {
                                                message.getNetPermanceMonitor().onSendData();
                                                message.getNetPermanceMonitor().setServiceType(IPCUtils.getCurrentProcessName());
                                            }
                                            InAppConnection.this.setTimeOut(message.getDataId(), InAppConnection.this.mConfig.isQuickReconnect(), message.timeout);
                                            InAppConnection.this.mMessageHandler.addTrafficsInfo(new TrafficsMonitor.TrafficInfo(message.serviceId, GlobalAppRuntimeInfo.isAppBackground(), message.host.toString(), bArrBuild.length));
                                        }
                                        z2 = true;
                                    }
                                    str = string;
                                    if (!z2) {
                                        if (message.isTimeOut() || !InAppConnection.this.reSend(message, 2000)) {
                                            InAppConnection.this.mMessageHandler.onResult(message, -11);
                                            String str2 = message.serviceId;
                                            if (str == null) {
                                                str = "conn time out";
                                            }
                                            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.COUNT_SESSION_ERROR, str2, str, String.valueOf(-11));
                                        }
                                        Message message6 = message;
                                        if (message6.retryTimes == 1 && message6.getNetPermanceMonitor() != null) {
                                            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "total_accs", 0.0d);
                                        }
                                    }
                                    ALog.m78456e(InAppConnection.this.getTag(), "sendMessage end", "dataId", message.getDataId(), "status", Boolean.valueOf(z2));
                                }
                            } else {
                                ALog.m78456e(InAppConnection.this.getTag(), "sendMessage skip", "type", Message.MsgType.name(type));
                            }
                            z2 = true;
                            str = null;
                            if (!z2) {
                            }
                            ALog.m78456e(InAppConnection.this.getTag(), "sendMessage end", "dataId", message.getDataId(), "status", Boolean.valueOf(z2));
                        } catch (Throwable th) {
                            try {
                                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, message.serviceId, "", InAppConnection.this.mConnectionType + th.toString());
                                ALog.m78455e(InAppConnection.this.getTag(), "sendMessage", th, new Object[0]);
                            } finally {
                                ALog.m78456e(InAppConnection.this.getTag(), "sendMessage end", "dataId", message.getDataId(), "status", Boolean.TRUE);
                            }
                        }
                    }
                }, message.delyTime, TimeUnit.MILLISECONDS);
                if (message.getType() == 1 && message.cunstomDataId != null) {
                    if (message.isControlFrame() && cancel(message.cunstomDataId)) {
                        this.mMessageHandler.cancelControlMessage(message);
                    }
                    this.mMessageHandler.reqTasks.put(message.cunstomDataId, scheduledFutureSchedule);
                }
                NetPerformanceMonitor netPermanceMonitor = message.getNetPermanceMonitor();
                if (netPermanceMonitor != null) {
                    netPermanceMonitor.setConnType(this.mConnectionType);
                    netPermanceMonitor.onEnterQueueData();
                }
            } catch (RejectedExecutionException unused) {
                this.mMessageHandler.onResult(message, 70008);
                ALog.m78456e(getTag(), "send queue full count:" + ThreadPoolExecutorFactory.getSendScheduledExecutor().getQueue().size(), new Object[0]);
            } catch (Throwable th) {
                this.mMessageHandler.onResult(message, -8);
                ALog.m78455e(getTag(), "send error", th, new Object[0]);
            }
        }
    }

    private boolean checkCurProcessIsAllowed2SendMessage(Message message, boolean z) {
        if (!ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
            if (UtilityImpl.isChannelProcess(this.mContext)) {
                ALog.m78456e(getTag(), "send in main", new Object[0]);
                Intent intent = new Intent(Constants.ACTION_SENDMESSAGE_INMAIN);
                intent.setClassName(this.mContext.getPackageName(), AdapterUtilityImpl.msgService);
                intent.putExtra(C13009t.f54752m, message);
                intent.putExtra("c", z);
                IntentDispatch.dispatchIntent(this.mContext, intent);
                return false;
            }
            if (UtilityImpl.isMainProcess(this.mContext)) {
                ConnectionServiceManager connectionServiceManager = ConnectionServiceManager.getInstance();
                if (!connectionServiceManager.isProxyConnection() && connectionServiceManager.isAllWeather()) {
                    ALog.m78456e(getTag(), "force-proxy conn", new Object[0]);
                    connectionServiceManager.onChannelConnectionChanged(true);
                }
                try {
                    ALog.m78456e(getTag(), "send in channel", new Object[0]);
                    connectionServiceManager.getConnectionWrapper().send(message, z);
                    return false;
                } catch (IPCException unused) {
                    ALog.m78456e(getTag(), "not running or msg null! " + this.mRunning, new Object[0]);
                }
            }
        }
        return true;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void setTimeOut(final String str, final boolean z, long j) {
        ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.net.InAppConnection.6
            @Override // java.lang.Runnable
            public void run() {
                Message unhandledMessage = InAppConnection.this.mMessageHandler.getUnhandledMessage(str);
                if (unhandledMessage != null) {
                    InAppConnection.this.mMessageHandler.onResult(unhandledMessage, -9);
                    InAppConnection.this.onTimeOut(str, z, "receive data time out");
                    ALog.m78456e(InAppConnection.this.getTag(), str + "-> receive data time out!", new Object[0]);
                }
            }
        }, j, TimeUnit.MILLISECONDS);
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void shutdown() {
        ALog.m78456e(getTag(), "shut down", new Object[0]);
        this.mRunning = false;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public boolean isAlive() {
        return this.mRunning;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void notifyNetWorkChange(String str) {
        this.mTimeoutMsgNum = 0;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void ping(boolean z, boolean z2) {
        ThreadPoolExecutorFactory.getSendScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.net.InAppConnection.7
            @Override // java.lang.Runnable
            public void run() {
                if (InAppConnection.this.mAwcnInited) {
                    try {
                        String inappHost = ABAdapter.isFeatureOpened(Constants.C19354AB.KEY_INAPP_PING) ? InAppConnection.this.mConfig.getInappHost() : InAppConnection.this.getHost(null);
                        InAppConnection inAppConnection = InAppConnection.this;
                        inAppConnection.registerSessionInfo(SessionCenter.getInstance(inAppConnection.mConfig.getAppKey()), inappHost, InAppConnection.this.mConfig.isKeepalive());
                        Session session = AccsSessionCenter.get(SessionCenter.getInstance(InAppConnection.this.mConfig.getAppKey()), InAppConnection.this.getHost(null), ConnType.TypeLevel.SPDY, 0L);
                        if (session != null) {
                            ALog.m78456e(InAppConnection.this.getTag(), "try session ping", new Object[0]);
                            int pingTimeout = InAppConnection.this.mConfig.getPingTimeout();
                            if (pingTimeout > 0) {
                                session.ping(true, pingTimeout);
                            } else {
                                session.ping(true);
                            }
                        }
                    } catch (Exception e) {
                        ALog.m78455e(InAppConnection.this.getTag(), "ping error", e, new Object[0]);
                    }
                }
            }
        });
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void close() {
        ALog.m78456e(getTag(), "close", new Object[0]);
        try {
            if (ConnectionServiceManager.getInstance().isEnabled(this.mContext)) {
                SessionCenter.getInstance(this.mConfig.getAppKey()).unregisterAccsSessionListener(this.sessionListener);
            }
        } catch (Exception e) {
            ALog.m78455e(getTag(), "close error", e, new Object[0]);
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void reConnect() {
        try {
            if (isConnected()) {
                Session session = AccsSessionCenter.get(SessionCenter.getInstance(this.mConfig.getAppKey()), getHost(null), 0L);
                ALog.m78456e(getTag(), "reConnecting", "appkey", this.mConfig.getAppKey(), "host", this.mConfig.getInappHost(), "session", session);
                if (session != null) {
                    AwcnConfig.setAccsReconnectionDelayPeriod(0);
                    session.close(true);
                }
            }
        } catch (Exception e) {
            ALog.m78455e(getTag(), "reConnect error", e, new Object[0]);
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void onTimeOut(String str, boolean z, String str2) {
        Session session;
        try {
            Message messageRemoveUnhandledMessage = this.mMessageHandler.removeUnhandledMessage(str);
            if (messageRemoveUnhandledMessage != null && messageRemoveUnhandledMessage.host != null && (session = AccsSessionCenter.get(SessionCenter.getInstance(this.mConfig.getAppKey()), messageRemoveUnhandledMessage.host.toString(), 0L)) != null) {
                if (z) {
                    ALog.m78456e(getTag(), "close session by time out", new Object[0]);
                    session.close(true);
                } else {
                    session.ping(true);
                }
            }
        } catch (Exception e) {
            ALog.m78455e(getTag(), "onTimeOut", e, new Object[0]);
        }
    }

    @Override // anet.channel.DataFrameCb
    public void onDataReceive(final TnetSpdySession tnetSpdySession, final byte[] bArr, final int i, final int i2) {
        SmartHeartbeatImpl smartHeartbeatImpl;
        if (ALog.isPrintLog(ALog.Level.E)) {
            ALog.m78456e(getTag(), "onDataReceive", "type", Integer.valueOf(i2), "dataid", Integer.valueOf(i));
        }
        if (ABAdapter.isFeatureOpened(Constants.C19354AB.KEY_ACCS_HEARTBEAT) && (smartHeartbeatImpl = this.smartHeartbeat) != null) {
            smartHeartbeatImpl.reSchedule();
        }
        lastReceiveTimeInMill = SystemClock.elapsedRealtime();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ThreadPoolExecutorFactory.getScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.net.InAppConnection.8
            @Override // java.lang.Runnable
            public void run() {
                if (i2 == 200) {
                    try {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        ALog.m78456e(InAppConnection.this.getTag(), "onDataScheduled", "dataid", Integer.valueOf(i));
                        InAppConnection.this.mMessageHandler.onMessage(bArr, tnetSpdySession.getHost(), jCurrentTimeMillis);
                        ReceiveMsgStat receiveMsgStat = InAppConnection.this.mMessageHandler.getReceiveMsgStat();
                        if (receiveMsgStat != null) {
                            receiveMsgStat.receiveDate = String.valueOf(jCurrentTimeMillis2);
                            receiveMsgStat.messageType = InAppConnection.this.mConnectionType == 0 ? "service" : "inapp";
                            receiveMsgStat.commitUT();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        ALog.m78455e(InAppConnection.this.getTag(), "onDataReceive ", th, new Object[0]);
                        UTMini.getInstance().commitEvent(66001, "DATA_RECEIVE", UtilityImpl.getStackMsg(th));
                        return;
                    }
                }
                ALog.m78456e(InAppConnection.this.getTag(), "drop frame len:" + bArr.length + " frameType" + i2, new Object[0]);
            }
        });
    }

    @Override // anet.channel.DataFrameCb
    public void onException(final int i, final int i2, final boolean z, String str) {
        ALog.m78456e(getTag(), "errorId:" + i2 + "detail:" + str + " dataId:" + i + " needRetry:" + z, new Object[0]);
        ThreadPoolExecutorFactory.getScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.net.InAppConnection.9
            @Override // java.lang.Runnable
            public void run() {
                Message.C19361Id next;
                Message messageRemoveUnhandledMessage;
                int i3 = i;
                if (i3 > 0) {
                    Message.C19361Id c19361Id = new Message.C19361Id(i3, "");
                    Iterator<Message.C19361Id> it = InAppConnection.this.mMessageHandler.getUnhandledMessageIds().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (next.equals(c19361Id)) {
                                break;
                            }
                        }
                    }
                    if (next != null && (messageRemoveUnhandledMessage = InAppConnection.this.mMessageHandler.removeUnhandledMessage(next.getDataId())) != null) {
                        if (z) {
                            if (!InAppConnection.this.reSend(messageRemoveUnhandledMessage, 2000)) {
                                InAppConnection.this.mMessageHandler.onResult(messageRemoveUnhandledMessage, i2);
                            }
                            if (messageRemoveUnhandledMessage.getNetPermanceMonitor() != null) {
                                AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "total_tnet", 0.0d);
                            }
                        } else {
                            InAppConnection.this.mMessageHandler.onResult(messageRemoveUnhandledMessage, i2);
                        }
                    }
                }
                int i4 = i;
                if (i4 >= 0 || !z) {
                    return;
                }
                InAppConnection.this.reSendAck(i4);
            }
        });
    }

    @Override // com.taobao.accs.net.BaseConnection
    public boolean cancel(String str) {
        if (str == null) {
            return false;
        }
        ScheduledFuture<?> scheduledFuture = this.mMessageHandler.reqTasks.get(str);
        boolean zCancel = scheduledFuture != null ? scheduledFuture.cancel(false) : false;
        if (zCancel) {
            ALog.m78456e(getTag(), EventBusEnum.ResultType.RESULT_CANCEL, "customDataId", str);
        }
        return zCancel;
    }

    public void onReceiveAccsHeartbeatResp(JSONObject jSONObject) {
        if (jSONObject == null) {
            ALog.m78456e(getTag(), "onReceiveAccsHeartbeatResp response data is null", new Object[0]);
            return;
        }
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m78457i(getTag(), "onReceiveAccsHeartbeatResp", "data", jSONObject);
        }
        try {
            int i = jSONObject.getInt("timeInterval");
            if (i == -1) {
                ScheduledFuture scheduledFuture = this.accsHeartBeatFuture;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    return;
                }
                return;
            }
            long j = i * 1000;
            if (this.accsHeartbeatInterval != j) {
                if (i == 0) {
                    j = C12930bg.f54279s;
                }
                this.accsHeartbeatInterval = j;
                ScheduledFuture scheduledFuture2 = this.accsHeartBeatFuture;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(true);
                }
                ScheduledThreadPoolExecutor scheduledExecutor = ThreadPoolExecutorFactory.getScheduledExecutor();
                Runnable runnable = this.accsHeartBeatTask;
                long j2 = this.accsHeartbeatInterval;
                this.accsHeartBeatFuture = scheduledExecutor.scheduleAtFixedRate(runnable, j2, j2, TimeUnit.MILLISECONDS);
            }
        } catch (JSONException e) {
            ALog.m78456e(getTag(), "onReceiveAccsHeartbeatResp", C4541e.f11120a, e.getMessage());
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public String getTag() {
        return TAG + this.mConfigTag;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void initAwcn(Context context) {
        boolean z;
        try {
            if (this.mAwcnInited) {
                return;
            }
            super.initAwcn(context);
            if (OrangeAdapter.isChannelModeEnable() && !UtilityImpl.isMainProcessAlive(context)) {
                AwcnConfig.setSendConnectInfoByService(false);
            }
            ALog.m78456e(getTag(), "register accs session listener", new Object[0]);
            SessionCenter.getInstance(this.mConfig.getAppKey()).registerAccsSessionListener(this.sessionListener);
            String inappHost = this.mConfig.getInappHost();
            if (isKeepAlive() && this.mConfig.isKeepalive()) {
                z = true;
            } else {
                ALog.m78454d(getTag(), "initAwcn close keepalive", new Object[0]);
                z = false;
            }
            if ((OrangeAdapter.isChannelModeEnable() && !UtilityImpl.isMainProcess(context)) || ConnectionServiceManager.getInstance().isAllWeather()) {
                ALog.m78456e(getTag(), "AwcnConfig.setAccsSessionCreateForbiddenInBg(false)", new Object[0]);
                AwcnConfig.setAccsSessionCreateForbiddenInBg(false);
            }
            registerSessionInfo(SessionCenter.getInstance(this.mConfig.getAppKey()), inappHost, z);
            this.mAwcnInited = true;
            ALog.m78456e(getTag(), "initAwcn success!", new Object[0]);
        } catch (Throwable th) {
            ALog.m78455e(getTag(), "initAwcn", th, new Object[0]);
        }
    }

    public void registerSessionInfo(SessionCenter sessionCenter, String str, boolean z) {
        if (!ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
            ALog.m78456e(getTag(), "current process is not allowed to connect", new Object[0]);
            return;
        }
        if (this.mSessionRegistered.contains(str)) {
            return;
        }
        if (OrangeAdapter.isChannelModeEnable()) {
            if (this.smartHeartbeat == null) {
                this.smartHeartbeat = new SmartHeartbeatImpl(this, BaseConnection.state);
            }
        } else {
            this.smartHeartbeat = null;
        }
        sessionCenter.registerSessionInfo(SessionInfo.create(str, z, true, (IAuth) new Auth(this, str), ABAdapter.isFeatureOpened(Constants.C19354AB.KEY_ACCS_HEARTBEAT) ? this.heartbeatWrapper : this.smartHeartbeat, (DataFrameCb) this));
        sessionCenter.registerPublicKey(str, this.mConfig.getInappPubKey());
        this.mSessionRegistered.add(str);
        ALog.m78457i(getTag(), "registerSessionInfo", "host", str);
    }

    public void unRegisterSessionInfo() {
        String inappHost = this.mConfig.getInappHost();
        SessionCenter sessionCenter = SessionCenter.getInstance(this.mConfig.getAppKey());
        if (sessionCenter == null) {
            ALog.m78460w(getTag(), "updateConfig not need update", new Object[0]);
            return;
        }
        sessionCenter.unregisterSessionInfo(inappHost);
        ALog.m78460w(getTag(), "updateConfig unregisterSessionInfo", "host", inappHost);
        if (this.mSessionRegistered.contains(inappHost)) {
            this.mSessionRegistered.remove(inappHost);
            ALog.m78460w(getTag(), "updateConfig removeSessionRegistered", "oldHost", inappHost);
        }
    }

    public void updateConfig(AccsClientConfig accsClientConfig) {
        if (accsClientConfig == null) {
            ALog.m78457i(getTag(), "updateConfig null", new Object[0]);
            return;
        }
        if (accsClientConfig.equals(this.mConfig)) {
            ALog.m78460w(getTag(), "updateConfig not any changed", new Object[0]);
            return;
        }
        if (!AdapterUtilityImpl.isTaobao(this.mContext)) {
            boolean zIsRegidEnable = accsClientConfig.isRegidEnable();
            boolean zIsChannelModeEnable = accsClientConfig.isChannelModeEnable();
            ALog.m78456e(TAG, "updateAppConfig", "regidEnable", Boolean.valueOf(zIsRegidEnable), "channelModeEnable", Boolean.valueOf(zIsChannelModeEnable));
            APreferencesManager.getSharedPreferences(this.mContext, Constants.SP_FILE_NAME, 4).edit().putBoolean(Constants.SP_KEY_REG_ID_ENABLE, zIsRegidEnable).putBoolean(Constants.SP_KEY_GLOBAL_CHANNEL_ENABLE, zIsChannelModeEnable).apply();
        }
        if (this.mAwcnInited) {
            try {
                boolean z = true;
                ALog.m78460w(getTag(), "updateConfig", "old", this.mConfig, AtomString.ATOM_new, accsClientConfig);
                String inappHost = accsClientConfig.getInappHost();
                SessionCenter sessionCenter = SessionCenter.getInstance(this.mConfig.getAppKey());
                if (sessionCenter == null) {
                    ALog.m78460w(getTag(), "updateConfig not need update", new Object[0]);
                    return;
                }
                unRegisterSessionInfo();
                this.mConfig = accsClientConfig;
                if (!TextUtils.isEmpty(this.mAppkey) && !this.mAppkey.equals(this.mConfig.getAppKey())) {
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_APPKEY_CHANGED, "", 0.0d);
                }
                this.mAppkey = this.mConfig.getAppKey();
                this.mConfigTag = this.mConfig.getTag();
                String str = "acs";
                if (this.mConfig.getInappPubKey() == 10 || this.mConfig.getInappPubKey() == 11) {
                    str = "open";
                }
                ALog.m78457i(getTag(), "update config register new conn protocol host:", this.mConfig.getInappHost());
                StrategyTemplate.getInstance().registerConnProtocol(this.mConfig.getInappHost(), ConnProtocol.valueOf("http2", "0rtt", str, false));
                if (!isKeepAlive() || !this.mConfig.isKeepalive()) {
                    ALog.m78457i(getTag(), "updateConfig close keepalive", new Object[0]);
                    z = false;
                }
                registerSessionInfo(sessionCenter, inappHost, z);
                return;
            } catch (Throwable th) {
                ALog.m78455e(getTag(), "updateConfig", th, new Object[0]);
                return;
            }
        }
        if (OrangeAdapter.isChannelModeEnable() || UtilityImpl.isMainProcess(this.mContext)) {
            this.mConfig = accsClientConfig;
            initAwcn(this.mContext);
        }
    }

    public static class Auth implements IAuth {
        private String TAG;
        private String authUrl;
        private BaseConnection connection;
        private String host;

        public Auth(BaseConnection baseConnection, String str) {
            this.TAG = baseConnection.getTag();
            this.connection = baseConnection;
            this.host = str;
        }

        @Override // anet.channel.IAuth
        public void auth(final Session session, final IAuth.AuthCallback authCallback) {
            if (OrangeAdapter.isRegIdSwitchEnable(this.connection.mContext) && OrangeAdapter.isRegIdNotExists(this.connection.mContext)) {
                session.request(new Request.Builder().setUrl(this.connection.buildCreateRegIdUrl("https://" + this.host + "/")).build(), new RequestCb() { // from class: com.taobao.accs.net.InAppConnection.Auth.1
                    @Override // anet.channel.RequestCb
                    public void onDataReceive(ByteArray byteArray, boolean z) {
                    }

                    @Override // anet.channel.RequestCb
                    public void onFinish(int i, String str, RequestStatistic requestStatistic) {
                    }

                    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
                    @Override // anet.channel.RequestCb
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void onResponseCode(int i, Map<String, List<String>> map) {
                        String strCreateRegId;
                        ALog.m78456e(Auth.this.TAG, "getRegId resp", "httpStatusCode", Integer.valueOf(i));
                        try {
                            if (i == 200) {
                                try {
                                    Map<String, String> header = UtilityImpl.getHeader(map);
                                    if (OrangeAdapter.isRegIdNotExists(Auth.this.connection.mContext)) {
                                        strCreateRegId = header.get(Constants.KEY_X_REGID);
                                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_REGID_ONLINE, "get regId by online", 0.0d);
                                    } else {
                                        strCreateRegId = null;
                                    }
                                    if (TextUtils.isEmpty(strCreateRegId)) {
                                        strCreateRegId = UtilityImpl.createRegId();
                                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_REGID_NATIVE, "get regId by native", 0.0d);
                                    }
                                    if (!TextUtils.isEmpty(strCreateRegId)) {
                                        synchronized (InAppConnection.class) {
                                            try {
                                                if (OrangeAdapter.isRegIdNotExists(Auth.this.connection.mContext)) {
                                                    OrangeAdapter.saveRegId(Auth.this.connection.mContext, strCreateRegId);
                                                }
                                            } finally {
                                            }
                                        }
                                    }
                                    if (!TextUtils.isEmpty(strCreateRegId) && !OrangeAdapter.isChannelModeEnable() && UtilityImpl.isMainProcess(Auth.this.connection.mContext) && UtilityImpl.isChannelProcessAlive(Auth.this.connection.mContext)) {
                                        try {
                                            ALog.m78456e(Auth.this.TAG, "start channel service for reset regId", new Object[0]);
                                            Intent intent = new Intent(Constants.ACTION_RESET_REG_ID);
                                            intent.putExtra("regId", strCreateRegId);
                                            intent.setClassName(GlobalClientInfo.getContext().getPackageName(), AdapterUtilityImpl.channelService);
                                            IntentDispatch.dispatchIntent(GlobalClientInfo.getContext(), intent);
                                        } catch (Exception e) {
                                            ALog.m78455e(Auth.this.TAG, "reset channel regId error", e, new Object[0]);
                                        }
                                    }
                                } catch (Exception e2) {
                                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_REGID_EXCEPTION, "get regId exception: " + e2.getMessage(), 0.0d);
                                    ALog.m78455e(Auth.this.TAG, "get regId error", e2, new Object[0]);
                                }
                            }
                            Auth.this.startAuthRequest(session, authCallback);
                        } catch (Throwable th) {
                            Auth.this.startAuthRequest(session, authCallback);
                            throw th;
                        }
                    }
                });
                return;
            }
            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_REGID_DISABLE, "regId disable", 0.0d);
            startAuthRequest(session, authCallback);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void startAuthRequest(final Session session, final IAuth.AuthCallback authCallback) {
            if (!ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
                if (session != null) {
                    session.close();
                }
                ALog.m78456e(this.TAG, "current process is not allowed to startAuthRequest", new Object[0]);
                return;
            }
            this.connection.start();
            final ConnectionMonitor connectionMonitor = new ConnectionMonitor();
            connectionMonitor.startAuth();
            this.authUrl = this.connection.buildAuthUrl("https://" + this.host + "/accs/");
            if (OrangeAdapter.isChannelModeEnable()) {
                StringBuilder sb = new StringBuilder();
                String str = this.authUrl;
                sb.append(str.substring(0, str.indexOf("&21=")));
                sb.append("&21=");
                sb.append(BaseConnection.state);
                this.authUrl = sb.toString();
            }
            ALog.m78456e(this.TAG, "auth", "utdid", UtilityImpl.getDeviceId(this.connection.mContext), "hash", Integer.valueOf(hashCode()), MonitorItemConstants.KEY_URL, this.authUrl);
            connectionMonitor.authUrlGenerated();
            final int i = BaseConnection.state;
            final Request requestBuild = new Request.Builder().setUrl(this.authUrl).build();
            session.request(requestBuild, new RequestCb() { // from class: com.taobao.accs.net.InAppConnection.Auth.2
                @Override // anet.channel.RequestCb
                public void onDataReceive(ByteArray byteArray, boolean z) {
                }

                @Override // anet.channel.RequestCb
                public void onResponseCode(int i2, Map<String, List<String>> map) {
                    ALog.m78456e(Auth.this.TAG, "auth", "httpStatusCode", Integer.valueOf(i2));
                    if (i2 == 200) {
                        ConnectionMonitor connectionMonitor2 = connectionMonitor;
                        RequestStatistic requestStatistic = requestBuild.f126rs;
                        connectionMonitor2.authFinish(requestStatistic == null ? 0L : requestStatistic.serverRT);
                        AppMonitor.getInstance().commitStat(connectionMonitor);
                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_FAKE_CONN, "auth", 0.0d);
                        authCallback.onAuthSuccess();
                        if (OrangeAdapter.isChannelModeEnable()) {
                            int i3 = i;
                            int i4 = BaseConnection.state;
                            if (i3 == i4 && i4 == 0 && (Auth.this.connection instanceof InAppConnection)) {
                                ((InAppConnection) Auth.this.connection).setSendBackState(true);
                            }
                        }
                        if (Auth.this.connection instanceof InAppConnection) {
                            ((InAppConnection) Auth.this.connection).startAccsHeartBeat();
                        }
                        session.registerEventcb(2176, InAppConnection.sessionEventCb);
                    } else {
                        authCallback.onAuthFail(i2, "auth fail");
                    }
                    Map<String, String> header = UtilityImpl.getHeader(map);
                    ALog.m78454d(Auth.this.TAG, "auth", ProtocolConst.VAL_POSITION_HEADER, header);
                    String str2 = header.get("x-at");
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    Auth.this.connection.mConnToken = str2;
                }

                @Override // anet.channel.RequestCb
                public void onFinish(int i2, String str2, RequestStatistic requestStatistic) {
                    if (i2 < 0) {
                        ALog.m78456e(Auth.this.TAG, "auth onFinish", "statusCode", Integer.valueOf(i2));
                        authCallback.onAuthFail(i2, "onFinish auth fail");
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startAccsHeartBeat() {
        if (this.mConfig.isAccsHeartbeatEnable()) {
            ALog.m78456e(getTag(), "startAccsHeartBeat", new Object[0]);
            ScheduledFuture scheduledFuture = this.accsHeartBeatFuture;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            ScheduledThreadPoolExecutor scheduledExecutor = ThreadPoolExecutorFactory.getScheduledExecutor();
            Runnable runnable = this.accsHeartBeatTask;
            long j = this.accsHeartbeatInterval;
            this.accsHeartBeatFuture = scheduledExecutor.scheduleAtFixedRate(runnable, j, j, TimeUnit.MILLISECONDS);
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void setForeBackState(int i) {
        String tag = getTag();
        Object[] objArr = new Object[4];
        objArr[0] = "state";
        objArr[1] = Integer.valueOf(i);
        objArr[2] = "smartHeartbeat";
        objArr[3] = Boolean.valueOf(this.smartHeartbeat != null);
        ALog.m78456e(tag, "setForeBackStateInApp", objArr);
        super.setForeBackState(i);
        SmartHeartbeatImpl smartHeartbeatImpl = this.smartHeartbeat;
        if (smartHeartbeatImpl != null) {
            smartHeartbeatImpl.setState(i);
        }
        setSendBackState(i == 0);
        monitorForegroundOnline(i == 1);
    }

    @Override // com.taobao.accs.net.BaseConnection
    public boolean isConnected() {
        ALog.m78456e(TAG, "isConnected", "state", Boolean.valueOf(this.connected));
        return this.connected;
    }

    private void monitorForegroundOnline(boolean z) {
        if (z) {
            onForeTimeInMill = SystemClock.elapsedRealtime();
            long j = this.innerConnected ? onForeTimeInMill : 0L;
            lastOnlineTimeInMill = j;
            lastReceiveTimeInMill = j;
            return;
        }
        if (onForeTimeInMill > 0) {
            foreOnlineTotalTimesInMill += lastReceiveTimeInMill - lastOnlineTimeInMill;
            AccsForegroundMonitor accsForegroundMonitor = new AccsForegroundMonitor();
            accsForegroundMonitor.aliveTime = SystemClock.elapsedRealtime() - onForeTimeInMill;
            accsForegroundMonitor.onlineTime = foreOnlineTotalTimesInMill;
            AppMonitor.getInstance().commitStat(accsForegroundMonitor);
            onForeTimeInMill = 0L;
            foreOnlineTotalTimesInMill = 0L;
            lastOnlineTimeInMill = 0L;
            lastReceiveTimeInMill = 0L;
        }
    }
}
