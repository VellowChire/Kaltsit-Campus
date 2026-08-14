package io.unicorn.embedding.engine;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.util.WeexTracing;
import io.unicorn.FlutterInjector;
import io.unicorn.Log;
import io.unicorn.embedding.engine.FlutterJNI;
import io.unicorn.embedding.engine.loader.FlutterLoader;
import io.unicorn.embedding.engine.renderer.FlutterRenderer;
import io.unicorn.embedding.engine.script.UnicornExecutor;
import io.unicorn.embedding.engine.systemchannels.AccessibilityChannel;
import io.unicorn.embedding.engine.systemchannels.EngineChannel;
import io.unicorn.embedding.engine.systemchannels.LifecycleChannel;
import io.unicorn.embedding.engine.systemchannels.VideoChannel;
import io.unicorn.plugin.platform.DefaultPlatformViewRegistry;
import io.unicorn.plugin.platform.PlatformViewFactory;
import io.unicorn.plugin.platform.PlatformViewsController;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class FlutterEngine {
    private static final String TAG = "FlutterEngine";

    @NonNull
    private final AccessibilityChannel accessibilityChannel;
    private boolean canBeCached;

    @NonNull
    private final EngineChannel engineChannel;

    @NonNull
    private final EngineLifecycleListener engineLifecycleListener;

    @NonNull
    private final Set<EngineLifecycleListener> engineLifecycleListeners;

    @NonNull
    private final FlutterJNI flutterJNI;
    private boolean isValid;

    @NonNull
    private final LifecycleChannel lifecycleChannel;

    @NonNull
    private final PlatformViewsController platformViewsController;

    @NonNull
    private final HashSet<String> registeredJSPlugins;

    @NonNull
    private final FlutterRenderer renderer;
    private FlutterJNI.ShellSetupListener shellSetupListener;

    @NonNull
    private UnicornExecutor unicornExecutor;

    @NonNull
    private VideoChannel videoChannel;

    public interface EngineLifecycleListener {
        void onEngineWillDestroy();

        void onPreEngineRestart();
    }

    public interface LibraryLoadListener {
        void onLoad();
    }

    public FlutterEngine(@NonNull Context context) {
        this(context, null, new FlutterJNI(), new PlatformViewsController(), null, null, false);
    }

    public FlutterEngine(@NonNull Context context, String[] strArr) {
        this(context, null, new FlutterJNI(), new PlatformViewsController(), strArr, null, false);
    }

    public FlutterEngine(@NonNull Context context, String[] strArr, String[] strArr2) {
        this(context, null, new FlutterJNI(), new PlatformViewsController(), strArr, strArr2, false);
    }

    public FlutterEngine(@NonNull Context context, boolean z) {
        this(context, null, new FlutterJNI(), new PlatformViewsController(), null, null, z);
    }

    public FlutterEngine(@NonNull Context context, @Nullable FlutterLoader flutterLoader, @NonNull FlutterJNI flutterJNI) {
        this(context, flutterLoader, flutterJNI, new PlatformViewsController(), null, null, false);
    }

    public FlutterEngine(@NonNull Context context, @Nullable FlutterLoader flutterLoader, @NonNull FlutterJNI flutterJNI, @NonNull PlatformViewsController platformViewsController, @Nullable String[] strArr, String[] strArr2, boolean z) {
        this.registeredJSPlugins = new HashSet<>();
        this.engineLifecycleListeners = new HashSet();
        EngineLifecycleListenerImpl engineLifecycleListenerImpl = new EngineLifecycleListenerImpl(this);
        this.engineLifecycleListener = engineLifecycleListenerImpl;
        this.isValid = false;
        this.canBeCached = false;
        WeexTracing.begin("UnicornExecutorAttach");
        UnicornExecutor unicornExecutor = new UnicornExecutor(flutterJNI);
        this.unicornExecutor = unicornExecutor;
        unicornExecutor.onAttachedToJNI();
        WeexTracing.end("UnicornExecutorAttach");
        WeexTracing.begin("createChannel");
        this.accessibilityChannel = new AccessibilityChannel(this.unicornExecutor, flutterJNI);
        this.lifecycleChannel = new LifecycleChannel(this.unicornExecutor);
        this.engineChannel = new EngineChannel(this.unicornExecutor);
        WeexTracing.end("createChannel");
        WeexTracing.begin("setupFlutterJNI");
        this.flutterJNI = flutterJNI;
        flutterLoader = flutterLoader == null ? FlutterInjector.instance().flutterLoader() : flutterLoader;
        if (!flutterJNI.isAttached()) {
            flutterLoader.ensureInitializationComplete(context.getApplicationContext(), strArr);
        }
        flutterJNI.addEngineLifecycleListener(engineLifecycleListenerImpl);
        flutterJNI.setPlatformViewsController(platformViewsController);
        FlutterRenderer flutterRenderer = new FlutterRenderer(flutterJNI);
        this.renderer = flutterRenderer;
        this.videoChannel = new VideoChannel(this.unicornExecutor, flutterRenderer, context);
        this.platformViewsController = platformViewsController;
        platformViewsController.onAttachedToJNI();
        WeexTracing.end("setupFlutterJNI");
        if (z) {
            return;
        }
        attachToEngine(context, strArr2);
        this.isValid = true;
    }

    public void addShellSetupListener(@NonNull FlutterJNI.ShellSetupListener shellSetupListener) {
        this.shellSetupListener = shellSetupListener;
    }

    public void asyncAttachToEngine(@NonNull final Context context, String[] strArr) {
        this.flutterJNI.addShellSetupListener(new FlutterJNI.ShellSetupListener() { // from class: io.unicorn.embedding.engine.FlutterEngine.1
            @Override // io.unicorn.embedding.engine.FlutterJNI.ShellSetupListener
            public void onReady() {
                AssetManager assets;
                if (!MUSEnvironment.enableDynamicAssets()) {
                    WeexTracing.begin("createPackageContext");
                    assets = context.getAssets();
                    WeexTracing.end("createPackageContext");
                } else {
                    try {
                        WeexTracing.begin("createPackageContext");
                        Context context2 = context;
                        assets = context2.createPackageContext(context2.getPackageName(), 0).getAssets();
                        WeexTracing.end("createPackageContext");
                    } catch (PackageManager.NameNotFoundException unused) {
                        assets = context.getAssets();
                    }
                }
                if (assets != null) {
                    FlutterEngine.this.flutterJNI.setAssetManager(assets);
                }
                WeexTracing.begin("registerBuiltInPlatformViews");
                DefaultPlatformViewRegistry.getInstance().registerBuiltInPlatformViews(FlutterEngine.this.platformViewsController.getRegistry(), FlutterEngine.this.flutterJNI);
                WeexTracing.end("registerBuiltInPlatformViews");
                FlutterEngine.this.isValid = true;
                if (FlutterEngine.this.shellSetupListener != null) {
                    FlutterEngine.this.shellSetupListener.onReady();
                    FlutterEngine.this.shellSetupListener = null;
                }
            }
        });
        if (this.flutterJNI.isAttached()) {
            return;
        }
        attachToJni(strArr);
    }

    private void attachToEngine(@NonNull Context context, String[] strArr) {
        AssetManager assets;
        if (!this.flutterJNI.isAttached()) {
            WeexTracing.begin("attachToJni");
            attachToJni(strArr);
            WeexTracing.end("attachToJni");
            if (!MUSEnvironment.enableDynamicAssets()) {
                WeexTracing.begin("createPackageContext");
                assets = context.getAssets();
                WeexTracing.end("createPackageContext");
            } else {
                try {
                    WeexTracing.begin("createPackageContext");
                    AssetManager assets2 = context.createPackageContext(context.getPackageName(), 0).getAssets();
                    WeexTracing.end("createPackageContext");
                    assets = assets2;
                } catch (PackageManager.NameNotFoundException unused) {
                    assets = context.getAssets();
                }
            }
            if (assets != null) {
                this.flutterJNI.setAssetManager(assets);
            }
        }
        WeexTracing.begin("registerBuiltInPlatformViews");
        DefaultPlatformViewRegistry.getInstance().registerBuiltInPlatformViews(this.platformViewsController.getRegistry(), this.flutterJNI);
        WeexTracing.end("registerBuiltInPlatformViews");
    }

    public void detach() {
        Iterator<EngineLifecycleListener> it = this.engineLifecycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onEngineWillDestroy();
        }
        this.engineLifecycleListeners.clear();
        this.videoChannel.destroy();
        this.videoChannel = null;
        this.engineChannel.clear();
        this.platformViewsController.detach();
        this.platformViewsController.onDetachedFromJNI();
        this.flutterJNI.detachToNative();
        this.shellSetupListener = null;
    }

    public void reattach(Context context, String[] strArr) {
        this.videoChannel = new VideoChannel(this.unicornExecutor, this.renderer, context);
        this.flutterJNI.reattachToNative(strArr);
        DefaultPlatformViewRegistry.getInstance().registerBuiltInPlatformViews(this.platformViewsController.getRegistry(), this.flutterJNI);
    }

    public boolean isValid() {
        return this.isValid;
    }

    public void setCanBeCached(boolean z) {
        this.canBeCached = z;
    }

    public boolean canBeCached() {
        return this.canBeCached;
    }

    public static void preloadClass() {
        EngineLifecycleListenerImpl.preloadClass();
    }

    public void attachPlatformViewsController(Context context) {
        this.platformViewsController.attach(context, this.renderer, this.unicornExecutor);
    }

    public boolean registerPlatformView(String str, PlatformViewFactory platformViewFactory) {
        boolean zRegisterViewFactory = this.platformViewsController.getRegistry().registerViewFactory(str, platformViewFactory);
        if (zRegisterViewFactory) {
            this.flutterJNI.registerPlatformView(str);
        }
        return zRegisterViewFactory;
    }

    public long getUnicornFirstScreenTimeStamp() {
        return this.flutterJNI.getUnicornFirstScreenTimeStamp();
    }

    private void attachToJni(String[] strArr) {
        Log.m86431v(TAG, "Attaching to JNI.");
        this.flutterJNI.attachToNative(strArr);
        if (!isAttachedToJni()) {
            throw new RuntimeException("FlutterEngine failed to attach to its native Object reference.");
        }
    }

    private boolean isAttachedToJni() {
        return this.flutterJNI.isAttached();
    }

    @NonNull
    public FlutterEngine spawn(@NonNull Context context, String[] strArr) {
        if (!isAttachedToJni()) {
            throw new IllegalStateException("Spawn can only be called on a fully constructed FlutterEngine");
        }
        return new FlutterEngine(context, (FlutterLoader) null, this.flutterJNI.spawn(strArr));
    }

    public void destroy() {
        Log.m86431v(TAG, "Destroying.");
        Iterator<EngineLifecycleListener> it = this.engineLifecycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onEngineWillDestroy();
        }
        VideoChannel videoChannel = this.videoChannel;
        if (videoChannel != null) {
            videoChannel.destroy();
        }
        this.platformViewsController.detach();
        this.platformViewsController.onDetachedFromJNI();
        this.unicornExecutor.onDetachedFromJNI();
        this.flutterJNI.removeEngineLifecycleListener(this.engineLifecycleListener);
        this.flutterJNI.detachFromNativeAndReleaseResources();
    }

    public void invalidGlContext() {
        this.flutterJNI.invalidGlContext();
    }

    public void addEngineLifecycleListener(@NonNull EngineLifecycleListener engineLifecycleListener) {
        this.engineLifecycleListeners.add(engineLifecycleListener);
    }

    public void removeEngineLifecycleListener(@NonNull EngineLifecycleListener engineLifecycleListener) {
        this.engineLifecycleListeners.remove(engineLifecycleListener);
    }

    @NonNull
    public UnicornExecutor getUnicornExecutor() {
        return this.unicornExecutor;
    }

    @NonNull
    public FlutterRenderer getRenderer() {
        return this.renderer;
    }

    public FlutterJNI getFlutterJNI() {
        return this.flutterJNI;
    }

    @NonNull
    public AccessibilityChannel getAccessibilityChannel() {
        return this.accessibilityChannel;
    }

    @NonNull
    public LifecycleChannel getLifecycleChannel() {
        return this.lifecycleChannel;
    }

    @NonNull
    public EngineChannel getEngineChannel() {
        return this.engineChannel;
    }

    @NonNull
    public PlatformViewsController getPlatformViewsController() {
        return this.platformViewsController;
    }

    public static class EngineLifecycleListenerImpl implements EngineLifecycleListener {
        private final FlutterEngine mEngine;

        public static void preloadClass() {
        }

        @Override // io.unicorn.embedding.engine.FlutterEngine.EngineLifecycleListener
        public void onEngineWillDestroy() {
        }

        public EngineLifecycleListenerImpl(FlutterEngine flutterEngine) {
            this.mEngine = flutterEngine;
        }

        @Override // io.unicorn.embedding.engine.FlutterEngine.EngineLifecycleListener
        public void onPreEngineRestart() {
            Log.m86431v(FlutterEngine.TAG, "onPreEngineRestart()");
            Iterator it = this.mEngine.engineLifecycleListeners.iterator();
            while (it.hasNext()) {
                ((EngineLifecycleListener) it.next()).onPreEngineRestart();
            }
            this.mEngine.platformViewsController.onPreEngineRestart();
        }
    }
}
