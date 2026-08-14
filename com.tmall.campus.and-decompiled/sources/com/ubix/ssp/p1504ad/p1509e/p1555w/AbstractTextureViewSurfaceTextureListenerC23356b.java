package com.ubix.ssp.p1504ad.p1509e.p1555w;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.lang.ref.SoftReference;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.b */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractTextureViewSurfaceTextureListenerC23356b implements TextureView.SurfaceTextureListener, SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a */
    protected static SurfaceTexture f73094a;

    /* JADX INFO: renamed from: b */
    protected SurfaceHolder f73095b;

    /* JADX INFO: renamed from: c */
    protected HandlerThread f73096c;

    /* JADX INFO: renamed from: d */
    protected Handler f73097d;

    /* JADX INFO: renamed from: e */
    protected Handler f73098e;

    /* JADX INFO: renamed from: f */
    protected SoftReference<AbstractViewOnClickListenerC23359e> f73099f;

    public AbstractTextureViewSurfaceTextureListenerC23356b(AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e) {
        this.f73099f = new SoftReference<>(abstractViewOnClickListenerC23359e);
    }

    /* JADX INFO: renamed from: a */
    public abstract long mo80326a();

    /* JADX INFO: renamed from: a */
    public abstract void mo80327a(float f, float f2);

    /* JADX INFO: renamed from: a */
    public abstract void mo80328a(long j);

    /* JADX INFO: renamed from: a */
    public abstract void mo80329a(C23355a c23355a);

    /* JADX INFO: renamed from: a */
    public abstract void mo80330a(boolean z);

    /* JADX INFO: renamed from: b */
    public abstract long mo80331b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo80332c();

    /* JADX INFO: renamed from: d */
    public abstract void mo80333d();

    /* JADX INFO: renamed from: e */
    public abstract void mo80334e();
}
