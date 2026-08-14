package com.tmall.campus.update.p1500ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.update.R$id;
import com.tmall.campus.update.R$layout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UpdateUIConfirmDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/update/ui/UpdateUIConfirmDialog;", "Lcom/tmall/campus/ui/widget/dialog/NormalConfirmDialog;", "", WeexContainerFragment.KEY_INIT_DATA, "()V", "initView", "", "getDialogLayoutId", "()I", "Lkotlin/Function0;", "confirmListener", "Lkotlin/jvm/functions/Function0;", "getConfirmListener", "()Lkotlin/jvm/functions/Function0;", "setConfirmListener", "(Lkotlin/jvm/functions/Function0;)V", "cancelListener", "getCancelListener", "setCancelListener", "", "isForceUpdate", "Z", "", "subTips", "Ljava/lang/String;", "<init>", "Companion", "campus_update_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class UpdateUIConfirmDialog extends NormalConfirmDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public Function0<Unit> cancelListener;

    @Nullable
    public Function0<Unit> confirmListener;
    public boolean isForceUpdate;

    @Nullable
    public String subTips;

    public final void setConfirmListener(@Nullable Function0<Unit> function0) {
        this.confirmListener = function0;
    }

    public final void setCancelListener(@Nullable Function0<Unit> function0) {
        this.cancelListener = function0;
    }

    /* JADX INFO: compiled from: UpdateUIConfirmDialog.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JD\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/update/ui/UpdateUIConfirmDialog$Companion;", "", "()V", "ARG_CONTENT", "", "ARG_FORCE_UPDATE", "ARG_NEGATIVE", "ARG_POSITIVE", "ARG_TIPS", "ARG_TITLE", "newInstance", "Lcom/tmall/campus/update/ui/UpdateUIConfirmDialog;", "title", "content", "positiveText", "negativeText", "isForceUpdate", "", "tips", "campus_update_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public static /* synthetic */ UpdateUIConfirmDialog newInstance$default(Companion companion, String str, String str2, String str3, String str4, boolean z, String str5, int i, Object obj) {
            if ((i & 16) != 0) {
                z = false;
            }
            boolean z2 = z;
            if ((i & 32) != 0) {
                str5 = null;
            }
            return companion.newInstance(str, str2, str3, str4, z2, str5);
        }

        @NotNull
        public final UpdateUIConfirmDialog newInstance(@Nullable String title, @Nullable String content, @Nullable String positiveText, @Nullable String negativeText, boolean isForceUpdate, @Nullable String tips) {
            UpdateUIConfirmDialog updateUIConfirmDialog = new UpdateUIConfirmDialog();
            Bundle bundle = new Bundle();
            bundle.putString("title", title);
            bundle.putString("content", content);
            bundle.putString("positive_text", positiveText);
            bundle.putString("negative_text", negativeText);
            bundle.putBoolean("forceUpdate", isForceUpdate);
            bundle.putString("tips", tips);
            updateUIConfirmDialog.setArguments(bundle);
            return updateUIConfirmDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog, com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog, com.tmall.campus.p1499ui.base.BaseDialogFragment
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
        Bundle arguments5 = getArguments();
        this.isForceUpdate = arguments5 != null ? arguments5.getBoolean("forceUpdate") : false;
        Bundle arguments6 = getArguments();
        this.subTips = arguments6 != null ? arguments6.getString("tips") : null;
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog, com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog, com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        super.initView();
        ImageView imageView = (ImageView) getRootView().findViewById(R$id.close_btn);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.update.ui.UpdateUIConfirmDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpdateUIConfirmDialog.initView$lambda$0(this.f$0, view);
            }
        });
        TextView textView = (TextView) getRootView().findViewById(R$id.tips_tv);
        String str = this.subTips;
        if (str == null || str.length() == 0) {
            Intrinsics.checkNotNull(textView);
            ViewExtensionsKt.gone(textView);
        } else {
            textView.setText(this.subTips);
            Intrinsics.checkNotNull(textView);
            ViewExtensionsKt.visible(textView);
        }
        getTvPositive().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.update.ui.UpdateUIConfirmDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpdateUIConfirmDialog.initView$lambda$1(this.f$0, view);
            }
        });
        if (this.isForceUpdate) {
            ViewExtensionsKt.gone(getTvNegative());
            Intrinsics.checkNotNull(imageView);
            ViewExtensionsKt.gone(imageView);
        } else {
            getTvNegative().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.update.ui.UpdateUIConfirmDialog$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UpdateUIConfirmDialog.initView$lambda$2(this.f$0, view);
                }
            });
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.update.ui.UpdateUIConfirmDialog$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UpdateUIConfirmDialog.initView$lambda$3(this.f$0, view);
                }
            });
        }
    }

    public static final void initView$lambda$0(UpdateUIConfirmDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    public static final void initView$lambda$1(UpdateUIConfirmDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.confirmListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void initView$lambda$2(UpdateUIConfirmDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.cancelListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void initView$lambda$3(UpdateUIConfirmDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.cancelListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog, com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_update;
    }
}
