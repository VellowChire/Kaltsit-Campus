package com.taobao.android.weex;

import android.app.Application;
import android.os.AsyncTask;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.android.weex.WeexEngine;
import com.taobao.android.weex.util.WeexAppMonitor;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.module.builtin.WXDomModule;
import com.taobao.android.weex_framework.pool.thread.HandlerThreadEx;
import com.taobao.android.weex_framework.pool.thread.MUSWorkManager;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.RunnableEx;
import com.taobao.android.weex_framework.util.WeexConfigUtil;
import com.taobao.android.weex_framework.util.WeexTracing;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexLoader {
    private static volatile boolean sCommit = false;
    private static volatile boolean sUIKitInitDone = false;
    private static volatile Throwable sUIKitInitError = null;
    private static volatile boolean sUnicornInitDone = false;
    private static volatile Throwable sUnicornInitError = null;
    private static volatile boolean sWeexFrameworkInitDone = false;
    private static volatile Throwable sWeexFrameworkInitError;
    private static final Object sUnicornLock = new Object();
    private static final Object sUIKitLock = new Object();
    private static final Object sWeexFrameworkLock = new Object();
    private static Boolean mEnableSPPrintException = Boolean.FALSE;

    public static long ensureInitUnicorn(@NonNull Application application) {
        if (sUnicornInitDone) {
            return 0L;
        }
        synchronized (sUnicornLock) {
            try {
                if (sUnicornInitDone) {
                    return 0L;
                }
                ensureInitWeexFramework(application);
                long jUptimeMillis = SystemClock.uptimeMillis();
                initUnicornInternal(application);
                sUnicornInitDone = true;
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                MUSLog.m78525e("WeexInit", "InitUnicornDone: " + jUptimeMillis2);
                return jUptimeMillis2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static long ensureInitUIKit(@NonNull Application application) {
        if (sUIKitInitDone) {
            return 0L;
        }
        synchronized (sUIKitLock) {
            try {
                if (sUIKitInitDone) {
                    return 0L;
                }
                ensureInitWeexFramework(application);
                long jUptimeMillis = SystemClock.uptimeMillis();
                initUIKitInternal(application);
                sUIKitInitDone = true;
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                MUSLog.m78525e("WeexInit", "InitUIKitDone: " + jUptimeMillis2);
                return jUptimeMillis2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long ensureInitWeexFramework(@NonNull Application application) {
        if (sWeexFrameworkInitDone) {
            return 0L;
        }
        synchronized (sWeexFrameworkLock) {
            try {
                if (sWeexFrameworkInitDone) {
                    return 0L;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                initWeexFrameworkInternal(application);
                sWeexFrameworkInitDone = true;
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                MUSLog.m78525e("WeexInit", "InitWeexFrameworkDone: " + jUptimeMillis2);
                return jUptimeMillis2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean isInitDone(@Nullable WeexInstanceMode weexInstanceMode) {
        if (weexInstanceMode == null) {
            return sWeexFrameworkInitDone && sUnicornInitDone && sUIKitInitDone;
        }
        int i = C202956.$SwitchMap$com$taobao$android$weex$WeexInstanceMode[weexInstanceMode.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return sWeexFrameworkInitDone && sUnicornInitDone;
        }
        if (i == 4) {
            return sWeexFrameworkInitDone && sUIKitInitDone;
        }
        if (i != 5) {
            return true;
        }
        return sWeexFrameworkInitDone;
    }

    /* JADX INFO: renamed from: com.taobao.android.weex.WeexLoader$6 */
    public static /* synthetic */ class C202956 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$android$weex$WeexInstanceMode;

        static {
            int[] iArr = new int[WeexInstanceMode.values().length];
            $SwitchMap$com$taobao$android$weex$WeexInstanceMode = iArr;
            try {
                iArr[WeexInstanceMode.DOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$android$weex$WeexInstanceMode[WeexInstanceMode.XR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$taobao$android$weex$WeexInstanceMode[WeexInstanceMode.CANAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$taobao$android$weex$WeexInstanceMode[WeexInstanceMode.MUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$taobao$android$weex$WeexInstanceMode[WeexInstanceMode.SCRIPT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static boolean isInitError(@Nullable WeexInstanceMode weexInstanceMode) {
        boolean zIsInitErrorInternal = isInitErrorInternal(weexInstanceMode);
        if (zIsInitErrorInternal) {
            logError(sWeexFrameworkInitError);
            logError(sUnicornInitError);
            logError(sUIKitInitError);
        }
        return zIsInitErrorInternal;
    }

    private static void logError(Throwable th) {
        if (th != null) {
            MUSLog.m78527e("HasInitError: ", th);
            Log.e(MUSLog.TAG, "HasInitError: ", th);
        }
    }

    private static boolean isInitErrorInternal(@Nullable WeexInstanceMode weexInstanceMode) {
        if (weexInstanceMode == null) {
            return (sWeexFrameworkInitError == null || sUnicornInitError == null || sUIKitInitError == null) ? false : true;
        }
        int i = C202956.$SwitchMap$com$taobao$android$weex$WeexInstanceMode[weexInstanceMode.ordinal()];
        return (i == 1 || i == 2 || i == 3) ? (sWeexFrameworkInitError == null || sUnicornInitError == null) ? false : true : i != 4 ? (i == 5 && sWeexFrameworkInitError == null) ? false : true : (sWeexFrameworkInitError == null || sUIKitInitError == null) ? false : true;
    }

    public static void init(@Nullable WeexInstanceMode weexInstanceMode, Application application) {
        if (weexInstanceMode == null) {
            commitInitTime("all", false, ensureInitWeexFramework(application), ensureInitUnicorn(application), ensureInitUIKit(application));
            return;
        }
        int i = C202956.$SwitchMap$com$taobao$android$weex$WeexInstanceMode[weexInstanceMode.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            commitInitTime(WXDomModule.NAME, false, ensureInitWeexFramework(application), ensureInitUnicorn(application), 0L);
        } else if (i == 4) {
            commitInitTime("mus", false, ensureInitWeexFramework(application), 0L, ensureInitUIKit(application));
        } else {
            if (i != 5) {
                return;
            }
            commitInitTime("script", false, ensureInitWeexFramework(application), 0L, 0L);
        }
    }

    public static void initAsync(@Nullable WeexInstanceMode weexInstanceMode, final Application application, @Nullable final WeexEngine.InitApplicationCallback initApplicationCallback) {
        MUSWorkManager.getInstance().preInitThread();
        HandlerThreadEx handlerThreadExEnsureThread = MUSWorkManager.getInstance().ensureThread(0);
        if (weexInstanceMode == null) {
            if (sWeexFrameworkInitDone && sUnicornInitDone && sUIKitInitDone) {
                callCallback(initApplicationCallback);
                return;
            } else {
                handlerThreadExEnsureThread.post(new Runnable() { // from class: com.taobao.android.weex.WeexLoader.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!WeexLoader.sWeexFrameworkInitDone || !WeexLoader.sUnicornInitDone || !WeexLoader.sUIKitInitDone) {
                            long jEnsureInitWeexFramework = WeexLoader.ensureInitWeexFramework(application);
                            long jEnsureInitUnicorn = WeexLoader.ensureInitUnicorn(application);
                            long jEnsureInitUIKit = WeexLoader.ensureInitUIKit(application);
                            WeexLoader.callCallback(initApplicationCallback);
                            WeexLoader.commitInitTime("all", true, jEnsureInitWeexFramework, jEnsureInitUnicorn, jEnsureInitUIKit);
                            return;
                        }
                        WeexLoader.callCallback(initApplicationCallback);
                    }
                });
                return;
            }
        }
        int i = C202956.$SwitchMap$com$taobao$android$weex$WeexInstanceMode[weexInstanceMode.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            if (sWeexFrameworkInitDone && sUnicornInitDone) {
                callCallback(initApplicationCallback);
                return;
            } else {
                handlerThreadExEnsureThread.post(new Runnable() { // from class: com.taobao.android.weex.WeexLoader.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!WeexLoader.sWeexFrameworkInitDone || !WeexLoader.sUnicornInitDone) {
                            long jEnsureInitWeexFramework = WeexLoader.ensureInitWeexFramework(application);
                            long jEnsureInitUnicorn = WeexLoader.ensureInitUnicorn(application);
                            WeexLoader.callCallback(initApplicationCallback);
                            WeexLoader.commitInitTime(WXDomModule.NAME, true, jEnsureInitWeexFramework, jEnsureInitUnicorn, 0L);
                            return;
                        }
                        WeexLoader.callCallback(initApplicationCallback);
                    }
                });
                return;
            }
        }
        if (i == 4) {
            if (sWeexFrameworkInitDone && sUIKitInitDone) {
                callCallback(initApplicationCallback);
                return;
            } else {
                handlerThreadExEnsureThread.post(new Runnable() { // from class: com.taobao.android.weex.WeexLoader.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!WeexLoader.sWeexFrameworkInitDone || !WeexLoader.sUIKitInitDone) {
                            long jEnsureInitWeexFramework = WeexLoader.ensureInitWeexFramework(application);
                            long jEnsureInitUIKit = WeexLoader.ensureInitUIKit(application);
                            WeexLoader.callCallback(initApplicationCallback);
                            WeexLoader.commitInitTime("mus", true, jEnsureInitWeexFramework, 0L, jEnsureInitUIKit);
                            return;
                        }
                        WeexLoader.callCallback(initApplicationCallback);
                    }
                });
                return;
            }
        }
        if (i != 5) {
            return;
        }
        if (sWeexFrameworkInitDone) {
            callCallback(initApplicationCallback);
        } else {
            handlerThreadExEnsureThread.post(new Runnable() { // from class: com.taobao.android.weex.WeexLoader.4
                @Override // java.lang.Runnable
                public void run() {
                    if (WeexLoader.sWeexFrameworkInitDone) {
                        WeexLoader.callCallback(initApplicationCallback);
                        return;
                    }
                    long jEnsureInitWeexFramework = WeexLoader.ensureInitWeexFramework(application);
                    WeexLoader.callCallback(initApplicationCallback);
                    WeexLoader.commitInitTime("script", true, jEnsureInitWeexFramework, 0L, 0L);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void commitInitTime(final String str, final boolean z, final long j, final long j2, final long j3) {
        if (sCommit) {
            return;
        }
        synchronized (WeexLoader.class) {
            try {
                if (sCommit) {
                    return;
                }
                sCommit = true;
                AsyncTask.THREAD_POOL_EXECUTOR.execute(new RunnableEx() { // from class: com.taobao.android.weex.WeexLoader.5
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        AppMonitor.register(WeexAppMonitor.MODULE_NAME, "weex2init2", new String[]{"wxf", "unicorn", "uikit"}, new String[]{"type", AtomString.ATOM_async}, false);
                        DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                        dimensionValueSetCreate.setValue("type", str);
                        dimensionValueSetCreate.setValue(AtomString.ATOM_async, Boolean.toString(z));
                        MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
                        measureValueSetCreate.setValue("wxf", j);
                        measureValueSetCreate.setValue("unicorn", j2);
                        measureValueSetCreate.setValue("uikit", j3);
                        AppMonitor.Stat.commit(WeexAppMonitor.MODULE_NAME, "weex2init2", dimensionValueSetCreate, measureValueSetCreate);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void callCallback(@Nullable WeexEngine.InitApplicationCallback initApplicationCallback) {
        if (initApplicationCallback != null) {
            initApplicationCallback.afterInitFinished();
        }
    }

    private static void initWeexFrameworkInternal(Application application) {
        WeexTracing.sysTraceBegin("WeexInitWeexFramework");
        WeexEngineInit.preloadBeforeInit();
        WeexEngineConfig.application = application;
        WeexEngineConfig.isDebug = MUSEnvironment.isDebuggable();
        try {
        } catch (Throwable th) {
            sWeexFrameworkInitError = th;
        }
        if (!reflectCallAutoInitClass(application, "initFramework")) {
            WeexEngineInit.initWeexFramework(application);
        }
        readSharedPreferences(application);
        WeexTracing.sysTraceEnd();
    }

    private static void initUnicornInternal(Application application) {
        WeexTracing.sysTraceBegin("WeexInitUnicorn");
        try {
        } catch (Throwable th) {
            sUnicornInitError = th;
        }
        if (!reflectCallAutoInitClass(application, "initUnicorn")) {
            WeexEngineInit.initUnicorn(application);
        }
        WeexTracing.sysTraceEnd();
    }

    private static void initUIKitInternal(Application application) {
        WeexTracing.sysTraceBegin("WeexInitUIKit");
        try {
            if (!reflectCallAutoInitClass(application, "initUIKit")) {
                WeexEngineInit.initUIKit(application);
            }
        } catch (Throwable th) {
            sUIKitInitError = th;
        }
        WeexTracing.sysTraceEnd();
    }

    private static boolean reflectCallAutoInitClass(@NonNull Application application, String str) throws Throwable {
        String packageName = application.getPackageName();
        try {
            Class.forName(packageName + ".weex2.AppWeexEngineAutoInit").getDeclaredMethod(str, Application.class).invoke(null, application);
            return true;
        } catch (ClassNotFoundException unused) {
            MUSLog.m78524e("AppWeexEngineAutoInit class not found");
            MUSLog.m78524e("No " + packageName + ".weex2.AppWeexEngineAutoInit class, app should provide one");
            return false;
        } catch (NoSuchMethodException unused2) {
            MUSLog.m78524e("AppWeexEngineAutoInit." + str + " method not found");
            return false;
        } catch (Throwable th) {
            MUSLog.m78527e("AppWeexEngineAutoInit." + str + " called has exception", th);
            throw th;
        }
    }

    private static void readSharedPreferences(Application application) {
        if (!WeexConfigUtil.enableSwitchPrintThrowable() || application == null) {
            return;
        }
        mEnableSPPrintException = Boolean.valueOf(application.getSharedPreferences("memory_exhaust_dump", 0).getBoolean("memory_exhaust_dump", false));
    }

    public static boolean getSPEnablePrintThrowable() {
        return mEnableSPPrintException.booleanValue();
    }
}
