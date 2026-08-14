package com.smartdigimkt.p1433x1;

import android.animation.Animator;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.viewpager.VpMainImgAnimatorView;

/* JADX INFO: renamed from: com.smartdigimkt.x1.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C19194c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ VpMainImgAnimatorView f70769a;

    public C19194c(VpMainImgAnimatorView vpMainImgAnimatorView) {
        this.f70769a = vpMainImgAnimatorView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        VpMainImgAnimatorView vpMainImgAnimatorView = this.f70769a;
        int i = VpMainImgAnimatorView.f69606l;
        vpMainImgAnimatorView.m77817b();
        HandlerC19192a handlerC19192a = this.f70769a.f69614h;
        if (handlerC19192a != null) {
            handlerC19192a.removeMessages(100);
            this.f70769a.f69614h.sendEmptyMessageDelayed(100, 1500L);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
