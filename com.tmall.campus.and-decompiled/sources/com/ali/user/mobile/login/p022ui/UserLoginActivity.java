package com.ali.user.mobile.login.p022ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ali.user.mobile.app.constant.FragmentConstant;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.base.UIBaseConstants;
import com.ali.user.mobile.base.helper.BroadCastHelper;
import com.ali.user.mobile.base.p020ui.BaseActivity;
import com.ali.user.mobile.base.p020ui.BaseFragment;
import com.ali.user.mobile.common.api.AliUserLogin;
import com.ali.user.mobile.common.api.LoginApprearanceExtensions;
import com.ali.user.mobile.coordinator.CoordinatorWrapper;
import com.ali.user.mobile.filter.LoginFilterCallback;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.action.LoginResActions;
import com.ali.user.mobile.login.model.AppLaunchInfo;
import com.ali.user.mobile.login.model.AppLaunchInfoResponseData;
import com.ali.user.mobile.login.model.LoginConstant;
import com.ali.user.mobile.login.presenter.RecommendLoginPresenter;
import com.ali.user.mobile.login.service.impl.UserLoginServiceImpl;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.TokenType;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.rpc.HistoryAccount;
import com.ali.user.mobile.rpc.LoginHistory;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.safe.AES;
import com.ali.user.mobile.security.SecurityGuardManagerWraper;
import com.ali.user.mobile.service.FaceService;
import com.ali.user.mobile.service.FingerprintService;
import com.ali.user.mobile.service.NumberAuthService;
import com.ali.user.mobile.service.ServiceFactory;
import com.ali.user.mobile.utils.Constants;
import com.ali.user.mobile.utils.SharedPreferencesUtil;
import com.ali.user.mobile.utils.UTConstans;
import com.ali.user.mobile.verify.VerifyApi;
import com.alibaba.fastjson.JSON;
import com.anythink.core.common.p119f.C4590o;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.config.LoginSwitch;
import com.taobao.login4android.constants.LoginStatus;
import com.taobao.login4android.log.LoginTLogAdapter;
import com.taobao.login4android.session.SessionManager;
import com.taobao.login4android.utils.ReflectionHelper;
import com.taobao.statistic.TBS$Page;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class UserLoginActivity extends BaseActivity {
    public static final String NUMBER = "number";
    public static final String NUM_PROTOCOL_NAME = "protocolName";
    public static final String NUM_PROTOCOL_URL = "protocolURL";
    private static final String TAG = "login.UserLoginActivity";
    protected AppLaunchInfoResponseData fireAppLaunchRes;
    public boolean isFaceLoginActivate;
    public boolean isFaceLoginEnvEnable;
    public boolean isFromAddAccount;
    public boolean isMobileAvailable;
    private boolean isOpenMobileLoginPage;
    private boolean isOpenUserLoginPage;
    protected boolean isPad;
    public String mBiometricToken;
    public FragmentManager mFragmentManager;
    public HistoryAccount mHistoryAccount;
    public boolean mOpenGuide;
    protected String mSource;
    public boolean needSMSCheck;
    protected long startOpenTime;
    protected long startTime;
    public String mCurrentFragmentTag = FragmentConstant.PWD_LOGIN_FRAGMENT_TAG;
    public boolean hadReadHistory = false;
    public boolean mUserOpenFaceLogin = false;
    public boolean mAlipayInstall = false;
    public boolean mShowRegTV = true;

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
    }

    public UserLoginActivity() {
        this.mOpenGuide = LoginStatus.enableSsoAlways || DataProviderFactory.getDataProvider().getAppInfoFromServer();
        this.isFaceLoginEnvEnable = false;
        this.isFaceLoginActivate = false;
        this.isMobileAvailable = true;
        this.isFromAddAccount = false;
        this.isOpenMobileLoginPage = false;
        this.isOpenUserLoginPage = false;
        this.needSMSCheck = true;
    }

    public void setNeedSMSCheck(boolean z) {
        this.needSMSCheck = z;
    }

    public boolean isNeedSMSCheck() {
        return this.needSMSCheck && LoginSwitch.getSwitch(LoginSwitch.SMS_CHECK, "true");
    }

    public static Intent getCallingIntent(Context context, String str, boolean z, boolean z2) {
        Class<?> userLoginActivity;
        LoginApprearanceExtensions loginApprearanceExtensions = AliUserLogin.mAppreanceExtentions;
        if (loginApprearanceExtensions != null && loginApprearanceExtensions.getUserLoginActivity() != null) {
            userLoginActivity = AliUserLogin.mAppreanceExtentions.getUserLoginActivity();
        } else {
            userLoginActivity = UserLoginActivity.class;
        }
        Intent intent = new Intent(context, userLoginActivity);
        intent.putExtra(LoginConstant.LAUNCH_PASS_GUIDE_FRAGMENT, z);
        intent.putExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, str);
        intent.putExtra(LoginConstant.LAUNCH_SNS_TO_SMS_FRAGMENT, z2);
        return intent;
    }

    public String getPageName() {
        return "login";
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        TLogAdapter.m1843d(TAG, "onCreate");
        if (AliUserLogin.getAppreanceExtentions() != null && AliUserLogin.getAppreanceExtentions().getActivityEnterAnimation() > 0) {
            overridePendingTransition(AliUserLogin.getAppreanceExtentions().getActivityEnterAnimation(), 0);
        }
        initParam(getIntent());
        UserTrackAdapter.sendUT("openLogin", getProperty(getIntent()));
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        initParam(intent);
        openFragmentByConfig(intent);
    }

    public void initParam(Intent intent) {
        LoginParam loginParam;
        this.isLoginObserver = true;
        UserTrackAdapter.skipPage(this);
        this.startTime = System.currentTimeMillis();
        if (intent != null) {
            try {
                this.isOpenMobileLoginPage = TextUtils.equals(intent.getStringExtra(UIBaseConstants.LoginPage.PAGE_LOGIN_TYPE), UIBaseConstants.LoginPage.PAGE_SMS_LOGIN);
                this.isOpenUserLoginPage = TextUtils.equals(intent.getStringExtra(UIBaseConstants.LoginPage.PAGE_LOGIN_TYPE), UIBaseConstants.LoginPage.PAGE_PWD_LOGIN);
                this.isFromAddAccount = intent.getBooleanExtra(LoginConstant.FORM_ADD_ACCOUNT, false);
                String stringExtra = intent.getStringExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM);
                if (!TextUtils.isEmpty(stringExtra) && (loginParam = (LoginParam) JSON.parseObject(stringExtra, LoginParam.class)) != null) {
                    this.mSource = loginParam.source;
                }
            } catch (Throwable unused) {
                UserTrackAdapter.sendUT("Page_Login", "login_params_error");
            }
        }
        this.mFragmentManager = getSupportFragmentManager();
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity
    public int getLayoutContent() {
        return C2956R.layout.aliuser_activity_frame_content;
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity
    public void initViews() {
        super.initViews();
        try {
            if (getSupportActionBar() != null) {
                if (AliUserLogin.getAppreanceExtentions() != null && !AliUserLogin.getAppreanceExtentions().isNeedToolbar()) {
                    getSupportActionBar().hide();
                }
                getSupportActionBar().setTitle("");
                if (AliUserLogin.getAppreanceExtentions() != null && !AliUserLogin.getAppreanceExtentions().isNeedLoginToolbar()) {
                    getSupportActionBar().hide();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        openFragmentByConfig(getIntent());
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity
    public boolean isShowNavIcon() {
        return AliUserLogin.getAppreanceExtentions() == null || AliUserLogin.getAppreanceExtentions().needLoginBackButton();
    }

    public void openFragmentByConfig(Intent intent) {
        if (LoginSwitch.getSwitch(LoginSwitch.OPEN_LOGIN_PAGE_WHEN_IS_LOGIN, "false")) {
            BroadCastHelper.sendLocalBroadCast(new Intent(LoginResActions.LOGIN_OPEN_ACTION));
        }
        if (DataProviderFactory.getDataProvider().useNewLoginStrategy()) {
            new CoordinatorWrapper().execute(new NewLoginPreCheckTask(this, intent), new Object[0]);
        } else {
            new CoordinatorWrapper().execute(new LoginPreCheckTask(this, intent), new Object[0]);
        }
    }

    public static class LoginPreCheckTask extends AsyncTask<Object, Void, LoginHistory> {
        private WeakReference<UserLoginActivity> activityReference;
        private Intent mIntent;

        public LoginPreCheckTask(UserLoginActivity userLoginActivity, Intent intent) {
            this.activityReference = new WeakReference<>(userLoginActivity);
            this.mIntent = intent;
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            super.onPreExecute();
            UserLoginActivity userLoginActivity = this.activityReference.get();
            if (userLoginActivity != null) {
                userLoginActivity.isFinishing();
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.AsyncTask
        public LoginHistory doInBackground(Object... objArr) {
            UserLoginActivity userLoginActivity = this.activityReference.get();
            if (userLoginActivity != null && !userLoginActivity.isFinishing()) {
                loginHistory = DataProviderFactory.getDataProvider().getMaxHistoryAccount() > 0 ? userLoginActivity.getLoginHistory(this.mIntent) : null;
                userLoginActivity.startOpenTime = System.currentTimeMillis();
                if (loginHistory != null) {
                    try {
                        if (loginHistory.accountHistory != null) {
                            userLoginActivity.checkScanFaceLoginAvailable();
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                userLoginActivity.checkGuidePageAvailable();
            }
            return loginHistory;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(LoginHistory loginHistory) {
            UserLoginActivity userLoginActivity = this.activityReference.get();
            if (userLoginActivity == null || userLoginActivity.isFinishing()) {
                return;
            }
            userLoginActivity.openFragmentByIntent(this.mIntent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LoginHistory getLoginHistory(Intent intent) {
        String stringExtra;
        LoginParam loginParam;
        List<HistoryAccount> list;
        if (this.isFromAddAccount) {
            return null;
        }
        if (intent != null) {
            try {
                stringExtra = intent.getStringExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            loginParam = !TextUtils.isEmpty(stringExtra) ? (LoginParam) JSON.parseObject(stringExtra, LoginParam.class) : null;
        }
        LoginHistory loginHistory = SecurityGuardManagerWraper.getLoginHistory();
        this.hadReadHistory = true;
        if (loginHistory == null || (list = loginHistory.accountHistory) == null || list.size() <= 0) {
            this.mHistoryAccount = null;
        } else if (loginParam != null) {
            long j = loginParam.hid;
            if (j > 0) {
                this.mHistoryAccount = SecurityGuardManagerWraper.findHistoryAccount(j);
            } else {
                int size = loginHistory.index;
                if (size < 0 || size >= loginHistory.accountHistory.size()) {
                    size = loginHistory.accountHistory.size() - 1;
                }
                this.mHistoryAccount = loginHistory.accountHistory.get(size);
            }
        }
        HistoryAccount historyAccount = this.mHistoryAccount;
        if (historyAccount != null && !TextUtils.isEmpty(historyAccount.biometricId)) {
            this.mBiometricToken = SecurityGuardManagerWraper.getFingerValue(this.mHistoryAccount.biometricId);
        }
        return loginHistory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkScanFaceLoginAvailable() {
        boolean z = false;
        this.isFaceLoginActivate = false;
        this.isFaceLoginEnvEnable = false;
        if (ServiceFactory.getService(FaceService.class) != null && this.mHistoryAccount != null && this.isFaceLoginActivate) {
            z = true;
        }
        this.mUserOpenFaceLogin = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void checkGuidePageAvailable() {
        T t;
        try {
            if (DataProviderFactory.getDataProvider().getAppInfoFromServer() && LoginStatus.askServerForGuide) {
                RpcResponse appLaunchInfo = UserLoginServiceImpl.getInstance().getAppLaunchInfo(new LoginParam());
                if (appLaunchInfo != null && (t = appLaunchInfo.returnValue) != 0) {
                    this.mOpenGuide = ((AppLaunchInfo) t).fromOversea;
                    DataProviderFactory.getDataProvider().setAppInfoFromServer(this.mOpenGuide);
                    LoginStatus.askServerForGuide = false;
                } else {
                    this.mOpenGuide = false;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            this.mOpenGuide = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void openFragmentByIntent(Intent intent) {
        boolean booleanExtra;
        boolean booleanExtra2;
        boolean booleanExtra3;
        LoginApprearanceExtensions appreanceExtentions;
        String str;
        String stringExtra;
        HistoryAccount historyAccount;
        try {
            booleanExtra = intent.getBooleanExtra(LoginConstant.FORCE_NORMAL_MODE, false);
            try {
                booleanExtra2 = intent.getBooleanExtra(LoginConstant.FORCE_NOT_FACE, false);
                try {
                    booleanExtra3 = intent.getBooleanExtra(LoginConstant.LAUNCH_PASS_GUIDE_FRAGMENT, false);
                    try {
                        intent.getBooleanExtra(LoginConstant.LAUNCH_PASS_QR_FRAGMENT, false);
                    } catch (Throwable th) {
                        th = th;
                        try {
                            th.printStackTrace();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                            return;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    booleanExtra3 = false;
                }
            } catch (Throwable th4) {
                th = th4;
                booleanExtra2 = false;
                booleanExtra3 = booleanExtra2;
                th.printStackTrace();
                appreanceExtentions = AliUserLogin.getAppreanceExtentions();
                if (appreanceExtentions == null) {
                }
                str = (String) SharedPreferencesUtil.getData(getApplicationContext(), "login_type", "");
                if (!this.isFromAddAccount) {
                    try {
                        stringExtra = intent.getStringExtra("number");
                    } catch (Throwable th5) {
                        th5.printStackTrace();
                        stringExtra = "";
                    }
                    if (TextUtils.isEmpty(stringExtra)) {
                    }
                    if (booleanExtra) {
                    }
                    if (DataProviderFactory.getDataProvider().supportRecommendLogin()) {
                        return;
                    }
                }
                if (!booleanExtra) {
                }
                TLogAdapter.m1844e(TAG, "open login activity delta = " + (System.currentTimeMillis() - this.startOpenTime));
                if (!TextUtils.equals(TokenType.FACE_LOGIN, str)) {
                }
                if (intent == null) {
                }
                if (!TextUtils.equals(LoginType.LocalLoginType.LOGIN_TYPE_ALIPAY, str)) {
                }
                goPwdOrSMSFragment(intent);
            }
        } catch (Throwable th6) {
            th = th6;
            booleanExtra = false;
            booleanExtra2 = false;
        }
        appreanceExtentions = AliUserLogin.getAppreanceExtentions();
        if (appreanceExtentions == null && appreanceExtentions.getFullyCustomizeGuideFragment() != null && this.mOpenGuide && intent != null && !booleanExtra3) {
            gotoGuideFragment(intent, appreanceExtentions);
            return;
        }
        str = (String) SharedPreferencesUtil.getData(getApplicationContext(), "login_type", "");
        if (!this.isFromAddAccount || booleanExtra || this.mHistoryAccount == null || DataProviderFactory.getDataProvider().isRecommendPageFirst()) {
            stringExtra = intent.getStringExtra("number");
            if (TextUtils.isEmpty(stringExtra) && appreanceExtentions != null && appreanceExtentions.getFullyCustomizedOneKeyLoginFragment() != null && getAuthCheck() && (intent == null || !intent.getBooleanExtra(LoginConstant.LAUNCH_SNS_TO_SMS_FRAGMENT, false))) {
                gotoOneKeyLoginFragment(intent);
                return;
            }
            if (booleanExtra && this.mHistoryAccount == null && this.mAlipayInstall && getAlipayFragment() != null) {
                goAlipayFragment(intent);
                return;
            } else if (DataProviderFactory.getDataProvider().supportRecommendLogin() && switchToRecommendLogin(intent)) {
                return;
            }
        }
        if (!booleanExtra) {
            try {
                if (getFingerFragment() != null && ServiceFactory.getService(FingerprintService.class) != null && ((FingerprintService) ServiceFactory.getService(FingerprintService.class)).isFingerprintAvailable() && (historyAccount = this.mHistoryAccount) != null && !TextUtils.isEmpty(historyAccount.biometricId) && new AES().checkValid() && !TextUtils.isEmpty(this.mBiometricToken) && getFingerFragment() != null) {
                    gotoFingerPage(intent);
                    return;
                }
            } catch (Throwable th7) {
                try {
                    UserTrackAdapter.sendUT("CheckValidException1", th7.getLocalizedMessage());
                    TLogAdapter.m1846e(TAG, th7);
                } catch (Throwable th8) {
                    th8.printStackTrace();
                }
                this.mBiometricToken = "";
                VerifyApi.invalidAll();
            }
        }
        TLogAdapter.m1844e(TAG, "open login activity delta = " + (System.currentTimeMillis() - this.startOpenTime));
        if (!TextUtils.equals(TokenType.FACE_LOGIN, str) && DataProviderFactory.getDataProvider().supportFaceLogin() && this.mHistoryAccount != null && intent != null && !booleanExtra2 && !booleanExtra && appreanceExtentions != null && getFaceLoginFragment(appreanceExtentions) != null) {
            this.isFaceLoginEnvEnable = true;
            goFaceFragment(intent);
            return;
        }
        if (intent == null && intent.getBooleanExtra(LoginConstant.LAUNCH_SNS_TO_SMS_FRAGMENT, false)) {
            gotoSNS_to_SMSFragment(intent);
            return;
        }
        if (!TextUtils.equals(LoginType.LocalLoginType.LOGIN_TYPE_ALIPAY, str) && !booleanExtra && this.mAlipayInstall && getAlipayHistoryFragment() != null) {
            goAlipayHistory(intent);
        } else {
            goPwdOrSMSFragment(intent);
        }
    }

    public Class<?> getFaceLoginFragment(LoginApprearanceExtensions loginApprearanceExtensions) {
        return loginApprearanceExtensions.getFullyCustomizedFaceLoginFragment();
    }

    public void goPwdOrSMSFragment(Intent intent) {
        TLogAdapter.m1843d(TAG, "goPwdOrSMSFragment() called with: intent = [" + intent + "]");
        String str = (String) SharedPreferencesUtil.getData(getApplicationContext(), "login_type", "");
        if (DataProviderFactory.getDataProvider().isShowHistoryFragment() && this.mHistoryAccount != null) {
            if (this.isOpenMobileLoginPage && DataProviderFactory.getDataProvider().supportMobileLogin()) {
                if (TextUtils.isEmpty(this.mHistoryAccount.loginPhone)) {
                    intent.putExtra(LoginConstant.FORCE_NORMAL_MODE, true);
                }
                gotoHistorySmsLoginPage(intent);
                return;
            }
            if ((this.isOpenUserLoginPage || DataProviderFactory.getDataProvider().alwaysPwdLoginPriority()) && DataProviderFactory.getDataProvider().supportPwdLogin()) {
                if (this.mHistoryAccount.hasPwd != 1) {
                    intent.putExtra(LoginConstant.FORCE_NORMAL_MODE, true);
                }
                gotoPwdLoginFragment(intent);
                return;
            }
            if (DataProviderFactory.getDataProvider().alwaysSMSLoginPriority() && DataProviderFactory.getDataProvider().supportMobileLogin()) {
                gotoMobileLoginFragment(intent);
                return;
            }
            if ((TextUtils.equals(this.mHistoryAccount.loginType, LoginType.ServerLoginType.SMSLogin.getType()) || TextUtils.equals(this.mHistoryAccount.loginAccount, LoginType.ServerLoginType.SimLogin.getType())) && DataProviderFactory.getDataProvider().supportMobileLogin()) {
                gotoHistorySmsLoginPage(intent);
                return;
            }
            if (TextUtils.equals(this.mHistoryAccount.loginType, LoginType.ServerLoginType.PasswordLogin.getType()) && DataProviderFactory.getDataProvider().supportPwdLogin()) {
                if (this.mHistoryAccount.hasPwd != 1) {
                    intent.putExtra(LoginConstant.FORCE_NORMAL_MODE, true);
                }
                gotoPwdLoginFragment(intent);
                return;
            } else {
                if (DataProviderFactory.getDataProvider().isSmsLoginPriority() && !TextUtils.isEmpty(this.mHistoryAccount.loginPhone) && DataProviderFactory.getDataProvider().supportMobileLogin()) {
                    gotoMobileLoginFragment(intent);
                    return;
                }
                if ((this.mHistoryAccount.hasPwd == 0 && DataProviderFactory.getDataProvider().supportMobileLogin()) || (DataProviderFactory.getDataProvider().supportMobileLogin() && !DataProviderFactory.getDataProvider().supportPwdLogin())) {
                    gotoMobileLoginFragment(intent);
                    return;
                }
                if (this.mHistoryAccount.hasPwd != 1) {
                    intent.putExtra(LoginConstant.FORCE_NORMAL_MODE, true);
                }
                gotoPwdLoginFragment(intent);
                return;
            }
        }
        if (this.isOpenMobileLoginPage && DataProviderFactory.getDataProvider().supportMobileLogin()) {
            gotoMobileLoginFragment(intent);
            return;
        }
        if (this.isOpenUserLoginPage && DataProviderFactory.getDataProvider().supportPwdLogin()) {
            gotoPwdLoginFragment(intent);
            return;
        }
        if (DataProviderFactory.getDataProvider().alwaysPwdLoginPriority() && DataProviderFactory.getDataProvider().supportPwdLogin()) {
            gotoPwdLoginFragment(intent);
            return;
        }
        if (DataProviderFactory.getDataProvider().alwaysSMSLoginPriority() && DataProviderFactory.getDataProvider().supportMobileLogin()) {
            gotoMobileLoginFragment(intent);
            return;
        }
        if (TextUtils.equals(str, LoginType.ServerLoginType.PasswordLogin.getType()) && DataProviderFactory.getDataProvider().supportPwdLogin()) {
            gotoPwdLoginFragment(intent);
            return;
        }
        if (TextUtils.equals(str, LoginType.ServerLoginType.SMSLogin.getType()) && DataProviderFactory.getDataProvider().supportMobileLogin()) {
            gotoMobileLoginFragment(intent);
            return;
        }
        if (DataProviderFactory.getDataProvider().isSmsLoginPriority() && DataProviderFactory.getDataProvider().supportMobileLogin()) {
            gotoMobileLoginFragment(intent);
            return;
        }
        if (!TextUtils.isEmpty(SessionManager.getInstance(getApplicationContext()).getOldUserId()) && DataProviderFactory.getDataProvider().supportPwdLogin()) {
            gotoPwdLoginFragment(intent);
        } else if (DataProviderFactory.getDataProvider().isSmsLoginPriority() && DataProviderFactory.getDataProvider().supportMobileLogin()) {
            gotoMobileLoginFragment(intent);
        } else {
            gotoPwdLoginFragment(intent);
        }
    }

    public void gotoHistorySmsLoginPage(Intent intent) {
        LoginApprearanceExtensions appreanceExtentions;
        try {
            if (LoginSwitch.isInABTestRegion(LoginSwitch.ONEKEY_LOGIN_HISTORY_PERCENT, 10000) && (appreanceExtentions = AliUserLogin.getAppreanceExtentions()) != null && appreanceExtentions.getFullyCustomizedOneKeyLoginHistoryFragment() != null && ServiceFactory.getService(NumberAuthService.class) != null) {
                String str = this.mHistoryAccount.loginPhone;
                if (DataProviderFactory.getDataProvider().historySecurityMobileCanLogin()) {
                    str = this.mHistoryAccount.mobile;
                }
                if (!TextUtils.isEmpty(str)) {
                    String str2 = ((NumberAuthService) ServiceFactory.getService(NumberAuthService.class)).getAuthInfoMap().get("number");
                    if (!TextUtils.isEmpty(str2) && str2.length() > 7 && str.endsWith(str2.substring(str2.lastIndexOf(AtomString.ATOM__star_) + 1))) {
                        Fragment fragment = (Fragment) appreanceExtentions.getFullyCustomizedOneKeyLoginHistoryFragment().newInstance();
                        fragment.setArguments(intent.getExtras());
                        UserTrackAdapter.sendUT("history_sim", getProperty(intent));
                        addFragment(intent, fragment, FragmentConstant.ONE_KEY_LOGIN_HISTORY_FRAGMENT_TAG);
                        return;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        gotoMobileLoginFragment(intent);
    }

    public void gotoOneKeyLoginFragment(Intent intent) {
        try {
            Fragment fragment = (Fragment) getOneKeyLoginFragment(AliUserLogin.getAppreanceExtentions()).newInstance();
            fragment.setArguments(intent.getExtras());
            UserTrackAdapter.sendUT("sim", getProperty(intent));
            addFragment(intent, fragment, FragmentConstant.ONE_KEY_LOGIN_FRAGMENT_TAG);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Class<?> getOneKeyLoginFragment(LoginApprearanceExtensions loginApprearanceExtensions) {
        return loginApprearanceExtensions.getFullyCustomizedOneKeyLoginFragment();
    }

    private void gotoGuideFragment(Intent intent, LoginApprearanceExtensions loginApprearanceExtensions) {
        try {
            Fragment fragment = (Fragment) loginApprearanceExtensions.getFullyCustomizeGuideFragment().newInstance();
            if (intent != null) {
                fragment.setArguments(intent.getExtras());
            }
            addFragment(intent, fragment, FragmentConstant.GUIDE_FRAGMENT_TAG);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void goFaceFragment(Intent intent) {
        try {
            Fragment fragment = (Fragment) getFaceLoginFragment(AliUserLogin.getAppreanceExtentions()).newInstance();
            if (intent != null) {
                fragment.setArguments(intent.getExtras());
            }
            addFragment(intent, fragment, FragmentConstant.FACE_LOGIN_FRAGMENT_TAG);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005b A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:29:0x005b, B:39:0x0074, B:41:0x0082, B:44:0x008e, B:46:0x0097, B:51:0x00a7, B:53:0x00ab, B:55:0x00b5, B:62:0x00cf, B:64:0x00e1, B:65:0x00ef, B:58:0x00c2, B:43:0x0089, B:34:0x0063, B:36:0x006d, B:27:0x0055), top: B:69:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063 A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:29:0x005b, B:39:0x0074, B:41:0x0082, B:44:0x008e, B:46:0x0097, B:51:0x00a7, B:53:0x00ab, B:55:0x00b5, B:62:0x00cf, B:64:0x00e1, B:65:0x00ef, B:58:0x00c2, B:43:0x0089, B:34:0x0063, B:36:0x006d, B:27:0x0055), top: B:69:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0082 A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:29:0x005b, B:39:0x0074, B:41:0x0082, B:44:0x008e, B:46:0x0097, B:51:0x00a7, B:53:0x00ab, B:55:0x00b5, B:62:0x00cf, B:64:0x00e1, B:65:0x00ef, B:58:0x00c2, B:43:0x0089, B:34:0x0063, B:36:0x006d, B:27:0x0055), top: B:69:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0089 A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:29:0x005b, B:39:0x0074, B:41:0x0082, B:44:0x008e, B:46:0x0097, B:51:0x00a7, B:53:0x00ab, B:55:0x00b5, B:62:0x00cf, B:64:0x00e1, B:65:0x00ef, B:58:0x00c2, B:43:0x0089, B:34:0x0063, B:36:0x006d, B:27:0x0055), top: B:69:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0097 A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:29:0x005b, B:39:0x0074, B:41:0x0082, B:44:0x008e, B:46:0x0097, B:51:0x00a7, B:53:0x00ab, B:55:0x00b5, B:62:0x00cf, B:64:0x00e1, B:65:0x00ef, B:58:0x00c2, B:43:0x0089, B:34:0x0063, B:36:0x006d, B:27:0x0055), top: B:69:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ab A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:29:0x005b, B:39:0x0074, B:41:0x0082, B:44:0x008e, B:46:0x0097, B:51:0x00a7, B:53:0x00ab, B:55:0x00b5, B:62:0x00cf, B:64:0x00e1, B:65:0x00ef, B:58:0x00c2, B:43:0x0089, B:34:0x0063, B:36:0x006d, B:27:0x0055), top: B:69:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e1 A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:29:0x005b, B:39:0x0074, B:41:0x0082, B:44:0x008e, B:46:0x0097, B:51:0x00a7, B:53:0x00ab, B:55:0x00b5, B:62:0x00cf, B:64:0x00e1, B:65:0x00ef, B:58:0x00c2, B:43:0x0089, B:34:0x0063, B:36:0x006d, B:27:0x0055), top: B:69:0x0055 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void gotoMobileLoginFragment(Intent intent) {
        String stringExtra;
        String stringExtra2;
        boolean booleanExtra;
        boolean booleanExtra2;
        boolean booleanExtra3;
        boolean booleanExtra4;
        Fragment mobileFragment;
        String stringExtra3 = "";
        try {
            booleanExtra = intent.getBooleanExtra(LoginConstant.FORCE_NORMAL_MODE, false);
            try {
                stringExtra = intent.getStringExtra("account");
                try {
                    stringExtra2 = intent.getStringExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM);
                    try {
                        booleanExtra2 = intent.getBooleanExtra(UIBaseConstants.UT_FROM_REGIST_KEY, false);
                    } catch (Throwable th) {
                        th = th;
                        booleanExtra2 = false;
                        booleanExtra3 = booleanExtra2;
                        booleanExtra4 = booleanExtra3;
                        try {
                            th.printStackTrace();
                            boolean z = booleanExtra3;
                            boolean z2 = booleanExtra4;
                            if (booleanExtra) {
                                if (DataProviderFactory.getDataProvider().supportRecommendLogin()) {
                                    return;
                                }
                            }
                            LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
                            if (DataProviderFactory.getDataProvider().supportTwoStepMobileLogin()) {
                            }
                            Fragment fragment = mobileFragment;
                            Bundle bundle = new Bundle();
                            if (this.mHistoryAccount == null) {
                            }
                            bundle.putBoolean("check", z2);
                            bundle.putBoolean(LoginConstant.FORCE_NORMAL_MODE, z);
                            bundle.putString("account", stringExtra);
                            bundle.putBoolean("autoSendSms", z);
                            if (!TextUtils.isEmpty(stringExtra2)) {
                            }
                            bundle.putString(LoginConstant.OUTTER_EXT_JSON, stringExtra3);
                            fragment.setArguments(bundle);
                            addFragment(intent, fragment, FragmentConstant.MOBILE_LOGIN_FRAGMENT_TAG);
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    stringExtra2 = "";
                }
            } catch (Throwable th3) {
                th = th3;
                stringExtra = "";
                stringExtra2 = stringExtra;
            }
            try {
                booleanExtra3 = intent.getBooleanExtra("autoSendSms", false);
                try {
                    booleanExtra4 = intent.getBooleanExtra("check", false);
                    try {
                        stringExtra3 = intent.getStringExtra(LoginConstant.OUTTER_EXT_JSON);
                    } catch (Throwable th4) {
                        th = th4;
                        th.printStackTrace();
                    }
                } catch (Throwable th5) {
                    th = th5;
                    booleanExtra4 = false;
                }
            } catch (Throwable th6) {
                th = th6;
                booleanExtra3 = false;
                booleanExtra4 = booleanExtra3;
                th.printStackTrace();
                boolean z3 = booleanExtra3;
                boolean z22 = booleanExtra4;
                if (booleanExtra) {
                }
                LoginApprearanceExtensions appreanceExtentions2 = AliUserLogin.getAppreanceExtentions();
                if (DataProviderFactory.getDataProvider().supportTwoStepMobileLogin()) {
                }
                Fragment fragment2 = mobileFragment;
                Bundle bundle2 = new Bundle();
                if (this.mHistoryAccount == null) {
                }
                bundle2.putBoolean("check", z22);
                bundle2.putBoolean(LoginConstant.FORCE_NORMAL_MODE, z);
                bundle2.putString("account", stringExtra);
                bundle2.putBoolean("autoSendSms", z3);
                if (!TextUtils.isEmpty(stringExtra2)) {
                }
                bundle2.putString(LoginConstant.OUTTER_EXT_JSON, stringExtra3);
                fragment2.setArguments(bundle2);
                addFragment(intent, fragment2, FragmentConstant.MOBILE_LOGIN_FRAGMENT_TAG);
            }
        } catch (Throwable th7) {
            th = th7;
            stringExtra = "";
            stringExtra2 = stringExtra;
            booleanExtra = false;
            booleanExtra2 = false;
        }
        boolean z32 = booleanExtra3;
        boolean z222 = booleanExtra4;
        if (booleanExtra || this.mHistoryAccount == null) {
            if (DataProviderFactory.getDataProvider().supportRecommendLogin() && switchToRecommendLogin(intent)) {
                return;
            }
        }
        LoginApprearanceExtensions appreanceExtentions22 = AliUserLogin.getAppreanceExtentions();
        if (DataProviderFactory.getDataProvider().supportTwoStepMobileLogin()) {
            mobileFragment = getTwoStepMobileFragment(appreanceExtentions22);
        } else {
            mobileFragment = getMobileFragment(appreanceExtentions22);
        }
        Fragment fragment22 = mobileFragment;
        Bundle bundle22 = new Bundle();
        boolean z4 = (this.mHistoryAccount == null || ((DataProviderFactory.getDataProvider().historySecurityMobileCanLogin() || !TextUtils.isEmpty(this.mHistoryAccount.loginPhone)) && !TextUtils.isEmpty(this.mHistoryAccount.mobile))) ? booleanExtra || !DataProviderFactory.getDataProvider().isShowHistoryFragment() : true;
        bundle22.putBoolean("check", z222);
        bundle22.putBoolean(LoginConstant.FORCE_NORMAL_MODE, z4);
        bundle22.putString("account", stringExtra);
        bundle22.putBoolean("autoSendSms", z32);
        if (!TextUtils.isEmpty(stringExtra2)) {
            bundle22.putBoolean(UIBaseConstants.UT_FROM_REGIST_KEY, booleanExtra2);
            bundle22.putLong("startTime", this.startTime);
            bundle22.putString(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, stringExtra2);
        }
        bundle22.putString(LoginConstant.OUTTER_EXT_JSON, stringExtra3);
        fragment22.setArguments(bundle22);
        addFragment(intent, fragment22, FragmentConstant.MOBILE_LOGIN_FRAGMENT_TAG);
    }

    public Fragment getMobileFragment(LoginApprearanceExtensions loginApprearanceExtensions) throws IllegalAccessException, InstantiationException {
        if (loginApprearanceExtensions != null && loginApprearanceExtensions.getFullyCustomizeMobileLoginFragment() != null) {
            return (Fragment) loginApprearanceExtensions.getFullyCustomizeMobileLoginFragment().newInstance();
        }
        return new AliUserMobileLoginFragment();
    }

    public Fragment getTwoStepMobileFragment(LoginApprearanceExtensions loginApprearanceExtensions) throws IllegalAccessException, InstantiationException {
        if (loginApprearanceExtensions != null && loginApprearanceExtensions.getFullyCustomizeTwoStepMobileLoginFragment() != null) {
            return (Fragment) loginApprearanceExtensions.getFullyCustomizeTwoStepMobileLoginFragment().newInstance();
        }
        return new AliUserTwoStepMobileLoginFragment();
    }

    public Fragment getUserLoginFragment() throws IllegalAccessException, InstantiationException {
        LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
        if (appreanceExtentions != null && appreanceExtentions.getFullyCustomizeLoginFragment() != null) {
            return (Fragment) appreanceExtentions.getFullyCustomizeLoginFragment().newInstance();
        }
        return new AliUserLoginFragment();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0057 A[Catch: Exception -> 0x0055, TryCatch #3 {Exception -> 0x0055, blocks: (B:22:0x0050, B:32:0x0068, B:34:0x0075, B:39:0x0085, B:41:0x0089, B:45:0x0092, B:47:0x00a4, B:48:0x00b2, B:27:0x0057, B:29:0x0061, B:20:0x0048), top: B:58:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a4 A[Catch: Exception -> 0x0055, TryCatch #3 {Exception -> 0x0055, blocks: (B:22:0x0050, B:32:0x0068, B:34:0x0075, B:39:0x0085, B:41:0x0089, B:45:0x0092, B:47:0x00a4, B:48:0x00b2, B:27:0x0057, B:29:0x0061, B:20:0x0048), top: B:58:0x0048 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void gotoPwdLoginFragment(Intent intent) {
        Throwable th;
        String str;
        boolean booleanExtra;
        boolean booleanExtra2;
        int intExtra;
        String stringExtra;
        boolean booleanExtra3;
        String stringExtra2 = "";
        try {
            booleanExtra = intent.getBooleanExtra(LoginConstant.FORCE_NORMAL_MODE, false);
        } catch (Throwable th2) {
            th = th2;
            str = "";
            booleanExtra = false;
            booleanExtra2 = false;
        }
        try {
            stringExtra = intent.getStringExtra("account");
            try {
                stringExtra2 = intent.getStringExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM);
                booleanExtra2 = intent.getBooleanExtra(UIBaseConstants.UT_FROM_REGIST_KEY, false);
                try {
                    intExtra = intent.getIntExtra("defaultTab", 0);
                } catch (Throwable th3) {
                    th = th3;
                    intExtra = 0;
                }
            } catch (Throwable th4) {
                th = th4;
                booleanExtra2 = false;
                intExtra = 0;
            }
        } catch (Throwable th5) {
            th = th5;
            str = "";
            booleanExtra2 = false;
            intExtra = booleanExtra2;
            try {
                th.printStackTrace();
                stringExtra = stringExtra2;
                stringExtra2 = str;
                booleanExtra3 = false;
                if (!booleanExtra) {
                    if (DataProviderFactory.getDataProvider().supportRecommendLogin()) {
                        return;
                    }
                }
                Fragment userLoginFragment = getUserLoginFragment();
                Bundle bundle = new Bundle();
                if (booleanExtra) {
                }
                HistoryAccount historyAccount = this.mHistoryAccount;
                if (historyAccount == null) {
                }
                bundle.putBoolean("check", booleanExtra3);
                bundle.putBoolean(LoginConstant.FORCE_NORMAL_MODE, z);
                bundle.putInt("defaultTab", intExtra);
                bundle.putString("account", stringExtra);
                if (!TextUtils.isEmpty(stringExtra2)) {
                }
                userLoginFragment.setArguments(bundle);
                addFragment(intent, userLoginFragment, FragmentConstant.PWD_LOGIN_FRAGMENT_TAG);
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        try {
            booleanExtra3 = intent.getBooleanExtra("check", false);
        } catch (Throwable th6) {
            th = th6;
            th = th;
            str = stringExtra2;
            stringExtra2 = stringExtra;
            th.printStackTrace();
            stringExtra = stringExtra2;
            stringExtra2 = str;
            booleanExtra3 = false;
        }
        if (!booleanExtra || this.mHistoryAccount == null) {
            if (DataProviderFactory.getDataProvider().supportRecommendLogin() && switchToRecommendLogin(intent)) {
                return;
            }
        }
        Fragment userLoginFragment2 = getUserLoginFragment();
        Bundle bundle2 = new Bundle();
        boolean z = (booleanExtra && DataProviderFactory.getDataProvider().isShowHistoryFragment()) ? false : true;
        HistoryAccount historyAccount2 = this.mHistoryAccount;
        boolean z2 = (historyAccount2 == null && historyAccount2.hasPwd == 0) ? true : z;
        bundle2.putBoolean("check", booleanExtra3);
        bundle2.putBoolean(LoginConstant.FORCE_NORMAL_MODE, z2);
        bundle2.putInt("defaultTab", intExtra);
        bundle2.putString("account", stringExtra);
        if (!TextUtils.isEmpty(stringExtra2)) {
            bundle2.putBoolean(UIBaseConstants.UT_FROM_REGIST_KEY, booleanExtra2);
            bundle2.putLong("startTime", this.startTime);
            bundle2.putString(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, stringExtra2);
        }
        userLoginFragment2.setArguments(bundle2);
        addFragment(intent, userLoginFragment2, FragmentConstant.PWD_LOGIN_FRAGMENT_TAG);
    }

    public boolean switchToRecommendLogin(Intent intent) {
        try {
            LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
            if (appreanceExtentions == null || appreanceExtentions.getFullyCustomizedRecommendLoginFragment() == null) {
                return false;
            }
            Fragment fragment = (Fragment) appreanceExtentions.getFullyCustomizedRecommendLoginFragment().newInstance();
            fragment.setArguments(intent.getExtras());
            addFragment(intent, fragment, FragmentConstant.RECOMMEND_LOGIN_FRAGMENT_TAG);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean gotoQrcodeFragment(Intent intent) {
        try {
            LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
            if (appreanceExtentions == null || appreanceExtentions.getFullyCustomizedQrcodeFragment() == null) {
                return false;
            }
            Fragment fragment = (Fragment) appreanceExtentions.getFullyCustomizedQrcodeFragment().newInstance();
            fragment.setArguments(intent.getExtras());
            addFragment(intent, fragment, FragmentConstant.QRCODE_LOGIN_FRAGMENT_TAG);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public void gotoCheckAuthFragment(Intent intent) {
        String stringExtra = "";
        try {
            try {
                stringExtra = intent.getStringExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
            Fragment fragment = (appreanceExtentions == null || appreanceExtentions.getFullyCustomizedAuthCheckFragment() == null) ? null : (Fragment) appreanceExtentions.getFullyCustomizedAuthFragment().newInstance();
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(stringExtra)) {
                bundle.putString(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, stringExtra);
            }
            if (fragment != null) {
                fragment.setArguments(bundle);
                addFragment(intent, fragment, FragmentConstant.PWD_AUTH_WITH_FIXED_NICK);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void goToSMSVerificationPage(Intent intent) {
        try {
            Fragment sMSVerificationFragment = getSMSVerificationFragment();
            sMSVerificationFragment.setArguments(intent.getExtras());
            Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag(FragmentConstant.LOGIN_SMSCODE_FRAGMENT_TAG);
            if (fragmentFindFragmentByTag != null) {
                this.mFragmentManager.beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
            }
            this.mCurrentFragmentTag = FragmentConstant.LOGIN_SMSCODE_FRAGMENT_TAG;
            this.mFragmentManager.beginTransaction().replace(C2956R.id.aliuser_content_frame, sMSVerificationFragment, FragmentConstant.LOGIN_SMSCODE_FRAGMENT_TAG).addToBackStack(null).commitAllowingStateLoss();
            this.mFragmentManager.beginTransaction().show(sMSVerificationFragment).commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Fragment getSMSVerificationFragment() throws IllegalAccessException, InstantiationException {
        LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
        if (appreanceExtentions != null && appreanceExtentions.getFullyCustomizedLoginSmsCodeFragment() != null) {
            return (Fragment) appreanceExtentions.getFullyCustomizedLoginSmsCodeFragment().newInstance();
        }
        return new AliUserSMSLoginVerificationFragment();
    }

    public AliUserLoginFragment gotoLoginFragmentFromGuide(Intent intent) {
        Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag(FragmentConstant.GUIDE_FRAGMENT_TAG);
        if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isVisible()) {
            this.mFragmentManager.beginTransaction().hide(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        gotoPwdLoginFragment(intent);
        this.mFragmentManager.executePendingTransactions();
        Fragment fragmentFindFragmentByTag2 = this.mFragmentManager.findFragmentByTag("aliuser_login");
        if (fragmentFindFragmentByTag2 instanceof AliUserLoginFragment) {
            return (AliUserLoginFragment) fragmentFindFragmentByTag2;
        }
        return null;
    }

    public void gotoFastRegOrLoginBind(Intent intent) {
        String stringExtra = "";
        try {
            try {
                stringExtra = intent.getStringExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
            Fragment fragment = (appreanceExtentions == null || appreanceExtentions.getFullyCustomizedAuthCheckFragment() == null) ? null : (Fragment) appreanceExtentions.getFullyCustomizedSNSChooseFragment().newInstance();
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(stringExtra)) {
                bundle.putString(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, stringExtra);
            }
            if (fragment != null) {
                fragment.setArguments(bundle);
                addFragment(intent, fragment, FragmentConstant.SNS_FAST_REG_OR_LOGIN_BIND);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Fragment gotoAuthCheckFragmentFromGuide(Intent intent) {
        Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag(FragmentConstant.GUIDE_FRAGMENT_TAG);
        if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isVisible()) {
            this.mFragmentManager.beginTransaction().hide(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        gotoCheckAuthFragment(intent);
        this.mFragmentManager.executePendingTransactions();
        return this.mFragmentManager.findFragmentByTag(FragmentConstant.PWD_AUTH_WITH_FIXED_NICK);
    }

    public void gotoSNS_to_SMSFragment(Intent intent) {
        boolean z;
        Fragment fragment;
        try {
            Bundle bundle = new Bundle();
            LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
            if (intent == null || TextUtils.isEmpty(intent.getStringExtra("number")) || TextUtils.isEmpty(intent.getStringExtra("protocolName")) || TextUtils.isEmpty("protocolURL")) {
                z = false;
            } else {
                UserTrackAdapter.sendUT("SNS_AUTH_MASK_SUCCESS");
                TLogAdapter.m1843d(TAG, "gotoSNS_to_SMSFragment: 支持 supportOneKey");
                z = true;
            }
            if (appreanceExtentions != null && appreanceExtentions.getFullyCustomizedSNSToSMSOneKeyLoginFragment() != null && z) {
                fragment = (Fragment) appreanceExtentions.getFullyCustomizedSNSToSMSOneKeyLoginFragment().newInstance();
                bundle.putString("number", intent.getStringExtra("number"));
                bundle.putString("protocolName", intent.getStringExtra("protocolName"));
                bundle.putString("protocolURL", intent.getStringExtra("protocolURL"));
            } else {
                fragment = (appreanceExtentions == null || appreanceExtentions.getFullyCustomizedSNSToSMSLoginFragment() == null) ? null : (Fragment) appreanceExtentions.getFullyCustomizedSNSToSMSLoginFragment().newInstance();
            }
            if (fragment == null) {
                TLogAdapter.m1844e(TAG, "you must custom SNS2SMSFragment");
                return;
            }
            TLogAdapter.m1843d(TAG, "gotoSNS_to_SMSFragment, fragment class: " + fragment.getClass().getName());
            bundle.putBoolean(LoginConstant.FORCE_NORMAL_MODE, true);
            if (!TextUtils.isEmpty(intent.getStringExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM))) {
                bundle.putString(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, intent.getStringExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM));
            }
            fragment.setArguments(bundle);
            addFragment(intent, fragment, FragmentConstant.SNS_TO_SMS_LOGIN_FRAGMENT_TAG);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addFragment(Intent intent, Fragment fragment, String str) {
        hideAllFragment();
        Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag(str);
        if (fragmentFindFragmentByTag != null) {
            this.mFragmentManager.beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        this.mFragmentManager.beginTransaction().add(C2956R.id.aliuser_content_frame, fragment, str).commitAllowingStateLoss();
        this.mFragmentManager.beginTransaction().show(fragment).commitAllowingStateLoss();
        this.mCurrentFragmentTag = str;
    }

    public void hideAllFragment() {
        List<String> fragmentTagList = FragmentConstant.getFragmentTagList();
        if (fragmentTagList != null) {
            Iterator<String> it = fragmentTagList.iterator();
            while (it.hasNext()) {
                Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag(it.next());
                if (fragmentFindFragmentByTag != null) {
                    this.mFragmentManager.beginTransaction().hide(fragmentFindFragmentByTag).commitAllowingStateLoss();
                }
            }
        }
    }

    private void sendCancelBroadcast() {
        BroadCastHelper.sendLocalBroadCast(new Intent(Constants.RESET_LOGIN_STATUS));
    }

    public void finishCurrentAndNotify() {
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null && !fragmentManager.isDestroyed()) {
            LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
            if (appreanceExtentions != null && appreanceExtentions.getFullyCustomizeGuideFragment() != null && this.supportTaobaoOrAlipay && !TextUtils.equals(this.mCurrentFragmentTag, FragmentConstant.GUIDE_FRAGMENT_TAG) && this.mOpenGuide) {
                gotoGuideFragment(null, AliUserLogin.getAppreanceExtentions());
                return;
            }
            Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag(this.mCurrentFragmentTag);
            if ((fragmentFindFragmentByTag instanceof BaseFragment) && ((BaseFragment) fragmentFindFragmentByTag).onBackPressed()) {
                return;
            }
        }
        doFinishThing();
    }

    public void doFinishThing() {
        BroadCastHelper.sendLocalBroadCast(new Intent(LoginResActions.LOGIN_CANCEL_ACTION));
        try {
            if (isFinishing()) {
                return;
            }
            UserTrackAdapter.sendUT(getPageName(), "handle_login_close_page");
            finish();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        fragmentOnActivityResult(i, i2, intent);
    }

    public void fragmentOnActivityResult(int i, int i2, Intent intent) {
        Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag(this.mCurrentFragmentTag);
        if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isVisible()) {
            return;
        }
        fragmentFindFragmentByTag.onActivityResult(i, i2, intent);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity
    public void finishWhenLoginSuccess() {
        if (AliUserLogin.getLoginFilter(SessionManager.getInstance(getApplicationContext()).getLoginSite()) != null) {
            AliUserLogin.getLoginFilter(SessionManager.getInstance(getApplicationContext()).getLoginSite()).onLoginSuccess(this, new LoginFilterCallback() { // from class: com.ali.user.mobile.login.ui.UserLoginActivity.1
                @Override // com.ali.user.mobile.filter.LoginFilterCallback
                public void onSuccess() {
                    UserLoginActivity.this.runOnUiThread(new Runnable() { // from class: com.ali.user.mobile.login.ui.UserLoginActivity.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            UserLoginActivity.this.finish();
                        }
                    });
                }

                @Override // com.ali.user.mobile.filter.LoginFilterCallback
                public void onFail(int i, Map<String, String> map) {
                    UserLoginActivity.this.runOnUiThread(new Runnable() { // from class: com.ali.user.mobile.login.ui.UserLoginActivity.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            UserLoginActivity.this.finish();
                        }
                    });
                }
            });
        } else {
            finish();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        TBS$Page.buttonClicked("Button_back");
        finishCurrentAndNotify();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        try {
            super.onStart();
        } catch (Throwable th) {
            th.printStackTrace();
            finish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        try {
            callPageDisAppear();
            super.onPause();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void callPageDisAppear() {
        UserTrackAdapter.pageDisAppear(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        try {
            super.onStop();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (AliUserLogin.getAppreanceExtentions() == null || AliUserLogin.getAppreanceExtentions().getActivityExitAnimation() <= 0) {
            return;
        }
        overridePendingTransition(0, AliUserLogin.getAppreanceExtentions().getActivityExitAnimation());
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        try {
            sendCancelBroadcast();
            this.mFragmentManager = null;
            this.hadReadHistory = false;
            this.mHistoryAccount = null;
            super.onDestroy();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static class NewLoginPreCheckTask extends AsyncTask<Object, Void, LoginHistory> {
        private WeakReference<UserLoginActivity> activityReference;
        private Intent mIntent;

        public NewLoginPreCheckTask(UserLoginActivity userLoginActivity, Intent intent) {
            this.activityReference = new WeakReference<>(userLoginActivity);
            this.mIntent = intent;
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            super.onPreExecute();
            UserLoginActivity userLoginActivity = this.activityReference.get();
            if (userLoginActivity == null || userLoginActivity.isFinishing()) {
                return;
            }
            userLoginActivity.showProgress("");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.AsyncTask
        public LoginHistory doInBackground(Object... objArr) {
            List<HistoryAccount> list;
            UserLoginActivity userLoginActivity = this.activityReference.get();
            if (userLoginActivity == null || userLoginActivity.isFinishing()) {
                return null;
            }
            LoginHistory loginHistory = userLoginActivity.getLoginHistory(this.mIntent);
            userLoginActivity.startOpenTime = System.currentTimeMillis();
            try {
                try {
                    Class<?> cls = Class.forName("com.taobao.login4android.activity.auth.AlipayAuth");
                    userLoginActivity.mAlipayInstall = ((Boolean) ReflectionHelper.invokeMethod(cls, cls.getDeclaredMethod("isSupportAlipay", Activity.class), userLoginActivity)).booleanValue();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            if (!LoginSwitch.isInABTestRegion(LoginSwitch.NEW_USER_CALL_APP_LAUNCH, -1) || (loginHistory != null && (list = loginHistory.accountHistory) != null && list.size() != 0)) {
                userLoginActivity.getOpenPageStrategy(this.mIntent);
                return loginHistory;
            }
            TLogAdapter.m1844e(UserLoginActivity.TAG, "new user do not call app launch.");
            return loginHistory;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(LoginHistory loginHistory) {
            UserLoginActivity userLoginActivity = this.activityReference.get();
            if (userLoginActivity == null || userLoginActivity.isFinishing()) {
                return;
            }
            userLoginActivity.dismissProgressDialog();
            try {
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (!this.mIntent.getBooleanExtra(LoginConstant.FORCE_NORMAL_MODE, false)) {
                if (userLoginActivity.openFragmentByAppLaunch(this.mIntent)) {
                    return;
                }
            }
            userLoginActivity.openFragmentByIntent(this.mIntent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean openFragmentByAppLaunch(Intent intent) {
        T t;
        AppLaunchInfoResponseData appLaunchInfoResponseData = this.fireAppLaunchRes;
        if (appLaunchInfoResponseData != null && (t = appLaunchInfoResponseData.returnValue) != 0 && ((AppLaunchInfo) t).sortedRecommendLoginTypes != null) {
            List<String> list = ((AppLaunchInfo) t).sortedRecommendLoginTypes;
            if (((AppLaunchInfo) t).loginValidators != null) {
                this.isFaceLoginActivate = ((AppLaunchInfo) t).loginValidators.verify;
                this.isFaceLoginEnvEnable = ((AppLaunchInfo) t).loginValidators.preCheckVerify;
            }
            this.isMobileAvailable = ((AppLaunchInfo) t).mobileAvailable;
            if (((AppLaunchInfo) t).testValue != null) {
                this.mShowRegTV = ((AppLaunchInfo) t).testValue.isRegOpen;
            }
            if (((AppLaunchInfo) t).userNotFound && this.mHistoryAccount != null) {
                UserTrackAdapter.sendUT("userNotFound");
                SecurityGuardManagerWraper.removeSessionModelFromFile(String.valueOf(this.mHistoryAccount.userId));
                SecurityGuardManagerWraper.removeHistoryAccount(SecurityGuardManagerWraper.findHistoryAccount(this.mHistoryAccount.userId));
                this.mHistoryAccount = null;
            }
            boolean z = ((AppLaunchInfo) this.fireAppLaunchRes.returnValue).pad;
            this.isPad = z;
            UserTrackAdapter.sendExtendUT("server_pad", String.valueOf(z));
            if (!((AppLaunchInfo) this.fireAppLaunchRes.returnValue).biometricOpen) {
                UserTrackAdapter.sendUT("biometricOpenFalse");
                this.mBiometricToken = "";
            }
            this.mUserOpenFaceLogin = this.isFaceLoginActivate && ServiceFactory.getService(FaceService.class) != null;
            if (list != null && list.size() > 0) {
                LoginTLogAdapter.m78552e(TAG, "recommend: " + JSON.toJSONString(list));
                try {
                    UserTrackAdapter.sendUT(getPageName(), "RecommendList", JSON.toJSONString(list), null);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                if (openRecommendPage(intent, list)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean openRecommendPage(Intent intent, List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (goFragmentByType(it.next(), intent, (AppLaunchInfo) this.fireAppLaunchRes.returnValue)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void openLoginPageFromQrLogin(Intent intent) {
        T t;
        AppLaunchInfoResponseData appLaunchInfoResponseData = this.fireAppLaunchRes;
        if (appLaunchInfoResponseData != null && (t = appLaunchInfoResponseData.returnValue) != 0 && ((AppLaunchInfo) t).sortedRecommendLoginTypes != null && ((AppLaunchInfo) t).sortedRecommendLoginTypes.size() >= 2) {
            List<String> arrayList = new ArrayList<>();
            for (int i = 1; i < ((AppLaunchInfo) this.fireAppLaunchRes.returnValue).sortedRecommendLoginTypes.size(); i++) {
                arrayList.add(((AppLaunchInfo) this.fireAppLaunchRes.returnValue).sortedRecommendLoginTypes.get(i));
            }
            if (arrayList.size() > 0 && openRecommendPage(intent, arrayList)) {
                TLogAdapter.m1844e(TAG, "QrLoginOpenOther by server recommendList");
                return;
            }
        }
        openFragmentByIntent(intent);
    }

    public void getOpenPageStrategy(Intent intent) {
        String str;
        if (this.mHistoryAccount != null) {
            str = LoginConstant.FILE_NAME_HISTORY;
        } else {
            str = LoginConstant.FILE_NAME;
        }
        readHistoryCache(str);
        if (this.fireAppLaunchRes == null && LoginSwitch.getSwitch(LoginSwitch.FIRE_APP_LAUNCH, "true")) {
            LoginParam loginParam = new LoginParam();
            try {
                loginParam.alipayInstalled = this.mAlipayInstall;
                this.fireAppLaunchRes = RecommendLoginPresenter.fireAppLaunchRequest(loginParam, this.isFromAddAccount ? null : this.mHistoryAccount);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            AppLaunchInfoResponseData appLaunchInfoResponseData = this.fireAppLaunchRes;
            if (appLaunchInfoResponseData == null || appLaunchInfoResponseData.returnValue == 0) {
                return;
            }
            cacheData(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cacheData(String str) {
        SharedPreferences sharedPreferences = DataProviderFactory.getApplicationContext().getSharedPreferences(str, 0);
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("data", JSON.toJSONString(this.fireAppLaunchRes));
            editorEdit.putLong(C4590o.a.f12154g, (System.currentTimeMillis() / 1000) + ((long) ((AppLaunchInfo) this.fireAppLaunchRes.returnValue).expireTime));
            editorEdit.apply();
        }
    }

    public void readHistoryCache(String str) {
        SharedPreferences sharedPreferences = DataProviderFactory.getApplicationContext().getSharedPreferences(str, 0);
        if (System.currentTimeMillis() / 1000 < sharedPreferences.getLong(C4590o.a.f12154g, 0L)) {
            String string = sharedPreferences.getString("data", "");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            try {
                this.fireAppLaunchRes = (AppLaunchInfoResponseData) JSON.parseObject(string, AppLaunchInfoResponseData.class);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public boolean supportPad() {
        return this.isPad && DataProviderFactory.getDataProvider().supportQrLogin() && AliUserLogin.getAppreanceExtentions() != null && AliUserLogin.getAppreanceExtentions().getFullyCustomizedQrcodeFragment() != null;
    }

    public boolean goFragmentByType(String str, Intent intent, AppLaunchInfo appLaunchInfo) {
        boolean booleanExtra;
        LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
        try {
            booleanExtra = intent.getBooleanExtra(LoginConstant.FORCE_NORMAL_MODE, false);
        } catch (Throwable th) {
            th.printStackTrace();
            booleanExtra = false;
        }
        if (booleanExtra && switchToRecommendLogin(intent)) {
            return true;
        }
        Properties property = getProperty(intent);
        if ("qrcode".equals(str)) {
            UserTrackAdapter.sendUT(UTConstans.CustomEvent.UT_RECOMMEND_QRCODE);
            if (supportPad()) {
                UserTrackAdapter.sendUT(UTConstans.CustomEvent.UT_RECOMMEND_QRCODE_OPEN);
                gotoQrcodeFragment(intent);
                return true;
            }
        }
        if (this.mHistoryAccount != null) {
            try {
                if ("biometric".equals(str) && getFingerFragment() != null && ServiceFactory.getService(FingerprintService.class) != null && ((FingerprintService) ServiceFactory.getService(FingerprintService.class)).isFingerprintAvailable() && new AES().checkValid()) {
                    if (TextUtils.isEmpty(this.mBiometricToken)) {
                        UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "EmptyBiometricToken");
                    }
                    HistoryAccount historyAccount = this.mHistoryAccount;
                    if (historyAccount != null && !TextUtils.isEmpty(historyAccount.biometricId)) {
                        if (!TextUtils.isEmpty(this.mBiometricToken) && getFingerFragment() != null) {
                            gotoFingerPage(intent);
                            return true;
                        }
                    } else {
                        UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "EmptyBiometricId");
                    }
                }
            } catch (Throwable th2) {
                try {
                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "CheckValidException", th2.getMessage(), null);
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
                th2.printStackTrace();
                this.mBiometricToken = "";
                VerifyApi.invalidAll();
            }
            if ("sim".equals(str)) {
                UserTrackAdapter.sendUT(UTConstans.CustomEvent.UT_RECOMMEND_HISTORY_SIM, property);
                if (cacheOneKeyAndCompareSuccess(intent)) {
                    UserTrackAdapter.sendUT(UTConstans.CustomEvent.UT_RECOMMEND_HISTORY_OPEN, property);
                    gotoHistorySmsLoginPage(intent);
                    return true;
                }
            }
            if ("alipay".equals(str) && getAlipayHistoryFragment() != null && this.mAlipayInstall) {
                goAlipayHistory(intent);
                return true;
            }
            if ("face".equals(str) && this.mUserOpenFaceLogin && DataProviderFactory.getDataProvider().supportFaceLogin() && !booleanExtra) {
                goFaceFragment(intent);
                return true;
            }
            if ("pwd".equals(str) && DataProviderFactory.getDataProvider().supportPwdLogin() && this.mHistoryAccount.hasPwd == 1) {
                gotoPwdLoginFragment(intent);
                return true;
            }
            if ("sms".equals(str) && DataProviderFactory.getDataProvider().supportMobileLogin()) {
                gotoMobileLoginFragment(intent);
                return true;
            }
        } else {
            if ("sim".equals(str)) {
                UserTrackAdapter.sendUT(UTConstans.CustomEvent.UT_RECOMMEND_SIM, property);
                if (appreanceExtentions != null && getOneKeyLoginFragment(appreanceExtentions) != null && compareSuccess(intent, appLaunchInfo)) {
                    UserTrackAdapter.sendUT(UTConstans.CustomEvent.UT_RECOMMEND_SIM_OPEN, property);
                    gotoOneKeyLoginFragment(intent);
                    return true;
                }
            }
            if ("alipay".equals(str) && getAlipayFragment() != null && this.mAlipayInstall) {
                goAlipayFragment(intent);
                return true;
            }
            if ("recommend".equals(str)) {
                switchToRecommendLogin(intent);
                return true;
            }
        }
        return false;
    }

    public Properties getProperty(Intent intent) {
        Properties properties = new Properties();
        if (intent != null && !TextUtils.isEmpty(intent.getStringExtra("scene"))) {
            properties.put("pn_scene", intent.getStringExtra("scene"));
        }
        return properties;
    }

    public void gotoFingerPage(Intent intent) {
        try {
            Fragment fragment = (Fragment) getFingerFragment().newInstance();
            if (intent != null) {
                fragment.setArguments(intent.getExtras());
            }
            addFragment(intent, fragment, FragmentConstant.FINGER_FRAGMENT);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void goAlipayHistory(Intent intent) {
        try {
            Fragment fragment = (Fragment) getAlipayHistoryFragment().newInstance();
            if (intent != null) {
                fragment.setArguments(intent.getExtras());
            }
            addFragment(intent, fragment, FragmentConstant.ALIPAY_HISTORY_FRAGMENT_TAG);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void goAlipayFragment(Intent intent) {
        try {
            Fragment fragment = (Fragment) getAlipayFragment().newInstance();
            if (intent != null) {
                fragment.setArguments(intent.getExtras());
            }
            addFragment(intent, fragment, FragmentConstant.ALIPAY_FRAGMENT_TAG);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public Class<?> getAlipayHistoryFragment() {
        if (AliUserLogin.getAppreanceExtentions() == null) {
            return null;
        }
        return AliUserLogin.getAppreanceExtentions().getFullyCustomizedAlipayHistoryFragment();
    }

    public Class<?> getFingerFragment() {
        if (AliUserLogin.getAppreanceExtentions() == null) {
            return null;
        }
        return AliUserLogin.getAppreanceExtentions().getFingerFragment();
    }

    public Class<?> getAlipayFragment() {
        if (AliUserLogin.getAppreanceExtentions() == null) {
            return null;
        }
        return AliUserLogin.getAppreanceExtentions().getFullyCustomizedAlipayLoginFragment();
    }

    public boolean compareSuccess(Intent intent, AppLaunchInfo appLaunchInfo) {
        List<String> list;
        String stringExtra = "";
        if (intent != null) {
            try {
                stringExtra = intent.getStringExtra("number");
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (!TextUtils.isEmpty(stringExtra) && getAuthCheck() && ServiceFactory.getService(NumberAuthService.class) != null) {
            Map<String, String> authInfoMap = ((NumberAuthService) ServiceFactory.getService(NumberAuthService.class)).getAuthInfoMap();
            if (authInfoMap != null && authInfoMap.containsKey("number")) {
                String str = authInfoMap.get("number");
                if (appLaunchInfo == null || (list = appLaunchInfo.deviceMaskMobiles) == null || list.size() == 0 || appLaunchInfo.deviceMaskMobiles.contains(str)) {
                    return true;
                }
                UserTrackAdapter.sendUT(UTConstans.CustomEvent.UT_SIM_NOT_IN_COMPARE_LIST);
                return false;
            }
            UserTrackAdapter.sendUT(UTConstans.CustomEvent.UT_SIM_NO_CACHE);
        }
        return false;
    }

    private boolean getAuthCheck() {
        if (!LoginSwitch.isInABTestRegion(LoginSwitch.YUNYINGSHANG_CACHE, -1) || ServiceFactory.getService(NumberAuthService.class) == null) {
            return true;
        }
        boolean zCheckAuth = ((NumberAuthService) ServiceFactory.getService(NumberAuthService.class)).checkAuth();
        Properties properties = new Properties();
        properties.put("result", Boolean.valueOf(zCheckAuth));
        UserTrackAdapter.sendUT("checkAuth", properties);
        return zCheckAuth;
    }

    public boolean cacheOneKeyAndCompareSuccess(Intent intent) {
        Map<String, String> authInfoMap;
        String stringExtra = "";
        if (intent != null) {
            try {
                stringExtra = intent.getStringExtra("number");
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (TextUtils.isEmpty(stringExtra)) {
            return false;
        }
        try {
            authInfoMap = ((NumberAuthService) ServiceFactory.getService(NumberAuthService.class)).getAuthInfoMap();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (authInfoMap != null && authInfoMap.size() != 0) {
            String str = authInfoMap.get("number");
            if (!TextUtils.isEmpty(str) && str.length() > 7) {
                String strSubstring = str.substring(str.lastIndexOf(AtomString.ATOM__star_) + 1);
                if (!TextUtils.isEmpty(this.mHistoryAccount.loginPhone) && this.mHistoryAccount.loginPhone.endsWith(strSubstring)) {
                    return true;
                }
                if (!TextUtils.isEmpty(this.mHistoryAccount.mobile)) {
                    if (this.mHistoryAccount.mobile.endsWith(strSubstring)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean shouldShowLoginKeepDialog() {
        T t;
        AppLaunchInfoResponseData appLaunchInfoResponseData = this.fireAppLaunchRes;
        return (appLaunchInfoResponseData == null || (t = appLaunchInfoResponseData.returnValue) == 0 || !TextUtils.equals("recallCrowd", ((AppLaunchInfo) t).crowdType)) ? false : true;
    }
}
