package com.tmall.campus.p1499ui.widget.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Window;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NormalConfirmDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\f\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0004R\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/NormalConfirmDialog;", "Lcom/tmall/campus/ui/widget/dialog/ConfirmDialog;", "()V", "contentColor", "", "Ljava/lang/Integer;", "gravity", "getDialogBackground", "Landroid/graphics/drawable/Drawable;", WeexContainerFragment.KEY_INIT_DATA, "", "initView", "setContentColor", "resId", "setContentGravity", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nNormalConfirmDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalConfirmDialog.kt\ncom/tmall/campus/ui/widget/dialog/NormalConfirmDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
public class NormalConfirmDialog extends ConfirmDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public Integer contentColor;

    @Nullable
    public Integer gravity;

    /* JADX INFO: compiled from: NormalConfirmDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J4\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/NormalConfirmDialog$Companion;", "", "()V", "ARG_CONTENT", "", "ARG_NEGATIVE", "ARG_POSITIVE", "ARG_TITLE", "newInstance", "Lcom/tmall/campus/ui/widget/dialog/NormalConfirmDialog;", "title", "content", "positiveBtnText", "negativeBtnText", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public static /* synthetic */ NormalConfirmDialog newInstance$default(Companion companion, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                str3 = Resource.getString(R$string.dialog_confirm);
            }
            if ((i & 8) != 0) {
                str4 = Resource.getString(R$string.dialog_cancel);
            }
            return companion.newInstance(str, str2, str3, str4);
        }

        @NotNull
        public final NormalConfirmDialog newInstance(@Nullable String title, @Nullable String content, @NotNull String positiveBtnText, @Nullable String negativeBtnText) {
            Intrinsics.checkNotNullParameter(positiveBtnText, "positiveBtnText");
            NormalConfirmDialog normalConfirmDialog = new NormalConfirmDialog();
            Bundle bundle = new Bundle();
            bundle.putString("title", title);
            bundle.putString("content", content);
            bundle.putString("positive_text", positiveBtnText);
            bundle.putString("negative_text", negativeBtnText);
            normalConfirmDialog.setArguments(bundle);
            return normalConfirmDialog;
        }
    }

    public final void setContentGravity(int gravity) {
        this.gravity = Integer.valueOf(gravity);
        TextView tvContent = getTvContent();
        if (tvContent == null) {
            return;
        }
        tvContent.setGravity(gravity);
    }

    public final void setContentColor(@ColorRes int resId) {
        this.contentColor = Integer.valueOf(resId);
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog, com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
        super.initData();
        Bundle arguments = getArguments();
        setTitle(arguments != null ? arguments.getString("title") : null);
        Bundle arguments2 = getArguments();
        setContent(arguments2 != null ? arguments2.getString("content") : null);
        Bundle arguments3 = getArguments();
        setNegativeContent(arguments3 != null ? arguments3.getString("negative_text") : null);
        Bundle arguments4 = getArguments();
        setPositiveContent(arguments4 != null ? arguments4.getString("positive_text") : null);
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog, com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        super.initView();
        TextView tvTitle = getTvTitle();
        if (tvTitle != null) {
            tvTitle.setTextSize(16.0f);
        }
        Integer num = this.contentColor;
        int iIntValue = num != null ? num.intValue() : R$color.color_999999;
        TextView tvContent = getTvContent();
        if (tvContent != null) {
            tvContent.setTextColor(Resource.INSTANCE.getColor(iIntValue));
        }
        Integer num2 = this.gravity;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            TextView tvContent2 = getTvContent();
            if (tvContent2 != null) {
                tvContent2.setGravity(iIntValue2);
            }
        }
        String negativeContent = getNegativeContent();
        if (negativeContent == null || negativeContent.length() == 0) {
            ViewExtensionsKt.gone(getTvNegative());
        }
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog, com.tmall.campus.p1499ui.base.BaseDialogFragment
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
