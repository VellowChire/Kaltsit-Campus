package com.ali.user.mobile.register.p023ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ali.user.mobile.app.constant.FragmentConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.app.dataprovider.StringOrangeResult;
import com.ali.user.mobile.base.UIBaseConstants;
import com.ali.user.mobile.base.helper.BroadCastHelper;
import com.ali.user.mobile.base.p020ui.BaseActivity;
import com.ali.user.mobile.base.p020ui.BaseFragment;
import com.ali.user.mobile.common.api.AliUserLogin;
import com.ali.user.mobile.common.api.LoginApprearanceExtensions;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.action.LoginResActions;
import com.ali.user.mobile.login.model.LoginConstant;
import com.ali.user.mobile.model.RegistParam;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.p025ui.WebConstant;
import com.ali.user.mobile.register.RegistConstants;
import com.ali.user.mobile.utils.UTConstans;
import com.ali.user.mobile.webview.WebViewActivity;
import com.taobao.login4android.session.SessionManager;
import java.util.Iterator;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class AliUserRegisterActivity extends BaseActivity {
    public static final String NEW_REGISTER_PERCENT = "new_register_percent";
    private Fragment mCurrentFragment;
    protected FragmentManager mFragmentManager;
    private RegistParam mRegistParam;
    private String token = "";

    public static Intent getCallingIntent(Context context) {
        return new Intent(context, (Class<?>) AliUserRegisterActivity.class);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.isLoginObserver = true;
        try {
            initParam(getIntent());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        UserTrackAdapter.skipPage(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        try {
            initParam(intent);
            initViews();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void initParam(Intent intent) {
        this.mFragmentManager = getSupportFragmentManager();
        if (intent != null) {
            this.mRegistParam = (RegistParam) intent.getParcelableExtra(RegistConstants.REGISTPARAM);
        }
        String dataString = intent.getDataString();
        try {
            if (TextUtils.isEmpty(dataString)) {
                return;
            }
            this.token = Uri.parse(dataString).getQueryParameter("verifyToken");
        } catch (Throwable unused) {
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        try {
            super.onPause();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity
    public int getLayoutContent() {
        return C2956R.layout.aliuser_activity_frame_content;
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity
    public void initViews() {
        try {
            if (getSupportActionBar() != null) {
                if (AliUserLogin.getAppreanceExtentions() != null && !AliUserLogin.getAppreanceExtentions().isNeedToolbar()) {
                    getSupportActionBar().hide();
                }
                getSupportActionBar().setTitle(C2956R.string.aliuser_signup_page_title);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        changeFragmentByConfig(getIntent());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void changeFragmentByConfig(Intent intent) {
        Fragment mobileRegisterFragment;
        try {
            LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
            if (intent != null && (TextUtils.equals(RegPageType.TWO_STEP_MOBILE_REG, intent.getStringExtra(RegistConstants.REG_PAGE_TYPE)) || TextUtils.equals(UIBaseConstants.RegPage.PAGE_TWO_STEP_MOBILE_REG, intent.getStringExtra(UIBaseConstants.RegPage.PAGE_REG_TYPE)))) {
                if (appreanceExtentions != null && appreanceExtentions.getFullyCustomizedTwoStepMobileRegisterFragment() != null) {
                    mobileRegisterFragment = (Fragment) appreanceExtentions.getFullyCustomizedTwoStepMobileRegisterFragment().newInstance();
                }
            } else if (intent != null && TextUtils.equals(UIBaseConstants.RegPage.PAGE_MOBILE_REG, intent.getStringExtra(UIBaseConstants.RegPage.PAGE_REG_TYPE))) {
                if (appreanceExtentions != null && appreanceExtentions.getFullyCustomizeMobileRegisterFragment() != null) {
                    mobileRegisterFragment = (Fragment) appreanceExtentions.getFullyCustomizeMobileRegisterFragment().newInstance();
                }
            } else {
                mobileRegisterFragment = (intent == null || !TextUtils.equals(UIBaseConstants.RegPage.PAGE_EMAIL_REG, intent.getStringExtra(UIBaseConstants.RegPage.PAGE_REG_TYPE)) || appreanceExtentions == null || appreanceExtentions.getFullyCustomizedEmailRegFragment() == null) ? null : (Fragment) appreanceExtentions.getFullyCustomizedEmailRegFragment().newInstance();
            }
            if (mobileRegisterFragment == null) {
                mobileRegisterFragment = getMobileRegisterFragment(intent, appreanceExtentions);
            }
            if (intent != null) {
                try {
                    Bundle extras = intent.getExtras();
                    if (extras == null) {
                        extras = new Bundle();
                    }
                    if (!TextUtils.isEmpty(this.token)) {
                        extras.putString("token", this.token);
                    }
                    mobileRegisterFragment.setArguments(extras);
                } catch (Throwable unused) {
                }
            }
            addFragment(mobileRegisterFragment, FragmentConstant.REG_FRAGMENT_TAG);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Fragment getMobileRegisterFragment(Intent intent, LoginApprearanceExtensions loginApprearanceExtensions) throws IllegalAccessException, InstantiationException {
        Fragment aliUserMobileRegisterFragment;
        Fragment aliUserOneKeyRegisterFragment;
        if (intent != null && TextUtils.equals(RegPageType.TWO_STEP_MOBILE_REG, intent.getStringExtra(RegistConstants.REG_PAGE_TYPE)) && loginApprearanceExtensions != null && loginApprearanceExtensions.getFullyCustomizedTwoStepMobileRegisterFragment() != null) {
            return (Fragment) loginApprearanceExtensions.getFullyCustomizedTwoStepMobileRegisterFragment().newInstance();
        }
        Properties properties = new Properties();
        RegistParam registParam = this.mRegistParam;
        if (registParam != null && !TextUtils.isEmpty(registParam.source)) {
            properties.put("source", this.mRegistParam.source);
        }
        properties.put("newUser", Boolean.valueOf(TextUtils.isEmpty(SessionManager.getInstance(DataProviderFactory.getApplicationContext()).getOldUserId())));
        UserTrackAdapter.sendUT("toRegisterPage", properties);
        if (DataProviderFactory.getDataProvider().supportOneKeyRegister()) {
            String stringExtra = "";
            try {
                stringExtra = intent.getStringExtra("number");
                String stringExtra2 = intent.getStringExtra("scene");
                if (!TextUtils.isEmpty(stringExtra2)) {
                    properties.setProperty("scene", stringExtra2);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (!TextUtils.isEmpty(stringExtra)) {
                if (loginApprearanceExtensions != null && loginApprearanceExtensions.getFullyCustomizeOneKeyRegisterFragment() != null) {
                    aliUserOneKeyRegisterFragment = (Fragment) loginApprearanceExtensions.getFullyCustomizeOneKeyRegisterFragment().newInstance();
                } else {
                    aliUserOneKeyRegisterFragment = new AliUserOneKeyRegisterFragment();
                }
                UserTrackAdapter.sendUT("toSimRegisterPage", properties);
                return aliUserOneKeyRegisterFragment;
            }
        }
        if (DataProviderFactory.getDataProvider().supportTwoStepMobileRegister()) {
            if (loginApprearanceExtensions != null && loginApprearanceExtensions.getFullyCustomizedTwoStepMobileRegisterFragment() != null) {
                aliUserMobileRegisterFragment = (Fragment) loginApprearanceExtensions.getFullyCustomizedTwoStepMobileRegisterFragment().newInstance();
            } else {
                aliUserMobileRegisterFragment = new AliUserTwoStepMobileRegisterFragment();
            }
        } else if (loginApprearanceExtensions != null && loginApprearanceExtensions.getFullyCustomizeMobileRegisterFragment() != null) {
            aliUserMobileRegisterFragment = (Fragment) loginApprearanceExtensions.getFullyCustomizeMobileRegisterFragment().newInstance();
        } else {
            aliUserMobileRegisterFragment = new AliUserMobileRegisterFragment();
        }
        UserTrackAdapter.sendUT("toSmsRegisterPage", properties);
        return aliUserMobileRegisterFragment;
    }

    public void gotoMobileRegFragment(Intent intent) {
        Fragment aliUserMobileRegisterFragment;
        try {
            LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
            if (appreanceExtentions != null && appreanceExtentions.getFullyCustomizeMobileRegisterFragment() != null) {
                aliUserMobileRegisterFragment = (Fragment) appreanceExtentions.getFullyCustomizeMobileRegisterFragment().newInstance();
            } else {
                aliUserMobileRegisterFragment = new AliUserMobileRegisterFragment();
            }
            try {
                aliUserMobileRegisterFragment.setArguments(intent.getExtras());
            } catch (Throwable th) {
                th.printStackTrace();
            }
            addFragment(aliUserMobileRegisterFragment, FragmentConstant.REG_FRAGMENT_TAG);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void gotoSmsCodeFragment(Intent intent) {
        AliUserRegisterSMSVerificationFragment aliUserRegisterSMSVerificationFragment;
        try {
            LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
            if (appreanceExtentions != null && appreanceExtentions.getFullyCustomizedRegSmsCodeFragment() != null) {
                aliUserRegisterSMSVerificationFragment = (AliUserRegisterSMSVerificationFragment) appreanceExtentions.getFullyCustomizedRegSmsCodeFragment().newInstance();
            } else {
                aliUserRegisterSMSVerificationFragment = new AliUserRegisterSMSVerificationFragment();
            }
            aliUserRegisterSMSVerificationFragment.setArguments(intent.getExtras());
            addFragment(aliUserRegisterSMSVerificationFragment, FragmentConstant.REG_SMSCODE_FRAGMENT_TAG);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void gotoEmailRegFragment(Intent intent) {
        AliUserEmailRegisterFragment aliUserEmailRegisterFragment;
        try {
            LoginApprearanceExtensions loginApprearanceExtensions = AliUserLogin.mAppreanceExtentions;
            if (loginApprearanceExtensions != null && loginApprearanceExtensions.getFullyCustomizedEmailRegFragment() != null) {
                aliUserEmailRegisterFragment = (AliUserEmailRegisterFragment) loginApprearanceExtensions.getFullyCustomizedEmailRegFragment().newInstance();
            } else {
                aliUserEmailRegisterFragment = new AliUserEmailRegisterFragment();
            }
            aliUserEmailRegisterFragment.setArguments(intent.getExtras());
            addFragment(aliUserEmailRegisterFragment, FragmentConstant.REG_EMAIL_FRAGMENT_TAG);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void gotoTwoStepMobileRegFragment(Intent intent) {
        AliUserTwoStepMobileRegisterFragment aliUserTwoStepMobileRegisterFragment;
        try {
            LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
            if (appreanceExtentions != null && appreanceExtentions.getFullyCustomizedTwoStepMobileRegisterFragment() != null) {
                aliUserTwoStepMobileRegisterFragment = (AliUserTwoStepMobileRegisterFragment) appreanceExtentions.getFullyCustomizedTwoStepMobileRegisterFragment().newInstance();
            } else {
                aliUserTwoStepMobileRegisterFragment = new AliUserTwoStepMobileRegisterFragment();
            }
            try {
                aliUserTwoStepMobileRegisterFragment.setArguments(intent.getExtras());
            } catch (Throwable th) {
                th.printStackTrace();
            }
            addFragment(aliUserTwoStepMobileRegisterFragment, FragmentConstant.REG_FRAGMENT_TAG);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addFragment(Fragment fragment, String str) {
        hideAllFragment();
        Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag(str);
        if (fragmentFindFragmentByTag != null) {
            this.mFragmentManager.beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        this.mCurrentFragment = fragment;
        this.mFragmentManager.beginTransaction().add(C2956R.id.aliuser_content_frame, fragment, str).commitAllowingStateLoss();
        this.mFragmentManager.beginTransaction().show(fragment).commitAllowingStateLoss();
    }

    private void hideAllFragment() {
        Iterator<String> it = FragmentConstant.getRegFragmentTagList().iterator();
        while (it.hasNext()) {
            Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag(it.next());
            if (fragmentFindFragmentByTag != null) {
                this.mFragmentManager.beginTransaction().hide(fragmentFindFragmentByTag).commitAllowingStateLoss();
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.mCurrentFragment.onActivityResult(i, i2, intent);
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finishCurrentAndNotify();
    }

    public void finishCurrentAndNotify() {
        Fragment fragment;
        if (getSupportFragmentManager() == null || getSupportFragmentManager().isDestroyed() || (fragment = this.mCurrentFragment) == null || !((BaseFragment) fragment).onBackPressed()) {
            try {
                addControl();
                BroadCastHelper.sendLocalBroadCast(new Intent(LoginResActions.REG_CANCEL));
                finish();
            } catch (Throwable unused) {
            }
        }
    }

    private void addControl() {
        UserTrackAdapter.sendControlUT(UTConstans.PageName.UT_PAGE_REG, UTConstans.Controls.UT_BTN_BACK);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        try {
            this.mFragmentManager = null;
            super.onDestroy();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void goRegHelp(Activity activity) {
        String str;
        StringOrangeResult stringOrangeResultHelpLink = DataProviderFactory.getOrangeConfig().helpLink();
        if (stringOrangeResultHelpLink.orangeExist) {
            str = stringOrangeResultHelpLink.value;
        } else if (DataProviderFactory.getDataProvider().getSite() == 3) {
            str = LoginConstant.CBU_HELP_URL;
        } else if (!DataProviderFactory.getDataProvider().isTaobaoApp()) {
            str = "https://ihelp.taobao.com/pocket/visitorServicePortal.htm?from=n_registration_inputphone";
        } else {
            str = LoginConstant.TAOBAO_HELP_URL;
        }
        Intent intent = new Intent(activity, (Class<?>) WebViewActivity.class);
        intent.putExtra(WebConstant.WEBURL, str);
        activity.startActivity(intent);
    }
}
