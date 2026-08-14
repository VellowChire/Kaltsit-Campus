package com.taobao.monitor;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.taobao.application.common.ApmHelper;
import com.taobao.application.common.data.AppLaunchHelper;
import com.taobao.application.common.impl.AppPreferencesImpl;
import com.taobao.monitor.impl.common.ActivityManagerHook;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.common.ThreadSwitcher;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.data.battery.SensorManager;
import com.taobao.monitor.impl.data.image.PhenixLifeCycleImpl;
import com.taobao.monitor.impl.data.leave.PageLeaveCollector;
import com.taobao.monitor.impl.data.lifecycle.ActivityLifecycle;
import com.taobao.monitor.impl.data.network.NetworkLifecycleImpl;
import com.taobao.monitor.impl.data.savemode.SaveModeMonitor;
import com.taobao.monitor.impl.data.thread.LooperObserver;
import com.taobao.monitor.impl.data.visible.VisibleCollector;
import com.taobao.monitor.impl.processor.custom.PageFactory;
import com.taobao.monitor.impl.processor.global.GlobalPageProcessor;
import com.taobao.monitor.impl.processor.launcher.LauncherModelLifeCycle;
import com.taobao.monitor.impl.processor.launcher.LauncherProcessor;
import com.taobao.monitor.impl.processor.weex.WeexApmAdapterFactory;
import com.taobao.monitor.impl.trace.ActivityLifeCycleDispatcher;
import com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher;
import com.taobao.monitor.impl.trace.ApplicationLowMemoryDispatcher;
import com.taobao.monitor.impl.trace.BatteryDispatcher;
import com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.FPSDispatcher;
import com.taobao.monitor.impl.trace.FirstFrameDispatcher;
import com.taobao.monitor.impl.trace.FragmentLifecycleDispatcher;
import com.taobao.monitor.impl.trace.ImageStageDispatcher;
import com.taobao.monitor.impl.trace.LooperHeavyMsgDispatcher;
import com.taobao.monitor.impl.trace.MemoryDispatcher;
import com.taobao.monitor.impl.trace.NetworkStageDispatcher;
import com.taobao.monitor.impl.trace.PageLeaveDispatcher;
import com.taobao.monitor.impl.trace.RenderDispatcher;
import com.taobao.monitor.impl.trace.WindowEventDispatcher;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.network.UploadStorage;
import com.taobao.monitor.performance.APMAdapterFactoryProxy;
import com.taobao.monitor.performance.common.ParseUtil;
import com.taobao.monitor.procedure.PageFactoryProxy;
import com.taobao.network.lifecycle.MtopLifecycleManager;
import com.taobao.network.lifecycle.NetworkLifecycleManager;
import com.taobao.phenix.lifecycle.PhenixLifeCycleManager;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Observer;

/* JADX INFO: loaded from: classes6.dex */
public class APMLauncher {
    public static boolean init = false;
    public static boolean initLaunchType = false;
    public static List<Observer> observers = new ArrayList();
    public static final AppLaunchHelper launchHelper = new AppLaunchHelper();

    public static void init(Application application, Map<String, Object> map) {
        if (init) {
            return;
        }
        init = true;
        initParams(application, map);
        initLaunchType();
        initDispatcher();
        firstAsyncMessage();
        initLifecycle(application);
        initHookActivityManager(observers);
        ApmHelper.inject();
        initLooperObserver();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void initParams(Application application, Map<String, Object> map) {
        GlobalStats.launchStartTime = TimeUtils.currentTimeMillis();
        AppLaunchHelper appLaunchHelper = launchHelper;
        appLaunchHelper.setLaunchType("COLD");
        appLaunchHelper.setStartAppOnCreateSystemClockTime(SystemClock.uptimeMillis());
        appLaunchHelper.setStartAppOnCreateSystemTime(System.currentTimeMillis());
        GlobalStats.appLauncherStartTime = TimeUtils.currentTimeToUptime(ParseUtil.parseLong(map.get("launchStartTime"), -1L));
        ThreadSwitcher.instance().setLooper(Global.instance().handler().getLooper());
        String namespace = parseNamespace(map);
        Global.instance().setNamespace(namespace);
        UploadStorage.getInstance().setNamespace(namespace);
        SharedPreferences sp = Global.instance().getSp();
        String string = sp.getString("appVersion", "");
        String string2 = sp.getString("lastAppVersion", "");
        SharedPreferences.Editor editorEdit = sp.edit();
        if (TextUtils.isEmpty(string)) {
            GlobalStats.isFirstInstall = true;
            GlobalStats.isFirstLaunch = true;
            GlobalStats.installType = "NEW";
            editorEdit.putString("appVersion", GlobalStats.appVersion);
        } else if (!string.equals(GlobalStats.appVersion)) {
            GlobalStats.isFirstInstall = false;
            GlobalStats.isFirstLaunch = true;
            GlobalStats.installType = "UPDATE";
            editorEdit.putString("appVersion", GlobalStats.appVersion);
            editorEdit.putString("lastAppVersion", string);
            GlobalStats.lastAppVersion = string;
        } else {
            GlobalStats.isFirstInstall = false;
            GlobalStats.isFirstLaunch = false;
            GlobalStats.installType = "NONE";
            GlobalStats.lastAppVersion = string2;
            if (!TextUtils.isEmpty(string2)) {
                AppPreferencesImpl.instance().putString("lastAppVersion", string2);
            }
            GlobalStats.lastProcessStartTime = sp.getLong("lastStartProcessTime", -1L);
            appLaunchHelper.setIsFirstLaunch(GlobalStats.isFirstLaunch);
            appLaunchHelper.setIsFullNewInstall(GlobalStats.isFirstInstall);
            appLaunchHelper.setLastProcessTime(GlobalStats.lastProcessStartTime);
            AppPreferencesImpl.instance().putString("mobileModel", Build.MODEL);
            PageFactoryProxy.getInstance().setReal(new PageFactory());
            GlobalStats.contentId = application.getResources().getIdentifier("content", "id", "android");
        }
        editorEdit.apply();
        if (!TextUtils.isEmpty(string2)) {
        }
        GlobalStats.lastProcessStartTime = sp.getLong("lastStartProcessTime", -1L);
        appLaunchHelper.setIsFirstLaunch(GlobalStats.isFirstLaunch);
        appLaunchHelper.setIsFullNewInstall(GlobalStats.isFirstInstall);
        appLaunchHelper.setLastProcessTime(GlobalStats.lastProcessStartTime);
        AppPreferencesImpl.instance().putString("mobileModel", Build.MODEL);
        PageFactoryProxy.getInstance().setReal(new PageFactory());
        GlobalStats.contentId = application.getResources().getIdentifier("content", "id", "android");
    }

    public static String parseNamespace(Map<String, Object> map) {
        if (map != null) {
            GlobalStats.appVersion = ParseUtil.getSafeString(map.get("appVersion"), "unknown");
            Object obj = map.get("deviceId");
            if (obj instanceof String) {
                String strEncode = (String) obj;
                try {
                    strEncode = URLEncoder.encode(strEncode, "UTF-8");
                } catch (Exception unused) {
                }
                return "ALI_APM/" + strEncode + "/monitor/procedure";
            }
        }
        return "ALI_APM/device-id/monitor/procedure";
    }

    public static void initLaunchType() {
        if (initLaunchType) {
            return;
        }
        initLaunchType = true;
        Looper.getMainLooper().getQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.taobao.monitor.APMLauncher.1
            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                if (GlobalStats.createdPageCount != 0) {
                    return false;
                }
                LauncherProcessor.launcherType = "WARM";
                LauncherProcessor.isBackgroundLaunch = true;
                APMLauncher.launchHelper.setLaunchType("WARM");
                return false;
            }
        });
    }

    public static void initLifecycle(Application application) {
        ActivityLifecycle activityLifecycle = new ActivityLifecycle(application);
        application.registerActivityLifecycleCallbacks(activityLifecycle);
        observers.add(activityLifecycle);
    }

    public static void initWeex() {
        if (DynamicConstants.needWeex) {
            APMAdapterFactoryProxy.instance().setFactory(new WeexApmAdapterFactory());
        }
    }

    public static void initHookActivityManager(final List<Observer> list) {
        int i = Build.VERSION.SDK_INT;
        if (i <= 28 || (!"212200".equals(Global.instance().getTtid()) && i <= 30)) {
            runInMain(new Runnable() { // from class: com.taobao.monitor.APMLauncher.3
                @Override // java.lang.Runnable
                public void run() {
                    ActivityManagerHook.start(list);
                }
            });
        }
    }

    public static void runInMain(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            Global.instance().mainHandler().postAtFrontOfQueue(runnable);
        }
    }

    public static void initProcessStartTime() {
        GlobalStats.processStartTime = Process.getStartUptimeMillis();
        AppLaunchHelper appLaunchHelper = launchHelper;
        appLaunchHelper.setStartProcessSystemTime(System.currentTimeMillis() - (SystemClock.uptimeMillis() - GlobalStats.processStartTime));
        appLaunchHelper.setStartProcessSystemClockTime(GlobalStats.processStartTime);
    }

    public static void initOppoCPUResource() {
        GlobalStats.oppoCPUResource = System.getProperty("oppoCPUResource", "false");
    }

    public static void firstAsyncMessage() {
        Global.instance().handler().post(new Runnable() { // from class: com.taobao.monitor.APMLauncher.4
            @Override // java.lang.Runnable
            public void run() {
                APMLauncher.initDeferrableDispatcher();
                APMLauncher.initOppoCPUResource();
                APMLauncher.initWeex();
                APMLauncher.initProcessStartTime();
            }
        });
    }

    public static void initDispatcher() {
        DispatcherManager.addDispatcher("APPLICATION_LOW_MEMORY_DISPATCHER", new ApplicationLowMemoryDispatcher());
        ApplicationBackgroundChangedDispatcher applicationBackgroundChangedDispatcher = new ApplicationBackgroundChangedDispatcher();
        DispatcherManager.addDispatcher("APPLICATION_BACKGROUND_CHANGED_DISPATCHER", applicationBackgroundChangedDispatcher);
        DispatcherManager.addDispatcher("PAGE_FIRST_FRAME_DISPATCHER", new FirstFrameDispatcher());
        DispatcherManager.addDispatcher("ACTIVITY_FPS_DISPATCHER", new FPSDispatcher());
        DispatcherManager.addDispatcher("WINDOW_EVENT_DISPATCHER", new WindowEventDispatcher());
        DispatcherManager.addDispatcher("PAGE_RENDER_DISPATCHER", new RenderDispatcher());
        DispatcherManager.addDispatcher("PAGE_LEAVE_DISPATCHER", new PageLeaveDispatcher());
        ActivityLifeCycleDispatcher activityLifeCycleDispatcher = new ActivityLifeCycleDispatcher();
        activityLifeCycleDispatcher.addListener(new LauncherModelLifeCycle());
        DispatcherManager.addDispatcher("ACTIVITY_LIFECYCLE_DISPATCHER", activityLifeCycleDispatcher);
        DispatcherManager.addDispatcher("FRAGMENT_LIFECYCLE_DISPATCHER", new FragmentLifecycleDispatcher());
        CustomPageLifecycleDispatcher customPageLifecycleDispatcher = new CustomPageLifecycleDispatcher();
        customPageLifecycleDispatcher.addListener(new PageLeaveCollector());
        customPageLifecycleDispatcher.addListener(new VisibleCollector());
        DispatcherManager.addDispatcher("CUSTOM_PAGE_LIFECYCLE_DISPATCHER", customPageLifecycleDispatcher);
        DispatcherManager.addDispatcher("IMAGE_STAGE_DISPATCHER", new ImageStageDispatcher());
        PhenixLifeCycleManager.instance().addLifeCycle(new PhenixLifeCycleImpl());
        DispatcherManager.addDispatcher("NETWORK_STAGE_DISPATCHER", new NetworkStageDispatcher());
        NetworkLifecycleManager.instance().setLifecycle(new NetworkLifecycleImpl());
        MtopLifecycleManager.instance().setLifecycle(new NetworkLifecycleImpl());
        DispatcherManager.addDispatcher("LOOPER_HEAVY_MSG_DISPATCHER", new LooperHeavyMsgDispatcher());
        BatteryDispatcher batteryDispatcher = new BatteryDispatcher();
        DispatcherManager.addDispatcher("BATTERY_DISPATCHER", batteryDispatcher);
        SensorManager.setBatteryDispatcher(batteryDispatcher);
        GlobalPageProcessor globalPageProcessor = new GlobalPageProcessor();
        applicationBackgroundChangedDispatcher.addListener(globalPageProcessor);
        customPageLifecycleDispatcher.addListener(globalPageProcessor);
        batteryDispatcher.addListener(globalPageProcessor);
    }

    public static void initDeferrableDispatcher() {
        DispatcherManager.addDispatcher("CLOCKED_MEMORY_DISPATCHER", new MemoryDispatcher());
        new SaveModeMonitor();
    }

    public static void initLooperObserver() {
        if (Build.VERSION.SDK_INT >= 29 && DynamicConstants.needLooperObserver) {
            LooperObserver.init();
        }
    }
}
