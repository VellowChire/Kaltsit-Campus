package io.unicorn.embedding.android;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import com.taobao.android.weex.WeexExternalEvent;
import com.taobao.android.weex.WeexExternalEventCheckException;
import com.taobao.android.weex.WeexExternalEventType;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex_framework.listeners.IWeexUiDisplayListener;
import com.taobao.android.weex_framework.listeners.IWeexUnicornListener;
import com.taobao.android.weex_framework.p1469ui.GestureStateListener;
import com.taobao.android.weex_framework.p1469ui.IRenderComponent;
import com.taobao.android.weex_framework.p1469ui.ISplashView;
import io.unicorn.Log;
import io.unicorn.adapter.muise.UnicornMuiseJNI;
import io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate;
import io.unicorn.embedding.engine.FlutterEngine;
import io.unicorn.embedding.engine.FlutterShellArgs;
import io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener;
import io.unicorn.plugin.platform.WeexPlatformView;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class UnicornComponent implements FlutterActivityAndFragmentDelegate.Host, IUnicornComponent, IRenderComponent {
    private static final String ARG_CACHED_ENGINE_ID = "cached_engine_id";
    private static final String ARG_DESTROY_ENGINE_WITH_FRAGMENT = "destroy_engine_with_fragment";
    private static final String ARG_ENABLE_STATE_RESTORATION = "enable_state_restoration";
    private static final String ARG_FLUTTERVIEW_RENDER_MODE = "flutterview_render_mode";
    private static final String ARG_FLUTTERVIEW_TRANSPARENCY_MODE = "flutterview_transparency_mode";
    protected static final String ARG_FLUTTER_INITIALIZATION_ARGS = "initialization_args";
    private static final String ARG_SHOULD_ATTACH_ENGINE_TO_ACTIVITY = "should_attach_engine_to_activity";
    private static final String TAG = "UnicornComponent";
    private final Context context;
    private FlutterActivityAndFragmentDelegate delegate;
    private long mCtxNativePtr;
    private WeexInstanceImpl mInstance;
    private final Set<IWeexUiDisplayListener> mWeexUiDisplayListeners = new HashSet();
    private boolean mExternalEventIsStart = false;
    private Bundle args = new Bundle();
    private SplashScreen splashScreen = null;

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    @Deprecated
    public String getEngineTimeline(int i) {
        return null;
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    @Deprecated
    public long getFirstScreenAreaCoverage(int i) {
        return -1L;
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    @Deprecated
    public HashMap<String, Long> getFirstScreenTimeInfo(int i) {
        return null;
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    @Deprecated
    public long getFirstScreenTimeStamp(int i) {
        return -1L;
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void offScreenRendering() {
    }

    @Override // io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.Host
    public void onFlutterSurfaceViewCreated(@NonNull UnicornSurfaceView unicornSurfaceView) {
    }

    @Override // io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.Host
    public void onFlutterTextureViewCreated(@NonNull UnicornTextureView unicornTextureView) {
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void onScreenRendering() {
    }

    public static CachedEngineComponentBuilder withCachedEngine(@NonNull String str) {
        return new CachedEngineComponentBuilder(str);
    }

    public static void preloadClass() {
        CachedEngineComponentBuilder.preloadClass();
    }

    public static class CachedEngineComponentBuilder {
        private boolean destroyEngineWithFragment;
        private final String engineId;
        private RenderMode renderMode;
        private FlutterShellArgs shellArgs;
        private boolean shouldAttachEngineToActivity;
        private SplashScreen splashScreen;
        private TransparencyMode transparencyMode;

        public static void preloadClass() {
        }

        private CachedEngineComponentBuilder(@NonNull String str) {
            this.destroyEngineWithFragment = false;
            this.renderMode = RenderMode.surface;
            this.transparencyMode = TransparencyMode.opaque;
            this.shouldAttachEngineToActivity = true;
            this.splashScreen = null;
            this.shellArgs = null;
            this.engineId = str;
        }

        @NonNull
        public CachedEngineComponentBuilder flutterShellArgs(@NonNull FlutterShellArgs flutterShellArgs) {
            this.shellArgs = flutterShellArgs;
            return this;
        }

        @NonNull
        public CachedEngineComponentBuilder destroyEngineWithComponent(boolean z) {
            this.destroyEngineWithFragment = z;
            return this;
        }

        @NonNull
        public CachedEngineComponentBuilder renderMode(@NonNull RenderMode renderMode) {
            this.renderMode = renderMode;
            return this;
        }

        @NonNull
        public CachedEngineComponentBuilder transparencyMode(@NonNull TransparencyMode transparencyMode) {
            this.transparencyMode = transparencyMode;
            return this;
        }

        @NonNull
        public CachedEngineComponentBuilder shouldAttachEngineToActivity(boolean z) {
            this.shouldAttachEngineToActivity = z;
            return this;
        }

        @NonNull
        public CachedEngineComponentBuilder splash(SplashScreen splashScreen) {
            this.splashScreen = splashScreen;
            return this;
        }

        @NonNull
        public Bundle createArgs() {
            Bundle bundle = new Bundle();
            bundle.putString(UnicornComponent.ARG_CACHED_ENGINE_ID, this.engineId);
            bundle.putBoolean(UnicornComponent.ARG_DESTROY_ENGINE_WITH_FRAGMENT, this.destroyEngineWithFragment);
            FlutterShellArgs flutterShellArgs = this.shellArgs;
            if (flutterShellArgs != null) {
                bundle.putStringArray(UnicornComponent.ARG_FLUTTER_INITIALIZATION_ARGS, flutterShellArgs.toArray());
            }
            RenderMode renderMode = this.renderMode;
            if (renderMode == null) {
                renderMode = RenderMode.surface;
            }
            bundle.putString(UnicornComponent.ARG_FLUTTERVIEW_RENDER_MODE, renderMode.name());
            TransparencyMode transparencyMode = this.transparencyMode;
            if (transparencyMode == null) {
                transparencyMode = TransparencyMode.transparent;
            }
            bundle.putString(UnicornComponent.ARG_FLUTTERVIEW_TRANSPARENCY_MODE, transparencyMode.name());
            bundle.putBoolean(UnicornComponent.ARG_SHOULD_ATTACH_ENGINE_TO_ACTIVITY, this.shouldAttachEngineToActivity);
            return bundle;
        }

        @NonNull
        public UnicornComponent build(@NonNull Context context) {
            UnicornComponent unicornComponent = new UnicornComponent(context);
            unicornComponent.setArguments(createArgs());
            unicornComponent.setSplashScreen(this.splashScreen);
            return unicornComponent;
        }
    }

    public UnicornComponent(@NonNull Context context) {
        this.context = context;
    }

    @Override // io.unicorn.embedding.android.IUnicornComponent, com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void onAttach(@NonNull Context context, WeexInstanceImpl weexInstanceImpl) {
        this.mInstance = weexInstanceImpl;
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = new FlutterActivityAndFragmentDelegate(this);
        this.delegate = flutterActivityAndFragmentDelegate;
        flutterActivityAndFragmentDelegate.onAttach(context);
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void onPreRendering(int i, int i2) {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.onPreRendering(i, i2);
        }
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public int forcePreRender() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            return flutterActivityAndFragmentDelegate.forcePreRender();
        }
        return -1;
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public long getUnicornEngineId() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate == null || flutterActivityAndFragmentDelegate.getFlutterEngine() == null) {
            return -1L;
        }
        return this.delegate.getFlutterEngine().getFlutterJNI().getUnicornEngineId();
    }

    public void setSplashScreen(SplashScreen splashScreen) {
        this.splashScreen = splashScreen;
    }

    public void setRenderContextNativePtr(long j) {
        this.mCtxNativePtr = j;
    }

    @Override // io.unicorn.embedding.android.IUnicornComponent, com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public View onCreateView() {
        return this.delegate.onCreateView(null, null, null, this.mInstance.getInstanceConfig().getUnicornConfig() != null ? this.mInstance.getInstanceConfig().getUnicornConfig().getBackgroundSurfaceColor() : null);
    }

    @Override // io.unicorn.embedding.android.IUnicornComponent, com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void onActivityCreated() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.onActivityCreated(null);
        }
    }

    @Override // io.unicorn.embedding.android.IUnicornComponent, com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void onStart() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.onStart();
        }
    }

    @Override // io.unicorn.embedding.android.IUnicornComponent, com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void onResume() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.onResume();
        }
    }

    @Override // io.unicorn.embedding.android.IUnicornComponent, com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void onPause() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.onPause();
        }
    }

    @Override // io.unicorn.embedding.android.IUnicornComponent, com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void onStop() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.onStop();
        }
    }

    @Override // io.unicorn.embedding.android.IUnicornComponent, com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void onDestroyView() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.onDestroyView();
        }
    }

    @Override // io.unicorn.embedding.android.IUnicornComponent, com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void onDetach() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.onDetach();
            this.delegate.release();
            this.delegate = null;
        }
        synchronized (this) {
            try {
                long j = this.mCtxNativePtr;
                if (j != 0) {
                    UnicornMuiseJNI.destroyRenderEngine(j);
                    this.mCtxNativePtr = 0L;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void convertToSurfaceView() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.convertToSurfaceView();
        }
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void convertToTextureView() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.convertToTextureView();
        }
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void setEventConsumptionMode(boolean z, @Nullable GestureStateListener gestureStateListener, IRenderComponent.GestureEventListener gestureEventListener) {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate == null || flutterActivityAndFragmentDelegate.getFlutterEngine() == null) {
            return;
        }
        this.delegate.getFlutterEngine().getEngineChannel().setEventConsumptionMode(z, gestureStateListener, gestureEventListener);
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void setSplashView(final ISplashView iSplashView) {
        setSplashScreen(new SplashScreen() { // from class: io.unicorn.embedding.android.UnicornComponent.1
            @Override // io.unicorn.embedding.android.SplashScreen
            public boolean doesSplashViewRememberItsTransition() {
                return false;
            }

            @Override // io.unicorn.embedding.android.SplashScreen
            public Bundle saveSplashScreenState() {
                return null;
            }

            @Override // io.unicorn.embedding.android.SplashScreen
            @Nullable
            public View createSplashView(@NonNull Context context, @Nullable Bundle bundle) {
                return iSplashView.createSplashView(context, bundle);
            }

            @Override // io.unicorn.embedding.android.SplashScreen
            public void transitionToFlutter(@NonNull Runnable runnable) {
                iSplashView.transitionToFlutter(runnable);
            }
        });
    }

    @Override // io.unicorn.embedding.android.IUnicornComponent, com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void clearImageCache() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate == null || flutterActivityAndFragmentDelegate.getFlutterEngine() == null) {
            return;
        }
        this.delegate.getFlutterEngine().getFlutterJNI().cleanOrRestoreImages(true);
    }

    @Override // io.unicorn.embedding.android.IUnicornComponent, com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void recoverImages() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate == null || flutterActivityAndFragmentDelegate.getFlutterEngine() == null) {
            return;
        }
        this.delegate.getFlutterEngine().getFlutterJNI().cleanOrRestoreImages(false);
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public String getScreenshotPixelCheckInfo() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null && flutterActivityAndFragmentDelegate.getFlutterEngine() != null) {
            return this.delegate.getFlutterEngine().getFlutterJNI().getScreenshotPixelCheckInfo();
        }
        return "";
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public int getAverageFPS() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate == null || flutterActivityAndFragmentDelegate.getFlutterEngine() == null) {
            return 0;
        }
        return this.delegate.getFlutterEngine().getFlutterJNI().getAverageFPS();
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void regsiterFonts(HashMap<String, String> map) {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate == null || flutterActivityAndFragmentDelegate.getFlutterEngine() == null) {
            return;
        }
        this.delegate.getFlutterEngine().getFlutterJNI().regsiterFonts(map);
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public HashMap<String, String> getFirstScreenInfo(int i) {
        synchronized (this) {
            try {
                long j = this.mCtxNativePtr;
                if (j == 0) {
                    return null;
                }
                return UnicornMuiseJNI.getUnicornMuiseFirstScreenInfo(j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public HashMap<String, String> getPerformanceInfo(int i) {
        synchronized (this) {
            try {
                long j = this.mCtxNativePtr;
                if (j == 0) {
                    return null;
                }
                return UnicornMuiseJNI.getPerformanceInfo(j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setArguments(Bundle bundle) {
        this.args = bundle;
    }

    public Bundle getArguments() {
        return this.args;
    }

    @Override // io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.Host
    @NonNull
    public Context getContext() {
        return this.context;
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void clearEngineCache() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate == null || flutterActivityAndFragmentDelegate.getFlutterEngine() == null) {
            return;
        }
        this.delegate.getFlutterEngine().getFlutterJNI().cleanOrRestoreImages(true);
        this.delegate.getFlutterEngine().getFlutterJNI().clearEngineCache();
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void recoverEngineCache() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate == null || flutterActivityAndFragmentDelegate.getFlutterEngine() == null) {
            return;
        }
        this.delegate.getFlutterEngine().getFlutterJNI().cleanOrRestoreImages(false);
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void showRecoverSurface() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.showRecoverSurface();
        }
    }

    @Override // io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.Host
    @Nullable
    public Activity getActivity() {
        Context context = this.context;
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    @Override // io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.Host
    @NonNull
    public Lifecycle getLifecycle() {
        throw new IllegalAccessError("not supported");
    }

    @Override // io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.Host
    @NonNull
    public FlutterShellArgs getFlutterShellArgs() {
        if (this.args.containsKey(ARG_FLUTTER_INITIALIZATION_ARGS)) {
            String[] stringArray = this.args.getStringArray(ARG_FLUTTER_INITIALIZATION_ARGS);
            if (stringArray != null) {
                return new FlutterShellArgs(stringArray);
            }
        } else {
            Context context = this.context;
            if ((context instanceof Activity) && ((Activity) context).getIntent() != null) {
                return FlutterShellArgs.fromIntent(((Activity) this.context).getIntent());
            }
        }
        return new FlutterShellArgs(new String[0]);
    }

    @Override // io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.Host
    @Nullable
    public String getCachedEngineId() {
        return getArguments().getString(ARG_CACHED_ENGINE_ID, null);
    }

    @Override // io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.Host
    public boolean shouldDestroyEngineWithHost() {
        boolean z = getArguments().getBoolean(ARG_DESTROY_ENGINE_WITH_FRAGMENT, false);
        return (getCachedEngineId() != null || this.delegate.isFlutterEngineFromHost()) ? z : getArguments().getBoolean(ARG_DESTROY_ENGINE_WITH_FRAGMENT, true);
    }

    @Override // io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.Host
    @NonNull
    @Nullable
    public RenderMode getRenderMode() {
        return RenderMode.valueOf(getArguments().getString(ARG_FLUTTERVIEW_RENDER_MODE, RenderMode.surface.name()));
    }

    @Override // io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.Host
    @NonNull
    public TransparencyMode getTransparencyMode() {
        return TransparencyMode.valueOf(getArguments().getString(ARG_FLUTTERVIEW_TRANSPARENCY_MODE, TransparencyMode.opaque.name()));
    }

    @Override // io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.Host, io.unicorn.embedding.android.SplashScreenProvider
    @Nullable
    public SplashScreen provideSplashScreen() {
        ComponentCallbacks2 activity = getActivity();
        if (activity instanceof SplashScreenProvider) {
            return ((SplashScreenProvider) activity).provideSplashScreen();
        }
        SplashScreen splashScreen = this.splashScreen;
        if (splashScreen != null) {
            return splashScreen;
        }
        return null;
    }

    @Override // io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.Host, io.unicorn.embedding.android.FlutterEngineProvider
    @Nullable
    public FlutterEngine provideFlutterEngine(@NonNull Context context) {
        ComponentCallbacks2 activity = getActivity();
        if (!(activity instanceof FlutterEngineProvider)) {
            return null;
        }
        Log.m86431v(TAG, "Deferring to attached Activity to provide a FlutterEngine.");
        return ((FlutterEngineProvider) activity).provideFlutterEngine(getContext());
    }

    @Override // io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.Host, io.unicorn.embedding.android.FlutterEngineConfigurator
    public void configureFlutterEngine(@NonNull FlutterEngine flutterEngine) {
        ComponentCallbacks2 activity = getActivity();
        if (activity instanceof FlutterEngineConfigurator) {
            ((FlutterEngineConfigurator) activity).configureFlutterEngine(flutterEngine);
        }
    }

    @Override // io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.Host, io.unicorn.embedding.android.FlutterEngineConfigurator
    public void cleanUpFlutterEngine(@NonNull FlutterEngine flutterEngine) {
        ComponentCallbacks2 activity = getActivity();
        if (activity instanceof FlutterEngineConfigurator) {
            ((FlutterEngineConfigurator) activity).cleanUpFlutterEngine(flutterEngine);
        }
    }

    @Override // io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.Host
    public boolean shouldAttachEngineToActivity() {
        return getArguments().getBoolean(ARG_SHOULD_ATTACH_ENGINE_TO_ACTIVITY);
    }

    @Override // io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.Host
    public void onFlutterUiDisplayed() {
        ComponentCallbacks2 activity = getActivity();
        if (activity instanceof FlutterUiDisplayListener) {
            ((FlutterUiDisplayListener) activity).onFlutterUiDisplayed();
        }
        Iterator<IWeexUiDisplayListener> it = this.mWeexUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().onWeexUiDisplayed();
        }
    }

    @Override // io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.Host
    public void onFlutterUiNoLongerDisplayed() {
        ComponentCallbacks2 activity = getActivity();
        if (activity instanceof FlutterUiDisplayListener) {
            ((FlutterUiDisplayListener) activity).onFlutterUiNoLongerDisplayed();
        }
        Iterator<IWeexUiDisplayListener> it = this.mWeexUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().onWeexUiNoLongerDisplayed();
        }
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void addOnFirstFrameRenderedListener(IWeexUiDisplayListener iWeexUiDisplayListener) {
        this.mWeexUiDisplayListeners.add(iWeexUiDisplayListener);
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void removeOnFirstFrameRenderedListener(@NonNull IWeexUiDisplayListener iWeexUiDisplayListener) {
        this.mWeexUiDisplayListeners.remove(iWeexUiDisplayListener);
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void setWeexUnicornListener(@NonNull IWeexUnicornListener iWeexUnicornListener) {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.setWeexUnicornListener(iWeexUnicornListener);
        }
    }

    @Override // io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.Host
    public boolean shouldRestoreAndSaveState() {
        if (getArguments().containsKey(ARG_ENABLE_STATE_RESTORATION)) {
            return getArguments().getBoolean(ARG_ENABLE_STATE_RESTORATION);
        }
        return getCachedEngineId() == null;
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void setOnOverscrollListener(IRenderComponent.OverscrollListener overscrollListener) {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate == null || flutterActivityAndFragmentDelegate.getFlutterEngine() == null) {
            return;
        }
        this.delegate.getFlutterEngine().getEngineChannel().setOnOverscrollListener(overscrollListener);
    }

    @Override // io.unicorn.embedding.android.IUnicornComponent, com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void onTrimMemory(int i) {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.onTrimMemory(i);
        }
    }

    @Override // io.unicorn.embedding.android.IUnicornComponent, com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void validRenderSurface() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.validRenderSurface();
        }
    }

    @Override // io.unicorn.embedding.android.IUnicornComponent, com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void invalidRenderSurface() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.invalidRenderSurface();
        }
    }

    @Override // io.unicorn.embedding.android.IUnicornComponent, com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void invalidGlContext() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate == null || flutterActivityAndFragmentDelegate.getFlutterEngine() == null || RenderMode.image == getRenderMode()) {
            return;
        }
        this.delegate.getFlutterEngine().getFlutterJNI().invalidGlContext();
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void forceBeginFrame() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate == null || flutterActivityAndFragmentDelegate.getFlutterEngine() == null) {
            return;
        }
        this.delegate.getFlutterEngine().getEngineChannel().forceBeginFrame();
    }

    @Override // io.unicorn.embedding.android.IUnicornComponent, com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void updateViewport() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.updateViewport();
        }
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public Map<String, String> checkPlatformViewWhiteScreen(int i) {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null && flutterActivityAndFragmentDelegate.getFlutterEngine() != null) {
            return ((WeexPlatformView) this.delegate.getFlutterEngine().getPlatformViewsController().getEmbeddedViewById(i)).checkWhiteScreenInfo();
        }
        return new HashMap();
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void refreshPixelCheckTime() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate == null || flutterActivityAndFragmentDelegate.getFlutterEngine() == null) {
            return;
        }
        this.delegate.getFlutterEngine().getEngineChannel().refreshPixelCheckTime();
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void stopPixelCheck() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate == null || flutterActivityAndFragmentDelegate.getFlutterEngine() == null) {
            return;
        }
        this.delegate.getFlutterEngine().getEngineChannel().stopPixelCheck();
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void setRenderSurfaceSize(int i, int i2) {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.setRenderSurfaceSize(i, i2);
        }
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void setOnSurfaceTextureListener(IRenderComponent.SurfaceTextureListener surfaceTextureListener) {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.setOnSurfaceTextureListener(surfaceTextureListener);
        }
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void invokeMethod(@NonNull String str, @Nullable Object obj) {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate == null || flutterActivityAndFragmentDelegate.getFlutterEngine() == null) {
            return;
        }
        this.delegate.getFlutterEngine().getEngineChannel().invokeMethod(str, obj);
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void onViewAppear() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.onViewVisible();
        }
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void onViewDisappear() {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.onViewInvisible();
        }
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void onTouchEvent(@NonNull MotionEvent motionEvent) {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.onTouchEvent(motionEvent);
        }
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void dispatchExternalEvent(@NonNull WeexExternalEvent weexExternalEvent) throws WeexExternalEventCheckException {
        WeexExternalEventType externalEventType = weexExternalEvent.getExternalEventType();
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate == null || flutterActivityAndFragmentDelegate.getFlutterEngine() == null) {
            return;
        }
        if (externalEventType == WeexExternalEventType.START) {
            boolean z = this.mExternalEventIsStart;
            if (z) {
                throw WeexExternalEventCheckException.fromState(z, externalEventType);
            }
            this.mExternalEventIsStart = true;
        } else if (externalEventType == WeexExternalEventType.UPDATE) {
            boolean z2 = this.mExternalEventIsStart;
            if (!z2) {
                throw WeexExternalEventCheckException.fromState(z2, externalEventType);
            }
        } else if (externalEventType == WeexExternalEventType.END || externalEventType == WeexExternalEventType.CANCEL) {
            boolean z3 = this.mExternalEventIsStart;
            if (!z3) {
                throw WeexExternalEventCheckException.fromState(z3, externalEventType);
            }
            this.mExternalEventIsStart = false;
        }
        this.delegate.getFlutterEngine().getEngineChannel().dispatchExternalEvent(weexExternalEvent);
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IRenderComponent
    public void updateScreenSize(float f, float f2) {
        FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate = this.delegate;
        if (flutterActivityAndFragmentDelegate != null) {
            flutterActivityAndFragmentDelegate.updateScreenSize(f, f2);
        }
    }
}
