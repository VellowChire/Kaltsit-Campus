package com.smartdigimkt.p1310d2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.widget.ImageView;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.TwistG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.f1 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17667f1 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ TwistG2CV2View f65515a;

    public C17667f1(TwistG2CV2View twistG2CV2View) {
        this.f65515a = twistG2CV2View;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        try {
            ImageView imageView = this.f65515a.f69767i;
            if (imageView != null) {
                imageView.setRotation(0.0f);
                this.f65515a.f69767i.setRotationY(0.0f);
            }
            AnimatorSet animatorSet = this.f65515a.f69768j;
            if (animatorSet != null) {
                animatorSet.start();
            }
        } catch (Throwable unused) {
        }
    }
}
