package com.taobao.login4android.membercenter.account;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ali.user.mobile.base.BaseLogonFragment;
import com.ali.user.mobile.base.p020ui.BaseActivity;
import com.ali.user.mobile.common.api.AliUserLogin;
import com.ali.user.mobile.common.api.LoginApprearanceExtensions;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.service.NumberAuthService;
import com.ali.user.mobile.service.ServiceFactory;
import com.taobao.login4android.Login;
import com.taobao.login4android.config.LoginSwitch;
import com.taobao.login4android.constants.LoginConstants;
import com.taobao.login4android.log.LoginTLogAdapter;

/* JADX INFO: loaded from: classes6.dex */
public class MultiAccountActivity extends BaseActivity {
    public static final String ACTION_TYPE = "actionType";
    public static final String TAG = "login.multiaccount";
    protected FragmentManager mFragmentManager;

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.mFragmentManager = getSupportFragmentManager();
        super.onCreate(bundle);
        UserTrackAdapter.skipPage(this);
        if (LoginSwitch.getSwitch(LoginSwitch.EXTRA_PREFECT, "false") && ServiceFactory.getService(NumberAuthService.class) != null && ((NumberAuthService) ServiceFactory.getService(NumberAuthService.class)).needPrefetch() && TextUtils.isEmpty(Login.getLoginToken())) {
            LoginTLogAdapter.m78551d(TAG, "doMultiAccountPrefetch");
            ((NumberAuthService) ServiceFactory.getService(NumberAuthService.class)).preFecth(LoginConstants.LOGIN_FROM_MULTI_ACCOUNT);
        }
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity
    public int getLayoutContent() {
        return C2956R.layout.ali_user_multi_login_fragment;
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity
    public void initViews() {
        openFragmentByConfig(getIntent());
    }

    private void openFragmentByConfig(Intent intent) {
        gotoMutliAccountFragment(intent);
    }

    private void gotoMutliAccountFragment(Intent intent) {
        Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag("multi_account");
        if (fragmentFindFragmentByTag != null) {
            this.mFragmentManager.beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        LoginApprearanceExtensions loginApprearanceExtensions = AliUserLogin.mAppreanceExtentions;
        if (loginApprearanceExtensions != null && loginApprearanceExtensions.getFullyCustomizedMultiAccountFragment() != null) {
            try {
                fragmentFindFragmentByTag = (BaseLogonFragment) loginApprearanceExtensions.getFullyCustomizedMultiAccountFragment().newInstance();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (fragmentFindFragmentByTag == null) {
            fragmentFindFragmentByTag = new NewMultiAccountFragment();
        }
        if (intent != null) {
            fragmentFindFragmentByTag.setArguments(intent.getExtras());
        }
        this.mFragmentManager.beginTransaction().add(C2956R.id.loginContainer, fragmentFindFragmentByTag, "multi_account").commitAllowingStateLoss();
        this.mFragmentManager.beginTransaction().show(fragmentFindFragmentByTag).commit();
    }
}
