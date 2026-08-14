package com.ali.user.mobile.login.presenter;

import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.ali.user.mobile.ability.excutor.ExecutorCenter;
import com.ali.user.mobile.ability.excutor.ExecutorContext;
import com.ali.user.mobile.ability.excutor.ExecutorResult;
import com.ali.user.mobile.ability.excutor.login.LoginExecutorParams;
import com.ali.user.mobile.base.helper.SDKExceptionHelper;
import com.ali.user.mobile.callback.DataCallback;
import com.ali.user.mobile.callback.LoginTasksCallback;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.data.LoginComponent;
import com.ali.user.mobile.exception.LoginException;
import com.ali.user.mobile.exception.RpcException;
import com.ali.user.mobile.log.ApiReferer;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.CommonUICallback;
import com.ali.user.mobile.login.LoginApi;
import com.ali.user.mobile.login.p022ui.BaseLoginView;
import com.ali.user.mobile.login.p022ui.UserLoginActivity;
import com.ali.user.mobile.login.p022ui.UserMobileLoginView;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.RegionInfo;
import com.ali.user.mobile.model.TrackingModel;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.register.RegistConstants;
import com.ali.user.mobile.register.model.BaseRegistRequest;
import com.ali.user.mobile.register.model.MtopCountryCodeContextResult;
import com.ali.user.mobile.register.model.MtopRegisterInitcontextResponseData;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.ali.user.mobile.utils.BackgroundExecutor;
import com.ali.user.mobile.utils.CountryCodeUtil;
import com.ali.user.mobile.utils.MainThreadExecutor;
import com.ali.user.mobile.utils.ResourceUtil;
import com.ali.user.open.core.util.ParamsConstants;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class UserMobileLoginPresenter extends BaseLoginPresenter {
    public UserMobileLoginPresenter(BaseLoginView baseLoginView, LoginParam loginParam) {
        super(baseLoginView, loginParam);
    }

    @Override // com.ali.user.mobile.login.presenter.BaseLoginPresenter
    public void login() {
        BaseLoginView baseLoginView = this.mViewer;
        if (baseLoginView == null || !baseLoginView.isActive()) {
            return;
        }
        LoginApi.smsLogin(this.mLoginParam.m86915clone(), buildTrackingModel(), this.mViewer, new LoginTasksCallback<LoginReturnData>() { // from class: com.ali.user.mobile.login.presenter.UserMobileLoginPresenter.1
            @Override // com.ali.user.mobile.callback.LoginTasksCallback
            public void onSuccess(RpcResponse<LoginReturnData> rpcResponse) {
                UserMobileLoginPresenter.this.dismissLoading();
            }

            @Override // com.ali.user.mobile.callback.LoginTasksCallback
            public void onFail(LoginException<LoginReturnData> loginException) {
                BaseLoginView baseLoginView2 = UserMobileLoginPresenter.this.mViewer;
                if (baseLoginView2 == null || !baseLoginView2.isActive()) {
                    return;
                }
                UserMobileLoginPresenter.this.dismissLoading();
                if (loginException.getCode() == 700) {
                    UserMobileLoginPresenter userMobileLoginPresenter = UserMobileLoginPresenter.this;
                    userMobileLoginPresenter.onReceiveAlert(userMobileLoginPresenter.mLoginParam, loginException.getOrinResponse());
                } else {
                    UserMobileLoginPresenter.this.mViewer.toast(loginException.getMsg(), 0);
                }
            }

            @Override // com.ali.user.mobile.callback.LoginTasksCallback
            public void onCancel() {
                UserMobileLoginPresenter.this.dismissLoading();
            }
        });
    }

    @Override // com.ali.user.mobile.login.presenter.BaseLoginPresenter
    public void dismissLoading() {
        BaseLoginView baseLoginView = this.mViewer;
        if (baseLoginView == null || !baseLoginView.isActive()) {
            return;
        }
        this.mViewer.dismissLoading();
    }

    public void region() {
        BaseLoginView baseLoginView = this.mViewer;
        if (baseLoginView == null || !baseLoginView.isActive()) {
            return;
        }
        this.mViewer.showLoading();
        getRegion(new RpcRequestCallback() { // from class: com.ali.user.mobile.login.presenter.UserMobileLoginPresenter.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.mobile.callback.RpcRequestCallback
            public void onSuccess(RpcResponse rpcResponse) {
                MtopRegisterInitcontextResponseData mtopRegisterInitcontextResponseData;
                T t;
                BaseLoginView baseLoginView2 = UserMobileLoginPresenter.this.mViewer;
                if (baseLoginView2 == null || !baseLoginView2.isActive() || (mtopRegisterInitcontextResponseData = (MtopRegisterInitcontextResponseData) rpcResponse) == null || (t = mtopRegisterInitcontextResponseData.returnValue) == 0 || ((MtopCountryCodeContextResult) t).countrycodes == null) {
                    return;
                }
                ArrayList<RegionInfo> arrayListFillData = CountryCodeUtil.fillData(ResourceUtil.getStringById("aliuser_common_region"), ((MtopCountryCodeContextResult) mtopRegisterInitcontextResponseData.returnValue).countrycodes, new HashMap(), new ArrayList());
                UserMobileLoginPresenter.this.mViewer.dismissLoading();
                UserMobileLoginPresenter.this.mViewer.onGetRegion(arrayListFillData);
            }

            @Override // com.ali.user.mobile.callback.RpcRequestCallback
            public void onError(RpcResponse rpcResponse) {
                BaseLoginView baseLoginView2 = UserMobileLoginPresenter.this.mViewer;
                if (baseLoginView2 == null || !baseLoginView2.isActive()) {
                    return;
                }
                UserMobileLoginPresenter.this.mViewer.dismissLoading();
                SDKExceptionHelper.getInstance().rpcExceptionHandler(new RpcException((Integer) 6, ""));
            }
        });
    }

    private void getRegion(final RpcRequestCallback rpcRequestCallback) {
        BackgroundExecutor.execute(new Runnable() { // from class: com.ali.user.mobile.login.presenter.UserMobileLoginPresenter.3
            @Override // java.lang.Runnable
            public void run() {
                final MtopRegisterInitcontextResponseData mtopRegisterInitcontextResponseData;
                new BaseRegistRequest().ext = new HashMap();
                try {
                    mtopRegisterInitcontextResponseData = (MtopRegisterInitcontextResponseData) LoginComponent.getInstance().getCountryList();
                } catch (Throwable th) {
                    th.printStackTrace();
                    mtopRegisterInitcontextResponseData = null;
                }
                MainThreadExecutor.execute(new Runnable() { // from class: com.ali.user.mobile.login.presenter.UserMobileLoginPresenter.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RpcRequestCallback rpcRequestCallback2 = rpcRequestCallback;
                        if (rpcRequestCallback2 == null) {
                            return;
                        }
                        MtopRegisterInitcontextResponseData mtopRegisterInitcontextResponseData2 = mtopRegisterInitcontextResponseData;
                        if (mtopRegisterInitcontextResponseData2 == null) {
                            rpcRequestCallback2.onError(null);
                        } else if (mtopRegisterInitcontextResponseData2.code == 3000) {
                            rpcRequestCallback2.onSuccess(mtopRegisterInitcontextResponseData2);
                        } else {
                            rpcRequestCallback2.onError(mtopRegisterInitcontextResponseData2);
                        }
                    }
                });
            }
        });
    }

    @Override // com.ali.user.mobile.login.presenter.BaseLoginPresenter
    public void onReceiveAlert(LoginParam loginParam, RpcResponse<LoginReturnData> rpcResponse) {
        String str;
        if (this.mViewer != null) {
            String networkError = rpcResponse.message;
            LoginReturnData loginReturnData = rpcResponse.returnValue;
            if (loginReturnData != null && loginReturnData.extMap != null) {
                str = loginReturnData.extMap.get(ApiConstants.ApiField.SNS_BIND_TITLE);
                networkError = rpcResponse.returnValue.extMap.get(ApiConstants.ApiField.SNS_BIND_CONTENT);
            } else {
                str = "";
            }
            if (TextUtils.isEmpty(networkError)) {
                networkError = ResourceUtil.getNetworkError();
            }
            BaseLoginView baseLoginView = this.mViewer;
            baseLoginView.alert(str, networkError, baseLoginView.getBaseActivity().getResources().getString(C2956R.string.aliuser_common_ok), new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.login.presenter.UserMobileLoginPresenter.4
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    BaseLoginView baseLoginView2 = UserMobileLoginPresenter.this.mViewer;
                    if (baseLoginView2 == null || !baseLoginView2.isActive()) {
                        return;
                    }
                    UserMobileLoginPresenter.this.mViewer.dismissAlertDialog();
                    ((UserMobileLoginView) UserMobileLoginPresenter.this.mViewer).onCheckCodeError();
                }
            }, null, null);
        }
    }

    public void buildSMSLoginParam(String str, String str2, boolean z) {
        if (this.mLoginParam == null) {
            this.mLoginParam = new LoginParam();
        }
        this.mLoginParam.nativeLoginType = LoginType.ServerLoginType.SMSLogin.getType();
        this.mLoginParam.isFromAccount = this.mViewer.isHistoryMode();
        this.mLoginParam.site = this.mViewer.getLoginSite();
        LoginParam loginParam = this.mLoginParam;
        loginParam.loginId = str;
        loginParam.smsCode = str2;
        if (loginParam.ext == null) {
            loginParam.ext = new HashMap();
        }
        this.mLoginParam.ext.put("apiReferer", ApiReferer.generateApiReferer());
        this.mLoginParam.ext.put("showReigsterPolicy", "true");
        this.mLoginParam.countryCode = ((UserMobileLoginView) this.mViewer).getCountryCode();
        this.mLoginParam.phoneCode = ((UserMobileLoginView) this.mViewer).getPhoneCode();
        LoginParam loginParam2 = this.mLoginParam;
        loginParam2.deviceTokenKey = "";
        loginParam2.hid = 0L;
        loginParam2.sendAudio = z;
    }

    private TrackingModel buildTrackingModel() {
        TrackingModel trackingModel = new TrackingModel();
        trackingModel.pageName = this.mViewer.getPageName();
        trackingModel.pageSpm = this.mViewer.getPageSpm();
        trackingModel.loginType = LoginType.LocalLoginType.SMS_LOGIN;
        trackingModel.traceId = ApiReferer.generateTraceId(LoginType.LocalLoginType.SMS_LOGIN, trackingModel.pageName);
        return trackingModel;
    }

    public void sendSMS() {
        sendSMS("");
    }

    public void sendSMS(String str) {
        newSendSms(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void newSendSms(final String str) {
        this.mViewer.showLoading();
        newSendSMSAction(this.mLoginParam, str, new LoginTasksCallback<LoginReturnData>() { // from class: com.ali.user.mobile.login.presenter.UserMobileLoginPresenter.5
            @Override // com.ali.user.mobile.callback.LoginTasksCallback
            public void onSuccess(RpcResponse<LoginReturnData> rpcResponse) {
                BaseLoginView baseLoginView = UserMobileLoginPresenter.this.mViewer;
                if (baseLoginView == null || !baseLoginView.isActive()) {
                    return;
                }
                UserMobileLoginPresenter.this.dismissLoading();
                LoginReturnData loginReturnData = rpcResponse.returnValue;
                if (loginReturnData != null) {
                    UserMobileLoginPresenter.this.mLoginParam.smsSid = loginReturnData.extMap.get("smsSid");
                    UserMobileLoginPresenter.this.mLoginParam.codeLength = loginReturnData.extMap.get(RegistConstants.REGISTER_CODE_LENGTH);
                    if (!TextUtils.isEmpty(loginReturnData.extMap.get("helpVideoUrl"))) {
                        UserMobileLoginPresenter.this.mLoginParam.helpUrl = loginReturnData.extMap.get("helpVideoUrl");
                    }
                    if (TextUtils.equals(rpcResponse.actionType, "SUCCESS")) {
                        int i = rpcResponse.code;
                        if (i == 14050) {
                            BaseLoginView baseLoginView2 = UserMobileLoginPresenter.this.mViewer;
                            baseLoginView2.alert("", rpcResponse.message, baseLoginView2.getBaseActivity().getResources().getString(C2956R.string.aliuser_common_ok), new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.login.presenter.UserMobileLoginPresenter.5.1
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialogInterface, int i2) {
                                    BaseLoginView baseLoginView3 = UserMobileLoginPresenter.this.mViewer;
                                    if (baseLoginView3 == null || !baseLoginView3.isActive()) {
                                        return;
                                    }
                                    UserMobileLoginPresenter.this.mViewer.dismissAlertDialog();
                                }
                            }, null, null);
                            ((UserMobileLoginView) UserMobileLoginPresenter.this.mViewer).onSendSMSSuccess(60000L, false);
                            return;
                        }
                        if (i == 14142) {
                            if (UserMobileLoginPresenter.this.mViewer.getBaseActivity() instanceof UserLoginActivity) {
                                ((UserLoginActivity) UserMobileLoginPresenter.this.mViewer.getBaseActivity()).setNeedSMSCheck(false);
                            }
                            LoginReturnData loginReturnData2 = rpcResponse.returnValue;
                            if (loginReturnData2 == null || loginReturnData2.extMap == null) {
                                return;
                            }
                            String str2 = loginReturnData2.extMap.get(ApiConstants.ApiField.SNS_BIND_TITLE);
                            String str3 = rpcResponse.returnValue.extMap.get(ApiConstants.ApiField.SNS_BIND_CONTENT);
                            String str4 = rpcResponse.returnValue.extMap.get("dialogLeftBtn");
                            UserMobileLoginPresenter.this.mViewer.alert(str2, str3, rpcResponse.returnValue.extMap.get("dialogRightBtn"), new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.login.presenter.UserMobileLoginPresenter.5.2
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialogInterface, int i2) {
                                    BaseLoginView baseLoginView3 = UserMobileLoginPresenter.this.mViewer;
                                    if (baseLoginView3 != null && baseLoginView3.isActive()) {
                                        UserMobileLoginPresenter.this.mViewer.dismissAlertDialog();
                                        UserTrackAdapter.sendUT(UserMobileLoginPresenter.this.mViewer.getPageName(), "resend_alert_input_code");
                                    }
                                    BaseLoginView baseLoginView4 = UserMobileLoginPresenter.this.mViewer;
                                    if (baseLoginView4 == null || !(baseLoginView4 instanceof UserMobileLoginView)) {
                                        return;
                                    }
                                    ((UserMobileLoginView) baseLoginView4).onSendSMSSuccess(60000L, true);
                                }
                            }, str4, new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.login.presenter.UserMobileLoginPresenter.5.3
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialogInterface, int i2) {
                                    BaseLoginView baseLoginView3 = UserMobileLoginPresenter.this.mViewer;
                                    if (baseLoginView3 != null && baseLoginView3.isActive()) {
                                        UserMobileLoginPresenter.this.mViewer.dismissAlertDialog();
                                        UserTrackAdapter.sendUT(UserMobileLoginPresenter.this.mViewer.getPageName(), "resend_alert_resend");
                                    }
                                    C28045 c28045 = C28045.this;
                                    UserMobileLoginPresenter userMobileLoginPresenter = UserMobileLoginPresenter.this;
                                    userMobileLoginPresenter.mLoginParam.resendAlert = false;
                                    userMobileLoginPresenter.newSendSms(str);
                                }
                            });
                            UserTrackAdapter.UIShown(UserMobileLoginPresenter.this.mViewer.getPageName(), UserMobileLoginPresenter.this.mViewer.getPageSpm(), "resend_alert");
                            return;
                        }
                        BaseLoginView baseLoginView3 = UserMobileLoginPresenter.this.mViewer;
                        if (baseLoginView3 == null || !(baseLoginView3 instanceof UserMobileLoginView)) {
                            return;
                        }
                        ((UserMobileLoginView) baseLoginView3).onSendSMSSuccess(60000L, true);
                    }
                }
            }

            @Override // com.ali.user.mobile.callback.LoginTasksCallback
            public void onFail(LoginException<LoginReturnData> loginException) {
                LoginParam loginParam;
                BaseLoginView baseLoginView = UserMobileLoginPresenter.this.mViewer;
                if (baseLoginView == null || !baseLoginView.isActive()) {
                    return;
                }
                UserMobileLoginPresenter.this.dismissLoading();
                if (loginException.getCode() == 800) {
                    if (UserMobileLoginPresenter.this.mViewer != null) {
                        if (loginException.getOrinResponse().code == 14100 && (loginParam = UserMobileLoginPresenter.this.mLoginParam) != null && !TextUtils.isEmpty(loginParam.smsSid) && !TextUtils.isEmpty(UserMobileLoginPresenter.this.mLoginParam.codeLength)) {
                            ((UserMobileLoginView) UserMobileLoginPresenter.this.mViewer).onSMSOverLimit(loginException.getOrinResponse());
                            return;
                        }
                        String networkError = loginException.getOrinResponse().message;
                        if (TextUtils.isEmpty(networkError)) {
                            networkError = ResourceUtil.getNetworkError();
                        }
                        BaseLoginView baseLoginView2 = UserMobileLoginPresenter.this.mViewer;
                        baseLoginView2.alert("", networkError, baseLoginView2.getBaseActivity().getResources().getString(C2956R.string.aliuser_common_ok), new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.login.presenter.UserMobileLoginPresenter.5.4
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                BaseLoginView baseLoginView3 = UserMobileLoginPresenter.this.mViewer;
                                if (baseLoginView3 == null || !baseLoginView3.isActive()) {
                                    return;
                                }
                                UserMobileLoginPresenter.this.mViewer.dismissAlertDialog();
                            }
                        }, null, null);
                        return;
                    }
                    return;
                }
                String msg = loginException.getMsg();
                if (TextUtils.isEmpty(msg)) {
                    msg = ResourceUtil.getNetworkError();
                }
                UserMobileLoginPresenter.this.mViewer.toast(msg, 0);
            }

            @Override // com.ali.user.mobile.callback.LoginTasksCallback
            public void onCancel() {
                UserMobileLoginPresenter.this.dismissLoading();
            }
        });
    }

    private void newSendSMSAction(LoginParam loginParam, String str, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        if (TextUtils.isEmpty(str)) {
            LoginApi.smsSend(loginParam, buildTrackingModel(), this.mViewer, loginTasksCallback);
        } else {
            loginParam.loginId = str;
            LoginApi.nickSmsSend(loginParam, buildTrackingModel(), this.mViewer, loginTasksCallback);
        }
    }

    public void sendSMS(final Activity activity, final LoginParam loginParam, final CommonUICallback commonUICallback) {
        LoginExecutorParams loginExecutorParams = new LoginExecutorParams();
        loginExecutorParams.type = getLocalLoginType();
        loginExecutorParams.params = loginParam;
        ExecutorCenter.execute("sendlogincode", new ExecutorContext.ExcutorContextBuilder().context(activity).params(loginExecutorParams).build(), new DataCallback<ExecutorResult>() { // from class: com.ali.user.mobile.login.presenter.UserMobileLoginPresenter.6
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.mobile.callback.DataCallback
            public void result(ExecutorResult executorResult) {
                if (executorResult.success) {
                    RpcResponse rpcResponse = (RpcResponse) executorResult.bizInfo.get("data");
                    LoginReturnData loginReturnData = (LoginReturnData) rpcResponse.returnValue;
                    UserMobileLoginPresenter.this.mLoginParam.smsSid = loginReturnData.extMap.get("smsSid");
                    UserMobileLoginPresenter.this.mLoginParam.codeLength = loginReturnData.extMap.get(RegistConstants.REGISTER_CODE_LENGTH);
                    if (!TextUtils.isEmpty(loginReturnData.extMap.get("helpVideoUrl"))) {
                        UserMobileLoginPresenter.this.mLoginParam.helpUrl = loginReturnData.extMap.get("helpVideoUrl");
                    }
                    if (TextUtils.equals(rpcResponse.actionType, "SUCCESS")) {
                        int i = rpcResponse.code;
                        if (i == 14050) {
                            BaseLoginView baseLoginView = UserMobileLoginPresenter.this.mViewer;
                            baseLoginView.alert("", rpcResponse.message, baseLoginView.getBaseActivity().getResources().getString(C2956R.string.aliuser_common_ok), new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.login.presenter.UserMobileLoginPresenter.6.1
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialogInterface, int i2) {
                                    BaseLoginView baseLoginView2 = UserMobileLoginPresenter.this.mViewer;
                                    if (baseLoginView2 == null || !baseLoginView2.isActive()) {
                                        return;
                                    }
                                    UserMobileLoginPresenter.this.mViewer.dismissAlertDialog();
                                }
                            }, null, null);
                            UserMobileLoginPresenter.this.sendSuccess(false, commonUICallback);
                            return;
                        }
                        if (i == 14142) {
                            if (UserMobileLoginPresenter.this.mViewer.getBaseActivity() instanceof UserLoginActivity) {
                                ((UserLoginActivity) UserMobileLoginPresenter.this.mViewer.getBaseActivity()).setNeedSMSCheck(false);
                            }
                            T t = rpcResponse.returnValue;
                            if (t == 0 || ((LoginReturnData) t).extMap == null) {
                                return;
                            }
                            String str = ((LoginReturnData) t).extMap.get(ApiConstants.ApiField.SNS_BIND_TITLE);
                            String str2 = ((LoginReturnData) rpcResponse.returnValue).extMap.get(ApiConstants.ApiField.SNS_BIND_CONTENT);
                            String str3 = ((LoginReturnData) rpcResponse.returnValue).extMap.get("dialogLeftBtn");
                            String str4 = ((LoginReturnData) rpcResponse.returnValue).extMap.get("dialogRightBtn");
                            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.login.presenter.UserMobileLoginPresenter.6.2
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialogInterface, int i2) {
                                    BaseLoginView baseLoginView2 = UserMobileLoginPresenter.this.mViewer;
                                    if (baseLoginView2 != null && baseLoginView2.isActive()) {
                                        UserMobileLoginPresenter.this.mViewer.dismissAlertDialog();
                                        UserTrackAdapter.sendUT(UserMobileLoginPresenter.this.mViewer.getPageName(), "resend_alert_input_code");
                                    }
                                    C28056 c28056 = C28056.this;
                                    UserMobileLoginPresenter.this.sendSuccess(false, commonUICallback);
                                }
                            };
                            DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.login.presenter.UserMobileLoginPresenter.6.3
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialogInterface, int i2) {
                                    BaseLoginView baseLoginView2 = UserMobileLoginPresenter.this.mViewer;
                                    if (baseLoginView2 != null && baseLoginView2.isActive()) {
                                        UserMobileLoginPresenter.this.mViewer.dismissAlertDialog();
                                        UserTrackAdapter.sendUT(UserMobileLoginPresenter.this.mViewer.getPageName(), "resend_alert_resend");
                                    }
                                    C28056 c28056 = C28056.this;
                                    LoginParam loginParam2 = loginParam;
                                    loginParam2.resendAlert = false;
                                    UserMobileLoginPresenter.this.sendSMS(activity, loginParam2, commonUICallback);
                                }
                            };
                            UserTrackAdapter.UIShown(UserMobileLoginPresenter.this.mViewer.getPageName(), UserMobileLoginPresenter.this.mViewer.getPageSpm(), "resend_alert");
                            UserMobileLoginPresenter.this.mViewer.alert(str, str2, str4, onClickListener, str3, onClickListener2);
                            return;
                        }
                        UserMobileLoginPresenter.this.sendSuccess(true, commonUICallback);
                        return;
                    }
                    return;
                }
                String networkError = executorResult.msg;
                if (TextUtils.isEmpty(networkError)) {
                    networkError = ResourceUtil.getNetworkError();
                }
                UserMobileLoginPresenter.this.mViewer.toast(networkError, 0);
            }
        });
    }

    public void sendSuccess(boolean z, CommonUICallback commonUICallback) {
        HashMap map = new HashMap();
        map.put("millSecond", HiAnalyticsConstant.BI_TYPE_HMS_SDK_API);
        map.put(ParamsConstants.Key.PARAM_NEED_TOAST, String.valueOf(z));
        if (commonUICallback != null) {
            commonUICallback.onResult(5008, map);
        }
    }

    @Override // com.ali.user.mobile.login.presenter.BaseLoginPresenter
    public String getLocalLoginType() {
        return LoginType.LocalLoginType.SMS_LOGIN;
    }
}
