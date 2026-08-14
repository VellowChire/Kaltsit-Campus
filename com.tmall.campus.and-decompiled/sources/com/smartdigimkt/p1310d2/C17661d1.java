package com.smartdigimkt.p1310d2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.SwipeG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.d1 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17661d1 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SwipeG2CV2View f65490a;

    public C17661d1(SwipeG2CV2View swipeG2CV2View) {
        this.f65490a = swipeG2CV2View;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        SwipeG2CV2View.m77831a(this.f65490a);
    }
}
