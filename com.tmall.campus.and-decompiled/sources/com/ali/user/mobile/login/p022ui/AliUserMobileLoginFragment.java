package com.ali.user.mobile.login.p022ui;

import android.annotation.TargetApi;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.PhoneNumberFormattingTextWatcher;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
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
import com.ali.user.mobile.log.AppMonitorAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.CommonUICallback;
import com.ali.user.mobile.login.LoginFrom;
import com.ali.user.mobile.login.action.LoginResActions;
import com.ali.user.mobile.login.model.LoginConstant;
import com.ali.user.mobile.login.presenter.BioPresenter;
import com.ali.user.mobile.login.presenter.FaceLoginPresenter;
import com.ali.user.mobile.login.presenter.UserMobileLoginPresenter;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.RegionInfo;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.p025ui.widget.BottomMenuFragment;
import com.ali.user.mobile.p025ui.widget.CountDownButton;
import com.ali.user.mobile.p025ui.widget.MenuItem;
import com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener;
import com.ali.user.mobile.register.RegistConstants;
import com.ali.user.mobile.register.p023ui.AliUserRegisterChoiceRegionActivity;
import com.ali.user.mobile.register.p023ui.RegionDialogFragment;
import com.ali.user.mobile.register.p023ui.RegionListener;
import com.ali.user.mobile.rpc.HistoryAccount;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.utils.CountryUtil;
import com.ali.user.mobile.utils.ElderUtil;
import com.ali.user.mobile.utils.StringUtil;
import com.ali.user.mobile.utils.UTConstans;
import com.ali.user.open.core.util.ParamsConstants;
import com.alibaba.fastjson.JSON;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.config.LoginSwitch;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class AliUserMobileLoginFragment extends BaseLoginFragment implements UserMobileLoginView {
    protected static final String TAG = "AliUserMobileLoginFragment";
    protected String mCurrentAccount;
    protected String mCurrentSelectedAccount;
    protected LinearLayout mFirstLoginLL;
    protected LinearLayout mHistoryLoginLL;
    protected Button mLoginBtn;
    protected LinearLayout mLoginBtnShadow;
    protected View mMobileClearBtn;
    protected EditText mMobileET;
    protected UserMobileLoginPresenter mMobileLoginPresenter;
    protected TextView mMobileTV;
    protected TextWatcher mMobileTextWatcher;
    protected TextView mRegTV;
    protected RegionInfo mRegionInfo;
    protected TextView mRegionTV;
    protected LinearLayout mRootView;
    protected EditText mSMSCodeET;
    protected CountDownButton mSendSMSCodeBtn;
    protected TextWatcher mSmsCodeTextWatcher;
    protected TextView mSmsSuccessTipTV;
    protected String mSource;
    protected TextView mSwitchFaceLoginBtn;
    protected TextView mSwitchMoreLoginBtn;
    protected TextView mSwitchPwdLoginBtn;
    protected LinearLayout mVoiceRR;
    protected TextView mVoiceTV;
    protected int originalAccountETPadding;
    protected String snsBindProtocolUrl;
    protected boolean isVoice = false;
    protected boolean mActiveLogin = false;
    protected boolean isForceNormalMode = false;
    protected LoginParam loginParam = null;
    protected boolean hasSendSms = false;
    protected boolean isAutoSendSms = false;
    protected boolean snsSupportOverSeaMobile = true;
    protected boolean isBindPhone = false;
    protected boolean mobileUT = true;
    protected boolean checkcodeUT = true;
    protected boolean faceLoginEnable = false;
    protected boolean pwdLoginEnable = false;

    public int getMobileDefaultMaxLength() {
        return 20;
    }

    public int getMobileDefaultMinLength() {
        return 6;
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public void goAlipay() {
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public void goTaobao() {
    }

    @Override // com.ali.user.mobile.login.p022ui.UserMobileLoginView
    public void onSMSSendFail(RpcResponse rpcResponse) {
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
            try {
                this.mPreviousChecked = arguments.getBoolean("check");
                String str = (String) arguments.get(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM);
                arguments.putString(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, "");
                if (!TextUtils.isEmpty(str)) {
                    LoginParam loginParam = (LoginParam) JSON.parseObject(str, LoginParam.class);
                    this.loginParam = loginParam;
                    if (loginParam != null) {
                        this.snsSupportOverSeaMobile = loginParam.supportOverseaMobile;
                        this.snsBindProtocolUrl = loginParam.bindProtocolUrl;
                    }
                }
                this.isForceNormalMode = arguments.getBoolean(LoginConstant.FORCE_NORMAL_MODE);
                this.mCurrentAccount = arguments.getString("account");
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.isForceNormalMode = arguments.getBoolean(LoginConstant.FORCE_NORMAL_MODE);
            this.isBindPhone = arguments.getBoolean(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM_IS_BIND_PHONE);
            if (this.loginParam != null) {
                this.hasSendSms = !TextUtils.isEmpty(r1.smsSid);
                this.mSource = this.loginParam.source;
            }
            this.mCurrentAccount = arguments.getString("account");
            this.isAutoSendSms = arguments.getBoolean("autoSendSms");
        }
        this.mMobileLoginPresenter = new UserMobileLoginPresenter(this, this.loginParam);
        this.mFaceLoginPresenter = new FaceLoginPresenter(this, this.loginParam);
        this.mBioPresenter = new BioPresenter(this, this.loginParam);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public int getLayoutContent() {
        return C2956R.layout.aliuser_fragment_mobile_login;
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment
    public void initViews(View view) {
        super.initViews(view);
        this.mRootView = (LinearLayout) view.findViewById(C2956R.id.aliuser_root_ll);
        EditText editText = (EditText) view.findViewById(C2956R.id.aliuser_login_mobile_et);
        this.mMobileET = editText;
        if (editText != null) {
            editText.setSingleLine();
            LoginTextWatcher loginTextWatcher = new LoginTextWatcher(this.mMobileET);
            this.mMobileTextWatcher = loginTextWatcher;
            this.mMobileET.addTextChangedListener(loginTextWatcher);
        }
        this.mMobileClearBtn = view.findViewById(C2956R.id.aliuser_login_mobile_clear_iv);
        this.mRegionTV = (TextView) view.findViewById(C2956R.id.aliuser_region_tv);
        initRegionInfo();
        EditText editText2 = (EditText) view.findViewById(C2956R.id.aliuser_register_sms_code_et);
        this.mSMSCodeET = editText2;
        if (editText2 != null) {
            LoginTextWatcher loginTextWatcher2 = new LoginTextWatcher(editText2);
            this.mSmsCodeTextWatcher = loginTextWatcher2;
            this.mSMSCodeET.addTextChangedListener(loginTextWatcher2);
        }
        this.mSendSMSCodeBtn = (CountDownButton) view.findViewById(C2956R.id.aliuser_login_send_smscode_btn);
        this.mHistoryLoginLL = (LinearLayout) view.findViewById(C2956R.id.aliuser_login_history_ll);
        this.mFirstLoginLL = (LinearLayout) view.findViewById(C2956R.id.aliuser_login_normal_ll);
        this.mMobileTV = (TextView) view.findViewById(C2956R.id.aliuser_login_mobile_tv);
        this.mLoginBtn = (Button) view.findViewById(C2956R.id.aliuser_login_login_btn);
        TextView textView = (TextView) view.findViewById(C2956R.id.aliuser_login_switch_pwdlogin);
        this.mSwitchPwdLoginBtn = textView;
        if (this.isBindPhone) {
            textView.setVisibility(8);
            this.mLoginBtn.setText(C2956R.string.aliuser_bind_and_login_title);
        }
        this.mSwitchMoreLoginBtn = (TextView) view.findViewById(C2956R.id.aliuser_login_switch_more_login);
        this.mSwitchFaceLoginBtn = (TextView) view.findViewById(C2956R.id.aliuser_login_switch_face_login);
        TextView textView2 = (TextView) view.findViewById(C2956R.id.aliuser_reg_tv);
        this.mRegTV = textView2;
        if (textView2 != null && AliUserLogin.getAppreanceExtentions() != null && !AliUserLogin.getAppreanceExtentions().needRegister()) {
            this.mRegTV.setVisibility(8);
        }
        this.mSmsSuccessTipTV = (TextView) view.findViewById(C2956R.id.aliuser_send_sms_success_tip);
        try {
            this.mVoiceRR = (LinearLayout) view.findViewById(C2956R.id.aliuser_login_voice_rr);
            TextView textView3 = (TextView) view.findViewById(C2956R.id.aliuser_login_send_voicecode_tv);
            this.mVoiceTV = textView3;
            if (textView3 != null) {
                textView3.setOnClickListener(new View.OnClickListener() { // from class: com.ali.user.mobile.login.ui.AliUserMobileLoginFragment.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        AliUserMobileLoginFragment aliUserMobileLoginFragment = AliUserMobileLoginFragment.this;
                        aliUserMobileLoginFragment.isVoice = true;
                        aliUserMobileLoginFragment.addControl("Button-SendVoiceCode");
                        AliUserMobileLoginFragment.this.onSendSMSAction();
                    }
                });
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.mLoginBtnShadow = (LinearLayout) view.findViewById(C2956R.id.aliuser_login_login_btn_ll);
        setOnClickListener(this.mLoginBtn, this.mSendSMSCodeBtn, this.mRegTV, this.mSwitchPwdLoginBtn, this.mRegionTV, this.mMobileClearBtn, this.mSwitchMoreLoginBtn, this.mSwitchFaceLoginBtn);
        this.mMobileLoginPresenter.onStart();
        initMode();
        showPushLogoutAlertIfHas();
        if (this.hasSendSms) {
            onSendSMSSuccess(59000L, true);
        }
        if (!LoginSwitch.getSwitch(LoginSwitch.OPEN_LOGIN_PAGE_WHEN_IS_LOGIN, "false")) {
            BroadCastHelper.sendLocalBroadCast(new Intent(LoginResActions.LOGIN_OPEN_ACTION));
        }
        if (this.needAdaptElder) {
            ElderUtil.scaleTextSize(this.mProtocolTV, this.mMobileTV, this.mLoginBtn, this.mVoiceTV, this.mRegionTV, this.mRegTV, this.mMobileET, this.mSMSCodeET, this.mSendSMSCodeBtn, this.mSwitchPwdLoginBtn, this.mSwitchFaceLoginBtn, this.mSwitchMoreLoginBtn);
        }
    }

    public void initMode() {
        if (this.isForceNormalMode || DataProviderFactory.getDataProvider().getMaxHistoryAccount() == 0) {
            this.isHistoryMode = false;
            this.historyHid = 0L;
            if (TextUtils.isEmpty(this.mCurrentAccount)) {
                switchMode(this.isHistoryMode, null);
                return;
            } else {
                setLoginAccountInfo(this.mCurrentAccount);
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

    public void initRegionInfo() {
        TextView textView;
        TextView textView2;
        LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
        if (appreanceExtentions != null && !appreanceExtentions.needCountryModule() && (textView2 = this.mRegionTV) != null) {
            textView2.setVisibility(8);
        } else {
            RegionInfo currentRegion = DataProviderFactory.getDataProvider().getCurrentRegion();
            if (currentRegion == null || TextUtils.isEmpty(currentRegion.domain) || TextUtils.isEmpty(currentRegion.name) || TextUtils.isEmpty(currentRegion.code)) {
                currentRegion = CountryUtil.matchRegionFromLocal(getContext(), currentRegion == null ? "" : currentRegion.domain);
            }
            if (currentRegion != null && (textView = this.mRegionTV) != null) {
                this.mRegionInfo = currentRegion;
                textView.setVisibility(0);
                this.mRegionTV.setText(this.mRegionInfo.code);
                resizeMobileETPadding();
            }
        }
        adjustMobileETMaxLength();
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
            AliUserMobileLoginFragment.this.onAccountTextChanged(this.editText.get(), charSequence);
        }
    }

    public class LoginTextWatcher implements TextWatcher {
        private WeakReference<EditText> editText;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        private LoginTextWatcher(EditText editText) {
            this.editText = new WeakReference<>(editText);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            AliUserMobileLoginFragment.this.onAccountTextChanged(this.editText.get(), charSequence);
        }
    }

    public void onAccountTextChanged(EditText editText, CharSequence charSequence) {
        if (editText.getId() == C2956R.id.aliuser_login_mobile_et && this.mMobileClearBtn != null) {
            if (charSequence == null || charSequence.length() == 0) {
                if (this.mMobileClearBtn.getVisibility() != 8) {
                    this.mMobileClearBtn.setVisibility(8);
                }
            } else {
                if (this.mobileUT) {
                    this.mobileUT = false;
                    addControl("InputPhone");
                }
                if (this.mMobileClearBtn.getVisibility() != 0 && this.mMobileClearBtn.isEnabled()) {
                    this.mMobileClearBtn.setVisibility(0);
                }
            }
        } else if (editText.getId() == C2956R.id.aliuser_register_sms_code_et && charSequence != null && charSequence.length() > 0 && this.checkcodeUT) {
            this.checkcodeUT = false;
            addControl("InputCode");
        }
        checkSignInable(editText);
    }

    public void checkSignInable(EditText editText) {
        EditText editText2 = this.mMobileET;
        boolean z = false;
        if (editText2 == null || this.mSMSCodeET == null) {
            this.mLoginBtn.setEnabled(false);
            return;
        }
        if (editText == null) {
            return;
        }
        String string = editText2.getText().toString();
        if (this.isHistoryMode) {
            string = this.mMobileTV.getText().toString();
        }
        if (editText.getId() == C2956R.id.aliuser_login_mobile_et) {
            updateSendSMSBtnEnable(string);
        }
        String string2 = this.mSMSCodeET.getText().toString();
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && string2.length() >= 4) {
            z = true;
        }
        this.mLoginBtn.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSendSMSBtnEnable(String str) {
        if (TextUtils.isEmpty(str) || this.mSendSMSCodeBtn.isCountDowning() || !isMobileValid(str)) {
            this.mSendSMSCodeBtn.setEnabled(false);
        } else {
            this.mSendSMSCodeBtn.setEnabled(true);
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public void setLoginAccountInfo(String str) {
        if (str.contains("-")) {
            String[] strArrSplit = str.split("-");
            if (strArrSplit.length > 1) {
                String str2 = strArrSplit[0];
                String str3 = strArrSplit[1];
                if (this.mMobileET != null && TextUtils.isEmpty(getAccountName()) && !TextUtils.isEmpty(str3)) {
                    this.mMobileET.setText(str3);
                }
                if (this.mRegionTV == null || TextUtils.isEmpty(str2)) {
                    return;
                }
                this.mRegionTV.setText("+" + str2);
                RegionInfo regionInfo = new RegionInfo();
                this.mRegionInfo = regionInfo;
                regionInfo.code = str2;
                return;
            }
            return;
        }
        if (isMobileValid(str)) {
            this.mMobileET.setText(str);
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.UserMobileLoginView
    public void onSendSMSSuccess(long j, boolean z) {
        showSendSMSTip(z);
        this.mSendSMSCodeBtn.startCountDown(j, 1000L);
        this.mSMSCodeET.postDelayed(new Runnable() { // from class: com.ali.user.mobile.login.ui.AliUserMobileLoginFragment.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AliUserMobileLoginFragment.this.mSMSCodeET.requestFocus();
                    ((InputMethodManager) ((BaseFragment) AliUserMobileLoginFragment.this).mAttachedActivity.getSystemService("input_method")).showSoftInput(AliUserMobileLoginFragment.this.mSMSCodeET, 0);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }, 100L);
        if (this.isVoice) {
            LinearLayout linearLayout = this.mVoiceRR;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            TextView textView = this.mSmsSuccessTipTV;
            if (textView != null) {
                textView.setText(C2956R.string.aliuser_voice_code_success_hint);
                return;
            }
            return;
        }
        TextView textView2 = this.mSmsSuccessTipTV;
        if (textView2 != null) {
            textView2.setText(getString(C2956R.string.aliuser_sms_code_success_hint));
        }
        if (!DataProviderFactory.getDataProvider().isEnableVoiceMsg() || "86".equals(getPhoneCode())) {
            return;
        }
        this.mSendSMSCodeBtn.setTickListener(new CountDownButton.CountListener() { // from class: com.ali.user.mobile.login.ui.AliUserMobileLoginFragment.3
            @Override // com.ali.user.mobile.ui.widget.CountDownButton.CountListener
            public void onTick(long j2) {
                String strTrim = AliUserMobileLoginFragment.this.mSMSCodeET.getText().toString().trim();
                AliUserMobileLoginFragment aliUserMobileLoginFragment = AliUserMobileLoginFragment.this;
                if (aliUserMobileLoginFragment.isVoice || 29 != j2 / 1000 || "86".equals(aliUserMobileLoginFragment.getPhoneCode()) || !TextUtils.isEmpty(strTrim)) {
                    return;
                }
                TextView textView3 = AliUserMobileLoginFragment.this.mSmsSuccessTipTV;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
                LinearLayout linearLayout2 = AliUserMobileLoginFragment.this.mVoiceRR;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
            }
        });
    }

    public void showSendSMSTip(boolean z) {
        TextView textView;
        if (!z || (textView = this.mSmsSuccessTipTV) == null) {
            return;
        }
        textView.setVisibility(0);
    }

    @Override // com.ali.user.mobile.login.p022ui.UserMobileLoginView
    public void onSMSOverLimit(RpcResponse rpcResponse) {
        if (isActive() && rpcResponse != null && rpcResponse.code == 14100) {
            onSendSMSSuccess(60000L, false);
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public String getAccountName() {
        if (this.isHistoryMode) {
            return this.mCurrentSelectedAccount;
        }
        String strTrim = this.mMobileET.getText().toString().trim();
        if (strTrim.contains(AtomString.ATOM__star_)) {
            return this.mCurrentSelectedAccount;
        }
        return strTrim.replaceAll(TextNode.PADDING_TEXT, "");
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C2956R.id.aliuser_login_login_btn) {
            addCheckAction(LoginClickAction.ACTION_LOGIN);
            return;
        }
        if (id == C2956R.id.aliuser_login_send_smscode_btn) {
            this.isVoice = false;
            addCheckAction(LoginClickAction.ACTION_SEND_SMS);
            return;
        }
        if (id == C2956R.id.aliuser_login_switch_pwdlogin) {
            addControl(UTConstans.Controls.UT_CHOOSE_OHTER_PWD);
            switchToPwdLogin();
            return;
        }
        if (id == C2956R.id.aliuser_login_switch_more_login) {
            addControl("Button-ChooseMoreLogin");
            showMoreLoginBottomMenu();
            return;
        }
        if (id == C2956R.id.aliuser_login_switch_face_login) {
            addCheckAction(LoginClickAction.ACTION_FACE);
            return;
        }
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
        if (id == C2956R.id.aliuser_login_mobile_clear_iv) {
            onClearAccountBtnClickAction();
        } else {
            super.onClick(view);
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public void doRealAction(int i) {
        if (i == 0) {
            onLoginAction();
            return;
        }
        if (i == 2) {
            onFaceLogin(true);
            return;
        }
        if (i == 3) {
            onSendSMSAction();
            return;
        }
        if (i == LoginClickAction.ACTION_TAOBAO) {
            goTaobao();
        } else if (i == LoginClickAction.ACTION_ALIPAY) {
            goAlipay();
        } else {
            super.doRealAction(i);
        }
    }

    public void onClearAccountBtnClickAction() {
        if (!DataProviderFactory.getDataProvider().isShowHistoryFragment() && !TextUtils.isEmpty(this.mMobileET.getText()) && !this.mMobileET.isEnabled()) {
            onDeleteAccount();
            return;
        }
        this.mMobileET.getEditableText().clear();
        this.mMobileET.setEnabled(true);
        this.isVoice = false;
        setTipGone();
        LinearLayout linearLayout = this.mVoiceRR;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    public void setTipGone() {
        TextView textView = this.mSmsSuccessTipTV;
        if (textView != null) {
            textView.setVisibility(4);
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public void switchAccount() {
        Intent intent = new Intent();
        intent.putExtra(LoginConstant.FORCE_NORMAL_MODE, true);
        CheckBox checkBox = this.mProtocolCB;
        if (checkBox != null) {
            intent.putExtra("check", checkBox.isChecked());
        }
        UserMobileLoginPresenter userMobileLoginPresenter = this.mMobileLoginPresenter;
        if (userMobileLoginPresenter != null && userMobileLoginPresenter.getLoginParam() != null) {
            LoginParam loginParam = new LoginParam();
            loginParam.source = this.mMobileLoginPresenter.getLoginParam().source;
            intent.putExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, JSON.toJSONString(loginParam));
        }
        UserLoginActivity userLoginActivity = this.mUserLoginActivity;
        if (userLoginActivity != null) {
            userLoginActivity.gotoMobileLoginFragment(intent);
        }
    }

    public void showMoreLoginBottomMenu() {
        if (isActive()) {
            BottomMenuFragment bottomMenuFragment = getBottomMenuFragment();
            ArrayList arrayList = new ArrayList();
            addFingeritem(bottomMenuFragment, arrayList);
            if (this.pwdLoginEnable) {
                MenuItem menuItem = new MenuItem();
                menuItem.setText(getString(C2956R.string.aliuser_login_pwd_login));
                menuItem.setMenuItemOnClickListener(new MenuItemOnClickListener(bottomMenuFragment, menuItem) { // from class: com.ali.user.mobile.login.ui.AliUserMobileLoginFragment.4
                    @Override // com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener
                    public void onClickMenuItem(View view, MenuItem menuItem2) {
                        if (AliUserMobileLoginFragment.this.isActive()) {
                            AliUserMobileLoginFragment aliUserMobileLoginFragment = AliUserMobileLoginFragment.this;
                            if (aliUserMobileLoginFragment.mUserLoginActivity != null) {
                                aliUserMobileLoginFragment.addControl(UTConstans.Controls.UT_CHOOSE_OHTER_PWD);
                                AliUserMobileLoginFragment.this.switchToPwdLogin();
                            }
                        }
                    }
                });
                arrayList.add(menuItem);
            }
            if (this.faceLoginEnable) {
                MenuItem menuItem2 = new MenuItem();
                menuItem2.setText(getString(C2956R.string.aliuser_scan_login_text));
                menuItem2.setMenuItemOnClickListener(new MenuItemOnClickListener(bottomMenuFragment, menuItem2) { // from class: com.ali.user.mobile.login.ui.AliUserMobileLoginFragment.5
                    @Override // com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener
                    public void onClickMenuItem(View view, MenuItem menuItem3) {
                        if (AliUserMobileLoginFragment.this.isActive()) {
                            AliUserMobileLoginFragment aliUserMobileLoginFragment = AliUserMobileLoginFragment.this;
                            if (aliUserMobileLoginFragment.mUserLoginActivity != null) {
                                aliUserMobileLoginFragment.addCheckAction(LoginClickAction.ACTION_FACE);
                            }
                        }
                    }
                });
                arrayList.add(menuItem2);
            }
            bottomMenuFragment.setMenuItems(arrayList);
            bottomMenuFragment.show(getFragmentManager(), getPageName());
        }
    }

    public void onSendSMSAction() {
        String accountName = getAccountName();
        this.mCurrentAccount = accountName;
        if (TextUtils.isEmpty(accountName) || !isMobileValid(this.mCurrentAccount)) {
            showErrorMessage(C2956R.string.aliuser_login_mobile_verify_hint);
            return;
        }
        Properties properties = new Properties();
        properties.setProperty("result", "CheckPass");
        UserTrackAdapter.sendUT(getPageName(), "CheckPhoneResult", null, null, properties);
        this.mMobileLoginPresenter.buildSMSLoginParam(this.mCurrentAccount, null, this.isVoice);
        this.mMobileLoginPresenter.getLoginParam().utPageName = getPageName();
        this.mMobileLoginPresenter.getLoginParam().spm = getPageSpm();
        this.mMobileLoginPresenter.getLoginParam().loginSourceType = LoginType.LocalLoginType.SMS_LOGIN;
        this.mMobileLoginPresenter.getLoginParam().sdkTraceId = ApiReferer.generateTraceId(LoginType.LocalLoginType.SMS_LOGIN, getPageName());
        this.mMobileLoginPresenter.getLoginParam().resendAlert = this.mUserLoginActivity.isNeedSMSCheck();
        this.mMobileLoginPresenter.getLoginParam().hid = this.historyHid;
        HashMap map = new HashMap();
        map.put("sdkTraceId", this.mMobileLoginPresenter.getLoginParam().sdkTraceId + "");
        UserTrackAdapter.control(getPageName(), getPageSpm(), UTConstans.CustomEvent.UT_SMS_ACTION, "", LoginType.LocalLoginType.SMS_LOGIN, map);
        AppMonitorAdapter.commitSuccess("Page_Member_Login", "loginMonitorPoint", "action=smsAction;biz=smsLogin;page=" + getPageName());
        if (LoginSwitch.isInABTestRegion(LoginSwitch.SMS_EXECUTOR, 10000)) {
            UserMobileLoginPresenter userMobileLoginPresenter = this.mMobileLoginPresenter;
            userMobileLoginPresenter.sendSMS(this.mAttachedActivity, userMobileLoginPresenter.getLoginParam(), getUICallback());
        } else {
            this.mMobileLoginPresenter.sendSMS();
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.UserMobileLoginView
    public String getCountryCode() {
        RegionInfo regionInfo = this.mRegionInfo;
        if (regionInfo != null && !TextUtils.isEmpty(regionInfo.domain)) {
            return this.mRegionInfo.domain;
        }
        return "CN";
    }

    @Override // com.ali.user.mobile.login.p022ui.UserMobileLoginView
    public String getPhoneCode() {
        HistoryAccount historyAccount;
        if (!this.isForceNormalMode) {
            UserLoginActivity userLoginActivity = this.mUserLoginActivity;
            if (userLoginActivity.hadReadHistory && (historyAccount = userLoginActivity.mHistoryAccount) != null) {
                String str = historyAccount.mobile;
                if (!TextUtils.isEmpty(str) && str.contains("-")) {
                    String[] strArrSplit = str.split("-");
                    if (strArrSplit.length > 0) {
                        return strArrSplit[0];
                    }
                }
            }
        }
        RegionInfo regionInfo = this.mRegionInfo;
        if (regionInfo != null && !TextUtils.isEmpty(regionInfo.code)) {
            return this.mRegionInfo.code.replace("+", "");
        }
        return "86";
    }

    public void switchToPwdLogin() {
        Intent intent = new Intent();
        intent.putExtra(LoginConstant.FORCE_NORMAL_MODE, !this.isHistoryMode);
        CheckBox checkBox = this.mProtocolCB;
        if (checkBox != null) {
            intent.putExtra("check", checkBox.isChecked());
        }
        UserMobileLoginPresenter userMobileLoginPresenter = this.mMobileLoginPresenter;
        if (userMobileLoginPresenter != null && userMobileLoginPresenter.getLoginParam() != null) {
            LoginParam loginParam = new LoginParam();
            loginParam.source = this.mMobileLoginPresenter.getLoginParam().source;
            intent.putExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, JSON.toJSONString(loginParam));
        }
        this.mUserLoginActivity.gotoPwdLoginFragment(intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 != -1 || i != 2001) {
            this.mMobileLoginPresenter.onActivityResult(i, i2, intent);
            return;
        }
        if (intent != null) {
            this.mRegionInfo = (RegionInfo) intent.getParcelableExtra(RegistConstants.REGION_INFO);
            EditText editText = this.mMobileET;
            if (editText != null) {
                Editable text = editText.getText();
                updateSendSMSBtnEnable(text == null ? "" : text.toString());
            }
            RegionInfo regionInfo = this.mRegionInfo;
            if (regionInfo != null) {
                this.mRegionTV.setText(regionInfo.code);
                resizeMobileETPadding();
                adjustMobileETMaxLength();
            }
        }
    }

    public void adjustMobileETMaxLength() {
        RegionInfo regionInfo = this.mRegionInfo;
        if (regionInfo != null && TextUtils.equals("CN", regionInfo.domain)) {
            this.mMobileET.setFilters(new InputFilter[]{new InputFilter.LengthFilter(20)});
            TextWatcher mobileTextWatcherAPI21 = getMobileTextWatcherAPI21();
            this.mMobileTextWatcher = mobileTextWatcherAPI21;
            this.mMobileET.addTextChangedListener(mobileTextWatcherAPI21);
            return;
        }
        EditText editText = this.mMobileET;
        if (editText != null) {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(20)});
            LoginTextWatcher loginTextWatcher = new LoginTextWatcher(this.mMobileET);
            this.mMobileTextWatcher = loginTextWatcher;
            this.mMobileET.addTextChangedListener(loginTextWatcher);
        }
    }

    public TextWatcher getMobileTextWatcherAPI21() {
        return new MobileTextWatcher(this.mMobileET, Locale.CHINA.getCountry());
    }

    public TextWatcher getMobileTextWatcher() {
        return new LoginTextWatcher(this.mMobileET);
    }

    public void resizeMobileETPadding() {
        this.mRegionTV.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.ali.user.mobile.login.ui.AliUserMobileLoginFragment.6
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                AliUserMobileLoginFragment aliUserMobileLoginFragment = AliUserMobileLoginFragment.this;
                if (aliUserMobileLoginFragment.originalAccountETPadding == 0) {
                    aliUserMobileLoginFragment.originalAccountETPadding = aliUserMobileLoginFragment.mMobileET.getPaddingLeft();
                }
                AliUserMobileLoginFragment.this.mRegionTV.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                AliUserMobileLoginFragment aliUserMobileLoginFragment2 = AliUserMobileLoginFragment.this;
                EditText editText = aliUserMobileLoginFragment2.mMobileET;
                int width = aliUserMobileLoginFragment2.mRegionTV.getWidth();
                AliUserMobileLoginFragment aliUserMobileLoginFragment3 = AliUserMobileLoginFragment.this;
                editText.setPadding(width + aliUserMobileLoginFragment3.originalAccountETPadding, aliUserMobileLoginFragment3.mMobileET.getPaddingTop(), AliUserMobileLoginFragment.this.mMobileClearBtn.getWidth() + 30, AliUserMobileLoginFragment.this.mMobileET.getPaddingBottom());
            }
        });
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public void onLoginAction() {
        LoginFrom.setCurrentLoginFrom("5");
        this.mActiveLogin = true;
        this.mCurrentAccount = getAccountName();
        String strTrim = this.mSMSCodeET.getText().toString().trim();
        if (TextUtils.isEmpty(this.mCurrentAccount) || !isMobileValid(this.mCurrentAccount)) {
            showErrorMessage(C2956R.string.aliuser_login_mobile_verify_hint);
            return;
        }
        if (TextUtils.isEmpty(strTrim)) {
            showErrorMessage(C2956R.string.aliuser_login_sms_code_hint);
            return;
        }
        if (this.mMobileLoginPresenter.getLoginParam() == null || (this.mMobileLoginPresenter.getLoginParam() != null && TextUtils.isEmpty(this.mMobileLoginPresenter.getLoginParam().smsSid))) {
            toast(getString(C2956R.string.aliuser_send_sms_first), 0);
            return;
        }
        ActivityUIHelper activityUIHelper = this.mActivityHelper;
        if (activityUIHelper != null) {
            activityUIHelper.hideInputMethod();
        }
        this.mMobileLoginPresenter.buildSMSLoginParam(this.mCurrentAccount, strTrim, this.isVoice);
        this.mMobileLoginPresenter.getLoginParam().hid = this.historyHid;
        HashMap map = new HashMap();
        map.put("sdkTraceId", this.mMobileLoginPresenter.getLoginParam().sdkTraceId + "");
        UserTrackAdapter.control(getPageName(), getPageSpm(), UTConstant.CustomEvent.UT_LOGIN_ACTION, "", LoginType.LocalLoginType.SMS_LOGIN, map);
        if (LoginSwitch.isInABTestRegion(LoginSwitch.SMS_EXECUTOR, 10000)) {
            UserMobileLoginPresenter userMobileLoginPresenter = this.mMobileLoginPresenter;
            userMobileLoginPresenter.login(this.mAttachedActivity, userMobileLoginPresenter.getLoginParam(), getUICallback());
        } else {
            this.mMobileLoginPresenter.login();
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public CommonUICallback getUICallback() {
        return new CommonUICallback() { // from class: com.ali.user.mobile.login.ui.AliUserMobileLoginFragment.7
            @Override // com.ali.user.mobile.login.CommonUICallback
            public void onResult(int i, Map<String, Object> map) {
                if (i != 5008 || map == null) {
                    return;
                }
                try {
                    AliUserMobileLoginFragment.this.onSendSMSSuccess(Long.parseLong((String) map.get("millSecond")), Boolean.parseBoolean(ParamsConstants.Key.PARAM_NEED_TOAST));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
    }

    public boolean isMobileValid(String str) {
        RegionInfo regionInfo;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (this.isHistoryMode || (regionInfo = this.mRegionInfo) == null || TextUtils.isEmpty(regionInfo.checkPattern)) {
            return str.length() >= getMobileDefaultMinLength() && str.length() <= getMobileDefaultMaxLength();
        }
        String strReplaceAll = str.replaceAll(TextNode.PADDING_TEXT, "");
        return (this.mRegionInfo.code.replace("+", "") + strReplaceAll).matches(this.mRegionInfo.checkPattern);
    }

    public void showErrorMessage(int i) {
        toast(getString(i), 0);
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public int getLoginSite() {
        UserLoginActivity userLoginActivity;
        HistoryAccount historyAccount;
        if (this.isHistoryMode && (userLoginActivity = this.mUserLoginActivity) != null && (historyAccount = userLoginActivity.mHistoryAccount) != null) {
            return historyAccount.getLoginSite();
        }
        return DataProviderFactory.getDataProvider().getSite();
    }

    @Override // com.ali.user.mobile.login.p022ui.UserMobileLoginView
    public void onCheckCodeError() {
        this.mSMSCodeET.setText("");
    }

    public void switchToHistoryMode(HistoryAccount historyAccount) {
        if (isActivityAvaiable()) {
            String str = historyAccount.mobile;
            this.mCurrentSelectedAccount = str;
            if (!TextUtils.isEmpty(str) && historyAccount.mobile.contains("-")) {
                String[] strArrSplit = historyAccount.mobile.split("-");
                if (strArrSplit.length > 1) {
                    this.mCurrentSelectedAccount = strArrSplit[1];
                }
            }
            String strDataMasking = StringUtil.dataMasking(historyAccount.mobile);
            if (TextUtils.isEmpty(strDataMasking)) {
                return;
            }
            switchMode(this.isHistoryMode, historyAccount);
            if (!TextUtils.isEmpty(historyAccount.headImg)) {
                updateAvatar(historyAccount.headImg);
            }
            this.mMobileTV.setText(strDataMasking);
            this.mSendSMSCodeBtn.setEnabled(true);
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public void switchMode(boolean z, HistoryAccount historyAccount) {
        UserLoginActivity userLoginActivity;
        try {
            if (z) {
                this.mFirstLoginLL.setVisibility(8);
                this.mHistoryLoginLL.setVisibility(0);
                if (historyAccount.hasPwd == 1 && DataProviderFactory.getDataProvider().supportPwdLogin()) {
                    this.pwdLoginEnable = true;
                }
                if (DataProviderFactory.getDataProvider().supportFaceLogin()) {
                    UserLoginActivity userLoginActivity2 = this.mUserLoginActivity;
                    if (userLoginActivity2.isFaceLoginEnvEnable || userLoginActivity2.isFaceLoginActivate) {
                        this.faceLoginEnable = true;
                    }
                }
                boolean zIsFingerEnable = isFingerEnable(historyAccount);
                this.fingerLoginEnable = zIsFingerEnable;
                boolean z2 = this.pwdLoginEnable;
                if ((z2 && this.faceLoginEnable) || zIsFingerEnable) {
                    this.mSwitchPwdLoginBtn.setVisibility(8);
                    this.mSwitchMoreLoginBtn.setVisibility(0);
                    this.mSwitchFaceLoginBtn.setVisibility(8);
                    ((RelativeLayout.LayoutParams) this.mSwitchMoreLoginBtn.getLayoutParams()).addRule(14, -1);
                } else if (z2) {
                    this.mSwitchPwdLoginBtn.setVisibility(0);
                    this.mSwitchMoreLoginBtn.setVisibility(8);
                    this.mSwitchFaceLoginBtn.setVisibility(8);
                    ((RelativeLayout.LayoutParams) this.mSwitchPwdLoginBtn.getLayoutParams()).addRule(14, -1);
                } else if (this.faceLoginEnable) {
                    this.mSwitchPwdLoginBtn.setVisibility(8);
                    this.mSwitchMoreLoginBtn.setVisibility(8);
                    this.mSwitchFaceLoginBtn.setVisibility(0);
                    ((RelativeLayout.LayoutParams) this.mSwitchFaceLoginBtn.getLayoutParams()).addRule(14, -1);
                } else {
                    this.mSwitchPwdLoginBtn.setVisibility(8);
                    this.mSwitchMoreLoginBtn.setVisibility(8);
                    this.mSwitchFaceLoginBtn.setVisibility(8);
                }
                this.mRegTV.setVisibility(8);
                if (this.isAutoSendSms) {
                    onSendSMSAction();
                }
            } else {
                if (DataProviderFactory.getDataProvider().supportRecommendLogin()) {
                    Intent intent = new Intent();
                    CheckBox checkBox = this.mProtocolCB;
                    if (checkBox != null) {
                        intent.putExtra("check", checkBox.isChecked());
                    }
                    this.mUserLoginActivity.switchToRecommendLogin(intent);
                    return;
                }
                this.mFirstLoginLL.setVisibility(0);
                resizeMobileETPadding();
                this.mHistoryLoginLL.setVisibility(8);
                if (DataProviderFactory.getDataProvider().supportPwdLogin()) {
                    this.mSwitchPwdLoginBtn.setVisibility(0);
                    ((RelativeLayout.LayoutParams) this.mSwitchPwdLoginBtn.getLayoutParams()).addRule(9);
                } else {
                    this.mSwitchPwdLoginBtn.setVisibility(8);
                }
                this.mSwitchMoreLoginBtn.setVisibility(8);
                this.mSwitchFaceLoginBtn.setVisibility(8);
                if (this.mRegTV != null && AliUserLogin.getAppreanceExtentions() != null && AliUserLogin.getAppreanceExtentions().needRegister()) {
                    this.mRegTV.setVisibility(0);
                }
                if (!DataProviderFactory.getDataProvider().isShowHistoryFragment() && (userLoginActivity = this.mUserLoginActivity) != null && this.mMobileET != null) {
                    HistoryAccount historyAccount2 = userLoginActivity.mHistoryAccount;
                    if (historyAccount2 != null && !TextUtils.isEmpty(historyAccount2.loginPhone)) {
                        this.mMobileET.setText(this.mUserLoginActivity.mHistoryAccount.mobile);
                        this.mMobileET.setEnabled(false);
                    } else {
                        this.mMobileET.setText("");
                        this.mMobileET.setEnabled(true);
                        this.mMobileET.requestFocus();
                    }
                }
            }
            if (getActivity() != null) {
                getActivity().invalidateOptionsMenu();
            }
        } catch (Throwable unused) {
        }
    }

    public void applyRegion() {
        this.mMobileLoginPresenter.region();
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.BaseView
    public void onGetRegion(List<RegionInfo> list) {
        if (isActive()) {
            RegionDialogFragment regionDialogFragment = new RegionDialogFragment();
            regionDialogFragment.setList(list);
            regionDialogFragment.setRegionListener(new RegionListener() { // from class: com.ali.user.mobile.login.ui.AliUserMobileLoginFragment.8
                @Override // com.ali.user.mobile.register.p023ui.RegionListener
                public void onClick(RegionInfo regionInfo) {
                    AliUserMobileLoginFragment aliUserMobileLoginFragment = AliUserMobileLoginFragment.this;
                    aliUserMobileLoginFragment.mRegionInfo = regionInfo;
                    EditText editText = aliUserMobileLoginFragment.mMobileET;
                    if (editText != null) {
                        Editable text = editText.getText();
                        AliUserMobileLoginFragment.this.updateSendSMSBtnEnable(text == null ? "" : text.toString());
                    }
                    AliUserMobileLoginFragment aliUserMobileLoginFragment2 = AliUserMobileLoginFragment.this;
                    RegionInfo regionInfo2 = aliUserMobileLoginFragment2.mRegionInfo;
                    if (regionInfo2 != null) {
                        aliUserMobileLoginFragment2.mRegionTV.setText(regionInfo2.code);
                        AliUserMobileLoginFragment.this.resizeMobileETPadding();
                        AliUserMobileLoginFragment.this.adjustMobileETMaxLength();
                    }
                }
            });
            regionDialogFragment.setCurrentRegion(this.mRegionInfo);
            regionDialogFragment.setupAdapter(getActivity());
            regionDialogFragment.show(getActivity().getSupportFragmentManager(), "MobileRegionDialog");
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public String getPageName() {
        if (this.isHistoryMode) {
            return UTConstant.PageName.UT_PAGE_SMS_LOGIN2;
        }
        return UTConstant.PageName.UT_PAGE_SMS_LOGIN1;
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public String getPageSpm() {
        return UTConstant.PageName.F_SMS2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        EditText editText = this.mMobileET;
        if (editText != null) {
            editText.removeTextChangedListener(this.mMobileTextWatcher);
        }
        EditText editText2 = this.mSMSCodeET;
        if (editText2 != null) {
            editText2.removeTextChangedListener(this.mSmsCodeTextWatcher);
        }
        super.onDestroyView();
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        UserMobileLoginPresenter userMobileLoginPresenter = this.mMobileLoginPresenter;
        if (userMobileLoginPresenter != null) {
            userMobileLoginPresenter.onDestory();
        }
        CountDownButton countDownButton = this.mSendSMSCodeBtn;
        if (countDownButton != null) {
            countDownButton.cancelCountDown();
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public boolean isHistoryMode() {
        return this.isHistoryMode;
    }
}
