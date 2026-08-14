package com.smartdigimkt.p1409t1;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: renamed from: com.smartdigimkt.t1.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C18955h extends AbstractC18949b {

    /* JADX INFO: renamed from: e */
    public float f70021e;

    public C18955h(View view) {
        super(view);
        this.f70021e = 0.95f;
    }

    @Override // com.smartdigimkt.p1409t1.AbstractC18949b
    /* JADX INFO: renamed from: b */
    public final ValueAnimator mo77878b() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, this.f70021e);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.addUpdateListener(new C18954g(this));
        return valueAnimatorOfFloat;
    }
}
