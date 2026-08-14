package p007cj.mobile;

import android.widget.FrameLayout;
import android.widget.ImageView;
import p007cj.mobile.p012fw.component.video.PtgVideoView;

/* JADX INFO: loaded from: classes.dex */
public final class _l4 implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ FrameLayout.LayoutParams f1743_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ PtgVideoView f1744_b;

    public _l4(PtgVideoView ptgVideoView, FrameLayout.LayoutParams layoutParams) {
        this.f1744_b = ptgVideoView;
        this.f1743_a = layoutParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout.LayoutParams layoutParams;
        ImageView imageView = this.f1744_b.f2777_g;
        if (imageView == null || (layoutParams = this.f1743_a) == null) {
            return;
        }
        imageView.setLayoutParams(layoutParams);
        this.f1744_b.f2777_g.setVisibility(0);
    }
}
