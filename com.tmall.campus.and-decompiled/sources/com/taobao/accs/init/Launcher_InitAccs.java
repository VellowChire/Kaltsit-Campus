package com.taobao.accs.init;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.AccsException;
import com.taobao.accs.IAppReceiver;
import com.taobao.accs.ILoginInfo;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.accs.dispatch.IntentDispatch;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.ForeBackManager;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.ICallback;
import com.taobao.agoo.TaobaoRegister;
import com.taobao.agoo.control.RequestListener;
import com.taobao.analysis.p1452v3.Tracer;
import com.taobao.aranger.ARanger;
import com.taobao.aranger.intf.IReflect;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.Config;
import org.android.agoo.control.NotifManager;

/* JADX INFO: loaded from: classes6.dex */
public class Launcher_InitAccs implements Serializable {
    public static final Map<String, String> SERVICES;
    private static final String TAG = "Launcher_InitAccs";
    public static String defaultAppkey = "21646297";
    private static Class<?> keepAliveClazz = null;
    public static IAppReceiver mAppReceiver = null;
    public static String mAppkey = null;
    public static Context mContext = null;
    public static boolean mForceBindUser = false;
    public static boolean mIsInited = false;
    private static RequestListener mRequestListener;
    public static String mSid;
    public static String mTtid;
    public static String mUserId;
    private static Class<?> restrictionClazz;

    private void initSecurity() {
    }

    static {
        try {
            keepAliveClazz = Class.forName("com.taobao.keepalive.KeepAliveManager");
            restrictionClazz = Class.forName("com.taobao.keepalive.reflect.Restriction");
        } catch (Exception e) {
            e.printStackTrace();
        }
        mAppReceiver = new IAppReceiver() { // from class: com.taobao.accs.init.Launcher_InitAccs.5
            @Override // com.taobao.accs.IAppReceiver
            public void onUnbindUser(int i) {
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.m78454d(Launcher_InitAccs.TAG, "onUnbindUser, errorCode:" + i, new Object[0]);
                }
            }

            @Override // com.taobao.accs.IAppReceiver
            public void onUnbindApp(int i) {
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.m78454d(Launcher_InitAccs.TAG, "onUnbindApp,  errorCode:" + i, new Object[0]);
                }
            }

            @Override // com.taobao.accs.IAppReceiver
            public void onSendData(String str, int i) {
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.m78454d(Launcher_InitAccs.TAG, "onSendData,  dataId:" + str + " errorCode:" + i, new Object[0]);
                }
            }

            @Override // com.taobao.accs.IAppReceiver
            public void onData(String str, String str2, byte[] bArr) {
                if (ALog.isPrintLog(ALog.Level.D)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("onData,  userId:");
                    sb.append(str);
                    sb.append("dataId:");
                    sb.append(str2);
                    sb.append(" dataLen:");
                    sb.append(bArr == null ? 0 : bArr.length);
                    ALog.m78454d(Launcher_InitAccs.TAG, sb.toString(), new Object[0]);
                }
            }

            @Override // com.taobao.accs.IAppReceiver
            public void onBindUser(String str, int i) {
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.m78454d(Launcher_InitAccs.TAG, "onBindUser, userId:" + str + " errorCode:" + i, new Object[0]);
                }
                if (i == 300) {
                    try {
                        ACCSClient.getAccsClient().bindApp(Launcher_InitAccs.mTtid, Launcher_InitAccs.mAppReceiver);
                    } catch (AccsException e2) {
                        ALog.m78455e(Launcher_InitAccs.TAG, "bindApp", e2, new Object[0]);
                    }
                }
            }

            @Override // com.taobao.accs.IAppReceiver
            public void onBindApp(int i) {
                ALog.Level level = ALog.Level.D;
                if (ALog.isPrintLog(level)) {
                    ALog.m78454d(Launcher_InitAccs.TAG, "onBindApp,  errorCode:" + i, new Object[0]);
                }
                if (i == 200) {
                    if (UtilityImpl.isMainProcess(Launcher_InitAccs.mContext)) {
                        if (Launcher_InitAccs.mRequestListener == null) {
                            RequestListener unused = Launcher_InitAccs.mRequestListener = new RequestListener(Launcher_InitAccs.mContext);
                        }
                        GlobalClientInfo.getInstance(Launcher_InitAccs.mContext).registerListener(NotifManager.getServiceId(Launcher_InitAccs.mContext, "AgooDeviceCmd"), Launcher_InitAccs.mRequestListener);
                    }
                    if (!TextUtils.isEmpty(Launcher_InitAccs.mUserId)) {
                        try {
                            ACCSClient.getAccsClient().bindUser(Launcher_InitAccs.mUserId, Launcher_InitAccs.mForceBindUser);
                            if (OrangeAdapter.isRegIdSwitchEnable(Launcher_InitAccs.mContext)) {
                                TaobaoRegister.setAlias(Launcher_InitAccs.mContext, Launcher_InitAccs.mUserId, new ICallback() { // from class: com.taobao.accs.init.Launcher_InitAccs.5.1
                                    @Override // com.taobao.agoo.ICallback
                                    public void onSuccess() {
                                        if (ALog.isPrintLog(ALog.Level.D)) {
                                            ALog.m78454d(Launcher_InitAccs.TAG, "setAlias success", new Object[0]);
                                        }
                                    }

                                    @Override // com.taobao.agoo.ICallback
                                    public void onFailure(String str, String str2) {
                                        if (ALog.isPrintLog(ALog.Level.D)) {
                                            ALog.m78454d(Launcher_InitAccs.TAG, "setAlias fail, errDesc:" + str2 + " errorCode:" + str, new Object[0]);
                                        }
                                    }
                                });
                            }
                        } catch (AccsException e2) {
                            ALog.m78455e(Launcher_InitAccs.TAG, "bindUser", e2, new Object[0]);
                        }
                        Launcher_InitAccs.mForceBindUser = false;
                        return;
                    }
                    if (ALog.isPrintLog(level)) {
                        ALog.m78454d(Launcher_InitAccs.TAG, "onBindApp,  bindUser userid :" + Launcher_InitAccs.mUserId, new Object[0]);
                    }
                }
            }

            @Override // com.taobao.accs.IAppReceiver
            public String getService(String str) {
                return Launcher_InitAccs.SERVICES.get(str);
            }

            @Override // com.taobao.accs.IAppReceiver
            public Map<String, String> getAllServices() {
                return Launcher_InitAccs.SERVICES;
            }
        };
        HashMap map = new HashMap();
        SERVICES = map;
        map.put("im", "com.taobao.tao.amp.remote.AccsReceiverCallback");
        map.put("powermsg", "com.taobao.appfrmbundle.mkt.AccsReceiverService");
        map.put("pmmonitor", "com.taobao.appfrmbundle.mkt.AccsReceiverService");
        map.put("cloudsync", "com.taobao.datasync.network.accs.AccsCloudSyncService");
        map.put("acds", "com.taobao.acds.compact.AccsACDSService");
        map.put(GlobalClientInfo.AGOO_SERVICE_ID, "org.android.agoo.accs.AgooService");
        map.put(AgooConstants.AGOO_SERVICE_AGOOACK, "org.android.agoo.accs.AgooService");
        map.put("agooTokenReport", "org.android.agoo.accs.AgooService");
        map.put("AliLive", "com.taobao.playbudyy.gameplugin.danmu.DanmuCallbackService");
        map.put("orange", "com.taobao.orange.accssupport.OrangeAccsService");
        map.put("tsla", "com.taobao.android.festival.accs.HomepageAccsMassService");
        map.put("taobaoWaimaiAccsService", "com.taobao.takeout.order.detail.service.TakeoutOrderDetailACCSService");
        map.put("login", "com.taobao.android.sso.v2.service.LoginAccsService");
        map.put("ranger_abtest", "com.taobao.ranger3.RangerACCSService");
        map.put("accs_poplayer", "com.taobao.tbpoplayer.AccsPopLayerService");
        map.put("dm_abtest", "com.tmall.wireless.ant.accs.AntAccsService");
        map.put("family", "com.taobao.family.FamilyAccsService");
        map.put("taobao-dingtalk", "com.laiwang.protocol.android.LwpAccsService");
        map.put("amp-sync", "com.taobao.message.init.accs.AccsReceiverCallback");
        map.put("friend_invite_msg", "com.taobao.message.init.accs.TaoFriendAccsReceiverCallback");
        map.put("slider", "com.taobao.slide.accs.SlideAccsService");
    }

    public void init(Application application, HashMap<String, Object> map) {
        initImpl(application, map, 0);
        if (UtilityImpl.isMainProcess(application)) {
            traceAccs();
        }
    }

    public void initImpl(Application application, HashMap<String, Object> map, int i) {
        ALog.m78456e(TAG, "init", new Object[0]);
        try {
            if (mIsInited && ConnectionServiceManager.getInstance().isAllWeather()) {
                ALog.m78456e(TAG, "init return", new Object[0]);
                return;
            }
            Context applicationContext = application.getApplicationContext();
            mContext = applicationContext;
            UtilityImpl.debug(applicationContext);
            initADaemon(application, i);
            initSecurity();
            initAwcnBgConfig();
            initAccs(application, map);
            if (UtilityImpl.isMainProcess(mContext)) {
                mIsInited = true;
                launchInMain();
            } else if (UtilityImpl.isChannelProcess(mContext)) {
                launchInChannel();
            }
        } catch (Throwable th) {
            ALog.m78455e(TAG, "init", th, new Object[0]);
        }
    }

    private void initADaemon(final Application application, int i) {
        if (Launcher_InitAgooLifecycle.mADaemonValid) {
            ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.init.Launcher_InitAccs.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Launcher_InitAgooLifecycle.adaemonClazz.getMethod("initialize", Context.class).invoke(null, application);
                    } catch (Exception e) {
                        ALog.m78455e(Launcher_InitAccs.TAG, "adaemon initializeLifecycle error", e, new Object[0]);
                    }
                }
            }, i, TimeUnit.SECONDS);
        }
    }

    private void initAwcnBgConfig() {
        boolean zIsChannelModeEnable = OrangeAdapter.isChannelModeEnable();
        boolean zIsMainProcess = UtilityImpl.isMainProcess(mContext);
        boolean zIsAllWeather = ConnectionServiceManager.getInstance().isAllWeather();
        ALog.m78456e(TAG, "initAwcnBgConfig", "isChannelMode", Boolean.valueOf(zIsChannelModeEnable), "isMainProcess", Boolean.valueOf(zIsMainProcess), "isAllWeather", Boolean.valueOf(zIsAllWeather));
        if (!zIsChannelModeEnable || (zIsMainProcess && !zIsAllWeather)) {
            AwcnConfig.setAccsSessionCreateForbiddenInBg(true);
        }
    }

    private void initAccs(Application application, HashMap<String, Object> map) throws Exception {
        int i;
        String str;
        String str2 = null;
        try {
            int iIntValue = ((Integer) map.get("envIndex")).intValue();
            mAppkey = (String) map.get("onlineAppKey");
            i = 1;
            if (iIntValue == 1) {
                mAppkey = (String) map.get("preAppKey");
            } else {
                int i2 = iIntValue == 2 ? 1 : 0;
                if (iIntValue != 3) {
                    i = 0;
                }
                if ((i2 | i) != 0) {
                    mAppkey = (String) map.get("dailyAppkey");
                    i = 2;
                } else {
                    i = 0;
                }
            }
            try {
                String str3 = (String) map.get("process");
                try {
                    mTtid = (String) map.get("ttid");
                    mUserId = (String) map.get("userId");
                    mSid = (String) map.get("sid");
                    str = str3;
                } catch (Throwable th) {
                    th = th;
                    str2 = str3;
                    ALog.m78455e(TAG, "init get param error", th, new Object[0]);
                    str = str2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            i = 0;
        }
        if (TextUtils.isEmpty(mAppkey)) {
            ALog.m78456e(TAG, "init get appkey null！！", new Object[0]);
            mAppkey = defaultAppkey;
        }
        ALog.m78456e(TAG, "init", "appkey", mAppkey, Constants.KEY_MODE, Integer.valueOf(i), "process", str);
        ACCSManager.setAppkey(application, mAppkey, i);
        ACCSClient.init(mContext, new AccsClientConfig.Builder().setAppKey(mAppkey).setConfigEnv(i).setTag("default").build());
    }

    private void launchInMain() {
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.init.Launcher_InitAccs.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (OrangeAdapter.isChannelModeEnable() && !ConnectionServiceManager.getInstance().isAllWeather()) {
                        GlobalClientInfo.getInstance(Launcher_InitAccs.mContext).recoverListener("default");
                    }
                    ACCSClient.getAccsClient().setLoginInfo(new AccsLoginInfo());
                    ACCSClient.getAccsClient().bindApp(Launcher_InitAccs.mTtid, Launcher_InitAccs.mAppReceiver);
                    ForeBackManager.getManager().reportSaveClickMessage();
                } catch (AccsException e) {
                    ALog.m78455e(Launcher_InitAccs.TAG, "bindApp", e, new Object[0]);
                }
            }
        });
    }

    private void launchInChannel() throws Exception {
        if (OrangeAdapter.isChannelInitOptimizeEnable(mContext)) {
            GlobalClientInfo.TAG_SERVICES.put("default", mAppReceiver.getAllServices());
            Intent intent = new Intent(Constants.ACTION_START_SERVICE);
            intent.putExtra("appKey", mAppkey);
            intent.putExtra("ttid", mTtid);
            intent.putExtra("packageName", mContext.getPackageName());
            intent.putExtra("app_sercet", "");
            intent.putExtra(Constants.KEY_MODE, AccsClientConfig.mEnv);
            intent.putExtra("agoo_app_key", Config.getAgooAppKey(GlobalClientInfo.getContext()));
            intent.putExtra(Constants.KEY_CONFIG_TAG, "default");
            intent.putExtra("start", true);
            intent.setClassName(mContext.getPackageName(), AdapterUtilityImpl.channelService);
            IntentDispatch.dispatchIntent(mContext, intent);
        } else {
            ACCSClient.getAccsClient().bindApp(mTtid, mAppReceiver);
        }
        if (OrangeAdapter.isSetMaxThreadsEnable()) {
            ThreadPoolExecutorFactory.getScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.init.Launcher_InitAccs.3
                @Override // java.lang.Runnable
                public void run() {
                    ARanger.setMaxThread(Launcher_InitAccs.restrictionClazz != null ? new IReflect() { // from class: com.taobao.accs.init.Launcher_InitAccs.3.1
                        public Method getHideMethod(Class cls, String str, Class... clsArr) {
                            try {
                                return (Method) Launcher_InitAccs.restrictionClazz.getMethod("getDeclaredMethod", Object.class, String.class, Class[].class).invoke(null, cls, str, clsArr);
                            } catch (Exception e) {
                                ALog.m78455e(Launcher_InitAccs.TAG, "get Restriction method error", e, new Object[0]);
                                return null;
                            }
                        }
                    } : null, 30);
                }
            });
        }
        if (keepAliveClazz == null || !OrangeAdapter.isKeepAliveInit()) {
            return;
        }
        try {
            keepAliveClazz.getMethod("init", Context.class).invoke(null, mContext);
        } catch (Exception e) {
            ALog.m78455e(TAG, "keepAlive module initialize error", e, new Object[0]);
        }
    }

    private void traceAccs() {
        ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.init.Launcher_InitAccs.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Tracer.getInstance().buildSpan("accs", "connect").start().setTag("status", (Launcher_InitAgooLifecycle.hasConnected || ACCSClient.getAccsClient().isAccsConnected()) ? "success" : "fail").finish();
                } catch (Throwable th) {
                    ALog.m78455e(Launcher_InitAccs.TAG, "traceAccs error", th, new Object[0]);
                }
            }
        }, 20L, TimeUnit.SECONDS);
    }

    public static class AccsLoginInfo implements ILoginInfo {
        @Override // com.taobao.accs.ILoginInfo
        public boolean getCommentUsed() {
            return false;
        }

        @Override // com.taobao.accs.ILoginInfo
        public String getEcode() {
            return null;
        }

        @Override // com.taobao.accs.ILoginInfo
        public String getHeadPicLink() {
            return null;
        }

        @Override // com.taobao.accs.ILoginInfo
        public String getNick() {
            return null;
        }

        @Override // com.taobao.accs.ILoginInfo
        public String getSsoToken() {
            return null;
        }

        @Override // com.taobao.accs.ILoginInfo
        public String getSid() {
            return Launcher_InitAccs.mSid;
        }

        @Override // com.taobao.accs.ILoginInfo
        public String getUserId() {
            return Launcher_InitAccs.mUserId;
        }
    }
}
