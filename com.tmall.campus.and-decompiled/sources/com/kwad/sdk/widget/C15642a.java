package com.kwad.sdk.widget;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.kwad.sdk.widget.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15642a {
    public static ValueAnimator ofArgb(int... iArr) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iArr);
        valueAnimator.setEvaluator(C15643b.m71499XJ());
        return valueAnimator;
    }
}
