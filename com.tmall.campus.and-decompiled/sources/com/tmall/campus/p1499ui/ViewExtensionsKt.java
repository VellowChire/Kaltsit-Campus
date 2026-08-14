package com.tmall.campus.p1499ui;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.Fragment;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.base.IThrottleClickProvider;
import com.tmall.campus.p1499ui.base.ThrottleClickListener;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ViewExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0002\u001a\f\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u0003\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0003\u001a\n\u0010\u0007\u001a\u00020\u0001*\u00020\u0003\u001a\u0012\u0010\b\u001a\u00020\t*\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b\u001a\u0012\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r*\u00020\u0003\u001a\n\u0010\f\u001a\u00020\u0001*\u00020\u000e\u001a \u0010\u000f\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\r\u001a \u0010\u0013\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\r\u001a\u0018\u0010\u0014\u001a\u00020\u0001*\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\r\u001a\u0018\u0010\u0015\u001a\u00020\u0001*\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\r\u001a\u001c\u0010\u0016\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u001a\n\u0010\u001a\u001a\u00020\u0001*\u00020\u0003¨\u0006\u001b"}, m86443d2 = {"removeAllClickListener", "", "view", "Landroid/view/View;", "getHostActivity", "Landroid/app/Activity;", DAttrConstant.VISIBILITY_GONE, DAttrConstant.VISIBILITY_INVISIBLE, "isContainsTouchPoint", "", "motionEvent", "Landroid/view/MotionEvent;", "removeOnThrottleClickListener", "Lkotlin/Function0;", "Landroidx/fragment/app/Fragment;", "setOnClickListener", "throttleClickListener", "Lcom/tmall/campus/ui/base/ThrottleClickListener;", "onClickListener", "setOnDoubleClickListener", "setOnThrottleClickListener", "setOnThrottleDoubleClickListener", "smoothToHorizontal", "toX", "", "speed", "visible", "campus_ui_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ViewExtensionsKt {
    public static final void gone(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void visible(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public static final void invisible(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public static final void setOnClickListener(@NotNull View view, @NotNull ThrottleClickListener throttleClickListener, @NotNull Function0<Unit> onClickListener) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(throttleClickListener, "throttleClickListener");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        view.setOnClickListener(throttleClickListener.setOnClickListener(view, onClickListener));
    }

    public static final void setOnThrottleClickListener(@NotNull View view, @NotNull final Function0<Unit> onClickListener) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        Object context = view.getContext();
        while ((context instanceof ContextWrapper) && !(context instanceof Activity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof IThrottleClickProvider) {
            setOnClickListener(view, ((IThrottleClickProvider) context).getThrottleClickListener(), onClickListener);
        } else {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ui.ViewExtensionsKt$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewExtensionsKt.setOnThrottleClickListener$lambda$0(onClickListener, view2);
                }
            });
        }
    }

    public static final void setOnThrottleClickListener$lambda$0(Function0 onClickListener, View view) {
        Intrinsics.checkNotNullParameter(onClickListener, "$onClickListener");
        onClickListener.invoke();
    }

    public static final void setOnThrottleDoubleClickListener(@NotNull View view, @NotNull final Function0<Unit> onClickListener) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        Object context = view.getContext();
        while ((context instanceof ContextWrapper) && !(context instanceof Activity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof IThrottleClickProvider) {
            setOnDoubleClickListener(view, ((IThrottleClickProvider) context).getThrottleClickListener(), onClickListener);
        } else {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ui.ViewExtensionsKt$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewExtensionsKt.setOnThrottleDoubleClickListener$lambda$1(onClickListener, view2);
                }
            });
        }
    }

    public static final void setOnThrottleDoubleClickListener$lambda$1(Function0 onClickListener, View view) {
        Intrinsics.checkNotNullParameter(onClickListener, "$onClickListener");
        onClickListener.invoke();
    }

    @Nullable
    public static final Function0<Unit> removeOnThrottleClickListener(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object context = view.getContext();
        while ((context instanceof ContextWrapper) && !(context instanceof Activity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof IThrottleClickProvider) {
            return ((IThrottleClickProvider) context).getThrottleClickListener().removeOnClickListener(view);
        }
        view.setOnClickListener(null);
        return null;
    }

    public static final void setOnDoubleClickListener(@NotNull View view, @NotNull ThrottleClickListener throttleClickListener, @NotNull Function0<Unit> onClickListener) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(throttleClickListener, "throttleClickListener");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        view.setOnClickListener(throttleClickListener.setOnDoubleClickListener(view, onClickListener));
    }

    public static final void removeOnThrottleClickListener(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        removeAllClickListener(fragment.getView());
    }

    public static final void removeAllClickListener(View view) {
        if (view != null && view.hasOnClickListeners()) {
            removeOnThrottleClickListener(view);
        }
        if (view instanceof ViewGroup) {
            Iterator<View> it = ViewGroupKt.getChildren((ViewGroup) view).iterator();
            while (it.hasNext()) {
                removeAllClickListener(it.next());
            }
        }
    }

    @Nullable
    public static final Activity getHostActivity(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    public static /* synthetic */ void smoothToHorizontal$default(View view, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1000;
        }
        smoothToHorizontal(view, i, i2);
    }

    public static final void smoothToHorizontal(@NotNull final View view, final int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getScrollX(), i);
        valueAnimatorOfInt.setDuration((((long) Math.abs(i - view.getScrollX())) * 1000) / ((long) i2));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tmall.campus.ui.ViewExtensionsKt$$ExternalSyntheticLambda2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewExtensionsKt.smoothToHorizontal$lambda$2(i, view, valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
    }

    public static final void smoothToHorizontal$lambda$2(int i, View this_smoothToHorizontal, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(this_smoothToHorizontal, "$this_smoothToHorizontal");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (Math.abs(i - this_smoothToHorizontal.getScrollX()) > Math.abs(i - iIntValue)) {
            this_smoothToHorizontal.setScrollX(iIntValue);
        }
        Logger.d$default(Logger.INSTANCE, "smoothToHorizontal", this_smoothToHorizontal + ", " + this_smoothToHorizontal.getScrollX(), null, 4, null);
    }

    public static final boolean isContainsTouchPoint(@NotNull View view, @NotNull MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int width = view.getWidth() + i;
        int i2 = iArr[1];
        return motionEvent.getRawX() >= ((float) i) && motionEvent.getRawX() <= ((float) width) && motionEvent.getRawY() >= ((float) i2) && motionEvent.getRawY() <= ((float) (view.getHeight() + i2));
    }
}
