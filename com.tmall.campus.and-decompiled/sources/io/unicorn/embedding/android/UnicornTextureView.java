package io.unicorn.embedding.android;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.unicorn.Log;
import io.unicorn.embedding.engine.FlutterJNI;
import io.unicorn.embedding.engine.renderer.FlutterRenderer;
import io.unicorn.embedding.engine.renderer.RenderSurface;

/* JADX INFO: loaded from: classes8.dex */
public class UnicornTextureView extends TextureView implements RenderSurface {
    private static final String TAG = "FlutterTextureView";

    @Nullable
    private FlutterRenderer flutterRenderer;
    private boolean isAttachedToFlutterRenderer;
    private boolean isSurfaceAvailableForRendering;
    private final FlutterJNI.OnFrameAvailableListener mUpdateListener;

    @Nullable
    private Surface renderSurface;
    private boolean renderTransparently;
    private final TextureView.SurfaceTextureListener surfaceTextureListener;

    public UnicornTextureView(@NonNull Context context) {
        this(context, false);
    }

    public UnicornTextureView(@NonNull Context context, boolean z) {
        super(context);
        this.isSurfaceAvailableForRendering = false;
        this.isAttachedToFlutterRenderer = false;
        this.surfaceTextureListener = new TextureView.SurfaceTextureListener() { // from class: io.unicorn.embedding.android.UnicornTextureView.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                Log.m86431v(UnicornTextureView.TAG, "SurfaceTextureListener.onSurfaceTextureAvailable()");
                UnicornTextureView.this.isSurfaceAvailableForRendering = true;
                if (UnicornTextureView.this.isAttachedToFlutterRenderer) {
                    UnicornTextureView.this.connectSurfaceToRenderer();
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
                Log.m86431v(UnicornTextureView.TAG, "SurfaceTextureListener.onSurfaceTextureSizeChanged()");
                if (UnicornTextureView.this.isAttachedToFlutterRenderer) {
                    UnicornTextureView.this.changeSurfaceSize(i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
                Log.m86431v(UnicornTextureView.TAG, "SurfaceTextureListener.onSurfaceTextureDestroyed()");
                UnicornTextureView.this.isSurfaceAvailableForRendering = false;
                if (!UnicornTextureView.this.isAttachedToFlutterRenderer) {
                    return true;
                }
                UnicornTextureView.this.disconnectSurfaceFromRenderer();
                return true;
            }
        };
        this.mUpdateListener = new FlutterJNI.OnFrameAvailableListener() { // from class: io.unicorn.embedding.android.UnicornTextureView.2
            @Override // io.unicorn.embedding.engine.FlutterJNI.OnFrameAvailableListener
            public void onFrameAvailable() {
                if (UnicornTextureView.this.isAttachedToFlutterRenderer) {
                    boolean zIsOpaque = UnicornTextureView.this.isOpaque();
                    UnicornTextureView.this.setOpaque(!zIsOpaque);
                    UnicornTextureView.this.setOpaque(zIsOpaque);
                }
            }
        };
        this.renderTransparently = z;
        init();
    }

    private void init() {
        setSurfaceTextureListener(this.surfaceTextureListener);
        if (this.renderTransparently) {
            setOpaque(false);
        }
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
        }
        this.flutterRenderer = flutterRenderer;
        flutterRenderer.setOnFrameAvailableListener(this.mUpdateListener);
        this.isAttachedToFlutterRenderer = true;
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
            this.flutterRenderer.setOnFrameAvailableListener(null);
            this.flutterRenderer = null;
            this.isAttachedToFlutterRenderer = false;
            return;
        }
        Log.m86433w(TAG, "detachFromRenderer() invoked when no FlutterRenderer was attached.");
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public void pause() {
        if (this.flutterRenderer != null) {
            this.flutterRenderer = null;
            this.isAttachedToFlutterRenderer = false;
        } else {
            Log.m86433w(TAG, "pause() invoked when no FlutterRenderer was attached.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectSurfaceToRenderer() {
        if (this.flutterRenderer == null || getSurfaceTexture() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getSurfaceTexture() are non-null.");
        }
        Surface surface = new Surface(getSurfaceTexture());
        this.renderSurface = surface;
        this.flutterRenderer.startRenderingToSurface(surface, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeSurfaceSize(int i, int i2) {
        if (this.flutterRenderer == null) {
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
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
        Surface surface = this.renderSurface;
        if (surface != null) {
            surface.release();
            this.renderSurface = null;
        }
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public void invalid() {
        if (this.isAttachedToFlutterRenderer) {
            disconnectSurfaceFromRenderer();
        }
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public void valid() {
        if (this.isAttachedToFlutterRenderer) {
            connectSurfaceToRenderer();
        }
    }
}
