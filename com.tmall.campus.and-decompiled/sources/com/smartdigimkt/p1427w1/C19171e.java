package com.smartdigimkt.p1427w1;

import android.animation.Animator;
import android.os.Handler;
import com.smartdigimkt.p1415u1.AbstractC19007g;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.scale.AlbumScaleMainView;

/* JADX INFO: renamed from: com.smartdigimkt.w1.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C19171e extends AbstractC19007g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AlbumScaleMainView f70604a;

    public C19171e(AlbumScaleMainView albumScaleMainView) {
        this.f70604a = albumScaleMainView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Handler handler = this.f70604a.f69598f;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(100, 500L);
        }
    }
}
