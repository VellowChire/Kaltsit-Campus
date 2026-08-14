package com.tmall.campus.user.p1501ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.ali.user.mobile.login.model.LoginConstant;
import com.ali.user.mobile.login.p022ui.BaseLoginFragment;
import com.ali.user.mobile.login.p022ui.LoginClickAction;
import com.ali.user.mobile.register.ProtocolModel;
import com.ali.user.mobile.utils.ProtocolHelper;
import com.taobao.android.sns4android.SNSAuth;
import com.taobao.android.sns4android.SNSPlatform;
import com.taobao.login4android.p1471ui.TaobaoRegProtocolDialogFragment;
import com.tmall.campus.permission.PrivacyLinkProvider;
import com.tmall.campus.user.R$id;
import com.tmall.campus.user.R$layout;
import com.tmall.campus.user.R$string;
import com.tmall.campus.user.UserTracker;
import com.tmall.campus.utils.StatusBarUtil;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GuideFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\nH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\bH\u0002J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\bH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/user/ui/GuideFragment;", "Lcom/ali/user/mobile/login/ui/BaseLoginFragment;", "()V", "phoneLoginBtn", "Landroid/widget/TextView;", "tbLoginBtn", "Landroid/view/View;", "generateProtocol", "", "mOneKeyProtocolTitle", "", "mOneKeyProtocolUrl", "getLayoutContent", "", "getPageName", "getRrotocolFragment", "Lcom/taobao/login4android/ui/TaobaoRegProtocolDialogFragment;", "goSMSOneKeyLogin", "initNavigator", "view", "initViews", "onLoginAction", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nGuideFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuideFragment.kt\ncom/tmall/campus/user/ui/GuideFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
public final class GuideFragment extends BaseLoginFragment {
    public TextView phoneLoginBtn;
    public View tbLoginBtn;

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public int getLayoutContent() {
        return R$layout.fragment_guide;
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment
    public void initViews(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initViews(view);
        initNavigator(view);
        View viewFindViewById = view.findViewById(R$id.tb_onekey_login_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tbLoginBtn = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.login_with_phone_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.phoneLoginBtn = (TextView) viewFindViewById2;
        View view2 = this.tbLoginBtn;
        TextView textView = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tbLoginBtn");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.user.ui.GuideFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                GuideFragment.initViews$lambda$0(this.f$0, view3);
            }
        });
        TextView textView2 = this.phoneLoginBtn;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phoneLoginBtn");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.user.ui.GuideFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                GuideFragment.initViews$lambda$1(this.f$0, view3);
            }
        });
    }

    public static final void initViews$lambda$0(GuideFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.addCheckAction(LoginClickAction.ACTION_LOGIN);
    }

    public static final void initViews$lambda$1(GuideFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.goSMSOneKeyLogin();
    }

    public final void goSMSOneKeyLogin() {
        Intent intent = this.mUserLoginActivity.getIntent();
        intent.putExtra(LoginConstant.LAUNCH_PASS_GUIDE_FRAGMENT, true);
        this.mUserLoginActivity.openFragmentByConfig(intent);
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public void generateProtocol(@Nullable String mOneKeyProtocolTitle, @Nullable String mOneKeyProtocolUrl) {
        try {
            ProtocolModel protocolModel = ProtocolHelper.getProtocolModel(getActivity(), mOneKeyProtocolTitle, mOneKeyProtocolUrl, !this.isHistoryMode);
            Context context = getContext();
            protocolModel.protocolItems.remove(context != null ? context.getString(R$string.aliuser_alipay_protocal) : null);
            Map<String, String> protocolItems = protocolModel.protocolItems;
            Intrinsics.checkNotNullExpressionValue(protocolItems, "protocolItems");
            String string = getString(R$string.aliuser_tb_protocal);
            PrivacyLinkProvider privacyLinkProvider = PrivacyLinkProvider.INSTANCE;
            protocolItems.put(string, privacyLinkProvider.getUserServiceLink());
            Map<String, String> protocolItems2 = protocolModel.protocolItems;
            Intrinsics.checkNotNullExpressionValue(protocolItems2, "protocolItems");
            protocolItems2.put(getString(R$string.aliuser_policy_protocal), privacyLinkProvider.getPrivacyLink());
            ProtocolHelper.generateProtocol(protocolModel, this.mAttachedActivity, this.mProtocolTV, getPageName(), getPageSpm(), false);
        } catch (Exception unused) {
            super.generateProtocol(mOneKeyProtocolTitle, mOneKeyProtocolUrl);
        }
    }

    private final void initNavigator(View view) {
        ImageView imageView = (ImageView) view.findViewById(R$id.navigator_iv);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        StatusBarUtil statusBarUtil = StatusBarUtil.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        marginLayoutParams.topMargin = statusBarUtil.getStatusBarHeight(fragmentActivityRequireActivity);
        imageView.setLayoutParams(marginLayoutParams);
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public void onLoginAction() {
        super.onLoginAction();
        SNSAuth.signIn(SNSPlatform.PLATFORM_TAOBAO, requireActivity());
        UserTracker.INSTANCE.reportLogin(1005, new String[0]);
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    @NotNull
    public String getPageName() {
        return "Page_UserGuide";
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    @NotNull
    public TaobaoRegProtocolDialogFragment getRrotocolFragment() {
        return new RegProtocolDialogFragment();
    }
}
