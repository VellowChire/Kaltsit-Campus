package com.ali.user.mobile.login.p022ui;

import android.annotation.TargetApi;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.telephony.PhoneNumberFormattingTextWatcher;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.base.UIBaseConstants;
import com.ali.user.mobile.base.helper.BroadCastHelper;
import com.ali.user.mobile.base.p020ui.BaseFragment;
import com.ali.user.mobile.common.api.AliUserLogin;
import com.ali.user.mobile.common.api.LoginApprearanceExtensions;
import com.ali.user.mobile.helper.ActivityUIHelper;
import com.ali.user.mobile.log.ApiReferer;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.CommonUICallback;
import com.ali.user.mobile.login.LoginFrom;
import com.ali.user.mobile.login.action.LoginResActions;
import com.ali.user.mobile.login.model.LoginConstant;
import com.ali.user.mobile.login.presenter.BioPresenter;
import com.ali.user.mobile.login.presenter.FaceLoginPresenter;
import com.ali.user.mobile.login.presenter.RegionPresenter;
import com.ali.user.mobile.login.presenter.UserLoginPresenter;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.RegionInfo;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.p025ui.widget.BottomMenuFragment;
import com.ali.user.mobile.p025ui.widget.MenuItem;
import com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener;
import com.ali.user.mobile.register.RegistConstants;
import com.ali.user.mobile.register.p023ui.AliUserRegisterChoiceRegionActivity;
import com.ali.user.mobile.register.p023ui.RegionDialogFragment;
import com.ali.user.mobile.register.p023ui.RegionListener;
import com.ali.user.mobile.rpc.HistoryAccount;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.ali.user.mobile.utils.CountryUtil;
import com.ali.user.mobile.utils.ElderUtil;
import com.ali.user.mobile.utils.StringUtil;
import com.ali.user.mobile.utils.UTConstans;
import com.alibaba.fastjson.JSON;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.login4android.config.LoginSwitch;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AliUserLoginFragment extends BaseLoginFragment implements UserLoginView {
    protected static final String TAG = "AliUserLoginFragment";
    private boolean isInBindMode;
    protected View mAccountClearBtn;
    protected EditText mAccountET;
    protected TextView mAccountTV;
    protected String mCurrentAccount;
    protected String mCurrentPassword;
    protected String mCurrentSelectedAccount;
    protected LinearLayout mFirstLoginLL;
    protected TextView mForgetPasswordTV;
    protected LinearLayout mHistoryLoginLL;
    protected Button mLoginBtn;
    protected LinearLayout mLoginBtnLL;
    protected LinearLayout mLoginLL;
    protected View mPasswordClearBtn;
    protected EditText mPasswordET;
    protected TextView mRegTV;
    protected RegionInfo mRegionInfo;
    protected RegionPresenter mRegionPresenter;
    protected TextView mRegionTV;
    protected ImageView mShowPasswordIV;
    protected String mSource;
    protected TextView mSwitchFaceLoginBtn;
    protected TextView mSwitchMoreLoginBtn;
    protected TextView mSwitchSmsLoginBtn;
    public UserLoginPresenter mUserLoginPresenter;
    protected boolean isForceNormalMode = false;
    protected TextWatcher mTextWatcherAccount = null;
    protected TextWatcher mTextWatcherPassword = null;
    protected boolean mActiveLogin = false;
    protected LoginParam loginParam = null;
    private boolean checkcodeUT = true;
    protected boolean faceLoginEnable = false;
    protected boolean smsLoginEnable = false;

    public void beforeAccountChange() {
    }

    public void beforePasspordChange() {
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.login.p022ui.UserLoginView
    public void onPwdError() {
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initParams();
    }

    public void initParams() {
        Bundle arguments = getArguments();
        this.loginParam = null;
        if (arguments != null) {
            this.mPreviousChecked = arguments.getBoolean("check");
            String str = (String) arguments.get(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM);
            arguments.putString(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, "");
            if (!TextUtils.isEmpty(str)) {
                LoginParam loginParam = (LoginParam) JSON.parseObject(str, LoginParam.class);
                this.loginParam = loginParam;
                if (loginParam != null) {
                    this.mSource = loginParam.source;
                }
            }
            this.isForceNormalMode = arguments.getBoolean(LoginConstant.FORCE_NORMAL_MODE);
            this.mCurrentAccount = arguments.getString("account");
        }
        this.mUserLoginPresenter = new UserLoginPresenter(this, this.loginParam);
        this.mRegionPresenter = new RegionPresenter(this);
        this.mFaceLoginPresenter = new FaceLoginPresenter(this, this.loginParam);
        this.mBioPresenter = new BioPresenter(this, this.loginParam);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public int getLayoutContent() {
        return C2956R.layout.aliuser_fragment_user_login;
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment
    public void initViews(View view) {
        super.initViews(view);
        initTextWatcher();
        this.mLoginLL = (LinearLayout) view.findViewById(C2956R.id.aliuser_user_login_ll);
        EditText editText = (EditText) view.findViewById(C2956R.id.aliuser_login_account_et);
        this.mAccountET = editText;
        if (editText != null) {
            editText.setSingleLine();
        }
        this.mAccountClearBtn = view.findViewById(C2956R.id.aliuser_login_account_clear_iv);
        this.mHistoryLoginLL = (LinearLayout) view.findViewById(C2956R.id.aliuser_login_history_ll);
        this.mFirstLoginLL = (LinearLayout) view.findViewById(C2956R.id.aliuser_login_normal_ll);
        this.mAccountTV = (TextView) view.findViewById(C2956R.id.aliuser_login_account_tv);
        EditText editText2 = this.mAccountET;
        if (editText2 != null) {
            editText2.addTextChangedListener(this.mTextWatcherAccount);
            this.mAccountET.setTypeface(Typeface.SANS_SERIF);
        }
        EditText editText3 = (EditText) view.findViewById(C2956R.id.aliuser_login_password_et);
        this.mPasswordET = editText3;
        if (editText3 != null) {
            editText3.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.mPasswordET.addTextChangedListener(this.mTextWatcherPassword);
            this.mPasswordET.setTypeface(Typeface.SANS_SERIF);
        }
        this.mPasswordClearBtn = view.findViewById(C2956R.id.aliuser_login_password_clear_iv);
        Button button = (Button) view.findViewById(C2956R.id.aliuser_login_login_btn);
        this.mLoginBtn = button;
        if (button != null) {
            button.setEnabled(false);
        }
        TextView textView = (TextView) view.findViewById(C2956R.id.aliuser_login_forgot_password_tv);
        this.mForgetPasswordTV = textView;
        if (textView != null && !DataProviderFactory.getDataProvider().isNeedFindPassword()) {
            this.mForgetPasswordTV.setVisibility(8);
        }
        this.mShowPasswordIV = (ImageView) view.findViewById(C2956R.id.aliuser_login_show_password_btn);
        this.mRegionTV = (TextView) view.findViewById(C2956R.id.aliuser_region_tv);
        initRegionInfo();
        this.mLoginBtnLL = (LinearLayout) view.findViewById(C2956R.id.aliuser_login_login_btn_ll);
        TextView textView2 = (TextView) view.findViewById(C2956R.id.aliuser_reg_tv);
        this.mRegTV = textView2;
        if (textView2 != null && AliUserLogin.getAppreanceExtentions() != null && AliUserLogin.getAppreanceExtentions().needRegister()) {
            this.mRegTV.setVisibility(0);
        } else {
            TextView textView3 = this.mRegTV;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        }
        this.mSwitchSmsLoginBtn = (TextView) view.findViewById(C2956R.id.aliuser_login_switch_smslogin);
        try {
            this.mSwitchMoreLoginBtn = (TextView) view.findViewById(C2956R.id.aliuser_login_switch_more_login);
            this.mSwitchFaceLoginBtn = (TextView) view.findViewById(C2956R.id.aliuser_login_switch_face_login);
        } catch (Throwable unused) {
        }
        ImageView imageView = this.mShowPasswordIV;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        setOnClickListener(this.mLoginBtn, this.mForgetPasswordTV, this.mRegionTV, this.mAccountClearBtn, this.mPasswordClearBtn, this.mRegTV, this.mSwitchSmsLoginBtn, this.mSwitchMoreLoginBtn, this.mSwitchFaceLoginBtn);
        this.mUserLoginPresenter.onStart();
        this.mRegionPresenter.onStart();
        initMode();
        showPushLogoutAlertIfHas();
        if (!LoginSwitch.getSwitch(LoginSwitch.OPEN_LOGIN_PAGE_WHEN_IS_LOGIN, "false")) {
            BroadCastHelper.sendLocalBroadCast(new Intent(LoginResActions.LOGIN_OPEN_ACTION));
        }
        if (this.needAdaptElder) {
            ElderUtil.scaleTextSize(this.mProtocolTV, this.mRegTV, this.mAccountTV, this.mSwitchFaceLoginBtn, this.mSwitchMoreLoginBtn, this.mSwitchSmsLoginBtn, this.mLoginBtn, this.mForgetPasswordTV, this.mAccountET, this.mPasswordET);
        }
    }

    public void initRegionInfo() {
        if (this.mRegionTV == null || !DataProviderFactory.getDataProvider().enableMobilePwdLogin()) {
            return;
        }
        this.mRegionTV.setVisibility(0);
        RegionInfo currentRegion = DataProviderFactory.getDataProvider().getCurrentRegion();
        if (currentRegion == null || TextUtils.isEmpty(currentRegion.domain) || TextUtils.isEmpty(currentRegion.name) || TextUtils.isEmpty(currentRegion.code)) {
            currentRegion = CountryUtil.matchRegionFromLocal(getContext(), currentRegion == null ? "" : currentRegion.domain);
        }
        if (currentRegion != null) {
            this.mRegionInfo = currentRegion;
            LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
            if (appreanceExtentions != null && !appreanceExtentions.needCountryModule()) {
                this.mRegionTV.setVisibility(8);
            } else {
                this.mRegionTV.setVisibility(0);
                this.mRegionTV.setText(this.mRegionInfo.code);
            }
        }
        adjustMobileETMaxLength();
    }

    public void initMode() {
        if (this.isForceNormalMode || DataProviderFactory.getDataProvider().getMaxHistoryAccount() == 0) {
            this.isHistoryMode = false;
            this.historyHid = 0L;
            if (TextUtils.isEmpty(this.mCurrentAccount)) {
                switchMode(this.isHistoryMode, null);
                return;
            } else {
                this.mAccountET.setText(this.mCurrentAccount);
                return;
            }
        }
        UserLoginActivity userLoginActivity = this.mUserLoginActivity;
        if (userLoginActivity.hadReadHistory) {
            HistoryAccount historyAccount = userLoginActivity.mHistoryAccount;
            if (historyAccount != null) {
                this.isHistoryMode = true;
                this.historyHid = historyAccount.userId;
                switchToHistoryMode(historyAccount);
                return;
            } else {
                this.isHistoryMode = false;
                this.historyHid = 0L;
                switchMode(false, null);
                return;
            }
        }
        this.isHistoryMode = false;
        this.historyHid = 0L;
        switchMode(false, null);
    }

    private void initTextWatcher() {
        initAccountWatcher();
        this.mTextWatcherPassword = new TextWatcher() { // from class: com.ali.user.mobile.login.ui.AliUserLoginFragment.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (AliUserLoginFragment.this.mPasswordClearBtn != null) {
                    if (charSequence == null || charSequence.length() == 0) {
                        if (AliUserLoginFragment.this.mPasswordClearBtn.getVisibility() != 8) {
                            AliUserLoginFragment.this.mPasswordClearBtn.setVisibility(8);
                        }
                    } else if (AliUserLoginFragment.this.mPasswordClearBtn.getVisibility() != 0) {
                        AliUserLoginFragment.this.mPasswordClearBtn.setVisibility(0);
                    }
                }
                AliUserLoginFragment aliUserLoginFragment = AliUserLoginFragment.this;
                if (aliUserLoginFragment.mPasswordET == null) {
                    return;
                }
                aliUserLoginFragment.checkSignInable();
                if (charSequence == null || charSequence.length() <= 0 || !AliUserLoginFragment.this.checkcodeUT) {
                    return;
                }
                AliUserLoginFragment.this.checkcodeUT = false;
                AliUserLoginFragment.this.addControl("password_input");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                AliUserLoginFragment.this.beforePasspordChange();
            }
        };
    }

    public void initAccountWatcher() {
        this.mTextWatcherAccount = new TextWatcher() { // from class: com.ali.user.mobile.login.ui.AliUserLoginFragment.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (AliUserLoginFragment.this.mAccountClearBtn != null) {
                    if (charSequence == null || charSequence.length() == 0) {
                        if (AliUserLoginFragment.this.mAccountClearBtn.getVisibility() != 8) {
                            AliUserLoginFragment.this.mAccountClearBtn.setVisibility(8);
                        }
                    } else if (AliUserLoginFragment.this.mAccountClearBtn.getVisibility() != 0 && AliUserLoginFragment.this.mAccountClearBtn.isEnabled()) {
                        AliUserLoginFragment.this.mAccountClearBtn.setVisibility(0);
                    }
                }
                AliUserLoginFragment.this.checkSignInable();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                AliUserLoginFragment.this.beforeAccountChange();
            }
        };
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public void setLoginAccountInfo(String str) {
        this.mAccountET.setText(str);
    }

    @Override // com.ali.user.mobile.login.p022ui.UserLoginView
    public void clearPasswordInput() {
        EditText editText = this.mPasswordET;
        if (editText != null) {
            editText.setText("");
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public String getAccountName() {
        if (this.isHistoryMode) {
            return this.mCurrentSelectedAccount;
        }
        RegionInfo regionInfo = this.mRegionInfo;
        if (regionInfo == null || "+86".equals(regionInfo.code)) {
            return this.mAccountET.getText().toString().trim().replaceAll(TextNode.PADDING_TEXT, "");
        }
        return this.mRegionInfo.code.replace("+", "") + "-" + this.mAccountET.getText().toString().trim().replaceAll(TextNode.PADDING_TEXT, "");
    }

    public void checkSignInable() {
        String string = this.mAccountET.getText().toString();
        if (this.isHistoryMode) {
            string = this.mAccountTV.getText().toString();
        }
        this.mLoginBtn.setEnabled((TextUtils.isEmpty(string) || TextUtils.isEmpty(this.mPasswordET.getText().toString())) ? false : true);
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C2956R.id.aliuser_login_login_btn) {
            addCheckAction(LoginClickAction.ACTION_LOGIN);
            return;
        }
        if (id == C2956R.id.aliuser_login_forgot_password_tv) {
            addControl("Button-ForgetPwd");
            onForgetPasswordAction();
            return;
        }
        if (id == C2956R.id.aliuser_login_account_clear_iv) {
            onClearAccountBtnClickAction();
            return;
        }
        if (id == C2956R.id.aliuser_login_password_clear_iv) {
            this.mPasswordET.getEditableText().clear();
            return;
        }
        if (id == C2956R.id.aliuser_login_show_password_btn) {
            int selectionEnd = this.mPasswordET.getSelectionEnd();
            if (view.getTag() == null || !((Boolean) view.getTag()).booleanValue()) {
                this.mPasswordET.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                this.mShowPasswordIV.setImageResource(C2956R.drawable.aliuser_ic_visibility);
                this.mShowPasswordIV.setContentDescription(getString(C2956R.string.aliuser_assist_password_show));
                view.setTag(Boolean.TRUE);
                addControl("Button-ShowPwd");
            } else {
                this.mPasswordET.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.mShowPasswordIV.setImageResource(C2956R.drawable.aliuser_ic_visibility_off);
                this.mShowPasswordIV.setContentDescription(getString(C2956R.string.aliuser_assist_password_hide));
                view.setTag(Boolean.FALSE);
                addControl("Button-HidePwd");
            }
            if (selectionEnd > 0) {
                this.mPasswordET.setSelection(selectionEnd);
            }
            this.mPasswordET.postInvalidate();
            return;
        }
        if (id == C2956R.id.aliuser_login_switch_smslogin) {
            addControl(UTConstans.Controls.UT_CHOOSE_OTHER_SMS);
            switchToSmsLogin();
            return;
        }
        if (id == C2956R.id.aliuser_login_switch_face_login) {
            addCheckAction(LoginClickAction.ACTION_FACE);
            return;
        }
        if (id == C2956R.id.aliuser_login_switch_more_login) {
            addControl("Button-ChooseMoreLogin");
            showMoreLoginBottomMenu();
        } else {
            if (id == C2956R.id.aliuser_region_tv) {
                addControl("Button-Region");
                if (DataProviderFactory.getDataProvider().useRegionFragment()) {
                    applyRegion();
                    return;
                }
                Intent intent = new Intent(this.mAttachedActivity, (Class<?>) AliUserRegisterChoiceRegionActivity.class);
                intent.putExtra("from_login", true);
                this.mAttachedActivity.startActivityForResult(intent, 2001);
                return;
            }
            super.onClick(view);
        }
    }

    public void applyRegion() {
        this.mRegionPresenter.region(0);
    }

    public void onClearAccountBtnClickAction() {
        if (!DataProviderFactory.getDataProvider().isShowHistoryFragment() && !TextUtils.isEmpty(this.mAccountET.getText()) && !this.mAccountET.isEnabled()) {
            onDeleteAccount();
            this.mAccountET.setEnabled(true);
        } else {
            this.mAccountET.getEditableText().clear();
            this.mAccountET.setEnabled(true);
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public void switchAccount() {
        Intent intent = new Intent();
        intent.putExtra(LoginConstant.FORCE_NORMAL_MODE, true);
        UserLoginPresenter userLoginPresenter = this.mUserLoginPresenter;
        if (userLoginPresenter != null && userLoginPresenter.getLoginParam() != null) {
            LoginParam loginParam = new LoginParam();
            loginParam.source = this.mUserLoginPresenter.getLoginParam().source;
            intent.putExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, JSON.toJSONString(loginParam));
        }
        CheckBox checkBox = this.mProtocolCB;
        if (checkBox != null) {
            intent.putExtra("check", checkBox.isChecked());
        }
        UserLoginActivity userLoginActivity = this.mUserLoginActivity;
        if (userLoginActivity != null) {
            userLoginActivity.gotoPwdLoginFragment(intent);
        }
    }

    public void showMoreLoginBottomMenu() {
        if (isActive()) {
            BottomMenuFragment bottomMenuFragment = getBottomMenuFragment();
            ArrayList arrayList = new ArrayList();
            addFingeritem(bottomMenuFragment, arrayList);
            if (this.smsLoginEnable) {
                MenuItem menuItem = new MenuItem();
                menuItem.setText(getString(C2956R.string.aliuser_login_sms_login));
                menuItem.setMenuItemOnClickListener(new MenuItemOnClickListener(bottomMenuFragment, menuItem) { // from class: com.ali.user.mobile.login.ui.AliUserLoginFragment.3
                    @Override // com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener
                    public void onClickMenuItem(View view, MenuItem menuItem2) {
                        if (AliUserLoginFragment.this.isActive()) {
                            AliUserLoginFragment.this.addControl(UTConstans.Controls.UT_CHOOSE_OTHER_SMS);
                            AliUserLoginFragment.this.switchToSmsLogin();
                        }
                    }
                });
                arrayList.add(menuItem);
            }
            if (this.faceLoginEnable) {
                MenuItem menuItem2 = new MenuItem();
                menuItem2.setText(getString(C2956R.string.aliuser_scan_login_text));
                menuItem2.setMenuItemOnClickListener(new MenuItemOnClickListener(bottomMenuFragment, menuItem2) { // from class: com.ali.user.mobile.login.ui.AliUserLoginFragment.4
                    @Override // com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener
                    public void onClickMenuItem(View view, MenuItem menuItem3) {
                        if (AliUserLoginFragment.this.isActive()) {
                            AliUserLoginFragment.this.onCheckLogin(LoginClickAction.ACTION_FACE);
                        }
                    }
                });
                arrayList.add(menuItem2);
            }
            bottomMenuFragment.setMenuItems(arrayList);
            bottomMenuFragment.show(getFragmentManager(), getPageName());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        TextView textView;
        super.onActivityResult(i, i2, intent);
        if (i2 != -1 || i != 2001) {
            this.mUserLoginPresenter.onActivityResult(i, i2, intent);
            return;
        }
        if (intent != null) {
            RegionInfo regionInfo = (RegionInfo) intent.getParcelableExtra(RegistConstants.REGION_INFO);
            this.mRegionInfo = regionInfo;
            if (regionInfo == null || (textView = this.mRegionTV) == null) {
                return;
            }
            textView.setText(regionInfo.code);
            adjustMobileETMaxLength();
        }
    }

    public void adjustMobileETMaxLength() {
        RegionInfo regionInfo = this.mRegionInfo;
        if (regionInfo != null && TextUtils.equals("CN", regionInfo.domain) && DataProviderFactory.getDataProvider().enableMobilePwdLogin()) {
            this.mAccountET.setFilters(new InputFilter[]{new InputFilter.LengthFilter(20)});
            MobileTextWatcher mobileTextWatcher = new MobileTextWatcher(this.mAccountET, Locale.CHINA.getCountry());
            this.mTextWatcherAccount = mobileTextWatcher;
            this.mAccountET.addTextChangedListener(mobileTextWatcher);
            return;
        }
        this.mAccountET.setFilters(new InputFilter[]{new InputFilter.LengthFilter(20)});
        initAccountWatcher();
        this.mAccountET.addTextChangedListener(this.mTextWatcherAccount);
    }

    @TargetApi(21)
    public class MobileTextWatcher extends PhoneNumberFormattingTextWatcher {
        private WeakReference<EditText> editText;

        private MobileTextWatcher(EditText editText, String str) {
            super(str);
            this.editText = new WeakReference<>(editText);
        }

        @Override // android.telephony.PhoneNumberFormattingTextWatcher, android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (this.editText.get().getId() == C2956R.id.aliuser_login_mobile_et && AliUserLoginFragment.this.mAccountClearBtn != null) {
                if (charSequence == null || charSequence.length() == 0) {
                    if (AliUserLoginFragment.this.mAccountClearBtn.getVisibility() != 8) {
                        AliUserLoginFragment.this.mAccountClearBtn.setVisibility(8);
                    }
                } else if (AliUserLoginFragment.this.mAccountClearBtn.getVisibility() != 0 && AliUserLoginFragment.this.mAccountClearBtn.isEnabled()) {
                    AliUserLoginFragment.this.mAccountClearBtn.setVisibility(0);
                }
            }
            AliUserLoginFragment.this.checkSignInable();
        }
    }

    public void switchToSmsLogin() {
        EditText editText;
        Intent intent = new Intent();
        intent.putExtra(LoginConstant.FORCE_NORMAL_MODE, !this.isHistoryMode);
        if (!this.isHistoryMode && (editText = this.mAccountET) != null) {
            String string = editText.getText().toString();
            if (isMobileValid(string)) {
                intent.putExtra("account", string);
            }
        }
        CheckBox checkBox = this.mProtocolCB;
        if (checkBox != null) {
            intent.putExtra("check", checkBox.isChecked());
        }
        UserLoginPresenter userLoginPresenter = this.mUserLoginPresenter;
        if (userLoginPresenter != null && userLoginPresenter.getLoginParam() != null) {
            LoginParam loginParam = new LoginParam();
            loginParam.source = this.mUserLoginPresenter.getLoginParam().source;
            intent.putExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, JSON.toJSONString(loginParam));
        }
        this.mUserLoginActivity.gotoMobileLoginFragment(intent);
    }

    public boolean isMobileValid(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("^1[0-9]{10}$");
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public void onLoginAction() {
        LoginFrom.setCurrentLoginFrom("4");
        this.mActiveLogin = true;
        this.mCurrentAccount = getAccountName();
        this.mCurrentPassword = this.mPasswordET.getText().toString().trim();
        if (TextUtils.isEmpty(this.mCurrentAccount)) {
            showErrorMessage(C2956R.string.aliuser_sign_in_account_hint);
            return;
        }
        if (TextUtils.isEmpty(this.mCurrentPassword)) {
            showErrorMessage(C2956R.string.aliuser_sign_in_please_enter_password);
            return;
        }
        ActivityUIHelper activityUIHelper = this.mActivityHelper;
        if (activityUIHelper != null) {
            activityUIHelper.hideInputMethod();
        }
        this.mUserLoginPresenter.buildLoginParam(this.mCurrentAccount, this.mCurrentPassword);
        this.mUserLoginPresenter.getLoginParam().sdkTraceId = ApiReferer.generateTraceId(LoginType.LocalLoginType.PWD_LOGIN, getPageName());
        this.mUserLoginPresenter.getLoginParam().loginSourceType = LoginType.LocalLoginType.PWD_LOGIN;
        this.mUserLoginPresenter.getLoginParam().utPageName = getPageName();
        this.mUserLoginPresenter.getLoginParam().spm = getPageSpm();
        this.mUserLoginPresenter.getLoginParam().hid = this.historyHid;
        if (this.mUserLoginActivity != null) {
            this.mUserLoginPresenter.getLoginParam().alipayInstalled = this.mUserLoginActivity.mAlipayInstall;
        }
        HashMap map = new HashMap();
        map.put("sdkTraceId", this.mUserLoginPresenter.getLoginParam().sdkTraceId + "");
        UserTrackAdapter.control(getPageName(), getPageSpm(), UTConstant.CustomEvent.UT_LOGIN_ACTION, "", LoginType.LocalLoginType.PWD_LOGIN, map);
        if (LoginSwitch.isInABTestRegion(LoginSwitch.EXECUTOR, 10000)) {
            UserLoginPresenter userLoginPresenter = this.mUserLoginPresenter;
            userLoginPresenter.login(this.mAttachedActivity, userLoginPresenter.getLoginParam(), getUICallback());
        } else {
            this.mUserLoginPresenter.login();
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public CommonUICallback getUICallback() {
        return new CommonUICallback() { // from class: com.ali.user.mobile.login.ui.AliUserLoginFragment.5
            @Override // com.ali.user.mobile.login.CommonUICallback
            public void onResult(int i, Map<String, Object> map) {
                switch (i) {
                    case 5001:
                        AliUserLoginFragment.this.pwdErrorToSMS();
                        break;
                    case 5002:
                        AliUserLoginFragment.this.onFaceLogin(true);
                        break;
                    case 5003:
                        AliUserLoginFragment.this.goAlipay();
                        break;
                    case 5005:
                        if (AliUserLoginFragment.this.isActive() && LoginSwitch.getSwitch("show_password_hint", "true")) {
                            AliUserLoginFragment.this.mPasswordET.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                            AliUserLoginFragment.this.mShowPasswordIV.setImageResource(C2956R.drawable.aliuser_ic_visibility);
                            AliUserLoginFragment aliUserLoginFragment = AliUserLoginFragment.this;
                            aliUserLoginFragment.mShowPasswordIV.setContentDescription(aliUserLoginFragment.getString(C2956R.string.aliuser_assist_password_show));
                            AliUserLoginFragment.this.mShowPasswordIV.setTag(Boolean.TRUE);
                            UserTrackAdapter.sendControlUT(AliUserLoginFragment.this.getPageName(), "Button-ShowPwd");
                            break;
                        }
                        break;
                }
            }
        };
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public void onForgetPasswordAction() {
        String str;
        HistoryAccount historyAccount;
        String accountName = getAccountName();
        UserLoginPresenter userLoginPresenter = this.mUserLoginPresenter;
        if (userLoginPresenter != null && userLoginPresenter.getLoginParam() != null) {
            str = this.mUserLoginPresenter.mLoginParam.source;
        } else {
            str = "";
        }
        String str2 = str;
        if (!this.isHistoryMode || (historyAccount = this.mUserLoginActivity.mHistoryAccount) == null) {
            this.mUserLoginPresenter.fetchUrlAndToWebView(this.mAttachedActivity, accountName, LoginType.LocalLoginType.RETRIVE_PWD_LOGIN, str2);
            return;
        }
        if (historyAccount.alipayHid != 0) {
            alert("", this.mAttachedActivity.getResources().getString(C2956R.string.aliuser_alipay_findpwd), this.mAttachedActivity.getResources().getString(C2956R.string.aliuser_confirm), new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.login.ui.AliUserLoginFragment.6
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    ((BaseFragment) AliUserLoginFragment.this).mActivityHelper.dismissAlertDialog();
                }
            }, null, null);
        } else if (TextUtils.isEmpty(historyAccount.tokenKey) || getLoginSite() != 0) {
            this.mUserLoginPresenter.fetchUrlAndToWebView(this.mAttachedActivity, accountName, LoginType.LocalLoginType.RETRIVE_PWD_LOGIN, str2);
        } else {
            this.mUserLoginPresenter.fetchUrlAndToWebViewWithUserId(this.mAttachedActivity, accountName, this.mUserLoginActivity.mHistoryAccount.userId, str2);
        }
    }

    public void showErrorMessage(int i) {
        toast(getString(i), 0);
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public int getLoginSite() {
        HistoryAccount historyAccount;
        if (this.isHistoryMode && (historyAccount = this.mUserLoginActivity.mHistoryAccount) != null) {
            return historyAccount.getLoginSite();
        }
        return DataProviderFactory.getDataProvider().getSite();
    }

    @Override // com.ali.user.mobile.login.p022ui.UserLoginView
    public void showFindPasswordAlert(LoginParam loginParam, RpcResponse<LoginReturnData> rpcResponse) {
        showFindPasswordAlert(loginParam, rpcResponse, this.mUserLoginPresenter, this.mPasswordET, this.mShowPasswordIV);
    }

    public void switchToHistoryMode(HistoryAccount historyAccount) {
        if (isActivityAvaiable()) {
            String str = historyAccount.userInputName;
            this.mCurrentSelectedAccount = str;
            String strDataMasking = StringUtil.dataMasking(str);
            if (TextUtils.isEmpty(strDataMasking)) {
                return;
            }
            this.mAccountTV.setText(strDataMasking);
            updateAvatar(historyAccount.headImg);
            switchMode(this.isHistoryMode, historyAccount);
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public void switchMode(boolean z, HistoryAccount historyAccount) {
        UserLoginActivity userLoginActivity;
        EditText editText;
        boolean z2;
        try {
            if (z) {
                this.mFirstLoginLL.setVisibility(8);
                this.mHistoryLoginLL.setVisibility(0);
                this.smsLoginEnable = checkSMSLoginEnable(historyAccount);
                if (DataProviderFactory.getDataProvider().supportFaceLogin()) {
                    UserLoginActivity userLoginActivity2 = this.mUserLoginActivity;
                    if (userLoginActivity2.isFaceLoginEnvEnable || userLoginActivity2.isFaceLoginActivate) {
                        this.faceLoginEnable = true;
                    }
                }
                boolean zIsFingerEnable = isFingerEnable(historyAccount);
                this.fingerLoginEnable = zIsFingerEnable;
                if (zIsFingerEnable || ((z2 = this.smsLoginEnable) && this.faceLoginEnable)) {
                    this.mSwitchSmsLoginBtn.setVisibility(8);
                    this.mSwitchMoreLoginBtn.setVisibility(0);
                    this.mSwitchFaceLoginBtn.setVisibility(8);
                    ((RelativeLayout.LayoutParams) this.mSwitchMoreLoginBtn.getLayoutParams()).addRule(14, -1);
                } else if (z2) {
                    this.mSwitchSmsLoginBtn.setVisibility(0);
                    this.mSwitchMoreLoginBtn.setVisibility(8);
                    this.mSwitchFaceLoginBtn.setVisibility(8);
                    ((RelativeLayout.LayoutParams) this.mSwitchSmsLoginBtn.getLayoutParams()).addRule(14, -1);
                } else if (this.faceLoginEnable) {
                    this.mSwitchSmsLoginBtn.setVisibility(8);
                    this.mSwitchMoreLoginBtn.setVisibility(8);
                    this.mSwitchFaceLoginBtn.setVisibility(0);
                    ((RelativeLayout.LayoutParams) this.mSwitchFaceLoginBtn.getLayoutParams()).addRule(14, -1);
                } else {
                    this.mSwitchSmsLoginBtn.setVisibility(8);
                    this.mSwitchMoreLoginBtn.setVisibility(8);
                    this.mSwitchFaceLoginBtn.setVisibility(8);
                }
                TextView textView = this.mRegTV;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            } else {
                this.mFirstLoginLL.setVisibility(0);
                this.mHistoryLoginLL.setVisibility(8);
                if (DataProviderFactory.getDataProvider().supportMobileLogin()) {
                    this.mSwitchSmsLoginBtn.setVisibility(0);
                    ((RelativeLayout.LayoutParams) this.mSwitchSmsLoginBtn.getLayoutParams()).addRule(9);
                } else {
                    this.mSwitchSmsLoginBtn.setVisibility(8);
                }
                this.mSwitchMoreLoginBtn.setVisibility(8);
                this.mSwitchFaceLoginBtn.setVisibility(8);
                if (this.mRegTV != null && AliUserLogin.getAppreanceExtentions() != null && AliUserLogin.getAppreanceExtentions().needRegister()) {
                    this.mRegTV.setVisibility(0);
                } else {
                    TextView textView2 = this.mRegTV;
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                    }
                }
                if (!DataProviderFactory.getDataProvider().isShowHistoryFragment() && (userLoginActivity = this.mUserLoginActivity) != null && (editText = this.mAccountET) != null) {
                    HistoryAccount historyAccount2 = userLoginActivity.mHistoryAccount;
                    if (historyAccount2 != null && historyAccount2.hasPwd == 1) {
                        editText.setText(historyAccount2.userInputName);
                        this.mAccountET.setEnabled(false);
                    } else {
                        editText.setText("");
                        this.mAccountET.setEnabled(true);
                        this.mAccountET.requestFocus();
                    }
                }
            }
            if (getActivity() != null) {
                getActivity().invalidateOptionsMenu();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public String getPageName() {
        if (this.isHistoryMode) {
            return UTConstant.PageName.UT_PAGE_HISTORY_LOGIN;
        }
        return UTConstant.PageName.UT_PAGE_FIRST_LOGIN;
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public String getPageSpm() {
        return UTConstant.PageName.F_HISTORY_LOGIN;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        EditText editText = this.mAccountET;
        if (editText != null) {
            editText.removeTextChangedListener(this.mTextWatcherAccount);
        }
        EditText editText2 = this.mPasswordET;
        if (editText2 != null) {
            editText2.removeTextChangedListener(this.mTextWatcherPassword);
        }
        super.onDestroyView();
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        UserLoginPresenter userLoginPresenter = this.mUserLoginPresenter;
        if (userLoginPresenter != null) {
            userLoginPresenter.onDestory();
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public boolean isHistoryMode() {
        return this.isHistoryMode;
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.BaseView
    public void onGetRegion(List<RegionInfo> list) {
        if (isActive()) {
            RegionDialogFragment regionDialogFragment = new RegionDialogFragment();
            regionDialogFragment.setList(list);
            regionDialogFragment.setRegionListener(new RegionListener() { // from class: com.ali.user.mobile.login.ui.AliUserLoginFragment.7
                @Override // com.ali.user.mobile.register.p023ui.RegionListener
                public void onClick(RegionInfo regionInfo) {
                    AliUserLoginFragment aliUserLoginFragment = AliUserLoginFragment.this;
                    aliUserLoginFragment.mRegionInfo = regionInfo;
                    if (regionInfo != null) {
                        aliUserLoginFragment.mRegionTV.setText(regionInfo.code);
                        AliUserLoginFragment.this.adjustMobileETMaxLength();
                    }
                }
            });
            regionDialogFragment.setCurrentRegion(this.mRegionInfo);
            regionDialogFragment.setupAdapter(getActivity());
            regionDialogFragment.show(getActivity().getSupportFragmentManager(), "UserRegionDialog");
        }
    }
}
