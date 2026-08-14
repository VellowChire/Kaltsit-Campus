package p007cj.mobile;

import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.p012fw.component.videoplayer2.PtgCoreVideo;

/* JADX INFO: loaded from: classes.dex */
public final class _it implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ PtgCoreVideo f1428_a;

    public _it(PtgCoreVideo ptgCoreVideo) {
        this.f1428_a = ptgCoreVideo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PtgCoreVideo ptgCoreVideo;
        int i;
        if (this.f1428_a.f2843_f == null) {
            return;
        }
        StringBuilder sbM779_a = _ib.m779_a("mMediaPlayer restart: setVolume(");
        sbM779_a.append(this.f1428_a.f2848_k);
        sbM779_a.append(", ");
        sbM779_a.append(this.f1428_a.f2849_l);
        sbM779_a.append(")");
        Logger.m1203d("PtgCoreVideo", sbM779_a.toString());
        PtgCoreVideo ptgCoreVideo2 = this.f1428_a;
        ptgCoreVideo2.f2843_f.setVolume(ptgCoreVideo2.f2848_k, ptgCoreVideo2.f2849_l);
        PtgCoreVideo ptgCoreVideo3 = this.f1428_a;
        int i2 = ptgCoreVideo3.f2838_a;
        if (i2 == 4) {
            ptgCoreVideo3.f2843_f.start();
            this.f1428_a.f2843_f.setLooping(false);
            ptgCoreVideo = this.f1428_a;
            i = 3;
        } else if (i2 == 6) {
            ptgCoreVideo3.f2843_f.start();
            this.f1428_a.f2843_f.setLooping(false);
            ptgCoreVideo = this.f1428_a;
            i = 5;
        } else if (i2 == 7 || i2 == -1) {
            ptgCoreVideo3.f2843_f.reset();
            PtgCoreVideo ptgCoreVideo4 = this.f1428_a;
            PtgCoreVideo.m1263_a(new _j3(ptgCoreVideo4, ptgCoreVideo4.f2845_h));
            ptgCoreVideo = this.f1428_a;
            i = 10;
        } else {
            ptgCoreVideo3.f2843_f.reset();
            PtgCoreVideo ptgCoreVideo5 = this.f1428_a;
            PtgCoreVideo.m1263_a(new _j3(ptgCoreVideo5, ptgCoreVideo5.f2845_h));
            ptgCoreVideo = this.f1428_a;
            i = 11;
        }
        ptgCoreVideo.f2838_a = i;
        ptgCoreVideo.m1264_a(i);
    }
}
