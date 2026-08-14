package io.unicorn.embedding.engine.loader;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.display.DisplayManager;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.weex.WeexEngineConfig;
import com.taobao.android.weex.WeexErrorType;
import com.taobao.android.weex_framework.MUSDKManager;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.WeexConfigUtil;
import io.unicorn.FlutterInjector;
import io.unicorn.adapter.muise.UnicornMuiseJNI;
import io.unicorn.embedding.android.AndroidTouchProcessor;
import io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate;
import io.unicorn.embedding.android.MotionEventTracker;
import io.unicorn.embedding.android.RenderMode;
import io.unicorn.embedding.android.TransparencyMode;
import io.unicorn.embedding.android.UnicornComponent;
import io.unicorn.embedding.android.UnicornSurfaceView;
import io.unicorn.embedding.android.UnicornView;
import io.unicorn.embedding.engine.FlutterEngine;
import io.unicorn.embedding.engine.FlutterEngineCache;
import io.unicorn.embedding.engine.FlutterJNI;
import io.unicorn.embedding.engine.renderer.FlutterRenderer;
import io.unicorn.embedding.engine.script.UnicornExecutor;
import io.unicorn.embedding.engine.script.UnicornMessenger;
import io.unicorn.embedding.engine.systemchannels.AccessibilityChannel;
import io.unicorn.embedding.engine.systemchannels.EngineChannel;
import io.unicorn.embedding.engine.systemchannels.LifecycleChannel;
import io.unicorn.embedding.engine.systemchannels.PlatformViewsChannel;
import io.unicorn.embedding.engine.systemchannels.VideoChannel;
import io.unicorn.embedding.engine.systemchannels.VideoEnginePlayerManger;
import io.unicorn.plugin.common.BasicMessageChannel;
import io.unicorn.plugin.common.JSONMessageCodec;
import io.unicorn.plugin.common.JSONMethodCodec;
import io.unicorn.plugin.common.MethodChannel;
import io.unicorn.plugin.common.StringCodec;
import io.unicorn.plugin.network.ExternalAdapterNetwork;
import io.unicorn.plugin.platform.AccessibilityEventsDelegate;
import io.unicorn.plugin.platform.DefaultPlatformViewRegistry;
import io.unicorn.plugin.platform.MethodInvokeExecutor;
import io.unicorn.plugin.platform.PlatformViewFactory;
import io.unicorn.plugin.platform.PlatformViewRegistryImpl;
import io.unicorn.plugin.platform.PlatformViewsController;
import io.unicorn.plugin.platformview.PlatformViewInputFactory;
import io.unicorn.util.PathUtils;
import io.unicorn.view.VsyncWaiter;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes8.dex */
public class FlutterLoader {
    private static final String DEFAULT_LIBRARY = "libunicorn.so";
    private static final String START_TRACING_ACTION = "com.taobao.unicorn.tracing_start";
    private static final String STOP_TRACING_ACTION = "com.taobao.unicorn.tracing_stop";
    private static final String TAG = "FlutterLoader";
    private static volatile boolean sSoInit = false;
    private static final Object sSoLock = new Object();
    private FlutterApplicationInfo flutterApplicationInfo;

    @Nullable
    FutureTask<InitResult> initResultFuture;
    private long initStartTimestampMillis;
    private boolean initialized = false;

    @Nullable
    private volatile Settings settings;

    private void registerTraceBroadcastReceiver(Context context) {
    }

    public static class InitResult {
        final String appStoragePath;
        final String cachePath;
        final String engineCachesPath;

        private InitResult(String str, String str2, String str3) {
            this.appStoragePath = str;
            this.engineCachesPath = str2;
            this.cachePath = str3;
        }
    }

    public static Object loadSoLock() {
        return sSoLock;
    }

    public static void loadSo() {
        synchronized (sSoLock) {
            if (sSoInit) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= 3) {
                    break;
                }
                try {
                    if (FlutterInjector.instance().shouldLoadNative()) {
                        System.loadLibrary("unicorn");
                    }
                    sSoInit = true;
                    break;
                } catch (Throwable th) {
                    if (th instanceof ConcurrentModificationException) {
                        try {
                            Thread.sleep(30L);
                        } catch (Throwable unused) {
                        }
                        i++;
                    } else {
                        MUSLog.m78526e("UnicornInit", "load unicorn so error: ", th);
                        try {
                            if (MUSDKManager.getInstance().getExceptionAdapter() != null) {
                                MUSDKManager.getInstance().getExceptionAdapter().reportWXEnvException(WeexErrorType.SO_LOAD_FAIL, "DEFAULT", "Unicorn loadLibrary error", MUSLog.exceptionToMsg(th));
                            }
                        } catch (Throwable th2) {
                            Log.e("INITSO", "error", th2);
                        }
                    }
                }
            }
        }
    }

    public void startInitialization2(@NonNull Context context) {
        if (this.settings != null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        this.settings = new Settings();
        this.flutterApplicationInfo = ApplicationInfoLoader.load(applicationContext);
        VsyncWaiter.getInstance((DisplayManager) applicationContext.getSystemService("display")).init();
        loadSo();
        UnicornMuiseJNI.initAfterSDKLoad();
        FlutterJNI.onLoadedLibrary();
        FlutterJNI.updateRefreshRate();
        ExternalAdapterNetwork.instance().installDefaultProvider();
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: io.unicorn.embedding.engine.loader.FlutterLoader.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    FlutterJNI.nativePrefetchDefaultFontManager(WeexConfigUtil.enableLazyLoadFonts());
                    Map<Integer, Integer> map = WeexEngineConfig.builtinDarkModeColorMaps;
                    if (map.size() > 0) {
                        FlutterJNI.nativeSetDarkModeColorMap(map);
                    }
                    FlutterLoader.preloadClass();
                } catch (Throwable th) {
                    MUSLog.m78528e(th);
                }
            }
        });
        try {
            registerTraceBroadcastReceiver(applicationContext);
        } catch (Throwable th) {
            MUSLog.m78528e(th);
        }
        FutureTask<InitResult> futureTask = new FutureTask<>(new Callable<InitResult>() { // from class: io.unicorn.embedding.engine.loader.FlutterLoader.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public InitResult call() {
                return new InitResult(PathUtils.getFilesDir(applicationContext), PathUtils.getCacheDirectory(applicationContext), applicationContext.getCacheDir().getPath());
            }
        });
        this.initResultFuture = futureTask;
        futureTask.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void preloadClass() {
        UnicornView.preloadClass();
        FlutterEngine.preloadClass();
        FlutterEngineCache.getInstance();
        PlatformViewsController.preloadClass();
        PlatformViewRegistryImpl.preloadClass();
        AccessibilityEventsDelegate.preloadClass();
        MotionEventTracker.getInstance();
        MethodInvokeExecutor.preloadClass();
        UnicornExecutor.preloadClass();
        UnicornMessenger.preloadClass();
        AccessibilityChannel.preloadClass();
        BasicMessageChannel.preloadClass();
        StringCodec.preloadClass();
        JSONMethodCodec.preloadClass();
        JSONMessageCodec.preloadClass();
        EngineChannel.preloadClass();
        MethodChannel.preloadClass();
        LifecycleChannel.preloadClass();
        FlutterRenderer.preloadClass();
        VideoChannel.preloadClass();
        VideoEnginePlayerManger.preloadClass();
        DefaultPlatformViewRegistry.getInstance();
        PlatformViewFactory.preloadClass();
        PlatformViewInputFactory.preloadClass();
        UnicornComponent.preloadClass();
        RenderMode.values();
        TransparencyMode.values();
        FlutterActivityAndFragmentDelegate.preloadClass();
        PlatformViewsChannel.preloadClass();
        UnicornSurfaceView.preloadClass();
        AndroidTouchProcessor.preloadClass();
        io.unicorn.Log.m86429i("init", "preload Class");
    }

    public void ensureInitializationComplete(@NonNull Context context, @Nullable String[] strArr) {
        if (this.initialized) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
        }
        if (this.settings == null) {
            throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
        }
        try {
            InitResult initResult = this.initResultFuture.get();
            ArrayList arrayList = new ArrayList();
            arrayList.add("--icu-symbol-prefix=_binary_icudtl_dat");
            arrayList.add("--icu-native-lib-path=" + this.flutterApplicationInfo.nativeLibraryDir + File.separator + DEFAULT_LIBRARY);
            if (strArr != null) {
                Collections.addAll(arrayList, strArr);
            }
            arrayList.add("--cache-dir-path=" + initResult.engineCachesPath);
            if (this.settings.getLogTag() != null) {
                arrayList.add("--log-tag=" + this.settings.getLogTag());
            }
            long jUptimeMillis = SystemClock.uptimeMillis() - this.initStartTimestampMillis;
            if (FlutterInjector.instance().shouldLoadNative()) {
                FlutterJNI.nativeInit(context, (String[]) arrayList.toArray(new String[0]), initResult.cachePath, initResult.appStoragePath, initResult.engineCachesPath, jUptimeMillis);
            }
            this.initialized = true;
        } catch (Exception e) {
            MUSLog.m78526e(TAG, "Flutter initialization failed.", e);
            throw new RuntimeException(e);
        }
    }

    public void ensureInitializationCompleteAsync(@NonNull final Context context, @Nullable final String[] strArr, @NonNull final Handler handler, @NonNull final Runnable runnable) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
        }
        if (this.settings == null) {
            throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
        }
        if (this.initialized) {
            handler.post(runnable);
        } else {
            new Thread(new Runnable() { // from class: io.unicorn.embedding.engine.loader.FlutterLoader.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        FlutterLoader.this.initResultFuture.get();
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.unicorn.embedding.engine.loader.FlutterLoader.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                RunnableC247313 runnableC247313 = RunnableC247313.this;
                                FlutterLoader.this.ensureInitializationComplete(context.getApplicationContext(), strArr);
                                RunnableC247313 runnableC2473132 = RunnableC247313.this;
                                handler.post(runnable);
                            }
                        });
                    } catch (Exception e) {
                        MUSLog.m78526e(FlutterLoader.TAG, "Flutter initialization failed.", e);
                        throw new RuntimeException(e);
                    }
                }
            }, "ensureInitialization").start();
        }
    }

    public boolean initialized() {
        return this.initialized;
    }

    /* JADX INFO: renamed from: io.unicorn.embedding.engine.loader.FlutterLoader$4 */
    public class C247324 extends BroadcastReceiver {
        public C247324() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Log.e(MUSLog.TAG, "[Timeline] android broadcast receiver got: " + action);
            if (FlutterLoader.START_TRACING_ACTION.equals(action)) {
                FlutterJNI.nativeSwitchTraceState(true);
            } else if (FlutterLoader.STOP_TRACING_ACTION.equals(action)) {
                FlutterJNI.nativeSwitchTraceState(false);
            }
        }
    }

    public static class Settings {
        private String logTag;

        @Nullable
        public String getLogTag() {
            return this.logTag;
        }

        public void setLogTag(String str) {
            this.logTag = str;
        }
    }
}
