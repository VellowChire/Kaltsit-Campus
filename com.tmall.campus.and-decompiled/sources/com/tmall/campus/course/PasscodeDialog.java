package com.tmall.campus.course;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PasscodeDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b:\u0010\u0007J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0011\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0007J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\u00020\u00178\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR$\u0010!\u001a\u0004\u0018\u00010\u00178\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR$\u0010%\u001a\u0004\u0018\u00010$8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00100\u001a\u0004\u0018\u00010\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R$\u00103\u001a\u0004\u0018\u00010\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b3\u0010+\u001a\u0004\b4\u0010-\"\u0004\b5\u0010/R2\u00108\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u0005\u0018\u000106j\u0004\u0018\u0001`78\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006<"}, m86443d2 = {"Lcom/tmall/campus/course/PasscodeDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "", "getDialogLayoutId", "()I", "", WeexContainerFragment.KEY_INIT_DATA, "()V", "initView", "", "isAgree", "onAction", "(Z)V", "", "title", "positiveBtnText", "negativeBtnText", "updateView", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "startWork", "Landroid/graphics/drawable/Drawable;", "getDialogBackground", "()Landroid/graphics/drawable/Drawable;", "Landroid/widget/TextView;", "tvPositive", "Landroid/widget/TextView;", "getTvPositive", "()Landroid/widget/TextView;", "setTvPositive", "(Landroid/widget/TextView;)V", "tvNegative", "getTvNegative", "setTvNegative", "tvTitle", "getTvTitle", "setTvTitle", "Landroid/widget/EditText;", "etPasscode", "Landroid/widget/EditText;", "getEtPasscode", "()Landroid/widget/EditText;", "setEtPasscode", "(Landroid/widget/EditText;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", C3793d.f5684o, "(Ljava/lang/String;)V", "negativeContent", "getNegativeContent", "setNegativeContent", "positiveContent", "getPositiveContent", "setPositiveContent", "Lkotlin/Function2;", "Lcom/tmall/campus/course/OnDismissListener;", "onDismissListener", "Lkotlin/jvm/functions/Function2;", "<init>", "Companion", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPasscodeDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasscodeDialog.kt\ncom/tmall/campus/course/PasscodeDialog\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n*L\n1#1,120:1\n27#2:121\n*S KotlinDebug\n*F\n+ 1 PasscodeDialog.kt\ncom/tmall/campus/course/PasscodeDialog\n*L\n117#1:121\n*E\n"})
public class PasscodeDialog extends BaseDialogFragment {

    @Nullable
    public EditText etPasscode;

    @Nullable
    public String negativeContent;

    @Nullable
    public Function2<? super Boolean, ? super String, Unit> onDismissListener;

    @Nullable
    public String positiveContent;

    @Nullable
    public String title;
    public TextView tvNegative;
    public TextView tvPositive;

    @Nullable
    public TextView tvTitle;

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void startWork() {
    }

    @NotNull
    public final TextView getTvPositive() {
        TextView textView = this.tvPositive;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvPositive");
        return null;
    }

    public final void setTvPositive(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvPositive = textView;
    }

    @NotNull
    public final TextView getTvNegative() {
        TextView textView = this.tvNegative;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvNegative");
        return null;
    }

    public final void setTvNegative(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvNegative = textView;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_passcode;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
        Bundle arguments = getArguments();
        this.title = arguments != null ? arguments.getString("title") : null;
        Bundle arguments2 = getArguments();
        this.positiveContent = arguments2 != null ? arguments2.getString("positive_text") : null;
        Bundle arguments3 = getArguments();
        this.negativeContent = arguments3 != null ? arguments3.getString("negative_text") : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        View rootView = getRootView();
        View viewFindViewById = rootView.findViewById(R$id.tv_positive);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setTvPositive((TextView) viewFindViewById);
        View viewFindViewById2 = rootView.findViewById(R$id.tv_negative);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        setTvNegative((TextView) viewFindViewById2);
        this.tvTitle = (TextView) rootView.findViewById(R$id.tv_dialog_title);
        this.etPasscode = (EditText) rootView.findViewById(R$id.et_dialog_content);
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setText(this.title);
        }
        updateView(this.title, this.positiveContent, this.negativeContent);
        getTvPositive().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.PasscodeDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PasscodeDialog.initView$lambda$2$lambda$0(this.f$0, view);
            }
        });
        getTvNegative().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.PasscodeDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PasscodeDialog.initView$lambda$2$lambda$1(this.f$0, view);
            }
        });
    }

    public static final void initView$lambda$2$lambda$0(PasscodeDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onAction(true);
    }

    public static final void initView$lambda$2$lambda$1(PasscodeDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onAction(false);
    }

    public void onAction(boolean isAgree) {
        Editable text;
        EditText editText = this.etPasscode;
        String string = (editText == null || (text = editText.getText()) == null) ? null : text.toString();
        Function2<? super Boolean, ? super String, Unit> function2 = this.onDismissListener;
        if (function2 != null) {
            function2.mo86887invoke(Boolean.valueOf(isAgree), string);
        }
        dismiss();
    }

    public void updateView(@Nullable String title, @Nullable String positiveBtnText, @Nullable String negativeBtnText) {
        if (title == null || title.length() == 0) {
            TextView textView = this.tvTitle;
            if (textView != null) {
                ViewExtensionsKt.gone(textView);
            }
        } else {
            TextView textView2 = this.tvTitle;
            if (textView2 != null) {
                ViewExtensionsKt.visible(textView2);
            }
            TextView textView3 = this.tvTitle;
            if (textView3 != null) {
                textView3.setTextColor(-16777216);
            }
            TextView textView4 = this.tvTitle;
            if (textView4 != null) {
                textView4.setText(title);
            }
        }
        EditText editText = this.etPasscode;
        if (editText != null) {
            ViewExtensionsKt.visible(editText);
        }
        if (positiveBtnText != null && positiveBtnText.length() > 0) {
            getTvPositive().setText(positiveBtnText);
        } else {
            ViewExtensionsKt.gone(getTvPositive());
        }
        if (negativeBtnText != null && negativeBtnText.length() > 0) {
            getTvNegative().setText(negativeBtnText);
        } else {
            ViewExtensionsKt.gone(getTvNegative());
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    @NotNull
    public Drawable getDialogBackground() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
        return new ColorDrawable(Resource.INSTANCE.getColor(com.tmall.campus.p1499ui.R$color.translate_black_70));
    }
}
