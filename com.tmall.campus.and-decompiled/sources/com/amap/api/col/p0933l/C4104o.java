package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import com.amap.api.maps.MapsInitializer;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.IGLSurfaceView;
import com.autonavi.base.p230ae.gmap.GLMapRender;

/* JADX INFO: renamed from: com.amap.api.col.3l.o */
/* JADX INFO: compiled from: AMapGLTextureView.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4104o extends TextureViewSurfaceTextureListenerC4114y implements IGLSurfaceView {

    /* JADX INFO: renamed from: a */
    public boolean f7905a;

    /* JADX INFO: renamed from: b */
    public IAMapDelegate f7906b;

    /* JADX INFO: renamed from: c */
    public GLMapRender f7907c;

    @Override // com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public final SurfaceHolder getHolder() {
        return null;
    }

    @Override // com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public final void setZOrderOnTop(boolean z) {
    }

    public C4104o(Context context, boolean z) {
        super(context);
        this.f7906b = null;
        this.f7907c = null;
        this.f7905a = false;
        C3895dj.m3840a(this);
        this.f7906b = new C4100l(this, context, z);
    }

    /* JADX INFO: renamed from: a */
    public final IAMapDelegate m5556a() {
        return this.f7906b;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        try {
            return this.f7906b.onTouchEvent(motionEvent);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public final void setEGLConfigChooser(C3893dh c3893dh) {
        super.m5627a(c3893dh);
    }

    @Override // com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public final void setEGLContextFactory(C3894di c3894di) {
        super.m5628a(c3894di);
    }

    @Override // com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public final void onDetachedGLThread() {
        C3910dz.m3988a(C3909dy.f6330c, "AMapGLTextureView onDetachedGLThread MapsInitializer.isSupportRecycleView() " + MapsInitializer.isSupportRecycleView());
        if (MapsInitializer.isSupportRecycleView()) {
            mo5557b();
            try {
                GLMapRender gLMapRender = this.f7907c;
                if (gLMapRender != null) {
                    gLMapRender.onDetachedFromWindow();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            super.onDetachedFromWindow();
        }
    }

    @Override // com.amap.api.col.p0933l.TextureViewSurfaceTextureListenerC4114y, com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public final void setRenderer(GLSurfaceView.Renderer renderer) {
        this.f7907c = (GLMapRender) renderer;
        super.setRenderer(renderer);
    }

    @Override // com.amap.api.col.p0933l.TextureViewSurfaceTextureListenerC4114y
    /* JADX INFO: renamed from: b */
    public final void mo5557b() {
        C3910dz.m3988a(C3909dy.f6330c, "AMapGLTextureView onPause mMapRender.mSurfacedestoryed " + this.f7907c.mSurfacedestoryed);
        if (!this.f7907c.mSurfacedestoryed) {
            queueEvent(new Runnable() { // from class: com.amap.api.col.3l.o.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (C4104o.this.f7907c != null) {
                            C4104o.this.f7907c.onSurfaceDestory();
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                        C3908dx.m3952a(th);
                    }
                }
            });
            int i = 0;
            while (!this.f7907c.mSurfacedestoryed) {
                int i2 = i + 1;
                if (i >= 50) {
                    break;
                }
                try {
                    Thread.sleep(20L);
                } catch (InterruptedException unused) {
                }
                i = i2;
            }
        }
        super.mo5557b();
    }

    @Override // com.amap.api.col.p0933l.TextureViewSurfaceTextureListenerC4114y
    /* JADX INFO: renamed from: c */
    public final void mo5558c() {
        super.mo5558c();
        C3910dz.m3988a(C3909dy.f6330c, "AMapGLTextureView onResume");
    }

    @Override // com.amap.api.col.p0933l.TextureViewSurfaceTextureListenerC4114y, android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C3910dz.m3988a(C3909dy.f6330c, "AMapGLTextureView onSurfaceTextureDestroyed");
        requestRender();
        try {
            if (MapsInitializer.getTextureDestroyRender()) {
                Thread.sleep(100L);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            C3908dx.m3952a(th);
        }
        return super.onSurfaceTextureDestroyed(surfaceTexture);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        GLMapRender gLMapRender;
        super.onWindowVisibilityChanged(i);
        C3910dz.m3988a(C3909dy.f6330c, "AMapGLTextureView onWindowVisibilityChanged visibility ".concat(String.valueOf(i)));
        try {
            if (i != 8 && i != 4) {
                if (i != 0 || (gLMapRender = this.f7907c) == null) {
                    return;
                }
                gLMapRender.renderResume();
                return;
            }
            GLMapRender gLMapRender2 = this.f7907c;
            if (gLMapRender2 != null) {
                gLMapRender2.renderPause();
                this.f7905a = false;
            }
            requestRender();
        } catch (Throwable th) {
            th.printStackTrace();
            C3908dx.m3952a(th);
        }
    }

    @Override // com.amap.api.col.p0933l.TextureViewSurfaceTextureListenerC4114y, android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C3910dz.m3988a(C3909dy.f6330c, "AMapGLTextureView onAttachedToWindow");
        try {
            GLMapRender gLMapRender = this.f7907c;
            if (gLMapRender != null) {
                gLMapRender.onAttachedToWindow();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        mo5558c();
    }

    @Override // com.amap.api.col.p0933l.TextureViewSurfaceTextureListenerC4114y, android.view.View
    public final void onDetachedFromWindow() {
        C3910dz.m3988a(C3909dy.f6330c, "AMapGLTextureView onDetachedFromWindow MapsInitializer.isSupportRecycleView() " + MapsInitializer.isSupportRecycleView());
        if (MapsInitializer.isSupportRecycleView()) {
            return;
        }
        mo5557b();
        try {
            GLMapRender gLMapRender = this.f7907c;
            if (gLMapRender != null) {
                gLMapRender.onDetachedFromWindow();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.onDetachedFromWindow();
    }
}
