package com.smartdigimkt.p1336h2;

import android.animation.Animator;
import com.smartdigimkt.sdk.basead.p1406ui.improveclick.ambience.BubbleDropAnimView;

/* JADX INFO: renamed from: com.smartdigimkt.h2.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18014f implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BubbleDropAnimView f66587a;

    public C18014f(BubbleDropAnimView bubbleDropAnimView) {
        this.f66587a = bubbleDropAnimView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f66587a.f69804f = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
