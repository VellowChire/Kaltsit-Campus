package com.tmall.campus.p1499ui.widget.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ConfirmDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \b\u0016\u0018\u0000 <2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b;\u0010\rJ%\u0010\u0007\u001a\u00020\u00002\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0017\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\rJ\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010$\u001a\u00020\u001d8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R$\u0010'\u001a\u0004\u0018\u00010\u001d8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R$\u0010*\u001a\u0004\u0018\u00010\u001d8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!\"\u0004\b,\u0010#R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010-\u001a\u0004\b2\u0010/\"\u0004\b3\u00101R$\u00104\u001a\u0004\u0018\u00010\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b4\u0010-\u001a\u0004\b5\u0010/\"\u0004\b6\u00101R$\u00107\u001a\u0004\u0018\u00010\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b7\u0010-\u001a\u0004\b8\u0010/\"\u0004\b9\u00101R*\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002j\u0004\u0018\u0001`\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010:¨\u0006="}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/ConfirmDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "Lkotlin/Function1;", "", "", "Lcom/tmall/campus/ui/widget/dialog/OnDismissListener;", "onDismissListener", "setOnDismissListener", "(Lkotlin/jvm/functions/Function1;)Lcom/tmall/campus/ui/widget/dialog/ConfirmDialog;", "", "getDialogLayoutId", "()I", WeexContainerFragment.KEY_INIT_DATA, "()V", "initView", "isAgree", "onAction", "(Z)V", "", "title", "content", "positiveBtnText", "negativeBtnText", "updateView", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "startWork", "Landroid/graphics/drawable/Drawable;", "getDialogBackground", "()Landroid/graphics/drawable/Drawable;", "Landroid/widget/TextView;", "tvPositive", "Landroid/widget/TextView;", "getTvPositive", "()Landroid/widget/TextView;", "setTvPositive", "(Landroid/widget/TextView;)V", "tvNegative", "getTvNegative", "setTvNegative", "tvTitle", "getTvTitle", "setTvTitle", "tvContent", "getTvContent", "setTvContent", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", C3793d.f5684o, "(Ljava/lang/String;)V", "getContent", "setContent", "negativeContent", "getNegativeContent", "setNegativeContent", "positiveContent", "getPositiveContent", "setPositiveContent", "Lkotlin/jvm/functions/Function1;", "<init>", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public class ConfirmDialog extends BaseDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public String content;

    @Nullable
    public String negativeContent;

    @Nullable
    public Function1<? super Boolean, Unit> onDismissListener;

    @Nullable
    public String positiveContent;

    @Nullable
    public String title;

    @Nullable
    public TextView tvContent;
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

    @Nullable
    public final TextView getTvTitle() {
        return this.tvTitle;
    }

    public final void setTvTitle(@Nullable TextView textView) {
        this.tvTitle = textView;
    }

    @Nullable
    public final TextView getTvContent() {
        return this.tvContent;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    public final void setContent(@Nullable String str) {
        this.content = str;
    }

    @Nullable
    public final String getNegativeContent() {
        return this.negativeContent;
    }

    public final void setNegativeContent(@Nullable String str) {
        this.negativeContent = str;
    }

    @Nullable
    public final String getPositiveContent() {
        return this.positiveContent;
    }

    public final void setPositiveContent(@Nullable String str) {
        this.positiveContent = str;
    }

    @NotNull
    public final ConfirmDialog setOnDismissListener(@NotNull Function1<? super Boolean, Unit> onDismissListener) {
        Intrinsics.checkNotNullParameter(onDismissListener, "onDismissListener");
        this.onDismissListener = onDismissListener;
        return this;
    }

    /* JADX INFO: compiled from: ConfirmDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/ConfirmDialog$Companion;", "", "()V", "ARG_CONTENT", "", "ARG_NEGATIVE", "ARG_POSITIVE", "ARG_TITLE", AtomString.ATOM_EXT_create, "Lcom/tmall/campus/ui/widget/dialog/ConfirmDialog;", "title", "content", "positiveBtnText", "negativeBtnText", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public static /* synthetic */ ConfirmDialog create$default(Companion companion, String str, String str2, String str3, String str4, int i, Object obj) {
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
                str4 = null;
            }
            return companion.create(str, str2, str3, str4);
        }

        @NotNull
        public final ConfirmDialog create(@Nullable String title, @Nullable String content, @Nullable String positiveBtnText, @Nullable String negativeBtnText) {
            ConfirmDialog confirmDialog = new ConfirmDialog();
            Bundle bundle = new Bundle();
            bundle.putString("title", title);
            bundle.putString("content", content);
            bundle.putString("positive_text", positiveBtnText);
            bundle.putString("negative_text", negativeBtnText);
            confirmDialog.setArguments(bundle);
            return confirmDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_base_confirm;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
        Bundle arguments = getArguments();
        this.title = arguments != null ? arguments.getString("title") : null;
        Bundle arguments2 = getArguments();
        this.content = arguments2 != null ? arguments2.getString("content") : null;
        Bundle arguments3 = getArguments();
        this.positiveContent = arguments3 != null ? arguments3.getString("positive_text") : null;
        Bundle arguments4 = getArguments();
        this.negativeContent = arguments4 != null ? arguments4.getString("negative_text") : null;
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
        this.tvContent = (TextView) rootView.findViewById(R$id.tv_dialog_content);
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setText(this.title);
        }
        updateView(this.title, this.content, this.positiveContent, this.negativeContent);
        getTvPositive().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ui.widget.dialog.ConfirmDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConfirmDialog.initView$lambda$2$lambda$0(this.f$0, view);
            }
        });
        getTvNegative().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ui.widget.dialog.ConfirmDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConfirmDialog.initView$lambda$2$lambda$1(this.f$0, view);
            }
        });
    }

    public static final void initView$lambda$2$lambda$0(ConfirmDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onAction(true);
    }

    public static final void initView$lambda$2$lambda$1(ConfirmDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onAction(false);
    }

    public void onAction(boolean isAgree) {
        Function1<? super Boolean, Unit> function1 = this.onDismissListener;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(isAgree));
        }
        dismiss();
    }

    public void updateView(@Nullable String title, @Nullable String content, @Nullable String positiveBtnText, @Nullable String negativeBtnText) {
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
        if (content == null || content.length() == 0) {
            TextView textView5 = this.tvContent;
            if (textView5 != null) {
                ViewExtensionsKt.gone(textView5);
            }
        } else {
            TextView textView6 = this.tvContent;
            if (textView6 != null) {
                ViewExtensionsKt.visible(textView6);
            }
            TextView textView7 = this.tvContent;
            if (textView7 != null) {
                textView7.setText(content);
            }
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
        return new ColorDrawable(Resource.INSTANCE.getColor(R$color.translate_black_70));
    }
}
