package io.unicorn.embedding.android;

import android.content.Context;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.unicorn.Log;
import io.unicorn.embedding.engine.renderer.FlutterRenderer;
import io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener;
import io.unicorn.embedding.engine.renderer.RenderSurface;

/* JADX INFO: loaded from: classes8.dex */
public class UnicornSurfaceView extends SurfaceView implements RenderSurface {
    private static final String TAG = "FlutterSurfaceView";

    @Nullable
    private FlutterRenderer flutterRenderer;
    private final FlutterUiDisplayListener flutterUiDisplayListener;
    private boolean isAttachedToFlutterRenderer;
    private boolean isSurfaceAvailableForRendering;
    private int mCurrentHeight;
    private int mCurrentWidth;
    private SurfaceStateListener mSurfaceStateListener;
    private final boolean renderTransparently;
    private final SurfaceHolder.Callback surfaceCallback;
    private Runnable swapSurfaceCallback;

    public interface SurfaceStateListener {
        void onSurfaceCreate();

        void onSurfaceDestroy();
    }

    public static void preloadClass() {
    }

    public UnicornSurfaceView(@NonNull Context context) {
        this(context, null, false);
    }

    public UnicornSurfaceView(@NonNull Context context, boolean z) {
        this(context, null, z);
    }

    public UnicornSurfaceView(@NonNull Context context, @Nullable AttributeSet attributeSet, boolean z) {
        super(context, attributeSet);
        this.isSurfaceAvailableForRendering = false;
        this.isAttachedToFlutterRenderer = false;
        this.mCurrentWidth = 0;
        this.mCurrentHeight = 0;
        this.surfaceCallback = new SurfaceHolder.Callback() { // from class: io.unicorn.embedding.android.UnicornSurfaceView.1
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(@NonNull SurfaceHolder surfaceHolder) {
                Log.m86431v(UnicornSurfaceView.TAG, "SurfaceHolder.Callback.startRenderingToSurface()");
                UnicornSurfaceView.this.isSurfaceAvailableForRendering = true;
                if (UnicornSurfaceView.this.isAttachedToFlutterRenderer) {
                    UnicornSurfaceView.this.connectSurfaceToRenderer();
                }
                UnicornSurfaceView.this.promoteSwapSurface();
                if (UnicornSurfaceView.this.mSurfaceStateListener != null) {
                    UnicornSurfaceView.this.mSurfaceStateListener.onSurfaceCreate();
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(@NonNull SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                Log.m86431v(UnicornSurfaceView.TAG, "SurfaceHolder.Callback.surfaceChanged()");
                if (UnicornSurfaceView.this.isAttachedToFlutterRenderer) {
                    UnicornSurfaceView.this.changeSurfaceSize(i2, i3);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(@NonNull SurfaceHolder surfaceHolder) {
                Log.m86431v(UnicornSurfaceView.TAG, "SurfaceHolder.Callback.stopRenderingToSurface()");
                UnicornSurfaceView.this.isSurfaceAvailableForRendering = false;
                if (UnicornSurfaceView.this.isAttachedToFlutterRenderer) {
                    UnicornSurfaceView.this.disconnectSurfaceFromRenderer();
                }
                if (UnicornSurfaceView.this.mSurfaceStateListener != null) {
                    UnicornSurfaceView.this.mSurfaceStateListener.onSurfaceDestroy();
                }
            }
        };
        this.flutterUiDisplayListener = new FlutterUiDisplayListener() { // from class: io.unicorn.embedding.android.UnicornSurfaceView.2
            @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
            public void onFlutterUiNoLongerDisplayed() {
            }

            @Override // io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener
            public void onFlutterUiDisplayed() {
                Log.m86431v(UnicornSurfaceView.TAG, "onFlutterUiDisplayed()");
                UnicornSurfaceView.this.setAlpha(1.0f);
                if (UnicornSurfaceView.this.flutterRenderer != null) {
                    UnicornSurfaceView.this.flutterRenderer.removeIsDisplayingFlutterUiListener(this);
                }
                android.util.Log.i(UnicornSurfaceView.TAG, "onFlutterUiDisplayed ...");
            }
        };
        this.renderTransparently = z;
        init();
    }

    private void init() {
        if (this.renderTransparently) {
            getHolder().setFormat(-2);
            setZOrderOnTop(true);
        }
        getHolder().addCallback(this.surfaceCallback);
        setAlpha(0.0f);
    }

    @Override // android.view.SurfaceView, android.view.View
    public boolean gatherTransparentRegion(Region region) {
        if (getAlpha() < 1.0f) {
            return false;
        }
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        int i = iArr[0];
        region.op(i, iArr[1], (getRight() + i) - getLeft(), (iArr[1] + getBottom()) - getTop(), Region.Op.DIFFERENCE);
        return true;
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    @Nullable
    public FlutterRenderer getAttachedRenderer() {
        return this.flutterRenderer;
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public void attachToRenderer(@NonNull FlutterRenderer flutterRenderer) {
        Log.m86431v(TAG, "Attaching to FlutterRenderer.");
        if (this.flutterRenderer != null) {
            Log.m86431v(TAG, "Already connected to a FlutterRenderer. Detaching from old one and attaching to new one.");
            this.flutterRenderer.stopRenderingToSurface();
            this.flutterRenderer.removeIsDisplayingFlutterUiListener(this.flutterUiDisplayListener);
        }
        this.flutterRenderer = flutterRenderer;
        this.isAttachedToFlutterRenderer = true;
        flutterRenderer.addIsDisplayingFlutterUiListener(this.flutterUiDisplayListener);
        if (this.isSurfaceAvailableForRendering) {
            Log.m86431v(TAG, "Surface is available for rendering. Connecting FlutterRenderer to Android surface.");
            connectSurfaceToRenderer();
        }
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public void detachFromRenderer() {
        if (this.flutterRenderer != null) {
            if (getWindowToken() != null) {
                Log.m86431v(TAG, "Disconnecting FlutterRenderer from Android surface.");
                disconnectSurfaceFromRenderer();
            }
            setAlpha(0.0f);
            this.flutterRenderer.removeIsDisplayingFlutterUiListener(this.flutterUiDisplayListener);
            this.flutterRenderer = null;
            this.isAttachedToFlutterRenderer = false;
            return;
        }
        Log.m86433w(TAG, "detachFromRenderer() invoked when no FlutterRenderer was attached.");
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public void pause() {
        FlutterRenderer flutterRenderer = this.flutterRenderer;
        if (flutterRenderer != null) {
            flutterRenderer.removeIsDisplayingFlutterUiListener(this.flutterUiDisplayListener);
            this.flutterRenderer = null;
            this.isAttachedToFlutterRenderer = false;
            return;
        }
        Log.m86433w(TAG, "pause() invoked when no FlutterRenderer was attached.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectSurfaceToRenderer() {
        if (this.flutterRenderer == null || getHolder() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getHolder() are non-null.");
        }
        this.mCurrentWidth = getHolder().getSurfaceFrame().width();
        this.mCurrentHeight = getHolder().getSurfaceFrame().height();
        this.flutterRenderer.startRenderingToSurface(getHolder().getSurface());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeSurfaceSize(int i, int i2) {
        if (this.flutterRenderer == null) {
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
        if (this.mCurrentWidth == i && this.mCurrentHeight == i2) {
            return;
        }
        this.mCurrentWidth = i;
        this.mCurrentHeight = i2;
        Log.m86431v(TAG, "Notifying FlutterRenderer that Android surface size has changed to " + i + " x " + i2);
        this.flutterRenderer.surfaceChanged(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disconnectSurfaceFromRenderer() {
        FlutterRenderer flutterRenderer = this.flutterRenderer;
        if (flutterRenderer == null) {
            throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
        }
        flutterRenderer.stopRenderingToSurface();
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public void invalid() {
        if (this.isAttachedToFlutterRenderer) {
            disconnectSurfaceFromRenderer();
            setAlpha(0.0f);
        }
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public void valid() {
        if (this.isAttachedToFlutterRenderer) {
            setAlpha(1.0f);
            connectSurfaceToRenderer();
        }
    }

    public boolean getRenderTransparently() {
        return this.renderTransparently;
    }

    public boolean hasSurface() {
        return this.isSurfaceAvailableForRendering;
    }

    public void initForPromote(Runnable runnable) {
        this.swapSurfaceCallback = runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void promoteSwapSurface() {
        Runnable runnable;
        if (this.isAttachedToFlutterRenderer || (runnable = this.swapSurfaceCallback) == null) {
            return;
        }
        post(runnable);
        this.swapSurfaceCallback = null;
    }

    public void setSurfaceStateListener(SurfaceStateListener surfaceStateListener) {
        this.mSurfaceStateListener = surfaceStateListener;
    }
}
