package com.ali.user.mobile.login.p022ui;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.HideReturnsTransformationMethod;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.app.dataprovider.StringOrangeResult;
import com.ali.user.mobile.base.p020ui.BaseActivity;
import com.ali.user.mobile.base.p020ui.BaseFragment;
import com.ali.user.mobile.common.api.AliUserLogin;
import com.ali.user.mobile.coordinator.Coordinator;
import com.ali.user.mobile.coordinator.CoordinatorWrapper;
import com.ali.user.mobile.log.ApiReferer;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.CommonUICallback;
import com.ali.user.mobile.login.model.LoginConstant;
import com.ali.user.mobile.login.presenter.BaseLoginPresenter;
import com.ali.user.mobile.login.presenter.BioPresenter;
import com.ali.user.mobile.login.presenter.FaceLoginPresenter;
import com.ali.user.mobile.login.presenter.UserLoginPresenter;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.RegionInfo;
import com.ali.user.mobile.model.RegistParam;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.p025ui.WebConstant;
import com.ali.user.mobile.p025ui.widget.AliUserDialog;
import com.ali.user.mobile.p025ui.widget.BottomMenuFragment;
import com.ali.user.mobile.p025ui.widget.CircleImageView;
import com.ali.user.mobile.p025ui.widget.MenuItem;
import com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.mobile.rpc.HistoryAccount;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.ali.user.mobile.security.SecurityGuardManagerWraper;
import com.ali.user.mobile.service.FaceService;
import com.ali.user.mobile.service.FingerprintService;
import com.ali.user.mobile.service.NavigatorService;
import com.ali.user.mobile.service.ServiceFactory;
import com.ali.user.mobile.utils.ImageUtil;
import com.ali.user.mobile.utils.LoadImageTask;
import com.ali.user.mobile.utils.MD5Util;
import com.ali.user.mobile.utils.ProtocolHelper;
import com.ali.user.mobile.utils.SharedPreferencesUtil;
import com.ali.user.mobile.webview.WebViewActivity;
import com.ali.user.open.ucc.util.UccConstants;
import com.taobao.login4android.config.LoginSwitch;
import com.taobao.login4android.p1471ui.TaobaoRegProtocolDialogFragment;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes.dex */
public class BaseLoginFragment extends BaseFragment implements View.OnClickListener {
    public static final int DAY_60_MILLIS = 889032704;
    private static final String TAG = "ui.BaseLoginFragment";
    protected boolean fingerLoginEnable;
    protected long historyHid;
    protected boolean isHistoryMode = false;
    protected AliUserDialog mAliUserDialog;
    protected CircleImageView mAvatarIV;
    protected BioPresenter mBioPresenter;
    protected boolean mCheckBoxSwitch;
    protected FaceLoginPresenter mFaceLoginPresenter;
    protected BaseLoginPresenter mPresenter;
    protected boolean mPreviousChecked;
    protected CheckBox mProtocolCB;
    protected TextView mProtocolTV;
    protected String mProtocolTitle;
    protected String mProtocolUrl;
    protected String mSource;
    public UserLoginActivity mUserLoginActivity;

    public void addMoreMenus(BottomMenuFragment bottomMenuFragment, List<MenuItem> list) {
    }

    public void goAlipay() {
    }

    public void goTaobao() {
    }

    public boolean loginFailHandler(RpcResponse rpcResponse) {
        return false;
    }

    public void onForgetPasswordAction() {
    }

    public void onGetRegion(List<RegionInfo> list) {
    }

    public void onLoginAction() {
    }

    public void onPwdError() {
    }

    public void setLoginAccountInfo(String str) {
    }

    public void switchAccount() {
    }

    public void switchMode(boolean z, HistoryAccount historyAccount) {
    }

    public void setCheckBoxSwitch() {
        this.mCheckBoxSwitch = true;
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public void initViews(View view) {
        this.mUserLoginActivity = (UserLoginActivity) getActivity();
        CircleImageView circleImageView = (CircleImageView) view.findViewById(C2956R.id.aliuser_login_avatar);
        this.mAvatarIV = circleImageView;
        if (circleImageView != null) {
            circleImageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.1
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view2) {
                    BaseLoginFragment.this.onDeleteAccount();
                    return false;
                }
            });
        }
        try {
            setCheckBoxSwitch();
            CheckBox checkBox = (CheckBox) view.findViewById(C2956R.id.aliuser_reg_checkbox);
            this.mProtocolCB = checkBox;
            ProtocolHelper.setCheckBox(this, checkBox, getPageName(), getPageSpm(), this.mCheckBoxSwitch, this.mPreviousChecked);
            this.mProtocolTV = (TextView) view.findViewById(C2956R.id.aliuser_protocol_tv);
            if (this.mCheckBoxSwitch) {
                generateProtocol("", "");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void generateProtocol(String str, String str2) {
        ProtocolHelper.generateProtocol(ProtocolHelper.getProtocolModel(getActivity(), str, str2, !this.isHistoryMode), this.mAttachedActivity, this.mProtocolTV, getPageName(), getPageSpm(), false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        UserTrackAdapter.updatePageName(getActivity(), getPageName(), getPageSpm());
    }

    public HistoryAccount getHistoryAccount() {
        UserLoginActivity userLoginActivity = this.mUserLoginActivity;
        if (userLoginActivity != null) {
            return userLoginActivity.mHistoryAccount;
        }
        return null;
    }

    public boolean isHistoryMode() {
        return this.isHistoryMode;
    }

    public boolean isFaceLoginEnable() {
        UserLoginActivity userLoginActivity;
        return DataProviderFactory.getDataProvider().supportFaceLogin() && (userLoginActivity = this.mUserLoginActivity) != null && (userLoginActivity.isFaceLoginEnvEnable || userLoginActivity.isFaceLoginActivate);
    }

    @SuppressLint({"StaticFieldLeak"})
    public void showPushLogoutAlertIfHas() {
        if (getContext() != null) {
            if (System.currentTimeMillis() - ((Long) SharedPreferencesUtil.getData(getContext().getApplicationContext(), "pushLogoutTime", 0L)).longValue() < 60000) {
                String str = (String) SharedPreferencesUtil.getData(getContext().getApplicationContext(), "pushLogoutContent", "");
                if (!TextUtils.isEmpty(str)) {
                    alert("", str, getString(C2956R.string.aliuser_common_ok), new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            BaseLoginFragment.this.dismissAlertDialog();
                        }
                    }, null, null);
                }
            }
            Coordinator.execute(new Runnable() { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.3
                @Override // java.lang.Runnable
                public void run() {
                    SharedPreferencesUtil.saveData(BaseLoginFragment.this.getContext().getApplicationContext(), "pushLogoutContent", "");
                }
            });
        }
    }

    public void setOnClickListener(View... viewArr) {
        for (View view : viewArr) {
            if (view != null) {
                view.setClickable(true);
                view.setOnClickListener(this);
            }
        }
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public void showLoading() {
        showProgress("");
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public void dismissLoading() {
        if (getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        dismissProgress();
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public void toast(String str, int i) {
        super.toast(str, i);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment, com.ali.user.mobile.base.BaseView
    public void alert(String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, String str4, DialogInterface.OnClickListener onClickListener2) {
        super.alert(str, str2, str3, onClickListener, str4, onClickListener2);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public void alertList(String[] strArr, DialogInterface.OnClickListener onClickListener, boolean z) {
        super.alertList(strArr, onClickListener, z);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public void dismissAlertDialog() {
        super.dismissAlertDialog();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPrepareOptionsMenu(Menu menu) {
        if (menu.findItem(C2956R.id.aliuser_menu_item_help) != null && menu.findItem(C2956R.id.aliuser_menu_item_more) != null) {
            if (this.isHistoryMode) {
                menu.findItem(C2956R.id.aliuser_menu_item_help).setVisible(false);
                menu.findItem(C2956R.id.aliuser_menu_item_more).setVisible(true);
            } else {
                menu.findItem(C2956R.id.aliuser_menu_item_more).setVisible(false);
                if (AliUserLogin.getAppreanceExtentions() != null && !AliUserLogin.getAppreanceExtentions().needHelp()) {
                    menu.findItem(C2956R.id.aliuser_menu_item_help).setVisible(false);
                } else {
                    menu.findItem(C2956R.id.aliuser_menu_item_help).setVisible(true);
                }
            }
        }
        super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menu.clear();
        menuInflater.inflate(C2956R.menu.aliuser_menu, menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(android.view.MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == C2956R.id.aliuser_menu_item_help) {
            openHelp();
        } else if (itemId == C2956R.id.aliuser_menu_item_more) {
            addControl("Button-More");
            showBottomMenu();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public int getLoginSite() {
        return DataProviderFactory.getDataProvider().getSite();
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public String getPageName() {
        return UTConstant.PageName.UT_PAGE_FIRST_LOGIN;
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public String getPageSpm() {
        return "a21et." + getPageName();
    }

    public String getAccountName() {
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void openHelp() {
        String str;
        UserLoginActivity userLoginActivity;
        HistoryAccount historyAccount;
        if (isActivityAvaiable()) {
            addControl("help");
            StringOrangeResult stringOrangeResultHelpLink = DataProviderFactory.getOrangeConfig().helpLink();
            if (stringOrangeResultHelpLink.orangeExist) {
                str = stringOrangeResultHelpLink.value;
            } else if (getLoginSite() == 3) {
                str = LoginConstant.CBU_HELP_URL;
            } else if (DataProviderFactory.getDataProvider().isTaobaoApp()) {
                if (DataProviderFactory.getDataProvider().getEnvType() == 2) {
                    str = LoginConstant.TAOBAO_HELP_URLpre;
                } else {
                    str = LoginConstant.TAOBAO_HELP_URL;
                }
            } else if (!isHistoryMode() || (userLoginActivity = this.mUserLoginActivity) == null || (historyAccount = userLoginActivity.mHistoryAccount) == null) {
                String accountName = getAccountName();
                if (TextUtils.isEmpty(accountName)) {
                    str = "https://ihelp.taobao.com/pocket/visitorServicePortal.htm?from=n_signin_taobao";
                } else {
                    str = "https://ihelp.taobao.com/pocket/visitorServicePortal.htm?from=n_signin_taobao&bizUserName=" + accountName;
                }
            } else {
                long j = historyAccount.userId;
                if (j > 0) {
                    if (j <= 0) {
                        str = "https://ihelp.taobao.com/pocket/visitorServicePortal.htm?from=n_signin_history";
                    } else {
                        try {
                            str = "https://ihelp.taobao.com/pocket/visitorServicePortal.htm?from=n_signin_history&bizUserId=" + URLEncoder.encode(SecurityGuardManagerWraper.staticSafeEncrypt(String.valueOf(j)), SymbolExpUtil.CHARSET_UTF8);
                        } catch (UnsupportedEncodingException e) {
                            e.printStackTrace();
                            str = "https://ihelp.taobao.com/pocket/visitorServicePortal.htm?from=n_signin_history";
                        }
                    }
                }
            }
            Intent intent = new Intent(this.mAttachedActivity, (Class<?>) WebViewActivity.class);
            intent.putExtra(WebConstant.WEBURL, str);
            startActivity(intent);
        }
    }

    public void openFindAccountPage() {
        if (isActivityAvaiable()) {
            addControl("findnick");
            Intent intent = new Intent(this.mAttachedActivity, (Class<?>) WebViewActivity.class);
            intent.putExtra(WebConstant.WEBURL, LoginConstant.FIND_ACCOUNT_URL);
            startActivity(intent);
        }
    }

    public void onClick(View view) {
        if (view.getId() == C2956R.id.aliuser_reg_tv) {
            addControl("Button-Reg");
            RegistParam registParam = new RegistParam();
            registParam.registSite = getLoginSite();
            registParam.regFrom = DataProviderFactory.getDataProvider().getRegFrom();
            registParam.source = this.mSource;
            ((NavigatorService) ServiceFactory.getService(NavigatorService.class)).openRegisterPage(this.mAttachedActivity, registParam);
        }
    }

    public void updateAvatar(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Bitmap bitmapFromMemoryCache = ImageUtil.getBitmapFromMemoryCache(MD5Util.getMD5(str));
        CircleImageView circleImageView = this.mAvatarIV;
        if (circleImageView != null) {
            if (bitmapFromMemoryCache != null) {
                circleImageView.setImageBitmap(bitmapFromMemoryCache);
            } else {
                new LoadImageTask(DataProviderFactory.getApplicationContext(), (ImageView) this.mAvatarIV, "HeadImages", 160).execute(str);
                this.mAvatarIV.setImageResource(C2956R.drawable.aliuser_placeholder);
            }
        }
    }

    public void onDeleteAccount() {
        if (isActivityAvaiable()) {
            alert(getActivity().getString(C2956R.string.aliuser_account_remove_title), getActivity().getString(C2956R.string.aliuser_account_remove_info), getActivity().getString(C2956R.string.aliuser_account_remove_delete), new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.4
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    BaseLoginFragment.this.addControl("Button-DeleteUser");
                    BaseLoginFragment baseLoginFragment = BaseLoginFragment.this;
                    baseLoginFragment.deleteAccount(baseLoginFragment.mUserLoginActivity.mHistoryAccount);
                }
            }, getActivity().getString(C2956R.string.aliuser_confirm_cancel), null);
        }
    }

    public void deleteAccount(HistoryAccount historyAccount) {
        new CoordinatorWrapper().execute(new AsyncTask<Object, Void, Void>() { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.5
            @Override // android.os.AsyncTask
            public Void doInBackground(Object... objArr) {
                SecurityGuardManagerWraper.removeAllHistoryAccount();
                return null;
            }

            @Override // android.os.AsyncTask
            public void onPostExecute(Void r5) {
                if (BaseLoginFragment.this.isActive()) {
                    BaseLoginFragment baseLoginFragment = BaseLoginFragment.this;
                    baseLoginFragment.mUserLoginActivity.mHistoryAccount = null;
                    baseLoginFragment.isHistoryMode = false;
                    baseLoginFragment.historyHid = 0L;
                    baseLoginFragment.switchMode(false, null);
                }
            }
        }, new Object[0]);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public boolean onBackPressed() {
        addControl("close");
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.mUserLoginActivity = null;
        super.onDestroy();
    }

    public BottomMenuFragment getBottomMenuFragment() {
        return new BottomMenuFragment();
    }

    public void showBottomMenu() {
        if (isActive() && isVisible()) {
            BottomMenuFragment bottomMenuFragment = getBottomMenuFragment();
            ArrayList arrayList = new ArrayList();
            MenuItem menuItem = new MenuItem();
            menuItem.setText(getString(C2956R.string.aliuser_other_account_login));
            menuItem.setMenuItemOnClickListener(new MenuItemOnClickListener(bottomMenuFragment, menuItem) { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.6
                @Override // com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener
                public void onClickMenuItem(View view, MenuItem menuItem2) {
                    if (BaseLoginFragment.this.isActive()) {
                        BaseLoginFragment.this.addControl("Button-ChooseOtherAccountLogin");
                        BaseLoginFragment.this.switchAccount();
                    }
                }
            });
            if (this.isHistoryMode) {
                arrayList.add(menuItem);
            }
            MenuItem menuItem2 = new MenuItem();
            menuItem2.setText(getString(C2956R.string.aliuser_reg));
            menuItem2.setMenuItemOnClickListener(new MenuItemOnClickListener(bottomMenuFragment, menuItem2) { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.7
                @Override // com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener
                public void onClickMenuItem(View view, MenuItem menuItem3) {
                    if (BaseLoginFragment.this.isActive()) {
                        BaseLoginFragment.this.addControl("Button-Reg");
                        RegistParam registParam = new RegistParam();
                        registParam.registSite = BaseLoginFragment.this.getLoginSite();
                        registParam.regFrom = DataProviderFactory.getDataProvider().getRegFrom();
                        registParam.source = BaseLoginFragment.this.mSource;
                        ((NavigatorService) ServiceFactory.getService(NavigatorService.class)).openRegisterPage(((BaseFragment) BaseLoginFragment.this).mAttachedActivity, registParam);
                    }
                }
            });
            if (AliUserLogin.getAppreanceExtentions() == null || AliUserLogin.getAppreanceExtentions().needRegister()) {
                arrayList.add(menuItem2);
            }
            if (AliUserLogin.getAppreanceExtentions() == null || AliUserLogin.getAppreanceExtentions().needHelp()) {
                MenuItem menuItem3 = new MenuItem();
                menuItem3.setText(getString(C2956R.string.aliuser_help));
                menuItem3.setMenuItemOnClickListener(new MenuItemOnClickListener(bottomMenuFragment, menuItem3) { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.8
                    @Override // com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener
                    public void onClickMenuItem(View view, MenuItem menuItem4) {
                        if (BaseLoginFragment.this.isActive()) {
                            BaseLoginFragment.this.openHelp();
                        }
                    }
                });
                arrayList.add(menuItem3);
            }
            addMoreMenus(bottomMenuFragment, arrayList);
            bottomMenuFragment.setMenuItems(arrayList);
            bottomMenuFragment.show(getFragmentManager(), getPageName());
        }
    }

    public TaobaoRegProtocolDialogFragment getRrotocolFragment() {
        return new TaobaoRegProtocolDialogFragment();
    }

    public void addCheckAction(int i) {
        if (this.mCheckBoxSwitch) {
            onCheckLogin(i);
        } else {
            doRealAction(i);
        }
    }

    public void onCheckLogin(final int i) {
        CheckBox checkBox;
        if (this.mCheckBoxSwitch && (checkBox = this.mProtocolCB) != null && !checkBox.isChecked()) {
            if (isActive()) {
                uiShown("checkAgreement_dialog");
                final TaobaoRegProtocolDialogFragment rrotocolFragment = getRrotocolFragment();
                rrotocolFragment.setNeedAdaptElder(this.needAdaptElder);
                rrotocolFragment.setPageNameSpm(getPageName(), getPageSpm());
                rrotocolFragment.setFirst(!this.isHistoryMode);
                rrotocolFragment.setPostiveBtnText(getString(C2956R.string.aliuser_agree));
                rrotocolFragment.setNegativeBtnText(getString(C2956R.string.aliuser_protocol_disagree));
                rrotocolFragment.setNagetive(new View.OnClickListener() { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.9
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (BaseLoginFragment.this.isActive()) {
                            BaseLoginFragment.this.addControl("Agreement_Button_Cancel");
                            rrotocolFragment.dismissAllowingStateLoss();
                        }
                    }
                });
                rrotocolFragment.setPositive(new View.OnClickListener() { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.10
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (BaseLoginFragment.this.isActive()) {
                            BaseLoginFragment.this.addControl("Agreement_Button_Agree");
                            rrotocolFragment.dismissAllowingStateLoss();
                            BaseLoginFragment.this.mProtocolCB.setChecked(true);
                            BaseLoginFragment.this.doRealAction(i);
                        }
                    }
                });
                rrotocolFragment.setOneKeyProtocol(this.mProtocolTitle);
                rrotocolFragment.setOneKeyProtocolUrl(this.mProtocolUrl);
                rrotocolFragment.show(getActivity().getSupportFragmentManager(), getPageName());
                return;
            }
            return;
        }
        doRealAction(i);
    }

    public void doRealAction(int i) {
        if (i == LoginClickAction.ACTION_LOGIN) {
            onLoginAction();
            return;
        }
        if (i == LoginClickAction.ACTION_FACE) {
            onFaceLogin(true);
            return;
        }
        if (i == LoginClickAction.ACTION_ALIPAY) {
            goAlipay();
            return;
        }
        if (i == LoginClickAction.ACTION_TAOBAO) {
            goTaobao();
            return;
        }
        if (i == LoginClickAction.ACTION_FIND_PWD) {
            UserTrackAdapter.sendControlUT(getPageName(), "Button-ForgetPwd");
            onForgetPasswordAction();
        } else if (i == LoginClickAction.ACTION_FINGER) {
            onFingerLogin();
        }
    }

    public void onFaceLogin(boolean z) {
        if (ServiceFactory.getService(FaceService.class) != null) {
            LoginParam loginParam = new LoginParam();
            HistoryAccount historyAccount = this.mUserLoginActivity.mHistoryAccount;
            loginParam.hid = historyAccount.userId;
            loginParam.deviceTokenKey = historyAccount.tokenKey;
            loginParam.sdkTraceId = ApiReferer.generateTraceId(LoginType.LocalLoginType.SCAN_FACE_LOGIN, getPageName());
            loginParam.loginSourceType = LoginType.LocalLoginType.SCAN_FACE_LOGIN;
            loginParam.utPageName = getPageName();
            loginParam.spm = getPageSpm();
            HashMap map = new HashMap();
            map.put("sdkTraceId", loginParam.sdkTraceId + "");
            UserTrackAdapter.control(getPageName(), getPageSpm(), UTConstant.CustomEvent.UT_LOGIN_ACTION, "", LoginType.LocalLoginType.SCAN_FACE_LOGIN, map);
            FaceLoginPresenter faceLoginPresenter = this.mFaceLoginPresenter;
            if (faceLoginPresenter != null) {
                if (z) {
                    faceLoginPresenter.activeFaceLogin(loginParam);
                } else {
                    faceLoginPresenter.fetchScanToken(loginParam);
                }
            }
        }
    }

    public CommonUICallback getUICallback() {
        return new CommonUICallback() { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.11
            @Override // com.ali.user.mobile.login.CommonUICallback
            public void onResult(int i, Map<String, Object> map) {
            }
        };
    }

    public void onFingerLogin() {
        if (ServiceFactory.getService(FingerprintService.class) != null) {
            try {
                BioPresenter bioPresenter = this.mBioPresenter;
                if (bioPresenter != null) {
                    bioPresenter.buildLoginParam();
                    this.mBioPresenter.mLoginParam.sdkTraceId = ApiReferer.generateTraceId(LoginType.LocalLoginType.BIO_LOGIN, getPageName());
                    LoginParam loginParam = this.mBioPresenter.mLoginParam;
                    loginParam.utPageName = LoginType.LocalLoginType.BIO_LOGIN;
                    loginParam.utPageName = getPageName();
                    this.mBioPresenter.mLoginParam.spm = getPageSpm();
                    HashMap map = new HashMap();
                    map.put("sdkTraceId", this.mBioPresenter.mLoginParam.sdkTraceId + "");
                    UserTrackAdapter.control(getPageName(), getPageSpm(), UTConstant.CustomEvent.UT_LOGIN_ACTION, "", LoginType.LocalLoginType.BIO_LOGIN, map);
                    if (getHistoryAccount() != null) {
                        this.mBioPresenter.mLoginParam.biometricId = getHistoryAccount().biometricId;
                        this.mBioPresenter.mLoginParam.hid = this.historyHid;
                    }
                    if (LoginSwitch.isInABTestRegion(LoginSwitch.EXECUTOR, 10000)) {
                        BioPresenter bioPresenter2 = this.mBioPresenter;
                        bioPresenter2.login(this.mAttachedActivity, bioPresenter2.mLoginParam, getUICallback());
                    } else {
                        this.mBioPresenter.login();
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public boolean isFingerEnable(HistoryAccount historyAccount) {
        return (historyAccount == null || TextUtils.isEmpty(historyAccount.biometricId) || ServiceFactory.getService(FingerprintService.class) == null || !((FingerprintService) ServiceFactory.getService(FingerprintService.class)).isFingerprintAvailable() || TextUtils.isEmpty(this.mUserLoginActivity.mBiometricToken)) ? false : true;
    }

    public void addFingeritem(BottomMenuFragment bottomMenuFragment, List<MenuItem> list) {
        if (this.fingerLoginEnable) {
            MenuItem menuItem = new MenuItem();
            menuItem.setText(getString(C2956R.string.aliuser_finger_button_text));
            menuItem.setMenuItemOnClickListener(new MenuItemOnClickListener(bottomMenuFragment, menuItem) { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.12
                @Override // com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener
                public void onClickMenuItem(View view, MenuItem menuItem2) {
                    if (BaseLoginFragment.this.isActive()) {
                        BaseLoginFragment.this.onCheckLogin(LoginClickAction.ACTION_FINGER);
                    }
                }
            });
            list.add(menuItem);
        }
    }

    public void showFindPasswordAlert(final LoginParam loginParam, RpcResponse<LoginReturnData> rpcResponse, final UserLoginPresenter userLoginPresenter, final EditText editText, final ImageView imageView) {
        AliUserDialog.PositiveClickListener positiveClickListener;
        String string;
        String str;
        String str2;
        String string2;
        UserLoginActivity userLoginActivity;
        String string3 = getResources().getString(C2956R.string.aliuser_common_ok);
        final boolean z = true;
        String str3 = "";
        if (rpcResponse != null && !TextUtils.isEmpty(rpcResponse.codeGroup) && loginParam != null && TextUtils.equals(ApiConstants.CodeGroup.PWD_CAN_SMS_ERROR, rpcResponse.codeGroup)) {
            LoginReturnData loginReturnData = rpcResponse.returnValue;
            if (loginReturnData == null || loginReturnData.extMap == null) {
                str = "";
                str2 = str;
            } else {
                str = loginReturnData.extMap.get(ApiConstants.ApiField.SNS_BIND_TITLE);
                str2 = rpcResponse.returnValue.extMap.get(ApiConstants.ApiField.SNS_BIND_CONTENT);
            }
            string2 = getResources().getString(C2956R.string.aliuser_login_sms_login2);
            string = getResources().getString(C2956R.string.aliuser_cancel);
            positiveClickListener = new AliUserDialog.PositiveClickListener() { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.13
                @Override // com.ali.user.mobile.ui.widget.AliUserDialog.PositiveClickListener
                public void onClick(View view) {
                    AliUserDialog aliUserDialog = BaseLoginFragment.this.mAliUserDialog;
                    if (aliUserDialog != null) {
                        aliUserDialog.dismiss();
                    }
                    BaseLoginFragment.this.addControl("Button-Nick-Sms-Login");
                    BaseLoginFragment.this.pwdErrorToSMS();
                }
            };
        } else if (rpcResponse != null && !TextUtils.isEmpty(rpcResponse.codeGroup) && loginParam != null && TextUtils.equals(ApiConstants.CodeGroup.PWD_CAN_FACE_ERROR, rpcResponse.codeGroup) && ServiceFactory.getService(FaceService.class) != null) {
            LoginReturnData loginReturnData2 = rpcResponse.returnValue;
            if (loginReturnData2 == null || loginReturnData2.extMap == null) {
                str = "";
                str2 = str;
            } else {
                str = loginReturnData2.extMap.get(ApiConstants.ApiField.SNS_BIND_TITLE);
                str2 = rpcResponse.returnValue.extMap.get(ApiConstants.ApiField.SNS_BIND_CONTENT);
            }
            string2 = getResources().getString(C2956R.string.aliuser_scan_login_text);
            string = getResources().getString(C2956R.string.aliuser_cancel);
            positiveClickListener = new AliUserDialog.PositiveClickListener() { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.14
                @Override // com.ali.user.mobile.ui.widget.AliUserDialog.PositiveClickListener
                public void onClick(View view) {
                    if (BaseLoginFragment.this.isActive()) {
                        AliUserDialog aliUserDialog = BaseLoginFragment.this.mAliUserDialog;
                        if (aliUserDialog != null) {
                            aliUserDialog.dismiss();
                        }
                        BaseLoginFragment.this.addControl("Button-Nick-Face-Login");
                        BaseLoginFragment.this.onFaceLogin(true);
                    }
                }
            };
        } else {
            if (rpcResponse != null && !TextUtils.isEmpty(rpcResponse.codeGroup) && loginParam != null && (userLoginActivity = this.mUserLoginActivity) != null && userLoginActivity.mAlipayInstall && TextUtils.equals(ApiConstants.CodeGroup.PWD_CAN_ALIPAY, rpcResponse.codeGroup) && LoginSwitch.isInABTestRegion(LoginSwitch.PWD_ERROR_TO_ALIPAY, 10000)) {
                LoginReturnData loginReturnData3 = rpcResponse.returnValue;
                if (loginReturnData3 == null || loginReturnData3.extMap == null) {
                    str = "";
                    str2 = str;
                } else {
                    str = loginReturnData3.extMap.get(ApiConstants.ApiField.SNS_BIND_TITLE);
                    str2 = rpcResponse.returnValue.extMap.get(ApiConstants.ApiField.SNS_BIND_CONTENT);
                }
                string2 = getResources().getString(C2956R.string.ali_user_alipay_login);
                String string4 = getResources().getString(C2956R.string.aliuser_re_enter);
                positiveClickListener = new AliUserDialog.PositiveClickListener() { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.15
                    @Override // com.ali.user.mobile.ui.widget.AliUserDialog.PositiveClickListener
                    public void onClick(View view) {
                        if (BaseLoginFragment.this.isActive()) {
                            AliUserDialog aliUserDialog = BaseLoginFragment.this.mAliUserDialog;
                            if (aliUserDialog != null) {
                                aliUserDialog.dismiss();
                            }
                            BaseLoginFragment.this.addControl("Button-Nick-Alipay-Login");
                            BaseLoginFragment.this.goAlipay();
                        }
                    }
                };
                string = string4;
            } else if (rpcResponse == null || TextUtils.isEmpty(rpcResponse.codeGroup) || loginParam == null || !(TextUtils.equals(ApiConstants.CodeGroup.PWD_ERROR, rpcResponse.codeGroup) || TextUtils.equals("noRecord", rpcResponse.codeGroup))) {
                positiveClickListener = null;
                string = string3;
                str = "";
                str2 = str;
                string2 = str2;
            } else {
                String string5 = getResources().getString(C2956R.string.aliuser_alert_findpwd);
                positiveClickListener = new AliUserDialog.PositiveClickListener() { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.16
                    @Override // com.ali.user.mobile.ui.widget.AliUserDialog.PositiveClickListener
                    public void onClick(View view) {
                        if (BaseLoginFragment.this.isActive()) {
                            BaseLoginFragment.this.addControl("Button-Alert-ResetPwd");
                            UserLoginPresenter userLoginPresenter2 = userLoginPresenter;
                            BaseActivity baseActivity = ((BaseFragment) BaseLoginFragment.this).mAttachedActivity;
                            LoginParam loginParam2 = loginParam;
                            userLoginPresenter2.fetchUrlAndToWebView(baseActivity, loginParam2.loginId, LoginType.LocalLoginType.RETRIVE_PWD_LOGIN, loginParam2.source);
                            AliUserDialog aliUserDialog = BaseLoginFragment.this.mAliUserDialog;
                            if (aliUserDialog != null) {
                                aliUserDialog.dismiss();
                            }
                        }
                    }
                };
                str = "";
                str2 = str;
                string = string3;
                string2 = string5;
            }
            z = false;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = rpcResponse == null ? "" : rpcResponse.message;
        }
        if (TextUtils.isEmpty(str)) {
            str = str2;
        } else {
            str3 = str2;
        }
        AliUserDialog.Builder onNegativeClickListener = AliUserDialog.Builder(getActivity()).setTitle(str).setMessage(str3).setOnNegativeClickListener(string, new AliUserDialog.NegativeClickListener() { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.17
            @Override // com.ali.user.mobile.ui.widget.AliUserDialog.NegativeClickListener
            public void onClick(View view) {
                AliUserDialog aliUserDialog = BaseLoginFragment.this.mAliUserDialog;
                if (aliUserDialog != null) {
                    aliUserDialog.dismiss();
                }
                if (z && BaseLoginFragment.this.isActive()) {
                    BaseLoginFragment.this.onPwdError();
                    if (!BaseLoginFragment.this.isActive() || editText == null || imageView == null || !LoginSwitch.getSwitch("show_password_hint", "true")) {
                        return;
                    }
                    editText.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    imageView.setImageResource(C2956R.drawable.aliuser_ic_visibility);
                    imageView.setContentDescription(BaseLoginFragment.this.getString(C2956R.string.aliuser_assist_password_show));
                    imageView.setTag(Boolean.TRUE);
                    UserTrackAdapter.sendControlUT(BaseLoginFragment.this.getPageName(), "Button-ShowPwd");
                }
            }
        });
        if (!TextUtils.isEmpty(string2)) {
            onNegativeClickListener.setOnPositiveClickListener(string2, positiveClickListener);
        }
        this.mAliUserDialog = onNegativeClickListener.build().shown();
        HashMap map = new HashMap();
        if (rpcResponse != null) {
            map.put("code", String.valueOf(rpcResponse.code));
        }
        if (rpcResponse != null && !TextUtils.isEmpty(rpcResponse.codeGroup)) {
            map.put(UccConstants.PARAM_ACTION_CODEG_ROUP, rpcResponse.codeGroup);
        }
        UserTrackAdapter.sendUserTrack(getPageName(), "ShowPwdError", map);
    }

    public void pwdErrorToSMS() {
        UserLoginActivity userLoginActivity;
        Intent intent = new Intent();
        CheckBox checkBox = this.mProtocolCB;
        if (checkBox != null) {
            intent.putExtra("check", checkBox.isChecked());
        }
        intent.putExtra("autoSendSms", true);
        if (!isActive() || (userLoginActivity = this.mUserLoginActivity) == null) {
            return;
        }
        userLoginActivity.gotoMobileLoginFragment(intent);
    }

    public boolean checkSMSLoginEnable(HistoryAccount historyAccount) {
        if (historyAccount == null || historyAccount.alipayHid != 0 || !DataProviderFactory.getDataProvider().supportMobileLogin()) {
            return false;
        }
        BaseActivity baseActivity = this.mAttachedActivity;
        boolean z = baseActivity instanceof UserLoginActivity ? ((UserLoginActivity) baseActivity).isMobileAvailable : true;
        if (DataProviderFactory.getDataProvider().historySecurityMobileCanLogin()) {
            return !TextUtils.isEmpty(historyAccount.mobile) && z;
        }
        return !TextUtils.isEmpty(historyAccount.loginPhone);
    }

    public void showBottomMenuForFirstPage() {
        BottomMenuFragment bottomMenuFragment = getBottomMenuFragment();
        ArrayList arrayList = new ArrayList();
        MenuItem menuItem = new MenuItem();
        menuItem.setText(getString(C2956R.string.aliuser_help));
        menuItem.setMenuItemOnClickListener(new MenuItemOnClickListener(bottomMenuFragment, menuItem) { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.18
            @Override // com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener
            public void onClickMenuItem(View view, MenuItem menuItem2) {
                BaseLoginFragment.this.addControl("help");
                if (BaseLoginFragment.this.isActive()) {
                    BaseLoginFragment.this.openHelp();
                }
            }
        });
        MenuItem menuItem2 = new MenuItem();
        menuItem2.setText(getFindAccountText());
        menuItem2.setMenuItemOnClickListener(new MenuItemOnClickListener(bottomMenuFragment, menuItem2) { // from class: com.ali.user.mobile.login.ui.BaseLoginFragment.19
            @Override // com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener
            public void onClickMenuItem(View view, MenuItem menuItem3) {
                BaseLoginFragment.this.addControl("findnick");
                if (BaseLoginFragment.this.isActive()) {
                    BaseLoginFragment.this.openFindAccountPage();
                }
            }
        });
        arrayList.add(menuItem);
        arrayList.add(menuItem2);
        addMoreMenus(bottomMenuFragment, arrayList);
        bottomMenuFragment.setMenuItems(arrayList);
        bottomMenuFragment.setMenuTitle(getString(C2956R.string.aliuser_login_more_func));
        bottomMenuFragment.show(getFragmentManager(), getPageName());
    }

    public String getFindAccountText() {
        return getString(C2956R.string.aliuser_find_account);
    }
}
