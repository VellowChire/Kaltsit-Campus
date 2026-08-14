package com.bykv.p828vk.component.ttvideo;

import android.view.Surface;
import android.view.SurfaceHolder;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.b */
/* JADX INFO: loaded from: classes4.dex */
public class SurfaceHolderCallbackC11337b implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a */
    private final WeakReference<TTVideoEngine> f51831a;

    public SurfaceHolderCallbackC11337b(TTVideoEngine tTVideoEngine) {
        this.f51831a = new WeakReference<>(tTVideoEngine);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        TTVideoEngine tTVideoEngine = this.f51831a.get();
        if (tTVideoEngine != null) {
            tTVideoEngine.m55236a(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        TTVideoEngine tTVideoEngine = this.f51831a.get();
        if (tTVideoEngine != null) {
            tTVideoEngine.m55236a((Surface) null);
        }
    }
}
