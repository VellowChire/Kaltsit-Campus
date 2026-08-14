package com.ali.user.mobile.register.p023ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.base.p020ui.BaseActivity;
import com.ali.user.mobile.common.api.AliUserLogin;
import com.ali.user.mobile.common.api.LoginApprearanceExtensions;
import com.ali.user.mobile.data.model.SmsApplyResult;
import com.ali.user.mobile.log.ApiReferer;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.presenter.RegionPresenter;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.OceanRegisterParam;
import com.ali.user.mobile.model.RegionInfo;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.register.RegistConstants;
import com.ali.user.mobile.register.presenter.MobileRegisterPresenter;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.utils.CountryUtil;
import com.ali.user.mobile.utils.ElderUtil;
import com.ali.user.mobile.utils.MainThreadExecutor;
import com.ali.user.mobile.utils.ProtocolHelper;
import com.ali.user.mobile.utils.UTConstans;
import com.ali.user.mobile.webview.WebViewActivity;
import com.alibaba.fastjson.JSON;
import com.p1580ut.mini.UTAnalytics;
import java.util.HashMap;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class AliUserTwoStepMobileRegisterFragment extends AliUserMobileRegisterFragment {
    public static final String TAG = "login.twoStepMobileReg";
    protected String mMobileNum;
    protected boolean mPreviousChecked;

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment, com.ali.user.mobile.base.p020ui.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initParams();
    }

    private void initParams() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mMobileNum = arguments.getString(RegistConstants.REGISTER_MOBILE_NUM);
            try {
                this.mRegionInfo = (RegionInfo) JSON.parseObject(arguments.getString(RegistConstants.REGION_INFO), RegionInfo.class);
                this.mPresenter.setSessionId(arguments.getString("session_id"));
                this.mPresenter.setCodeLength(arguments.getString(RegistConstants.REGISTER_CODE_LENGTH));
                this.mPreviousChecked = arguments.getBoolean("check");
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment, androidx.fragment.app.Fragment
    public void onResume() {
        UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(getActivity(), new HashMap());
        super.onResume();
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment, com.ali.user.mobile.base.p020ui.BaseFragment
    public int getLayoutContent() {
        return C2956R.layout.aliuser_fragment_two_step_mobile_register;
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment, com.ali.user.mobile.base.p020ui.BaseFragment
    public void initViews(View view) {
        try {
            ((BaseActivity) getActivity()).getSupportActionBar().setTitle("");
            ((BaseActivity) getActivity()).setNavigationCloseIcon();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        EditText editText = (EditText) view.findViewById(C2956R.id.aliuser_register_mobile_et);
        this.mMobileET = editText;
        editText.postDelayed(new Runnable() { // from class: com.ali.user.mobile.register.ui.AliUserTwoStepMobileRegisterFragment.1
            @Override // java.lang.Runnable
            public void run() {
                EditText editText2;
                if (AliUserTwoStepMobileRegisterFragment.this.getContext() == null || !AliUserTwoStepMobileRegisterFragment.this.isActive() || (editText2 = AliUserTwoStepMobileRegisterFragment.this.mMobileET) == null) {
                    return;
                }
                editText2.requestFocus();
                AliUserTwoStepMobileRegisterFragment.this.mMobileET.requestFocusFromTouch();
                InputMethodManager inputMethodManager = (InputMethodManager) AliUserTwoStepMobileRegisterFragment.this.getContext().getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(AliUserTwoStepMobileRegisterFragment.this.mMobileET, 1);
                }
            }
        }, 300L);
        this.mRegBtnLL = (LinearLayout) view.findViewById(C2956R.id.aliuser_register_reg_btn_ll);
        Button button = (Button) view.findViewById(C2956R.id.aliuser_register_reg_btn);
        this.mRegBtn = button;
        button.setOnClickListener(this);
        this.mWelcomeTV = (TextView) view.findViewById(C2956R.id.aliuser_register_tips_tv);
        ((RelativeLayout) view.findViewById(C2956R.id.aliuser_region_rl)).setOnClickListener(this);
        TextView textView = (TextView) view.findViewById(C2956R.id.aliuser_region_tv);
        this.mRegionTV = textView;
        textView.setOnClickListener(this);
        initRegionInfo();
        this.mProtocolTV = (TextView) view.findViewById(C2956R.id.aliuser_protocol_tv);
        try {
            this.mCheckBoxSwitch = true;
            CheckBox checkBox = (CheckBox) view.findViewById(C2956R.id.aliuser_reg_checkbox);
            this.mProtocolCB = checkBox;
            ProtocolHelper.setCheckBox(this, checkBox, getPageName(), getPageSpm(), this.mCheckBoxSwitch, this.mPreviousChecked);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        generateProtocol();
        View viewFindViewById = view.findViewById(C2956R.id.aliuser_login_mobile_clear_iv);
        this.mMobileClearBtn = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
        if (!TextUtils.isEmpty(this.mMobileNum)) {
            this.mMobileET.setText(this.mMobileNum);
        }
        TextView textView2 = (TextView) view.findViewById(C2956R.id.aliuser_reg_func_menu);
        if (AliUserLogin.getAppreanceExtentions() != null && !AliUserLogin.getAppreanceExtentions().needHelp()) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setOnClickListener(this);
        }
        if (this.needAdaptElder) {
            ElderUtil.scaleTextSize(this.mMobileET, this.mRegionTV, this.mProtocolTV, this.mRegBtn, this.mWelcomeTV, textView2);
        }
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment
    public void createPresenter() {
        this.mPresenter = new MobileRegisterPresenter(this);
        this.mRegionPresenter = new RegionPresenter(this);
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment
    public void initRegionInfo() {
        RegionInfo regionInfo = this.mRegionInfo;
        if (regionInfo == null || TextUtils.isEmpty(regionInfo.code) || TextUtils.isEmpty(this.mRegionInfo.domain)) {
            RegionInfo currentRegion = DataProviderFactory.getDataProvider().getCurrentRegion();
            if (currentRegion == null || TextUtils.isEmpty(currentRegion.domain) || TextUtils.isEmpty(currentRegion.name) || TextUtils.isEmpty(currentRegion.code)) {
                currentRegion = CountryUtil.matchRegionFromLocal(getContext(), currentRegion == null ? "" : currentRegion.domain);
            }
            this.mRegionInfo = currentRegion;
        }
        LoginApprearanceExtensions appreanceExtentions = AliUserLogin.getAppreanceExtentions();
        if (appreanceExtentions != null && !appreanceExtentions.needCountryModule()) {
            this.mRegionTV.setVisibility(8);
        } else {
            RegionInfo regionInfo2 = this.mRegionInfo;
            if (regionInfo2 != null && !TextUtils.isEmpty(regionInfo2.code)) {
                this.mRegionTV.setVisibility(0);
                this.mRegionTV.setText(this.mRegionInfo.code);
                resizeMobileETPadding();
            }
        }
        adjustMobileETMaxLength();
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment
    public void sendCodeAction() {
        MainThreadExecutor.execute(new Runnable() { // from class: com.ali.user.mobile.register.ui.AliUserTwoStepMobileRegisterFragment.2
            @Override // java.lang.Runnable
            public void run() {
                AliUserTwoStepMobileRegisterFragment aliUserTwoStepMobileRegisterFragment = AliUserTwoStepMobileRegisterFragment.this;
                aliUserTwoStepMobileRegisterFragment.mMobileStr = aliUserTwoStepMobileRegisterFragment.getMobile();
                try {
                    AliUserTwoStepMobileRegisterFragment.this.onSendSMSAction(false);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment, com.ali.user.mobile.register.p023ui.RegisterFormView
    public void onSendSMSSuccess(long j, SmsApplyResult smsApplyResult) {
        if (getActivity() != null) {
            Intent intent = new Intent();
            intent.putExtra(RegistConstants.REGISTER_MOBILE_NUM, getMobile());
            intent.putExtra("session_id", this.mPresenter.getSessionId());
            intent.putExtra(RegistConstants.REGISTER_CODE_LENGTH, this.mPresenter.getCodeLength());
            intent.putExtra(RegistConstants.REGISTER_TRACE_PARAM, JSON.toJSONString(this.mTraceParam));
            RegionInfo regionInfo = this.mRegionInfo;
            intent.putExtra(RegistConstants.REGION_INFO, regionInfo == null ? "" : JSON.toJSONString(regionInfo));
            if (smsApplyResult != null && !TextUtils.isEmpty(smsApplyResult.helpVideoUrl)) {
                intent.putExtra("url", smsApplyResult.helpVideoUrl);
            }
            ((AliUserRegisterActivity) getActivity()).gotoSmsCodeFragment(intent);
        }
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment, com.ali.user.mobile.register.p023ui.RegisterFormView
    public void onSMSSendFail(RpcResponse rpcResponse) {
        if (isActive()) {
            if (rpcResponse != null && rpcResponse.code == 458825) {
                UserTrackAdapter.sendUT(getPageName(), "CheckSimilarity");
                alert(rpcResponse.message, "", getString(C2956R.string.aliuser_re_enter), new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.register.ui.AliUserTwoStepMobileRegisterFragment.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        AliUserTwoStepMobileRegisterFragment.this.addControl("Button-Alert-CheckSimilarity-no");
                    }
                }, getString(C2956R.string.aliuser_common_ok), new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.register.ui.AliUserTwoStepMobileRegisterFragment.4
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        AliUserTwoStepMobileRegisterFragment aliUserTwoStepMobileRegisterFragment = AliUserTwoStepMobileRegisterFragment.this;
                        aliUserTwoStepMobileRegisterFragment.mobileCheckSimilarity = false;
                        aliUserTwoStepMobileRegisterFragment.addControl("Button-Alert-CheckSimilarity-yes");
                        AliUserTwoStepMobileRegisterFragment.this.sendCodeAction();
                    }
                });
                return;
            }
            if (rpcResponse != null && rpcResponse.code == 458826) {
                toast(getResources().getString(C2956R.string.aliuser_reg_mobile_exist), 0);
                UserTrackAdapter.sendUT(getPageName(), "RegisterBlock");
                if (getActivity() != null) {
                    LoginParam loginParam = new LoginParam();
                    loginParam.loginId = getMobile();
                    loginParam.callRpc = true;
                    WebViewActivity.goFistLoginPage(getActivity(), true, true, loginParam);
                    return;
                }
                return;
            }
            Properties properties = new Properties();
            properties.setProperty("monitor", "T");
            String pageName = getPageName();
            String str = "";
            if (rpcResponse != null) {
                str = rpcResponse.code + "";
            }
            UserTrackAdapter.sendUT(pageName, UTConstans.CustomEvent.UT_SMS_SEND_FAIL, str, getRegType(), properties);
            if (rpcResponse != null && rpcResponse.code != 4) {
                toast(rpcResponse.message, 0);
            } else {
                toast(getString(C2956R.string.aliuser_sever_error), 0);
            }
        }
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment
    public void registerAction() {
        if (!isMobileValid(getMobile())) {
            UserTrackAdapter.sendUT(getPageName(), UTConstans.CustomEvent.UT_MOBILE_INVALID);
        } else {
            OceanRegisterParam oceanRegisterParam = new OceanRegisterParam();
            this.mTraceParam = oceanRegisterParam;
            oceanRegisterParam.loginSourcePage = getPageName();
            this.mTraceParam.loginSourceSpm = getPageSpm();
            this.mTraceParam.loginSourceType = getRegType();
            this.mTraceParam.traceId = ApiReferer.generateTraceId(getRegType(), getPageName());
        }
        sendCodeAction();
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment
    public void clearMobile() {
        this.mMobileET.getEditableText().clear();
        this.mMobileET.setEnabled(true);
        this.isVoice = false;
        this.mRegBtn.setText(getResources().getString(C2956R.string.aliuser_agree_and_reg));
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment
    public void checkRegAble(EditText editText) {
        String mobile = getMobile();
        if (!TextUtils.isEmpty(mobile) && mobile.length() >= 1) {
            this.mRegBtn.setEnabled(true);
        } else {
            this.mRegBtn.setEnabled(false);
            this.mRegBtnLL.setBackgroundDrawable(null);
        }
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        this.mPresenter.setSessionId("");
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment
    public void resizeMobileETPadding() {
        this.mRegionTV.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.ali.user.mobile.register.ui.AliUserTwoStepMobileRegisterFragment.5
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                AliUserTwoStepMobileRegisterFragment.this.mRegionTV.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                AliUserTwoStepMobileRegisterFragment aliUserTwoStepMobileRegisterFragment = AliUserTwoStepMobileRegisterFragment.this;
                aliUserTwoStepMobileRegisterFragment.mMobileET.setPadding(aliUserTwoStepMobileRegisterFragment.mRegionTV.getWidth() + 30, AliUserTwoStepMobileRegisterFragment.this.mMobileET.getPaddingTop(), AliUserTwoStepMobileRegisterFragment.this.mRegionTV.getWidth() + 30, AliUserTwoStepMobileRegisterFragment.this.mMobileET.getPaddingBottom());
            }
        });
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment
    public void generateProtocol() {
        ProtocolHelper.generateProtocol(getProtocolModel(), this.mAttachedActivity, this.mProtocolTV, getPageName(), getPageSpm(), false);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public boolean onBackPressed() {
        alert(getString(C2956R.string.aliuser_reg_retain_title), "", getString(C2956R.string.aliuser_reg_continue), new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.register.ui.AliUserTwoStepMobileRegisterFragment.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                HashMap map = new HashMap();
                map.put(UTConstans.Args.UT_SPM, "Sms_Reg.13987563.BackCancel.1");
                UserTrackAdapter.control(AliUserTwoStepMobileRegisterFragment.this.getPageName(), AliUserTwoStepMobileRegisterFragment.this.getPageSpm(), UTConstans.Controls.UT_REG_BACK_BUTTON_CANCEL, "", map);
            }
        }, getString(C2956R.string.aliuser_exit), new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.register.ui.AliUserTwoStepMobileRegisterFragment.7
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                HashMap map = new HashMap();
                map.put(UTConstans.Args.UT_SPM, "Sms_Reg.13987563.BackButtonClick.1");
                UserTrackAdapter.control(AliUserTwoStepMobileRegisterFragment.this.getPageName(), AliUserTwoStepMobileRegisterFragment.this.getPageSpm(), UTConstans.Controls.UT_REG_BACK_BUTTON_CLICK, "", map);
                if (AliUserTwoStepMobileRegisterFragment.this.getActivity() != null) {
                    AliUserTwoStepMobileRegisterFragment.this.getActivity().finish();
                }
            }
        });
        return true;
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C2956R.id.aliuser_reg_func_menu) {
            addControl(UTConstans.Controls.UT_HELP);
            openHelp();
        } else {
            super.onClick(view);
        }
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment
    public void openHelp() {
        AliUserRegisterActivity.goRegHelp(getBaseActivity());
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment, com.ali.user.mobile.base.p020ui.BaseFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public String getPageName() {
        return UTConstans.PageName.UT_PAGE_SMS_REG;
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public String getPageSpm() {
        return UTConstans.PageName.F_SMS_REG;
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment, androidx.fragment.app.Fragment
    public void onPrepareOptionsMenu(Menu menu) {
        super.onPrepareOptionsMenu(menu);
        if (menu.findItem(C2956R.id.aliuser_menu_item_help) == null || menu.findItem(C2956R.id.aliuser_menu_item_more) == null) {
            return;
        }
        menu.findItem(C2956R.id.aliuser_menu_item_more).setVisible(false);
        menu.findItem(C2956R.id.aliuser_menu_item_help).setVisible(false);
    }

    @Override // com.ali.user.mobile.register.p023ui.AliUserMobileRegisterFragment, com.ali.user.mobile.register.p023ui.RegisterFormView
    public String getRegType() {
        return "mobileRegister";
    }
}
