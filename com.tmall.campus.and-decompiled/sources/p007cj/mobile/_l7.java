package p007cj.mobile;

import android.graphics.Bitmap;
import android.widget.ImageView;
import p007cj.mobile.p012fw.component.video.PtgVideoView;

/* JADX INFO: loaded from: classes.dex */
public final class _l7 implements _lj {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ PtgVideoView f1749_a;

    public _l7(PtgVideoView ptgVideoView) {
        this.f1749_a = ptgVideoView;
    }

    @Override // p007cj.mobile._lj
    /* JADX INFO: renamed from: _a */
    public final void mo870_a(Bitmap bitmap) {
        PtgVideoView ptgVideoView;
        if (bitmap != null) {
            ImageView imageView = this.f1749_a.f2777_g;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
            PtgVideoView ptgVideoView2 = this.f1749_a;
            _i6 _i6Var = ptgVideoView2.f2790_t;
            if (_i6Var != null && _i6Var.f1378_b) {
                _ax.m426_a(ptgVideoView2.getContext(), bitmap, this.f1749_a.f2776_f);
            }
            if (this.f1749_a.f2787_q.get()) {
                return;
            }
            ptgVideoView = this.f1749_a;
            if (ptgVideoView.f1715_a == null) {
                return;
            }
        } else {
            if (this.f1749_a.f2787_q.get()) {
                return;
            }
            ptgVideoView = this.f1749_a;
            if (ptgVideoView.f1715_a == null) {
                return;
            }
        }
        ptgVideoView.f2787_q.set(true);
        this.f1749_a.f1715_a.mo397_a();
    }
}
