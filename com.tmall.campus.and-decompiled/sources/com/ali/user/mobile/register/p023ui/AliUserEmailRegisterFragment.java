package com.ali.user.mobile.register.p023ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.base.p020ui.BaseFragment;
import com.ali.user.mobile.common.api.AliUserLogin;
import com.ali.user.mobile.common.api.LoginApprearanceExtensions;
import com.ali.user.mobile.data.model.SmsApplyResult;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.p022ui.LoginClickAction;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.OceanRegisterParam;
import com.ali.user.mobile.model.RegionInfo;
import com.ali.user.mobile.navigation.NavigatorManager;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.p025ui.widget.CountDownButton;
import com.ali.user.mobile.register.ProtocolModel;
import com.ali.user.mobile.register.presenter.MobileRegisterPresenter;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.service.NavigatorService;
import com.ali.user.mobile.service.ServiceFactory;
import com.ali.user.mobile.utils.ElderUtil;
import com.ali.user.mobile.utils.ProtocolHelper;
import com.ali.user.mobile.utils.UTConstans;
import com.alibaba.fastjson.JSON;
import com.beizi.fusion.BeiZiBiddingConstant;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.login4android.p1471ui.TaobaoRegProtocolDialogFragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class AliUserEmailRegisterFragment extends BaseFragment implements RegisterFormView, View.OnClickListener {
    public static final Pattern REG_EMAIL = Pattern.compile("^\\w+([-+.]\\w+)*@\\w+([-.]\\w+)*\\.\\w+([-.]\\w+)*$");
    protected boolean mCheckBoxSwitch;
    protected View mEmailClearBtn;
    protected EditText mEmailCodeET;
    protected TextWatcher mEmailCodeTextWatcher;
    protected EditText mEmailET;
    protected TextWatcher mEmailTextWatcher;
    protected EditText mPasswordET;
    protected TextView mPasswordHint;
    protected MobileRegisterPresenter mPresenter;
    protected boolean mPreviousChecked;
    protected CheckBox mProtocolCB;
    protected TextView mProtocolTV;
    protected Button mRegBtn;
    protected LinearLayout mRegBtnLL;
    protected CountDownButton mSendEmailCodeBtn;
    protected TextView mSmsSuccessTipTV;
    protected String mSource;
    protected TextView mWelcomeTV;
    protected Pattern REG_PASSWORD = Pattern.compile("^(?![0-9]+$)(?![a-zA-Z]+$)(?![`~!@#$%^&*()_\\-+=[{]};:',<.>/?|\\\"]+$)[!-~]{6,20}$");
    protected OceanRegisterParam mTraceParam = new OceanRegisterParam();
    private boolean emailUT = true;
    private boolean checkcodeUT = true;

    @Override // com.ali.user.mobile.base.BaseView
    public void onGetRegion(List<RegionInfo> list) {
    }

    @Override // com.ali.user.mobile.register.p023ui.RegisterFormView
    public void onNumAuthRegisterFail(RpcResponse rpcResponse) {
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.mPreviousChecked = getArguments().getBoolean("check");
        }
        createPresenter();
    }

    public void createPresenter() {
        this.mPresenter = new MobileRegisterPresenter(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        UserTrackAdapter.updatePageName(getActivity(), getPageName());
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        UserTrackAdapter.pageDisAppear(getActivity());
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public void initViews(View view) {
        super.initViews(view);
        EditText editText = (EditText) view.findViewById(C2956R.id.aliuser_register_email_et);
        this.mEmailET = editText;
        RegTextWatcher regTextWatcher = new RegTextWatcher(editText);
        this.mEmailTextWatcher = regTextWatcher;
        this.mEmailET.addTextChangedListener(regTextWatcher);
        EditText editText2 = (EditText) view.findViewById(C2956R.id.aliuser_register_email_code_et);
        this.mEmailCodeET = editText2;
        RegTextWatcher regTextWatcher2 = new RegTextWatcher(editText2);
        this.mEmailCodeTextWatcher = regTextWatcher2;
        this.mEmailCodeET.addTextChangedListener(regTextWatcher2);
        CountDownButton countDownButton = (CountDownButton) view.findViewById(C2956R.id.aliuser_register_send_emailcode_btn);
        this.mSendEmailCodeBtn = countDownButton;
        countDownButton.setOnClickListener(this);
        Button button = (Button) view.findViewById(C2956R.id.aliuser_register_reg_btn);
        this.mRegBtn = button;
        button.setOnClickListener(this);
        this.mRegBtnLL = (LinearLayout) view.findViewById(C2956R.id.aliuser_register_reg_btn_ll);
        this.mSmsSuccessTipTV = (TextView) view.findViewById(C2956R.id.aliuser_send_sms_success_tip);
        this.mWelcomeTV = (TextView) view.findViewById(C2956R.id.aliuser_register_tips_tv);
        this.mProtocolTV = (TextView) view.findViewById(C2956R.id.aliuser_protocol_tv);
        try {
            this.mPasswordET = (EditText) view.findViewById(C2956R.id.aliuser_register_password_et);
            this.mPasswordHint = (TextView) view.findViewById(C2956R.id.aliuser_register_password_tip);
        } catch (Throwable unused) {
        }
        try {
            CheckBox checkBox = (CheckBox) view.findViewById(C2956R.id.aliuser_reg_checkbox);
            this.mProtocolCB = checkBox;
            ProtocolHelper.setCheckBox(checkBox, getPageName(), getPageSpm(), true, this.mPreviousChecked);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        generateProtocol();
        View viewFindViewById = view.findViewById(C2956R.id.aliuser_register_email_clear_iv);
        this.mEmailClearBtn = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
        if (this.needAdaptElder) {
            TextView textView = this.mProtocolTV;
            ElderUtil.scaleTextSize(textView, textView, this.mEmailCodeET, this.mEmailET, this.mSendEmailCodeBtn, this.mRegBtn, this.mPasswordET, this.mWelcomeTV);
        }
    }

    public void generateProtocol() {
        ProtocolHelper.generateProtocol(getProtocolModel(), this.mAttachedActivity, this.mProtocolTV, getPageName(), getPageSpm(), true);
    }

    public ProtocolModel getProtocolModel() {
        return ProtocolHelper.getProtocolModel(this.mAttachedActivity, "", "");
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public int getLayoutContent() {
        return C2956R.layout.aliuser_fragment_email_register;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C2956R.id.aliuser_register_send_emailcode_btn) {
            addCheckAction(LoginClickAction.ACTION_REG_SEND_EMAIL);
        } else if (id == C2956R.id.aliuser_register_reg_btn) {
            addCheckAction(LoginClickAction.ACTION_REG);
        } else if (id == C2956R.id.aliuser_register_email_clear_iv) {
            clearEmail();
        }
    }

    public void addCheckAction(int i) {
        onCheckLogin(i);
    }

    public void onCheckLogin(final int i) {
        CheckBox checkBox = this.mProtocolCB;
        if (checkBox != null && !checkBox.isChecked()) {
            UserTrackAdapter.sendUT(getPageName(), "RegAgreement");
            final TaobaoRegProtocolDialogFragment taobaoRegProtocolDialogFragment = new TaobaoRegProtocolDialogFragment();
            taobaoRegProtocolDialogFragment.setNeedAdaptElder(true);
            taobaoRegProtocolDialogFragment.setFirst(false);
            taobaoRegProtocolDialogFragment.setPostiveBtnText(getString(C2956R.string.aliuser_agree));
            taobaoRegProtocolDialogFragment.setNegativeBtnText(getString(C2956R.string.aliuser_protocol_disagree));
            taobaoRegProtocolDialogFragment.setNagetive(new View.OnClickListener() { // from class: com.ali.user.mobile.register.ui.AliUserEmailRegisterFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (AliUserEmailRegisterFragment.this.isActive()) {
                        UserTrackAdapter.sendControlUT(AliUserEmailRegisterFragment.this.getPageName(), "Agreement_Button_Agree");
                        taobaoRegProtocolDialogFragment.dismissAllowingStateLoss();
                    }
                }
            });
            taobaoRegProtocolDialogFragment.setPositive(new View.OnClickListener() { // from class: com.ali.user.mobile.register.ui.AliUserEmailRegisterFragment.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (AliUserEmailRegisterFragment.this.isActive()) {
                        UserTrackAdapter.sendControlUT(AliUserEmailRegisterFragment.this.getPageName(), "Agreement_Button_Cancel");
                        taobaoRegProtocolDialogFragment.dismissAllowingStateLoss();
                        AliUserEmailRegisterFragment.this.mProtocolCB.setChecked(true);
                        AliUserEmailRegisterFragment.this.doRealAction(i);
                    }
                }
            });
            taobaoRegProtocolDialogFragment.show(getActivity().getSupportFragmentManager(), getPageName());
            return;
        }
        doRealAction(i);
    }

    public void doRealAction(int i) {
        if (i == LoginClickAction.ACTION_REG) {
            registerAction();
        } else if (i == LoginClickAction.ACTION_REG_SEND_EMAIL) {
            sendCodeAction();
        }
    }

    public void registerAction() {
        addControl("Button-Next");
        submitRegisterForm();
    }

    public void sendCodeAction() {
        addControl("Button-SendEmail");
        try {
            if (!isEmailValid(getEmail())) {
                toast(getString(C2956R.string.aliuser_sns_email_invalid), 0);
                return;
            }
            EditText editText = this.mEmailCodeET;
            if (editText != null) {
                editText.requestFocus();
            }
            this.mPresenter.sendSMS(buildRegisterParam());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void clearEmail() {
        this.mEmailET.getEditableText().clear();
        this.mEmailET.setEnabled(true);
        switchSendSMSTipVisibility(4);
    }

    public boolean isEmailValid(String str) {
        return !TextUtils.isEmpty(str) && REG_EMAIL.matcher(str).matches();
    }

    public boolean isPasswordValid(String str) {
        return !TextUtils.isEmpty(str) && this.REG_PASSWORD.matcher(str).matches();
    }

    public boolean submitRegisterForm() {
        EditText editText = this.mPasswordET;
        if (editText != null && !isPasswordValid(editText.getText().toString().trim())) {
            toast(getString(C2956R.string.aliuser_password_format_error), 0);
            return false;
        }
        if (TextUtils.isEmpty(this.mPresenter.getSessionId())) {
            toast(getString(C2956R.string.aliuser_send_sms_first), 0);
            return false;
        }
        if (TextUtils.isEmpty(this.mEmailCodeET.getText())) {
            toast(getString(C2956R.string.aliuser_sms_code_hint), 0);
            return false;
        }
        Properties properties = new Properties();
        properties.setProperty("monitor", "T");
        UserTrackAdapter.sendUT(getPageName(), UTConstans.CustomEvent.UT_REG_RPC_COMMIT, properties);
        UserTrackAdapter.sendUT(getPageName(), "single_register_commit", "", UTConstant.Args.UT_SMS_REG, properties);
        this.mPresenter.register(buildRegisterParam());
        return true;
    }

    public OceanRegisterParam buildRegisterParam() {
        OceanRegisterParam oceanRegisterParam = new OceanRegisterParam();
        oceanRegisterParam.email = getEmail();
        EditText editText = this.mEmailCodeET;
        if (editText != null) {
            oceanRegisterParam.checkCode = editText.getText().toString().trim();
        }
        EditText editText2 = this.mPasswordET;
        if (editText2 != null) {
            oceanRegisterParam.password = editText2.getText().toString().trim();
        }
        OceanRegisterParam oceanRegisterParam2 = this.mTraceParam;
        if (oceanRegisterParam2 != null) {
            oceanRegisterParam.loginSourcePage = oceanRegisterParam2.loginSourcePage;
            oceanRegisterParam.loginSourceType = oceanRegisterParam2.loginSourceType;
            oceanRegisterParam.traceId = oceanRegisterParam2.traceId;
        }
        HashMap map = new HashMap();
        oceanRegisterParam.externParams = map;
        map.put("accessCode", "email_reg");
        return oceanRegisterParam;
    }

    public String getEmail() {
        return this.mEmailET.getText().toString().trim().replaceAll(TextNode.PADDING_TEXT, "");
    }

    @Override // com.ali.user.mobile.register.p023ui.RegisterFormView
    public void onRegisterSuccess(String str) {
        Properties properties = new Properties();
        properties.setProperty("monitor", "T");
        properties.setProperty("site", DataProviderFactory.getDataProvider().getSite() + "");
        UserTrackAdapter.sendUT(getPageName(), UTConstant.CustomEvent.UT_SINGLE_LOGIN_COMMIT, "", "mobileRegister", properties);
        UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "single_register_success", "", getRegType(), properties);
        LoginParam loginParam = new LoginParam();
        if (!TextUtils.isEmpty(str)) {
            loginParam.token = str;
            loginParam.scene = BeiZiBiddingConstant.Adn.ADN_GDT;
            loginParam.tokenType = UTConstant.CustomEvent.UT_TYPE_SMS_LOGIN_TO_REG;
            loginParam.site = DataProviderFactory.getDataProvider().getSite();
        }
        OceanRegisterParam oceanRegisterParam = this.mTraceParam;
        if (oceanRegisterParam != null) {
            loginParam.utPageName = oceanRegisterParam.loginSourcePage;
            loginParam.spm = oceanRegisterParam.loginSourceSpm;
            loginParam.loginSourceType = oceanRegisterParam.loginSourceType;
            loginParam.sdkTraceId = oceanRegisterParam.traceId;
        }
        ((NavigatorService) ServiceFactory.getService(NavigatorService.class)).navToLoginPage(this.mAttachedActivity, JSON.toJSONString(loginParam), true);
    }

    @Override // com.ali.user.mobile.register.p023ui.RegisterFormView
    public void onRegisterFail(int i, String str) {
        Properties properties = new Properties();
        if (!TextUtils.isEmpty(str)) {
            properties.setProperty("regFailMsg", str);
        }
        UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "single_register_failure", String.valueOf(i), getRegType(), new Properties());
        if (TextUtils.isEmpty(str)) {
            str = getString(C2956R.string.aliuser_sever_error);
        }
        toast(str, 0);
    }

    @Override // com.ali.user.mobile.register.p023ui.RegisterFormView
    public void onSendSMSSuccess(long j, SmsApplyResult smsApplyResult) {
        switchSendSMSTipVisibility(0);
        this.mSendEmailCodeBtn.startCountDown(j, 1000L);
        TextView textView = this.mSmsSuccessTipTV;
        if (textView != null) {
            textView.setText(getString(C2956R.string.aliuser_sms_code_success_hint));
        }
    }

    public void switchSendSMSTipVisibility(int i) {
        TextView textView = this.mSmsSuccessTipTV;
        if (textView != null) {
            textView.setVisibility(i);
        }
    }

    public class RegTextWatcher implements TextWatcher {
        private WeakReference<EditText> editText;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public RegTextWatcher(EditText editText) {
            this.editText = new WeakReference<>(editText);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (this.editText.get().getId() == C2956R.id.aliuser_register_email_et && AliUserEmailRegisterFragment.this.mEmailClearBtn != null) {
                if (charSequence != null && charSequence.length() != 0) {
                    if (AliUserEmailRegisterFragment.this.emailUT) {
                        AliUserEmailRegisterFragment.this.emailUT = false;
                        UserTrackAdapter.sendUT(AliUserEmailRegisterFragment.this.getPageName(), "InputPhone");
                    }
                    if (AliUserEmailRegisterFragment.this.mEmailClearBtn.getVisibility() != 0 && AliUserEmailRegisterFragment.this.mEmailClearBtn.isEnabled()) {
                        AliUserEmailRegisterFragment.this.mEmailClearBtn.setVisibility(0);
                    }
                } else if (AliUserEmailRegisterFragment.this.mEmailClearBtn.getVisibility() != 8) {
                    AliUserEmailRegisterFragment.this.mEmailClearBtn.setVisibility(8);
                }
            } else if (this.editText.get().getId() == C2956R.id.aliuser_register_email_code_et && charSequence != null && charSequence.length() > 0 && AliUserEmailRegisterFragment.this.checkcodeUT) {
                AliUserEmailRegisterFragment.this.checkcodeUT = false;
                UserTrackAdapter.sendUT(AliUserEmailRegisterFragment.this.getPageName(), "InputCode");
            }
            AliUserEmailRegisterFragment.this.checkRegAble(this.editText.get());
        }
    }

    public void checkRegAble(EditText editText) {
        if (editText.getId() == C2956R.id.aliuser_register_email_et) {
            if (TextUtils.isEmpty(this.mEmailET.getText().toString()) || this.mSendEmailCodeBtn.isCountDowning()) {
                this.mSendEmailCodeBtn.setEnabled(false);
            } else {
                this.mSendEmailCodeBtn.setEnabled(true);
            }
        }
        String string = this.mEmailCodeET.getText().toString();
        if (TextUtils.isEmpty(this.mEmailET.getText().toString()) || TextUtils.isEmpty(string) || string.length() < 4) {
            this.mRegBtn.setEnabled(false);
            this.mRegBtnLL.setBackgroundDrawable(null);
        } else {
            this.mRegBtn.setEnabled(true);
        }
    }

    @Override // com.ali.user.mobile.register.p023ui.RegisterFormView
    public void onSMSSendFail(RpcResponse rpcResponse) {
        if (isActive()) {
            if (rpcResponse != null && rpcResponse.code != 4) {
                toast(rpcResponse.message, 0);
            } else {
                toast(getString(C2956R.string.aliuser_sever_error), 0);
                switchSendSMSTipVisibility(4);
            }
        }
    }

    @Override // com.ali.user.mobile.register.p023ui.RegisterFormView
    public void onH5(String str) {
        LoginParam loginParam = new LoginParam();
        OceanRegisterParam oceanRegisterParam = this.mTraceParam;
        if (oceanRegisterParam != null) {
            loginParam.utPageName = oceanRegisterParam.loginSourcePage;
            loginParam.spm = oceanRegisterParam.loginSourceSpm;
            loginParam.loginSourceType = oceanRegisterParam.loginSourceType;
        }
        NavigatorManager.getInstance().navToRegWebViewPage(this.mAttachedActivity, str, getPageName(), getRegType(), loginParam);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public void showLoading() {
        showProgress("");
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public void dismissLoading() {
        if (isActivityAvaiable()) {
            dismissProgress();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.mPresenter.onDestory();
        this.mEmailET.removeTextChangedListener(this.mEmailTextWatcher);
        EditText editText = this.mEmailCodeET;
        if (editText != null) {
            editText.removeTextChangedListener(this.mEmailCodeTextWatcher);
        }
        CountDownButton countDownButton = this.mSendEmailCodeBtn;
        if (countDownButton != null) {
            countDownButton.cancelCountDown();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPrepareOptionsMenu(Menu menu) {
        if (menu.findItem(C2956R.id.aliuser_menu_item_help) != null && menu.findItem(C2956R.id.aliuser_menu_item_more) != null) {
            menu.findItem(C2956R.id.aliuser_menu_item_more).setVisible(false);
            LoginApprearanceExtensions loginApprearanceExtensions = AliUserLogin.mAppreanceExtentions;
            if (loginApprearanceExtensions != null && !loginApprearanceExtensions.needHelp()) {
                menu.findItem(C2956R.id.aliuser_menu_item_help).setVisible(false);
            } else {
                menu.findItem(C2956R.id.aliuser_menu_item_help).setVisible(true);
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
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == C2956R.id.aliuser_menu_item_help) {
            addControl("Button-Help");
            AliUserRegisterActivity.goRegHelp(getBaseActivity());
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public String getPageName() {
        return UTConstans.PageName.UT_PAGE_EMAIL_REG;
    }

    @Override // com.ali.user.mobile.register.p023ui.RegisterFormView
    public String getRegType() {
        return UTConstant.Args.UT_EMAIL_REG;
    }
}
