package com.amap.api.col.p0933l;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.view.MotionEvent;
import com.amap.api.maps.MapsInitializer;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.IGLSurfaceView;
import com.autonavi.base.p230ae.gmap.GLMapRender;

/* JADX INFO: renamed from: com.amap.api.col.3l.n */
/* JADX INFO: compiled from: AMapGLSurfaceView.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4103n extends GLSurfaceView implements IGLSurfaceView {

    /* JADX INFO: renamed from: a */
    public boolean f7901a;

    /* JADX INFO: renamed from: b */
    public IAMapDelegate f7902b;

    /* JADX INFO: renamed from: c */
    public GLMapRender f7903c;

    public C4103n(Context context, boolean z) {
        this(context, z, (byte) 0);
    }

    public C4103n(Context context, boolean z, byte b) {
        super(context, null);
        this.f7902b = null;
        this.f7903c = null;
        this.f7901a = false;
        C3895dj.m3840a(this);
        this.f7902b = new C4100l(this, context, z);
    }

    /* JADX INFO: renamed from: a */
    public final IAMapDelegate m5554a() {
        return this.f7902b;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        try {
            return this.f7902b.onTouchEvent(motionEvent);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Override // android.opengl.GLSurfaceView, com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public final void setRenderer(GLSurfaceView.Renderer renderer) {
        this.f7903c = (GLMapRender) renderer;
        super.setRenderer(renderer);
    }

    @Override // com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public final void setEGLConfigChooser(C3893dh c3893dh) {
        super.setEGLConfigChooser((GLSurfaceView.EGLConfigChooser) c3893dh);
    }

    @Override // com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public final void setEGLContextFactory(C3894di c3894di) {
        super.setEGLContextFactory((GLSurfaceView.EGLContextFactory) c3894di);
    }

    @Override // com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public final void onDetachedGLThread() {
        C3910dz.m3988a(C3909dy.f6330c, "AMapGLSurfaceView onDetachedGLThread MapsInitializer.isSupportRecycleView() " + MapsInitializer.isSupportRecycleView());
        if (MapsInitializer.isSupportRecycleView()) {
            onPause();
            try {
                GLMapRender gLMapRender = this.f7903c;
                if (gLMapRender != null) {
                    gLMapRender.onDetachedFromWindow();
                }
            } catch (Throwable th) {
                th.printStackTrace();
                C3908dx.m3952a(th);
            }
            super.onDetachedFromWindow();
        }
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        C3910dz.m3988a(C3909dy.f6330c, "AMapGLSurfaceView onPause mMapRender.mSurfacedestoryed " + this.f7903c.mSurfacedestoryed);
        if (!this.f7903c.mSurfacedestoryed) {
            queueEvent(new Runnable() { // from class: com.amap.api.col.3l.n.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (C4103n.this.f7903c != null) {
                        try {
                            C4103n.this.f7903c.onSurfaceDestory();
                        } catch (Throwable th) {
                            th.printStackTrace();
                            C3908dx.m3952a(th);
                        }
                    }
                }
            });
            int i = 0;
            while (!this.f7903c.mSurfacedestoryed) {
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
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        C3910dz.m3988a(C3909dy.f6330c, "AMapGLSurfaceView onPause");
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        C3910dz.m3988a(C3909dy.f6330c, "AMapGLSurfaceView onWindowVisibilityChanged visibility ".concat(String.valueOf(i)));
        try {
            if (i == 8 || i == 4) {
                GLMapRender gLMapRender = this.f7903c;
                if (gLMapRender != null) {
                    gLMapRender.renderPause();
                    this.f7901a = false;
                }
            } else {
                if (i != 0) {
                    return;
                }
                GLMapRender gLMapRender2 = this.f7903c;
                if (gLMapRender2 != null) {
                    gLMapRender2.renderResume();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            C3908dx.m3952a(th);
        }
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C3910dz.m3988a(C3909dy.f6330c, "AMapGLSurfaceView onAttachedToWindow");
        try {
            GLMapRender gLMapRender = this.f7903c;
            if (gLMapRender != null) {
                gLMapRender.onAttachedToWindow();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            C3908dx.m3952a(th);
        }
        onResume();
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        C3910dz.m3988a(C3909dy.f6330c, "AMapGLSurfaceView onDetachedFromWindow MapsInitializer.isSupportRecycleView() " + MapsInitializer.isSupportRecycleView());
        if (MapsInitializer.isSupportRecycleView()) {
            return;
        }
        onPause();
        try {
            GLMapRender gLMapRender = this.f7903c;
            if (gLMapRender != null) {
                gLMapRender.onDetachedFromWindow();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.onDetachedFromWindow();
    }
}
