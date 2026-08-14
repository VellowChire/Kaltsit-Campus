package com.tmall.campus.p1499ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FlowerCountView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/FlowerCountView;", "Landroid/widget/FrameLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", TypedValues.CycleType.S_WAVE_PERIOD, "", "tv", "Landroid/widget/TextView;", "tvNew", "initView", "", "updateText", "newNumber", "", "anim", "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class FlowerCountView extends FrameLayout {
    public final long period;
    public TextView tv;
    public TextView tvNew;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlowerCountView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlowerCountView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowerCountView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.period = 500L;
        initView(context);
    }

    public final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_flower_count, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.f71522tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tv = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_new);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvNew = (TextView) viewFindViewById2;
    }

    public final void updateText(@Nullable final String newNumber, boolean anim) {
        TextView textView = this.tv;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv");
            textView = null;
        }
        if (Intrinsics.areEqual(textView.getText(), newNumber)) {
            return;
        }
        if (!anim) {
            TextView textView3 = this.tv;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tv");
            } else {
                textView2 = textView3;
            }
            textView2.setText(newNumber);
            return;
        }
        TextView textView4 = this.tvNew;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNew");
            textView4 = null;
        }
        textView4.setText(newNumber);
        TextView textView5 = this.tvNew;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNew");
            textView5 = null;
        }
        TextView textView6 = this.tvNew;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNew");
            textView6 = null;
        }
        textView5.setTranslationY(textView6.getHeight());
        TextView textView7 = this.tvNew;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNew");
            textView7 = null;
        }
        ViewExtensionsKt.visible(textView7);
        TextView textView8 = this.tv;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv");
            textView8 = null;
        }
        float[] fArr = new float[2];
        fArr[0] = 0.0f;
        TextView textView9 = this.tv;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv");
            textView9 = null;
        }
        fArr[1] = -textView9.getHeight();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView8, "translationY", fArr);
        objectAnimatorOfFloat.setDuration(this.period);
        objectAnimatorOfFloat.start();
        TextView textView10 = this.tvNew;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNew");
            textView10 = null;
        }
        float[] fArr2 = new float[2];
        TextView textView11 = this.tvNew;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNew");
        } else {
            textView2 = textView11;
        }
        fArr2[0] = textView2.getHeight();
        fArr2[1] = 0.0f;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView10, "translationY", fArr2);
        objectAnimatorOfFloat2.setDuration(this.period);
        objectAnimatorOfFloat2.start();
        objectAnimatorOfFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.tmall.campus.ui.widget.FlowerCountView$updateText$2$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                TextView textView12 = this.this$0.tv;
                TextView textView13 = null;
                if (textView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tv");
                    textView12 = null;
                }
                textView12.setText(newNumber);
                TextView textView14 = this.this$0.tv;
                if (textView14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tv");
                    textView14 = null;
                }
                textView14.setTranslationY(0.0f);
                TextView textView15 = this.this$0.tvNew;
                if (textView15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvNew");
                } else {
                    textView13 = textView15;
                }
                ViewExtensionsKt.gone(textView13);
            }
        });
    }
}
