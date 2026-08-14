package io.unicorn.plugin.platform;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.taobao.android.weex_framework.util.MUSLog;
import io.unicorn.Log;
import io.unicorn.embedding.android.AndroidTouchProcessor;
import io.unicorn.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import io.unicorn.embedding.engine.systemchannels.PlatformViewsChannel;
import io.unicorn.util.ViewUtils;
import io.unicorn.view.TextureRegistry;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes8.dex */
@TargetApi(23)
class PlatformViewWrapper extends FrameLayout {
    private static final int HAS_NEW_FRAME = 1;
    private static final String TAG = "PlatformViewWrapper";

    @Nullable
    @VisibleForTesting
    ViewTreeObserver.OnGlobalFocusChangeListener activeFocusListener;
    private int bufferHeight;
    private int bufferWidth;
    private boolean invalid;
    private int left;
    private final TextureRegistry.OnFrameConsumedListener listener;
    private boolean mCanAutoSwitch;
    private boolean mHasNotifySwitchToTexture;
    private boolean mIsDrawToTexture;
    private boolean mIsPendingToTexture;
    private PlatformViewsChannel mPlatformViewsChannel;
    private int mTextDrawCount;
    private int mViewId;
    private FlutterMutatorsStack mutatorsStack;
    private final AtomicLong pendingFramesCount;
    private int prevLeft;
    private int prevTop;
    private float screenDensity;
    private Surface surface;

    @Nullable
    private TextureRegistry.SurfaceTextureEntry textureEntry;

    /* JADX INFO: renamed from: top, reason: collision with root package name */
    private int f79134top;
    private AndroidTouchProcessor touchProcessor;

    /* JADX INFO: renamed from: tx */
    private SurfaceTexture f78240tx;

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NonNull MotionEvent motionEvent) {
        return true;
    }

    private void onFrameProduced() {
        if (Build.VERSION.SDK_INT == 29) {
            this.pendingFramesCount.incrementAndGet();
        }
    }

    private boolean shouldDrawToSurfaceNow() {
        return Build.VERSION.SDK_INT != 29 || this.pendingFramesCount.get() <= 0;
    }

    public PlatformViewWrapper(@NonNull Context context) {
        super(context);
        this.invalid = false;
        this.mCanAutoSwitch = false;
        this.mIsDrawToTexture = true;
        this.mHasNotifySwitchToTexture = false;
        this.mIsPendingToTexture = false;
        this.pendingFramesCount = new AtomicLong(0L);
        this.listener = new TextureRegistry.OnFrameConsumedListener() { // from class: io.unicorn.plugin.platform.PlatformViewWrapper.1
            @Override // io.unicorn.view.TextureRegistry.OnFrameConsumedListener
            public void onFrameConsumed() {
                if (Build.VERSION.SDK_INT == 29) {
                    PlatformViewWrapper.this.pendingFramesCount.decrementAndGet();
                }
            }
        };
        this.screenDensity = context.getResources().getDisplayMetrics().density;
        setWillNotDraw(false);
    }

    public PlatformViewWrapper(@NonNull Context context, @NonNull TextureRegistry.SurfaceTextureEntry surfaceTextureEntry) {
        this(context);
        this.textureEntry = surfaceTextureEntry;
        surfaceTextureEntry.setOnFrameConsumedListener(this.listener);
        setTexture(surfaceTextureEntry.surfaceTexture());
    }

    public void setPlatformViewsChannel(int i, PlatformViewsChannel platformViewsChannel) {
        this.mViewId = i;
        this.mPlatformViewsChannel = platformViewsChannel;
    }

    public void setTouchProcessor(@Nullable AndroidTouchProcessor androidTouchProcessor) {
        this.touchProcessor = androidTouchProcessor;
    }

    @SuppressLint({"NewApi"})
    public void setTexture(@Nullable SurfaceTexture surfaceTexture) {
        int i;
        this.f78240tx = surfaceTexture;
        int i2 = this.bufferWidth;
        if (i2 > 0 && (i = this.bufferHeight) > 0) {
            surfaceTexture.setDefaultBufferSize(i2, i);
        }
        Surface surface = this.surface;
        if (surface != null) {
            surface.release();
        }
        Surface surfaceCreateSurface = createSurface(surfaceTexture);
        this.surface = surfaceCreateSurface;
        Canvas canvasLockHardwareCanvas = surfaceCreateSurface.lockHardwareCanvas();
        try {
            canvasLockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            onFrameProduced();
        } finally {
            this.surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
    }

    @NonNull
    @VisibleForTesting
    public Surface createSurface(@NonNull SurfaceTexture surfaceTexture) {
        return new Surface(surfaceTexture);
    }

    @Nullable
    public SurfaceTexture getTexture() {
        return this.f78240tx;
    }

    public void setBufferSize(int i, int i2) {
        this.bufferWidth = i;
        this.bufferHeight = i2;
        SurfaceTexture surfaceTexture = this.f78240tx;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i, i2);
        }
    }

    public int getBufferWidth() {
        return this.bufferWidth;
    }

    public int getBufferHeight() {
        return this.bufferHeight;
    }

    public void release() {
        this.f78240tx = null;
        Surface surface = this.surface;
        if (surface != null) {
            surface.release();
            this.surface = null;
        }
    }

    public void setAutoSwitchMode(boolean z) {
        this.mCanAutoSwitch = z;
    }

    public boolean isCanAutoSwitch() {
        return this.mCanAutoSwitch;
    }

    public void switchToPunching() {
        this.mIsDrawToTexture = false;
    }

    public void switchToTexture() {
        this.mIsPendingToTexture = true;
        this.mTextDrawCount = 0;
        this.mHasNotifySwitchToTexture = false;
        invalidate();
    }

    public void tryToFinishToTexture(int i) {
        if (this.mIsPendingToTexture) {
            if (i == 1) {
                int i2 = this.mTextDrawCount + 1;
                this.mTextDrawCount = i2;
                if (i2 > 2) {
                    this.mIsDrawToTexture = true;
                    this.mIsPendingToTexture = false;
                }
            }
            invalidate();
        }
    }

    private void notifyEngineSwitchToTextureLayer() {
        if (this.mHasNotifySwitchToTexture) {
            return;
        }
        this.mPlatformViewsChannel.invokeJSEvent(this.mViewId, "PunchingToTexture", null);
        this.mHasNotifySwitchToTexture = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(@NonNull View view, @NonNull View view2) {
        super.onDescendantInvalidated(view, view2);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        invalidate();
        return super.invalidateChildInParent(iArr, rect);
    }

    public void invalidateSurface() {
        Surface surface = this.surface;
        if (surface != null) {
            surface.release();
            this.surface = null;
            this.invalid = true;
        }
    }

    public void viewInvalidate() {
        post(new Runnable() { // from class: io.unicorn.plugin.platform.PlatformViewWrapper.2
            @Override // java.lang.Runnable
            public void run() {
                PlatformViewWrapper.this.invalidate();
            }
        });
    }

    @Override // android.view.View
    @SuppressLint({"NewApi", "SoonBlockedPrivateApi"})
    public void draw(Canvas canvas) {
        if (this.mIsDrawToTexture) {
            drawTexture(canvas);
            return;
        }
        if (this.mIsPendingToTexture) {
            if (drawTexture(canvas)) {
                super.draw(canvas);
            }
            notifyEngineSwitchToTextureLayer();
            invalidate();
            return;
        }
        super.draw(canvas);
    }

    public boolean drawTexture(Canvas canvas) {
        Canvas canvasLockHardwareCanvas;
        SurfaceTexture surfaceTexture;
        if (!canvas.isHardwareAccelerated()) {
            super.draw(canvas);
            return false;
        }
        if (this.invalid && this.surface == null && (surfaceTexture = this.f78240tx) != null && !surfaceTexture.isReleased()) {
            this.surface = createSurface(this.f78240tx);
            this.invalid = false;
        }
        Surface surface = this.surface;
        if (surface == null || !surface.isValid()) {
            super.draw(canvas);
            Log.m86427e(TAG, "Invalid surface. The platform view cannot be displayed.");
            return false;
        }
        SurfaceTexture surfaceTexture2 = this.f78240tx;
        if (surfaceTexture2 == null || surfaceTexture2.isReleased()) {
            Log.m86427e(TAG, "Invalid texture. The platform view cannot be displayed.");
            return false;
        }
        if (!shouldDrawToSurfaceNow()) {
            invalidate();
            return true;
        }
        try {
            canvasLockHardwareCanvas = this.surface.lockHardwareCanvas();
        } catch (IllegalStateException e) {
            MUSLog.m78526e(TAG, "illegal surface", e);
            this.surface.release();
            Surface surfaceCreateSurface = createSurface(this.f78240tx);
            this.surface = surfaceCreateSurface;
            if (surfaceCreateSurface == null || !surfaceCreateSurface.isValid()) {
                return false;
            }
            canvasLockHardwareCanvas = this.surface.lockHardwareCanvas();
        }
        try {
            canvasLockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            super.draw(canvasLockHardwareCanvas);
            onFrameProduced();
            return true;
        } finally {
            this.surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.prevLeft = i;
        this.prevTop = i2;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (this.touchProcessor == null) {
            return super.onTouchEvent(motionEvent);
        }
        Matrix matrix = new Matrix();
        int action = motionEvent.getAction();
        if (action == 0) {
            int i = this.left;
            this.prevLeft = i;
            int i2 = this.f79134top;
            this.prevTop = i2;
            matrix.postTranslate(i, i2);
        } else if (action == 2) {
            matrix.postTranslate(this.prevLeft, this.prevTop);
            this.prevLeft = this.left;
            this.prevTop = this.f79134top;
        } else {
            matrix.postTranslate(this.left, this.f79134top);
        }
        return this.touchProcessor.onTouchEvent(motionEvent, matrix);
    }

    public void setOnDescendantFocusChangeListener(@NonNull final View.OnFocusChangeListener onFocusChangeListener) {
        unsetOnDescendantFocusChangeListener();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive() && this.activeFocusListener == null) {
            ViewTreeObserver.OnGlobalFocusChangeListener onGlobalFocusChangeListener = new ViewTreeObserver.OnGlobalFocusChangeListener() { // from class: io.unicorn.plugin.platform.PlatformViewWrapper.3
                @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
                public void onGlobalFocusChanged(View view, View view2) {
                    View.OnFocusChangeListener onFocusChangeListener2 = onFocusChangeListener;
                    PlatformViewWrapper platformViewWrapper = PlatformViewWrapper.this;
                    onFocusChangeListener2.onFocusChange(platformViewWrapper, ViewUtils.childHasFocus(platformViewWrapper));
                }
            };
            this.activeFocusListener = onGlobalFocusChangeListener;
            viewTreeObserver.addOnGlobalFocusChangeListener(onGlobalFocusChangeListener);
        }
    }

    public void unsetOnDescendantFocusChangeListener() {
        ViewTreeObserver.OnGlobalFocusChangeListener onGlobalFocusChangeListener;
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive() || (onGlobalFocusChangeListener = this.activeFocusListener) == null) {
            return;
        }
        this.activeFocusListener = null;
        viewTreeObserver.removeOnGlobalFocusChangeListener(onGlobalFocusChangeListener);
    }

    public void readyToDisplay(@NonNull FlutterMutatorsStack flutterMutatorsStack, int i, int i2, int i3, int i4) {
        this.mutatorsStack = flutterMutatorsStack;
        this.left = i;
        this.f79134top = i2;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i4);
        layoutParams.leftMargin = i;
        layoutParams.topMargin = i2;
        setLayoutParams(layoutParams);
        Animation matrixAnimation = new MatrixAnimation(getPlatformViewMatrix());
        setAnimation(matrixAnimation);
        matrixAnimation.setDuration(0L);
        matrixAnimation.setFillAfter(true);
    }

    private Matrix getPlatformViewMatrix() {
        Matrix matrix = new Matrix(this.mutatorsStack.getFinalMatrix());
        float f = this.screenDensity;
        matrix.preScale(1.0f / f, 1.0f / f);
        matrix.postTranslate(-this.left, -this.f79134top);
        return matrix;
    }

    public static class MatrixAnimation extends Animation {
        private final Matrix matrix;

        public MatrixAnimation(@NonNull Matrix matrix) {
            this.matrix = matrix;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            super.applyTransformation(f, transformation);
            transformation.getMatrix().set(this.matrix);
        }
    }
}
