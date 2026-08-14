package com.taobao.android.abilitykit.ability.pop.animation;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface IAKPopAnimation {
    String animationKey();

    void dismiss(@NonNull View view, @Nullable IAKPopAnimationCallback iAKPopAnimationCallback);

    long dismissDurationInMills();

    String getPropertyName();

    boolean isAnimating();

    void show(@NonNull View view, @Nullable View view2, @Nullable IAKPopAnimationCallback iAKPopAnimationCallback);

    void show(@NonNull View view, @Nullable View view2, @Nullable IAKPopAnimationCallback iAKPopAnimationCallback, int i);

    long showDurationInMills();
}
