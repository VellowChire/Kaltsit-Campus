package com.smartdigimkt.p1310d2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.FullOrientationG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C17680l extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullOrientationG2CV2View f65524a;

    public C17680l(FullOrientationG2CV2View fullOrientationG2CV2View) {
        this.f65524a = fullOrientationG2CV2View;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        this.f65524a.f69681i++;
    }
}
