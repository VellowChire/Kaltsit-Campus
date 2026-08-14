package com.ali.user.mobile.login.tasks;

import android.os.Bundle;
import android.text.TextUtils;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.base.BaseView;
import com.ali.user.mobile.base.UIBaseConstants;
import com.ali.user.mobile.base.helper.BroadCastHelper;
import com.ali.user.mobile.base.helper.LoginDataHelper;
import com.ali.user.mobile.callback.CommonDataCallback;
import com.ali.user.mobile.callback.DataCallback;
import com.ali.user.mobile.callback.LoginTasksCallback;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.data.model.Login2RegParam;
import com.ali.user.mobile.eventbus.Event;
import com.ali.user.mobile.eventbus.EventBus;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.ali.user.mobile.eventbus.EventListener;
import com.ali.user.mobile.exception.ErrorCode;
import com.ali.user.mobile.exception.LoginException;
import com.ali.user.mobile.exception.RpcException;
import com.ali.user.mobile.filter.LoginFilterCallback;
import com.ali.user.mobile.log.ApiReferer;
import com.ali.user.mobile.log.AppMonitorAdapter;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.LoginDataRepository;
import com.ali.user.mobile.model.LoginBaseParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.OceanRegisterParam;
import com.ali.user.mobile.model.RegistParam;
import com.ali.user.mobile.model.TrackingModel;
import com.ali.user.mobile.model.UrlParam;
import com.ali.user.mobile.register.RegisterApi;
import com.ali.user.mobile.register.RegisterException;
import com.ali.user.mobile.register.tasks.BaseRegisterTask;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.mobile.rpc.HistoryAccount;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.ali.user.mobile.rpc.login.model.WSecurityData;
import com.ali.user.mobile.rpc.register.model.OceanRegisterResult;
import com.ali.user.mobile.security.SecurityGuardManagerWraper;
import com.ali.user.mobile.service.NavigatorService;
import com.ali.user.mobile.service.ServiceFactory;
import com.ali.user.mobile.url.service.impl.UrlUtil;
import com.ali.user.mobile.utils.MainThreadExecutor;
import com.ali.user.mobile.utils.ResourceUtil;
import com.ali.user.open.ucc.util.UccConstants;
import com.alibaba.fastjson.JSON;
import com.beizi.fusion.BeiZiBiddingConstant;
import com.taobao.android.sns4android.util.UTConstans;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.login4android.config.LoginSwitch;
import com.taobao.login4android.constants.LoginConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseLoginTask {
    protected static final String TAG = "BaseLoginTask";
    protected WeakReference<BaseView> baseView;
    protected LoginBaseParam loginParam;
    protected TrackingModel trackingModel;

    public abstract String getLoginType();

    public abstract void invokeLoginRpc(LoginBaseParam loginBaseParam, RpcRequestCallback<LoginReturnData> rpcRequestCallback);

    public void login(LoginBaseParam loginBaseParam, TrackingModel trackingModel, BaseView baseView, final LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        this.loginParam = loginBaseParam;
        this.trackingModel = trackingModel;
        this.baseView = new WeakReference<>(baseView);
        buildLoginParam(new CommonDataCallback() { // from class: com.ali.user.mobile.login.tasks.BaseLoginTask.1
            @Override // com.ali.user.mobile.callback.CommonDataCallback
            public void onSuccess(Map<String, String> map) {
                BaseLoginTask baseLoginTask = BaseLoginTask.this;
                baseLoginTask.startLogin(baseLoginTask.loginParam, loginTasksCallback);
            }

            @Override // com.ali.user.mobile.callback.CommonDataCallback
            public void onFail(int i, String str) {
                LoginTasksCallback loginTasksCallback2 = loginTasksCallback;
                if (loginTasksCallback2 == null) {
                    return;
                }
                if (i == 3007) {
                    loginTasksCallback2.onCancel();
                } else {
                    loginTasksCallback2.onFail(new LoginException(i, str));
                }
            }
        });
    }

    public void buildLoginParam(final CommonDataCallback commonDataCallback) {
        MainThreadExecutor.execute(new Runnable() { // from class: com.ali.user.mobile.login.tasks.BaseLoginTask.2
            @Override // java.lang.Runnable
            public void run() {
                commonDataCallback.onSuccess(null);
            }
        });
    }

    public void showLoading() {
        MainThreadExecutor.execute(new Runnable() { // from class: com.ali.user.mobile.login.tasks.BaseLoginTask.3
            @Override // java.lang.Runnable
            public void run() {
                WeakReference<BaseView> weakReference = BaseLoginTask.this.baseView;
                if (weakReference == null || weakReference.get() == null) {
                    return;
                }
                BaseLoginTask.this.baseView.get().showLoading();
            }
        });
    }

    public void dismissLoading() {
        MainThreadExecutor.execute(new Runnable() { // from class: com.ali.user.mobile.login.tasks.BaseLoginTask.4
            @Override // java.lang.Runnable
            public void run() {
                WeakReference<BaseView> weakReference = BaseLoginTask.this.baseView;
                if (weakReference == null || weakReference.get() == null) {
                    return;
                }
                BaseLoginTask.this.baseView.get().dismissLoading();
            }
        });
    }

    public void startLogin(final LoginBaseParam loginBaseParam, final LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        showLoading();
        if (LoginSwitch.getSwitch("asyncWua", "true")) {
            SecurityGuardManagerWraper.getWSecurityData(new DataCallback<WSecurityData>() { // from class: com.ali.user.mobile.login.tasks.BaseLoginTask.5
                @Override // com.ali.user.mobile.callback.DataCallback
                public void result(WSecurityData wSecurityData) {
                    LoginBaseParam loginBaseParam2 = loginBaseParam;
                    if (loginBaseParam2 != null) {
                        loginBaseParam2.wua = wSecurityData;
                    }
                    BaseLoginTask baseLoginTask = BaseLoginTask.this;
                    baseLoginTask.invokeLoginRpc(loginBaseParam2, baseLoginTask.createLoginRpcCallback(loginBaseParam2, loginTasksCallback));
                    LoginBaseParam loginBaseParam3 = loginBaseParam;
                    if (loginBaseParam3 != null) {
                        loginBaseParam3.wua = null;
                    }
                }
            });
        } else {
            invokeLoginRpc(loginBaseParam, createLoginRpcCallback(loginBaseParam, loginTasksCallback));
        }
    }

    public void invokeTokenLoginRpc(LoginBaseParam loginBaseParam, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        showLoading();
        LoginDataRepository.getInstance().loginByToken(loginBaseParam, createLoginRpcCallback(loginBaseParam, loginTasksCallback));
    }

    public class LoginRpcRequestCallback implements RpcRequestCallback<LoginReturnData> {
        private final LoginBaseParam loginParam;
        private final LoginTasksCallback<LoginReturnData> loginResultCallback;

        public LoginRpcRequestCallback(LoginBaseParam loginBaseParam, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
            this.loginParam = loginBaseParam;
            this.loginResultCallback = loginTasksCallback;
        }

        @Override // com.ali.user.mobile.callback.RpcRequestCallback
        public void onSuccess(RpcResponse<LoginReturnData> rpcResponse) {
            if (rpcResponse != null && "SUCCESS".equals(rpcResponse.actionType)) {
                if (DataProviderFactory.getDataProvider().hideLoadingWhenSuccess()) {
                    BaseLoginTask.this.dismissLoading();
                }
                BaseLoginTask.this.processLoginResult(this.loginParam, rpcResponse, this.loginResultCallback);
                return;
            }
            onError(rpcResponse);
        }

        @Override // com.ali.user.mobile.callback.RpcRequestCallback
        public void onError(RpcResponse<LoginReturnData> rpcResponse) {
            BaseLoginTask.this.dismissLoading();
            BaseLoginTask.this.processLoginResult(this.loginParam, rpcResponse, this.loginResultCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RpcRequestCallback<LoginReturnData> createLoginRpcCallback(LoginBaseParam loginBaseParam, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        return new LoginRpcRequestCallback(loginBaseParam, loginTasksCallback);
    }

    public void processLoginResult(LoginBaseParam loginBaseParam, RpcResponse<LoginReturnData> rpcResponse, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        if (rpcResponse != null) {
            String str = rpcResponse.actionType;
            TLogAdapter.m1843d(TAG, "loginType=" + calLoginType(loginBaseParam) + ", actionType=" + str + ", msg=" + rpcResponse.message);
            if (!TextUtils.isEmpty(str)) {
                if ("SUCCESS".equals(str)) {
                    onReceiveSuccess(loginBaseParam, rpcResponse, loginTasksCallback);
                    return;
                }
                onReceiveNotSuccessActionType(loginBaseParam, rpcResponse);
                if ("H5".equals(str)) {
                    onReceiveH5(loginBaseParam, rpcResponse, loginTasksCallback);
                    return;
                }
                if (ApiConstants.ResultActionType.TOAST.equals(str)) {
                    onReceiveToast(loginBaseParam, rpcResponse, loginTasksCallback);
                    return;
                }
                if (ApiConstants.ResultActionType.ALERT.equals(str)) {
                    onReceiveAlert(loginBaseParam, rpcResponse, loginTasksCallback);
                    return;
                }
                if (ApiConstants.ResultActionType.REGISTER.equals(str)) {
                    onReceiveRegister(loginBaseParam, rpcResponse, loginTasksCallback);
                    return;
                }
                if (ApiConstants.ResultActionType.NOTIFY.equals(str)) {
                    onReceiveNotify(loginBaseParam, rpcResponse, loginTasksCallback);
                    return;
                }
                if (ApiConstants.ResultActionType.UCC_H5.equals(str)) {
                    onReceiveUCCH5(loginBaseParam, rpcResponse, loginTasksCallback);
                    return;
                }
                if (ApiConstants.ResultActionType.ALERT_WITH_H5.equals(str)) {
                    onReceiveAlertWithH5(loginBaseParam, rpcResponse, loginTasksCallback);
                    return;
                } else if (ApiConstants.ResultActionType.TOKENLOGIN.equals(str)) {
                    onReceiveTokenLogin(loginBaseParam, rpcResponse, loginTasksCallback);
                    return;
                } else {
                    onReceiverOtherError(rpcResponse, loginTasksCallback);
                    return;
                }
            }
            onReceiveNotSuccessActionType(loginBaseParam, rpcResponse);
            onReceiverOtherError(rpcResponse, loginTasksCallback);
            return;
        }
        onReceiveNotSuccessActionType(loginBaseParam, null);
        onReceiverOtherError(null, loginTasksCallback);
    }

    public void onReceiveSuccess(final LoginBaseParam loginBaseParam, final RpcResponse<LoginReturnData> rpcResponse, final LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        LoginReturnData loginReturnData;
        LoginReturnData loginReturnData2;
        AppMonitorAdapter.commitSuccess("Page_Login", "login");
        if (rpcResponse != null && (loginReturnData2 = rpcResponse.returnValue) != null && loginReturnData2.extMap != null && TextUtils.equals("sendBenefit", loginReturnData2.extMap.get("loginPostType")) && !TextUtils.isEmpty(rpcResponse.returnValue.extMap.get("benefit"))) {
            Bundle bundle = new Bundle();
            bundle.putString("coupon_number", rpcResponse.returnValue.extMap.get("benefit"));
            ((NavigatorService) ServiceFactory.getService(NavigatorService.class)).navToShowLoginCouponPage(DataProviderFactory.getApplicationContext(), bundle, new LoginFilterCallback() { // from class: com.ali.user.mobile.login.tasks.BaseLoginTask.6
                @Override // com.ali.user.mobile.filter.LoginFilterCallback
                public void onSuccess() {
                    BaseLoginTask.this.onSuccessCall(loginBaseParam, rpcResponse, loginTasksCallback);
                }

                @Override // com.ali.user.mobile.filter.LoginFilterCallback
                public void onFail(int i, Map<String, String> map) {
                    BaseLoginTask.this.onSuccessCall(loginBaseParam, rpcResponse, loginTasksCallback);
                }
            });
        } else if (rpcResponse != null && (loginReturnData = rpcResponse.returnValue) != null && loginReturnData.extMap != null && !TextUtils.isEmpty(loginReturnData.extMap.get("loginPostUrl"))) {
            ((NavigatorService) ServiceFactory.getService(NavigatorService.class)).navToLoginPostPage(DataProviderFactory.getApplicationContext(), rpcResponse.returnValue.extMap.get("loginPostUrl"), new LoginFilterCallback() { // from class: com.ali.user.mobile.login.tasks.BaseLoginTask.7
                @Override // com.ali.user.mobile.filter.LoginFilterCallback
                public void onSuccess() {
                    BaseLoginTask.this.onSuccessCall(loginBaseParam, rpcResponse, loginTasksCallback);
                }

                @Override // com.ali.user.mobile.filter.LoginFilterCallback
                public void onFail(int i, Map<String, String> map) {
                    BaseLoginTask.this.onSuccessCall(loginBaseParam, rpcResponse, loginTasksCallback);
                }
            });
        } else {
            onSuccessCall(loginBaseParam, rpcResponse, loginTasksCallback);
        }
    }

    public void onSuccessCall(LoginBaseParam loginBaseParam, RpcResponse<LoginReturnData> rpcResponse, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        processLoginSessionData(loginBaseParam, rpcResponse);
        if (loginTasksCallback != null) {
            loginTasksCallback.onSuccess(rpcResponse);
        }
    }

    public void processLoginSessionData(LoginBaseParam loginBaseParam, RpcResponse<LoginReturnData> rpcResponse) {
        LoginReturnData loginReturnData = rpcResponse.returnValue;
        if (loginReturnData != null) {
            HashMap map = new HashMap();
            map.put(LoginConstants.LOGIN_TYPE, calLoginType(loginBaseParam));
            if (!TextUtils.isEmpty(loginBaseParam.loginId)) {
                map.put(LoginConstants.LOGIN_ACCOUNT, loginBaseParam.loginId);
            }
            LoginDataHelper.processLoginReturnData(true, loginReturnData, loginBaseParam, "", map);
        }
    }

    private String calLoginType(LoginBaseParam loginBaseParam) {
        String loginType = getLoginType();
        if (TextUtils.isEmpty(loginType) && loginBaseParam != null && !TextUtils.isEmpty(loginBaseParam.snsType)) {
            loginType = UTConstans.convertSnsTypeToLoginType(loginBaseParam.snsType);
        }
        return (!TextUtils.isEmpty(loginType) || loginBaseParam == null || TextUtils.isEmpty(loginBaseParam.nativeLoginType)) ? loginType : loginBaseParam.nativeLoginType;
    }

    public void onReceiveNotSuccessActionType(LoginBaseParam loginBaseParam, RpcResponse<LoginReturnData> rpcResponse) {
        if (rpcResponse != null) {
            String strValueOf = String.valueOf(rpcResponse.code);
            String str = rpcResponse.message;
            if (str == null) {
                str = "";
            }
            AppMonitorAdapter.commitFail("Page_Login", "login", strValueOf, str);
        }
    }

    public void onReceiveH5(LoginBaseParam loginBaseParam, RpcResponse<LoginReturnData> rpcResponse, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        LoginReturnData loginReturnData = rpcResponse.returnValue;
        if (loginReturnData != null && !TextUtils.isEmpty(loginReturnData.h5Url)) {
            navToWebViewPage(loginBaseParam, rpcResponse, loginTasksCallback);
        } else if (loginTasksCallback != null) {
            String networkError = rpcResponse.message;
            if (networkError == null) {
                networkError = ResourceUtil.getNetworkError();
            }
            loginTasksCallback.onFail(new LoginException<>(ErrorCode.SERVER_DATA_ERROR, networkError, rpcResponse));
        }
    }

    public void onReceiveTokenLogin(final LoginBaseParam loginBaseParam, RpcResponse<LoginReturnData> rpcResponse, final LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        long j;
        LoginReturnData loginReturnData = rpcResponse.returnValue;
        Map<String, String> map = loginReturnData.extMap;
        if (map == null || TextUtils.isEmpty(map.get("syncWaitTime"))) {
            return;
        }
        try {
            j = Long.parseLong(loginReturnData.extMap.get("syncWaitTime"));
        } catch (Throwable th) {
            th.printStackTrace();
            j = 1000;
        }
        loginBaseParam.token = loginReturnData.token;
        loginBaseParam.scene = loginReturnData.scene;
        MainThreadExecutor.postDelayed(new Runnable() { // from class: com.ali.user.mobile.login.tasks.BaseLoginTask.8
            @Override // java.lang.Runnable
            public void run() {
                BaseLoginTask.this.invokeTokenLoginRpc(loginBaseParam, loginTasksCallback);
            }
        }, j);
    }

    public void navToWebViewPage(LoginBaseParam loginBaseParam, final RpcResponse<LoginReturnData> rpcResponse, final LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        LoginReturnData loginReturnData = rpcResponse.returnValue;
        EventBus.getDefault().registerEventListener(EventBusEnum.EventName.ACTION_H5, new EventListener() { // from class: com.ali.user.mobile.login.tasks.BaseLoginTask.9
            @Override // com.ali.user.mobile.eventbus.EventListener
            public void onEvent(Event event) {
                Map<String, Object> map;
                LoginTasksCallback loginTasksCallback2;
                EventBus.getDefault().unregisterEventListener(EventBusEnum.EventName.ACTION_H5, this);
                if (event != null && (map = event.params) != null) {
                    String str = (String) map.get(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM);
                    String str2 = (String) event.params.get("result");
                    if (!TextUtils.isEmpty(str) && TextUtils.equals(str2, "success")) {
                        LoginBaseParam loginBaseParam2 = (LoginBaseParam) JSON.parseObject(str, LoginBaseParam.class);
                        if (loginBaseParam2 == null) {
                            loginBaseParam2 = new LoginBaseParam();
                        }
                        BaseLoginTask.this.invokeTokenLoginRpc(loginBaseParam2, loginTasksCallback);
                        return;
                    }
                    if (TextUtils.equals(str2, EventBusEnum.ResultType.RESULT_CANCEL) && (loginTasksCallback2 = loginTasksCallback) != null) {
                        loginTasksCallback2.onCancel();
                        return;
                    }
                    LoginTasksCallback loginTasksCallback3 = loginTasksCallback;
                    if (loginTasksCallback3 != null) {
                        String networkError = rpcResponse.message;
                        if (networkError == null) {
                            networkError = ResourceUtil.getNetworkError();
                        }
                        loginTasksCallback3.onFail(new LoginException(604, networkError, rpcResponse));
                        return;
                    }
                    return;
                }
                LoginTasksCallback loginTasksCallback4 = loginTasksCallback;
                if (loginTasksCallback4 != null) {
                    String networkError2 = rpcResponse.message;
                    if (networkError2 == null) {
                        networkError2 = ResourceUtil.getNetworkError();
                    }
                    loginTasksCallback4.onFail(new LoginException(605, networkError2, rpcResponse));
                }
            }
        });
        if (loginBaseParam == null) {
            loginBaseParam = new LoginBaseParam();
        }
        loginBaseParam.scene = loginReturnData.scene;
        loginBaseParam.token = loginReturnData.token;
        loginBaseParam.site = loginReturnData.site;
        loginBaseParam.h5QueryString = null;
        Map<String, String> map = loginReturnData.extMap;
        if (map != null) {
            if (loginBaseParam.ext == null) {
                loginBaseParam.ext = map;
            } else {
                loginBaseParam.ext = new HashMap();
                for (Map.Entry<String, String> entry : loginReturnData.extMap.entrySet()) {
                    loginBaseParam.ext.put(entry.getKey(), entry.getValue());
                }
            }
        }
        UrlParam urlParam = new UrlParam();
        urlParam.url = loginReturnData.h5Url;
        urlParam.token = loginReturnData.token;
        urlParam.scene = loginReturnData.scene;
        urlParam.loginId = loginReturnData.showLoginId;
        urlParam.loginParam = loginBaseParam;
        urlParam.isTransparent = loginReturnData.transparent;
        ((NavigatorService) ServiceFactory.getService(NavigatorService.class)).navToWebViewPage(EventBusEnum.EventName.ACTION_H5, urlParam);
    }

    public void onReceiveUCCH5(final LoginBaseParam loginBaseParam, RpcResponse<LoginReturnData> rpcResponse, final LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        String str = rpcResponse.returnValue.h5Url;
        UrlParam urlParam = new UrlParam();
        urlParam.url = str;
        urlParam.loginType = calLoginType(loginBaseParam);
        LoginReturnData loginReturnData = rpcResponse.returnValue;
        if (loginReturnData != null) {
            urlParam.token = loginReturnData.token;
            urlParam.scene = loginReturnData.scene;
        }
        urlParam.loginParam = loginBaseParam;
        UrlUtil.OpenUCC(DataProviderFactory.getApplicationContext(), urlParam, new CommonDataCallback() { // from class: com.ali.user.mobile.login.tasks.BaseLoginTask.10
            /* JADX WARN: Type inference failed for: r4v5, types: [T, com.ali.user.mobile.rpc.login.model.LoginReturnData] */
            @Override // com.ali.user.mobile.callback.CommonDataCallback
            public void onSuccess(Map<String, String> map) {
                if (map != null && !TextUtils.isEmpty(map.get(UccConstants.PARAM_LOGIN_DATA))) {
                    ?? r4 = (LoginReturnData) JSON.parseObject(map.get(UccConstants.PARAM_LOGIN_DATA), LoginReturnData.class);
                    RpcResponse<LoginReturnData> rpcResponse2 = new RpcResponse<>();
                    rpcResponse2.returnValue = r4;
                    rpcResponse2.actionType = "SUCCESS";
                    BaseLoginTask.this.onReceiveSuccess(loginBaseParam, rpcResponse2, loginTasksCallback);
                    return;
                }
                LoginTasksCallback loginTasksCallback2 = loginTasksCallback;
                if (loginTasksCallback2 != null) {
                    loginTasksCallback2.onCancel();
                }
            }

            @Override // com.ali.user.mobile.callback.CommonDataCallback
            public void onFail(int i, String str2) {
                LoginTasksCallback loginTasksCallback2 = loginTasksCallback;
                if (loginTasksCallback2 != null) {
                    loginTasksCallback2.onCancel();
                }
            }
        });
    }

    public void onReceiveRegister(LoginBaseParam loginBaseParam, RpcResponse<LoginReturnData> rpcResponse, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        LoginReturnData loginReturnData = rpcResponse.returnValue;
        String str = rpcResponse.message;
        loginBaseParam.token = null;
        Map<String, String> map = loginReturnData.extMap;
        boolean z = map == null || !("false".equals(map.get("showTaobaoAgreement")) || "false".equals(loginReturnData.extMap.get("showAgreement")));
        Login2RegParam login2RegParam = new Login2RegParam();
        login2RegParam.h5Url = loginReturnData.h5Url;
        login2RegParam.needAlert = z;
        login2RegParam.token = loginReturnData.token;
        login2RegParam.tips = str;
        Properties properties = new Properties();
        properties.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
        UserTrackAdapter.sendUT(loginBaseParam.utPageName, UTConstant.CustomEvent.UT_LOGIN_TO_REG, properties);
        directRegister(loginBaseParam, login2RegParam, loginTasksCallback);
    }

    public void directRegister(final LoginBaseParam loginBaseParam, Login2RegParam login2RegParam, final LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        String str;
        String str2;
        String str3;
        if (loginBaseParam == null) {
            str = UTConstant.PageName.UT_PAGE_FIRST_LOGIN;
            str2 = null;
            str3 = "";
        } else {
            str = loginBaseParam.utPageName;
            str2 = loginBaseParam.spm;
            str3 = loginBaseParam.sdkTraceId;
        }
        String str4 = str2;
        String strGenerateTraceId = TextUtils.isEmpty(str3) ? ApiReferer.generateTraceId(LoginType.LocalLoginType.LOGIN2REGISTER_LOGIN, str) : str3;
        HashMap map = new HashMap();
        map.put("sdkTraceId", strGenerateTraceId);
        UserTrackAdapter.control(str, str4, UTConstant.CustomEvent.UT_LOGIN_ACTION, "", LoginType.LocalLoginType.LOGIN2REGISTER_LOGIN, map);
        RegistParam registParam = new RegistParam();
        if (DataProviderFactory.getDataProvider().isYoukuApps()) {
            registParam.userSiteHere = true;
            registParam.registSite = 23;
        }
        showLoading();
        OceanRegisterParam oceanRegisterParam = new OceanRegisterParam();
        oceanRegisterParam.token = login2RegParam.token;
        final String str5 = strGenerateTraceId;
        final String str6 = str;
        RegisterApi.directRegister(oceanRegisterParam, this.trackingModel, this.baseView.get(), new BaseRegisterTask.RegisterTasksCallback<OceanRegisterResult>() { // from class: com.ali.user.mobile.login.tasks.BaseLoginTask.11
            @Override // com.ali.user.mobile.register.tasks.BaseRegisterTask.RegisterTasksCallback
            public void onSuccess(RpcResponse<OceanRegisterResult> rpcResponse) {
                BaseLoginTask.this.dismissLoading();
                if (rpcResponse != null) {
                    AppMonitorAdapter.commitSuccess("Page_Member_Register", "Register_Result");
                    Properties properties = new Properties();
                    properties.setProperty("monitor", "T");
                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstant.CustomEvent.UT_LOGIN_TO_REG_SUCCESS, "", UTConstant.getLoginTypeByTraceId(str5), properties);
                    if (rpcResponse.returnValue != null) {
                        BroadCastHelper.sendBroadcast(LoginAction.NOTIFY_REGISTER_SUCCESS, new HashMap());
                        LoginBaseParam loginBaseParam2 = loginBaseParam;
                        loginBaseParam2.token = rpcResponse.returnValue.continueLoginToken;
                        loginBaseParam2.scene = BeiZiBiddingConstant.Adn.ADN_GDT;
                        loginBaseParam2.tokenType = UTConstant.CustomEvent.UT_TYPE_SMS_LOGIN_TO_REG;
                        if (loginBaseParam2 != null) {
                            loginBaseParam2.utPageName = loginBaseParam2.utPageName;
                            loginBaseParam2.spm = loginBaseParam2.spm;
                        }
                        loginBaseParam2.sdkTraceId = str5;
                        loginBaseParam2.loginSourceType = LoginType.LocalLoginType.LOGIN2REGISTER_LOGIN;
                        loginBaseParam2.nativeLoginType = BaseLoginTask.this.getLoginType();
                        BaseLoginTask.this.invokeTokenLoginRpc(loginBaseParam, loginTasksCallback);
                    }
                }
            }

            @Override // com.ali.user.mobile.register.tasks.BaseRegisterTask.RegisterTasksCallback
            public void onFail(RegisterException<OceanRegisterResult> registerException) {
                String str7;
                BaseLoginTask.this.dismissLoading();
                if (registerException == null) {
                    str7 = UTConstant.ErrorCode.LOGIN2REG_ERROR;
                } else if (registerException.getOrinResponse() != null) {
                    if (RpcException.isSystemError(registerException.getOrinResponse().code) && !TextUtils.isEmpty(registerException.getOrinResponse().msgCode)) {
                        str7 = registerException.getOrinResponse().msgCode;
                    } else {
                        str7 = registerException.getOrinResponse().code + "";
                    }
                } else {
                    str7 = registerException.getCode() + "";
                }
                String loginTypeByTraceId = UTConstant.getLoginTypeByTraceId(str5);
                Properties properties = new Properties();
                properties.setProperty("monitor", "T");
                UserTrackAdapter.sendUT(str6, UTConstant.CustomEvent.UT_SINGLE_LOGIN_FAILURE, str7, loginTypeByTraceId, properties);
                Properties properties2 = new Properties();
                properties2.setProperty("monitor", "T");
                UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstant.CustomEvent.UT_LOGIN_TO_REG_FAILURE, str7, UTConstant.getLoginTypeByTraceId(str5), properties2);
                LoginTasksCallback loginTasksCallback2 = loginTasksCallback;
                if (loginTasksCallback2 != null) {
                    loginTasksCallback2.onFail(new LoginException(registerException == null ? Integer.parseInt(UTConstant.ErrorCode.LOGIN2REG_ERROR) : registerException.getCode(), registerException == null ? ResourceUtil.getNetworkError() : registerException.getMsg()));
                }
            }

            @Override // com.ali.user.mobile.register.tasks.BaseRegisterTask.RegisterTasksCallback
            public void onCancel() {
                LoginTasksCallback loginTasksCallback2 = loginTasksCallback;
                if (loginTasksCallback2 != null) {
                    loginTasksCallback2.onCancel();
                }
            }
        });
    }

    public void onReceiverOtherError(RpcResponse<LoginReturnData> rpcResponse, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        if (loginTasksCallback != null) {
            loginTasksCallback.onFail(new LoginException<>(rpcResponse == null ? 1100 : rpcResponse.code, rpcResponse == null ? ResourceUtil.getNetworkError() : rpcResponse.message, rpcResponse));
        }
    }

    public void onReceiveAlertWithH5(LoginBaseParam loginBaseParam, RpcResponse<LoginReturnData> rpcResponse, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        if (loginTasksCallback != null) {
            loginTasksCallback.onFail(new LoginException<>(1000, rpcResponse == null ? ResourceUtil.getNetworkError() : rpcResponse.message, rpcResponse));
        }
    }

    public void onReceiveNotify(LoginBaseParam loginBaseParam, RpcResponse<LoginReturnData> rpcResponse, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        if (loginTasksCallback != null) {
            loginTasksCallback.onFail(new LoginException<>(900, rpcResponse == null ? ResourceUtil.getNetworkError() : rpcResponse.message, rpcResponse));
        }
    }

    public void onReceiveToast(LoginBaseParam loginBaseParam, RpcResponse<LoginReturnData> rpcResponse, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        if (loginTasksCallback != null) {
            loginTasksCallback.onFail(new LoginException<>(800, rpcResponse == null ? ResourceUtil.getNetworkError() : rpcResponse.message, rpcResponse));
        }
    }

    public void onReceiveAlert(LoginBaseParam loginBaseParam, RpcResponse<LoginReturnData> rpcResponse, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        if (loginTasksCallback != null) {
            loginTasksCallback.onFail(new LoginException<>(700, rpcResponse == null ? ResourceUtil.getNetworkError() : rpcResponse.message, rpcResponse));
        }
    }

    public int getErrorCode(RpcResponse<LoginReturnData> rpcResponse) {
        int i;
        if (rpcResponse == null || (i = rpcResponse.code) == 0) {
            return 1100;
        }
        return i;
    }

    public String getErrorMsg(RpcResponse<LoginReturnData> rpcResponse) {
        if (rpcResponse == null || TextUtils.isEmpty(rpcResponse.message)) {
            return ResourceUtil.getStringById("aliuser_network_error");
        }
        return rpcResponse.message;
    }

    public void matchHistoryAccount() {
        LoginBaseParam loginBaseParam = this.loginParam;
        if (loginBaseParam == null || !loginBaseParam.isFromAccount) {
            return;
        }
        long j = loginBaseParam.hid;
        HistoryAccount historyAccountFindHistoryAccount = j != 0 ? SecurityGuardManagerWraper.findHistoryAccount(j) : null;
        if (historyAccountFindHistoryAccount != null) {
            LoginBaseParam loginBaseParam2 = this.loginParam;
            loginBaseParam2.deviceTokenKey = historyAccountFindHistoryAccount.tokenKey;
            loginBaseParam2.hid = historyAccountFindHistoryAccount.userId;
            loginBaseParam2.isFromAccount = true;
        }
    }
}
