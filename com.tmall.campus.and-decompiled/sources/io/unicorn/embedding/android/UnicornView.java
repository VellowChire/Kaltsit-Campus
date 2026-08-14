package io.unicorn.embedding.android;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.taobao.android.weex_framework.listeners.IWeexUnicornListener;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.MUSViewUtil;
import com.taobao.android.weex_framework.util.WeexConfigUtil;
import com.taobao.android.weex_framework.util.WeexTracing;
import com.taobao.android.weex_framework.util.WeexWatchUtil;
import io.unicorn.Log;
import io.unicorn.embedding.android.UnicornImageReaderView;
import io.unicorn.embedding.android.UnicornSurfaceView;
import io.unicorn.embedding.engine.FlutterEngine;
import io.unicorn.embedding.engine.renderer.FlutterRenderer;
import io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener;
import io.unicorn.embedding.engine.renderer.RenderSurface;
import io.unicorn.view.AccessibilityBridge;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class UnicornView extends FrameLayout {
    public static final int PROMOTE_FAILED_FLUTTER_ENGINE_NULL = 1;
    public static final int PROMOTE_FAILED_RENDER_SURFACE_NULL = 2;
    public static final int PROMOTE_SURFACE_SUCCESS = 0;
    private static final String TAG = "FlutterView";

    @Nullable
    private AccessibilityBridge accessibilityBridge;

    @Nullable
    private AndroidTouchProcessor androidTouchProcessor;

    @Nullable
    private FlutterEngine flutterEngine;

    @NonNull
    private final Set<FlutterEngineAttachmentListener> flutterEngineAttachmentListeners;
    private final FlutterUiDisplayListener flutterUiDisplayListener;
    private final Set<FlutterUiDisplayListener> flutterUiDisplayListeners;
    private boolean isFlutterUiDisplayed;
    private View mCurEditTextFocusView;
    private boolean mEnableFixInputBlurSwitch;
    private boolean mIsShowSurfaceCover;
    private ImageView mSurfaceCoverImageView;
    private boolean mSurfaceIsDestroyed;
    private UnicornSurfaceView.SurfaceStateListener mSurfaceStateListener;
    private IWeexUnicornListener mWeexUnicornListener;
    private final AccessibilityBridge.OnAccessibilityChangeListener onAccessibilityChangeListener;

    @Nullable
    private View.OnTouchListener onTouchListener;
    private final Runnable onTransitionComplete;

    @Nullable
    private RenderSurface previousRenderSurface;

    @Nullable
    private RenderSurface renderSurface;

    @Nullable
    private View splashScreenView;

    @Nullable
    private UnicornImageReaderView unicornImageReaderView;

    @Nullable
    private UnicornImageView unicornImageView;

    @Nullable
    private UnicornSurfaceTexture unicornSurfaceTexture;

    @Nullable
    private UnicornSurfaceView unicornSurfaceView;

    @Nullable
    private UnicornTextureView unicornTextureView;
    private final FlutterRenderer.ViewportMetrics viewportMetrics;

    @VisibleForTesting
    public interface FlutterEngineAttachmentListener {
        void onFlutterEngineAttachedToFlutterView(@NonNull FlutterEngine flutterEngine);

        void onFlutterEngineDetachedFromFlutterView();
    }

    @Deprecated
    public enum RenderMode {
        surface,
        texture,
        image
    }

    @Deprecated
    public enum TransparencyMode {
        opaque,
        transparent
    }

    public enum ZeroSides {
        NONE,
        LEFT,
        RIGHT,
        BOTH
    }

    public static void preloadClass() {
    }

    @VisibleForTesting
    public void sendUserSettingsToFlutter() {
    }

    public UnicornView(@NonNull Context context) {
        this(context, (AttributeSet) null, new UnicornSurfaceView(context, null, false));
    }

    @Deprecated
    public UnicornView(@NonNull Context context, @NonNull TransparencyMode transparencyMode) {
        this(context, (AttributeSet) null, new UnicornSurfaceView(context, null, transparencyMode == TransparencyMode.transparent));
    }

    public UnicornView(@NonNull Context context, @NonNull UnicornSurfaceView unicornSurfaceView) {
        this(context, (AttributeSet) null, unicornSurfaceView);
    }

    public UnicornView(@NonNull Context context, @NonNull UnicornTextureView unicornTextureView) {
        this(context, (AttributeSet) null, unicornTextureView);
    }

    public UnicornView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, new UnicornSurfaceView(context, null, false));
    }

    private UnicornView(@NonNull Context context, @Nullable AttributeSet attributeSet, @NonNull UnicornSurfaceView unicornSurfaceView) {
        super(context, attributeSet);
        this.flutterUiDisplayListeners = new HashSet();
        this.flutterEngineAttachmentListeners = new HashSet();
        this.mEnableFixInputBlurSwitch = WeexConfigUtil.enableFixInputBlur();
        this.mIsShowSurfaceCover = false;
        this.mSurfaceIsDestroyed = false;
        this.viewportMetrics = new FlutterRenderer.ViewportMetrics();
        this.onAccessibilityChangeListener = new AccessibilityBridge.OnAccessibilityChangeListener() { // from class: io.unicorn.embedding.android.UnicornView.1
            @Override // io.unicorn.view.AccessibilityBridge.OnAccessibilityChangeListener
            public void onAccessibilityChanged(boolean z, boolean z2) {
                UnicornView.this.resetWillNotDraw(z, z2);
            }
        };
        this.flutterUiDisplayListener = new FlutterUiDisplayListener() { // from class: io.unicorn.embedding.android.UnicornView.2
            @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
            public void onFlutterUiDisplayed() {
                UnicornView.this.isFlutterUiDisplayed = true;
                Iterator it = UnicornView.this.flutterUiDisplayListeners.iterator();
                while (it.hasNext()) {
                    ((FlutterUiDisplayListener) it.next()).onFlutterUiDisplayed();
                }
                if (UnicornView.this.mSurfaceCoverImageView == null || UnicornView.this.mIsShowSurfaceCover) {
                    return;
                }
                UnicornView.this.mSurfaceCoverImageView.setVisibility(8);
            }

            @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
            public void onFlutterUiNoLongerDisplayed() {
                UnicornView.this.isFlutterUiDisplayed = false;
                Iterator it = UnicornView.this.flutterUiDisplayListeners.iterator();
                while (it.hasNext()) {
                    ((FlutterUiDisplayListener) it.next()).onFlutterUiNoLongerDisplayed();
                }
            }
        };
        this.onTransitionComplete = new Runnable() { // from class: io.unicorn.embedding.android.UnicornView.4
            @Override // java.lang.Runnable
            public void run() {
                if (UnicornView.this.splashScreenView != null) {
                    UnicornView unicornView = UnicornView.this;
                    unicornView.removeView(unicornView.splashScreenView);
                }
            }
        };
        this.unicornSurfaceView = unicornSurfaceView;
        this.renderSurface = unicornSurfaceView;
        init();
    }

    private UnicornView(@NonNull Context context, @Nullable AttributeSet attributeSet, @NonNull UnicornTextureView unicornTextureView) {
        super(context, attributeSet);
        this.flutterUiDisplayListeners = new HashSet();
        this.flutterEngineAttachmentListeners = new HashSet();
        this.mEnableFixInputBlurSwitch = WeexConfigUtil.enableFixInputBlur();
        this.mIsShowSurfaceCover = false;
        this.mSurfaceIsDestroyed = false;
        this.viewportMetrics = new FlutterRenderer.ViewportMetrics();
        this.onAccessibilityChangeListener = new AccessibilityBridge.OnAccessibilityChangeListener() { // from class: io.unicorn.embedding.android.UnicornView.1
            @Override // io.unicorn.view.AccessibilityBridge.OnAccessibilityChangeListener
            public void onAccessibilityChanged(boolean z, boolean z2) {
                UnicornView.this.resetWillNotDraw(z, z2);
            }
        };
        this.flutterUiDisplayListener = new FlutterUiDisplayListener() { // from class: io.unicorn.embedding.android.UnicornView.2
            @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
            public void onFlutterUiDisplayed() {
                UnicornView.this.isFlutterUiDisplayed = true;
                Iterator it = UnicornView.this.flutterUiDisplayListeners.iterator();
                while (it.hasNext()) {
                    ((FlutterUiDisplayListener) it.next()).onFlutterUiDisplayed();
                }
                if (UnicornView.this.mSurfaceCoverImageView == null || UnicornView.this.mIsShowSurfaceCover) {
                    return;
                }
                UnicornView.this.mSurfaceCoverImageView.setVisibility(8);
            }

            @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
            public void onFlutterUiNoLongerDisplayed() {
                UnicornView.this.isFlutterUiDisplayed = false;
                Iterator it = UnicornView.this.flutterUiDisplayListeners.iterator();
                while (it.hasNext()) {
                    ((FlutterUiDisplayListener) it.next()).onFlutterUiNoLongerDisplayed();
                }
            }
        };
        this.onTransitionComplete = new Runnable() { // from class: io.unicorn.embedding.android.UnicornView.4
            @Override // java.lang.Runnable
            public void run() {
                if (UnicornView.this.splashScreenView != null) {
                    UnicornView unicornView = UnicornView.this;
                    unicornView.removeView(unicornView.splashScreenView);
                }
            }
        };
        this.unicornTextureView = unicornTextureView;
        this.renderSurface = unicornTextureView;
        init();
    }

    @TargetApi(19)
    public UnicornView(@NonNull Context context, @NonNull UnicornImageView unicornImageView) {
        super(context, null);
        this.flutterUiDisplayListeners = new HashSet();
        this.flutterEngineAttachmentListeners = new HashSet();
        this.mEnableFixInputBlurSwitch = WeexConfigUtil.enableFixInputBlur();
        this.mIsShowSurfaceCover = false;
        this.mSurfaceIsDestroyed = false;
        this.viewportMetrics = new FlutterRenderer.ViewportMetrics();
        this.onAccessibilityChangeListener = new AccessibilityBridge.OnAccessibilityChangeListener() { // from class: io.unicorn.embedding.android.UnicornView.1
            @Override // io.unicorn.view.AccessibilityBridge.OnAccessibilityChangeListener
            public void onAccessibilityChanged(boolean z, boolean z2) {
                UnicornView.this.resetWillNotDraw(z, z2);
            }
        };
        this.flutterUiDisplayListener = new FlutterUiDisplayListener() { // from class: io.unicorn.embedding.android.UnicornView.2
            @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
            public void onFlutterUiDisplayed() {
                UnicornView.this.isFlutterUiDisplayed = true;
                Iterator it = UnicornView.this.flutterUiDisplayListeners.iterator();
                while (it.hasNext()) {
                    ((FlutterUiDisplayListener) it.next()).onFlutterUiDisplayed();
                }
                if (UnicornView.this.mSurfaceCoverImageView == null || UnicornView.this.mIsShowSurfaceCover) {
                    return;
                }
                UnicornView.this.mSurfaceCoverImageView.setVisibility(8);
            }

            @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
            public void onFlutterUiNoLongerDisplayed() {
                UnicornView.this.isFlutterUiDisplayed = false;
                Iterator it = UnicornView.this.flutterUiDisplayListeners.iterator();
                while (it.hasNext()) {
                    ((FlutterUiDisplayListener) it.next()).onFlutterUiNoLongerDisplayed();
                }
            }
        };
        this.onTransitionComplete = new Runnable() { // from class: io.unicorn.embedding.android.UnicornView.4
            @Override // java.lang.Runnable
            public void run() {
                if (UnicornView.this.splashScreenView != null) {
                    UnicornView unicornView = UnicornView.this;
                    unicornView.removeView(unicornView.splashScreenView);
                }
            }
        };
        this.unicornImageView = unicornImageView;
        this.renderSurface = unicornImageView;
        init();
    }

    public UnicornView(@NonNull Context context, @NonNull UnicornSurfaceTexture unicornSurfaceTexture) {
        super(context, null);
        this.flutterUiDisplayListeners = new HashSet();
        this.flutterEngineAttachmentListeners = new HashSet();
        this.mEnableFixInputBlurSwitch = WeexConfigUtil.enableFixInputBlur();
        this.mIsShowSurfaceCover = false;
        this.mSurfaceIsDestroyed = false;
        this.viewportMetrics = new FlutterRenderer.ViewportMetrics();
        this.onAccessibilityChangeListener = new AccessibilityBridge.OnAccessibilityChangeListener() { // from class: io.unicorn.embedding.android.UnicornView.1
            @Override // io.unicorn.view.AccessibilityBridge.OnAccessibilityChangeListener
            public void onAccessibilityChanged(boolean z, boolean z2) {
                UnicornView.this.resetWillNotDraw(z, z2);
            }
        };
        this.flutterUiDisplayListener = new FlutterUiDisplayListener() { // from class: io.unicorn.embedding.android.UnicornView.2
            @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
            public void onFlutterUiDisplayed() {
                UnicornView.this.isFlutterUiDisplayed = true;
                Iterator it = UnicornView.this.flutterUiDisplayListeners.iterator();
                while (it.hasNext()) {
                    ((FlutterUiDisplayListener) it.next()).onFlutterUiDisplayed();
                }
                if (UnicornView.this.mSurfaceCoverImageView == null || UnicornView.this.mIsShowSurfaceCover) {
                    return;
                }
                UnicornView.this.mSurfaceCoverImageView.setVisibility(8);
            }

            @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
            public void onFlutterUiNoLongerDisplayed() {
                UnicornView.this.isFlutterUiDisplayed = false;
                Iterator it = UnicornView.this.flutterUiDisplayListeners.iterator();
                while (it.hasNext()) {
                    ((FlutterUiDisplayListener) it.next()).onFlutterUiNoLongerDisplayed();
                }
            }
        };
        this.onTransitionComplete = new Runnable() { // from class: io.unicorn.embedding.android.UnicornView.4
            @Override // java.lang.Runnable
            public void run() {
                if (UnicornView.this.splashScreenView != null) {
                    UnicornView unicornView = UnicornView.this;
                    unicornView.removeView(unicornView.splashScreenView);
                }
            }
        };
        this.unicornSurfaceTexture = unicornSurfaceTexture;
        this.renderSurface = unicornSurfaceTexture;
    }

    private void setFlutterViewFocusable() {
        setFocusable(true);
        setFocusableInTouchMode(true);
        setImportantForAutofill(4);
    }

    public void convertToOnScreenSurface(int i, int i2) {
        UnicornImageView unicornImageView = this.unicornImageView;
        if (unicornImageView == null || this.renderSurface != unicornImageView) {
            return;
        }
        unicornImageView.startRendering(i, i2);
        this.unicornImageView.setAlpha(1.0f);
        this.flutterEngine.getFlutterJNI().syncForceBeginFrame();
        this.flutterEngine.getLifecycleChannel().appIsResumed();
    }

    public void convertToOffScreenSurface() {
        UnicornImageView unicornImageView = this.unicornImageView;
        if (unicornImageView == null || this.renderSurface != unicornImageView) {
            return;
        }
        unicornImageView.stopRendering();
    }

    public void setViewportMetrics(int i, int i2) {
        FlutterRenderer.ViewportMetrics viewportMetrics = this.viewportMetrics;
        viewportMetrics.width = i;
        viewportMetrics.height = i2;
        sendViewportMetricsToFlutter();
    }

    private void init() {
        Log.m86431v(TAG, "Initializing FlutterView");
        if (this.unicornSurfaceView != null) {
            Log.m86431v(TAG, "Internally using a FlutterSurfaceView.");
            addView(this.unicornSurfaceView);
        } else if (this.unicornTextureView != null) {
            Log.m86431v(TAG, "Internally using a FlutterTextureView.");
            addView(this.unicornTextureView);
        } else if (this.unicornImageView != null) {
            Log.m86431v(TAG, "Internally using a UnicornImageView.");
            addView(this.unicornImageView);
        } else {
            Log.m86431v(TAG, "Internally using a FlutterImageView.");
            addView(this.unicornImageReaderView);
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        setImportantForAutofill(4);
    }

    public void setSplashView(final SplashScreen splashScreen) {
        if (splashScreen == null || !isSplashScreenNeededNow()) {
            return;
        }
        Log.m86431v(TAG, "Showing splash screen UI.");
        View viewCreateSplashView = splashScreen.createSplashView(getContext(), null);
        this.splashScreenView = viewCreateSplashView;
        addView(viewCreateSplashView);
        addOnFirstFrameRenderedListener(new FlutterUiDisplayListener() { // from class: io.unicorn.embedding.android.UnicornView.3
            @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
            public void onFlutterUiNoLongerDisplayed() {
            }

            @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
            public void onFlutterUiDisplayed() {
                splashScreen.transitionToFlutter(UnicornView.this.onTransitionComplete);
            }
        });
    }

    private boolean isSplashScreenNeededNow() {
        return !hasRenderedFirstFrame();
    }

    public boolean hasRenderedFirstFrame() {
        return this.isFlutterUiDisplayed;
    }

    public void addOnFirstFrameRenderedListener(@NonNull FlutterUiDisplayListener flutterUiDisplayListener) {
        this.flutterUiDisplayListeners.add(flutterUiDisplayListener);
    }

    public void removeOnFirstFrameRenderedListener(@NonNull FlutterUiDisplayListener flutterUiDisplayListener) {
        this.flutterUiDisplayListeners.remove(flutterUiDisplayListener);
    }

    @Override // android.view.View
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.flutterEngine != null) {
            Log.m86431v(TAG, "Configuration changed. Sending locales and user settings to Flutter.");
            sendUserSettingsToFlutter();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Log.m86431v(TAG, "Size changed. Sending Flutter new viewport metrics. FlutterView was " + i3 + " x " + i4 + ", it is now " + i + " x " + i2);
        FlutterRenderer.ViewportMetrics viewportMetrics = this.viewportMetrics;
        viewportMetrics.width = i;
        viewportMetrics.height = i2;
        updateViewportPadding();
        sendViewportMetricsToFlutter();
    }

    private ZeroSides calculateShouldZeroSides() {
        Context context = getContext();
        int i = context.getResources().getConfiguration().orientation;
        int rotation = ((WindowManager) context.getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay().getRotation();
        if (i == 2) {
            if (rotation == 1) {
                return ZeroSides.RIGHT;
            }
            if (rotation == 3) {
                return ZeroSides.LEFT;
            }
            if (rotation == 0 || rotation == 2) {
                return ZeroSides.BOTH;
            }
        }
        return ZeroSides.NONE;
    }

    @RequiresApi(20)
    @TargetApi(20)
    private int guessBottomKeyboardInset(WindowInsets windowInsets) {
        if (windowInsets.getSystemWindowInsetBottom() < ((double) getRootView().getHeight()) * 0.18d) {
            return 0;
        }
        return windowInsets.getSystemWindowInsetBottom();
    }

    @Override // android.view.View
    @NonNull
    @SuppressLint({"InlinedApi", "NewApi"})
    @RequiresApi(20)
    @TargetApi(20)
    public final WindowInsets onApplyWindowInsets(@NonNull WindowInsets windowInsets) {
        int iGuessBottomKeyboardInset;
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        int i = Build.VERSION.SDK_INT;
        if (i == 29) {
            Insets systemGestureInsets = windowInsets.getSystemGestureInsets();
            this.viewportMetrics.systemGestureInsetTop = systemGestureInsets.top;
            this.viewportMetrics.systemGestureInsetRight = systemGestureInsets.right;
            this.viewportMetrics.systemGestureInsetBottom = systemGestureInsets.bottom;
            this.viewportMetrics.systemGestureInsetLeft = systemGestureInsets.left;
        }
        boolean z = (getWindowSystemUiVisibility() & 4) == 0;
        boolean z2 = (getWindowSystemUiVisibility() & 2) == 0;
        if (i >= 30) {
            int iNavigationBars = z2 ? WindowInsets.Type.navigationBars() : 0;
            if (z) {
                iNavigationBars |= WindowInsets.Type.statusBars();
            }
            Insets insets = windowInsets.getInsets(iNavigationBars);
            this.viewportMetrics.paddingTop = insets.top;
            this.viewportMetrics.paddingRight = insets.right;
            this.viewportMetrics.paddingBottom = insets.bottom;
            this.viewportMetrics.paddingLeft = insets.left;
            Insets insets2 = windowInsets.getInsets(WindowInsets.Type.ime());
            this.viewportMetrics.viewInsetTop = insets2.top;
            this.viewportMetrics.viewInsetRight = insets2.right;
            this.viewportMetrics.viewInsetBottom = insets2.bottom;
            this.viewportMetrics.viewInsetLeft = insets2.left;
            Insets insets3 = windowInsets.getInsets(WindowInsets.Type.systemGestures());
            this.viewportMetrics.systemGestureInsetTop = insets3.top;
            this.viewportMetrics.systemGestureInsetRight = insets3.right;
            this.viewportMetrics.systemGestureInsetBottom = insets3.bottom;
            this.viewportMetrics.systemGestureInsetLeft = insets3.left;
            DisplayCutout displayCutout = windowInsets.getDisplayCutout();
            if (displayCutout != null) {
                Insets waterfallInsets = displayCutout.getWaterfallInsets();
                FlutterRenderer.ViewportMetrics viewportMetrics = this.viewportMetrics;
                viewportMetrics.paddingTop = Math.max(Math.max(viewportMetrics.paddingTop, waterfallInsets.top), displayCutout.getSafeInsetTop());
                FlutterRenderer.ViewportMetrics viewportMetrics2 = this.viewportMetrics;
                viewportMetrics2.paddingRight = Math.max(Math.max(viewportMetrics2.paddingRight, waterfallInsets.right), displayCutout.getSafeInsetRight());
                FlutterRenderer.ViewportMetrics viewportMetrics3 = this.viewportMetrics;
                viewportMetrics3.paddingBottom = Math.max(Math.max(viewportMetrics3.paddingBottom, waterfallInsets.bottom), displayCutout.getSafeInsetBottom());
                FlutterRenderer.ViewportMetrics viewportMetrics4 = this.viewportMetrics;
                viewportMetrics4.paddingLeft = Math.max(Math.max(viewportMetrics4.paddingLeft, waterfallInsets.left), displayCutout.getSafeInsetLeft());
            }
        } else {
            ZeroSides zeroSidesCalculateShouldZeroSides = ZeroSides.NONE;
            if (!z2) {
                zeroSidesCalculateShouldZeroSides = calculateShouldZeroSides();
            }
            this.viewportMetrics.paddingTop = z ? windowInsets.getSystemWindowInsetTop() : 0;
            this.viewportMetrics.paddingRight = (zeroSidesCalculateShouldZeroSides == ZeroSides.RIGHT || zeroSidesCalculateShouldZeroSides == ZeroSides.BOTH) ? 0 : windowInsets.getSystemWindowInsetRight();
            FlutterRenderer.ViewportMetrics viewportMetrics5 = this.viewportMetrics;
            viewportMetrics5.paddingBottom = 0;
            viewportMetrics5.paddingLeft = (zeroSidesCalculateShouldZeroSides == ZeroSides.LEFT || zeroSidesCalculateShouldZeroSides == ZeroSides.BOTH) ? 0 : windowInsets.getSystemWindowInsetLeft();
            FlutterRenderer.ViewportMetrics viewportMetrics6 = this.viewportMetrics;
            viewportMetrics6.viewInsetTop = 0;
            viewportMetrics6.viewInsetRight = 0;
            if (z2) {
                iGuessBottomKeyboardInset = windowInsets.getSystemWindowInsetBottom();
            } else {
                iGuessBottomKeyboardInset = guessBottomKeyboardInset(windowInsets);
            }
            viewportMetrics6.viewInsetBottom = iGuessBottomKeyboardInset;
            this.viewportMetrics.viewInsetLeft = 0;
        }
        Log.m86431v(TAG, "Updating window insets (onApplyWindowInsets()):\nStatus bar insets: Top: " + this.viewportMetrics.paddingTop + ", Left: " + this.viewportMetrics.paddingLeft + ", Right: " + this.viewportMetrics.paddingRight + "\nKeyboard insets: Bottom: " + this.viewportMetrics.viewInsetBottom + ", Left: " + this.viewportMetrics.viewInsetLeft + ", Right: " + this.viewportMetrics.viewInsetRight + "System Gesture Insets - Left: " + this.viewportMetrics.systemGestureInsetLeft + ", Top: " + this.viewportMetrics.systemGestureInsetTop + ", Right: " + this.viewportMetrics.systemGestureInsetRight + ", Bottom: " + this.viewportMetrics.viewInsetBottom);
        updateViewportPadding();
        sendViewportMetricsToFlutter();
        return windowInsetsOnApplyWindowInsets;
    }

    @Override // android.view.View
    public boolean fitSystemWindows(@NonNull Rect rect) {
        return super.fitSystemWindows(rect);
    }

    public void updateScreenSize(float f, float f2) {
        FlutterRenderer.ViewportMetrics viewportMetrics = this.viewportMetrics;
        viewportMetrics.device_width = (int) f;
        viewportMetrics.device_height = (int) f2;
        sendViewportMetricsToFlutter();
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, @NonNull KeyEvent keyEvent) {
        if (!isAttachedToFlutterEngine()) {
            return super.onKeyUp(i, keyEvent);
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, @NonNull KeyEvent keyEvent) {
        if (!isAttachedToFlutterEngine()) {
            return super.onKeyDown(i, keyEvent);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setTouchListener(@Nullable View.OnTouchListener onTouchListener) {
        this.onTouchListener = onTouchListener;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (!isAttachedToFlutterEngine()) {
            return super.onTouchEvent(motionEvent);
        }
        requestUnbufferedDispatch(motionEvent);
        View.OnTouchListener onTouchListener = this.onTouchListener;
        if (onTouchListener != null && onTouchListener.onTouch(this, motionEvent)) {
            return true;
        }
        clearForceInput(motionEvent);
        hideSurfaceRecoverView();
        if (this.mWeexUnicornListener != null && motionEvent.getAction() != 2) {
            this.mWeexUnicornListener.onWeexLog("actionType:" + motionEvent.getAction() + ",x:" + motionEvent.getRawX() + ",y:" + motionEvent.getRawY());
        }
        WeexWatchUtil.recordInput(1, "onTouch", motionEvent, this);
        return this.androidTouchProcessor.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(@NonNull MotionEvent motionEvent) {
        if (isAttachedToFlutterEngine() && this.androidTouchProcessor.onGenericMotionEvent(motionEvent)) {
            return true;
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onHoverEvent(@NonNull MotionEvent motionEvent) {
        if (!isAttachedToFlutterEngine()) {
            return super.onHoverEvent(motionEvent);
        }
        AccessibilityBridge accessibilityBridge = this.accessibilityBridge;
        if (accessibilityBridge == null) {
            return false;
        }
        return accessibilityBridge.onAccessibilityHoverEvent(motionEvent);
    }

    @Override // android.view.View
    @Nullable
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        AccessibilityBridge accessibilityBridge = this.accessibilityBridge;
        if (accessibilityBridge == null || !accessibilityBridge.isAccessibilityEnabled()) {
            return null;
        }
        return this.accessibilityBridge;
    }

    @Nullable
    @SuppressLint({"SoonBlockedPrivateApi"})
    public View findViewByAccessibilityIdTraversal(int i) {
        if (Build.VERSION.SDK_INT < 29) {
            return findViewByAccessibilityIdRootedAtCurrentView(i, this);
        }
        try {
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            return (View) declaredMethod.invoke(this, Integer.valueOf(i));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    @SuppressLint({"DiscouragedPrivateApi"})
    private View findViewByAccessibilityIdRootedAtCurrentView(int i, View view) {
        int i2;
        Method declaredMethod;
        try {
            i2 = 0;
            declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", new Class[0]);
            declaredMethod.setAccessible(true);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        if (declaredMethod.invoke(view, new Object[0]).equals(Integer.valueOf(i))) {
            return view;
        }
        if (view instanceof ViewGroup) {
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i2 >= viewGroup.getChildCount()) {
                    break;
                }
                View viewFindViewByAccessibilityIdRootedAtCurrentView = findViewByAccessibilityIdRootedAtCurrentView(i, viewGroup.getChildAt(i2));
                if (viewFindViewByAccessibilityIdRootedAtCurrentView != null) {
                    return viewFindViewByAccessibilityIdRootedAtCurrentView;
                }
                i2++;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetWillNotDraw(boolean z, boolean z2) {
        setWillNotDraw((z || z2) ? false : true);
    }

    @NonNull
    @RequiresApi(24)
    @TargetApi(24)
    public PointerIcon getSystemPointerIcon(int i) {
        return PointerIcon.getSystemIcon(getContext(), i);
    }

    public void attachToFlutterEngine(@NonNull FlutterEngine flutterEngine) {
        WeexTracing.begin("attachToFlutterEngine");
        Log.m86431v(TAG, "Attaching to a FlutterEngine: " + flutterEngine);
        if (isAttachedToFlutterEngine()) {
            if (flutterEngine == this.flutterEngine) {
                Log.m86431v(TAG, "Already attached to this engine. Doing nothing.");
                return;
            } else {
                Log.m86431v(TAG, "Currently attached to a different engine. Detaching and then attaching to new engine.");
                detachFromFlutterEngine();
            }
        }
        this.flutterEngine = flutterEngine;
        FlutterRenderer renderer = flutterEngine.getRenderer();
        this.isFlutterUiDisplayed = renderer.isDisplayingFlutterUi();
        WeexTracing.begin("attachToRenderer");
        this.renderSurface.attachToRenderer(renderer);
        WeexTracing.end("attachToRenderer");
        renderer.addIsDisplayingFlutterUiListener(this.flutterUiDisplayListener);
        WeexTracing.begin("newAndroidTouchProcessor");
        this.androidTouchProcessor = new AndroidTouchProcessor(this.flutterEngine.getRenderer(), false);
        WeexTracing.end("newAndroidTouchProcessor");
        WeexTracing.begin("newAccessibilityBridge");
        AccessibilityBridge accessibilityBridge = new AccessibilityBridge(this, flutterEngine.getAccessibilityChannel(), (AccessibilityManager) getContext().getSystemService("accessibility"), getContext().getContentResolver(), this.flutterEngine.getPlatformViewsController());
        this.accessibilityBridge = accessibilityBridge;
        accessibilityBridge.setOnAccessibilityChangeListener(this.onAccessibilityChangeListener);
        resetWillNotDraw(this.accessibilityBridge.isAccessibilityEnabled(), this.accessibilityBridge.isTouchExplorationEnabled());
        this.flutterEngine.getPlatformViewsController().attachAccessibilityBridge(this.accessibilityBridge);
        WeexTracing.end("newAccessibilityBridge");
        this.flutterEngine.getPlatformViewsController().attachToFlutterRenderer(this.flutterEngine.getRenderer());
        sendUserSettingsToFlutter();
        sendViewportMetricsToFlutter();
        flutterEngine.getPlatformViewsController().attachToView(this);
        Iterator<FlutterEngineAttachmentListener> it = this.flutterEngineAttachmentListeners.iterator();
        while (it.hasNext()) {
            it.next().onFlutterEngineAttachedToFlutterView(flutterEngine);
        }
        if (this.isFlutterUiDisplayed) {
            this.flutterUiDisplayListener.onFlutterUiDisplayed();
        }
        WeexTracing.end("attachToFlutterEngine");
    }

    public void detachFromFlutterEngine() {
        Log.m86431v(TAG, "Detaching from a FlutterEngine: " + this.flutterEngine);
        if (!isAttachedToFlutterEngine()) {
            Log.m86431v(TAG, "Not attached to an engine. Doing nothing.");
            return;
        }
        Iterator<FlutterEngineAttachmentListener> it = this.flutterEngineAttachmentListeners.iterator();
        while (it.hasNext()) {
            it.next().onFlutterEngineDetachedFromFlutterView();
        }
        this.flutterEngine.getPlatformViewsController().detachFromView();
        this.flutterEngine.getPlatformViewsController().detachAccessibilityBridge();
        AccessibilityBridge accessibilityBridge = this.accessibilityBridge;
        if (accessibilityBridge != null) {
            accessibilityBridge.release();
            this.accessibilityBridge = null;
        }
        FlutterRenderer renderer = this.flutterEngine.getRenderer();
        this.isFlutterUiDisplayed = false;
        renderer.removeIsDisplayingFlutterUiListener(this.flutterUiDisplayListener);
        renderer.stopRenderingToSurface();
        renderer.setSemanticsEnabled(false);
        RenderSurface renderSurface = this.previousRenderSurface;
        if (renderSurface != null && this.renderSurface == this.unicornImageReaderView) {
            this.renderSurface = renderSurface;
        }
        this.renderSurface.detachFromRenderer();
        UnicornImageReaderView unicornImageReaderView = this.unicornImageReaderView;
        if (unicornImageReaderView != null) {
            unicornImageReaderView.closeImageReader();
            removeView(this.unicornImageReaderView);
            this.unicornImageReaderView = null;
        }
        UnicornImageView unicornImageView = this.unicornImageView;
        if (unicornImageView != null) {
            unicornImageView.closeImageReader();
            this.unicornImageView = null;
        }
        UnicornSurfaceTexture unicornSurfaceTexture = this.unicornSurfaceTexture;
        if (unicornSurfaceTexture != null) {
            unicornSurfaceTexture.release();
            this.unicornSurfaceTexture = null;
        }
        this.previousRenderSurface = null;
        this.flutterEngine = null;
    }

    public void validRenderSurface() {
        RenderSurface renderSurface = this.renderSurface;
        if (renderSurface != null) {
            renderSurface.valid();
        }
    }

    public void invalidRenderSurface() {
        RenderSurface renderSurface = this.renderSurface;
        if (renderSurface != null) {
            renderSurface.invalid();
        }
    }

    public void setWeexUnicornListener(IWeexUnicornListener iWeexUnicornListener) {
        this.mWeexUnicornListener = iWeexUnicornListener;
    }

    public void updateViewport() {
        updateViewportPadding();
        sendViewportMetricsToFlutter();
    }

    private void updateViewportPadding() {
        if (isAttachedToWindow()) {
            int[] iArr = new int[2];
            getLocationInWindow(iArr);
            FlutterRenderer.ViewportMetrics viewportMetrics = this.viewportMetrics;
            viewportMetrics.paddingLeft = iArr[0];
            viewportMetrics.paddingTop = iArr[1];
            Rect rect = new Rect();
            boolean globalVisibleRect = getGlobalVisibleRect(rect);
            int iHeight = rect.height();
            int screenHeightNoCache = MUSViewUtil.getScreenHeightNoCache(getContext());
            FlutterRenderer.ViewportMetrics viewportMetrics2 = this.viewportMetrics;
            int i = screenHeightNoCache - (viewportMetrics2.paddingTop + iHeight);
            if (iHeight == 0 || !globalVisibleRect || i < 0) {
                viewportMetrics2.paddingTop = MUSViewUtil.getScreenHeightNoCache(getContext());
                this.viewportMetrics.paddingBottom = 0;
            } else {
                viewportMetrics2.paddingBottom = i;
            }
            if (globalVisibleRect && rect.width() == getMeasuredWidth()) {
                this.viewportMetrics.paddingLeft = 0;
                return;
            }
            return;
        }
        if (getResources() == null || getResources().getDisplayMetrics() == null) {
            return;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        FlutterRenderer.ViewportMetrics viewportMetrics3 = this.viewportMetrics;
        viewportMetrics3.paddingLeft = displayMetrics.widthPixels;
        viewportMetrics3.paddingTop = displayMetrics.heightPixels;
    }

    public void convertToSurfaceView() {
        if (!(this.renderSurface instanceof UnicornTextureView)) {
            Log.m86429i(TAG, "Tried to convert to the surface view, but no texture view is used.");
            return;
        }
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine == null || flutterEngine.getRenderer() == null) {
            Log.m86429i(TAG, "Tried to convert to the surface view, but flutterEngine is null.");
            return;
        }
        this.renderSurface.pause();
        if (this.unicornSurfaceView == null) {
            UnicornSurfaceView unicornSurfaceView = new UnicornSurfaceView(getContext(), false);
            this.unicornSurfaceView = unicornSurfaceView;
            addView(unicornSurfaceView);
        }
        this.renderSurface = this.unicornSurfaceView;
        final FlutterRenderer renderer = this.flutterEngine.getRenderer();
        renderer.resetDisplayingFlags();
        this.renderSurface.attachToRenderer(renderer);
        renderer.addIsDisplayingFlutterUiListener(new FlutterUiDisplayListener() { // from class: io.unicorn.embedding.android.UnicornView.5
            @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
            public void onFlutterUiNoLongerDisplayed() {
            }

            @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
            public void onFlutterUiDisplayed() {
                renderer.removeIsDisplayingFlutterUiListener(this);
                if (UnicornView.this.unicornTextureView != null) {
                    UnicornView unicornView = UnicornView.this;
                    unicornView.removeView(unicornView.unicornTextureView);
                    UnicornView.this.unicornTextureView = null;
                }
            }
        });
        Log.m86429i(TAG, "Convert to SurfaceView!");
    }

    public void convertToTextureView() {
        if (!(this.renderSurface instanceof UnicornSurfaceView)) {
            Log.m86429i(TAG, "Tried to surface the texture view, but no surface view is used.");
            return;
        }
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine == null || flutterEngine.getRenderer() == null) {
            Log.m86429i(TAG, "Tried to convert to the surface view, but flutterEngine is null.");
            return;
        }
        this.renderSurface.pause();
        if (this.unicornTextureView == null) {
            UnicornTextureView unicornTextureView = new UnicornTextureView(getContext());
            this.unicornTextureView = unicornTextureView;
            addView(unicornTextureView);
        }
        this.unicornTextureView.setOpaque(false);
        this.renderSurface = this.unicornTextureView;
        final FlutterRenderer renderer = this.flutterEngine.getRenderer();
        renderer.resetDisplayingFlags();
        this.renderSurface.attachToRenderer(renderer);
        renderer.addIsDisplayingFlutterUiListener(new FlutterUiDisplayListener() { // from class: io.unicorn.embedding.android.UnicornView.6
            @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
            public void onFlutterUiNoLongerDisplayed() {
            }

            @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
            public void onFlutterUiDisplayed() {
                UnicornView.this.unicornTextureView.setOpaque(true);
                renderer.removeIsDisplayingFlutterUiListener(this);
                UnicornView.this.destroySurfaceView();
            }
        });
        Log.m86429i(TAG, "Convert to TextureView!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void destroySurfaceView() {
        postDelayed(new Runnable() { // from class: io.unicorn.embedding.android.UnicornView.7
            @Override // java.lang.Runnable
            public void run() {
                if (UnicornView.this.unicornSurfaceView == null || UnicornView.this.renderSurface == UnicornView.this.unicornSurfaceView) {
                    return;
                }
                UnicornView unicornView = UnicornView.this;
                unicornView.removeView(unicornView.unicornSurfaceView);
                UnicornView.this.unicornSurfaceView = null;
            }
        }, 30L);
    }

    @NonNull
    @VisibleForTesting
    public UnicornImageReaderView createImageView() {
        int width = getWidth();
        int height = getHeight();
        if (width <= 0) {
            width = this.viewportMetrics.width;
        }
        if (height <= 0) {
            height = this.viewportMetrics.height;
        }
        return new UnicornImageReaderView(getContext(), width, height, UnicornImageReaderView.SurfaceKind.background);
    }

    public void convertToImageView() {
        this.renderSurface.pause();
        if (this.unicornImageReaderView == null) {
            UnicornImageReaderView unicornImageReaderViewCreateImageView = createImageView();
            this.unicornImageReaderView = unicornImageReaderViewCreateImageView;
            addView(unicornImageReaderViewCreateImageView);
        } else {
            int width = getWidth();
            int height = getHeight();
            if (width <= 0) {
                width = this.viewportMetrics.width;
            }
            if (height <= 0) {
                height = this.viewportMetrics.height;
            }
            this.unicornImageReaderView.resizeIfNeeded(width, height);
        }
        this.previousRenderSurface = this.renderSurface;
        UnicornImageReaderView unicornImageReaderView = this.unicornImageReaderView;
        this.renderSurface = unicornImageReaderView;
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine != null) {
            unicornImageReaderView.attachToRenderer(flutterEngine.getRenderer());
            RenderSurface renderSurface = this.previousRenderSurface;
            if (renderSurface instanceof UnicornTextureView) {
                if (((UnicornTextureView) renderSurface).isOpaque()) {
                    return;
                }
                post(new Runnable() { // from class: io.unicorn.embedding.android.UnicornView.8
                    @Override // java.lang.Runnable
                    public void run() {
                        if (UnicornView.this.previousRenderSurface != null) {
                            ((UnicornTextureView) UnicornView.this.previousRenderSurface).setAlpha(0.0f);
                        }
                    }
                });
            } else if ((renderSurface instanceof UnicornSurfaceView) && ((UnicornSurfaceView) renderSurface).getRenderTransparently()) {
                post(new Runnable() { // from class: io.unicorn.embedding.android.UnicornView.9
                    @Override // java.lang.Runnable
                    public void run() {
                        if (UnicornView.this.previousRenderSurface != null) {
                            ((UnicornSurfaceView) UnicornView.this.previousRenderSurface).setAlpha(0.0f);
                            ((UnicornSurfaceView) UnicornView.this.previousRenderSurface).setZOrderOnTop(false);
                            ((UnicornSurfaceView) UnicornView.this.previousRenderSurface).setVisibility(8);
                            ((UnicornSurfaceView) UnicornView.this.previousRenderSurface).setVisibility(0);
                        }
                    }
                });
            }
        }
    }

    public void setRenderSurfaceOpaque(boolean z) {
        RenderSurface renderSurface = this.renderSurface;
        if (renderSurface instanceof UnicornTextureView) {
            ((UnicornTextureView) renderSurface).setOpaque(z);
        }
    }

    public void revertImageView(@NonNull final Runnable runnable) {
        if (this.unicornImageReaderView == null) {
            Log.m86431v(TAG, "Tried to revert the image view, but no image view is used.");
            return;
        }
        RenderSurface renderSurface = this.previousRenderSurface;
        if (renderSurface == null) {
            Log.m86431v(TAG, "Tried to revert the image view, but no previous surface was used.");
            return;
        }
        if (renderSurface instanceof UnicornTextureView) {
            if (!((UnicornTextureView) renderSurface).isOpaque()) {
                ((UnicornTextureView) this.previousRenderSurface).setAlpha(1.0f);
            }
        } else if ((renderSurface instanceof UnicornSurfaceView) && ((UnicornSurfaceView) renderSurface).getRenderTransparently()) {
            ((UnicornSurfaceView) this.previousRenderSurface).setAlpha(1.0f);
            ((UnicornSurfaceView) this.previousRenderSurface).setZOrderOnTop(true);
        }
        this.renderSurface = this.previousRenderSurface;
        this.previousRenderSurface = null;
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine == null) {
            this.unicornImageReaderView.detachFromRenderer();
            runnable.run();
            return;
        }
        final FlutterRenderer renderer = flutterEngine.getRenderer();
        if (renderer == null) {
            this.unicornImageReaderView.detachFromRenderer();
            runnable.run();
        } else {
            this.renderSurface.attachToRenderer(renderer);
            renderer.addIsDisplayingFlutterUiListener(new FlutterUiDisplayListener() { // from class: io.unicorn.embedding.android.UnicornView.10
                @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
                public void onFlutterUiNoLongerDisplayed() {
                }

                @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
                public void onFlutterUiDisplayed() {
                    renderer.removeIsDisplayingFlutterUiListener(this);
                    runnable.run();
                    if ((UnicornView.this.renderSurface instanceof UnicornImageReaderView) || UnicornView.this.unicornImageReaderView == null) {
                        return;
                    }
                    UnicornView.this.unicornImageReaderView.detachFromRenderer();
                }
            });
        }
    }

    public void attachOverlaySurfaceToRender(UnicornImageReaderView unicornImageReaderView) {
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine != null) {
            unicornImageReaderView.attachToRenderer(flutterEngine.getRenderer());
        }
    }

    public boolean acquireLatestImageViewFrame() {
        UnicornImageReaderView unicornImageReaderView = this.unicornImageReaderView;
        if (unicornImageReaderView != null) {
            return unicornImageReaderView.acquireLatestImage();
        }
        return false;
    }

    @VisibleForTesting
    public boolean isAttachedToFlutterEngine() {
        FlutterEngine flutterEngine = this.flutterEngine;
        return flutterEngine != null && flutterEngine.getRenderer() == this.renderSurface.getAttachedRenderer();
    }

    @Nullable
    @VisibleForTesting
    public FlutterEngine getAttachedFlutterEngine() {
        return this.flutterEngine;
    }

    @VisibleForTesting
    public void addFlutterEngineAttachmentListener(@NonNull FlutterEngineAttachmentListener flutterEngineAttachmentListener) {
        this.flutterEngineAttachmentListeners.add(flutterEngineAttachmentListener);
    }

    @VisibleForTesting
    public void removeFlutterEngineAttachmentListener(@NonNull FlutterEngineAttachmentListener flutterEngineAttachmentListener) {
        this.flutterEngineAttachmentListeners.remove(flutterEngineAttachmentListener);
    }

    private void sendViewportMetricsToFlutter() {
        if (!isAttachedToFlutterEngine()) {
            Log.m86433w(TAG, "Tried to send viewport metrics from Android to Flutter but this FlutterView was not attached to a FlutterEngine.");
            return;
        }
        this.viewportMetrics.devicePixelRatio = getResources().getDisplayMetrics().density;
        this.flutterEngine.getRenderer().setViewportMetrics(this.viewportMetrics);
    }

    @Override // android.view.View
    public void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        super.onProvideAutofillVirtualStructure(viewStructure, i);
    }

    public void registerEditTextFocusView(View view) {
        this.mCurEditTextFocusView = view;
    }

    public void clearCurEditTextFocusView(View view) {
        if (this.mCurEditTextFocusView == view) {
            this.mCurEditTextFocusView = null;
        }
    }

    private void clearForceInput(MotionEvent motionEvent) {
        if (!this.mEnableFixInputBlurSwitch && motionEvent.getAction() == 0) {
            View view = this.mCurEditTextFocusView;
            if (isShouldHideInput(view, motionEvent.getX(), motionEvent.getY())) {
                view.clearFocus();
            }
        }
    }

    private void hideSurfaceRecoverView() {
        ImageView imageView = this.mSurfaceCoverImageView;
        if (imageView != null && imageView.getVisibility() == 0) {
            this.mSurfaceCoverImageView.setVisibility(8);
        }
    }

    private boolean isShouldHideInput(View view, float f, float f2) {
        if (!(view instanceof EditText)) {
            return false;
        }
        int[] iArr = {0, 0};
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return f <= ((float) i) || f >= ((float) (view.getWidth() + i)) || f2 <= ((float) i2) || f2 >= ((float) (view.getHeight() + i2));
    }

    public void onResume() {
        ImageView imageView;
        if (this.unicornSurfaceView == null || (imageView = this.mSurfaceCoverImageView) == null || imageView.getVisibility() != 0 || this.mSurfaceIsDestroyed) {
            return;
        }
        this.mSurfaceCoverImageView.setVisibility(8);
        this.mIsShowSurfaceCover = false;
    }

    public void showRecoverSurface() {
        if (this.unicornSurfaceView == null || this.mIsShowSurfaceCover) {
            return;
        }
        this.mIsShowSurfaceCover = true;
        ByteBuffer imageByteBuffer = getAttachedFlutterEngine().getRenderer().getImageByteBuffer();
        if (this.mSurfaceCoverImageView == null) {
            ImageView imageView = new ImageView(getContext());
            this.mSurfaceCoverImageView = imageView;
            imageView.setBackgroundColor(-1);
            this.mSurfaceCoverImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            addView(this.mSurfaceCoverImageView, new FrameLayout.LayoutParams(-1, -1));
        }
        if (imageByteBuffer != null) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.unicornSurfaceView.getWidth(), this.unicornSurfaceView.getHeight(), Bitmap.Config.RGB_565);
            bitmapCreateBitmap.copyPixelsFromBuffer(imageByteBuffer);
            this.mSurfaceCoverImageView.setImageBitmap(bitmapCreateBitmap);
        }
        getAttachedFlutterEngine().getRenderer().destroyImageByteBuffer();
        if (this.mSurfaceCoverImageView.getVisibility() == 8) {
            this.mSurfaceCoverImageView.setVisibility(0);
        }
        if (this.mSurfaceStateListener == null) {
            UnicornSurfaceView.SurfaceStateListener surfaceStateListener = new UnicornSurfaceView.SurfaceStateListener() { // from class: io.unicorn.embedding.android.UnicornView.11
                @Override // io.unicorn.embedding.android.UnicornSurfaceView.SurfaceStateListener
                public void onSurfaceCreate() {
                    UnicornView.this.mIsShowSurfaceCover = false;
                    UnicornView.this.mSurfaceIsDestroyed = false;
                }

                @Override // io.unicorn.embedding.android.UnicornSurfaceView.SurfaceStateListener
                public void onSurfaceDestroy() {
                    UnicornView.this.mSurfaceIsDestroyed = true;
                }
            };
            this.mSurfaceStateListener = surfaceStateListener;
            this.unicornSurfaceView.setSurfaceStateListener(surfaceStateListener);
        }
    }

    public int promoteRenderSurface() {
        if (this.flutterEngine == null) {
            MUSLog.m78525e("UnicornView", "FlutterView.promoteRenderSurface failed flutterEngine is null");
            return 1;
        }
        RenderSurface renderSurface = this.renderSurface;
        if (renderSurface == null) {
            MUSLog.m78525e("UnicornView", "FlutterView.promoteRenderSurface failed - renderSurface is null");
            return 2;
        }
        if (renderSurface == this.unicornSurfaceView) {
            MUSLog.m78525e("UnicornView", "当前是unicornSurfaceView return不执行");
            return 0;
        }
        if ((renderSurface instanceof UnicornImageView) && !((UnicornImageView) renderSurface).hasContent()) {
            Log.m86427e("UnicornView", "此时imageView无内容 做pending机制");
            addPendingPromoteRenderSurface();
            return 0;
        }
        Log.m86427e("UnicornView", "开始做SurfaceView的转换");
        if (this.unicornSurfaceView == null) {
            this.unicornSurfaceView = new UnicornSurfaceView(getContext());
            int iIndexOfChild = indexOfChild(this.unicornImageView);
            if (iIndexOfChild != -1) {
                addView(this.unicornSurfaceView, iIndexOfChild + 1);
            } else {
                addView(this.unicornSurfaceView);
            }
        }
        Runnable runnable = new Runnable() { // from class: io.unicorn.embedding.android.UnicornView.12
            @Override // java.lang.Runnable
            public void run() {
                UnicornView unicornView = UnicornView.this;
                unicornView.renderSurface = unicornView.unicornSurfaceView;
                final FlutterRenderer renderer = UnicornView.this.flutterEngine.getRenderer();
                renderer.resetDisplayingFlags();
                UnicornView.this.renderSurface.attachToRenderer(renderer);
                renderer.addIsDisplayingFlutterUiListener(new FlutterUiDisplayListener() { // from class: io.unicorn.embedding.android.UnicornView.12.1
                    @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
                    public void onFlutterUiNoLongerDisplayed() {
                    }

                    @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
                    public void onFlutterUiDisplayed() {
                        renderer.removeIsDisplayingFlutterUiListener(this);
                        if (UnicornView.this.unicornImageView != null) {
                            UnicornView.this.unicornImageView.destroy();
                            UnicornView unicornView2 = UnicornView.this;
                            unicornView2.removeView(unicornView2.unicornImageView);
                            UnicornView.this.unicornImageView = null;
                        }
                    }
                });
            }
        };
        if (this.unicornSurfaceView.hasSurface()) {
            runnable.run();
        } else {
            this.unicornSurfaceView.initForPromote(runnable);
        }
        return 0;
    }

    private void addPendingPromoteRenderSurface() {
        this.unicornImageView.setFirstFrameRunable(new Runnable() { // from class: io.unicorn.embedding.android.UnicornView.13
            @Override // java.lang.Runnable
            public void run() {
                UnicornView.this.promoteRenderSurface();
            }
        });
    }
}
