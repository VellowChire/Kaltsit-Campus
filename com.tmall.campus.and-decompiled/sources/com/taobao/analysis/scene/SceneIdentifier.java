package com.taobao.analysis.scene;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.util.ALog;
import com.ali.alihadeviceevaluator.AliHardware;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.taobao.analysis.abtest.ABTestCenter;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.monitor.JankContinuousMonitor;
import com.taobao.analysis.util.Switcher;
import com.taobao.android.launcher.common.LauncherParam;
import com.taobao.application.common.Apm$OnActivityLifecycleCallbacks;
import com.taobao.application.common.Apm$OnAppLaunchListener;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IApmEventListener;
import com.taobao.application.common.IAppPreferences;
import com.taobao.augecore.AugeSdkManager;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class SceneIdentifier {
    private static final String ACTION_HOMEPAGE_EXIT_BY_TWO_CLICK = "HOMEPAGE_EXIT_BY_TWO_CLICK";
    public static final int DEVICE_LEVEL_HIGH = 1;
    public static final int DEVICE_LEVEL_LOW = 3;
    public static final int DEVICE_LEVEL_MID = 2;
    public static final int DEVICE_LEVEL_UNKNOWN = 0;
    public static final String PAGE_WELCOME = "com.taobao.tao.welcome.Welcome";
    public static final String TAG = "falco.SceneIdentifier";
    private static final String TAG_FIRST_LAUNCH = "isFirstLaunch";
    private static final String TAG_NEW_INSTALL = "isFullNewInstall";
    public static final int TYPE_COVER_LAUNCH = 2;
    public static final int TYPE_FULL_NEW_LAUNCH = 1;
    public static final int TYPE_HOT_LAUNCH = 3;
    public static final int TYPE_LUANCH_UNKNOWN = -1;
    public static final int TYPE_NORMAL_COLD_LAUNCH = 0;
    public static final int USER_TYPE_INNER = 1;
    public static final int USER_TYPE_NORMAL = 0;
    public static final int USER_TYPE_VIP = 2;
    private static volatile long appLaunchTime = 0;
    private static String bgType = null;
    private static volatile String currentPageName = "com.taobao.tao.welcome.Welcome";
    private static volatile int deviceLevel = 0;
    private static volatile long homeCreateTime = 0;
    private static long homeFragmentCreateTime = 0;
    private static volatile boolean isBackground = false;
    private static volatile Boolean isFromExternal = null;
    private static volatile Boolean isGrayVersion = null;
    private static Field isLauncherStartField = null;
    private static boolean isLinkManagerValid = false;
    private static boolean isTbMainValid = false;
    private static Field jumpUrlField = null;
    private static volatile long landingCompletionTime = 0;
    private static volatile long landingCreateTime = 0;
    private static Field landingUrlField = null;
    private static volatile long lastLaunchTime = 0;
    private static long launchPicEndTime = 0;
    private static Class linkMangerClazz = null;
    private static volatile long pageCreateTime = 0;
    private static volatile long pageResumeTime = 0;
    private static volatile String processName = null;
    private static volatile long processStartTime = 0;
    private static final BroadcastReceiver receiver;
    private static volatile int startType = -1;
    private static Class tbMainClazz;
    private static Method tbMainMethod;
    private static List<String> landingWhiteList = new ArrayList();
    private static volatile boolean isLandingFinished = false;
    private static AtomicBoolean isApmInited = new AtomicBoolean(false);
    private static CopyOnWriteArraySet<LifecycleListener> listeners = new CopyOnWriteArraySet<>();
    private static AtomicBoolean contextInitialize = new AtomicBoolean(false);
    private static volatile int userType = 0;
    private static volatile int processId = -1;

    public interface LifecycleListener {
        void background();

        void foreground();
    }

    static {
        try {
            linkMangerClazz = Class.forName("com.taobao.linkmanager.AfcLifeCycleCenter");
            landingWhiteList.add("com.taobao.search.sf.MainSearchResultActivity");
            landingWhiteList.add("com.taobao.browser.BrowserActivity");
            landingWhiteList.add("com.taobao.android.detail.wrapper.activity.DetailActivity");
            landingWhiteList.add("com.taobao.order.detail.ui.OrderDetailActivity");
            landingWhiteList.add("com.taobao.message.accounts.activity.AccountActivity");
            landingWhiteList.add("com.taobao.android.shop.activity.ShopHomePageActivity");
            landingWhiteList.add("com.taobao.weex.WXActivity");
            landingWhiteList.add("com.taobao.android.trade.cart.CartActivity");
            isLinkManagerValid = true;
        } catch (Exception e) {
            ALog.m355e("falco.SceneIdentifier", "AfcLifeCycleCenter not support.", null, e, new Object[0]);
            isLinkManagerValid = false;
        }
        try {
            Class<?> cls = Class.forName("com.taobao.tao.TBMainHost");
            tbMainClazz = cls;
            tbMainMethod = cls.getDeclaredMethod("fromActivity", Activity.class);
            isTbMainValid = true;
        } catch (Exception e2) {
            ALog.m355e("falco.SceneIdentifier", "TBMainHost not support.", null, e2, new Object[0]);
            isTbMainValid = false;
        }
        checkApmInitStatus();
        receiver = new BroadcastReceiver() { // from class: com.taobao.analysis.scene.SceneIdentifier.4
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (SceneIdentifier.ACTION_HOMEPAGE_EXIT_BY_TWO_CLICK.equals(intent.getAction())) {
                    String unused = SceneIdentifier.bgType = C3793d.f5690u;
                }
            }
        };
    }

    public static boolean isUrlLaunch() {
        isFromExternal = Boolean.valueOf(updateUrlLaunch());
        return isFromExternal.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean updateUrlLaunch() {
        if (!isLinkManagerValid) {
            return false;
        }
        try {
            if (isLauncherStartField == null) {
                isLauncherStartField = linkMangerClazz.getField("isLauncherStart");
            }
            return !isLauncherStartField.getBoolean(linkMangerClazz);
        } catch (Exception unused) {
            ALog.m356e("falco.SceneIdentifier", "isUrlLaunch failed.", null, new Object[0]);
            return false;
        }
    }

    public static int getStartType() {
        if (!checkApmInitStatus()) {
            return -1;
        }
        int i = startType;
        if (i != -1) {
            return i;
        }
        IAppPreferences appPreferences = ApmManager.getAppPreferences();
        boolean z = appPreferences.getBoolean(TAG_NEW_INSTALL, false);
        if (z) {
            i = 1;
        } else {
            boolean z2 = appPreferences.getBoolean(TAG_FIRST_LAUNCH, false);
            if (z || !z2) {
                String string = appPreferences.getString("launchType", "COLD");
                if (!z && !z2 && "COLD".equalsIgnoreCase(string)) {
                    i = 0;
                } else if ("HOT".equalsIgnoreCase(string)) {
                    i = 3;
                }
            } else {
                i = 2;
            }
        }
        startType = i;
        return i;
    }

    public static long getAppLaunchTime() {
        if (!checkApmInitStatus()) {
            return 0L;
        }
        long j = appLaunchTime;
        if (j != 0) {
            return j;
        }
        long j2 = ApmManager.getAppPreferences().getLong("startProcessSystemTime", 0L);
        appLaunchTime = j2;
        return j2;
    }

    public static long getLastLaunchTime() {
        if (!checkApmInitStatus()) {
            return 0L;
        }
        long j = lastLaunchTime;
        if (j != 0) {
            return j;
        }
        long j2 = ApmManager.getAppPreferences().getLong("lastStartProcessTime", 0L);
        lastLaunchTime = j2;
        return j2;
    }

    public static int getDeviceLevel() {
        if (deviceLevel != 0) {
            return deviceLevel;
        }
        int deviceLevel2 = AliHardware.getDeviceLevel();
        if (deviceLevel2 == 0) {
            deviceLevel = 1;
        } else if (deviceLevel2 == 1) {
            deviceLevel = 2;
        } else if (deviceLevel2 == 2) {
            deviceLevel = 3;
        } else {
            deviceLevel = 0;
        }
        ALog.m356e("falco.SceneIdentifier", "[getDeviceLevel]", null, "hardwareLevel", Integer.valueOf(deviceLevel2), "deviceLevel", Integer.valueOf(deviceLevel));
        return deviceLevel;
    }

    public static long getHomeCreateTime() {
        if (checkApmInitStatus()) {
            return homeCreateTime;
        }
        return 0L;
    }

    public static long getHomeFragmentCreateTime() {
        return homeFragmentCreateTime;
    }

    public static String getCurrentPageName() {
        if (!checkApmInitStatus()) {
            return PAGE_WELCOME;
        }
        return currentPageName;
    }

    public static String getCurrentPageNameWithFragment() {
        if (!checkApmInitStatus()) {
            return PAGE_WELCOME;
        }
        IAppPreferences appPreferences = ApmManager.getAppPreferences();
        if (appPreferences != null) {
            String string = appPreferences.getString("currFragmentName", null);
            if (!TextUtils.isEmpty(string)) {
                return currentPageName + "_" + string;
            }
        }
        return currentPageName;
    }

    public static String getCurrentPageUrl() {
        IAppPreferences appPreferences;
        if (!checkApmInitStatus() || (appPreferences = ApmManager.getAppPreferences()) == null) {
            return null;
        }
        String string = appPreferences.getString("currActivitySchemaUrl", null);
        if (Switcher.isFullTraceEnable()) {
            Log.e("falco.SceneIdentifier", "getCurrentPageUrl=" + string);
        }
        return string;
    }

    public static boolean isAppBackground() {
        if (checkApmInitStatus()) {
            return isBackground;
        }
        return false;
    }

    public static long getPageResumeTime() {
        if (checkApmInitStatus()) {
            return pageResumeTime;
        }
        return 0L;
    }

    public static long getPageCreateTime() {
        if (checkApmInitStatus()) {
            return pageCreateTime;
        }
        return 0L;
    }

    public static String getBucketInfo() {
        return ABTestCenter.getTBSpeedBucket();
    }

    public static String getLandingUrl() {
        if (!isLinkManagerValid) {
            return null;
        }
        try {
            if (landingUrlField == null) {
                landingUrlField = linkMangerClazz.getField("landingUrl");
            }
            return (String) landingUrlField.get(linkMangerClazz);
        } catch (Exception e) {
            ALog.m355e("falco.SceneIdentifier", "getLandingUrl failed.", null, e, new Object[0]);
            return null;
        }
    }

    public static long getLandingCreateTime() {
        if (checkApmInitStatus()) {
            return landingCreateTime;
        }
        return 0L;
    }

    public static long getLandingCompletionTime() {
        if (checkApmInitStatus()) {
            return landingCompletionTime;
        }
        return 0L;
    }

    public static String getJumpUrl() {
        if (!isLinkManagerValid) {
            return null;
        }
        try {
            if (jumpUrlField == null) {
                jumpUrlField = linkMangerClazz.getField("jumpUrl");
            }
            return (String) jumpUrlField.get(linkMangerClazz);
        } catch (Exception e) {
            ALog.m355e("falco.SceneIdentifier", "getJumpUrl failed.", null, e, new Object[0]);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isLandingActivity(Activity activity) {
        String name = activity.getClass().getName();
        if (!"com.taobao.browser.BrowserActivity".equals(name)) {
            return landingWhiteList.contains(name) || isTbMain(activity);
        }
        Intent intent = activity.getIntent();
        if (intent != null) {
            String dataString = intent.getDataString();
            if (!TextUtils.isEmpty(dataString) && dataString.contains("s.click.taobao.com")) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isTbMain(Activity activity) {
        if (!isTbMainValid) {
            return false;
        }
        try {
            return tbMainMethod.invoke(tbMainClazz, activity) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean checkApmInitStatus() {
        if (ApmManager.getAppPreferences() == IAppPreferences.DEFAULT) {
            return false;
        }
        if (isApmInited.compareAndSet(false, true)) {
            ApmManager.addActivityLifecycle(new Apm$OnActivityLifecycleCallbacks() { // from class: com.taobao.analysis.scene.SceneIdentifier.1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                    if (activity != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long unused = SceneIdentifier.pageCreateTime = jCurrentTimeMillis;
                        String unused2 = SceneIdentifier.currentPageName = activity.getLocalClassName();
                        FullTraceAnalysis.getInstance().log(null, "fulltrace", "pageIn", SceneIdentifier.currentPageName);
                        if (SceneIdentifier.isTbMain(activity)) {
                            long unused3 = SceneIdentifier.homeCreateTime = jCurrentTimeMillis;
                            if (Switcher.isFullTraceEnable()) {
                                Log.e("falco.SceneIdentifier", "homeActivityCreate=" + SceneIdentifier.homeCreateTime);
                            }
                        }
                        if (!SceneIdentifier.isLandingFinished && SceneIdentifier.isLandingActivity(activity)) {
                            long unused4 = SceneIdentifier.landingCreateTime = jCurrentTimeMillis;
                        }
                        JankContinuousMonitor.getInstance().createPage(SceneIdentifier.currentPageName);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    if (activity != null) {
                        String localClassName = activity.getLocalClassName();
                        if (SceneIdentifier.currentPageName == null || !SceneIdentifier.currentPageName.equals(localClassName)) {
                            String unused = SceneIdentifier.currentPageName = localClassName;
                            long unused2 = SceneIdentifier.pageResumeTime = System.currentTimeMillis();
                            FullTraceAnalysis.getInstance().log(null, "fulltrace", "pageIn", SceneIdentifier.currentPageName);
                        } else {
                            String unused3 = SceneIdentifier.currentPageName = localClassName;
                            long unused4 = SceneIdentifier.pageResumeTime = System.currentTimeMillis();
                        }
                        JankContinuousMonitor.getInstance().enterPage(localClassName, SceneIdentifier.getCurrentPageUrl());
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                    if (activity != null) {
                        JankContinuousMonitor.getInstance().exitPage(activity.getLocalClassName());
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    if (activity != null) {
                        JankContinuousMonitor.getInstance().destroyPage(activity.getLocalClassName());
                    }
                }
            }, true);
            ApmManager.addAppLaunchListener(new Apm$OnAppLaunchListener() { // from class: com.taobao.analysis.scene.SceneIdentifier.2
                @Override // com.taobao.application.common.IAppLaunchListener
                public void onLaunchChanged(int i, int i2) {
                    int i3 = SceneIdentifier.startType;
                    if (i == 1 && i3 != 3) {
                        long unused = SceneIdentifier.appLaunchTime = System.currentTimeMillis();
                        int unused2 = SceneIdentifier.startType = 3;
                        Boolean unused3 = SceneIdentifier.isFromExternal = Boolean.valueOf(SceneIdentifier.updateUrlLaunch());
                    }
                    if (i2 == 0) {
                        boolean unused4 = SceneIdentifier.isLandingFinished = false;
                        if (Switcher.isFullTraceEnable()) {
                            Log.e("falco.SceneIdentifier", "LAUNCH_DRAW_START=" + System.currentTimeMillis());
                            return;
                        }
                        return;
                    }
                    if (i2 == 1) {
                        if (Switcher.isFullTraceEnable()) {
                            Log.e("falco.SceneIdentifier", "LAUNCH_VISIBLE=" + System.currentTimeMillis());
                            return;
                        }
                        return;
                    }
                    if (i2 == 2) {
                        if (Switcher.isFullTraceEnable()) {
                            Log.e("falco.SceneIdentifier", "LAUNCH_INTERACTIVE=" + System.currentTimeMillis());
                            return;
                        }
                        return;
                    }
                    if (i2 == 3) {
                        if (Switcher.isFullTraceEnable()) {
                            Log.e("falco.SceneIdentifier", "LAUNCH_SKI_INTERACTIVE=" + System.currentTimeMillis());
                            return;
                        }
                        return;
                    }
                    if (i2 != 4) {
                        return;
                    }
                    boolean unused5 = SceneIdentifier.isLandingFinished = true;
                    long unused6 = SceneIdentifier.landingCompletionTime = System.currentTimeMillis();
                    if (Switcher.isFullTraceEnable()) {
                        Log.e("falco.SceneIdentifier", "LAUNCH_COMPLETED=" + System.currentTimeMillis());
                    }
                }
            });
            ApmManager.addApmEventListener(new IApmEventListener() { // from class: com.taobao.analysis.scene.SceneIdentifier.3
                @Override // com.taobao.application.common.IApmEventListener
                public void onEvent(int i) {
                    if (i == 1) {
                        boolean unused = SceneIdentifier.isBackground = true;
                        SceneIdentifier.notifyLifecycleListener(true);
                    } else if (i == 2) {
                        boolean unused2 = SceneIdentifier.isBackground = false;
                        String unused3 = SceneIdentifier.bgType = null;
                        SceneIdentifier.notifyLifecycleListener(false);
                    }
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notifyLifecycleListener(boolean z) {
        for (LifecycleListener lifecycleListener : listeners) {
            if (z) {
                try {
                    lifecycleListener.background();
                } catch (Exception e) {
                    ALog.m355e("falco.SceneIdentifier", "notifyListener exception.", null, e, new Object[0]);
                }
            } else {
                lifecycleListener.foreground();
            }
        }
    }

    public static void registerLifecycleListener(LifecycleListener lifecycleListener) {
        if (lifecycleListener != null) {
            listeners.add(lifecycleListener);
        }
    }

    public static void unregisterLifecycleListener(LifecycleListener lifecycleListener) {
        listeners.remove(lifecycleListener);
    }

    public static String getBgType() {
        if (isBackground) {
            return bgType;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0031, code lost:
    
        if (com.taobao.android.ab.api.ABGlobal.isFeatureOpened(r4, "taobao", "tbspeed", "home_local_broadcast_optimize") != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void setContext(Context context) {
        IntentFilter intentFilter;
        if (context == null || !contextInitialize.compareAndSet(false, true)) {
            return;
        }
        setUserType(context);
        intentFilter = new IntentFilter();
        intentFilter.addAction(ACTION_HOMEPAGE_EXIT_BY_TWO_CLICK);
        try {
            if ((context.getApplicationInfo().flags & 2) != 0) {
            }
            LocalBroadcastManager.getInstance(context).registerReceiver(receiver, intentFilter);
            return;
        } catch (Throwable unused) {
        }
        context.registerReceiver(receiver, intentFilter);
    }

    public static boolean isLaunchFinished() {
        return isLandingFinished;
    }

    public static long getLaunchFinishTime() {
        return landingCompletionTime;
    }

    public static void setLaunchPicEndTime(long j) {
        if (Switcher.isFullTraceEnable()) {
            Log.e("falco.SceneIdentifier", "pictureEnd=" + j);
            if (homeFragmentCreateTime != 0) {
                Log.e("falco.SceneIdentifier", "picDuration=" + (j - homeFragmentCreateTime));
            }
        }
        launchPicEndTime = j;
    }

    public static int getUserType() {
        return userType;
    }

    private static void setUserType(Context context) {
        if (context == null) {
            return;
        }
        try {
            userType = context.getSharedPreferences("DiagnoseSP", 0).getInt("user_type", 0);
            ALog.m356e("falco.SceneIdentifier", "[setUserType]", null, "userType", Integer.valueOf(userType));
        } catch (Exception e) {
            userType = 0;
            ALog.m355e("falco.SceneIdentifier", "[setUserType]failed.", null, e, new Object[0]);
        }
    }

    public static int getProcessId() {
        if (processId != -1) {
            return processId;
        }
        processId = Process.myPid();
        return processId;
    }

    public static long getProcessStartTime() {
        checkApmInitStatus();
        long j = processStartTime;
        if (j != 0) {
            return j;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - (SystemClock.uptimeMillis() - Process.getStartUptimeMillis());
        processStartTime = jCurrentTimeMillis;
        return jCurrentTimeMillis;
    }

    @SuppressLint({"PrivateApi", "DiscouragedPrivateApi"})
    public static String getProcessName() {
        if (processName != null) {
            return processName;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            processName = Application.getProcessName();
        } else {
            try {
                Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", new Class[0]);
                declaredMethod.setAccessible(true);
                processName = (String) declaredMethod.invoke(null, new Object[0]);
            } catch (Exception unused) {
                processName = GlobalAppRuntimeInfo.getCurrentProcess();
            }
        }
        return processName;
    }

    public static String getInstallType() {
        boolean z = ApmManager.getAppPreferences().getBoolean(TAG_NEW_INSTALL, false);
        boolean z2 = ApmManager.getAppPreferences().getBoolean(TAG_FIRST_LAUNCH, false);
        if (z) {
            return "NEW";
        }
        if (z2) {
            return "UPDATE";
        }
        return "NONE";
    }

    public static boolean isGrayVersion() {
        if (isGrayVersion == null) {
            String str = (String) LauncherParam.getParam("appVersion", (Object) null);
            if (TextUtils.isEmpty(str)) {
                isGrayVersion = Boolean.FALSE;
            } else {
                String[] strArrSplit = str.split("\\.");
                isGrayVersion = Boolean.valueOf(strArrSplit != null && strArrSplit.length == 4);
            }
        }
        return isGrayVersion.booleanValue();
    }

    public static boolean isLowBuyer() {
        try {
            return AugeSdkManager.instance().isLowBuyer();
        } catch (Throwable unused) {
            return false;
        }
    }
}
