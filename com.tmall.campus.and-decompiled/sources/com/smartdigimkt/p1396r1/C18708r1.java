package com.smartdigimkt.p1396r1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.r1 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18708r1 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseShakeView f68691a;

    public C18708r1(BaseShakeView baseShakeView) {
        this.f68691a = baseShakeView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        this.f68691a.f69140c++;
    }
}
