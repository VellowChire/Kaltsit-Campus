package com.smartdigimkt.p1409t1;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.motion.widget.Key;

/* JADX INFO: renamed from: com.smartdigimkt.t1.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C18956i extends AbstractC18949b {
    public C18956i(View view) {
        super(view);
    }

    @Override // com.smartdigimkt.p1409t1.AbstractC18949b
    /* JADX INFO: renamed from: b */
    public final ValueAnimator mo77878b() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f70001a, Key.ROTATION, 0.0f, 4.0f, 0.0f, -4.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatMode(1);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        return objectAnimatorOfFloat;
    }
}
