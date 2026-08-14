package com.tmall.campus.bill.manual;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.bill.R$id;
import com.tmall.campus.bill.R$layout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NumericKeyboardView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u000f\u001a\u00020\u0010H\u0002R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/bill/manual/NumericKeyboardView;", "Landroid/widget/FrameLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "onKeyListener", "Lcom/tmall/campus/bill/manual/NumericKeyboardView$OnKeyListener;", "getOnKeyListener", "()Lcom/tmall/campus/bill/manual/NumericKeyboardView$OnKeyListener;", "setOnKeyListener", "(Lcom/tmall/campus/bill/manual/NumericKeyboardView$OnKeyListener;)V", "setupKeys", "", "OnKeyListener", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class NumericKeyboardView extends FrameLayout {

    @Nullable
    public OnKeyListener onKeyListener;

    /* JADX INFO: compiled from: NumericKeyboardView.kt */
    @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/bill/manual/NumericKeyboardView$OnKeyListener;", "", "onClearClick", "", "onConfirmClick", "onDeleteClick", "onDotClick", "onMinusClick", "onNumberClick", "number", "", "onPlusClick", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnKeyListener {
        void onClearClick();

        void onConfirmClick();

        void onDeleteClick();

        void onDotClick();

        void onMinusClick();

        void onNumberClick(@NotNull String number);

        void onPlusClick();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NumericKeyboardView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NumericKeyboardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ NumericKeyboardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NumericKeyboardView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.view_numeric_keyboard, (ViewGroup) this, true);
        setupKeys();
    }

    @Nullable
    public final OnKeyListener getOnKeyListener() {
        return this.onKeyListener;
    }

    public final void setOnKeyListener(@Nullable OnKeyListener onKeyListener) {
        this.onKeyListener = onKeyListener;
    }

    public final void setupKeys() {
        int[] iArr = {R$id.key_1, R$id.key_2, R$id.key_3, R$id.key_4, R$id.key_5, R$id.key_6, R$id.key_7, R$id.key_8, R$id.key_9, R$id.key_0};
        final String[] strArr = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "0"};
        for (final int i = 0; i < 10; i++) {
            ((TextView) findViewById(iArr[i])).setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.bill.manual.NumericKeyboardView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NumericKeyboardView.setupKeys$lambda$0(this.f$0, strArr, i, view);
                }
            });
        }
        ((TextView) findViewById(R$id.key_ac)).setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.bill.manual.NumericKeyboardView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NumericKeyboardView.setupKeys$lambda$1(this.f$0, view);
            }
        });
        ((TextView) findViewById(R$id.key_dot)).setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.bill.manual.NumericKeyboardView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NumericKeyboardView.setupKeys$lambda$2(this.f$0, view);
            }
        });
        ((ImageView) findViewById(R$id.key_delete)).setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.bill.manual.NumericKeyboardView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NumericKeyboardView.setupKeys$lambda$3(this.f$0, view);
            }
        });
        ((TextView) findViewById(R$id.key_plus)).setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.bill.manual.NumericKeyboardView$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NumericKeyboardView.setupKeys$lambda$4(this.f$0, view);
            }
        });
        ((TextView) findViewById(R$id.key_minus)).setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.bill.manual.NumericKeyboardView$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NumericKeyboardView.setupKeys$lambda$5(this.f$0, view);
            }
        });
        ((TextView) findViewById(R$id.key_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.bill.manual.NumericKeyboardView$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NumericKeyboardView.setupKeys$lambda$6(this.f$0, view);
            }
        });
    }

    public static final void setupKeys$lambda$0(NumericKeyboardView this$0, String[] numberValues, int i, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(numberValues, "$numberValues");
        OnKeyListener onKeyListener = this$0.onKeyListener;
        if (onKeyListener != null) {
            onKeyListener.onNumberClick(numberValues[i]);
        }
    }

    public static final void setupKeys$lambda$1(NumericKeyboardView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnKeyListener onKeyListener = this$0.onKeyListener;
        if (onKeyListener != null) {
            onKeyListener.onClearClick();
        }
    }

    public static final void setupKeys$lambda$2(NumericKeyboardView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnKeyListener onKeyListener = this$0.onKeyListener;
        if (onKeyListener != null) {
            onKeyListener.onDotClick();
        }
    }

    public static final void setupKeys$lambda$3(NumericKeyboardView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnKeyListener onKeyListener = this$0.onKeyListener;
        if (onKeyListener != null) {
            onKeyListener.onDeleteClick();
        }
    }

    public static final void setupKeys$lambda$4(NumericKeyboardView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnKeyListener onKeyListener = this$0.onKeyListener;
        if (onKeyListener != null) {
            onKeyListener.onPlusClick();
        }
    }

    public static final void setupKeys$lambda$5(NumericKeyboardView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnKeyListener onKeyListener = this$0.onKeyListener;
        if (onKeyListener != null) {
            onKeyListener.onMinusClick();
        }
    }

    public static final void setupKeys$lambda$6(NumericKeyboardView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnKeyListener onKeyListener = this$0.onKeyListener;
        if (onKeyListener != null) {
            onKeyListener.onConfirmClick();
        }
    }
}
