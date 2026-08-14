package com.taobao.android.abilitykit.ability.pop.render.util;

import android.view.View;
import androidx.annotation.NonNull;
import com.taobao.android.abilitykit.ability.pop.animation.AnimatorWrapper;

/* JADX INFO: loaded from: classes6.dex */
public interface IGestureAnimation {

    public interface ICallback {
        void onAnimationEnd();

        void onAnimationStart(AnimatorWrapper animatorWrapper);

        void onPositionChange(float f, float f2, boolean z, String str);
    }

    void cancelAnimator();

    void close(@NonNull View view, float f, @NonNull ICallback iCallback);

    void collapse(@NonNull View view, float f, @NonNull ICallback iCallback);

    void expand(@NonNull View view, float f, @NonNull ICallback iCallback);

    boolean isAnimating();

    void updateAxis(boolean z);

    void updateLimitSize(int i, int i2);
}
