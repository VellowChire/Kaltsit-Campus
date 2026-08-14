package com.tmall.campus.members.orderstatus;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.os.BundleKt;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.bykv.p828vk.component.ttvideo.player.MediaFormat;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.members.R$id;
import com.tmall.campus.members.R$layout;
import com.tmall.campus.members.R$string;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.widget.PasswordEditText;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PasswordDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0003\"#$B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J\u0012\u0010\u0018\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u000e\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\b\u0010\u001e\u001a\u00020\u0013H\u0016J\u0016\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006%"}, m86443d2 = {"Lcom/tmall/campus/members/orderstatus/PasswordDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "Landroid/view/View$OnClickListener;", "()V", "closeBtn", "Landroid/widget/ImageView;", "onCloseListener", "Lcom/tmall/campus/members/orderstatus/PasswordDialog$OnCloseListener;", "onCompleteListener", "Lcom/tmall/campus/members/orderstatus/PasswordDialog$OnCompleteListener;", "passwordEd", "Lcom/tmall/campus/ui/widget/PasswordEditText;", MediaFormat.KEY_SUBTITLE, "", "subtitleTv", "Landroid/widget/TextView;", "title", "titleTv", "clearPwd", "", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "initView", AtomString.ATOM_EXT_onClick, "v", "Landroid/view/View;", "setOnCloseListener", "setOnCompleteListener", C3793d.f5684o, "startWork", "updateSubtitle", "text", "textColor", "Companion", "OnCloseListener", "OnCompleteListener", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PasswordDialog extends BaseDialogFragment implements View.OnClickListener {
    public ImageView closeBtn;

    @Nullable
    public OnCloseListener onCloseListener;

    @Nullable
    public OnCompleteListener onCompleteListener;
    public PasswordEditText passwordEd;

    @Nullable
    public String subtitle;
    public TextView subtitleTv;

    @Nullable
    public String title;
    public TextView titleTv;

    /* JADX INFO: compiled from: PasswordDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m86443d2 = {"Lcom/tmall/campus/members/orderstatus/PasswordDialog$OnCloseListener;", "", "onClose", "", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnCloseListener {
        void onClose();
    }

    /* JADX INFO: compiled from: PasswordDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/members/orderstatus/PasswordDialog$OnCompleteListener;", "", "onComplete", "", "pwd", "", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnCompleteListener {
        void onComplete(@NotNull String pwd);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_password;
    }

    public final void setTitle(@NotNull String title, @Nullable String subtitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        setArguments(BundleKt.bundleOf(TuplesKt.m86450to("title", title), TuplesKt.m86450to(MediaFormat.KEY_SUBTITLE, subtitle)));
    }

    public final void setOnCompleteListener(@NotNull OnCompleteListener onCompleteListener) {
        Intrinsics.checkNotNullParameter(onCompleteListener, "onCompleteListener");
        this.onCompleteListener = onCompleteListener;
    }

    public final void setOnCloseListener(@NotNull OnCloseListener onCloseListener) {
        Intrinsics.checkNotNullParameter(onCloseListener, "onCloseListener");
        this.onCloseListener = onCloseListener;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
        Bundle arguments = getArguments();
        this.title = arguments != null ? arguments.getString("title") : null;
        Bundle arguments2 = getArguments();
        this.subtitle = arguments2 != null ? arguments2.getString(MediaFormat.KEY_SUBTITLE) : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(5);
        }
        View viewFindViewById = getRootView().findViewById(R$id.close_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.closeBtn = imageView;
        PasswordEditText passwordEditText = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
            imageView = null;
        }
        imageView.setOnClickListener(this);
        View viewFindViewById2 = getRootView().findViewById(R$id.title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.titleTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = getRootView().findViewById(R$id.subtitle_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.subtitleTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = getRootView().findViewById(R$id.password_edit);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        PasswordEditText passwordEditText2 = (PasswordEditText) viewFindViewById4;
        this.passwordEd = passwordEditText2;
        if (passwordEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passwordEd");
            passwordEditText2 = null;
        }
        passwordEditText2.setOnTextChangeListener(new PasswordEditText.OnTextChangeListener() { // from class: com.tmall.campus.members.orderstatus.PasswordDialog$$ExternalSyntheticLambda0
            @Override // com.tmall.campus.ui.widget.PasswordEditText.OnTextChangeListener
            public final void onTextChange(String str, boolean z) {
                PasswordDialog.initView$lambda$0(this.f$0, str, z);
            }
        });
        PasswordEditText passwordEditText3 = this.passwordEd;
        if (passwordEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passwordEd");
            passwordEditText3 = null;
        }
        passwordEditText3.setFocusable(true);
        PasswordEditText passwordEditText4 = this.passwordEd;
        if (passwordEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passwordEd");
            passwordEditText4 = null;
        }
        passwordEditText4.setFocusableInTouchMode(true);
        PasswordEditText passwordEditText5 = this.passwordEd;
        if (passwordEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passwordEd");
            passwordEditText5 = null;
        }
        passwordEditText5.requestFocus();
        Context context = getContext();
        Object systemService = context != null ? context.getSystemService("input_method") : null;
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            PasswordEditText passwordEditText6 = this.passwordEd;
            if (passwordEditText6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("passwordEd");
            } else {
                passwordEditText = passwordEditText6;
            }
            inputMethodManager.showSoftInput(passwordEditText, 0);
        }
    }

    public static final void initView$lambda$0(PasswordDialog this$0, String str, boolean z) {
        OnCompleteListener onCompleteListener;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!z || (onCompleteListener = this$0.onCompleteListener) == null) {
            return;
        }
        Intrinsics.checkNotNull(str);
        onCompleteListener.onComplete(str);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void startWork() {
        TextView textView = this.titleTv;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTv");
            textView = null;
        }
        textView.setText(getString(R$string.amount_display, this.title));
        TextView textView3 = this.subtitleTv;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleTv");
        } else {
            textView2 = textView3;
        }
        textView2.setText(this.subtitle);
    }

    public final void updateSubtitle(@NotNull String text, @NotNull String textColor) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        TextView textView = this.subtitleTv;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleTv");
            textView = null;
        }
        textView.setText(text);
        TextView textView3 = this.subtitleTv;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleTv");
        } else {
            textView2 = textView3;
        }
        textView2.setTextColor(Color.parseColor(textColor));
    }

    public final void clearPwd() {
        PasswordEditText passwordEditText = this.passwordEd;
        if (passwordEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passwordEd");
            passwordEditText = null;
        }
        passwordEditText.setText("");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        ImageView imageView = this.closeBtn;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
            imageView = null;
        }
        if (Intrinsics.areEqual(v, imageView)) {
            dismiss();
            OnCloseListener onCloseListener = this.onCloseListener;
            if (onCloseListener != null) {
                onCloseListener.onClose();
            }
        }
    }
}
