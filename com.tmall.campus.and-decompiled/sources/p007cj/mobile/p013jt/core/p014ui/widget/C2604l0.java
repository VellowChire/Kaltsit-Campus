package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2604l0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2610o0 f4097a;

    public C2604l0(C2610o0 c2610o0) {
        this.f4097a = c2610o0;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f4097a.f4116i.start();
    }
}
