package com.taobao.android.fcanvas.integration;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.fcanvas.integration.FCanvasInstance;
import com.taobao.android.fcanvas.integration.RenderSurface;

/* JADX INFO: loaded from: classes6.dex */
public class FCanvasTextureView extends TextureView implements RenderSurface {
    private boolean isAttachedToFCanvasRenderer;
    private boolean isSurfaceAvailableForRendering;

    @Nullable
    private FCanvasRenderer mFCanvasRenderer;
    private final FCanvas mHost;
    private RenderSurface.LifecycleListener mLifecycleListener;
    private FCanvasInstance.RenderType mRenderType;
    private final ViewportMetrics mViewportMetrics;
    private final TextureView.SurfaceTextureListener surfaceTextureListener;

    @Override // com.taobao.android.fcanvas.integration.RenderSurface
    public View getCanvasView() {
        return this;
    }

    public FCanvasTextureView(@NonNull Context context, @NonNull FCanvas fCanvas, @NonNull FCanvasInstance.RenderType renderType) {
        this(context, fCanvas, null, renderType);
    }

    public FCanvasTextureView(@NonNull Context context, @NonNull FCanvas fCanvas, @Nullable AttributeSet attributeSet, @NonNull FCanvasInstance.RenderType renderType) {
        super(context, attributeSet);
        this.isSurfaceAvailableForRendering = false;
        this.isAttachedToFCanvasRenderer = false;
        this.mViewportMetrics = new ViewportMetrics();
        this.surfaceTextureListener = new TextureView.SurfaceTextureListener() { // from class: com.taobao.android.fcanvas.integration.FCanvasTextureView.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                if (FCanvasTextureView.this.mHost != null) {
                    FCanvasTextureView.this.mHost.printLog(0, "[" + FCanvasTextureView.this.mRenderType.toString() + "] SurfaceTextureListener.onSurfaceTextureAvailable()", null);
                }
                FCanvasTextureView.this.isSurfaceAvailableForRendering = true;
                if (FCanvasTextureView.this.isAttachedToFCanvasRenderer) {
                    FCanvasTextureView.this.connectSurfaceToRenderer();
                }
                if (FCanvasTextureView.this.mLifecycleListener != null) {
                    FCanvasTextureView.this.mLifecycleListener.surfaceCreated();
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
                if (FCanvasTextureView.this.mHost != null) {
                    FCanvasTextureView.this.mHost.printLog(0, "[" + FCanvasTextureView.this.mRenderType.toString() + "] SurfaceTextureListener.onSurfaceTextureSizeChanged()", null);
                }
                if (FCanvasTextureView.this.isAttachedToFCanvasRenderer) {
                    FCanvasTextureView.this.changeSurfaceSize(i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
                FCanvasTextureView.this.postInvalidate();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
                if (FCanvasTextureView.this.mLifecycleListener != null) {
                    FCanvasTextureView.this.mLifecycleListener.surfaceDestroyed();
                }
                if (FCanvasTextureView.this.mHost != null) {
                    FCanvasTextureView.this.mHost.printLog(0, "[" + FCanvasTextureView.this.mRenderType.toString() + "] SurfaceTextureListener.onSurfaceTextureDestroyed()", null);
                }
                FCanvasTextureView.this.isSurfaceAvailableForRendering = false;
                if (!FCanvasTextureView.this.isAttachedToFCanvasRenderer) {
                    return true;
                }
                FCanvasTextureView.this.disconnectSurfaceFromRenderer();
                return true;
            }
        };
        this.mRenderType = renderType;
        this.mHost = fCanvas;
        init();
    }

    private void init() {
        setSurfaceTextureListener(this.surfaceTextureListener);
    }

    @Override // android.view.TextureView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ViewportMetrics viewportMetrics = this.mViewportMetrics;
        viewportMetrics.width = i;
        viewportMetrics.height = i2;
        viewportMetrics.devicePixelRatio = getResources().getDisplayMetrics().density;
        FCanvasRenderer fCanvasRenderer = this.mFCanvasRenderer;
        if (fCanvasRenderer != null) {
            fCanvasRenderer.setViewportMetrics(this.mViewportMetrics);
        }
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // com.taobao.android.fcanvas.integration.RenderSurface
    @Nullable
    public FCanvasRenderer getAttachedRenderer() {
        return this.mFCanvasRenderer;
    }

    @Override // com.taobao.android.fcanvas.integration.RenderSurface
    public void attachToRenderer(@NonNull FCanvasRenderer fCanvasRenderer) {
        FCanvas fCanvas = this.mHost;
        if (fCanvas != null) {
            fCanvas.printLog(0, "Attaching to FCanvasRenderer.", null);
        }
        if (this.mFCanvasRenderer != null) {
            FCanvas fCanvas2 = this.mHost;
            if (fCanvas2 != null) {
                fCanvas2.printLog(0, "Already connected to a FlutterRenderer. Detaching from old one and attaching to new one.", null);
            }
            this.mFCanvasRenderer.stopRenderingToSurface(this.mRenderType);
        }
        this.mFCanvasRenderer = fCanvasRenderer;
        this.isAttachedToFCanvasRenderer = true;
        if (this.isSurfaceAvailableForRendering) {
            FCanvas fCanvas3 = this.mHost;
            if (fCanvas3 != null) {
                fCanvas3.printLog(0, "[" + this.mRenderType.toString() + "] Surface is available for rendering. Connecting FCanvasRenderer to Android surface.", null);
            }
            connectSurfaceToRenderer();
        }
    }

    @Override // com.taobao.android.fcanvas.integration.RenderSurface
    public void detachFromRenderer() {
        if (this.mFCanvasRenderer != null) {
            FCanvas fCanvas = this.mHost;
            if (fCanvas != null) {
                fCanvas.printLog(0, "[" + this.mRenderType.toString() + "] Disconnecting FCanvasRenderer from Android surface.", null);
            }
            disconnectSurfaceFromRenderer();
            this.mFCanvasRenderer = null;
            this.isAttachedToFCanvasRenderer = false;
            return;
        }
        FCanvas fCanvas2 = this.mHost;
        if (fCanvas2 != null) {
            fCanvas2.printLog(0, "[" + this.mRenderType.toString() + "] detachFromRenderer() invoked when no FCanvasRenderer was attached.", null);
        }
    }

    @Override // com.taobao.android.fcanvas.integration.RenderSurface
    public FCanvasInstance.RenderType getRenderType() {
        return this.mRenderType;
    }

    @Override // com.taobao.android.fcanvas.integration.RenderSurface
    public void setLifecycleListener(@NonNull RenderSurface.LifecycleListener lifecycleListener) {
        this.mLifecycleListener = lifecycleListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectSurfaceToRenderer() {
        if (this.mFCanvasRenderer == null || getSurfaceTexture() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getSurfaceTexture() are non-null.");
        }
        this.mFCanvasRenderer.startRenderingToSurface(new Surface(getSurfaceTexture()), this.mRenderType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeSurfaceSize(int i, int i2) {
        if (this.mFCanvasRenderer == null) {
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
        FCanvas fCanvas = this.mHost;
        if (fCanvas != null) {
            fCanvas.printLog(0, "Notifying FCanvasRenderer that Android surface size has changed to " + i + " x " + i2, null);
        }
        this.mFCanvasRenderer.surfaceChanged(i, i2, this.mRenderType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disconnectSurfaceFromRenderer() {
        FCanvasRenderer fCanvasRenderer = this.mFCanvasRenderer;
        if (fCanvasRenderer == null) {
            throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
        }
        fCanvasRenderer.stopRenderingToSurface(this.mRenderType);
    }
}
