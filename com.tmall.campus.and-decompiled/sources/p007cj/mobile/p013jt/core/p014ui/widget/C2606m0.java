package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2606m0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2610o0 f4098a;

    public C2606m0(C2610o0 c2610o0) {
        this.f4098a = c2610o0;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f4098a.f4114g.start();
    }
}
