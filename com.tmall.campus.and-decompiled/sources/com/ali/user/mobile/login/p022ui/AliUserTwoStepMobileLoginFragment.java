package com.ali.user.mobile.login.p022ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import com.ali.user.mobile.app.constant.FragmentConstant;
import com.ali.user.mobile.base.UIBaseConstants;
import com.ali.user.mobile.p025ui.C2956R;
import com.alibaba.fastjson.JSON;

/* JADX INFO: loaded from: classes.dex */
public class AliUserTwoStepMobileLoginFragment extends AliUserMobileLoginFragment {
    protected static final String TAG = "AliUserTwoStepMobileLoginFragment";

    @Override // com.ali.user.mobile.login.p022ui.AliUserMobileLoginFragment, com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.ali.user.mobile.login.p022ui.AliUserMobileLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment
    public int getLayoutContent() {
        return C2956R.layout.aliuser_fragment_two_step_mobile_login;
    }

    @Override // com.ali.user.mobile.login.p022ui.AliUserMobileLoginFragment, com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment
    public void initViews(View view) {
        super.initViews(view);
        checkSignInable(null);
    }

    @Override // com.ali.user.mobile.login.p022ui.AliUserMobileLoginFragment, com.ali.user.mobile.login.p022ui.UserMobileLoginView
    public void onSendSMSSuccess(long j, boolean z) {
        if (isActive()) {
            Intent intent = new Intent();
            intent.putExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, JSON.toJSONString(this.mMobileLoginPresenter.mLoginParam));
            intent.putExtra("pageTag", FragmentConstant.TWO_STEP_MOBILE_LOGIN_FRAGMENT_TAG);
            goToSMSVerificationPage(intent);
        }
    }

    public void goToSMSVerificationPage(Intent intent) {
        UserLoginActivity userLoginActivity = this.mUserLoginActivity;
        if (userLoginActivity == null) {
            return;
        }
        userLoginActivity.goToSMSVerificationPage(intent);
    }

    @Override // com.ali.user.mobile.login.p022ui.AliUserMobileLoginFragment
    public void checkSignInable(EditText editText) {
        EditText editText2 = this.mMobileET;
        if (editText2 == null) {
            this.mLoginBtn.setEnabled(false);
            return;
        }
        String string = editText2.getText().toString();
        if (this.isHistoryMode) {
            string = this.mMobileTV.getText().toString();
        }
        this.mLoginBtn.setEnabled(!TextUtils.isEmpty(string));
    }

    @Override // com.ali.user.mobile.login.p022ui.AliUserMobileLoginFragment, com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public void onLoginAction() {
        onSendSMSAction();
    }
}
