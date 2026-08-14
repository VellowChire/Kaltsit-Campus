package io.unicorn.embedding.android;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.weex_framework.common.SurfaceTextureWrapper;
import com.taobao.android.weex_framework.p1469ui.IRenderComponent;
import io.unicorn.embedding.engine.renderer.FlutterRenderer;
import io.unicorn.embedding.engine.renderer.RenderSurface;

/* JADX INFO: loaded from: classes8.dex */
public class UnicornSurfaceTexture implements RenderSurface {
    private static final String TAG = "UnicornSurfaceTexture";
    private int bufferHeight;
    private int bufferWidth;

    @Nullable
    private FlutterRenderer flutterRenderer;
    private boolean isAttachedToFlutterRenderer;
    private IRenderComponent.SurfaceTextureListener mSurfaceTextureListener;
    private final Runnable onFrameConsumed;
    private final SurfaceTexture.OnFrameAvailableListener onFrameListener;
    private boolean released;

    @Nullable
    private Surface renderSurface;
    private SurfaceTexture surfaceTexture;

    @Nullable
    private SurfaceTextureWrapper textureWrapper;

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public void invalid() {
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public void pause() {
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public void valid() {
    }

    public UnicornSurfaceTexture(@NonNull Context context, int i, int i2) {
        this.isAttachedToFlutterRenderer = false;
        this.released = false;
        this.onFrameListener = new SurfaceTexture.OnFrameAvailableListener() { // from class: io.unicorn.embedding.android.UnicornSurfaceTexture.1
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public void onFrameAvailable(@NonNull SurfaceTexture surfaceTexture) {
                Log.i(UnicornSurfaceTexture.TAG, "Produce Frame ...");
                if (UnicornSurfaceTexture.this.released || UnicornSurfaceTexture.this.mSurfaceTextureListener == null) {
                    return;
                }
                UnicornSurfaceTexture.this.mSurfaceTextureListener.onFrameAvailable(UnicornSurfaceTexture.this.textureWrapper);
            }
        };
        this.onFrameConsumed = new Runnable() { // from class: io.unicorn.embedding.android.UnicornSurfaceTexture.2
            @Override // java.lang.Runnable
            public void run() {
                Log.i(UnicornSurfaceTexture.TAG, "Consumed Frame ...");
            }
        };
        this.bufferWidth = i;
        this.bufferHeight = i2;
    }

    public UnicornSurfaceTexture(@NonNull Context context) {
        this(context, 1, 1);
    }

    public void setOnSurfaceTextureListener(IRenderComponent.SurfaceTextureListener surfaceTextureListener) {
        this.mSurfaceTextureListener = surfaceTextureListener;
        SurfaceTextureWrapper surfaceTextureWrapper = this.textureWrapper;
        if (surfaceTextureWrapper == null || surfaceTextureListener == null) {
            return;
        }
        surfaceTextureListener.onSurfaceTextureCreated(surfaceTextureWrapper);
    }

    public void setBufferSize(int i, int i2) {
        if (i == this.bufferWidth && i2 == this.bufferHeight) {
            return;
        }
        this.bufferWidth = i;
        this.bufferHeight = i2;
        SurfaceTexture surfaceTexture = this.surfaceTexture;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i, i2);
        }
        FlutterRenderer flutterRenderer = this.flutterRenderer;
        if (flutterRenderer != null) {
            flutterRenderer.surfaceChanged(i, i2);
        }
    }

    private void createSurfaceTexture() {
        int i;
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.detachFromGLContext();
        surfaceTexture.setOnFrameAvailableListener(this.onFrameListener, new Handler());
        int i2 = this.bufferWidth;
        if (i2 > 0 && (i = this.bufferHeight) > 0) {
            surfaceTexture.setDefaultBufferSize(i2, i);
        }
        this.surfaceTexture = surfaceTexture;
        this.textureWrapper = new SurfaceTextureWrapper(surfaceTexture, this.onFrameConsumed);
    }

    public SurfaceTexture surfaceTexture() {
        return this.textureWrapper.surfaceTexture();
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public FlutterRenderer getAttachedRenderer() {
        return this.flutterRenderer;
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public void attachToRenderer(FlutterRenderer flutterRenderer) {
        IRenderComponent.SurfaceTextureListener surfaceTextureListener;
        this.flutterRenderer = flutterRenderer;
        this.isAttachedToFlutterRenderer = true;
        if (this.surfaceTexture == null) {
            createSurfaceTexture();
            SurfaceTextureWrapper surfaceTextureWrapper = this.textureWrapper;
            if (surfaceTextureWrapper != null && (surfaceTextureListener = this.mSurfaceTextureListener) != null) {
                surfaceTextureListener.onSurfaceTextureCreated(surfaceTextureWrapper);
            }
        }
        Surface surface = this.renderSurface;
        if (surface != null) {
            surface.release();
        }
        Surface surface2 = new Surface(surfaceTexture());
        this.renderSurface = surface2;
        this.flutterRenderer.startRenderingToSurface(surface2);
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public void detachFromRenderer() {
        if (this.isAttachedToFlutterRenderer) {
            IRenderComponent.SurfaceTextureListener surfaceTextureListener = this.mSurfaceTextureListener;
            if (surfaceTextureListener != null) {
                surfaceTextureListener.onSurfaceTextureDestroyed(this.textureWrapper);
            }
            FlutterRenderer flutterRenderer = this.flutterRenderer;
            if (flutterRenderer != null) {
                flutterRenderer.stopRenderingToSurface();
                this.flutterRenderer = null;
            }
            invalidateSurface();
            this.isAttachedToFlutterRenderer = false;
        }
    }

    public void release() {
        if (this.released) {
            return;
        }
        SurfaceTextureWrapper surfaceTextureWrapper = this.textureWrapper;
        if (surfaceTextureWrapper != null) {
            surfaceTextureWrapper.release();
            this.textureWrapper = null;
            this.surfaceTexture = null;
        }
        this.released = true;
    }

    public void invalidateSurface() {
        Surface surface = this.renderSurface;
        if (surface != null) {
            surface.release();
            this.renderSurface = null;
        }
    }
}
