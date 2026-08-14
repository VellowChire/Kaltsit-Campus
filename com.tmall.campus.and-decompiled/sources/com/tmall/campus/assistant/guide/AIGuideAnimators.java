package com.tmall.campus.assistant.guide;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIGuideAnimators.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\u000bJ3\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J3\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J3\u0010\u0013\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0010¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/assistant/guide/AIGuideAnimators;", "", "Landroid/view/View;", "topView", "bottomView", "", "duration", "Lkotlin/Function0;", "", "onAllAnimationsEnd", "playEnterAnimations", "(Landroid/view/View;Landroid/view/View;JLkotlin/jvm/functions/Function0;)V", "playExitAnimations", "view", "onAnimationEnd", "slideInFromTop", "(Landroid/view/View;JLkotlin/jvm/functions/Function0;)V", "slideInFromBottom", "slideOutToTop", "slideOutToBottom", "<init>", "()V", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AIGuideAnimators {

    @NotNull
    public static final AIGuideAnimators INSTANCE = new AIGuideAnimators();

    public final void slideInFromTop(final View view, final long duration, final Function0<Unit> onAnimationEnd) {
        view.post(new Runnable() { // from class: com.tmall.campus.assistant.guide.AIGuideAnimators$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AIGuideAnimators.slideInFromTop$lambda$1(view, duration, onAnimationEnd);
            }
        });
    }

    public static final void slideInFromTop$lambda$1(final View view, long j, final Function0 function0) {
        Intrinsics.checkNotNullParameter(view, "$view");
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 0, -view.getHeight(), 0, 0.0f);
        translateAnimation.setDuration(j);
        translateAnimation.setInterpolator(new DecelerateInterpolator());
        translateAnimation.setFillAfter(true);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.tmall.campus.assistant.guide.AIGuideAnimators$slideInFromTop$1$slideDownAnimation$1$1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(@Nullable Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(@Nullable Animation animation) {
                view.setAlpha(1.0f);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(@Nullable Animation animation) {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        view.startAnimation(translateAnimation);
    }

    public final void slideInFromBottom(final View view, final long duration, final Function0<Unit> onAnimationEnd) {
        view.post(new Runnable() { // from class: com.tmall.campus.assistant.guide.AIGuideAnimators$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AIGuideAnimators.slideInFromBottom$lambda$3(view, duration, onAnimationEnd);
            }
        });
    }

    public static final void slideInFromBottom$lambda$3(final View view, long j, final Function0 function0) {
        Intrinsics.checkNotNullParameter(view, "$view");
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 0, view.getHeight(), 0, 0.0f);
        translateAnimation.setDuration(j);
        translateAnimation.setInterpolator(new DecelerateInterpolator());
        translateAnimation.setFillAfter(true);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.tmall.campus.assistant.guide.AIGuideAnimators$slideInFromBottom$1$slideUpAnimation$1$1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(@Nullable Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(@Nullable Animation animation) {
                view.setAlpha(1.0f);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(@Nullable Animation animation) {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        view.startAnimation(translateAnimation);
    }

    public final void slideOutToTop(View view, long duration, final Function0<Unit> onAnimationEnd) {
        int i;
        float height = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        } else {
            i = 0;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 0, 0.0f, 0, -(height + i));
        translateAnimation.setDuration(duration);
        translateAnimation.setInterpolator(new DecelerateInterpolator());
        translateAnimation.setFillAfter(true);
        if (onAnimationEnd != null) {
            translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.tmall.campus.assistant.guide.AIGuideAnimators$slideOutToTop$slideUpAnimation$1$1$1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(@Nullable Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(@Nullable Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(@Nullable Animation animation) {
                    onAnimationEnd.invoke();
                }
            });
        }
        view.startAnimation(translateAnimation);
    }

    public final void slideOutToBottom(View view, long duration, final Function0<Unit> onAnimationEnd) {
        int i;
        float height = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        } else {
            i = 0;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 0, 0.0f, 0, height + i);
        translateAnimation.setDuration(duration);
        translateAnimation.setInterpolator(new DecelerateInterpolator());
        translateAnimation.setFillAfter(true);
        if (onAnimationEnd != null) {
            translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.tmall.campus.assistant.guide.AIGuideAnimators$slideOutToBottom$slideDownAnimation$1$1$1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(@Nullable Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(@Nullable Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(@Nullable Animation animation) {
                    onAnimationEnd.invoke();
                }
            });
        }
        view.startAnimation(translateAnimation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void playEnterAnimations$default(AIGuideAnimators aIGuideAnimators, View view, View view2, long j, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 300;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            function0 = null;
        }
        aIGuideAnimators.playEnterAnimations(view, view2, j2, function0);
    }

    public final void playEnterAnimations(@NotNull View topView, @NotNull View bottomView, long duration, @Nullable final Function0<Unit> onAllAnimationsEnd) {
        Intrinsics.checkNotNullParameter(topView, "topView");
        Intrinsics.checkNotNullParameter(bottomView, "bottomView");
        final Ref.IntRef intRef = new Ref.IntRef();
        final int i = 2;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.assistant.guide.AIGuideAnimators$playEnterAnimations$animationEndCallback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Function0<Unit> function02;
                Ref.IntRef intRef2 = intRef;
                int i2 = intRef2.element + 1;
                intRef2.element = i2;
                if (i2 != i || (function02 = onAllAnimationsEnd) == null) {
                    return;
                }
                function02.invoke();
            }
        };
        slideInFromTop(topView, duration, function0);
        slideInFromBottom(bottomView, duration, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void playExitAnimations$default(AIGuideAnimators aIGuideAnimators, View view, View view2, long j, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 200;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            function0 = null;
        }
        aIGuideAnimators.playExitAnimations(view, view2, j2, function0);
    }

    public final void playExitAnimations(@NotNull View topView, @NotNull View bottomView, long duration, @Nullable final Function0<Unit> onAllAnimationsEnd) {
        Intrinsics.checkNotNullParameter(topView, "topView");
        Intrinsics.checkNotNullParameter(bottomView, "bottomView");
        final Ref.IntRef intRef = new Ref.IntRef();
        final int i = 2;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.assistant.guide.AIGuideAnimators$playExitAnimations$animationEndCallback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Function0<Unit> function02;
                Ref.IntRef intRef2 = intRef;
                int i2 = intRef2.element + 1;
                intRef2.element = i2;
                if (i2 != i || (function02 = onAllAnimationsEnd) == null) {
                    return;
                }
                function02.invoke();
            }
        };
        slideOutToTop(topView, duration, function0);
        slideOutToBottom(bottomView, duration, function0);
    }
}
