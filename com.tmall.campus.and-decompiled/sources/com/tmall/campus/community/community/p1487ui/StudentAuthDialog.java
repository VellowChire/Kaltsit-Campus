package com.tmall.campus.community.community.p1487ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.LocalUrls;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.user.biz.CertificationResult;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudentAuthDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\u0004R0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0002\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/StudentAuthDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "", "updateUI", "()V", WeexContainerFragment.KEY_INIT_DATA, "initView", "", "getDialogLayoutId", "()I", "onModifyCampusClick", "onBtnClick", "Lkotlin/Function1;", "", "onDismissListener", "Lkotlin/jvm/functions/Function1;", "getOnDismissListener", "()Lkotlin/jvm/functions/Function1;", "setOnDismissListener", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/tmall/campus/user/biz/CertificationResult;", "certificationResult", "Lcom/tmall/campus/user/biz/CertificationResult;", "Landroid/widget/TextView;", "tvBtn", "Landroid/widget/TextView;", "tvCampus", "Landroid/widget/LinearLayout;", "llModify", "Landroid/widget/LinearLayout;", "Landroid/widget/ImageView;", "ivClose", "Landroid/widget/ImageView;", "<init>", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nStudentAuthDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudentAuthDialog.kt\ncom/tmall/campus/community/community/ui/StudentAuthDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,84:1\n1#2:85\n*E\n"})
public final class StudentAuthDialog extends BaseDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public CertificationResult certificationResult;
    public ImageView ivClose;
    public LinearLayout llModify;

    @Nullable
    public Function1<? super Boolean, Unit> onDismissListener;
    public TextView tvBtn;
    public TextView tvCampus;

    public final void setOnDismissListener(@Nullable Function1<? super Boolean, Unit> function1) {
        this.onDismissListener = function1;
    }

    /* JADX INFO: compiled from: StudentAuthDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/StudentAuthDialog$Companion;", "", "()V", "KEY_STUDENT_AUTH", "", "newInstance", "Lcom/tmall/campus/community/community/ui/StudentAuthDialog;", "certificationInfo", "Lcom/tmall/campus/user/biz/CertificationResult;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final StudentAuthDialog newInstance(@NotNull CertificationResult certificationInfo) {
            Intrinsics.checkNotNullParameter(certificationInfo, "certificationInfo");
            StudentAuthDialog studentAuthDialog = new StudentAuthDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("student_auth_info", certificationInfo);
            studentAuthDialog.setArguments(bundle);
            return studentAuthDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
        super.initData();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("student_auth_info") : null;
        this.certificationResult = serializable instanceof CertificationResult ? (CertificationResult) serializable : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        super.initView();
        View rootView = getRootView();
        View viewFindViewById = rootView.findViewById(R$id.tv_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvBtn = (TextView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R$id.tv_campus);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvCampus = (TextView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivClose = (ImageView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R$id.ll_modify);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.llModify = (LinearLayout) viewFindViewById4;
        updateUI();
        TextView textView = this.tvBtn;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBtn");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.StudentAuthDialog$initView$1$1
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
                this.this$0.onBtnClick();
            }
        });
        LinearLayout linearLayout = this.llModify;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llModify");
            linearLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.StudentAuthDialog$initView$1$2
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
                this.this$0.onModifyCampusClick();
            }
        });
        ImageView imageView2 = this.ivClose;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
        } else {
            imageView = imageView2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.StudentAuthDialog$initView$1$3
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
    }

    private final void updateUI() {
        String campusName;
        CertificationResult certificationResult = this.certificationResult;
        if (certificationResult != null) {
            CertificationResult.CertificationCampus certificationInfo = certificationResult.getCertificationInfo();
            TextView textView = null;
            if (certificationInfo != null && (campusName = certificationInfo.getCampusName()) != null) {
                TextView textView2 = this.tvCampus;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCampus");
                    textView2 = null;
                }
                textView2.setText(campusName);
            }
            TextView textView3 = this.tvBtn;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvBtn");
            } else {
                textView = textView3;
            }
            textView.setText(Resource.getString(!Intrinsics.areEqual(certificationResult.getTaobaoAuthPass(), Boolean.TRUE) ? R$string.student_auth_bind_tb : R$string.student_auth_content));
        }
    }

    public final void onModifyCampusClick() {
        Function1<? super Boolean, Unit> function1 = this.onDismissListener;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        RouterExtensionsKt.openWebViewUrl(this, LocalUrls.INSTANCE.getStudentAuthUrl());
        dismiss();
    }

    public final void onBtnClick() {
        Function1<? super Boolean, Unit> function1 = this.onDismissListener;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        dismiss();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_student_auth;
    }
}
