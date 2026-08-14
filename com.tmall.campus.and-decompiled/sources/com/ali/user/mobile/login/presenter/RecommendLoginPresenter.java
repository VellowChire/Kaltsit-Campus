package com.ali.user.mobile.login.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.info.AppInfo;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.model.AppLaunchInfoResponseData;
import com.ali.user.mobile.login.p022ui.BaseLoginView;
import com.ali.user.mobile.login.p022ui.LoginModeState;
import com.ali.user.mobile.login.p022ui.RecommendLoginView;
import com.ali.user.mobile.login.service.impl.UserLoginServiceImpl;
import com.ali.user.mobile.model.DeviceTokenSignParam;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.mobile.rpc.HistoryAccount;
import com.ali.user.mobile.rpc.RpcRequest;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.security.AlibabaSecurityTokenService;
import com.ali.user.mobile.security.SecurityGuardManagerWraper;
import com.ali.user.mobile.service.NumberAuthService;
import com.ali.user.mobile.service.RpcService;
import com.ali.user.mobile.service.ServiceFactory;
import com.ali.user.mobile.utils.NetworkUtil;
import com.ali.user.mobile.utils.ResourceUtil;
import com.ali.user.mobile.utils.ScreenUtil;
import com.ali.user.mobile.utils.SharedPreferencesUtil;
import com.ali.user.mobile.utils.UTConstans;
import com.alibaba.fastjson.JSON;
import com.taobao.login4android.config.LoginSwitch;
import com.taobao.login4android.session.SessionManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class RecommendLoginPresenter extends BaseLoginPresenter {
    protected static final String TAG = "login." + RecommendLoginPresenter.class.getSimpleName();

    public RecommendLoginPresenter(BaseLoginView baseLoginView, LoginParam loginParam) {
        super(baseLoginView, loginParam);
    }

    public void getLoginFlow() {
        BaseLoginView baseLoginView = this.mViewer;
        if (baseLoginView == null || !baseLoginView.isActive()) {
            return;
        }
        this.mViewer.showLoading();
        getLoginFlowRequest(this.mLoginParam, new RpcRequestCallback() { // from class: com.ali.user.mobile.login.presenter.RecommendLoginPresenter.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ali.user.mobile.callback.RpcRequestCallback
            public void onSuccess(RpcResponse rpcResponse) {
                boolean z;
                BaseLoginView baseLoginView2 = RecommendLoginPresenter.this.mViewer;
                if (baseLoginView2 == null || !baseLoginView2.isActive()) {
                    return;
                }
                RecommendLoginPresenter.this.mViewer.dismissLoading();
                BaseLoginView baseLoginView3 = RecommendLoginPresenter.this.mViewer;
                if (baseLoginView3 == null || !baseLoginView3.isActive() || rpcResponse == null) {
                    return;
                }
                LoginFlowReturnData loginFlowReturnData = (LoginFlowReturnData) ((LoginFlowResponseData) rpcResponse).returnValue;
                if (TextUtils.equals(rpcResponse.actionType, "SUCCESS")) {
                    UserTrackAdapter.sendUT(UTConstans.PageName.UT_PAGE_RECOMMEND_LOGIN, UTConstans.CustomEvent.UT_RECOMMEND_LOGIN_SUCCESS, "recommendLogin=" + loginFlowReturnData.recommendLoginFlow, null);
                    ArrayList arrayList = new ArrayList();
                    if (TextUtils.equals(loginFlowReturnData.recommendLoginFlow, LoginModeState.SIM_LOGIN.name())) {
                        z = false;
                    } else if (TextUtils.equals(loginFlowReturnData.recommendLoginFlow, LoginModeState.BIOMETRIC.name()) && TextUtils.isEmpty(SecurityGuardManagerWraper.getFingerValue(loginFlowReturnData.biometricId))) {
                        z = true;
                    } else {
                        arrayList.add(loginFlowReturnData.recommendLoginFlow);
                        z = false;
                    }
                    String[] strArr = loginFlowReturnData.otherLoginFlows;
                    if (strArr != null && strArr.length > 0) {
                        for (String str : strArr) {
                            if (!TextUtils.equals(str, LoginModeState.SIM_LOGIN.name())) {
                                arrayList.add(str);
                            }
                        }
                    }
                    if (z) {
                        try {
                            if (arrayList.size() > 0) {
                                UserTrackAdapter.sendUT("recommendFingerButNoData");
                                loginFlowReturnData.recommendLoginFlow = (String) arrayList.get(0);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    LoginParam loginParam = new LoginParam();
                    loginParam.loginId = loginFlowReturnData.loginId;
                    loginParam.countryCode = loginFlowReturnData.countryCode;
                    loginParam.phoneCode = loginFlowReturnData.phoneCode;
                    loginParam.callRpc = RecommendLoginPresenter.this.mLoginParam.callRpc;
                    try {
                        loginParam.hid = Long.parseLong(loginFlowReturnData.havanaId);
                    } catch (Throwable unused) {
                    }
                    ((RecommendLoginView) RecommendLoginPresenter.this.mViewer).updateAccountInfo(loginFlowReturnData);
                    if (TextUtils.equals(loginFlowReturnData.recommendLoginFlow, LoginModeState.SMS_LOGIN.name())) {
                        ((RecommendLoginView) RecommendLoginPresenter.this.mViewer).onRecommendSmsLogin(loginFlowReturnData.recommendLoginFlow, arrayList, loginParam);
                        return;
                    }
                    if (TextUtils.equals(loginFlowReturnData.recommendLoginFlow, LoginModeState.PASSWORD.name())) {
                        ((RecommendLoginView) RecommendLoginPresenter.this.mViewer).onRecommendPwdLogin(loginFlowReturnData.recommendLoginFlow, arrayList, loginParam);
                        return;
                    }
                    if (TextUtils.equals(loginFlowReturnData.recommendLoginFlow, LoginModeState.SIM_LOGIN.name())) {
                        ((RecommendLoginView) RecommendLoginPresenter.this.mViewer).onRecommendSimLogin(loginFlowReturnData.recommendLoginFlow, arrayList, loginParam);
                        return;
                    } else if (TextUtils.equals(loginFlowReturnData.recommendLoginFlow, LoginModeState.SCAN_FACE.name())) {
                        ((RecommendLoginView) RecommendLoginPresenter.this.mViewer).onRecommendFaceLogin(loginFlowReturnData.recommendLoginFlow, arrayList, loginParam);
                        return;
                    } else {
                        if (TextUtils.equals(loginFlowReturnData.recommendLoginFlow, LoginModeState.BIOMETRIC.name())) {
                            ((RecommendLoginView) RecommendLoginPresenter.this.mViewer).onRecommendBioLogin(loginFlowReturnData.recommendLoginFlow, arrayList, loginParam);
                            return;
                        }
                        return;
                    }
                }
                onError(rpcResponse);
            }

            @Override // com.ali.user.mobile.callback.RpcRequestCallback
            public void onError(RpcResponse rpcResponse) {
                RecommendLoginPresenter.this.mViewer.dismissLoading();
                if (rpcResponse != null && TextUtils.equals(rpcResponse.actionType, ApiConstants.ResultActionType.FORCE_TOAST)) {
                    RecommendLoginPresenter.this.mViewer.toast(rpcResponse.message, 1);
                    return;
                }
                if (rpcResponse != null && "mobileNeedCheck".equals(rpcResponse.codeGroup) && ApiConstants.ResultActionType.TOAST.equals(rpcResponse.actionType)) {
                    RecommendLoginPresenter recommendLoginPresenter = RecommendLoginPresenter.this;
                    ((RecommendLoginView) recommendLoginPresenter.mViewer).onNeedAlert(recommendLoginPresenter.mLoginParam, rpcResponse);
                } else if (rpcResponse != null && "guideH5".equals(rpcResponse.codeGroup)) {
                    RecommendLoginPresenter recommendLoginPresenter2 = RecommendLoginPresenter.this;
                    ((RecommendLoginView) recommendLoginPresenter2.mViewer).onGuideH5(recommendLoginPresenter2.mLoginParam, rpcResponse);
                } else {
                    RecommendLoginPresenter recommendLoginPresenter3 = RecommendLoginPresenter.this;
                    LoginParam loginParam = recommendLoginPresenter3.mLoginParam;
                    recommendLoginPresenter3.onGetLoginFlowError(rpcResponse, loginParam == null ? "" : loginParam.loginId);
                }
            }
        });
    }

    public void onFlowLimitLocked(String str) {
        ((RecommendLoginView) this.mViewer).onFlowLimitLocked(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGetLoginFlowError(RpcResponse rpcResponse, String str) {
        String networkError;
        BaseLoginView baseLoginView = this.mViewer;
        if (baseLoginView == null || !baseLoginView.isActive()) {
            return;
        }
        this.mViewer.dismissLoading();
        if (rpcResponse != null && rpcResponse.code != 3004) {
            onFlowLimitLocked(str);
            return;
        }
        if (rpcResponse == null) {
            networkError = "";
        } else {
            networkError = rpcResponse.message;
        }
        if (TextUtils.isEmpty(networkError)) {
            networkError = ResourceUtil.getNetworkError();
        }
        this.mViewer.toast(networkError, 0);
    }

    public static AppLaunchInfoResponseData fireAppLaunchRequest(LoginParam loginParam, HistoryAccount historyAccount) {
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.API_NAME = ApiConstants.ApiName.API_CALLED_BEFORE_LOGIN_PAGE;
        rpcRequest.VERSION = "1.0";
        rpcRequest.timeoutMilliSecond = 1000;
        AppLaunchRequest appLaunchRequest = new AppLaunchRequest();
        buildLoginFlowRequest(loginParam, appLaunchRequest);
        boolean zIsPad = ScreenUtil.isPad(DataProviderFactory.getApplicationContext());
        appLaunchRequest.pad = zIsPad;
        UserTrackAdapter.sendExtendUT("client_pad", String.valueOf(zIsPad));
        HashMap map = new HashMap();
        appLaunchRequest.ext = map;
        map.put("lastLoginType", getLastLoginType());
        if (historyAccount != null) {
            appLaunchRequest.deviceTokenKey = historyAccount.tokenKey;
            appLaunchRequest.hid = String.valueOf(historyAccount.userId);
            DeviceTokenSignParam deviceTokenSignParam = new DeviceTokenSignParam();
            if (!TextUtils.isEmpty(DataProviderFactory.getDataProvider().getAppkey())) {
                deviceTokenSignParam.addAppKey(DataProviderFactory.getDataProvider().getAppkey());
            }
            deviceTokenSignParam.addAppVersion(AppInfo.getInstance().getAndroidAppVersion());
            deviceTokenSignParam.addHavanaId(String.valueOf(historyAccount.userId));
            deviceTokenSignParam.addTimestamp(String.valueOf(appLaunchRequest.f4300t));
            deviceTokenSignParam.addSDKVersion(AppInfo.getInstance().getSdkVersion());
            if (!TextUtils.isEmpty(historyAccount.tokenKey)) {
                appLaunchRequest.deviceTokenSign = AlibabaSecurityTokenService.sign(historyAccount.tokenKey, deviceTokenSignParam.build());
            }
            appLaunchRequest.ext.put("ytid", Long.valueOf(historyAccount.userId));
        } else {
            appLaunchRequest.firstLogin = true;
        }
        appLaunchRequest.alipayInstalled = loginParam.alipayInstalled;
        appLaunchRequest.onceLogined = !TextUtils.isEmpty(SessionManager.getInstance(DataProviderFactory.getDataProvider().getContext()).getOldUserId());
        if (ServiceFactory.getService(NumberAuthService.class) != null && ((NumberAuthService) ServiceFactory.getService(NumberAuthService.class)).getAuthInfoMap() != null && LoginSwitch.getSwitch("getloginflow_take_maskmobile", "true")) {
            appLaunchRequest.maskMobile = ((NumberAuthService) ServiceFactory.getService(NumberAuthService.class)).getAuthInfoMap().get("number");
        }
        rpcRequest.addParam("loginInfo", JSON.toJSONString(appLaunchRequest));
        rpcRequest.addParam("riskControlInfo", JSON.toJSONString(UserLoginServiceImpl.getScanFaceWSecurityData()));
        HashMap map2 = new HashMap();
        map2.put("sdkTraceId", loginParam.sdkTraceId);
        rpcRequest.addParam("ext", JSON.toJSONString(map2));
        return (AppLaunchInfoResponseData) ((RpcService) ServiceFactory.getService(RpcService.class)).post(rpcRequest, AppLaunchInfoResponseData.class);
    }

    public static String getLastLoginType() {
        String str = (String) SharedPreferencesUtil.getData(DataProviderFactory.getApplicationContext(), "login_type", "");
        if (LoginType.ServerLoginType.AlipaySSOLogin.getType().equals(str) || LoginType.LocalLoginType.LOGIN_TYPE_ALIPAY.equals(str)) {
            return "alipay";
        }
        if (LoginType.ServerLoginType.PasswordLogin.getType().equals(str)) {
            return "pwd";
        }
        if (LoginType.ServerLoginType.SMSLogin.getType().equals(str)) {
            return "sms";
        }
        if (LoginType.ServerLoginType.FaceLogin.getType().equals(str)) {
            return "face";
        }
        return LoginType.ServerLoginType.SimLogin.getType().equals(str) ? "sim" : str;
    }

    public void getLoginFlowRequest(LoginParam loginParam, RpcRequestCallback rpcRequestCallback) {
        Map<String, String> map;
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.API_NAME = ApiConstants.ApiName.GET_LOGIN_FLOW;
        rpcRequest.VERSION = "1.0";
        LoginFlowRequest loginFlowRequest = new LoginFlowRequest();
        buildLoginFlowRequest(loginParam, loginFlowRequest);
        UserLoginServiceImpl.addExt(loginFlowRequest);
        rpcRequest.addParam("loginInfo", JSON.toJSONString(loginFlowRequest));
        rpcRequest.addParam("riskControlInfo", JSON.toJSONString(UserLoginServiceImpl.getScanFaceWSecurityData()));
        Map<String, String> map2 = new HashMap<>();
        if (loginParam != null && (map = loginParam.ext) != null) {
            map2 = map;
        }
        map2.put("sdkTraceId", loginParam.sdkTraceId);
        if (ServiceFactory.getService(NumberAuthService.class) != null && ((NumberAuthService) ServiceFactory.getService(NumberAuthService.class)).getAuthInfoMap() != null && LoginSwitch.getSwitch("getloginflow_take_maskmobile", "true")) {
            String str = ((NumberAuthService) ServiceFactory.getService(NumberAuthService.class)).getAuthInfoMap().get("number");
            if (!TextUtils.isEmpty(str)) {
                map2.put("maskMobile", str);
            }
        }
        if (LoginSwitch.getSwitch("isRecommendNotOpenFace", "true")) {
            map2.put("isRecommendNotOpenFace", "true");
        }
        rpcRequest.addParam("ext", JSON.toJSONString(map2));
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequest, LoginFlowResponseData.class, rpcRequestCallback);
    }

    public static void buildLoginFlowRequest(LoginParam loginParam, LoginFlowRequest loginFlowRequest) {
        Context applicationContext = DataProviderFactory.getApplicationContext();
        UserLoginServiceImpl.getInstance();
        UserLoginServiceImpl.buildBaseRequest(loginParam, loginFlowRequest);
        loginFlowRequest.mobileNetworkOn = NetworkUtil.checkEnv(applicationContext);
        loginFlowRequest.loginId = loginParam.loginId;
        loginFlowRequest.f4300t = System.currentTimeMillis();
        loginFlowRequest.locale = ResourceUtil.getLocaleStr();
        loginFlowRequest.site = 0;
    }
}
