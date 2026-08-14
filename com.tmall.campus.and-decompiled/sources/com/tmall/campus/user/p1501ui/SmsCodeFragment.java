package com.tmall.campus.user.p1501ui;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.ali.user.mobile.login.p022ui.AliUserSMSLoginVerificationFragment;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.utils.UTConstans;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.user.R$id;
import com.tmall.campus.user.R$layout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SmsCodeFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0016J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/user/ui/SmsCodeFragment;", "Lcom/ali/user/mobile/login/ui/AliUserSMSLoginVerificationFragment;", "()V", "getLayoutContent", "", "getMaskPhone", "", LiveConfigKey.ORIGIN, "getPageName", "initViews", "", "view", "Landroid/view/View;", "onBackPressed", "", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SmsCodeFragment extends AliUserSMSLoginVerificationFragment {
    @Override // com.ali.user.mobile.login.p022ui.AliUserSMSLoginVerificationFragment, com.ali.user.mobile.base.p020ui.BaseFragment
    public int getLayoutContent() {
        return R$layout.fragment_sms_code;
    }

    @Override // com.ali.user.mobile.login.p022ui.AliUserSMSLoginVerificationFragment, com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment
    public void initViews(@Nullable View view) {
        super.initViews(view);
        View viewFindViewById = view != null ? view.findViewById(R$id.aliuser_login_sms_code_secondary_title_tv) : null;
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        String loginId = this.loginParam.loginId;
        Intrinsics.checkNotNullExpressionValue(loginId, "loginId");
        ((TextView) viewFindViewById).setText(getMaskPhone(loginId));
    }

    public final String getMaskPhone(String origin) {
        try {
            if (origin.length() < 8) {
                if (origin.length() > 4) {
                    String strSubstring = origin.substring(0, 2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String strSubstring2 = origin.substring(origin.length() - 2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    origin = strSubstring + StringsKt__StringsJVMKt.repeat(AtomString.ATOM__star_, origin.length() - 4) + strSubstring2;
                }
            } else {
                int length = origin.length();
                if (8 <= length && length < 11) {
                    String strSubstring3 = origin.substring(0, 3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    String strSubstring4 = origin.substring(origin.length() - 2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                    origin = strSubstring3 + StringsKt__StringsJVMKt.repeat(AtomString.ATOM__star_, origin.length() - 5) + strSubstring4;
                } else if (origin.length() >= 11) {
                    String strSubstring5 = origin.substring(0, 3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                    String strSubstring6 = origin.substring(origin.length() - 4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring6, "substring(...)");
                    origin = strSubstring5 + StringsKt__StringsJVMKt.repeat(AtomString.ATOM__star_, origin.length() - 7) + strSubstring6;
                }
            }
        } catch (Exception unused) {
        }
        return origin;
    }

    @Override // com.ali.user.mobile.login.p022ui.AliUserSMSLoginVerificationFragment, com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment
    public boolean onBackPressed() {
        ConfirmDialog onDismissListener = ConfirmDialog.INSTANCE.create(getString(R$string.user_confirm_title), getString(C2956R.string.aliuser_exit_smscode_hint), getString(C2956R.string.aliuser_wait_a_moment), getString(C2956R.string.aliuser_text_back)).setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.user.ui.SmsCodeFragment$onBackPressed$dialog$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    this.this$0.addControl(UTConstans.Controls.UT_REG_BACK_BUTTON_CANCEL);
                    return;
                }
                this.this$0.addControl(UTConstans.Controls.UT_REG_BACK_BUTTON_CLICK);
                if (!this.this$0.isActive() || this.this$0.getActivity() == null) {
                    return;
                }
                this.this$0.goBack();
            }
        });
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        onDismissListener.show(parentFragmentManager, "backConfirm");
        return true;
    }

    @Override // com.ali.user.mobile.login.p022ui.AliUserSMSLoginVerificationFragment, com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    @NotNull
    public String getPageName() {
        return "Page_SmsCode";
    }
}
