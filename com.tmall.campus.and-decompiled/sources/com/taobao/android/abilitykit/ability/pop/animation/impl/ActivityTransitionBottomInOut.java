package com.taobao.android.abilitykit.ability.pop.animation.impl;

import android.app.Activity;
import android.app.ActivityGroup;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.taobao.android.abilitykit.C19606R;
import com.taobao.android.abilitykit.ability.pop.PopConfiguration;
import com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation;
import com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimationCallback;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ActivityTransitionBottomInOut.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ActivityTransitionBottomInOut implements IAKPopAnimation {
    private AKPopBottomInOutAnimation outAnimation = new AKPopBottomInOutAnimation();

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    @Nullable
    public String getPropertyName() {
        return null;
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    @NotNull
    public String animationKey() {
        return "actTransBottomInOut";
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public long showDurationInMills() {
        return PopConfiguration.getShowDuration();
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public long dismissDurationInMills() {
        return PopConfiguration.getHideDuration();
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public void show(@NotNull View targetView, @Nullable View view, @Nullable IAKPopAnimationCallback iAKPopAnimationCallback) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        show(targetView, view, iAKPopAnimationCallback, (int) showDurationInMills());
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public void show(@NotNull View targetView, @Nullable View view, @Nullable IAKPopAnimationCallback iAKPopAnimationCallback, int i) {
        Window window;
        Window window2;
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        if (iAKPopAnimationCallback != null) {
            iAKPopAnimationCallback.onAnimationStart(null);
        }
        Context context = targetView.getContext();
        if (!(context instanceof Activity)) {
            context = null;
        }
        Activity activity = (Activity) context;
        if (activity != null) {
            activity.overridePendingTransition(C19606R.anim.mega_anim_bottom_in, 0);
        }
        if (targetView.getContext() instanceof ActivityGroup) {
            Context context2 = targetView.getContext();
            if (!(context2 instanceof Activity)) {
                context2 = null;
            }
            Activity activity2 = (Activity) context2;
            if (activity2 != null && (window2 = activity2.getWindow()) != null) {
                window2.addFlags(2);
            }
            Context context3 = targetView.getContext();
            if (!(context3 instanceof Activity)) {
                context3 = null;
            }
            Activity activity3 = (Activity) context3;
            if (activity3 != null && (window = activity3.getWindow()) != null) {
                window.setDimAmount(0.5f);
            }
        }
        if (iAKPopAnimationCallback != null) {
            iAKPopAnimationCallback.onAnimationFinished(null);
        }
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public void dismiss(@NotNull View targetView, @Nullable IAKPopAnimationCallback iAKPopAnimationCallback) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        this.outAnimation.dismiss(targetView, iAKPopAnimationCallback);
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public boolean isAnimating() {
        return this.outAnimation.isAnimating();
    }
}
