package com.smartdigimkt.p1289a2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.smartdigimkt.a2.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C17474h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewOnClickListenerC17475i f65008a;

    public C17474h(ViewOnClickListenerC17475i viewOnClickListenerC17475i) {
        this.f65008a = viewOnClickListenerC17475i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        int y = (int) this.f65008a.f65009a.f69625a.getY();
        this.f65008a.f65009a.f69641q = ValueAnimator.ofInt(0, y);
        this.f65008a.f65009a.f69641q.setDuration(300L);
        this.f65008a.f65009a.f69641q.addUpdateListener(new C17472f(this, y));
        this.f65008a.f65009a.f69641q.addListener(new C17473g(this));
        RelativeLayout relativeLayout = this.f65008a.f65009a.f69626b;
        if (relativeLayout != null) {
            relativeLayout.setAlpha(0.0f);
            this.f65008a.f65009a.f69626b.setVisibility(0);
        }
        this.f65008a.f65009a.f69641q.start();
        this.f65008a.f65009a.f69637m.setVisibility(8);
    }
}
