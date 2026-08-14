package com.tmall.campus.p1499ui.widget.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InputConfirmDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\tH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\rH\u0016J\u001a\u0010\u0012\u001a\u00020\u00002\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\fR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/InputConfirmDialog;", "Lcom/tmall/campus/ui/widget/dialog/ConfirmDialog;", "()V", "defaultValue", "", "etInput", "Landroid/widget/EditText;", "hint", RemoteMessageConst.INPUT_TYPE, "", "Ljava/lang/Integer;", "onInputConfirmListener", "Lkotlin/Function1;", "", "getDialogLayoutId", WeexContainerFragment.KEY_INIT_DATA, "initView", "onStart", "setOnInputConfirmListener", "listener", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nInputConfirmDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputConfirmDialog.kt\ncom/tmall/campus/ui/widget/dialog/InputConfirmDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1#2:103\n*E\n"})
public final class InputConfirmDialog extends ConfirmDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public String defaultValue;
    public EditText etInput;

    @Nullable
    public String hint;

    @Nullable
    public Integer inputType;

    @Nullable
    public Function1<? super String, Unit> onInputConfirmListener;

    /* JADX INFO: compiled from: InputConfirmDialog.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JQ\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/InputConfirmDialog$Companion;", "", "()V", "ARG_DEFAULT_VALUE", "", "ARG_HINT", "ARG_INPUT_TYPE", "newInstance", "Lcom/tmall/campus/ui/widget/dialog/InputConfirmDialog;", "title", "hint", "defaultValue", RemoteMessageConst.INPUT_TYPE, "", "positiveBtnText", "negativeBtnText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/ui/widget/dialog/InputConfirmDialog;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nInputConfirmDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputConfirmDialog.kt\ncom/tmall/campus/ui/widget/dialog/InputConfirmDialog$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1#2:103\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public static /* synthetic */ InputConfirmDialog newInstance$default(Companion companion, String str, String str2, String str3, Integer num, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                str3 = null;
            }
            if ((i & 8) != 0) {
                num = null;
            }
            if ((i & 16) != 0) {
                str4 = Resource.getString(R$string.confirm);
            }
            if ((i & 32) != 0) {
                str5 = Resource.getString(R$string.cancel);
            }
            return companion.newInstance(str, str2, str3, num, str4, str5);
        }

        @NotNull
        public final InputConfirmDialog newInstance(@Nullable String title, @Nullable String hint, @Nullable String defaultValue, @Nullable Integer inputType, @NotNull String positiveBtnText, @Nullable String negativeBtnText) {
            Intrinsics.checkNotNullParameter(positiveBtnText, "positiveBtnText");
            InputConfirmDialog inputConfirmDialog = new InputConfirmDialog();
            Bundle bundle = new Bundle();
            bundle.putString("title", title);
            bundle.putString("hint", hint);
            bundle.putString("default_value", defaultValue);
            if (inputType != null) {
                bundle.putInt("input_type", inputType.intValue());
            }
            bundle.putString("positive_text", positiveBtnText);
            bundle.putString("negative_text", negativeBtnText);
            inputConfirmDialog.setArguments(bundle);
            return inputConfirmDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(32);
    }

    @NotNull
    public final InputConfirmDialog setOnInputConfirmListener(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onInputConfirmListener = listener;
        return this;
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog, com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_input_confirm;
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog, com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
        super.initData();
        Bundle arguments = getArguments();
        Integer num = null;
        this.hint = arguments != null ? arguments.getString("hint") : null;
        Bundle arguments2 = getArguments();
        this.defaultValue = arguments2 != null ? arguments2.getString("default_value") : null;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            Integer numValueOf = Integer.valueOf(arguments3.getInt("input_type", -1));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        this.inputType = num;
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog, com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        View rootView = getRootView();
        View viewFindViewById = rootView.findViewById(R$id.tv_positive);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setTvPositive((TextView) viewFindViewById);
        View viewFindViewById2 = rootView.findViewById(R$id.tv_negative);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        setTvNegative((TextView) viewFindViewById2);
        setTvTitle((TextView) rootView.findViewById(R$id.tv_dialog_title));
        View viewFindViewById3 = rootView.findViewById(R$id.et_dialog_input);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.etInput = (EditText) viewFindViewById3;
        String title = getTitle();
        if (title == null || title.length() == 0) {
            TextView tvTitle = getTvTitle();
            if (tvTitle != null) {
                ViewExtensionsKt.gone(tvTitle);
            }
        } else {
            TextView tvTitle2 = getTvTitle();
            if (tvTitle2 != null) {
                tvTitle2.setText(getTitle());
            }
        }
        String str = this.hint;
        EditText editText = null;
        if (str != null) {
            EditText editText2 = this.etInput;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etInput");
                editText2 = null;
            }
            editText2.setHint(str);
        }
        Integer num = this.inputType;
        if (num != null) {
            int iIntValue = num.intValue();
            EditText editText3 = this.etInput;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etInput");
                editText3 = null;
            }
            editText3.setInputType(iIntValue);
        }
        String str2 = this.defaultValue;
        if (str2 != null) {
            EditText editText4 = this.etInput;
            if (editText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etInput");
                editText4 = null;
            }
            editText4.setText(str2);
            EditText editText5 = this.etInput;
            if (editText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etInput");
            } else {
                editText = editText5;
            }
            editText.setSelection(str2.length());
        }
        String positiveContent = getPositiveContent();
        if (positiveContent != null && positiveContent.length() > 0) {
            getTvPositive().setText(getPositiveContent());
        }
        String negativeContent = getNegativeContent();
        if (negativeContent != null && negativeContent.length() > 0) {
            getTvNegative().setText(getNegativeContent());
        } else {
            String negativeContent2 = getNegativeContent();
            if (negativeContent2 == null || negativeContent2.length() == 0) {
                ViewExtensionsKt.gone(getTvNegative());
            }
        }
        getTvPositive().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ui.widget.dialog.InputConfirmDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InputConfirmDialog.initView$lambda$6$lambda$4(this.f$0, view);
            }
        });
        getTvNegative().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ui.widget.dialog.InputConfirmDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InputConfirmDialog.initView$lambda$6$lambda$5(this.f$0, view);
            }
        });
    }

    public static final void initView$lambda$6$lambda$4(InputConfirmDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function1<? super String, Unit> function1 = this$0.onInputConfirmListener;
        if (function1 != null) {
            EditText editText = this$0.etInput;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etInput");
                editText = null;
            }
            function1.invoke(StringsKt__StringsKt.trim((CharSequence) editText.getText().toString()).toString());
        }
        this$0.dismiss();
    }

    public static final void initView$lambda$6$lambda$5(InputConfirmDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }
}
