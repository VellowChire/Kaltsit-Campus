package com.tmall.campus.p1499ui.widget.dialog;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.AppInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AlipayDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J0\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0014¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/AlipayDialog;", "Lcom/tmall/campus/ui/widget/dialog/ConfirmDialog;", "()V", WeexContainerFragment.KEY_INIT_DATA, "", "initView", "updateView", "title", "", "content", "positiveBtnText", "negativeBtnText", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AlipayDialog extends ConfirmDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: AlipayDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/AlipayDialog$Companion;", "", "()V", "ARG_CONTENT", "", "ARG_NEGATIVE", "ARG_POSITIVE", "ARG_TITLE", "newInstance", "Lcom/tmall/campus/ui/widget/dialog/AlipayDialog;", "title", "content", "positiveBtnText", "negativeBtnText", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final AlipayDialog newInstance(@Nullable String title, @Nullable String content, @Nullable String positiveBtnText, @Nullable String negativeBtnText) {
            AlipayDialog alipayDialog = new AlipayDialog();
            Bundle bundle = new Bundle();
            bundle.putString("title", title);
            bundle.putString("content", content);
            bundle.putString("positive_text", positiveBtnText);
            bundle.putString("negative_text", negativeBtnText);
            alipayDialog.setArguments(bundle);
            return alipayDialog;
        }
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

    @Override // com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog
    public void updateView(@Nullable String title, @Nullable String content, @Nullable String positiveBtnText, @Nullable String negativeBtnText) {
        if (title == null || title.length() == 0) {
            TextView tvTitle = getTvTitle();
            if (tvTitle != null) {
                ViewExtensionsKt.gone(tvTitle);
            }
        } else {
            TextView tvTitle2 = getTvTitle();
            if (tvTitle2 != null) {
                ViewExtensionsKt.visible(tvTitle2);
            }
            TextView tvTitle3 = getTvTitle();
            if (tvTitle3 != null) {
                tvTitle3.setTextColor(-16777216);
            }
            TextView tvTitle4 = getTvTitle();
            if (tvTitle4 != null) {
                tvTitle4.setText(title);
            }
        }
        if (content == null || content.length() == 0) {
            TextView tvContent = getTvContent();
            if (tvContent != null) {
                ViewExtensionsKt.gone(tvContent);
            }
        } else {
            TextView tvContent2 = getTvContent();
            if (tvContent2 != null) {
                ViewExtensionsKt.visible(tvContent2);
            }
            TextView tvContent3 = getTvContent();
            if (tvContent3 != null) {
                tvContent3.setText(content);
            }
        }
        if (positiveBtnText == null || positiveBtnText.length() == 0) {
            ViewExtensionsKt.gone(getTvPositive());
        } else {
            ViewExtensionsKt.visible(getTvPositive());
            getTvPositive().setText(positiveBtnText);
        }
        if (negativeBtnText == null || negativeBtnText.length() == 0) {
            ViewExtensionsKt.gone(getTvNegative());
        } else {
            ViewExtensionsKt.visible(getTvNegative());
            getTvNegative().setText(negativeBtnText);
        }
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog, com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        super.initView();
        String content = getContent();
        List listSplit$default = content != null ? StringsKt__StringsKt.split$default((CharSequence) content, new String[]{"\n"}, false, 0, 6, (Object) null) : null;
        if (listSplit$default != null && !listSplit$default.isEmpty()) {
            String content2 = getContent();
            List listSplit$default2 = content2 != null ? StringsKt__StringsKt.split$default((CharSequence) content2, new String[]{"\n"}, false, 0, 6, (Object) null) : null;
            Intrinsics.checkNotNull(listSplit$default2);
            String str = (String) listSplit$default2.get(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) getContent());
            spannableStringBuilder.setSpan(new ForegroundColorSpan(Resource.INSTANCE.getColor(R$color.cb_order_corner)), str.length(), str.length() + 20, 33);
            TextView tvContent = getTvContent();
            if (tvContent != null) {
                tvContent.setText(spannableStringBuilder);
            }
        }
        TextView tvContent2 = getTvContent();
        if (tvContent2 != null) {
            tvContent2.setTextColor(AppInfo.getAppContext().getResources().getColor(R$color.color_191919, null));
        }
        TextView tvContent3 = getTvContent();
        if (tvContent3 == null) {
            return;
        }
        tvContent3.setGravity(17);
    }
}
