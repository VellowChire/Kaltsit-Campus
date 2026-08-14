package com.taobao.android.fcanvas.integration;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.taobao.android.fcanvas.integration.FCanvasNativeInterface;
import com.taobao.android.fcanvas.integration.RenderSurface;
import com.taobao.android.fcanvas.integration.adapter.OnCanvasErrorListener;
import com.taobao.android.fcanvas.integration.adapter.OnCanvasFirstFrameFinishListener;
import com.taobao.android.fcanvas.integration.bridge.FCanvasJNIBridge;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class FCanvasInstance implements RenderSurface.LifecycleListener {

    @NonNull
    private final String mCanvasViewId;
    private final FrameLayout mCanvasWrapperView;
    private Configuration mConfiguration;
    private final FCanvasJNIBridge mFCanvasJNIBridge;

    @NonNull
    private final FCanvasNativeInterface mFCanvasNativeInterface;
    private final FCanvas mHost;
    private RenderMode mRenderMode;
    private RenderSurface mRenderSurface;
    private VsyncScheduler mVsyncScheduler;

    public enum ContainerType {
        Unknown,
        Widget_1_0_Legacy,
        Widget_2_0_Legacy,
        Widget_3_0_Or_Weex,
        Widget_2_0,
        MiniApp,
        MiniGame
    }

    public static final class ProfileOptions {
        public boolean enableProfileFrame;
        public boolean enableProfileMemory;
    }

    public enum RenderMode {
        surface,
        texture
    }

    public enum RenderType {
        canvas2D,
        webGL
    }

    @Deprecated
    public static void preloadImage(String str, Bitmap bitmap, FCanvasNativeInterface.ImageLoadCallback imageLoadCallback) {
    }

    @Deprecated
    public void performVsyncForMWidget(String str, long j) {
    }

    public FCanvasInstance(@NonNull Context context, @NonNull String str, @Nullable String str2, @NonNull Configuration configuration, @NonNull FCanvas fCanvas) {
        this.mConfiguration = configuration;
        this.mHost = fCanvas;
        this.mCanvasViewId = str;
        setupCanvasRuntime(configuration.isEnableJSI(), configuration.getDpr(), str2);
        FCanvasJNIBridge fCanvasJNIBridge = new FCanvasJNIBridge();
        this.mFCanvasJNIBridge = fCanvasJNIBridge;
        fCanvasJNIBridge.attachToNative(str);
        VsyncScheduler vsyncSchedulerCreateInstance = VsyncScheduler.createInstance(fCanvasJNIBridge, configuration.useFixedFrameRate30);
        this.mVsyncScheduler = vsyncSchedulerCreateInstance;
        fCanvasJNIBridge.bindVsyncScheduler(vsyncSchedulerCreateInstance);
        this.mCanvasWrapperView = new FrameLayout(context);
        this.mFCanvasNativeInterface = new FCanvasNativeInterface(fCanvasJNIBridge);
        if (configuration.isOffScreen()) {
            createOffScreenCanvas(configuration.mContainerType, configuration.getCanvasWidth(), configuration.getCanvasHeight());
        } else {
            createOnScreenCanvas(configuration.mContainerType, configuration.getCanvasWidth(), configuration.getCanvasHeight());
        }
        setupCanvasView(context, configuration.getRenderMode(), str, configuration.isOpaqueBackground());
        RenderSurface renderSurface = this.mRenderSurface;
        if (renderSurface != null) {
            View canvasView = renderSurface.getCanvasView();
            if (canvasView instanceof TextureView) {
                CanvasViewManager.getInstance().putWith(str, (TextureView) canvasView);
            }
        } else {
            fCanvas.printLog(3, "create render surface failed", null);
        }
        final OnCanvasFirstFrameFinishListener onCanvasFirstFrameFinishListener = configuration.getOnCanvasFirstFrameFinishListener();
        FCanvasJNIBridge.setOnCanvasFirstFrameListener(str, new OnCanvasFirstFrameFinishListener() { // from class: com.taobao.android.fcanvas.integration.FCanvasInstance.1
            @Override // com.taobao.android.fcanvas.integration.adapter.OnCanvasFirstFrameFinishListener
            public void onCanvasFirstFrameFinish() {
                View canvasView2;
                if (FCanvasInstance.this.mRenderSurface != null && FCanvasInstance.this.mRenderMode == RenderMode.surface && (canvasView2 = FCanvasInstance.this.mRenderSurface.getCanvasView()) != null) {
                    canvasView2.setAlpha(1.0f);
                }
                OnCanvasFirstFrameFinishListener onCanvasFirstFrameFinishListener2 = onCanvasFirstFrameFinishListener;
                if (onCanvasFirstFrameFinishListener2 != null) {
                    onCanvasFirstFrameFinishListener2.onCanvasFirstFrameFinish();
                }
            }
        });
    }

    @Override // com.taobao.android.fcanvas.integration.RenderSurface.LifecycleListener
    public void surfaceCreated() {
        VsyncScheduler vsyncScheduler = this.mVsyncScheduler;
        if (vsyncScheduler != null) {
            vsyncScheduler.begin();
        }
    }

    @Override // com.taobao.android.fcanvas.integration.RenderSurface.LifecycleListener
    public void surfaceDestroyed() {
        VsyncScheduler vsyncScheduler = this.mVsyncScheduler;
        if (vsyncScheduler != null) {
            vsyncScheduler.end();
        }
    }

    private void setupCanvasView(@NonNull final Context context, final RenderMode renderMode, @NonNull final String str, final boolean z) {
        this.mRenderMode = renderMode;
        final FCanvasRenderer fCanvasRenderer = new FCanvasRenderer(this.mFCanvasJNIBridge, this.mCanvasViewId);
        RenderSurface renderSurface = setupRenderSurface(context, renderMode, RenderType.canvas2D, z);
        renderSurface.attachToRenderer(fCanvasRenderer);
        this.mRenderSurface = renderSurface;
        this.mCanvasWrapperView.addView(renderSurface.getCanvasView());
        FCanvasJNIBridge.setOnCanvasTypeChangedListener(str, new FCanvasJNIBridge.OnCanvasTypeChangedListener() { // from class: com.taobao.android.fcanvas.integration.FCanvasInstance.2
            @Override // com.taobao.android.fcanvas.integration.bridge.FCanvasJNIBridge.OnCanvasTypeChangedListener
            @UiThread
            public void onCanvasTypeChanged(String str2, boolean z2) {
                if (Looper.myLooper() == Looper.getMainLooper() && str.equals(str2) && z2) {
                    try {
                        if (FCanvasInstance.this.mCanvasWrapperView.getChildCount() > 0) {
                            FCanvasInstance.this.mRenderSurface.detachFromRenderer();
                            FCanvasInstance.this.mHost.printLog(1, "make new textureView and switch to webGL context", null);
                            FCanvasInstance fCanvasInstance = FCanvasInstance.this;
                            fCanvasInstance.mRenderSurface = fCanvasInstance.setupRenderSurface(context, renderMode, RenderType.webGL, z);
                            FCanvasInstance.this.mRenderSurface.attachToRenderer(fCanvasRenderer);
                            FCanvasInstance.this.mCanvasWrapperView.removeAllViews();
                            FCanvasInstance.this.mCanvasWrapperView.addView(FCanvasInstance.this.mRenderSurface.getCanvasView());
                            View canvasView = FCanvasInstance.this.mRenderSurface.getCanvasView();
                            if (canvasView instanceof TextureView) {
                                CanvasViewManager.getInstance().putWith(FCanvasInstance.this.mCanvasViewId, (TextureView) canvasView);
                            }
                        }
                    } catch (Throwable th) {
                        FCanvasInstance.this.mHost.printLog(3, "unable change to webGL mode", th);
                    }
                }
            }
        });
    }

    private void createOnScreenCanvas(ContainerType containerType, int i, int i2) {
        this.mFCanvasNativeInterface.createOnScreenCanvas(this.mCanvasViewId, parseContainerType(containerType), i, i2);
        this.mHost.printLog(0, "[FCanvasInstance] createOnScreenCanvas(" + i + SymbolExpUtil.SYMBOL_COMMA + i2 + ") success. canvasId:" + this.mCanvasViewId, null);
    }

    public void notifyMemoryPressure() {
        FCanvasJNIBridge fCanvasJNIBridge = this.mFCanvasJNIBridge;
        if (fCanvasJNIBridge != null) {
            fCanvasJNIBridge.notifyMemoryPressure(this.mCanvasViewId);
        }
    }

    public void setProfileEnabled(boolean z) {
        ProfileOptions profileOptions = new ProfileOptions();
        profileOptions.enableProfileFrame = z;
        profileOptions.enableProfileMemory = z;
        setProfileEnabled(profileOptions);
    }

    public void setProfileEnabled(@NonNull ProfileOptions profileOptions) {
        FCanvasJNIBridge fCanvasJNIBridge = this.mFCanvasJNIBridge;
        if (fCanvasJNIBridge == null || profileOptions == null) {
            return;
        }
        fCanvasJNIBridge.setProfileEnabled(this.mCanvasViewId, profileOptions.enableProfileMemory, profileOptions.enableProfileFrame);
    }

    private void createOffScreenCanvas(ContainerType containerType, int i, int i2) {
        this.mFCanvasNativeInterface.createOffScreenCanvas(this.mCanvasViewId, parseContainerType(containerType), i, i2);
    }

    public void resizeCanvas(int i, int i2, int i3, int i4) {
        if (TextUtils.isEmpty(this.mCanvasViewId)) {
            return;
        }
        this.mFCanvasNativeInterface.resizeCanvas(this.mCanvasViewId, i, i2, i3, i4);
    }

    @Nullable
    public Bitmap makeSnapshot() {
        if (this.mFCanvasJNIBridge == null || TextUtils.isEmpty(this.mCanvasViewId)) {
            return null;
        }
        return this.mFCanvasJNIBridge.makeSnapshot(this.mCanvasViewId);
    }

    public void pause() {
        VsyncScheduler vsyncScheduler = this.mVsyncScheduler;
        if (vsyncScheduler != null) {
            vsyncScheduler.end();
        }
        this.mFCanvasNativeInterface.pause();
    }

    public void resume() {
        VsyncScheduler vsyncScheduler = this.mVsyncScheduler;
        if (vsyncScheduler != null) {
            vsyncScheduler.begin();
        }
        this.mFCanvasNativeInterface.resume();
    }

    public void destroy() {
        RenderSurface renderSurface = this.mRenderSurface;
        if (renderSurface != null) {
            renderSurface.detachFromRenderer();
        }
        VsyncScheduler vsyncScheduler = this.mVsyncScheduler;
        if (vsyncScheduler != null) {
            vsyncScheduler.end();
        }
        this.mRenderSurface = null;
        this.mFCanvasJNIBridge.detachFromNativeAndReleaseResources(this.mCanvasViewId);
        this.mFCanvasJNIBridge.clearCallbacks(this.mCanvasViewId);
    }

    public void registerMWidgetAPI(long j, String str) {
        FCanvasJNIBridge.registerCanvasNativeAPI(j, str);
    }

    public void unregisterMWidgetAPI(long j, String str) {
        FCanvasJNIBridge.unRegisterCanvasNativeAPI(j, str);
    }

    public void setJSHandlerForMWidget(String str, Handler handler) {
        FCanvasJNIBridge.setJSHandlerForMWidget(str, handler);
    }

    @Nullable
    public View getCanvasView() {
        return this.mCanvasWrapperView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RenderSurface setupRenderSurface(@NonNull Context context, @NonNull RenderMode renderMode, @NonNull RenderType renderType, boolean z) {
        FCanvas fCanvas = this.mHost;
        RenderSurface fCanvasSurfaceView = renderMode == RenderMode.surface ? new FCanvasSurfaceView(context, fCanvas, false, this.mConfiguration.keepTransparentBeforeRender, renderType) : new FCanvasTextureView(context, fCanvas, renderType);
        fCanvasSurfaceView.setLifecycleListener(this);
        if (fCanvasSurfaceView.getCanvasView() instanceof TextureView) {
            ((TextureView) fCanvasSurfaceView.getCanvasView()).setOpaque(z);
        }
        return fCanvasSurfaceView;
    }

    private void setupCanvasRuntime(boolean z, float f, String str) {
        int i = Build.VERSION.SDK_INT;
        if (str == null) {
            str = "";
        }
        FCanvasJNIBridge.nativeInitializeCanvasRuntime(f, z, i, str);
    }

    private int parseContainerType(ContainerType containerType) {
        if (containerType == null) {
            return 0;
        }
        if (containerType == ContainerType.Widget_1_0_Legacy) {
            return 1;
        }
        if (containerType == ContainerType.Widget_2_0_Legacy) {
            return 2;
        }
        if (containerType == ContainerType.Widget_2_0) {
            return 3;
        }
        if (containerType == ContainerType.MiniApp) {
            return 4;
        }
        if (containerType == ContainerType.Widget_3_0_Or_Weex) {
            return 5;
        }
        return containerType == ContainerType.MiniGame ? 6 : 0;
    }

    @Keep
    public void setFixedFrameRate(boolean z) {
        VsyncScheduler vsyncScheduler = this.mVsyncScheduler;
        if (vsyncScheduler != null) {
            vsyncScheduler.setFixedFrameRate(z);
        }
    }

    public static class Configuration {
        private boolean isEnableJSI;
        private boolean isEnableLogging;
        private boolean isOffScreen;
        private boolean isOpaque;
        private boolean keepTransparentBeforeRender;
        private int mCanvasHeight;
        private int mCanvasWidth;
        private ContainerType mContainerType;
        private float mDpr;
        private OnCanvasErrorListener mOnCanvasErrorListener;
        private OnCanvasFirstFrameFinishListener mOnCanvasFirstFrameFinishListener;
        private RenderMode mRenderMode;
        private boolean useFixedFrameRate30;

        private Configuration(ConfigurationBuilder configurationBuilder) {
            this.useFixedFrameRate30 = false;
            this.mRenderMode = configurationBuilder.mRenderMode != null ? configurationBuilder.mRenderMode : RenderMode.texture;
            this.mOnCanvasErrorListener = configurationBuilder.mOnCanvasErrorListener;
            this.mOnCanvasFirstFrameFinishListener = configurationBuilder.mOnCanvasFirstFrameFinishListener;
            this.isEnableLogging = configurationBuilder.isEnableLogging;
            this.mCanvasWidth = configurationBuilder.mCanvasWidth;
            this.mCanvasHeight = configurationBuilder.mCanvasHeight;
            this.isEnableJSI = configurationBuilder.isEnableJSI;
            this.isOffScreen = configurationBuilder.isOffScreen;
            this.mDpr = configurationBuilder.mDpr;
            this.isOpaque = configurationBuilder.isOpaque;
            this.mContainerType = configurationBuilder.mContainerType;
            this.keepTransparentBeforeRender = configurationBuilder.mKeepTransparentBeforeRender;
            this.useFixedFrameRate30 = configurationBuilder.useFixedFrameRate30;
        }

        public RenderMode getRenderMode() {
            return this.mRenderMode;
        }

        public boolean isEnableLogging() {
            return this.isEnableLogging;
        }

        public OnCanvasErrorListener getOnCanvasErrorListener() {
            return this.mOnCanvasErrorListener;
        }

        public OnCanvasFirstFrameFinishListener getOnCanvasFirstFrameFinishListener() {
            return this.mOnCanvasFirstFrameFinishListener;
        }

        public int getCanvasWidth() {
            return this.mCanvasWidth;
        }

        public int getCanvasHeight() {
            return this.mCanvasHeight;
        }

        public float getDpr() {
            return this.mDpr;
        }

        public boolean isEnableJSI() {
            return this.isEnableJSI;
        }

        public boolean isOffScreen() {
            return this.isOffScreen;
        }

        public boolean isOpaqueBackground() {
            return this.isOpaque;
        }

        public ContainerType getContainerTYpe() {
            return this.mContainerType;
        }

        public boolean keepTransparentBeforeRender() {
            return this.keepTransparentBeforeRender;
        }
    }

    public static class ConfigurationBuilder {
        private boolean isEnableJSI;
        private boolean isEnableLogging;
        private boolean isOffScreen;
        private final int mCanvasHeight;
        private final int mCanvasWidth;
        private final float mDpr;
        private OnCanvasErrorListener mOnCanvasErrorListener;
        private OnCanvasFirstFrameFinishListener mOnCanvasFirstFrameFinishListener;
        private RenderMode mRenderMode;
        private ContainerType mContainerType = ContainerType.Unknown;
        private boolean isOpaque = true;
        private boolean mKeepTransparentBeforeRender = true;
        private boolean useFixedFrameRate30 = false;

        public ConfigurationBuilder(int i, int i2, float f) {
            this.mCanvasWidth = Math.max(i, 0);
            this.mCanvasHeight = Math.max(i2, 0);
            this.mDpr = f;
        }

        public ConfigurationBuilder renderMode(RenderMode renderMode) {
            this.mRenderMode = renderMode;
            return this;
        }

        public ConfigurationBuilder onCanvasErrorListener(OnCanvasErrorListener onCanvasErrorListener) {
            this.mOnCanvasErrorListener = onCanvasErrorListener;
            return this;
        }

        public ConfigurationBuilder onCanvasFirstFrameFinishListener(OnCanvasFirstFrameFinishListener onCanvasFirstFrameFinishListener) {
            this.mOnCanvasFirstFrameFinishListener = onCanvasFirstFrameFinishListener;
            return this;
        }

        public ConfigurationBuilder enableLogging(boolean z) {
            this.isEnableLogging = z;
            return this;
        }

        public ConfigurationBuilder enableJSI(boolean z) {
            this.isEnableJSI = z;
            return this;
        }

        public ConfigurationBuilder containerType(ContainerType containerType) {
            this.mContainerType = containerType;
            return this;
        }

        public ConfigurationBuilder SetIsOffScreen(boolean z) {
            this.isOffScreen = z;
            return this;
        }

        public ConfigurationBuilder setOpaqueBackground(boolean z) {
            this.isOpaque = z;
            return this;
        }

        public ConfigurationBuilder keepTransparentBeforeRender(boolean z) {
            this.mKeepTransparentBeforeRender = z;
            return this;
        }

        public ConfigurationBuilder useFixedFrameRate30(boolean z) {
            this.useFixedFrameRate30 = z;
            return this;
        }

        public Configuration build() {
            return new Configuration(this);
        }
    }
}
