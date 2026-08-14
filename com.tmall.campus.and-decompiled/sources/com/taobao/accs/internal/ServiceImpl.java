package com.taobao.accs.internal;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import com.ali.user.mobile.rpc.ApiConstants;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.client.AdapterGlobalClientInfo;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.connection.ElectionServiceImpl;
import com.taobao.accs.data.Message;
import com.taobao.accs.data.MsgDistribute;
import com.taobao.accs.net.BaseConnection;
import com.taobao.accs.net.InAppConnection;
import com.taobao.accs.net.SpdyConnection;
import com.taobao.accs.p1451ut.statistics.MonitorStatistic;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.LoadSoFailUtil;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.android.agoo.service.IMessageService;

/* JADX INFO: loaded from: classes6.dex */
public class ServiceImpl extends ElectionServiceImpl {
    private static final String TAG = "ServiceImpl";
    private Service mBaseService;
    private Context mContext;
    private String mLastNetWorkType;
    private final IMessageService.Stub messageServiceBinder;
    private long startTime;

    private void initUt() {
    }

    private final void onPingIpp(Context context) {
    }

    @Override // com.taobao.accs.connection.ElectionServiceImpl, com.taobao.accs.base.IBaseService
    public boolean onUnbind(Intent intent) {
        return false;
    }

    public ServiceImpl(Service service) {
        super(service);
        this.mBaseService = null;
        this.mLastNetWorkType = "unknown";
        this.messageServiceBinder = new IMessageService.Stub() { // from class: com.taobao.accs.internal.ServiceImpl.1
            @Override // org.android.agoo.service.IMessageService
            public boolean ping() throws RemoteException {
                return true;
            }

            @Override // org.android.agoo.service.IMessageService
            public void probe() throws RemoteException {
                ALog.m78454d(ServiceImpl.TAG, "ReceiverImpl probeTaoBao begin......messageServiceBinder [probe]", new Object[0]);
                ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.internal.ServiceImpl.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (ServiceImpl.this.mContext != null && UtilityImpl.getServiceEnabled(ServiceImpl.this.mContext)) {
                                Intent intent = new Intent();
                                intent.setAction("org.agoo.android.intent.action.PING_V4");
                                intent.setClassName(ServiceImpl.this.mContext.getPackageName(), AdapterUtilityImpl.channelService);
                                ServiceImpl.this.mContext.startService(intent);
                                UTMini.getInstance().commitEvent(66001, "probeServiceEnabled", UtilityImpl.getDeviceId(ServiceImpl.this.mContext));
                                ALog.m78454d(ServiceImpl.TAG, "ReceiverImpl probeTaoBao........mContext.startService(intent) [probe][successfully]", new Object[0]);
                            } else {
                                Process.killProcess(Process.myPid());
                            }
                            ALog.m78454d(ServiceImpl.TAG, "ReceiverImpl probeTaoBao........messageServiceBinder [probe][end]", new Object[0]);
                        } catch (Throwable th) {
                            ALog.m78454d(ServiceImpl.TAG, "ReceiverImpl probeTaoBao error........e=" + th, new Object[0]);
                        }
                    }
                });
            }
        };
        this.mBaseService = service;
        this.mContext = service.getApplicationContext();
    }

    @Override // com.taobao.accs.connection.ElectionServiceImpl, com.taobao.accs.base.IBaseService
    public void onCreate() {
        super.onCreate();
        init();
    }

    @Override // com.taobao.accs.connection.ElectionServiceImpl
    public int onHostStartCommand(Intent intent, int i, int i2) {
        String action;
        Bundle extras;
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m78457i(TAG, "onHostStartCommand", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, intent);
        }
        int i3 = 1;
        try {
            if (ALog.isPrintLog(ALog.Level.D) && intent != null && (extras = intent.getExtras()) != null) {
                for (String str : extras.keySet()) {
                    ALog.m78454d(TAG, "onHostStartCommand", "key", str, " value", extras.get(str));
                }
            }
            int soFailTimes = LoadSoFailUtil.getSoFailTimes();
            if (soFailTimes > 3) {
                try {
                    ALog.m78456e(TAG, "onHostStartCommand load SO fail 4 times, don't auto restart", new Object[0]);
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_SOFAIL, UtilityImpl.int2String(soFailTimes), 0.0d);
                    i3 = 2;
                } catch (Throwable th) {
                    th = th;
                    i3 = 2;
                    try {
                        ALog.m78455e(TAG, "onHostStartCommand", th, new Object[0]);
                    } finally {
                        AdapterGlobalClientInfo.mStartServiceTimes.incrementAndGet();
                    }
                }
            }
            action = intent == null ? null : intent.getAction();
        } catch (Throwable th2) {
            th = th2;
        }
        if (TextUtils.isEmpty(action)) {
            tryConnect();
            pingOnAllConns(false, false);
            return i3;
        }
        handleAction(intent, action);
        return i3;
    }

    private void init() {
        ALog.m78454d(TAG, "init start", new Object[0]);
        GlobalClientInfo.getInstance(this.mContext);
        AdapterGlobalClientInfo.mStartServiceTimes.incrementAndGet();
        this.startTime = System.currentTimeMillis();
        this.mLastNetWorkType = UtilityImpl.getNetworkTypeExt(this.mContext);
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m78457i(TAG, "init", "sdkVersion", 221, "procStart", Integer.valueOf(AdapterGlobalClientInfo.mStartServiceTimes.intValue()));
        }
        initUt();
        onPingIpp(this.mContext);
        UTMini.getInstance().commitEvent(66001, "START", UtilityImpl.getProxy(), "PROXY");
        long serviceAliveTime = UtilityImpl.getServiceAliveTime(this.mContext);
        ALog.m78454d(TAG, "getServiceAliveTime", "aliveTime", Long.valueOf(serviceAliveTime));
        if (serviceAliveTime > 20000) {
            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_SERVICE_ALIVE, "", serviceAliveTime / 1000);
        }
        UtilityImpl.setServiceTime(this.mContext, Constants.SP_KEY_SERVICE_START, System.currentTimeMillis());
        UTMini.getInstance().commitEvent(66001, ApiConstants.ResultActionType.NOTIFY, UtilityImpl.isNotificationEnabled(this.mContext));
    }

    private void handleAction(Intent intent, String str) {
        ALog.m78454d(TAG, "handleAction", "action", str);
        try {
            if (!TextUtils.isEmpty(str) && "org.agoo.android.intent.action.PING_V4".equals(str)) {
                String stringExtra = intent.getStringExtra("source");
                ALog.m78457i(TAG, "org.agoo.android.intent.action.PING_V4,start channel by brothers", "serviceStart", Integer.valueOf(AdapterGlobalClientInfo.mStartServiceTimes.intValue()), "source" + stringExtra);
                AppMonitorAdapter.commitCount("accs", "startChannel", stringExtra, 0.0d);
                if (AdapterGlobalClientInfo.isFirstStartProc()) {
                    AppMonitorAdapter.commitCount("accs", "createChannel", stringExtra, 0.0d);
                }
            }
            if (Constants.ACTION_CLOSE_CONNECTION.equals(str)) {
                BaseConnection connection = ElectionServiceImpl.getConnection(this.mContext, intent.getStringExtra(Constants.KEY_CONFIG_TAG), false, -1);
                if (connection instanceof InAppConnection) {
                    ((InAppConnection) connection).unRegisterSessionInfo();
                }
            } else {
                tryConnect();
            }
            if (TextUtils.equals(str, "android.intent.action.PACKAGE_REMOVED")) {
                return;
            }
            if (TextUtils.equals(str, "android.net.conn.CONNECTIVITY_CHANGE")) {
                String networkTypeExt = UtilityImpl.getNetworkTypeExt(this.mContext);
                boolean zIsNetworkConnected = UtilityImpl.isNetworkConnected(this.mContext);
                String str2 = "network change:" + this.mLastNetWorkType + " to " + networkTypeExt;
                ALog.m78457i(TAG, str2, new Object[0]);
                if (zIsNetworkConnected) {
                    this.mLastNetWorkType = networkTypeExt;
                    notifyNetChangeOnAllConns(str2);
                    pingOnAllConns(true, false);
                    UTMini.getInstance().commitEvent(66001, "CONNECTIVITY_CHANGE", networkTypeExt, UtilityImpl.getProxy(), "0");
                }
                if (networkTypeExt.equals("unknown")) {
                    notifyNetChangeOnAllConns(str2);
                    this.mLastNetWorkType = networkTypeExt;
                    return;
                }
                return;
            }
            if (TextUtils.equals(str, "android.intent.action.BOOT_COMPLETED")) {
                pingOnAllConns(true, false);
                return;
            }
            if (TextUtils.equals(str, "android.intent.action.USER_PRESENT")) {
                ALog.m78454d(TAG, "action android.intent.action.USER_PRESENT", new Object[0]);
                pingOnAllConns(true, false);
                return;
            }
            if (str.equals(Constants.ACTION_COMMAND)) {
                handleCommand(intent);
                return;
            }
            if (str.equals(Constants.ACTION_START_FROM_AGOO)) {
                ALog.m78457i(TAG, "ACTION_START_FROM_AGOO", new Object[0]);
                return;
            }
            if (str.equals(Constants.ACTION_RESET_REG_ID)) {
                String stringExtra2 = intent.getStringExtra("regId");
                if (TextUtils.isEmpty(stringExtra2) || stringExtra2.equals(SpdyConnection.channelAuthRegId)) {
                    return;
                }
                ALog.m78456e(TAG, " reset regId", new Object[0]);
                OrangeAdapter.resetRegIdByMain(stringExtra2);
                ElectionServiceImpl.resetAllConnections(this.mContext);
            }
        } catch (Throwable th) {
            ALog.m78455e(TAG, "handleAction", th, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void handleCommand(Intent intent) {
        String str;
        BaseConnection baseConnection;
        boolean z;
        int i;
        int i2;
        Message messageBuildRequest;
        Message.ReqType reqType;
        String str2;
        URL url;
        int i3;
        String str3;
        BaseConnection baseConnection2;
        URL url2;
        int intExtra = intent.getIntExtra("command", -1);
        ALog.m78457i(TAG, "handleCommand", "command", Integer.valueOf(intExtra));
        String stringExtra = intent.getStringExtra("packageName");
        String stringExtra2 = intent.getStringExtra(Constants.KEY_SERVICE_ID);
        String stringExtra3 = intent.getStringExtra(Constants.KEY_USER_ID);
        intent.getStringExtra("appKey");
        String stringExtra4 = intent.getStringExtra(Constants.KEY_CONFIG_TAG);
        intent.getStringExtra("ttid");
        intent.getStringExtra("sid");
        intent.getStringExtra(Constants.KEY_ANTI_BRUSH_COOKIE);
        if (intExtra == 201) {
            sendOnAllConnections(Message.BuildPing(true, 0), true);
            updateMonitorInfoOnAllConns();
        }
        if (intExtra <= 0 || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        BaseConnection connection = ElectionServiceImpl.getConnection(this.mContext, stringExtra4, true, intExtra);
        if (connection == null) {
            ALog.m78456e(TAG, "no connection", Constants.KEY_CONFIG_TAG, stringExtra4, "command", Integer.valueOf(intExtra));
            return;
        }
        connection.start();
        if (intExtra == 100) {
            byte[] byteArrayExtra = intent.getByteArrayExtra("data");
            String stringExtra5 = intent.getStringExtra("dataId");
            String stringExtra6 = intent.getStringExtra("target");
            String stringExtra7 = intent.getStringExtra(Constants.KEY_BUSINESSID);
            String stringExtra8 = intent.getStringExtra(Constants.KEY_EXT_TAG);
            try {
                reqType = (Message.ReqType) intent.getSerializableExtra(Constants.KEY_SEND_TYPE);
            } catch (Exception unused) {
                reqType = null;
            }
            if (byteArrayExtra != null) {
                try {
                    if (!OrangeAdapter.isChannelModeEnable()) {
                        url2 = new URL("https://" + ((SpdyConnection) connection).getChannelHost());
                        str2 = null;
                    } else {
                        str2 = null;
                        try {
                            url2 = new URL(connection.getHost(null));
                        } catch (MalformedURLException e) {
                            e = e;
                            e.printStackTrace();
                            url = str2;
                        }
                    }
                    url = url2;
                } catch (MalformedURLException e2) {
                    e = e2;
                    str2 = null;
                }
                str = TAG;
                i3 = intExtra;
                str3 = str2;
                baseConnection2 = connection;
                Message.ReqType reqType2 = reqType;
                ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(stringExtra3, stringExtra2, byteArrayExtra, stringExtra5, stringExtra6, url, stringExtra7);
                accsRequest.setTag(stringExtra8);
                if (reqType2 == null) {
                    i = 0;
                    messageBuildRequest = Message.buildSendData(baseConnection2.getHost(str3), stringExtra4, baseConnection2.mConfig.getStoreId(), this.mContext, stringExtra, accsRequest, false);
                } else {
                    i = 0;
                    if (reqType2 == Message.ReqType.REQ) {
                        messageBuildRequest = Message.buildRequest(this.mContext, baseConnection2.getHost(str3), stringExtra4, baseConnection2.mConfig.getStoreId(), stringExtra, Constants.TARGET_SERVICE_PRE, accsRequest, false);
                    }
                }
                baseConnection = baseConnection2;
                i2 = i3;
                z = true;
            } else {
                i3 = intExtra;
                str = TAG;
                baseConnection2 = connection;
                i = 0;
                str3 = null;
            }
            messageBuildRequest = str3;
            baseConnection = baseConnection2;
            i2 = i3;
            z = true;
        } else {
            str = TAG;
            baseConnection = connection;
            z = true;
            i = 0;
            i2 = intExtra;
            if (i2 == 106) {
                intent.setAction(Constants.ACTION_RECEIVE);
                intent.putExtra("command", -1);
                MsgDistribute.getInstance().distribute(this.mContext, intent);
                return;
            }
            messageBuildRequest = null;
        }
        if (messageBuildRequest != null) {
            ALog.m78454d(str, "try send message", new Object[i]);
            if (messageBuildRequest.getNetPermanceMonitor() != null) {
                messageBuildRequest.getNetPermanceMonitor().onSend();
            }
            baseConnection.send(messageBuildRequest, z);
            return;
        }
        ALog.m78456e(str, "message is null", new Object[i]);
        baseConnection.onResult(Message.buildParameterError(stringExtra, i2), -2);
    }

    @Override // com.taobao.accs.connection.ElectionServiceImpl, com.taobao.accs.base.IBaseService
    public IBinder onBind(Intent intent) {
        String action = intent.getAction();
        ALog.m78454d(TAG, "accs probeTaoBao begin......action=" + action, new Object[0]);
        if (TextUtils.isEmpty(action) || !TextUtils.equals(action, "org.agoo.android.intent.action.PING_V4")) {
            return null;
        }
        UTMini.getInstance().commitEvent(66001, "probeChannelService", UtilityImpl.getDeviceId(this.mContext), intent.getStringExtra("source"));
        return this.messageServiceBinder;
    }

    @Override // com.taobao.accs.connection.ElectionServiceImpl, com.taobao.accs.base.IBaseService
    public void onDestroy() {
        super.onDestroy();
        ALog.m78456e(TAG, "Service onDestroy", new Object[0]);
        UtilityImpl.setServiceTime(this.mContext, Constants.SP_KEY_SERVICE_END, System.currentTimeMillis());
        this.mBaseService = null;
        this.mContext = null;
        shutdownAllConns();
        Process.killProcess(Process.myPid());
    }

    private void shouldStopSelf(boolean z) {
        ALog.m78456e(TAG, "shouldStopSelf, kill:" + z, new Object[0]);
        Service service = this.mBaseService;
        if (service != null) {
            service.stopSelf();
        }
        if (z) {
            Process.killProcess(Process.myPid());
        }
    }

    private synchronized void tryConnect() {
        ConcurrentHashMap<String, BaseConnection> concurrentHashMap = ElectionServiceImpl.mConnections;
        if (concurrentHashMap != null && concurrentHashMap.size() != 0) {
            for (Map.Entry<String, BaseConnection> entry : ElectionServiceImpl.mConnections.entrySet()) {
                BaseConnection value = entry.getValue();
                if (value == null) {
                    ALog.m78456e(TAG, "tryConnect connection null", "appkey", value.getAppkey());
                    return;
                }
                ALog.m78457i(TAG, "tryConnect", "appkey", value.getAppkey(), Constants.KEY_CONFIG_TAG, entry.getKey());
                if (value.isSecurityOff() && TextUtils.isEmpty(value.mConfig.getAppSecret())) {
                    ALog.m78456e(TAG, "tryConnect secret is null", new Object[0]);
                } else {
                    value.start();
                }
            }
            return;
        }
        ALog.m78460w(TAG, "tryConnect no connections", new Object[0]);
    }

    private void sendOnAllConnections(Message message, boolean z) {
        ConcurrentHashMap<String, BaseConnection> concurrentHashMap = ElectionServiceImpl.mConnections;
        if (concurrentHashMap == null || concurrentHashMap.size() == 0) {
            return;
        }
        Iterator<Map.Entry<String, BaseConnection>> it = ElectionServiceImpl.mConnections.entrySet().iterator();
        while (it.hasNext()) {
            BaseConnection value = it.next().getValue();
            if (value instanceof InAppConnection) {
                value.ping(true, false);
            } else {
                value.send(message, z);
            }
        }
    }

    private void pingOnAllConns(boolean z, boolean z2) {
        ConcurrentHashMap<String, BaseConnection> concurrentHashMap = ElectionServiceImpl.mConnections;
        if (concurrentHashMap == null || concurrentHashMap.size() == 0) {
            return;
        }
        Iterator<Map.Entry<String, BaseConnection>> it = ElectionServiceImpl.mConnections.entrySet().iterator();
        while (it.hasNext()) {
            BaseConnection value = it.next().getValue();
            value.ping(z, z2);
            ALog.m78457i(TAG, "ping connection", "appkey", value.getAppkey());
        }
    }

    private void notifyNetChangeOnAllConns(String str) {
        ConcurrentHashMap<String, BaseConnection> concurrentHashMap = ElectionServiceImpl.mConnections;
        if (concurrentHashMap == null || concurrentHashMap.size() == 0) {
            return;
        }
        Iterator<Map.Entry<String, BaseConnection>> it = ElectionServiceImpl.mConnections.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().notifyNetWorkChange(str);
        }
    }

    private void updateMonitorInfoOnAllConns() {
        ConcurrentHashMap<String, BaseConnection> concurrentHashMap = ElectionServiceImpl.mConnections;
        if (concurrentHashMap == null || concurrentHashMap.size() == 0) {
            return;
        }
        Iterator<Map.Entry<String, BaseConnection>> it = ElectionServiceImpl.mConnections.entrySet().iterator();
        while (it.hasNext()) {
            MonitorStatistic monitorStatisticUpdateMonitorInfo = it.next().getValue().updateMonitorInfo();
            if (monitorStatisticUpdateMonitorInfo != null) {
                monitorStatisticUpdateMonitorInfo.startServiceTime = this.startTime;
                monitorStatisticUpdateMonitorInfo.commitUT();
            }
        }
    }

    private void shutdownAllConns() {
        ConcurrentHashMap<String, BaseConnection> concurrentHashMap = ElectionServiceImpl.mConnections;
        if (concurrentHashMap == null || concurrentHashMap.size() == 0) {
            return;
        }
        Iterator<Map.Entry<String, BaseConnection>> it = ElectionServiceImpl.mConnections.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().shutdown();
        }
    }

    private String getVersion(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "null";
            }
            String str2 = this.mContext.getPackageManager().getPackageInfo(str, 0).versionName;
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m78454d(TAG, "getVersion###版本号为 : " + str2, new Object[0]);
            }
            return str2;
        } catch (Throwable unused) {
            return "null";
        }
    }

    public void startConnect() {
        ALog.m78457i(TAG, "startConnect", new Object[0]);
        try {
            tryConnect();
            pingOnAllConns(false, false);
        } catch (Throwable th) {
            ALog.m78456e(TAG, "tryConnect is error,e=" + th, new Object[0]);
        }
    }

    @Override // com.taobao.accs.connection.ElectionServiceImpl
    public void onVotedHost() {
        startConnect();
    }
}
