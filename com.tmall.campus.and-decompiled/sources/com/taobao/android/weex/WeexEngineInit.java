package com.taobao.android.weex;

import android.app.Application;
import android.content.pm.ApplicationInfo;
import android.os.AsyncTask;
import android.os.Build;
import androidx.annotation.RestrictTo;
import com.taobao.android.alimuise.MUSHttpAdapter;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.android.weex.bridge.WeexPlatformCommonBridge;
import com.taobao.android.weex.bridge.WeexPlatformInstanceBridge;
import com.taobao.android.weex.bridge.WeexPlatformThreadBridge;
import com.taobao.android.weex.ext.WeexApmExtendImpl;
import com.taobao.android.weex.ext.WeexUnicornExtendImpl;
import com.taobao.android.weex.instance.WeexDOMInstance;
import com.taobao.android.weex.module.WeexModuleInterfaceImpl;
import com.taobao.android.weex.module.WeexModuleManager;
import com.taobao.android.weex.musadapter.MUSDKAdapterInstance;
import com.taobao.android.weex.musadapter.NativeInvokeHelperAdapter;
import com.taobao.android.weex.util.CDataOutputStream;
import com.taobao.android.weex.util.WeexInstanceChecker;
import com.taobao.android.weex.util.WeexUrlUtil;
import com.taobao.android.weex.util.WeexValuePack;
import com.taobao.android.weex.west.WestPageModule;
import com.taobao.android.weex_framework.MUSContext;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.MUSInstanceConfig;
import com.taobao.android.weex_framework.jni.MUSCommonNativeBridge;
import com.taobao.android.weex_framework.module.builtin.WXAppMonitorModule;
import com.taobao.android.weex_framework.module.builtin.WXAudioModule;
import com.taobao.android.weex_framework.module.builtin.WXDevModule;
import com.taobao.android.weex_framework.module.builtin.WXDomModule;
import com.taobao.android.weex_framework.module.builtin.WXLocalStorageModule;
import com.taobao.android.weex_framework.module.builtin.WXModuleAdapterUtil;
import com.taobao.android.weex_framework.module.builtin.WXNativeApiModule;
import com.taobao.android.weex_framework.module.builtin.WXNavigatorModule;
import com.taobao.android.weex_framework.module.builtin.WXSessionStorageModule;
import com.taobao.android.weex_framework.module.builtin.WXStorageModule;
import com.taobao.android.weex_framework.module.builtin.WXWindowModule;
import com.taobao.android.weex_framework.module.builtin.stream.WXStreamModule;
import com.taobao.android.weex_framework.p1469ui.GestureConsumptionTouchListener;
import com.taobao.android.weex_framework.performance.WMInstanceApm;
import com.taobao.android.weex_framework.pool.thread.MUSWorkManager;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.MUSSizeUtil;
import com.taobao.android.weex_framework.util.MUSViewUtil;
import com.taobao.android.weex_framework.util.RunnableEx;
import com.taobao.android.weex_framework.util.WeexTracing;
import com.taobao.zcache.ZCache;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexEngineInit {
    private static boolean sFrameworkInitDone = false;
    private static boolean sUIKitInitDone = false;
    private static boolean sUnicornInitDone = false;
    private static volatile boolean sZCacheAccessInit = false;
    private static volatile int sZCacheAccessRetry;

    public static synchronized void initWeexFramework(Application application) {
        try {
            if (sFrameworkInitDone) {
                return;
            }
            sFrameworkInitDone = true;
            WeexTracing.sysTraceBegin("WeexEngineInit.initWeexFramework");
            boolean zIsDebuggable = MUSEnvironment.isDebuggable();
            MUSLog.setOpen(zIsDebuggable);
            WeexTracing.sysTraceBegin("WeexRVLogInit");
            RVLLog.setup(application);
            WeexTracing.sysTraceEnd();
            WeexTracing.sysTraceBegin("WeexLoadSo");
            MUSCommonNativeBridge.loadSo();
            WeexTracing.sysTraceEnd();
            WeexTracing.sysTraceBegin("SOInitAfterSDKLoad");
            WeexPlatformCommonBridge.initAfterSDKLoad();
            WeexTracing.sysTraceEnd();
            WeexTracing.sysTraceBegin("WeexRegisterModule");
            registerInnerModule();
            WeexTracing.sysTraceEnd();
            if (zIsDebuggable) {
                WeexInstanceChecker.getInstance();
            }
            preloadAfterInit();
            WeexTracing.sysTraceEnd();
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void initUnicorn(Application application) {
        if (sUnicornInitDone) {
            return;
        }
        sUnicornInitDone = true;
        WeexTracing.sysTraceBegin("WeexEngineInit.initUnicorn");
        WeexTracing.sysTraceEnd();
    }

    public static void initUIKit(Application application) {
        if (sUIKitInitDone) {
            return;
        }
        sUIKitInitDone = true;
        updateTarget30(application);
    }

    public static void registerZCacheAccessApi() {
        if (sZCacheAccessInit) {
            return;
        }
        int i = sZCacheAccessRetry;
        sZCacheAccessRetry = i + 1;
        if (i > 5) {
            sZCacheAccessInit = true;
            return;
        }
        try {
            long accessAPI = ZCache.getAccessAPI();
            if (accessAPI != 0) {
                WeexPlatformCommonBridge.registerZCacheAPI(accessAPI);
                sZCacheAccessInit = true;
            }
        } catch (Throwable th) {
            if ((th instanceof NoClassDefFoundError) || (th instanceof NoSuchMethodError)) {
                sZCacheAccessInit = true;
                MUSLog.m78525e("WeexZCacheInit", "register getAccessAPI error");
            } else {
                MUSLog.m78526e("WeexZCacheInit", "register getAccessAPI error", th);
            }
        }
    }

    public static void registerInnerModule() {
        WeexModuleManager.registerInnerModule(AtomString.ATOM_EXT_window, WXWindowModule.class);
        WeexModuleManager.registerInnerModule(WXStreamModule.MODULE_NAME, WXStreamModule.class);
        WeexModuleManager.registerInnerModule("@mus-module/stream", WXStreamModule.class);
        WeexModuleManager.registerInnerModule(WXDomModule.NAME, WXDomModule.class);
        WeexModuleManager.registerInnerModule(WXDevModule.NAME, WXDevModule.class);
        WeexModuleManager.registerInnerModule("sessionStorage", WXSessionStorageModule.class);
        WeexModuleManager.registerInnerModule(WXLocalStorageModule.NAME, WXLocalStorageModule.class);
        WeexModuleManager.registerInnerModule(WXStorageModule.NAME, WXStorageModule.class);
        WeexModuleManager.registerInnerModule("MUSAppMonitor", WXAppMonitorModule.class);
        WeexModuleManager.registerInnerModule("navigator", WXNavigatorModule.class);
        WeexModuleManager.registerInnerModule(WXModuleAdapterUtil.LOG_TAG, WXNativeApiModule.class);
        WeexModuleManager.registerInnerModule("audio", WXAudioModule.class);
        WeexFactory.engine().registerModule(WestPageModule.NAME, WestPageModule.class);
    }

    public static void preloadBeforeInit() {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new RunnableEx() { // from class: com.taobao.android.weex.WeexEngineInit.1
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WeexTracing.sysTraceBegin("WeexPreInitAsync");
                MUSWorkManager.getInstance().preInitThread();
                WeexDOMInstance.preloadClass();
                MUSHttpAdapter.preloadClass();
                MUSDKAdapterInstance.preloadClass();
                NativeInvokeHelperAdapter.preloadClass();
                MUSContext.preloadClass();
                MUSInstanceConfig.preloadClass();
                MUSInstanceConfig.MUSRenderType.preloadClass();
                MUSInstanceConfig.RenderMode.preloadClass();
                WeexUrlUtil.preloadClass();
                WeexInstanceInit.preloadClass();
                WeexModuleInterfaceImpl.preloadClass();
                WeexInstanceStatus.preloadClass();
                MUSViewUtil.preloadClass();
                MUSSizeUtil.preloadClass();
                WeexValueImpl.preloadClass();
                WeexPlatformInstanceBridge.preloadClass();
                WeexPlatformThreadBridge.preloadClass();
                WeexValuePack.preloadClass();
                CDataOutputStream.preloadClass();
                WeexApmExtendImpl.preloadClass();
                WeexUnicornExtendImpl.preloadClass();
                WMInstanceApm.preloadClass();
                GestureConsumptionTouchListener.preloadClass();
                WeexTracing.sysTraceEnd();
            }
        });
    }

    private static void preloadAfterInit() {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new RunnableEx() { // from class: com.taobao.android.weex.WeexEngineInit.2
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WeexTracing.sysTraceBegin("WeexPostInitAsync");
                WeexTracing.sysTraceEnd();
            }
        });
    }

    private static void updateTarget30(Application application) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        ApplicationInfo applicationInfo = application.getApplicationInfo();
        MUSEnvironment.sTarget30 = applicationInfo != null && applicationInfo.targetSdkVersion >= 30;
    }
}
