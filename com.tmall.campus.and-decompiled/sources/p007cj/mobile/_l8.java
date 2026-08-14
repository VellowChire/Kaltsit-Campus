package p007cj.mobile;

import android.widget.ImageView;
import p007cj.mobile.p012fw.component.video.PtgVideoView;

/* JADX INFO: loaded from: classes.dex */
public final class _l8 implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ PtgVideoView f1750_a;

    public _l8(PtgVideoView ptgVideoView) {
        this.f1750_a = ptgVideoView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PtgVideoView ptgVideoView = this.f1750_a;
        int i = PtgVideoView.f2771_v;
        ptgVideoView.getClass();
        ImageView imageView = this.f1750_a.f2777_g;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }
}
