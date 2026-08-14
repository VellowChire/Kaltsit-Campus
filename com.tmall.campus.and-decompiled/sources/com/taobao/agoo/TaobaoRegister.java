package com.taobao.agoo;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.AccsException;
import com.taobao.accs.IACCSManager;
import com.taobao.accs.IAgooAppReceiver;
import com.taobao.accs.client.AdapterGlobalClientInfo;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.init.Launcher_InitPush;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.ForeBackManager;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.control.RequestListener;
import com.taobao.agoo.control.data.AliasDO;
import com.taobao.agoo.control.data.RegisterDO;
import com.taobao.agoo.control.data.SwitchDO;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.CallBack;
import org.android.agoo.common.Config;
import org.android.agoo.common.MsgDO;
import org.android.agoo.control.AgooFactory;
import org.android.agoo.control.NotifManager;

/* JADX INFO: loaded from: classes6.dex */
public final class TaobaoRegister {
    private static final int EVENT_ID = 66001;
    static final String PREFERENCES = "Agoo_AppStore";
    static final String PROPERTY_APP_NOTIFICATION_CUSTOM_SOUND = "app_notification_custom_sound";
    static final String PROPERTY_APP_NOTIFICATION_ICON = "app_notification_icon";
    static final String PROPERTY_APP_NOTIFICATION_SOUND = "app_notification_sound";
    static final String PROPERTY_APP_NOTIFICATION_VIBRATE = "app_notification_vibrate";
    private static final String SERVICEID = "agooSend";
    protected static final String TAG = "TaobaoRegister";
    private static AtomicBoolean isManuRegister = new AtomicBoolean(false);
    private static boolean isRegisterSuccess;
    private static RequestListener mRequestListener;

    @Deprecated
    public static void setBuilderSound(Context context, String str) {
    }

    @Deprecated
    public static void setNotificationIcon(Context context, int i) {
    }

    @Deprecated
    public static void setNotificationSound(Context context, boolean z) {
    }

    @Deprecated
    public static void setNotificationVibrate(Context context, boolean z) {
    }

    private TaobaoRegister() {
        throw new UnsupportedOperationException();
    }

    public static synchronized void setAccsConfigTag(Context context, String str) {
        Config.mAccsConfigTag = str;
        AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str);
        if (configByTag == null) {
            throw new RuntimeException("accs config not exist!! please set accs config first!!");
        }
        ALog.m78457i(TAG, "setAccsConfigTag", WeexContainerFragment.KEY_CONFIG, configByTag.toString());
        AdapterGlobalClientInfo.mAuthCode = configByTag.getAuthCode();
        Config.setAgooAppKey(context, configByTag.getAppKey());
        String appSecret = configByTag.getAppSecret();
        AdapterUtilityImpl.mAgooAppSecret = appSecret;
        if (!TextUtils.isEmpty(appSecret)) {
            AdapterGlobalClientInfo.mSecurityType = 2;
        }
    }

    @Deprecated
    public static synchronized void register(Context context, String str, String str2, String str3, IRegister iRegister) throws AccsException {
        register(context, "default", str, str2, str3, iRegister);
    }

    public static synchronized void register(final Context context, String str, final String str2, String str3, final String str4, final IRegister iRegister) throws AccsException {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                    if ((context.getApplicationInfo().flags & 2) != 0) {
                        ALog.isUseTlog = false;
                        anet.channel.util.ALog.setUseTlog(false);
                    }
                    ALog.m78457i(TAG, "register", "appKey", str2, Constants.KEY_CONFIG_TAG, str);
                    final Context applicationContext = context.getApplicationContext();
                    Config.mAccsConfigTag = str;
                    Config.setAgooAppKey(context, str2);
                    AdapterUtilityImpl.mAgooAppSecret = str3;
                    if (!TextUtils.isEmpty(str3)) {
                        AdapterGlobalClientInfo.mSecurityType = 2;
                    }
                    AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str);
                    if (configByTag == null) {
                        new AccsClientConfig.Builder().setAppKey(str2).setAppSecret(str3).setTag(str).build();
                    } else {
                        AdapterGlobalClientInfo.mAuthCode = configByTag.getAuthCode();
                    }
                    final IACCSManager accsInstance = ACCSManager.getAccsInstance(context, str2, str);
                    accsInstance.bindApp(applicationContext, str2, str3, str4, new IAgooAppReceiver() { // from class: com.taobao.agoo.TaobaoRegister.1
                        @Override // com.taobao.accs.IAppReceiver
                        public Map<String, String> getAllServices() {
                            return null;
                        }

                        @Override // com.taobao.accs.IAppReceiver
                        public String getService(String str5) {
                            return null;
                        }

                        @Override // com.taobao.accs.IAppReceiver
                        public void onBindApp(int i) {
                        }

                        @Override // com.taobao.accs.IAppReceiver
                        public void onBindUser(String str5, int i) {
                        }

                        @Override // com.taobao.accs.IAppReceiver
                        public void onData(String str5, String str6, byte[] bArr) {
                        }

                        @Override // com.taobao.accs.IAppReceiver
                        public void onSendData(String str5, int i) {
                        }

                        @Override // com.taobao.accs.IAppReceiver
                        public void onUnbindApp(int i) {
                        }

                        @Override // com.taobao.accs.IAppReceiver
                        public void onUnbindUser(int i) {
                        }

                        @Override // com.taobao.accs.IAgooAppReceiver, com.taobao.accs.IAppReceiverV1
                        public void onBindApp(int i, String str5) {
                            try {
                                ALog.m78457i(TaobaoRegister.TAG, "onBindApp", "errorCode", Integer.valueOf(i));
                                if (i == 200) {
                                    if (TaobaoRegister.mRequestListener == null) {
                                        RequestListener unused = TaobaoRegister.mRequestListener = new RequestListener(applicationContext);
                                    }
                                    GlobalClientInfo.getInstance(context).registerListener(NotifManager.getServiceId(context, "AgooDeviceCmd"), TaobaoRegister.mRequestListener);
                                    if (OrangeAdapter.isRegIdSwitchEnableAndValid(context)) {
                                        if (TextUtils.isEmpty(str5)) {
                                            iRegister.onFailure("503.1", "agoo server error deviceid null");
                                            return;
                                        }
                                        TaobaoRegister.setIsRegisterSuccess(true);
                                        ForeBackManager.getManager().reportSaveClickMessage();
                                        UtilityImpl.saveUtdid(TaobaoRegister.PREFERENCES, GlobalClientInfo.getContext());
                                        iRegister.onSuccess(str5);
                                        return;
                                    }
                                    if (RequestListener.mAgooBindCache.isAgooRegistered(applicationContext.getPackageName()) && !UtilityImpl.notificationStateChanged(Constants.SP_CHANNEL_FILE_NAME, context)) {
                                        TaobaoRegister.setIsRegisterSuccess(true);
                                        ForeBackManager.getManager().reportSaveClickMessage();
                                        ALog.m78457i(TaobaoRegister.TAG, "agoo already Registered return ", new Object[0]);
                                        IRegister iRegister2 = iRegister;
                                        if (iRegister2 != null) {
                                            iRegister2.onSuccess(Config.getDeviceToken(applicationContext));
                                            return;
                                        }
                                        return;
                                    }
                                    byte[] bArrBuildRegister = RegisterDO.buildRegister(applicationContext, str2, str4);
                                    if (bArrBuildRegister == null) {
                                        IRegister iRegister3 = iRegister;
                                        if (iRegister3 != null) {
                                            iRegister3.onFailure("503.1", "req data null");
                                            return;
                                        }
                                        return;
                                    }
                                    String strSendRequest = accsInstance.sendRequest(applicationContext, new ACCSManager.AccsRequest(null, "AgooDeviceCmd", bArrBuildRegister, null));
                                    if (TextUtils.isEmpty(strSendRequest)) {
                                        IRegister iRegister4 = iRegister;
                                        if (iRegister4 != null) {
                                            iRegister4.onFailure("503.1", "accs channel disabled!");
                                            return;
                                        }
                                        return;
                                    }
                                    if (iRegister != null) {
                                        TaobaoRegister.mRequestListener.mListeners.put(strSendRequest, iRegister);
                                        return;
                                    }
                                    return;
                                }
                                IRegister iRegister5 = iRegister;
                                if (iRegister5 != null) {
                                    iRegister5.onFailure(String.valueOf(i), "accs bindapp error!");
                                }
                            } catch (Throwable th) {
                                ALog.m78455e(TaobaoRegister.TAG, "register onBindApp", th, new Object[0]);
                            }
                        }

                        @Override // com.taobao.accs.IAgooAppReceiver
                        public String getAppkey() {
                            return str2;
                        }
                    });
                    return;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ALog.m78456e(TAG, "register params null", "appkey", str2, Constants.KEY_CONFIG_TAG, str);
    }

    public static void registerManuMonitor(Context context) {
        if (isManuRegister.getAndSet(true) || AdapterUtilityImpl.isTaobao(context)) {
            return;
        }
        Launcher_InitPush.monitorPush(context);
    }

    public static synchronized void setAlias(Context context, String str, ICallback iCallback) {
        try {
            if (OrangeAdapter.isAliasAlarmEnabled()) {
                iCallback = new SetAliasCallback(iCallback);
            }
            ALog.m78457i(TAG, "setAlias", "alias", str);
            String deviceToken = Config.getDeviceToken(context);
            String agooAppKey = Config.getAgooAppKey(context);
            if (TextUtils.isEmpty(agooAppKey) || TextUtils.isEmpty(deviceToken) || context == null || TextUtils.isEmpty(str)) {
                if (iCallback != null) {
                    iCallback.onFailure("504.1", "input params null!!");
                }
                ALog.m78456e(TAG, "setAlias param null", "appkey", agooAppKey, "deviceId", deviceToken, "alias", str, AtomString.ATOM_EXT_context, context);
                return;
            }
            try {
                if (mRequestListener == null) {
                    mRequestListener = new RequestListener(context.getApplicationContext());
                }
            } catch (Throwable th) {
                ALog.m78455e(TAG, "setAlias", th, new Object[0]);
            }
            if (RequestListener.mAgooBindCache.isAgooAliasBinded(str)) {
                ALog.m78457i(TAG, "setAlias already set", "alias", str);
                if (iCallback != null) {
                    iCallback.onSuccess();
                }
                return;
            }
            IACCSManager accsInstance = ACCSManager.getAccsInstance(context, agooAppKey, Config.getAccsConfigTag(context));
            if (OrangeAdapter.isRegIdSwitchEnableAndValid(context) || RequestListener.mAgooBindCache.isAgooRegistered(context.getPackageName())) {
                String serviceId = NotifManager.getServiceId(context, "AgooDeviceCmd");
                GlobalClientInfo.getInstance(context).registerListener(serviceId, mRequestListener);
                String strSendRequest = accsInstance.sendRequest(context, new ACCSManager.AccsRequest(null, NotifManager.getServiceId(context, serviceId), AliasDO.buildsetAlias(agooAppKey, deviceToken, str), null));
                if (TextUtils.isEmpty(strSendRequest)) {
                    if (iCallback != null) {
                        iCallback.onFailure("504.1", "accs channel disabled!");
                    }
                } else if (iCallback != null) {
                    iCallback.extra = str;
                    mRequestListener.mListeners.put(strSendRequest, iCallback);
                }
            } else if (iCallback != null) {
                iCallback.onFailure("504.1", "bindApp first!!");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void removeAlias(Context context, String str, ICallback iCallback) {
        String deviceToken;
        String agooAppKey;
        try {
            if (OrangeAdapter.isAliasAlarmEnabled()) {
                iCallback = new RemoveAliasCallback(iCallback);
            }
            ALog.m78457i(TAG, "removeAlias", new Object[0]);
            try {
                deviceToken = Config.getDeviceToken(context);
                agooAppKey = Config.getAgooAppKey(context);
            } catch (Throwable th) {
                ALog.m78455e(TAG, "removeAlias", th, new Object[0]);
            }
            if (!TextUtils.isEmpty(agooAppKey) && !TextUtils.isEmpty(deviceToken) && context != null && !TextUtils.isEmpty(str)) {
                IACCSManager accsInstance = ACCSManager.getAccsInstance(context, agooAppKey, Config.getAccsConfigTag(context));
                if (mRequestListener == null) {
                    mRequestListener = new RequestListener(context.getApplicationContext());
                }
                String serviceId = NotifManager.getServiceId(context, "AgooDeviceCmd");
                GlobalClientInfo.getInstance(context).registerListener(serviceId, mRequestListener);
                String strSendRequest = accsInstance.sendRequest(context, new ACCSManager.AccsRequest(null, serviceId, AliasDO.buildremoveAliasByName(agooAppKey, deviceToken, str), null));
                if (TextUtils.isEmpty(strSendRequest)) {
                    if (iCallback != null) {
                        iCallback.onFailure("504.1", "accs channel disabled!");
                    }
                } else if (iCallback != null) {
                    mRequestListener.mListeners.put(strSendRequest, iCallback);
                }
                return;
            }
            if (iCallback != null) {
                iCallback.onFailure("504.1", "input params null!!");
            }
            ALog.m78456e(TAG, "setAlias param null", "appkey", agooAppKey, "deviceId", deviceToken, "alias", str, AtomString.ATOM_EXT_context, context);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void removeAlias(Context context, ICallback iCallback) {
        String deviceToken;
        String pushAliasToken;
        String agooAppKey;
        ALog.m78457i(TAG, "removeAlias", new Object[0]);
        try {
            deviceToken = Config.getDeviceToken(context);
            pushAliasToken = Config.getPushAliasToken(context);
            agooAppKey = Config.getAgooAppKey(context);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "removeAlias", th, new Object[0]);
        }
        if (!TextUtils.isEmpty(agooAppKey) && !TextUtils.isEmpty(deviceToken) && context != null && !TextUtils.isEmpty(pushAliasToken)) {
            IACCSManager accsInstance = ACCSManager.getAccsInstance(context, agooAppKey, Config.getAccsConfigTag(context));
            if (mRequestListener == null) {
                mRequestListener = new RequestListener(context.getApplicationContext());
            }
            String serviceId = NotifManager.getServiceId(context, "AgooDeviceCmd");
            GlobalClientInfo.getInstance(context).registerListener(serviceId, mRequestListener);
            String strSendRequest = accsInstance.sendRequest(context, new ACCSManager.AccsRequest(null, serviceId, AliasDO.buildremoveAlias(agooAppKey, deviceToken, pushAliasToken), null));
            if (TextUtils.isEmpty(strSendRequest)) {
                if (iCallback != null) {
                    iCallback.onFailure("504.1", "accs channel disabled!");
                }
            } else if (iCallback != null) {
                mRequestListener.mListeners.put(strSendRequest, iCallback);
            }
            return;
        }
        if (iCallback != null) {
            iCallback.onFailure("504.1", "input params null!!");
        }
        ALog.m78456e(TAG, "removeAlias param null", "appkey", agooAppKey, "deviceId", deviceToken, "pushAliasToken", pushAliasToken, AtomString.ATOM_EXT_context, context);
    }

    public static void removeAllAlias(Context context, ICallback iCallback) {
        ALog.m78457i(TAG, "removeAllAlias", new Object[0]);
        try {
            String deviceToken = Config.getDeviceToken(context);
            String agooAppKey = Config.getAgooAppKey(context);
            if (!TextUtils.isEmpty(agooAppKey) && !TextUtils.isEmpty(deviceToken) && context != null) {
                IACCSManager accsInstance = ACCSManager.getAccsInstance(context, agooAppKey, Config.getAccsConfigTag(context));
                if (mRequestListener == null) {
                    mRequestListener = new RequestListener(context.getApplicationContext());
                }
                String serviceId = NotifManager.getServiceId(context, "AgooDeviceCmd");
                GlobalClientInfo.getInstance(context).registerListener(serviceId, mRequestListener);
                String strSendRequest = accsInstance.sendRequest(context, new ACCSManager.AccsRequest(null, serviceId, AliasDO.buildRemoveAllAlias(agooAppKey, deviceToken), null));
                if (TextUtils.isEmpty(strSendRequest)) {
                    if (iCallback != null) {
                        iCallback.onFailure("504.1", "accs channel disabled!");
                        return;
                    }
                    return;
                } else {
                    if (iCallback != null) {
                        mRequestListener.mListeners.put(strSendRequest, iCallback);
                        return;
                    }
                    return;
                }
            }
            if (iCallback != null) {
                iCallback.onFailure("504.1", "input params null!!");
            }
            ALog.m78456e(TAG, "removeAllAlias param null", "appkey", agooAppKey, "deviceId", deviceToken, AtomString.ATOM_EXT_context, context);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "removeAllAlias", th, new Object[0]);
        }
    }

    @Deprecated
    public static void bindAgoo(Context context, String str, String str2, CallBack callBack) {
        bindAgoo(context, null);
    }

    @Deprecated
    public static void unBindAgoo(Context context, String str, String str2, CallBack callBack) {
        unbindAgoo(context, null);
    }

    private static synchronized void sendSwitch(Context context, ICallback iCallback, boolean z) {
        String deviceToken;
        String agooAppKey;
        String deviceId;
        try {
            deviceToken = Config.getDeviceToken(context);
            agooAppKey = Config.getAgooAppKey(context);
            deviceId = UtilityImpl.getDeviceId(context);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "sendSwitch", th, new Object[0]);
        }
        if (!TextUtils.isEmpty(agooAppKey) && context != null && (!TextUtils.isEmpty(deviceToken) || !TextUtils.isEmpty(deviceId))) {
            IACCSManager accsInstance = ACCSManager.getAccsInstance(context, agooAppKey, Config.getAccsConfigTag(context));
            if (mRequestListener == null) {
                mRequestListener = new RequestListener(context.getApplicationContext());
            }
            String serviceId = NotifManager.getServiceId(context, "AgooDeviceCmd");
            GlobalClientInfo.getInstance(context).registerListener(serviceId, mRequestListener);
            String strSendRequest = accsInstance.sendRequest(context, new ACCSManager.AccsRequest(null, serviceId, SwitchDO.buildSwitchDO(agooAppKey, deviceToken, deviceId, z), null));
            ALog.m78456e(TAG, "sendSwitch", "dataId", strSendRequest, "enablePush", Boolean.valueOf(z));
            if (TextUtils.isEmpty(strSendRequest)) {
                if (iCallback != null) {
                    iCallback.onFailure("503.2", "accs channel disabled!");
                }
            } else if (iCallback != null) {
                mRequestListener.mListeners.put(strSendRequest, iCallback);
            }
            return;
        }
        if (iCallback != null) {
            iCallback.onFailure("503.3", "input params null!!");
        }
        ALog.m78456e(TAG, "sendSwitch param null", "appkey", agooAppKey, "deviceId", deviceToken, AtomString.ATOM_EXT_context, context, "enablePush", Boolean.valueOf(z));
    }

    public static void bindAgoo(Context context, ICallback iCallback) {
        sendSwitch(context, iCallback, true);
        UTMini.getInstance().commitEvent(66001, "bindAgoo", UtilityImpl.getDeviceId(context));
    }

    public static void unbindAgoo(Context context, ICallback iCallback) {
        sendSwitch(context, iCallback, false);
        UTMini.getInstance().commitEvent(66001, "unregister", UtilityImpl.getDeviceId(context));
    }

    public static void clickMessage(Context context, String str, String str2) {
        clickMessage(context, str, str2, 0, 0L);
    }

    public static void clickMessage(Context context, String str, String str2, int i, long j) {
        MsgDO msgDO;
        NotifManager notifManager = new NotifManager();
        try {
            if (ALog.isPrintLog(ALog.Level.I)) {
                ALog.m78457i(TAG, "clickMessage", "msgid", str, AgooConstants.MESSAGE_EXT, str2);
            }
            if (TextUtils.isEmpty(str)) {
                ALog.m78454d(TAG, "messageId == null", new Object[0]);
                return;
            }
            notifManager.init(context);
            MsgDO msgDO2 = new MsgDO();
            try {
                msgDO2.evokeAppStatus = 1;
                boolean z = (i & 1) == 1;
                boolean z2 = (i & 2) == 2;
                boolean z3 = (i & 4) == 4;
                boolean z4 = (i & 8) == 8;
                boolean z5 = z ^ z2;
                msgDO2.isGlobalClick = z5;
                if (z5) {
                    ALog.m78456e(TAG, "clickMessage", "isLaunchByAgoo", Boolean.valueOf(z2), "isEvokeByAgoo", Boolean.valueOf(z), "isComeFromBg", Boolean.valueOf(z3), "isSameDay", Boolean.valueOf(z4), "lastActiveTime", Long.valueOf(j));
                    msgDO2.lastActiveTime = j;
                    if ((z && z3) || z2) {
                        if (z4) {
                            msgDO2.evokeAppStatus = z2 ? 2 : 3;
                        } else {
                            msgDO2.evokeAppStatus = 4;
                        }
                    }
                }
                msgDO2.msgIds = str;
                msgDO2.extData = str2;
                msgDO2.messageSource = "accs";
                msgDO2.msgStatus = "8";
                AgooFactory agooFactory = new AgooFactory();
                agooFactory.init(context, notifManager, null);
                agooFactory.updateMsgStatus(str, "8");
                notifManager.reportNotifyMessage(msgDO2);
            } catch (Throwable th) {
                th = th;
                msgDO = msgDO2;
                try {
                    ALog.m78456e(TAG, "clickMessage,error=" + th, new Object[0]);
                } finally {
                    if (msgDO != null) {
                        notifManager.reportNotifyMessage(msgDO);
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            msgDO = null;
        }
    }

    public static void dismissMessage(Context context, String str, String str2) {
        NotifManager notifManager = new NotifManager();
        MsgDO msgDO = null;
        try {
            if (ALog.isPrintLog(ALog.Level.I)) {
                ALog.m78457i(TAG, "dismissMessage", "msgid", str, AgooConstants.MESSAGE_EXT, str2);
            }
            if (TextUtils.isEmpty(str)) {
                ALog.m78454d(TAG, "messageId == null", new Object[0]);
                return;
            }
            notifManager.init(context);
            MsgDO msgDO2 = new MsgDO();
            try {
                msgDO2.msgIds = str;
                msgDO2.extData = str2;
                msgDO2.messageSource = "accs";
                msgDO2.msgStatus = "9";
                AgooFactory agooFactory = new AgooFactory();
                agooFactory.init(context, notifManager, null);
                agooFactory.updateMsgStatus(str, "9");
                notifManager.reportNotifyMessage(msgDO2);
            } catch (Throwable th) {
                th = th;
                msgDO = msgDO2;
                try {
                    ALog.m78456e(TAG, "dismissMessage,error=" + th, new Object[0]);
                } finally {
                    if (msgDO != null) {
                        notifManager.reportNotifyMessage(msgDO);
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void exposureMessage(Context context, String str, String str2) {
        NotifManager notifManager = new NotifManager();
        MsgDO msgDO = null;
        try {
            if (ALog.isPrintLog(ALog.Level.I)) {
                ALog.m78457i(TAG, "exposureMessage", "msgid", str, AgooConstants.MESSAGE_EXT, str2);
            }
            if (TextUtils.isEmpty(str)) {
                ALog.m78454d(TAG, "messageId == null", new Object[0]);
                return;
            }
            notifManager.init(context);
            MsgDO msgDO2 = new MsgDO();
            try {
                msgDO2.msgIds = str;
                msgDO2.extData = str2;
                msgDO2.messageSource = "accs";
                msgDO2.msgStatus = "10";
                new AgooFactory().init(context, notifManager, null);
                notifManager.reportNotifyMessage(msgDO2);
            } catch (Throwable th) {
                th = th;
                msgDO = msgDO2;
                try {
                    ALog.m78456e(TAG, "exposureMessage,error=" + th, new Object[0]);
                } finally {
                    if (msgDO != null) {
                        notifManager.reportNotifyMessage(msgDO);
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void pingApp(Context context, String str, String str2, String str3, int i) {
        NotifManager notifManager = new NotifManager();
        notifManager.init(context);
        notifManager.pingApp(str, str2, str3, i);
    }

    public static void setAgooMsgReceiveService(String str) {
        AdapterGlobalClientInfo.mAgooCustomServiceName = str;
    }

    public static void setEnv(Context context, @AccsClientConfig.ENV int i) {
        ACCSClient.setEnvironment(context, i);
    }

    @Deprecated
    public static void unregister(Context context, CallBack callBack) {
        unbindAgoo(context, null);
    }

    public static boolean isRegisterSuccess() {
        return isRegisterSuccess;
    }

    public static void setIsRegisterSuccess(boolean z) {
        isRegisterSuccess = z;
    }

    public static class SetAliasCallback extends ICallback {
        ICallback callback;

        public SetAliasCallback(ICallback iCallback) {
            this.callback = iCallback;
            this.extra = iCallback.extra;
        }

        @Override // com.taobao.agoo.ICallback
        public void onSuccess() {
            ICallback iCallback = this.callback;
            if (iCallback != null) {
                iCallback.onSuccess();
            }
            AppMonitorAdapter.commitAlarmSuccess("accs", BaseMonitor.ALARM_SET_ALIAS, "");
        }

        @Override // com.taobao.agoo.ICallback
        public void onFailure(String str, String str2) {
            ICallback iCallback = this.callback;
            if (iCallback != null) {
                iCallback.onFailure(str, str2);
            }
            ALog.m78456e(TaobaoRegister.TAG, "setAlias onFailure", TLogEventConst.PARAM_ERR_CODE, str, "errDesc", str2, "extra", this.extra);
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_SET_ALIAS, "", str, str2);
        }
    }

    public static class RemoveAliasCallback extends ICallback {
        ICallback callback;

        public RemoveAliasCallback(ICallback iCallback) {
            this.callback = iCallback;
            this.extra = iCallback.extra;
        }

        @Override // com.taobao.agoo.ICallback
        public void onSuccess() {
            ICallback iCallback = this.callback;
            if (iCallback != null) {
                iCallback.onSuccess();
            }
            AppMonitorAdapter.commitAlarmSuccess("accs", BaseMonitor.ALARM_REMOVE_ALIAS, "");
        }

        @Override // com.taobao.agoo.ICallback
        public void onFailure(String str, String str2) {
            ICallback iCallback = this.callback;
            if (iCallback != null) {
                iCallback.onFailure(str, str2);
            }
            ALog.m78456e(TaobaoRegister.TAG, "setAlias onFailure", TLogEventConst.PARAM_ERR_CODE, str, "errDesc", str2, "extra", this.extra);
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_REMOVE_ALIAS, "", str, str2);
        }
    }
}
