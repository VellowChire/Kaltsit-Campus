package com.tmall.campus.profile.p1496ui;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InputOnlinePswdDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R(\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/InputOnlinePswdDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "()V", "etPassword", "Landroid/widget/EditText;", "onDismissListener", "Lkotlin/Function1;", "", "", "getOnDismissListener", "()Lkotlin/jvm/functions/Function1;", "setOnDismissListener", "(Lkotlin/jvm/functions/Function1;)V", "tvCancel", "Landroid/widget/TextView;", "tvConfirm", "getDialogLayoutId", "", "initView", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class InputOnlinePswdDialog extends BaseDialogFragment {
    public EditText etPassword;

    @Nullable
    public Function1<? super String, Unit> onDismissListener;
    public TextView tvCancel;
    public TextView tvConfirm;

    @Nullable
    public final Function1<String, Unit> getOnDismissListener() {
        return this.onDismissListener;
    }

    public final void setOnDismissListener(@Nullable Function1<? super String, Unit> function1) {
        this.onDismissListener = function1;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        super.initView();
        View rootView = getRootView();
        View viewFindViewById = rootView.findViewById(R$id.et_pswd);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.etPassword = (EditText) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R$id.tv_negative);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvCancel = (TextView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R$id.tv_positive);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvConfirm = (TextView) viewFindViewById3;
        TextView textView = this.tvCancel;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.InputOnlinePswdDialog$initView$1$1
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
                    onDismissListener.invoke("");
                }
                this.this$0.dismiss();
            }
        });
        TextView textView3 = this.tvConfirm;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvConfirm");
        } else {
            textView2 = textView3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView2, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.InputOnlinePswdDialog$initView$1$2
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
                    EditText editText = this.this$0.etPassword;
                    if (editText == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etPassword");
                        editText = null;
                    }
                    onDismissListener.invoke(editText.getText().toString());
                }
                this.this$0.dismiss();
            }
        });
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_input_online_pswd;
    }
}
