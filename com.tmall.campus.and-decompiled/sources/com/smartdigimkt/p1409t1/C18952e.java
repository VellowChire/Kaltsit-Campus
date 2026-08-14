package com.smartdigimkt.p1409t1;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: renamed from: com.smartdigimkt.t1.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C18952e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18953f f70007a;

    public C18952e(C18953f c18953f) {
        this.f70007a = c18953f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View view = this.f70007a.f70001a;
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        C18953f c18953f = this.f70007a;
        if (c18953f.f70013j == null && c18953f.f70011h == null) {
            return;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        C18953f c18953f2 = this.f70007a;
        c18953f2.f70018o = (int) (((c18953f2.f70019p * 2) + c18953f2.f70003c + c18953f2.f70017n) * fFloatValue);
        c18953f2.f70001a.postInvalidate();
    }
}
