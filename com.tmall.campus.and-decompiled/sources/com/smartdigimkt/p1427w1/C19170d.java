package com.smartdigimkt.p1427w1;

import android.animation.Animator;
import com.smartdigimkt.p1415u1.AbstractC19007g;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.scale.AlbumScaleMainView;

/* JADX INFO: renamed from: com.smartdigimkt.w1.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C19170d extends AbstractC19007g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AlbumScaleMainView f70603a;

    public C19170d(AlbumScaleMainView albumScaleMainView) {
        this.f70603a = albumScaleMainView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f70603a.f69598f.sendEmptyMessageDelayed(100, 500L);
    }
}
