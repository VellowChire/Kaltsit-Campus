package p007cj.mobile;

import android.view.View;
import p007cj.mobile.p012fw.component.video.PtgVideoView;

/* JADX INFO: loaded from: classes.dex */
public final class _l3 implements View.OnClickListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ PtgVideoView f1742_a;

    public _l3(PtgVideoView ptgVideoView) {
        this.f1742_a = ptgVideoView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f1742_a.setSoundMute(!r2.f2784_n);
    }
}
