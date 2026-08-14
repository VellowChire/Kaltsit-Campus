package com.ali.user.mobile.login.p022ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ali.user.mobile.app.constant.FragmentConstant;
import com.ali.user.mobile.base.UIBaseConstants;
import com.ali.user.mobile.common.api.AliUserLogin;
import com.ali.user.mobile.common.api.LoginApprearanceExtensions;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.model.LoginConstant;
import com.ali.user.mobile.navigation.NavigatorManager;
import com.ali.user.mobile.p025ui.C2956R;

/* JADX INFO: loaded from: classes.dex */
public class HalfTransparentUserLoginActivity extends UserLoginActivity {
    private static final String TAG = "login.UserLoginActivity";

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity
    public void setDefaultTheme() {
    }

    public static Intent getCallingIntent(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) HalfTransparentUserLoginActivity.class);
        intent.putExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, str);
        return intent;
    }

    @Override // com.ali.user.mobile.login.p022ui.UserLoginActivity, com.ali.user.mobile.base.p020ui.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        TLogAdapter.m1843d(TAG, "onCreate");
        this.activityIsTranslucent = true;
        super.onCreate(bundle);
    }

    @Override // com.ali.user.mobile.login.p022ui.UserLoginActivity
    public void initParam(Intent intent) {
        this.isLoginObserver = true;
        UserTrackAdapter.skipPage(this);
        this.mFragmentManager = getSupportFragmentManager();
    }

    @Override // com.ali.user.mobile.login.p022ui.UserLoginActivity, com.ali.user.mobile.base.p020ui.BaseActivity
    public void initViews() {
        try {
            if (getSupportActionBar() != null) {
                getSupportActionBar().hide();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        openFragmentByConfig(getIntent());
    }

    @Override // com.ali.user.mobile.login.p022ui.UserLoginActivity
    public void openFragmentByConfig(Intent intent) {
        String stringExtra;
        String stringExtra2 = "";
        try {
            stringExtra = intent.getStringExtra("number");
        } catch (Throwable th) {
            th = th;
            stringExtra = "";
        }
        try {
            stringExtra2 = intent.getStringExtra(UIBaseConstants.LoginPage.PAGE_LOGIN_TYPE);
        } catch (Throwable th2) {
            th = th2;
            th.printStackTrace();
        }
        LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
        if (!TextUtils.equals(stringExtra2, UIBaseConstants.LoginPage.HALF_PAGE_GUIDE_LOGIN) && !TextUtils.isEmpty(stringExtra) && appreanceExtentions != null && AliUserLogin.getAppreanceExtentions().getFullyCustomizeHalfOneKeyFragment() != null) {
            gotoOneKeyLoginFragment(intent);
        } else {
            openFragmentByIntent(intent);
        }
    }

    private void openFragmentByIntent(Intent intent) {
        boolean booleanExtra;
        try {
            try {
                booleanExtra = intent.getBooleanExtra(LoginConstant.LAUNCH_PASS_GUIDE_FRAGMENT, false);
            } catch (Throwable th) {
                th.printStackTrace();
                booleanExtra = false;
            }
            LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
            if (appreanceExtentions != null && appreanceExtentions.getFullyCustomizeHalfGuideFragment() != null && this.mOpenGuide && intent != null && !booleanExtra) {
                gotoGuideFragment(appreanceExtentions);
                return;
            }
            Bundle extras = intent.getExtras();
            extras.remove(UIBaseConstants.LoginPage.PAGE_LOGIN_TYPE);
            NavigatorManager.getInstance().navToLoginPage(getApplicationContext(), extras, null, false);
            finish();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.UserLoginActivity
    public void gotoOneKeyLoginFragment(Intent intent) {
        try {
            Fragment fragment = (Fragment) AliUserLogin.getAppreanceExtentions().getFullyCustomizeHalfOneKeyFragment().newInstance();
            fragment.setArguments(intent.getExtras());
            addFragment(fragment, FragmentConstant.ONE_KEY_LOGIN_FRAGMENT_TAG);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void gotoGuideFragment(LoginApprearanceExtensions loginApprearanceExtensions) {
        try {
            addFragment((Fragment) loginApprearanceExtensions.getFullyCustomizeHalfGuideFragment().newInstance(), FragmentConstant.GUIDE_FRAGMENT_TAG);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addFragment(Fragment fragment, String str) {
        this.mFragmentManager.beginTransaction().replace(C2956R.id.aliuser_content_frame, fragment, str).show(fragment).commitAllowingStateLoss();
        this.mCurrentFragmentTag = str;
    }
}
