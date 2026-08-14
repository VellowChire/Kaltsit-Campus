package com.taobao.android.abilitykit.ability.pop.animation.impl;

import android.animation.ObjectAnimator;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public class AKPopRightInOutAnimation extends AbsAKPopAnimation<ObjectAnimator, ObjectAnimator> {
    private final String PROPERTY = "translationX";

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public String animationKey() {
        return "rightInOut";
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.impl.AbsAKPopAnimation
    @NonNull
    public ObjectAnimator createInAnimator(@NonNull View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        float translationX = view.getTranslationX() + view.getWidth();
        float translationX2 = view.getTranslationX();
        int i = iArr[0];
        this.inAnimateValue = new float[]{i + translationX, i + translationX2};
        return ObjectAnimator.ofFloat(view, "translationX", translationX, translationX2);
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.impl.AbsAKPopAnimation
    @NonNull
    public ObjectAnimator createOutAnimator(@NonNull View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        float translationX = view.getTranslationX();
        float translationX2 = view.getTranslationX() + view.getWidth();
        int i = iArr[0];
        this.outAnimateValue = new float[]{i + translationX, i + translationX2};
        return ObjectAnimator.ofFloat(view, "translationX", translationX, translationX2);
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public String getPropertyName() {
        return "translationX";
    }
}
