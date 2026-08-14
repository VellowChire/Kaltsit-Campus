package com.tmall.campus.members.unionpay;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.members.R$id;
import com.tmall.campus.members.R$layout;
import com.tmall.campus.members.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SignSuccessDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016J\b\u0010\u0013\u001a\u00020\fH\u0016R\u0018\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/members/unionpay/SignSuccessDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "()V", "benefitItemList", "", "Lcom/tmall/campus/members/unionpay/BenefitItemInfo;", "confirmBtn", "Landroid/widget/TextView;", "contentTv", "tagContainer", "Landroid/view/ViewGroup;", "createTagTextView", "", "text", "", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "initView", "startWork", "Companion", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nSignSuccessDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SignSuccessDialog.kt\ncom/tmall/campus/members/unionpay/SignSuccessDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,63:1\n1855#2,2:64\n*S KotlinDebug\n*F\n+ 1 SignSuccessDialog.kt\ncom/tmall/campus/members/unionpay/SignSuccessDialog\n*L\n57#1:64,2\n*E\n"})
public final class SignSuccessDialog extends BaseDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public List<BenefitItemInfo> benefitItemList;
    public TextView confirmBtn;
    public TextView contentTv;
    public ViewGroup tagContainer;

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
    }

    /* JADX INFO: compiled from: SignSuccessDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/members/unionpay/SignSuccessDialog$Companion;", "", "()V", AtomString.ATOM_EXT_create, "Lcom/tmall/campus/members/unionpay/SignSuccessDialog;", "benefitItemList", "", "Lcom/tmall/campus/members/unionpay/BenefitItemInfo;", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final SignSuccessDialog create(@Nullable List<BenefitItemInfo> benefitItemList) {
            SignSuccessDialog signSuccessDialog = new SignSuccessDialog();
            signSuccessDialog.benefitItemList = benefitItemList;
            return signSuccessDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_unionpay_sign_success;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        View viewFindViewById = getRootView().findViewById(R$id.tag_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tagContainer = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = getRootView().findViewById(R$id.tv_dialog_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.contentTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = getRootView().findViewById(R$id.confirm_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.confirmBtn = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmBtn");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.members.unionpay.SignSuccessDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SignSuccessDialog.initView$lambda$0(this.f$0, view);
            }
        });
    }

    public static final void initView$lambda$0(SignSuccessDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    public final void createTagTextView(String text) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i = R$layout.dialog_item_tag_view;
        ViewGroup viewGroup = this.tagContainer;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagContainer");
            viewGroup = null;
        }
        View viewInflate = layoutInflaterFrom.inflate(i, viewGroup, false);
        ((TextView) viewInflate.findViewById(R$id.content_tv)).setText(text);
        ViewGroup viewGroup3 = this.tagContainer;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagContainer");
            viewGroup3 = null;
        }
        viewGroup3.addView(viewInflate);
        ViewGroup viewGroup4 = this.tagContainer;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagContainer");
        } else {
            viewGroup2 = viewGroup4;
        }
        ViewExtensionsKt.visible(viewGroup2);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void startWork() {
        String benefitDesc;
        List<BenefitItemInfo> list = this.benefitItemList;
        TextView textView = null;
        if (list == null || list.isEmpty()) {
            ViewGroup viewGroup = this.tagContainer;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tagContainer");
                viewGroup = null;
            }
            ViewExtensionsKt.gone(viewGroup);
            TextView textView2 = this.contentTv;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentTv");
            } else {
                textView = textView2;
            }
            textView.setText(getString(R$string.union_pay_benefit_empty));
            return;
        }
        TextView textView3 = this.contentTv;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentTv");
        } else {
            textView = textView3;
        }
        textView.setText(getString(R$string.union_pay_benefit_tips));
        List<BenefitItemInfo> list2 = this.benefitItemList;
        if (list2 != null) {
            for (BenefitItemInfo benefitItemInfo : list2) {
                if (benefitItemInfo != null && (benefitDesc = benefitItemInfo.getBenefitDesc()) != null) {
                    createTagTextView(benefitDesc);
                }
            }
        }
    }
}
