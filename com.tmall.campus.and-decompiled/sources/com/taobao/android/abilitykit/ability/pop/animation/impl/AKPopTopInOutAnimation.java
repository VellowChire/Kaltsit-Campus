package com.taobao.android.abilitykit.ability.pop.animation.impl;

import android.animation.ObjectAnimator;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public class AKPopTopInOutAnimation extends AbsAKPopAnimation<ObjectAnimator, ObjectAnimator> {
    private final String PROPERTY = "translationY";

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public String animationKey() {
        return "topInOut";
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.impl.AbsAKPopAnimation
    @NonNull
    public ObjectAnimator createInAnimator(@NonNull View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        float translationY = view.getTranslationY() - view.getHeight();
        float translationY2 = view.getTranslationY();
        int i = iArr[1];
        this.inAnimateValue = new float[]{i + translationY, i + translationY2};
        return ObjectAnimator.ofFloat(view, "translationY", translationY, translationY2);
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.impl.AbsAKPopAnimation
    @NonNull
    public ObjectAnimator createOutAnimator(@NonNull View view) {
        view.getLocationInWindow(new int[2]);
        this.outAnimateValue = new float[]{r1[1] + view.getTranslationY(), (r1[1] + view.getTranslationY()) - view.getHeight()};
        return ObjectAnimator.ofFloat(view, "translationY", view.getTranslationY(), view.getTranslationY() - view.getHeight());
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public String getPropertyName() {
        return "translationY";
    }
}
