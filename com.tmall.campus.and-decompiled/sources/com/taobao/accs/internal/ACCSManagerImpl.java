package com.taobao.accs.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Pair;
import anet.channel.SessionCenter;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.AccsException;
import com.taobao.accs.AccsIPCProvider;
import com.taobao.accs.ErrorCode;
import com.taobao.accs.IACCSManager;
import com.taobao.accs.IAgooAppReceiver;
import com.taobao.accs.IAppReceiver;
import com.taobao.accs.IGlobalClientInfoService;
import com.taobao.accs.ILoginInfo;
import com.taobao.accs.asp.APreferencesManager;
import com.taobao.accs.base.AccsAbstractDataListener;
import com.taobao.accs.base.AccsConnectStateListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.accs.connection.ConnectionWrapper;
import com.taobao.accs.connection.IConnection;
import com.taobao.accs.data.Message;
import com.taobao.accs.data.MessageV2;
import com.taobao.accs.data.MsgDistribute;
import com.taobao.accs.dispatch.IntentDispatch;
import com.taobao.accs.net.AccsSessionCenter;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.ForeBackManager;
import com.taobao.accs.utl.NoTraceTriggerHelper;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.accs.utl.Utils;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.aranger.ARanger;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.ProcessStateListener;
import com.taobao.mass.MassClient;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class ACCSManagerImpl implements IACCSManager {
    private static String TAG = "ACCSMgrImpl_";
    private IConnection connectionService;
    private String mConfigTag;
    private int baseDataId = 0;
    private Random random = new Random();
    private ProcessStateListener processStateListener = new ProcessStateListener() { // from class: com.taobao.accs.internal.ACCSManagerImpl.1
        @Override // com.taobao.aranger.intf.ProcessStateListener
        public void onProcessStart(String str) {
        }

        @Override // com.taobao.aranger.intf.ProcessStateListener
        public void onProcessStop(String str) {
            ALog.m78456e(ACCSManagerImpl.TAG, "onProcessStop: " + str, new Object[0]);
            try {
                IGlobalClientInfoService iGlobalClientInfoService = (IGlobalClientInfoService) ARanger.createSingleton(new ComponentName(ARanger.getContext(), (Class<?>) AccsIPCProvider.class), IGlobalClientInfoService.class, new Pair(Context.class, ARanger.getContext()));
                IAgooAppReceiver iAgooAppReceiver = GlobalClientInfo.mAgooAppReceiver;
                if (iAgooAppReceiver != null) {
                    iGlobalClientInfoService.setRemoteAgooAppReceiver(iAgooAppReceiver);
                }
                if (GlobalClientInfo.getInstance(ARanger.getContext()).getAppReceiver() != null) {
                    for (Map.Entry<String, IAppReceiver> entry : GlobalClientInfo.getInstance(ARanger.getContext()).getAppReceiver().entrySet()) {
                        iGlobalClientInfoService.setRemoteAppReceiver(entry.getKey(), entry.getValue());
                    }
                }
                GlobalClientInfo.getInstance(ARanger.getContext()).recoverListener(ACCSManagerImpl.this.mConfigTag);
            } catch (Exception e) {
                ALog.m78455e(ACCSManagerImpl.TAG, "on receive action error, Error:", e, new Object[0]);
            }
            try {
                ACCSManagerImpl.this.connectionService = (IConnection) ARanger.create(new ComponentName(ARanger.getContext(), (Class<?>) AccsIPCProvider.class), IConnection.class, new Pair(AccsClientConfig.class, AccsClientConfig.getConfigByTag(ACCSManagerImpl.this.mConfigTag)), new Pair(Integer.class, Integer.valueOf(ForeBackManager.getManager().getState())));
            } catch (IPCException unused) {
                OrangeAdapter.resetChannelModeEnable();
                ACCSManagerImpl aCCSManagerImpl = ACCSManagerImpl.this;
                aCCSManagerImpl.connectionService = new ConnectionWrapper(aCCSManagerImpl.mConfigTag);
            }
            try {
                ACCSManagerImpl.this.connectionService.start();
                ACCSManagerImpl.this.connectionService.setForeBackState(ForeBackManager.getManager().getState());
            } catch (IPCException e2) {
                ALog.m78455e(ACCSManagerImpl.TAG, "start connect error:", e2, new Object[0]);
            }
        }
    };
    private ForeBackManager.ForeBackStateListener forebackStateReceiver = new ForeBackManager.ForeBackStateListener() { // from class: com.taobao.accs.internal.ACCSManagerImpl.2
        private String host;

        @Override // com.taobao.accs.utl.ForeBackManager.ForeBackStateListener
        public void onForeState(Context context) {
            boolean z;
            try {
                ALog.m78456e(ACCSManagerImpl.TAG, "onForeState", new Object[0]);
                AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(ACCSManagerImpl.this.mConfigTag);
                if (OrangeAdapter.isChannelModeEnable()) {
                    ACCSManagerImpl aCCSManagerImpl = ACCSManagerImpl.this;
                    aCCSManagerImpl.schedulePing(aCCSManagerImpl.getConnection());
                    if (ACCSManagerImpl.this.getConnection().getSendBackState()) {
                        ALog.m78456e(ACCSManagerImpl.TAG, "send foreground state frame", new Object[0]);
                        ACCSManagerImpl.this.getConnection().sendMessage(Message.buildForeground(ACCSManagerImpl.this.getConnection().getHost(null)));
                        if (!MassClient.getInstance().getTopicsByService("powermsg").isEmpty()) {
                            ALog.m78456e(ACCSManagerImpl.TAG, "send mass foreground state frame", new Object[0]);
                            ACCSManagerImpl.this.getConnection().sendMessage(Message.buildMassMessage(ACCSManagerImpl.this.getConnection().getAppkey(), "front", "powermsg", ACCSManagerImpl.this.getConnection().getHost(null), ACCSManagerImpl.this.mConfigTag, context));
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                    ACCSManagerImpl.this.getConnection().setForeBackState(1);
                } else {
                    z = false;
                }
                if (configByTag.isForePingEnable() && !z) {
                    ACCSManagerImpl aCCSManagerImpl2 = ACCSManagerImpl.this;
                    aCCSManagerImpl2.schedulePing(aCCSManagerImpl2.getConnection());
                }
                ConnectionServiceManager.getInstance().onForeground();
            } catch (Exception e) {
                ALog.m78455e(ACCSManagerImpl.TAG, "onForeState error, Error:", e, new Object[0]);
            }
        }

        @Override // com.taobao.accs.utl.ForeBackManager.ForeBackStateListener
        public void onBackState(Context context) {
            ALog.m78456e(ACCSManagerImpl.TAG, "onBackState", new Object[0]);
            try {
                if (OrangeAdapter.isChannelModeEnable()) {
                    if (!OrangeAdapter.normalChangesEnabled()) {
                        this.host = ACCSManagerImpl.this.getConnection().getHost(null);
                    } else if (TextUtils.isEmpty(this.host) || ACCSManagerImpl.this.inappHostMayUpdate) {
                        this.host = ACCSManagerImpl.this.getConnection().getHost(null);
                        ACCSManagerImpl.this.inappHostMayUpdate = false;
                    }
                    ACCSManagerImpl.this.getConnection().sendMessage(Message.buildBackground(this.host));
                    ACCSManagerImpl.this.getConnection().setForeBackState(0);
                    if (!MassClient.getInstance().getTopicsByService("powermsg").isEmpty()) {
                        ALog.m78457i(ACCSManagerImpl.TAG, "send mass background state frame", new Object[0]);
                        ACCSManagerImpl.this.getConnection().sendMessage(Message.buildMassMessage(ACCSManagerImpl.this.getConnection().getAppkey(), C3793d.f5690u, "powermsg", ACCSManagerImpl.this.getConnection().getHost(null), ACCSManagerImpl.this.mConfigTag, context));
                    }
                }
                ConnectionServiceManager.getInstance().onBackground();
            } catch (Exception e) {
                ALog.m78455e(ACCSManagerImpl.TAG, "onBackState error, Error:", e, new Object[0]);
            }
        }
    };
    private volatile boolean inappHostMayUpdate = false;

    @Override // com.taobao.accs.IACCSManager
    public String getUserUnit() {
        return null;
    }

    public ACCSManagerImpl(Context context, String str) {
        int i = 0;
        GlobalClientInfo.mContext = context.getApplicationContext();
        this.mConfigTag = str;
        AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str);
        if (configByTag == null) {
            try {
                configByTag = new AccsClientConfig.Builder().setAppKey(ACCSManager.getDefaultAppkey(context)).setTag(str).build();
            } catch (AccsException e) {
                ALog.m78455e(TAG, "ACCSManagerImpl build config", e, new Object[0]);
            }
        }
        if (ConnectionServiceManager.getInstance().isEnabled(GlobalClientInfo.mContext)) {
            ConnectionServiceManager.getInstance().init(str, configByTag);
        } else if (OrangeAdapter.isChannelModeEnable()) {
            try {
                ComponentName componentName = new ComponentName(context, (Class<?>) AccsIPCProvider.class);
                Pair[] pairArr = new Pair[2];
                pairArr[0] = new Pair(AccsClientConfig.class, configByTag);
                if (ForeBackManager.getManager().getState() == 1 && UtilityImpl.isForeground(context)) {
                    i = 1;
                }
                pairArr[1] = new Pair(Integer.class, Integer.valueOf(i));
                this.connectionService = (IConnection) ARanger.create(componentName, IConnection.class, pairArr);
                if (Utils.isMainProcess(context)) {
                    ARanger.registerProcessStateListener(this.processStateListener);
                }
            } catch (IPCException unused) {
                OrangeAdapter.resetChannelModeEnable();
                this.connectionService = new ConnectionWrapper(str);
            }
        } else {
            this.connectionService = new ConnectionWrapper(str);
        }
        if (Utils.isMainProcess(context)) {
            ForeBackManager.getManager().registerForeBackStateListener(this.forebackStateReceiver);
        }
        TAG += this.mConfigTag;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IConnection getConnection() {
        if (ConnectionServiceManager.getInstance().isEnabled(GlobalClientInfo.mContext)) {
            return ConnectionServiceManager.getInstance().getConnectionWrapper();
        }
        return this.connectionService;
    }

    @Override // com.taobao.accs.IACCSManager
    public void bindApp(Context context, String str, String str2, IAppReceiver iAppReceiver) {
        bindApp(context, str, "accs", str2, iAppReceiver);
    }

    @Override // com.taobao.accs.IACCSManager
    public void bindApp(Context context, String str, String str2, String str3, IAppReceiver iAppReceiver) {
        Message messageBuildBindApp;
        if (context == null) {
            return;
        }
        ALog.m78457i(TAG, "bindApp", "appKey", str);
        Message messageBuildParameterError = Message.buildParameterError(context.getPackageName(), 1);
        if (UtilityImpl.getFocusDisableStatus(context)) {
            ALog.m78456e(TAG, "accs disabled, try enable", new Object[0]);
            UtilityImpl.focusEnableService(context);
        }
        if (TextUtils.isEmpty(str)) {
            try {
                getConnection().onResult(messageBuildParameterError, -14);
                return;
            } catch (IPCException e) {
                ALog.m78455e(TAG, "bindApp onResult exception", e, new Object[0]);
                return;
            }
        }
        try {
            getConnection().setTTid(str3);
            getConnection().setAppkey(str);
        } catch (IPCException e2) {
            ALog.m78455e(TAG, "bindApp setTTid/setAppkey exception", e2, new Object[0]);
        }
        UtilityImpl.saveAppKey(context, str);
        if (iAppReceiver != null) {
            GlobalClientInfo.getInstance(context).setAppReceiver(this.mConfigTag, iAppReceiver);
        }
        UtilityImpl.enableService(context);
        Intent intent = getIntent(context, 1);
        if (intent == null) {
            return;
        }
        try {
            String str4 = GlobalClientInfo.getInstance(context).getPackageInfo().versionName;
            boolean z = UtilityImpl.appVersionChanged(context) || UtilityImpl.utdidChanged(Constants.SP_FILE_NAME, context) || UtilityImpl.notificationStateChanged(Constants.SP_FILE_NAME, context);
            if (z) {
                ALog.m78454d(TAG, "bindApp", "need force bind");
                intent.putExtra(Constants.KEY_FOUCE_BIND, true);
            }
            intent.putExtra("appKey", str);
            intent.putExtra("ttid", str3);
            intent.putExtra("appVersion", str4);
            if (TextUtils.isEmpty(str2)) {
                str2 = getConnection().getAppSecret();
            }
            intent.putExtra("app_sercet", str2);
            if (UtilityImpl.isMainProcess(context)) {
                if (OrangeAdapter.isRegIdSwitchEnable(context)) {
                    messageBuildBindApp = MessageV2.buildBindApp(getConnection().getHost(null), this.mConfigTag, context, intent);
                } else {
                    messageBuildBindApp = Message.buildBindApp(getConnection().getHost(null), this.mConfigTag, context, intent);
                }
                if (messageBuildBindApp != null && messageBuildBindApp.getNetPermanceMonitor() != null) {
                    messageBuildBindApp.getNetPermanceMonitor().setDataId(messageBuildBindApp.dataId);
                    messageBuildBindApp.getNetPermanceMonitor().setHost(messageBuildBindApp.host.toString());
                }
                sendControlMessage(context, messageBuildBindApp, 1, z);
            } else {
                ALog.m78460w(TAG, "bindApp only allow in main process", new Object[0]);
            }
            getConnection().startChannelService();
            try {
                if (OrangeAdapter.mOrangeValid) {
                    OrangeAdapter.registerListener(new String[]{"accs"}, new OrangeAdapter.OrangeListener());
                    OrangeAdapter.checkAccsEnabled();
                    return;
                }
                return;
            } catch (Throwable unused) {
                ALog.m78460w(TAG, "no orange sdk", new Object[0]);
                return;
            }
        } catch (Throwable th) {
            ALog.m78455e(TAG, "bindApp exception", th, new Object[0]);
        }
        ALog.m78455e(TAG, "bindApp exception", th, new Object[0]);
    }

    private void sendControlMessage(Context context, Message message, int i, boolean z) {
        boolean z2;
        try {
            getConnection().start();
        } catch (IPCException e) {
            ALog.m78455e(TAG, "sendControlMessage start exception", e, new Object[0]);
        }
        if (message == null) {
            ALog.m78456e(TAG, "message is null", new Object[0]);
            try {
                getConnection().onResult(Message.buildParameterError(context.getPackageName(), i), -2);
                return;
            } catch (IPCException e2) {
                ALog.m78455e(TAG, "sendControlMessage onResult exception", e2, new Object[0]);
                return;
            }
        }
        if (i == 1) {
            String packageName = message.getPackageName();
            try {
                if (getConnection().isAppBinded(packageName) && !z) {
                    ALog.m78457i(TAG, "isAppBinded", "package", packageName);
                    getConnection().onResult(message, 200);
                    try {
                        NoTraceTriggerHelper.trigger(context, null, 1);
                        return;
                    } catch (IPCException e3) {
                        e = e3;
                        z2 = false;
                        ALog.m78455e(TAG, "sendControlMessage isAppBinded exception", e, new Object[0]);
                        if (!z2) {
                            return;
                        }
                        ALog.m78457i(TAG, "sendControlMessage", "command", Integer.valueOf(i));
                        getConnection().send(message, true);
                    }
                }
            } catch (IPCException e4) {
                e = e4;
                z2 = true;
            }
        } else if (i == 2) {
            try {
                if (getConnection().isAppUnbinded(message.getPackageName())) {
                    ALog.m78457i(TAG, message.getPackageName() + " isAppUnbinded", new Object[0]);
                    getConnection().onResult(message, 200);
                    return;
                }
            } catch (IPCException e5) {
                ALog.m78455e(TAG, "sendControlMessage isAppUnbinded exception", e5, new Object[0]);
            }
        } else if (i == 3) {
            try {
                if (getConnection().isUserBinded(message.getPackageName(), message.userinfo) && !z) {
                    ALog.m78457i(TAG, message.getPackageName() + "/" + message.userinfo + " isUserBinded", "isForceBind", Boolean.valueOf(z));
                    getConnection().onResult(message, 200);
                    return;
                }
            } catch (IPCException e6) {
                ALog.m78455e(TAG, "sendControlMessage isUserBinded exception", e6, new Object[0]);
            }
        }
        ALog.m78457i(TAG, "sendControlMessage", "command", Integer.valueOf(i));
        try {
            getConnection().send(message, true);
        } catch (IPCException e7) {
            ALog.m78455e(TAG, "sendControlMessage send exception", e7, new Object[0]);
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void unbindApp(Context context) {
        ALog.m78456e(TAG, "unbindApp" + UtilityImpl.getStackMsg(new Exception()), new Object[0]);
        if (UtilityImpl.getFocusDisableStatus(context)) {
            return;
        }
        Intent intent = getIntent(context, 2);
        if (intent == null) {
            sendAppNotBind(context, 2, null, null);
        } else if (UtilityImpl.isMainProcess(context)) {
            try {
                sendControlMessage(context, Message.buildUnbindApp(getConnection().getHost(null), intent), 2, false);
            } catch (IPCException e) {
                ALog.m78455e(TAG, "unbindApp getHost exception", e, new Object[0]);
            }
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void bindUser(Context context, String str) {
        bindUser(context, str, false);
    }

    @Override // com.taobao.accs.IACCSManager
    public void bindUser(Context context, String str, boolean z) {
        try {
            ALog.m78457i(TAG, "bindUser", "userId", str);
            if (UtilityImpl.getFocusDisableStatus(context)) {
                ALog.m78456e(TAG, "accs disabled", new Object[0]);
                return;
            }
            Intent intent = getIntent(context, 3);
            if (intent == null) {
                ALog.m78456e(TAG, "intent null", new Object[0]);
                sendAppNotBind(context, 3, null, null);
                return;
            }
            String appkey = getConnection().getAppkey();
            if (TextUtils.isEmpty(appkey)) {
                ALog.m78456e(TAG, "appKey null", new Object[0]);
                return;
            }
            if (UtilityImpl.appVersionChanged(context) || z) {
                ALog.m78457i(TAG, "force bind User", new Object[0]);
                intent.putExtra(Constants.KEY_FOUCE_BIND, true);
                z = true;
            }
            intent.putExtra("appKey", appkey);
            intent.putExtra(Constants.KEY_USER_ID, str);
            if (UtilityImpl.isMainProcess(context)) {
                Message messageBuildBindUser = Message.buildBindUser(getConnection().getHost(null), this.mConfigTag, intent);
                if (messageBuildBindUser != null && messageBuildBindUser.getNetPermanceMonitor() != null) {
                    messageBuildBindUser.getNetPermanceMonitor().setDataId(messageBuildBindUser.dataId);
                    messageBuildBindUser.getNetPermanceMonitor().setHost(messageBuildBindUser.host.toString());
                }
                sendControlMessage(context, messageBuildBindUser, 3, z);
            }
            getConnection().startChannelService();
        } catch (Throwable th) {
            ALog.m78455e(TAG, "bindUser", th, new Object[0]);
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void unbindUser(Context context) {
        if (UtilityImpl.getFocusDisableStatus(context) || UtilityImpl.getFocusDisableStatus(context)) {
            return;
        }
        Intent intent = getIntent(context, 4);
        if (intent == null) {
            sendAppNotBind(context, 4, null, null);
            return;
        }
        try {
            String appkey = getConnection().getAppkey();
            if (TextUtils.isEmpty(appkey)) {
                return;
            } else {
                intent.putExtra("appKey", appkey);
            }
        } catch (IPCException e) {
            ALog.m78455e(TAG, "unbindUser getAppkey exception", e, new Object[0]);
        }
        if (UtilityImpl.isMainProcess(context)) {
            try {
                sendControlMessage(context, Message.buildUnbindUser(getConnection().getHost(null), this.mConfigTag, intent), 4, false);
            } catch (IPCException e2) {
                ALog.m78455e(TAG, "unbindUser getHost exception", e2, new Object[0]);
            }
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void bindService(Context context, String str) {
        if (UtilityImpl.getFocusDisableStatus(context) || UtilityImpl.getFocusDisableStatus(context)) {
            return;
        }
        Intent intent = getIntent(context, 5);
        if (intent == null) {
            sendAppNotBind(context, 5, str, null);
            return;
        }
        try {
            String appkey = getConnection().getAppkey();
            if (TextUtils.isEmpty(appkey)) {
                return;
            } else {
                intent.putExtra("appKey", appkey);
            }
        } catch (IPCException e) {
            ALog.m78455e(TAG, "bindService getAppkey exception", e, new Object[0]);
        }
        intent.putExtra(Constants.KEY_SERVICE_ID, str);
        if (UtilityImpl.isMainProcess(context)) {
            try {
                Message messageBuildBindService = Message.buildBindService(getConnection().getHost(null), this.mConfigTag, intent);
                if (messageBuildBindService != null && messageBuildBindService.getNetPermanceMonitor() != null) {
                    messageBuildBindService.getNetPermanceMonitor().setDataId(messageBuildBindService.dataId);
                    messageBuildBindService.getNetPermanceMonitor().setHost(messageBuildBindService.host.toString());
                }
                sendControlMessage(context, messageBuildBindService, 5, false);
            } catch (IPCException e2) {
                ALog.m78455e(TAG, "bindService getHost exception", e2, new Object[0]);
            }
        }
        try {
            getConnection().startChannelService();
        } catch (IPCException e3) {
            ALog.m78455e(TAG, "bindService startChannelService exception", e3, new Object[0]);
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void unbindService(Context context, String str) {
        if (UtilityImpl.getFocusDisableStatus(context)) {
            return;
        }
        Intent intent = getIntent(context, 6);
        if (intent == null) {
            sendAppNotBind(context, 6, str, null);
            return;
        }
        try {
            String appkey = getConnection().getAppkey();
            if (TextUtils.isEmpty(appkey)) {
                return;
            } else {
                intent.putExtra("appKey", appkey);
            }
        } catch (IPCException e) {
            ALog.m78455e(TAG, "unbindService getAppkey exception", e, new Object[0]);
        }
        intent.putExtra(Constants.KEY_SERVICE_ID, str);
        if (UtilityImpl.isMainProcess(context)) {
            try {
                sendControlMessage(context, Message.buildUnbindService(getConnection().getHost(null), this.mConfigTag, intent), 6, false);
            } catch (IPCException e2) {
                ALog.m78455e(TAG, "unbindService getHost exception", e2, new Object[0]);
            }
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendData(Context context, String str, String str2, byte[] bArr, String str3) {
        return sendData(context, str, str2, bArr, str3, null);
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendData(Context context, String str, String str2, byte[] bArr, String str3, String str4) {
        return sendData(context, str, str2, bArr, str3, str4, null);
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendData(Context context, String str, String str2, byte[] bArr, String str3, String str4, URL url) {
        return sendData(context, new ACCSManager.AccsRequest(str, str2, bArr, str3, str4, url, null));
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendData(Context context, ACCSManager.AccsRequest accsRequest) {
        boolean focusDisableStatus;
        try {
            focusDisableStatus = UtilityImpl.getFocusDisableStatus(context);
        } catch (Throwable th) {
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "data " + th.toString());
            ALog.m78455e(TAG, "sendData", th, "dataid", accsRequest.dataId);
        }
        if (!UtilityImpl.isMainProcess(context)) {
            ALog.m78456e(TAG, "sendData not in mainprocess", new Object[0]);
            return null;
        }
        if (!focusDisableStatus && accsRequest != null) {
            if (TextUtils.isEmpty(getConnection().getAppkey())) {
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "data appkey null");
                ALog.m78456e(TAG, "sendData appkey null", new Object[0]);
                return null;
            }
            getConnection().start();
            Message messageBuildSendData = Message.buildSendData(getConnection().getHost(null), this.mConfigTag, getConnection().getStoreId(), context, context.getPackageName(), accsRequest);
            if (messageBuildSendData != null && messageBuildSendData.getNetPermanceMonitor() != null) {
                messageBuildSendData.getNetPermanceMonitor().onSend();
            }
            if (ALog.isPrintLog(ALog.Level.D) || Constants.IMPAAS.equals(messageBuildSendData.serviceId)) {
                ALog.m78456e(TAG, "sendMessage", "dataId", messageBuildSendData.getDataId());
            }
            getConnection().send(messageBuildSendData, true);
            return accsRequest.dataId;
        }
        if (focusDisableStatus) {
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "accs disable");
        } else {
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "", "1", "data null");
        }
        ALog.m78456e(TAG, "sendData dataInfo null or disable:" + focusDisableStatus, new Object[0]);
        return null;
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendRequest(Context context, String str, String str2, byte[] bArr, String str3, String str4) {
        return sendRequest(context, str, str2, bArr, str3, str4, null);
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendRequest(Context context, String str, String str2, byte[] bArr, String str3, String str4, URL url) {
        return sendRequest(context, new ACCSManager.AccsRequest(str, str2, bArr, str3, str4, url, null));
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendRequest(Context context, ACCSManager.AccsRequest accsRequest, String str, boolean z) {
        try {
        } catch (Throwable th) {
            if (accsRequest != null) {
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "request " + th.toString());
                ALog.m78455e(TAG, "sendRequest", th, "dataId", accsRequest.dataId);
            }
        }
        if (accsRequest == null) {
            ALog.m78456e(TAG, "sendRequest request null", new Object[0]);
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, null, "1", "request null");
            return null;
        }
        if (!UtilityImpl.isMainProcess(context)) {
            ALog.m78456e(TAG, "sendRequest not in mainprocess", new Object[0]);
            return null;
        }
        if (UtilityImpl.getFocusDisableStatus(context)) {
            ALog.m78456e(TAG, "sendRequest disable", new Object[0]);
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "accs disable");
            return null;
        }
        if (TextUtils.isEmpty(getConnection().getAppkey())) {
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "request appkey null");
            ALog.m78456e(TAG, "sendRequest appkey null", new Object[0]);
            return null;
        }
        getConnection().start();
        if (str == null) {
            str = context.getPackageName();
        }
        Message messageBuildRequest = Message.buildRequest(context, getConnection().getHost(null), this.mConfigTag, "", str, Constants.TARGET_SERVICE_PRE, accsRequest, z);
        if (messageBuildRequest != null && messageBuildRequest.getNetPermanceMonitor() != null) {
            messageBuildRequest.getNetPermanceMonitor().onSend();
        }
        getConnection().send(messageBuildRequest, true);
        return accsRequest.dataId;
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendRequest(Context context, ACCSManager.AccsRequest accsRequest) {
        return sendRequest(context, accsRequest, null, true);
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendPushResponse(Context context, ACCSManager.AccsRequest accsRequest, TaoBaseService.ExtraInfo extraInfo) {
        String str;
        String str2;
        boolean z;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (context == null || accsRequest == null) {
            ALog.m78456e(TAG, "sendPushResponse input null", AtomString.ATOM_EXT_context, context, "response", accsRequest, MediationConstant.KEY_EXTRA_INFO, extraInfo);
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "", "1", "sendPushResponse null");
            return null;
        }
        try {
            AppMonitorAdapter.commitAlarmSuccess("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "push response total");
        } catch (Throwable th2) {
            th = th2;
            str = null;
        }
        if (UtilityImpl.getFocusDisableStatus(context)) {
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "sendPushResponse accs disable");
            return null;
        }
        String appkey = getConnection().getAppkey();
        if (TextUtils.isEmpty(appkey)) {
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "sendPushResponse appkey null");
            ALog.m78456e(TAG, "sendPushResponse appkey null", new Object[0]);
            return null;
        }
        TaoBaseService.ExtraInfo extraInfo2 = extraInfo == null ? new TaoBaseService.ExtraInfo() : extraInfo;
        accsRequest.host = null;
        try {
            extraInfo2.fromPackage = context.getPackageName();
            if (extraInfo2.connType == 0 || extraInfo2.fromHost == null) {
                extraInfo2.connType = 0;
                str2 = "sendPushResponse input null";
                ALog.m78460w(TAG, "pushresponse use channel", "host", extraInfo2.fromHost);
                z = false;
            } else {
                str2 = "sendPushResponse input null";
                z = true;
            }
            ALog.m78457i(TAG, "sendPushResponse", "sendbyInapp", Boolean.valueOf(z), "host", extraInfo2.fromHost, "pkg", extraInfo2.fromPackage);
        } catch (Throwable th3) {
            th = th3;
        }
        if (z) {
            try {
                String str3 = TAG;
                Object[] objArr = new Object[2];
                try {
                    objArr[0] = "app";
                    objArr[1] = extraInfo2.fromPackage;
                    ALog.m78457i(str3, "sendPushResponse inapp by", objArr);
                    accsRequest.host = new URL(extraInfo2.fromHost);
                    if (context.getPackageName().equals(extraInfo2.fromPackage) && UtilityImpl.isMainProcess(context)) {
                        sendRequest(context, accsRequest, context.getPackageName(), false);
                        return null;
                    }
                    if (OrangeAdapter.isChannelModeEnable()) {
                        if (ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
                            try {
                                String str4 = TAG;
                                Object[] objArr2 = new Object[2];
                                objArr2[0] = "app";
                                objArr2[1] = extraInfo2.fromPackage;
                                ALog.m78457i(str4, "sendPushResponse inapp in channel", objArr2);
                                Message messageBuildRequest = Message.buildRequest(context, getConnection().getHost(null), this.mConfigTag, "", context.getPackageName(), Constants.TARGET_SERVICE_PRE, accsRequest, false);
                                if (messageBuildRequest != null && messageBuildRequest.getNetPermanceMonitor() != null) {
                                    messageBuildRequest.getNetPermanceMonitor().onSend();
                                }
                                getConnection().send(messageBuildRequest, true);
                                return null;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                    }
                    Intent intent = new Intent(Constants.ACTION_SEND);
                    intent.setClassName(extraInfo2.fromPackage, AdapterUtilityImpl.msgService);
                    intent.putExtra("packageName", context.getPackageName());
                    intent.putExtra(Constants.KEY_SEND_REQDATA, accsRequest);
                    intent.putExtra("appKey", appkey);
                    intent.putExtra(Constants.KEY_CONFIG_TAG, this.mConfigTag);
                    IntentDispatch.dispatchIntent(context, intent);
                    return null;
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
            str = null;
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "push response " + th.toString());
            ALog.m78455e(TAG, "sendPushResponse dataid:" + accsRequest.dataId, th, new Object[0]);
            return str;
        }
        Intent intent2 = getIntent(context, 100);
        if (intent2 == null) {
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "push response intent null");
            sendAppNotBind(context, 100, accsRequest.serviceId, accsRequest.dataId);
            ALog.m78456e(TAG, str2, AtomString.ATOM_EXT_context, context, "response", accsRequest, MediationConstant.KEY_EXTRA_INFO, extraInfo2);
            return null;
        }
        ALog.m78457i(TAG, "sendPushResponse channel by", "app", extraInfo2.fromPackage);
        intent2.setClassName(extraInfo2.fromPackage, AdapterUtilityImpl.channelService);
        intent2.putExtra(Constants.KEY_SEND_TYPE, Message.ReqType.REQ);
        intent2.putExtra("appKey", appkey);
        intent2.putExtra(Constants.KEY_USER_ID, accsRequest.userId);
        intent2.putExtra(Constants.KEY_SERVICE_ID, accsRequest.serviceId);
        intent2.putExtra("data", accsRequest.data);
        intent2.putExtra("dataId", accsRequest.dataId);
        intent2.putExtra(Constants.KEY_CONFIG_TAG, this.mConfigTag);
        if (!TextUtils.isEmpty(accsRequest.businessId)) {
            intent2.putExtra(Constants.KEY_BUSINESSID, accsRequest.businessId);
        }
        if (!TextUtils.isEmpty(accsRequest.tag)) {
            intent2.putExtra(Constants.KEY_EXT_TAG, accsRequest.tag);
        }
        String str5 = accsRequest.target;
        if (str5 != null) {
            intent2.putExtra("target", str5);
        }
        IntentDispatch.dispatchIntent(context, intent2);
        return null;
    }

    @Override // com.taobao.accs.IACCSManager
    public boolean isNetworkReachable(Context context) {
        return UtilityImpl.isNetworkConnected(context);
    }

    private Intent getIntent(Context context, int i) {
        if (i != 1 && UtilityImpl.getFocusDisableStatus(context)) {
            ALog.m78456e(TAG, "getIntent null command:" + i + " accs enabled:" + UtilityImpl.getFocusDisableStatus(context), new Object[0]);
            return null;
        }
        Intent intent = new Intent();
        intent.setAction(Constants.ACTION_COMMAND);
        intent.setClassName(context.getPackageName(), AdapterUtilityImpl.channelService);
        intent.putExtra("packageName", context.getPackageName());
        intent.putExtra("command", i);
        try {
            intent.putExtra("appKey", getConnection().getAppkey());
        } catch (IPCException e) {
            ALog.m78455e(TAG, "getIntent getAppkey exception", e, new Object[0]);
        }
        intent.putExtra(Constants.KEY_CONFIG_TAG, this.mConfigTag);
        return intent;
    }

    @Override // com.taobao.accs.IACCSManager
    public void forceDisableService(Context context) {
        UtilityImpl.focusDisableService(context);
    }

    @Override // com.taobao.accs.IACCSManager
    public boolean isAccsConnected() {
        try {
            if (getConnection() != null) {
                if (getConnection().isConnected()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            if (e instanceof IPCException) {
                ALog.m78455e(TAG, "isAccsConnected isConnected exception", e, new Object[0]);
                if (((IPCException) e).getErrorCode() == 22) {
                    try {
                        IConnection iConnection = (IConnection) ARanger.create(new ComponentName(ARanger.getContext(), (Class<?>) AccsIPCProvider.class), IConnection.class, new Pair(AccsClientConfig.class, AccsClientConfig.getConfigByTag(this.mConfigTag)), new Pair(Integer.class, Integer.valueOf(ForeBackManager.getManager().getState())));
                        this.connectionService = iConnection;
                        iConnection.start();
                    } catch (IPCException unused) {
                        ALog.m78455e(TAG, "create connectionService exception", e, new Object[0]);
                    }
                }
            }
            return true;
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void forceEnableService(Context context) {
        UtilityImpl.focusEnableService(context);
    }

    @Override // com.taobao.accs.IACCSManager
    @Deprecated
    public void setMode(Context context, int i) {
        ACCSClient.setEnvironment(context, i);
    }

    private void sendAppNotBind(Context context, int i, String str, String str2) {
        Intent intent = new Intent(Constants.ACTION_RECEIVE);
        intent.setPackage(context.getPackageName());
        intent.putExtra("command", i);
        intent.putExtra(Constants.KEY_SERVICE_ID, str);
        intent.putExtra("dataId", str2);
        try {
            intent.putExtra("appKey", getConnection().getAppkey());
        } catch (IPCException e) {
            ALog.m78455e(TAG, "sendAppNotBind getAppkey exception", e, new Object[0]);
        }
        intent.putExtra(Constants.KEY_CONFIG_TAG, this.mConfigTag);
        intent.putExtra("errorCode", i == 2 ? 200 : 300);
        MsgDistribute.distribMessage(context, intent);
    }

    @Override // com.taobao.accs.IACCSManager
    public void setProxy(Context context, String str, int i) {
        SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).edit();
        if (!TextUtils.isEmpty(str)) {
            editorEdit.putString(Constants.KEY_PROXY_HOST, str);
        }
        editorEdit.putInt(Constants.KEY_PROXY_PORT, i);
        editorEdit.apply();
    }

    @Override // com.taobao.accs.IACCSManager
    public void startInAppConnection(Context context, String str, String str2, IAppReceiver iAppReceiver) {
        startInAppConnection(context, str, null, str2, iAppReceiver);
    }

    @Override // com.taobao.accs.IACCSManager
    public void startInAppConnection(Context context, String str, String str2, String str3, IAppReceiver iAppReceiver) {
        GlobalClientInfo.getInstance(context).setAppReceiver(this.mConfigTag, iAppReceiver);
        if (!UtilityImpl.isMainProcess(context)) {
            ALog.m78454d(TAG, "inapp only init in main process!", new Object[0]);
            return;
        }
        ALog.m78454d(TAG, "startInAppConnection APPKEY:" + str, new Object[0]);
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (!TextUtils.equals(getConnection().getAppkey(), str)) {
                getConnection().setTTid(str3);
                getConnection().setAppkey(str);
                UtilityImpl.saveAppKey(context, str);
            }
            getConnection().start();
        } catch (IPCException e) {
            ALog.m78455e(TAG, "startInAppConnection exception", e, new Object[0]);
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void setLoginInfo(Context context, ILoginInfo iLoginInfo) {
        GlobalClientInfo.getInstance(context).setLoginInfoImpl(this.mConfigTag, iLoginInfo);
    }

    @Override // com.taobao.accs.IACCSManager
    public void clearLoginInfo(Context context) {
        GlobalClientInfo.getInstance(context).clearLoginInfoImpl();
    }

    @Override // com.taobao.accs.IACCSManager
    public boolean cancel(Context context, String str) {
        try {
            return getConnection().cancel(str);
        } catch (IPCException e) {
            ALog.m78455e(TAG, "cancel exception", e, new Object[0]);
            return true;
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public Map<String, Boolean> getChannelState() throws Exception {
        String host = getConnection().getHost(null);
        HashMap map = new HashMap();
        map.put(host, Boolean.FALSE);
        if (AccsSessionCenter.getThrowsException(SessionCenter.getInstance(getConnection().getAppkey()), host, 60000L) != null) {
            map.put(host, Boolean.TRUE);
        }
        ALog.m78454d(TAG, "getChannelState " + map.toString(), new Object[0]);
        return map;
    }

    @Override // com.taobao.accs.IACCSManager
    public Map<String, Boolean> forceReConnectChannel() throws Exception {
        SessionCenter.getInstance(getConnection().getAppkey()).forceRecreateAccsSession();
        return getChannelState();
    }

    @Override // com.taobao.accs.IACCSManager
    public boolean isChannelError(int i) {
        return ErrorCode.isChannelError(i);
    }

    @Override // com.taobao.accs.IACCSManager
    public void registerSerivce(Context context, String str, String str2) {
        GlobalClientInfo.getInstance(context).registerService(str, str2);
    }

    @Override // com.taobao.accs.IACCSManager
    public void unRegisterSerivce(Context context, String str) {
        GlobalClientInfo.getInstance(context).unRegisterService(str);
    }

    @Override // com.taobao.accs.IACCSManager
    public void registerDataListener(Context context, String str, AccsAbstractDataListener accsAbstractDataListener) {
        GlobalClientInfo.getInstance(context).registerListener(str, accsAbstractDataListener);
    }

    @Override // com.taobao.accs.IACCSManager
    public void unRegisterDataListener(Context context, String str) {
        GlobalClientInfo.getInstance(context).unregisterListener(str);
    }

    @Override // com.taobao.accs.IACCSManager
    public void registerConnectStateListener(AccsConnectStateListener accsConnectStateListener) {
        if (accsConnectStateListener != null) {
            try {
                getConnection().registerConnectStateListener(accsConnectStateListener);
            } catch (IPCException e) {
                ALog.m78455e(TAG, "registerConnectStateListener exception", e, new Object[0]);
            }
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void unRegisterConnectStateListener(AccsConnectStateListener accsConnectStateListener) {
        if (accsConnectStateListener != null) {
            try {
                getConnection().unRegisterConnectStateListener(accsConnectStateListener);
            } catch (IPCException e) {
                ALog.m78455e(TAG, "registerConnectStateListener exception", e, new Object[0]);
            }
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void sendBusinessAck(String str, String str2, String str3, short s, String str4, Map<Integer, String> map) {
        try {
        } catch (IPCException e) {
            e = e;
        }
        try {
            getConnection().send(Message.buildPushAck(getConnection().getHost(null), this.mConfigTag, str, str2, str3, true, s, str4, map), true);
        } catch (IPCException e2) {
            e = e2;
            ALog.m78455e(TAG, "sendBusinessAck exception", e, new Object[0]);
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void updateConfig(AccsClientConfig accsClientConfig) {
        try {
            this.inappHostMayUpdate = true;
            getConnection().updateConfig(accsClientConfig);
        } catch (IPCException e) {
            ALog.m78455e(TAG, "updateConfig exception", e, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void schedulePing(final IConnection iConnection) {
        ThreadPoolExecutorFactory.schedule(new Runnable() { // from class: com.taobao.accs.internal.ACCSManagerImpl.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    IConnection iConnection2 = iConnection;
                    if (iConnection2 != null) {
                        iConnection2.ping(true, false);
                    }
                } catch (IPCException e) {
                    ALog.m78455e(ACCSManagerImpl.TAG, "schedulePing exception", e, new Object[0]);
                }
            }
        }, this.random.nextInt(6), TimeUnit.SECONDS);
    }
}
