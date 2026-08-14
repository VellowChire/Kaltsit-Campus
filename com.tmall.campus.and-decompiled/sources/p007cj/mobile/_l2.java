package p007cj.mobile;

import android.view.View;
import p007cj.mobile.p012fw.component.video.PtgVideoView;
import p007cj.mobile.p012fw.component.videoplayer2.PtgCoreVideo;

/* JADX INFO: loaded from: classes.dex */
public final class _l2 implements View.OnClickListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ PtgVideoView f1741_a;

    public _l2(PtgVideoView ptgVideoView) {
        this.f1741_a = ptgVideoView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PtgCoreVideo ptgCoreVideo = this.f1741_a.f2780_j;
        if (ptgCoreVideo == null) {
            return;
        }
        if (ptgCoreVideo.getCurrStatus() != 4) {
            this.f1741_a.f2780_j.m1267_c();
            return;
        }
        PtgCoreVideo ptgCoreVideo2 = this.f1741_a.f2780_j;
        ptgCoreVideo2.getClass();
        PtgCoreVideo.m1263_a(new _it(ptgCoreVideo2));
    }
}
