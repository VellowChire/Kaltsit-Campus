package p007cj.mobile;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.p012fw.component.videoplayer2.PtgCoreVideo;

/* JADX INFO: loaded from: classes.dex */
public final class _j3 implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ SurfaceTexture f1448_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ PtgCoreVideo f1449_b;

    public _j3(PtgCoreVideo ptgCoreVideo, SurfaceTexture surfaceTexture) {
        this.f1449_b = ptgCoreVideo;
        this.f1448_a = surfaceTexture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        _j8 _j8Var;
        try {
            PtgCoreVideo ptgCoreVideo = this.f1449_b;
            if (ptgCoreVideo.f2843_f != null && (_j8Var = ptgCoreVideo.f2840_c) != null && _j8Var.getInfo() != null && this.f1448_a != null) {
                PtgCoreVideo ptgCoreVideo2 = this.f1449_b;
                ptgCoreVideo2.f2843_f.setDataSource(ptgCoreVideo2.f2840_c.getInfo().f1458_a);
                Surface surface = this.f1449_b.f2844_g;
                if (surface != null) {
                    surface.release();
                }
                this.f1449_b.f2844_g = new Surface(this.f1448_a);
                PtgCoreVideo ptgCoreVideo3 = this.f1449_b;
                ptgCoreVideo3.f2843_f.setSurface(ptgCoreVideo3.f2844_g);
                this.f1449_b.f2843_f.prepareAsync();
                PtgCoreVideo ptgCoreVideo4 = this.f1449_b;
                ptgCoreVideo4.f2838_a = 1;
                ptgCoreVideo4.m1264_a(1);
            }
        } catch (Exception e) {
            Logger.m1206e("openMediaPlayer", e.getMessage());
        }
    }
}
