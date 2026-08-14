package com.smartdigimkt.p1396r1;

import android.animation.ValueAnimator;
import android.os.Looper;
import com.smartdigimkt.sdk.basead.p1406ui.SpreadAnimLayout;

/* JADX INFO: renamed from: com.smartdigimkt.r1.k6 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18659k6 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SpreadAnimLayout f68627a;

    public C18659k6(SpreadAnimLayout spreadAnimLayout) {
        this.f68627a = spreadAnimLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        SpreadAnimLayout spreadAnimLayout = this.f68627a;
        C18667l6 c18667l6 = spreadAnimLayout.f69473c;
        c18667l6.f68642b = (int) ((1.0f - fFloatValue) * 255.0f);
        c18667l6.f68641a.set(spreadAnimLayout.f69474d);
        float f = -((int) (spreadAnimLayout.f69476f * fFloatValue));
        this.f68627a.f69473c.f68641a.inset(f, f);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            this.f68627a.invalidate();
        } else {
            this.f68627a.postInvalidate();
        }
    }
}
