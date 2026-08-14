package p007cj.mobile;

import p007cj.mobile.p012fw.component.video.PtgVideoView;
import p007cj.mobile.p012fw.component.videoplayer2.PtgCoreVideo;

/* JADX INFO: loaded from: classes.dex */
public final class _l0 implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ PtgVideoView f1737_a;

    public _l0(PtgVideoView ptgVideoView) {
        this.f1737_a = ptgVideoView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PtgCoreVideo ptgCoreVideo;
        PtgVideoView ptgVideoView = this.f1737_a;
        if (!_in.m796_a(ptgVideoView.f2772_b) || (ptgCoreVideo = ptgVideoView.f2780_j) == null || ptgCoreVideo.getCurrStatus() == 7 || ptgVideoView.f2780_j.getCurrStatus() == 3) {
            return;
        }
        PtgVideoView ptgVideoView2 = this.f1737_a;
        if (ptgVideoView2.f2780_j == null || ptgVideoView2.getWindowVisibility() != 0) {
            return;
        }
        if (this.f1737_a.f2780_j.getCurrStatus() != 4) {
            this.f1737_a.getClass();
            this.f1737_a.f2780_j.m1267_c();
        } else {
            PtgCoreVideo ptgCoreVideo2 = this.f1737_a.f2780_j;
            ptgCoreVideo2.getClass();
            PtgCoreVideo.m1263_a(new _it(ptgCoreVideo2));
        }
    }
}
