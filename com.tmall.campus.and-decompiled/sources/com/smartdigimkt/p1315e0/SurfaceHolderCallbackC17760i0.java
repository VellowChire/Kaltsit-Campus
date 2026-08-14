package com.smartdigimkt.p1315e0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.smartdigimkt.p1328g0.InterfaceC17922m;
import com.smartdigimkt.p1334h0.C18002c;
import com.smartdigimkt.p1364m0.C18201c;
import com.smartdigimkt.p1364m0.InterfaceC18205g;
import com.smartdigimkt.p1426w0.InterfaceC19157k;
import com.smartdigimkt.p1426w0.InterfaceC19166t;
import java.util.Iterator;

/* JADX INFO: renamed from: com.smartdigimkt.e0.i0 */
/* JADX INFO: loaded from: classes6.dex */
public final class SurfaceHolderCallbackC17760i0 implements InterfaceC19166t, InterfaceC17922m, InterfaceC18205g, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17762j0 f65684a;

    public SurfaceHolderCallbackC17760i0(C17762j0 c17762j0) {
        this.f65684a = c17762j0;
    }

    @Override // com.smartdigimkt.p1426w0.InterfaceC19166t
    /* JADX INFO: renamed from: a */
    public final void mo76677a(C18002c c18002c) {
        this.f65684a.getClass();
        Iterator it = this.f65684a.f65701g.iterator();
        while (it.hasNext()) {
            ((InterfaceC19166t) it.next()).mo76677a(c18002c);
        }
    }

    @Override // com.smartdigimkt.p1426w0.InterfaceC19166t
    /* JADX INFO: renamed from: b */
    public final void mo76683b(String str, long j, long j2) {
        Iterator it = this.f65684a.f65701g.iterator();
        while (it.hasNext()) {
            ((InterfaceC19166t) it.next()).mo76683b(str, j, j2);
        }
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17922m
    /* JADX INFO: renamed from: c */
    public final void mo76684c(C18002c c18002c) {
        Iterator it = this.f65684a.f65702h.iterator();
        while (it.hasNext()) {
            ((InterfaceC17922m) it.next()).mo76684c(c18002c);
        }
        this.f65684a.getClass();
        this.f65684a.getClass();
        this.f65684a.getClass();
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17922m
    /* JADX INFO: renamed from: d */
    public final void mo76685d(C18002c c18002c) {
        this.f65684a.getClass();
        Iterator it = this.f65684a.f65702h.iterator();
        while (it.hasNext()) {
            ((InterfaceC17922m) it.next()).mo76685d(c18002c);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.f65684a.m76688a(new Surface(surfaceTexture), true);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f65684a.m76688a(null, true);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f65684a.m76688a(surfaceHolder.getSurface(), false);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f65684a.m76688a(null, false);
    }

    @Override // com.smartdigimkt.p1426w0.InterfaceC19166t
    /* JADX INFO: renamed from: b */
    public final void mo76682b(C18002c c18002c) {
        Iterator it = this.f65684a.f65701g.iterator();
        while (it.hasNext()) {
            ((InterfaceC19166t) it.next()).mo76682b(c18002c);
        }
        this.f65684a.getClass();
        this.f65684a.getClass();
    }

    @Override // com.smartdigimkt.p1426w0.InterfaceC19166t
    /* JADX INFO: renamed from: a */
    public final void mo76676a(C17775s c17775s) {
        this.f65684a.getClass();
        Iterator it = this.f65684a.f65701g.iterator();
        while (it.hasNext()) {
            ((InterfaceC19166t) it.next()).mo76676a(c17775s);
        }
    }

    @Override // com.smartdigimkt.p1426w0.InterfaceC19166t
    /* JADX INFO: renamed from: a */
    public final void mo76673a(int i, long j) {
        Iterator it = this.f65684a.f65701g.iterator();
        while (it.hasNext()) {
            ((InterfaceC19166t) it.next()).mo76673a(i, j);
        }
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17922m
    /* JADX INFO: renamed from: b */
    public final void mo76680b(int i) {
        this.f65684a.getClass();
        Iterator it = this.f65684a.f65702h.iterator();
        while (it.hasNext()) {
            ((InterfaceC17922m) it.next()).mo76680b(i);
        }
    }

    @Override // com.smartdigimkt.p1426w0.InterfaceC19166t
    /* JADX INFO: renamed from: a */
    public final void mo76672a(int i, int i2, int i3, float f) {
        Iterator it = this.f65684a.f65699e.iterator();
        while (it.hasNext()) {
            ((InterfaceC19157k) it.next()).mo77261a(i, i2);
        }
        Iterator it2 = this.f65684a.f65701g.iterator();
        while (it2.hasNext()) {
            ((InterfaceC19166t) it2.next()).mo76672a(i, i2, i3, f);
        }
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17922m
    /* JADX INFO: renamed from: b */
    public final void mo76681b(C17775s c17775s) {
        this.f65684a.getClass();
        Iterator it = this.f65684a.f65702h.iterator();
        while (it.hasNext()) {
            ((InterfaceC17922m) it.next()).mo76681b(c17775s);
        }
    }

    @Override // com.smartdigimkt.p1426w0.InterfaceC19166t
    /* JADX INFO: renamed from: a */
    public final void mo76675a(Surface surface) {
        C17762j0 c17762j0 = this.f65684a;
        if (c17762j0.f65704j == surface) {
            Iterator it = c17762j0.f65699e.iterator();
            while (it.hasNext()) {
                ((InterfaceC19157k) it.next()).getClass();
            }
        }
        Iterator it2 = this.f65684a.f65701g.iterator();
        while (it2.hasNext()) {
            ((InterfaceC19166t) it2.next()).mo76675a(surface);
        }
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17922m
    /* JADX INFO: renamed from: a */
    public final void mo76679a(String str, long j, long j2) {
        Iterator it = this.f65684a.f65702h.iterator();
        while (it.hasNext()) {
            ((InterfaceC17922m) it.next()).mo76679a(str, j, j2);
        }
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17922m
    /* JADX INFO: renamed from: a */
    public final void mo76674a(int i, long j, long j2) {
        Iterator it = this.f65684a.f65702h.iterator();
        while (it.hasNext()) {
            ((InterfaceC17922m) it.next()).mo76674a(i, j, j2);
        }
    }

    @Override // com.smartdigimkt.p1364m0.InterfaceC18205g
    /* JADX INFO: renamed from: a */
    public final void mo76678a(C18201c c18201c) {
        Iterator it = this.f65684a.f65700f.iterator();
        while (it.hasNext()) {
            ((InterfaceC18205g) it.next()).mo76678a(c18201c);
        }
    }
}
