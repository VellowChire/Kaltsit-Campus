package io.unicorn.embedding.android;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.Lifecycle;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.weex_framework.listeners.IWeexUnicornListener;
import com.taobao.android.weex_framework.p1469ui.IRenderComponent;
import com.taobao.android.weex_framework.util.WeexConfigUtil;
import com.taobao.android.weex_framework.util.WeexTracing;
import io.unicorn.Log;
import io.unicorn.embedding.engine.FlutterEngine;
import io.unicorn.embedding.engine.FlutterEngineCache;
import io.unicorn.embedding.engine.FlutterShellArgs;
import io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener;
import java.util.Arrays;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: loaded from: classes8.dex */
public final class FlutterActivityAndFragmentDelegate {
    private static final String FRAMEWORK_RESTORATION_BUNDLE_KEY = "framework";
    private static final String PLUGINS_RESTORATION_BUNDLE_KEY = "plugins";
    private static final String TAG = "FlutterActivityAndFragmentDelegate";
    private Context context;

    @Nullable
    private FlutterEngine flutterEngine;

    @NonNull
    private Host host;
    private boolean isFlutterEngineFromHost;
    private int[] preRenderingViewport;
    private UnicornSurfaceTexture unicornSurfaceTexture;

    @Nullable
    private UnicornView unicornView;
    private boolean isPreLayout = false;

    @NonNull
    private final FlutterUiDisplayListener flutterUiDisplayListener = new FlutterUiDisplayListenerImpl(this);
    private final ComponentCallbacks2 componentCallbacks = new ComponentCallbacks2Impl(this);
    private boolean isFirstFrameRendered = false;

    public interface Host extends SplashScreenProvider, FlutterEngineProvider, FlutterEngineConfigurator {
        @Override // io.unicorn.embedding.android.FlutterEngineConfigurator
        void cleanUpFlutterEngine(@NonNull FlutterEngine flutterEngine);

        @Override // io.unicorn.embedding.android.FlutterEngineConfigurator
        void configureFlutterEngine(@NonNull FlutterEngine flutterEngine);

        @Nullable
        Activity getActivity();

        @Nullable
        String getCachedEngineId();

        @NonNull
        Context getContext();

        @NonNull
        FlutterShellArgs getFlutterShellArgs();

        @NonNull
        Lifecycle getLifecycle();

        @NonNull
        @Nullable
        RenderMode getRenderMode();

        @NonNull
        TransparencyMode getTransparencyMode();

        void onFlutterSurfaceViewCreated(@NonNull UnicornSurfaceView unicornSurfaceView);

        void onFlutterTextureViewCreated(@NonNull UnicornTextureView unicornTextureView);

        void onFlutterUiDisplayed();

        void onFlutterUiNoLongerDisplayed();

        @Override // io.unicorn.embedding.android.FlutterEngineProvider
        @Nullable
        FlutterEngine provideFlutterEngine(@NonNull Context context);

        @Override // io.unicorn.embedding.android.SplashScreenProvider
        @Nullable
        SplashScreen provideSplashScreen();

        boolean shouldAttachEngineToActivity();

        boolean shouldDestroyEngineWithHost();

        boolean shouldRestoreAndSaveState();
    }

    private void doInitialFlutterViewRun() {
    }

    public FlutterActivityAndFragmentDelegate(@NonNull Host host) {
        this.host = host;
    }

    public static void preloadClass() {
        FlutterUiDisplayListenerImpl.preloadClass();
        ComponentCallbacks2Impl.preloadClass();
    }

    public void release() {
        this.host = null;
        this.flutterEngine = null;
        this.unicornView = null;
    }

    @Nullable
    public FlutterEngine getFlutterEngine() {
        return this.flutterEngine;
    }

    public boolean isFlutterEngineFromHost() {
        return this.isFlutterEngineFromHost;
    }

    public void onAttach(@NonNull Context context) {
        ensureAlive();
        this.context = context;
        context.registerComponentCallbacks(this.componentCallbacks);
        if (this.flutterEngine == null) {
            setupFlutterEngine();
        }
        if (this.host.shouldAttachEngineToActivity()) {
            Log.m86431v(TAG, "Attaching FlutterEngine to the Activity that owns this Fragment.");
            this.flutterEngine.attachPlatformViewsController(context);
        }
        this.host.configureFlutterEngine(this.flutterEngine);
    }

    @VisibleForTesting
    public void setupFlutterEngine() {
        Log.m86431v(TAG, "Setting up FlutterEngine.");
        String cachedEngineId = this.host.getCachedEngineId();
        if (cachedEngineId != null) {
            FlutterEngine flutterEngine = FlutterEngineCache.getInstance().get(cachedEngineId);
            this.flutterEngine = flutterEngine;
            this.isFlutterEngineFromHost = true;
            if (flutterEngine != null) {
                return;
            }
            throw new IllegalStateException("The requested cached FlutterEngine did not exist in the FlutterEngineCache: '" + cachedEngineId + DXBindingXConstant.SINGLE_QUOTE);
        }
        Host host = this.host;
        FlutterEngine flutterEngineProvideFlutterEngine = host.provideFlutterEngine(host.getContext());
        this.flutterEngine = flutterEngineProvideFlutterEngine;
        if (flutterEngineProvideFlutterEngine != null) {
            this.isFlutterEngineFromHost = true;
            return;
        }
        Log.m86431v(TAG, "No preferred FlutterEngine was provided. Creating a new FlutterEngine for this FlutterFragment.");
        this.flutterEngine = new FlutterEngine(this.host.getContext(), this.host.getFlutterShellArgs().toArray());
        this.isFlutterEngineFromHost = false;
    }

    public void onPreRendering(int i, int i2) {
        android.util.Log.i(TAG, "onPreRendering [" + i + ", " + i2 + "]");
        if (i <= 0 || i2 <= 0) {
            Log.m86433w(TAG, "Illegal width or height of viewport");
            return;
        }
        ensureAlive();
        this.preRenderingViewport = new int[]{i, i2};
        this.isPreLayout = true;
    }

    public int forcePreRender() {
        UnicornView unicornView = this.unicornView;
        int[] iArr = this.preRenderingViewport;
        unicornView.convertToOnScreenSurface(iArr[0], iArr[1]);
        return this.unicornView.promoteRenderSurface();
    }

    @NonNull
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle, @Nullable final Integer num) {
        boolean z = num != null;
        Log.m86431v(TAG, "Creating FlutterView.");
        WeexTracing.begin("onCreateView");
        WeexTracing.begin("onCreateView/newView");
        ensureAlive();
        if (this.host.getRenderMode() == RenderMode.surface) {
            Context context = this.host.getContext();
            TransparencyMode transparencyMode = this.host.getTransparencyMode();
            TransparencyMode transparencyMode2 = TransparencyMode.transparent;
            final UnicornSurfaceView unicornSurfaceView = new UnicornSurfaceView(context, null, transparencyMode == transparencyMode2);
            this.host.onFlutterSurfaceViewCreated(unicornSurfaceView);
            this.unicornView = new UnicornView(this.host.getContext(), unicornSurfaceView);
            if (this.host.getTransparencyMode() != transparencyMode2 && z) {
                unicornSurfaceView.getHolder().setFormat(-2);
                unicornSurfaceView.setZOrderMediaOverlay(true);
                unicornSurfaceView.setAlpha(0.0f);
                final SurfaceView surfaceView = new SurfaceView(this.host.getContext());
                surfaceView.getHolder().addCallback(new SurfaceHolder.Callback2() { // from class: io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.1
                    @Override // android.view.SurfaceHolder.Callback
                    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                    }

                    @Override // android.view.SurfaceHolder.Callback
                    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                    }

                    @Override // android.view.SurfaceHolder.Callback2
                    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
                    }

                    @Override // android.view.SurfaceHolder.Callback
                    public void surfaceCreated(SurfaceHolder surfaceHolder) {
                        Canvas canvasLockCanvas = surfaceHolder.lockCanvas();
                        canvasLockCanvas.drawColor(num.intValue());
                        surfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
                    }
                });
                this.unicornView.addOnFirstFrameRenderedListener(new FlutterUiDisplayListener() { // from class: io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.2
                    @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
                    public void onFlutterUiNoLongerDisplayed() {
                    }

                    @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
                    public void onFlutterUiDisplayed() {
                        if (surfaceView.getParent() == FlutterActivityAndFragmentDelegate.this.unicornView) {
                            FlutterActivityAndFragmentDelegate.this.unicornView.removeView(surfaceView);
                        }
                        unicornSurfaceView.setZOrderOnTop(false);
                        FlutterActivityAndFragmentDelegate.this.unicornView.post(new Runnable() { // from class: io.unicorn.embedding.android.FlutterActivityAndFragmentDelegate.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                FlutterActivityAndFragmentDelegate.this.unicornView.removeOnFirstFrameRenderedListener(this);
                            }
                        });
                    }
                });
                this.unicornView.addView(surfaceView, 0, new FrameLayout.LayoutParams(-1, -1));
            }
        } else if (this.host.getRenderMode() == RenderMode.texture) {
            UnicornTextureView unicornTextureView = new UnicornTextureView(this.host.getContext(), this.host.getTransparencyMode() == TransparencyMode.transparent);
            this.host.onFlutterTextureViewCreated(unicornTextureView);
            this.unicornView = new UnicornView(this.host.getContext(), unicornTextureView);
        } else if (this.host.getRenderMode() == RenderMode.image) {
            this.unicornView = new UnicornView(this.host.getContext(), new UnicornImageView(this.host.getContext()));
        } else if (this.host.getRenderMode() == RenderMode.offscreen) {
            this.unicornSurfaceTexture = new UnicornSurfaceTexture(this.host.getContext());
            this.unicornView = new UnicornView(this.host.getContext(), this.unicornSurfaceTexture);
        }
        this.unicornView.addOnFirstFrameRenderedListener(this.flutterUiDisplayListener);
        WeexTracing.end("onCreateView/newView");
        this.unicornView.setSplashView(this.host.provideSplashScreen());
        Log.m86431v(TAG, "Attaching FlutterEngine to FlutterView.");
        this.unicornView.attachToFlutterEngine(this.flutterEngine);
        if (this.isPreLayout) {
            UnicornView unicornView = this.unicornView;
            int[] iArr = this.preRenderingViewport;
            unicornView.setViewportMetrics(iArr[0], iArr[1]);
        }
        WeexTracing.end("onCreateView");
        return this.unicornView;
    }

    public void setRenderSurfaceSize(int i, int i2) {
        UnicornSurfaceTexture unicornSurfaceTexture = this.unicornSurfaceTexture;
        if (unicornSurfaceTexture != null) {
            unicornSurfaceTexture.setBufferSize(i, i2);
            this.unicornView.setViewportMetrics(i, i2);
        }
    }

    public void setOnSurfaceTextureListener(IRenderComponent.SurfaceTextureListener surfaceTextureListener) {
        UnicornSurfaceTexture unicornSurfaceTexture = this.unicornSurfaceTexture;
        if (unicornSurfaceTexture != null) {
            unicornSurfaceTexture.setOnSurfaceTextureListener(surfaceTextureListener);
        }
    }

    public void onTouchEvent(@NonNull MotionEvent motionEvent) {
        UnicornView unicornView = this.unicornView;
        if (unicornView != null) {
            unicornView.onTouchEvent(motionEvent);
        }
    }

    public void updateScreenSize(float f, float f2) {
        UnicornView unicornView = this.unicornView;
        if (unicornView != null) {
            unicornView.updateScreenSize(f, f2);
        }
    }

    public void onActivityCreated(@Nullable Bundle bundle) {
        Log.m86431v(TAG, "onActivityCreated. Giving framework and plugins an opportunity to restore state.");
        ensureAlive();
        doInitialFlutterViewRun();
    }

    public void onStart() {
        Log.m86431v(TAG, "onStart()");
        ensureAlive();
        this.flutterEngine.getPlatformViewsController().onActivityStart();
    }

    public void onResume() {
        Log.m86431v(TAG, "onResume()");
        ensureAlive();
        this.flutterEngine.getLifecycleChannel().appIsResumed();
        this.flutterEngine.getPlatformViewsController().onActivityResume();
        UnicornView unicornView = this.unicornView;
        if (unicornView != null) {
            unicornView.onResume();
        }
    }

    public void onPostResume() {
        Log.m86431v(TAG, "onPostResume()");
        ensureAlive();
        if (this.flutterEngine != null) {
            return;
        }
        Log.m86433w(TAG, "onPostResume() invoked before FlutterFragment was attached to an Activity.");
    }

    public void onPause() {
        Log.m86431v(TAG, "onPause()");
        ensureAlive();
        this.flutterEngine.getLifecycleChannel().appIsInactive();
        this.flutterEngine.getPlatformViewsController().onActivityPause();
    }

    public void onStop() {
        Log.m86431v(TAG, "onStop()");
        ensureAlive();
        this.flutterEngine.getLifecycleChannel().appIsPaused();
        this.flutterEngine.getPlatformViewsController().onActivityStop();
    }

    public void onDestroyView() {
        Log.m86431v(TAG, "onDestroyView()");
        ensureAlive();
        this.unicornView.detachFromFlutterEngine();
        this.unicornView.removeOnFirstFrameRenderedListener(this.flutterUiDisplayListener);
        this.flutterEngine.getPlatformViewsController().onActivityDestroy();
    }

    public void onViewVisible() {
        this.flutterEngine.getLifecycleChannel().appIsResumed();
    }

    public void onViewInvisible() {
        this.flutterEngine.getLifecycleChannel().appIsPaused();
    }

    public void convertToSurfaceView() {
        UnicornView unicornView = this.unicornView;
        if (unicornView != null) {
            unicornView.convertToSurfaceView();
        }
    }

    public void convertToTextureView() {
        UnicornView unicornView = this.unicornView;
        if (unicornView != null) {
            unicornView.convertToTextureView();
        }
    }

    public void validRenderSurface() {
        UnicornView unicornView = this.unicornView;
        if (unicornView != null) {
            unicornView.validRenderSurface();
        }
    }

    public void invalidRenderSurface() {
        UnicornView unicornView = this.unicornView;
        if (unicornView != null) {
            unicornView.invalidRenderSurface();
        }
    }

    public void updateViewport() {
        UnicornView unicornView = this.unicornView;
        if (unicornView != null) {
            unicornView.updateViewport();
        }
    }

    public void setWeexUnicornListener(IWeexUnicornListener iWeexUnicornListener) {
        UnicornView unicornView = this.unicornView;
        if (unicornView != null) {
            unicornView.setWeexUnicornListener(iWeexUnicornListener);
        }
    }

    public void onSaveInstanceState(@Nullable Bundle bundle) {
        Log.m86431v(TAG, "onSaveInstanceState. Giving framework and plugins an opportunity to save state.");
        ensureAlive();
        if (this.host.shouldAttachEngineToActivity()) {
            bundle.putBundle(PLUGINS_RESTORATION_BUNDLE_KEY, new Bundle());
        }
    }

    public void onDetach() {
        Log.m86431v(TAG, "onDetach()");
        ensureAlive();
        this.host.cleanUpFlutterEngine(this.flutterEngine);
        if (this.host.shouldAttachEngineToActivity()) {
            Log.m86431v(TAG, "Detaching FlutterEngine from the Activity that owns this Fragment.");
        }
        this.flutterEngine.getLifecycleChannel().appIsDetached();
        if (this.host.shouldDestroyEngineWithHost()) {
            if (!WeexConfigUtil.enableEngineReuse() || !this.flutterEngine.isValid() || !this.flutterEngine.canBeCached() || (!FlutterEngineCache.getInstance().recycleEngine(this.flutterEngine))) {
                this.flutterEngine.destroy();
            }
            if (this.host.getCachedEngineId() != null) {
                FlutterEngineCache.getInstance().remove(this.host.getCachedEngineId());
            }
            this.flutterEngine = null;
        }
        this.context.unregisterComponentCallbacks(this.componentCallbacks);
        this.context = null;
    }

    public void onBackPressed() {
        ensureAlive();
        if (this.flutterEngine != null) {
            Log.m86431v(TAG, "Forwarding onBackPressed() to FlutterEngine.");
        } else {
            Log.m86433w(TAG, "Invoked onBackPressed() before FlutterFragment was attached to an Activity.");
        }
    }

    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        ensureAlive();
        if (this.flutterEngine != null) {
            Log.m86431v(TAG, "Forwarding onRequestPermissionsResult() to FlutterEngine:\nrequestCode: " + i + "\npermissions: " + Arrays.toString(strArr) + "\ngrantResults: " + Arrays.toString(iArr));
            return;
        }
        Log.m86433w(TAG, "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity.");
    }

    public void onNewIntent(@NonNull Intent intent) {
        ensureAlive();
        if (this.flutterEngine != null) {
            Log.m86431v(TAG, "Forwarding onNewIntent() to FlutterEngine.");
        } else {
            Log.m86433w(TAG, "onNewIntent() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        ensureAlive();
        if (this.flutterEngine != null) {
            Log.m86431v(TAG, "Forwarding onActivityResult() to FlutterEngine:\nrequestCode: " + i + "\nresultCode: " + i2 + "\n" + ResponseProtocolType.DATA + intent);
            return;
        }
        Log.m86433w(TAG, "onActivityResult() invoked before FlutterFragment was attached to an Activity.");
    }

    public void onUserLeaveHint() {
        ensureAlive();
        if (this.flutterEngine != null) {
            Log.m86431v(TAG, "Forwarding onUserLeaveHint() to FlutterEngine.");
        } else {
            Log.m86433w(TAG, "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    public void onTrimMemory(int i) {
        ensureAlive();
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine != null) {
            if (!this.isFirstFrameRendered || i < 10) {
                return;
            }
            flutterEngine.getUnicornExecutor().notifyLowMemoryWarning();
            return;
        }
        Log.m86433w(TAG, "onTrimMemory() invoked before FlutterFragment was attached to an Activity.");
    }

    public void onLowMemory() {
        Log.m86431v(TAG, "Forwarding onLowMemory() to FlutterEngine.");
        ensureAlive();
        this.flutterEngine.getUnicornExecutor().notifyLowMemoryWarning();
    }

    public void showRecoverSurface() {
        this.flutterEngine.getEngineChannel().stopListScroll();
        ensureAlive();
        this.flutterEngine.getLifecycleChannel().appIsPaused();
        this.unicornView.showRecoverSurface();
    }

    private void ensureAlive() {
        if (this.host == null) {
            throw new IllegalStateException("Cannot execute method on a destroyed FlutterActivityAndFragmentDelegate.");
        }
    }

    public static class ComponentCallbacks2Impl implements ComponentCallbacks2 {
        private final FlutterActivityAndFragmentDelegate delegate;

        public static void preloadClass() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(@NonNull Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        public ComponentCallbacks2Impl(FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate) {
            this.delegate = flutterActivityAndFragmentDelegate;
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i) {
            if (this.delegate.flutterEngine != null && Build.VERSION.SDK_INT >= 29 && i == 80) {
                this.delegate.flutterEngine.getPlatformViewsController().invalidate();
            }
            this.delegate.onTrimMemory(i);
        }
    }

    public static class FlutterUiDisplayListenerImpl implements FlutterUiDisplayListener {
        private final FlutterActivityAndFragmentDelegate delegate;

        public static void preloadClass() {
        }

        public FlutterUiDisplayListenerImpl(FlutterActivityAndFragmentDelegate flutterActivityAndFragmentDelegate) {
            this.delegate = flutterActivityAndFragmentDelegate;
        }

        @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
        public void onFlutterUiDisplayed() {
            this.delegate.host.onFlutterUiDisplayed();
            this.delegate.isFirstFrameRendered = true;
        }

        @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
        public void onFlutterUiNoLongerDisplayed() {
            this.delegate.host.onFlutterUiNoLongerDisplayed();
        }
    }
}
