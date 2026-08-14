package com.tmall.campus.user.p1501ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.register.ProtocolModel;
import com.ali.user.mobile.utils.ProtocolHelper;
import com.taobao.login4android.p1471ui.TaobaoRegProtocolDialogFragment;
import com.tmall.campus.permission.PrivacyLinkProvider;
import com.tmall.campus.user.R$color;
import com.tmall.campus.user.R$layout;
import com.tmall.campus.user.R$string;
import com.tmall.campus.utils.AppInfo;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RegProtocolDialogFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0014J&\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/user/ui/RegProtocolDialogFragment;", "Lcom/taobao/login4android/ui/TaobaoRegProtocolDialogFragment;", "()V", "generateContent", "", "view", "Landroid/view/View;", "getLayoutContent", "", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class RegProtocolDialogFragment extends TaobaoRegProtocolDialogFragment {
    @Override // com.taobao.login4android.p1471ui.TaobaoRegProtocolDialogFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setNegativeBtnText(AppInfo.getAppContext().getString(R$string.protocol_reject_btn_text));
        setPostiveBtnText(AppInfo.getAppContext().getString(R$string.protocol_agree_btn_text));
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    @Override // com.taobao.login4android.p1471ui.TaobaoRegProtocolDialogFragment
    public void generateContent(@Nullable View view) {
        ProtocolModel protocolModel = new ProtocolModel();
        String string = getString(C2956R.string.aliuser_reg_potocol_content);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        HashMap map = new HashMap();
        if (map.isEmpty()) {
            String string2 = getString(R$string.aliuser_tb_protocal);
            PrivacyLinkProvider privacyLinkProvider = PrivacyLinkProvider.INSTANCE;
            map.put(string2, privacyLinkProvider.getUserServiceLink());
            map.put(getString(R$string.aliuser_policy_protocal), privacyLinkProvider.getPrivacyLink());
            string = string + getString(R$string.aliuser_tb_protocal) + ' ' + getString(R$string.aliuser_policy_protocal);
        }
        if (!TextUtils.isEmpty(this.mOneKeyProtocol) && !TextUtils.isEmpty(this.mOneKeyProtocolUrl)) {
            string = string + (char) 12298 + this.mOneKeyProtocol + (char) 12299;
            map.put(this.mOneKeyProtocol, this.mOneKeyProtocolUrl);
        }
        if (this.first) {
            string = string + getString(R$string.aliuser_reg_protocol_autoreg);
        }
        protocolModel.protocolTitle = string;
        protocolModel.protocolItems = map;
        if (this.useOrangeColor) {
            protocolModel.protocolItemColor = C2956R.color.aliuser_edittext_bg_color_activated;
        } else {
            protocolModel.protocolItemColor = R$color.aliuser_new_edit_text_color;
        }
        ProtocolHelper.generateProtocol(protocolModel, getActivity(), this.mContentTV, this.mPageName, this.mPageSpm, false);
    }

    @Override // com.taobao.login4android.p1471ui.TaobaoRegProtocolDialogFragment
    public int getLayoutContent() {
        return R$layout.aliuser_reg_protocol_dialog;
    }
}
