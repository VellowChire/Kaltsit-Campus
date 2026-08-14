package com.p1580ut.mini;

import android.app.Application;
import android.os.RemoteException;
import android.util.Log;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.analytics.IAnalytics;
import com.alibaba.analytics.core.ClientVariables;
import com.alibaba.analytics.core.config.UTClientConfigMgr;
import com.alibaba.analytics.core.config.UTTPKBiz;
import com.alibaba.analytics.core.sync.UnifiedSecuritySDK2;
import com.alibaba.analytics.utils.AppInfoUtil;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.SpSetting;
import com.alibaba.analytics.utils.StringUtils;
import com.alibaba.analytics.version.UTBuildInfo;
import com.p1580ut.mini.anti_cheat.AntiCheatTracker;
import com.p1580ut.mini.behavior.UTBehavior;
import com.p1580ut.mini.behavior.UTScrollTracker;
import com.p1580ut.mini.behavior.edgecomputing.adapter.WalleDataCollectorAdapter;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.UTDataCollector;
import com.p1580ut.mini.core.sign.IUTRequestAuthentication;
import com.p1580ut.mini.core.sign.UTBaseRequestAuthentication;
import com.p1580ut.mini.core.sign.UTSecurityThridRequestAuthentication;
import com.p1580ut.mini.crashhandler.UTMiniCrashHandler;
import com.p1580ut.mini.exposure.TrackerManager;
import com.p1580ut.mini.extend.TLogExtend;
import com.p1580ut.mini.extend.UTExtendSwitch;
import com.p1580ut.mini.extend.WindvaneExtend;
import com.p1580ut.mini.internal.RealtimeDebugSwitch;
import com.p1580ut.mini.internal.UTOriginalCustomHitBuilder;
import com.p1580ut.mini.module.UTOperationStack;
import com.p1580ut.mini.module.appstatus.UTAppBackgroundTimeoutDetector;
import com.p1580ut.mini.module.appstatus.UTAppStatusRegHelper;
import com.p1580ut.mini.module.plugin.UTPlugin;
import com.p1580ut.mini.module.plugin.UTPluginMgr;
import com.p1580ut.mini.module.process.AbsMultiProcessAdapter;
import com.p1580ut.mini.module.process.MultiProcessManager;
import com.p1580ut.mini.module.trackerlistener.UTTrackerListenerMgr;
import com.p1580ut.mini.mtop.UTMtopConfigExtend;
import com.p1580ut.mini.scene.UTSceneMgr;
import com.p1580ut.mini.scene.UTSceneTracker;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class UTAnalytics {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final String TAG = "UTAnalytics";
    private UTTracker mDefaultTracker;
    private UTSceneTracker mUTSceneTracker;
    private static UTAnalytics s_instance = new UTAnalytics();
    private static volatile boolean mInit = false;
    private static volatile boolean mInit4app = false;
    private static boolean mIsMainProcess = true;
    private Map<String, UTTracker> mTrackerMap = new HashMap();
    private HashMap<String, UTTracker> mAppkeyTrackMap = new HashMap<>();

    public static void setDisableWindvane(boolean z) {
        UTExtendSwitch.bWindvaneExtend = !z;
    }

    private UTAnalytics() {
    }

    public static UTAnalytics getInstance() {
        return s_instance;
    }

    public boolean isInit() {
        return mInit;
    }

    public static void setDelaySecond(int i) {
        AnalyticsMgr.setDelaySecond(i);
    }

    private void initialize(Application application, IUTApplication iUTApplication, boolean z) {
        Log.i(TAG, "initialize start...");
        setAppVersion(iUTApplication.getUTAppVersion());
        setChannel(iUTApplication.getUTChannel());
        if (iUTApplication.isAliyunOsSystem()) {
            getInstance().setToAliyunOsPlatform();
        }
        if (iUTApplication.isUTCrashHandlerDisable()) {
            UTMiniCrashHandler.getInstance().turnOff();
        } else {
            UTMiniCrashHandler.getInstance().turnOn(application.getApplicationContext());
            if (iUTApplication.getUTCrashCraughtListener() != null) {
                UTMiniCrashHandler.getInstance().setCrashCaughtListener(iUTApplication.getUTCrashCraughtListener());
            }
        }
        if (iUTApplication.isUTLogEnable()) {
            turnOnDebug();
        }
        if (!mInit || z) {
            setRequestAuthentication(iUTApplication.getUTRequestAuthInstance());
        }
        mIsMainProcess = AppInfoUtil.isMainProcess(application.getApplicationContext());
        if (mInit) {
            return;
        }
        if (mIsMainProcess) {
            AbsMultiProcessAdapter multiProcessAdapter = MultiProcessManager.getMultiProcessAdapter();
            if (multiProcessAdapter != null) {
                try {
                    multiProcessAdapter.registerActivityLifecycleCallbacks();
                } catch (Exception e) {
                    UTAppStatusRegHelper.registeActivityLifecycleCallbacks(application);
                    e.printStackTrace();
                }
            } else {
                UTAppStatusRegHelper.registeActivityLifecycleCallbacks(application);
            }
            UTAppStatusRegHelper.registerAppStatusCallbacks(UTAppBackgroundTimeoutDetector.getInstance());
            UTAppStatusRegHelper.registerAppStatusCallbacks(UTMI1010_2001Event.getInstance());
            UTAppStatusRegHelper.registerAppStatusCallbacks(new RealtimeDebugSwitch());
            UTAppStatusRegHelper.registerAppStatusCallbacks(UTAppLaunch.getInstance());
            AntiCheatTracker.getInstance().init(application);
            TrackerManager.getInstance().init(application);
        }
        if (mIsMainProcess) {
            UTMtopConfigExtend.init();
            RepeatExposurePageMgr.getInstance().init();
            UTSceneMgr.init();
            UTBehavior.init();
            if (UTExtendSwitch.bUTDataCollector) {
                try {
                    UTDataCollector.init(application, WalleDataCollectorAdapter.getInstance());
                } catch (Throwable th) {
                    Logger.m1867e("", th, new Object[0]);
                }
            }
            UTPageSequenceMgr.init();
        }
        if (AppInfoUtil.isMainProcess(application.getApplicationContext(), false)) {
            AnalyticsMgr.startMainProcess();
        }
    }

    public void registerWindvane() {
        WindvaneExtend.registerWindvane(mInit);
    }

    public synchronized void setAppApplicationInstance(final Application application, IUTApplication iUTApplication) {
        try {
        } catch (Throwable th) {
            Log.e(TAG, th.toString());
        }
        if (mInit4app) {
            return;
        }
        if (application != null && iUTApplication != null && application.getBaseContext() != null) {
            ClientVariables.getInstance().setContext(application.getBaseContext());
            UTAppLaunch.checkFirstLaunch(application);
            UTClientConfigMgr.getInstance().init();
            TLogExtend.registerTLog();
            AnalyticsMgr.init(application);
            initialize(application, iUTApplication, true);
            new Thread("InitSecurity") { // from class: com.ut.mini.UTAnalytics.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        Logger.m1865d(UTAnalytics.TAG, "initSecurity");
                        UnifiedSecuritySDK2.getInstance().initSecurity(application.getBaseContext());
                    } catch (Throwable th2) {
                        Logger.m1867e(null, th2, new Object[0]);
                    }
                }
            }.start();
            registerWindvane();
            mInit = true;
            mInit4app = true;
            Log.i(TAG, "setAppApplicationInstance success!!!");
            UTSystemLaunch.sendBootTime(application);
            return;
        }
        throw new IllegalArgumentException("application and callback must not be null");
    }

    public synchronized void setAppApplicationInstance4sdk(Application application, IUTApplication iUTApplication) {
        try {
        } catch (Throwable th) {
            Log.e(TAG, th.toString());
        }
        if (mInit) {
            return;
        }
        if (application != null && iUTApplication != null && application.getBaseContext() != null) {
            ClientVariables.getInstance().setContext(application.getBaseContext());
            UTAppLaunch.checkFirstLaunch(application);
            UTClientConfigMgr.getInstance().init();
            TLogExtend.registerTLog();
            AnalyticsMgr.init(application);
            initialize(application, iUTApplication, false);
            registerWindvane();
            mInit = true;
            UTSystemLaunch.sendBootTime(application);
            return;
        }
        throw new IllegalArgumentException("application and callback must not be null");
    }

    private boolean checkInit() {
        if (!AnalyticsMgr.isInit) {
            Logger.m1873w("Please call setAppApplicationInstance() before call other method", new Object[0]);
        }
        return AnalyticsMgr.isInit;
    }

    private void setRequestAuthentication(IUTRequestAuthentication iUTRequestAuthentication) {
        String appkey;
        boolean zIsEncode;
        String authcode;
        Logger.m1869i(TAG, "[setRequestAuthentication] start...", UTBuildInfo.getInstance().getFullSDKVersion(), Boolean.valueOf(AnalyticsMgr.isInit));
        if (iUTRequestAuthentication == null) {
            throw new NullPointerException("签名不能为空!");
        }
        boolean z = false;
        if (iUTRequestAuthentication instanceof UTSecurityThridRequestAuthentication) {
            UTSecurityThridRequestAuthentication uTSecurityThridRequestAuthentication = (UTSecurityThridRequestAuthentication) iUTRequestAuthentication;
            appkey = uTSecurityThridRequestAuthentication.getAppkey();
            authcode = uTSecurityThridRequestAuthentication.getAuthcode();
            zIsEncode = false;
            z = true;
        } else if (iUTRequestAuthentication instanceof UTBaseRequestAuthentication) {
            UTBaseRequestAuthentication uTBaseRequestAuthentication = (UTBaseRequestAuthentication) iUTRequestAuthentication;
            appkey = uTBaseRequestAuthentication.getAppkey();
            String appSecret = uTBaseRequestAuthentication.getAppSecret();
            zIsEncode = uTBaseRequestAuthentication.isEncode();
            authcode = appSecret;
        } else {
            throw new IllegalArgumentException("此签名方式暂不支持!请使用 UTSecuritySDKRequestAuthentication 或 UTBaseRequestAuthentication 设置签名!");
        }
        ClientVariables.getInstance().setAppKey(appkey);
        AnalyticsMgr.setRequestAuthInfo(z, zIsEncode, appkey, authcode);
    }

    private void setAppVersion(String str) {
        AnalyticsMgr.setAppVersion(str);
    }

    private void setChannel(final String str) {
        AnalyticsMgr.setChanel(str);
        try {
            AnalyticsMgr.handler.postWatingTask(new Runnable() { // from class: com.ut.mini.UTAnalytics.2
                @Override // java.lang.Runnable
                public void run() {
                    SpSetting.put(ClientVariables.getInstance().getContext(), "channel", str);
                }
            });
        } catch (Throwable unused) {
        }
    }

    private void turnOffCrashHandler() {
        UTMiniCrashHandler.getInstance().turnOff();
    }

    private void turnOnDebug() {
        AnalyticsMgr.turnOnDebug();
    }

    public void registerPlugin(UTPlugin uTPlugin) {
        UTPluginMgr.getInstance().registerPlugin(uTPlugin);
    }

    public void registerPlugin(UTPlugin uTPlugin, boolean z, List<String> list, List<String> list2) {
        UTPluginMgr.getInstance().registerPlugin(uTPlugin, z, list, list2);
    }

    public void unregisterPlugin(UTPlugin uTPlugin) {
        UTPluginMgr.getInstance().unregisterPlugin(uTPlugin);
    }

    @Deprecated
    public void updateUserAccount(String str, String str2) {
        updateUserAccount(str, str2, null);
    }

    public void updateUserAccount(String str, String str2, String str3) {
        AnalyticsMgr.updateUserAccount(str, str2, str3);
        if (StringUtils.isEmpty(str)) {
            return;
        }
        UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder("UT", 1007, str, str2, null, null);
        uTOriginalCustomHitBuilder.setProperty("_priority", "5");
        getInstance().getDefaultTracker().send(uTOriginalCustomHitBuilder.build());
    }

    public void updateUserAccount(String str, String str2, String str3, String str4) {
        AnalyticsMgr.updateUserAccount(str, str2, str3, str4);
        if (StringUtils.isEmpty(str)) {
            return;
        }
        UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder("UT", 1007, str, str2, null, null);
        uTOriginalCustomHitBuilder.setProperty("_priority", "5");
        getInstance().getDefaultTracker().send(uTOriginalCustomHitBuilder.build());
    }

    public void userRegister(String str) {
        if (!StringUtils.isEmpty(str)) {
            getDefaultTracker().send(new UTOriginalCustomHitBuilder("UT", 1006, str, null, null, null).build());
            return;
        }
        throw new IllegalArgumentException("Usernick can not be null or empty!");
    }

    public void updateSessionProperties(Map<String, String> map) {
        AnalyticsMgr.updateSessionProperties(map);
    }

    public void sessionTimeout() {
        UTTrackerListenerMgr.getInstance().sessionTimeout();
        UTTPKBiz.getInstance().sessionTimeout();
        AnalyticsMgr.setSessionProperties(new HashMap());
        AnalyticsMgr.sessionTimeout();
    }

    public void turnOffAutoPageTrack() {
        UTPageHitHelper.getInstance().turnOffAutoPageTrack();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0029 A[Catch: all -> 0x001f, TryCatch #2 {, blocks: (B:3:0x0001, B:13:0x0025, B:15:0x0029, B:17:0x0030, B:19:0x0036, B:24:0x0043, B:29:0x0051, B:30:0x0059, B:27:0x004c, B:31:0x005b, B:6:0x0010, B:7:0x0017, B:8:0x001e, B:12:0x0022), top: B:40:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b A[Catch: all -> 0x001f, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:13:0x0025, B:15:0x0029, B:17:0x0030, B:19:0x0036, B:24:0x0043, B:29:0x0051, B:30:0x0059, B:27:0x004c, B:31:0x005b, B:6:0x0010, B:7:0x0017, B:8:0x001e, B:12:0x0022), top: B:40:0x0001, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized UTTracker getDefaultTracker() throws IllegalAccessException, InstantiationException {
        Class<? extends UTTracker> subProcessUTTrackerClass;
        if (StringUtils.isEmpty(ClientVariables.getInstance().getAppKey())) {
            Log.e(TAG, "getDefaultTracker error,must call setRequestAuthentication method first");
            try {
                throw new RuntimeException("getDefaultTracker error,must call setRequestAuthentication method first");
            } catch (Exception e) {
                e.printStackTrace();
                if (this.mDefaultTracker != null) {
                }
            }
        }
        if (this.mDefaultTracker != null) {
            AbsMultiProcessAdapter multiProcessAdapter = MultiProcessManager.getMultiProcessAdapter();
            UTTracker uTTrackerNewInstance = null;
            if (multiProcessAdapter == null) {
                subProcessUTTrackerClass = null;
            } else if (multiProcessAdapter.isUiSubProcess()) {
                subProcessUTTrackerClass = multiProcessAdapter.getSubProcessUTTrackerClass();
            } else {
                subProcessUTTrackerClass = UTTracker.class;
            }
            if (subProcessUTTrackerClass == null) {
                subProcessUTTrackerClass = UTTracker.class;
            }
            try {
                uTTrackerNewInstance = subProcessUTTrackerClass.newInstance();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (uTTrackerNewInstance == null) {
                this.mDefaultTracker = new UTTracker();
            } else {
                this.mDefaultTracker = uTTrackerNewInstance;
            }
        }
        return this.mDefaultTracker;
    }

    public synchronized UTSceneTracker getUTSceneTracker() {
        try {
            if (this.mUTSceneTracker == null) {
                AbsMultiProcessAdapter multiProcessAdapter = MultiProcessManager.getMultiProcessAdapter();
                if (multiProcessAdapter != null && multiProcessAdapter.isUiSubProcess()) {
                    this.mUTSceneTracker = multiProcessAdapter.getSubProcessUTSceneTracker();
                }
                if (this.mUTSceneTracker == null) {
                    this.mUTSceneTracker = new UTSceneTracker();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mUTSceneTracker;
    }

    public synchronized UTScrollTracker getUTScrollTracker() {
        return UTScrollTracker.getInstance();
    }

    public synchronized UTTracker getTracker(String str) {
        if (!StringUtils.isEmpty(str)) {
            if (this.mTrackerMap.containsKey(str)) {
                return this.mTrackerMap.get(str);
            }
            UTTracker uTTracker = new UTTracker();
            uTTracker.setTrackId(str);
            this.mTrackerMap.put(str, uTTracker);
            return uTTracker;
        }
        throw new IllegalArgumentException("TrackId is null");
    }

    public synchronized UTTracker getTrackerByAppkey(String str) {
        if (!StringUtils.isEmpty(str)) {
            if (this.mAppkeyTrackMap.containsKey(str)) {
                return this.mAppkeyTrackMap.get(str);
            }
            UTTracker uTTracker = new UTTracker();
            uTTracker.setAppKey(str);
            this.mAppkeyTrackMap.put(str, uTTracker);
            return uTTracker;
        }
        throw new IllegalArgumentException("appkey is null");
    }

    public void transferLog(Map<String, String> map) {
        if (checkInit()) {
            AnalyticsMgr.handler.postWatingTask(createTransferLogTask(map));
        }
    }

    public void turnOnRealTimeDebug(Map<String, String> map) {
        AnalyticsMgr.turnOnRealTimeDebug(map);
    }

    public void turnOffRealTimeDebug() {
        AnalyticsMgr.turnOffRealTimeDebug();
    }

    public void setToAliyunOsPlatform() {
        ClientVariables.getInstance().setToAliyunOSPlatform();
    }

    public String getOperationHistory(int i, String str) {
        return UTOperationStack.getInstance().getOperationHistory(i, str);
    }

    public void dispatchLocalHits() {
        if (checkInit()) {
            AnalyticsMgr.handler.postWatingTask(new Runnable() { // from class: com.ut.mini.UTAnalytics.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.iAnalytics.dispatchLocalHits();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    @Deprecated
    public void saveCacheDataToLocal() {
        if (checkInit()) {
            AnalyticsMgr.handler.postWatingTask(new Runnable() { // from class: com.ut.mini.UTAnalytics.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.iAnalytics.saveCacheDataToLocal();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    public String selfCheck(String str) {
        if (!checkInit()) {
            return "local not init";
        }
        IAnalytics iAnalytics = AnalyticsMgr.iAnalytics;
        if (iAnalytics == null) {
            return "not bind remote service，waitting 10 second";
        }
        try {
            return iAnalytics.selfCheck(str);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    private Runnable createTransferLogTask(final Map<String, String> map) {
        return new Runnable() { // from class: com.ut.mini.UTAnalytics.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.iAnalytics.transferLog(map);
                } catch (Throwable unused) {
                }
            }
        };
    }
}
