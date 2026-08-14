package com.taobao.android.abilitykit.ability.pop.animation.impl;

import android.animation.ObjectAnimator;
import android.view.View;
import androidx.annotation.NonNull;
import com.taobao.android.megautils.ScreenUtil;

/* JADX INFO: loaded from: classes6.dex */
public class AKPopBottomInOutAnimation extends AbsAKPopAnimation<ObjectAnimator, ObjectAnimator> {
    private final String PROPERTY = "translationY";

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public String animationKey() {
        return "bottomInOut";
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.impl.AbsAKPopAnimation
    @NonNull
    public ObjectAnimator createInAnimator(@NonNull View view) {
        view.getLocationInWindow(new int[2]);
        float translationY = view.getTranslationY() + view.getHeight();
        float translationY2 = view.getTranslationY();
        this.inAnimateValue = new float[]{ScreenUtil.px2dip(view.getContext(), r1[1] + translationY), ScreenUtil.px2dip(view.getContext(), r1[1] + translationY2)};
        return ObjectAnimator.ofFloat(view, "translationY", translationY, translationY2);
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.impl.AbsAKPopAnimation
    @NonNull
    public ObjectAnimator createOutAnimator(@NonNull View view) {
        view.getLocationInWindow(new int[2]);
        float translationY = view.getTranslationY();
        float translationY2 = view.getTranslationY() + view.getHeight();
        this.outAnimateValue = new float[]{ScreenUtil.px2dip(view.getContext(), r1[1] + translationY), ScreenUtil.px2dip(view.getContext(), r1[1] + translationY2)};
        return ObjectAnimator.ofFloat(view, "translationY", translationY, translationY2);
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public String getPropertyName() {
        return "translationY";
    }
}
