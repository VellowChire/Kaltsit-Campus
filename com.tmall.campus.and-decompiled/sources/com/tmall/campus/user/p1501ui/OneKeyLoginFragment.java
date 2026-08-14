package com.tmall.campus.user.p1501ui;

import android.content.Context;
import com.ali.user.mobile.register.ProtocolModel;
import com.ali.user.mobile.utils.ProtocolHelper;
import com.taobao.login4android.p1471ui.TaobaoRegProtocolDialogFragment;
import com.tmall.campus.permission.PrivacyLinkProvider;
import com.tmall.campus.user.R$layout;
import com.tmall.campus.user.R$string;
import com.tmall.campus.user.UserTracker;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: OneKeyLoginFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\u0004H\u0014¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/user/ui/OneKeyLoginFragment;", "Lcom/ali/user/mobile/login/ui/OneKeyLoginFragment;", "()V", "generateProtocol", "", "getLayoutContent", "", "getPageName", "", "getRrotocolFragment", "Lcom/taobao/login4android/ui/TaobaoRegProtocolDialogFragment;", "onOneKeyLogin", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class OneKeyLoginFragment extends com.ali.user.mobile.login.p022ui.OneKeyLoginFragment {
    @Override // com.ali.user.mobile.login.p022ui.OneKeyLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment
    public int getLayoutContent() {
        return R$layout.fragment_onekey_login;
    }

    @Override // com.ali.user.mobile.login.p022ui.OneKeyLoginFragment
    public void generateProtocol() {
        try {
            ProtocolModel protocolModel = getProtocolModel();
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
            ProtocolHelper.generateProtocol(protocolModel, this.mAttachedActivity, this.mProtocolView, getPageName(), getPageSpm(), false);
        } catch (Exception unused) {
            super.generateProtocol();
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    @NotNull
    public TaobaoRegProtocolDialogFragment getRrotocolFragment() {
        return new RegProtocolDialogFragment();
    }

    @Override // com.ali.user.mobile.login.p022ui.OneKeyLoginFragment
    public void onOneKeyLogin() {
        super.onOneKeyLogin();
        UserTracker userTracker = UserTracker.INSTANCE;
        String mMobileNum = this.mMobileNum;
        Intrinsics.checkNotNullExpressionValue(mMobileNum, "mMobileNum");
        userTracker.reportLogin(1000, mMobileNum);
    }

    @Override // com.ali.user.mobile.login.p022ui.OneKeyLoginFragment, com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    @NotNull
    public String getPageName() {
        return "Page_OneKeyLogin";
    }
}
