package com.anythink.core.common.inner.p136ui.p137a.p138a;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.motion.widget.Key;

/* JADX INFO: renamed from: com.anythink.core.common.inner.ui.a.a.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4781f extends AbstractC4776a {
    public C4781f(View view) {
        super(view);
    }

    @Override // com.anythink.core.common.inner.p136ui.p137a.p138a.AbstractC4776a
    /* JADX INFO: renamed from: e */
    public final ValueAnimator mo11190e() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f14342a, Key.ROTATION, 0.0f, 4.0f, 0.0f, -4.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatMode(1);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        return objectAnimatorOfFloat;
    }
}
