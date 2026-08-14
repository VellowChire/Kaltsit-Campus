package com.smartdigimkt.p1396r1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: renamed from: com.smartdigimkt.r1.c1 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18590c1 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f68546a;

    public C18590c1(View view) {
        this.f68546a = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        View view = this.f68546a;
        if (view != null) {
            view.setVisibility(8);
        }
    }
}
