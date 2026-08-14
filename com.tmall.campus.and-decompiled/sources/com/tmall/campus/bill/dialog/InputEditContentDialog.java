package com.tmall.campus.bill.dialog;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.tmall.campus.bill.R$id;
import com.tmall.campus.bill.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InputEditContentDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nR0\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0016\u0010 \u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010\u001e¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/bill/dialog/InputEditContentDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "", "initView", "()V", "", "getDialogLayoutId", "()I", "length", "updateCounter", "(I)V", "Lkotlin/Function1;", "", "onDismissListener", "Lkotlin/jvm/functions/Function1;", "getOnDismissListener", "()Lkotlin/jvm/functions/Function1;", "setOnDismissListener", "(Lkotlin/jvm/functions/Function1;)V", "initialContent", "Ljava/lang/String;", "getInitialContent", "()Ljava/lang/String;", "setInitialContent", "(Ljava/lang/String;)V", "Landroid/widget/EditText;", "etContent", "Landroid/widget/EditText;", "Landroid/widget/TextView;", "tvCancel", "Landroid/widget/TextView;", "tvConfirm", "tvCounter", "<init>", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class InputEditContentDialog extends BaseDialogFragment {
    public EditText etContent;

    @NotNull
    public String initialContent = "";

    @Nullable
    public Function1<? super String, Unit> onDismissListener;
    public TextView tvCancel;
    public TextView tvConfirm;
    public TextView tvCounter;

    @Nullable
    public final Function1<String, Unit> getOnDismissListener() {
        return this.onDismissListener;
    }

    public final void setOnDismissListener(@Nullable Function1<? super String, Unit> function1) {
        this.onDismissListener = function1;
    }

    public final void setInitialContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.initialContent = str;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        super.initView();
        View rootView = getRootView();
        View viewFindViewById = rootView.findViewById(R$id.et_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.etContent = (EditText) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R$id.tv_counter);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvCounter = (TextView) viewFindViewById2;
        TextView textView = null;
        if (this.initialContent.length() > 0) {
            EditText editText = this.etContent;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etContent");
                editText = null;
            }
            editText.setText(this.initialContent);
            EditText editText2 = this.etContent;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etContent");
                editText2 = null;
            }
            editText2.setSelection(this.initialContent.length());
        }
        updateCounter(this.initialContent.length());
        EditText editText3 = this.etContent;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etContent");
            editText3 = null;
        }
        editText3.addTextChangedListener(new TextWatcher() { // from class: com.tmall.campus.bill.dialog.InputEditContentDialog$initView$1$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                this.this$0.updateCounter(s != null ? s.length() : 0);
            }
        });
        View viewFindViewById3 = rootView.findViewById(R$id.tv_negative);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvCancel = (TextView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R$id.tv_positive);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvConfirm = (TextView) viewFindViewById4;
        TextView textView2 = this.tvCancel;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            textView2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView2, new Function0<Unit>() { // from class: com.tmall.campus.bill.dialog.InputEditContentDialog$initView$1$2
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
                this.this$0.dismiss();
            }
        });
        TextView textView3 = this.tvConfirm;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvConfirm");
        } else {
            textView = textView3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.bill.dialog.InputEditContentDialog$initView$1$3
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
                Function1<String, Unit> onDismissListener = this.this$0.getOnDismissListener();
                if (onDismissListener != null) {
                    EditText editText4 = this.this$0.etContent;
                    if (editText4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etContent");
                        editText4 = null;
                    }
                    onDismissListener.invoke(editText4.getText().toString());
                }
                this.this$0.dismiss();
            }
        });
    }

    public final void updateCounter(int length) {
        TextView textView = this.tvCounter;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCounter");
            textView = null;
        }
        textView.setText(length + "/50");
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_input_edit_content;
    }
}
