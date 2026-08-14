package com.taobao.android.abilitykit.ability.pop.animation;

/* JADX INFO: loaded from: classes6.dex */
public interface IAKPopAnimationCallback {
    void onAnimationFailure(IAKPopAnimation iAKPopAnimation);

    void onAnimationFinished(AnimatorWrapper animatorWrapper);

    void onAnimationStart(AnimatorWrapper animatorWrapper);

    void onAnimationUpdate();
}
