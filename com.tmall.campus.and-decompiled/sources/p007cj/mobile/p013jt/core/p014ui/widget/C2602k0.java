package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2602k0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2610o0 f4088a;

    public C2602k0(C2610o0 c2610o0) {
        this.f4088a = c2610o0;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f4088a.f4115h.start();
    }
}
