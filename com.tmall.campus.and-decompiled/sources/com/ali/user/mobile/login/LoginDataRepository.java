package com.ali.user.mobile.login;

import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.info.AppInfo;
import com.ali.user.mobile.login.service.impl.UserLoginServiceImpl;
import com.ali.user.mobile.model.LoginBaseParam;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.mobile.rpc.RpcRequest;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.filter.IAfterFilter;
import com.ali.user.mobile.rpc.login.model.DefaultLoginResponseData;
import com.ali.user.mobile.rpc.login.model.TokenLoginRequest;
import com.ali.user.mobile.rpc.login.model.TouristLoginRequest;
import com.ali.user.mobile.security.SecurityGuardManagerWraper;
import com.ali.user.mobile.service.RpcService;
import com.ali.user.mobile.service.ServiceFactory;
import com.alibaba.fastjson.JSON;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class LoginDataRepository {
    private static LoginDataRepository instance;

    private LoginDataRepository() {
    }

    public static LoginDataRepository getInstance() {
        if (instance == null) {
            synchronized (LoginDataRepository.class) {
                try {
                    if (instance == null) {
                        instance = new LoginDataRepository();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public void simLogin(final LoginParam loginParam, Map<String, String> map, RpcRequestCallback rpcRequestCallback) {
        RpcRequest rpcRequestBuildSimLoginRequestInner = UserLoginServiceImpl.getInstance().buildSimLoginRequestInner(loginParam, ApiConstants.ApiName.API_SIM_LOGIN, "", map);
        rpcRequestBuildSimLoginRequestInner.addAfter(new IAfterFilter() { // from class: com.ali.user.mobile.login.LoginDataRepository.1
            @Override // com.ali.user.mobile.rpc.filter.IAfterFilter
            public String doAfter(RpcResponse rpcResponse) {
                UserLoginServiceImpl.getInstance().tokenLoginUT(rpcResponse, loginParam, false);
                return "STOP";
            }
        });
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequestBuildSimLoginRequestInner, DefaultLoginResponseData.class, String.valueOf(loginParam.hid), rpcRequestCallback);
    }

    public void unifyLoginWithTaobaoGW(final LoginBaseParam loginBaseParam, RpcRequestCallback rpcRequestCallback) {
        RpcRequest rpcRequestBuildPwdLoginRequest = UserLoginServiceImpl.getInstance().buildPwdLoginRequest(loginBaseParam);
        rpcRequestBuildPwdLoginRequest.addAfter(new IAfterFilter() { // from class: com.ali.user.mobile.login.LoginDataRepository.2
            @Override // com.ali.user.mobile.rpc.filter.IAfterFilter
            public String doAfter(RpcResponse rpcResponse) {
                UserLoginServiceImpl.getInstance().pwdLoginUT(loginBaseParam, rpcResponse);
                return "STOP";
            }
        });
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequestBuildPwdLoginRequest, DefaultLoginResponseData.class, String.valueOf(loginBaseParam.hid), rpcRequestCallback);
    }

    public void loginByToken(final LoginBaseParam loginBaseParam, RpcRequestCallback rpcRequestCallback) {
        RpcRequest rpcRequestBuildLoginByTokenRequest = UserLoginServiceImpl.getInstance().buildLoginByTokenRequest(loginBaseParam);
        rpcRequestBuildLoginByTokenRequest.addAfter(new IAfterFilter() { // from class: com.ali.user.mobile.login.LoginDataRepository.3
            @Override // com.ali.user.mobile.rpc.filter.IAfterFilter
            public String doAfter(RpcResponse rpcResponse) {
                UserLoginServiceImpl.getInstance().tokenLoginUT(rpcResponse, loginBaseParam, true);
                return "STOP";
            }
        });
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequestBuildLoginByTokenRequest, DefaultLoginResponseData.class, String.valueOf(loginBaseParam.hid), rpcRequestCallback);
    }

    public void simLoginWithUserInput(final LoginBaseParam loginBaseParam, RpcRequestCallback rpcRequestCallback) {
        RpcRequest rpcRequestBuildSimLoginWithUserInputRequest = UserLoginServiceImpl.getInstance().buildSimLoginWithUserInputRequest(loginBaseParam);
        rpcRequestBuildSimLoginWithUserInputRequest.addAfter(new IAfterFilter() { // from class: com.ali.user.mobile.login.LoginDataRepository.4
            @Override // com.ali.user.mobile.rpc.filter.IAfterFilter
            public String doAfter(RpcResponse rpcResponse) {
                UserLoginServiceImpl.getInstance().tokenLoginUT(rpcResponse, loginBaseParam, false);
                return "STOP";
            }
        });
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequestBuildSimLoginWithUserInputRequest, DefaultLoginResponseData.class, String.valueOf(loginBaseParam.hid), rpcRequestCallback);
    }

    public void simLogin(final LoginBaseParam loginBaseParam, RpcRequestCallback rpcRequestCallback) {
        RpcRequest rpcRequestBuildSimLoginRequest = UserLoginServiceImpl.getInstance().buildSimLoginRequest(loginBaseParam);
        rpcRequestBuildSimLoginRequest.addAfter(new IAfterFilter() { // from class: com.ali.user.mobile.login.LoginDataRepository.5
            @Override // com.ali.user.mobile.rpc.filter.IAfterFilter
            public String doAfter(RpcResponse rpcResponse) {
                UserLoginServiceImpl.getInstance().tokenLoginUT(rpcResponse, loginBaseParam, false);
                return "STOP";
            }
        });
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequestBuildSimLoginRequest, DefaultLoginResponseData.class, String.valueOf(loginBaseParam.hid), rpcRequestCallback);
    }

    public void touristLogin(String str, LoginParam loginParam, RpcRequestCallback rpcRequestCallback) {
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.API_NAME = ApiConstants.ApiName.TOURIST_LOGIN;
        rpcRequest.VERSION = "1.0";
        TouristLoginRequest touristLoginRequest = new TouristLoginRequest();
        touristLoginRequest.appName = DataProviderFactory.getDataProvider().getAppkey();
        touristLoginRequest.sdkVersion = AppInfo.getInstance().getSdkVersion();
        touristLoginRequest.ttid = DataProviderFactory.getDataProvider().getTTID();
        touristLoginRequest.utdid = AppInfo.getInstance().getUtdid();
        touristLoginRequest.deviceId = DataProviderFactory.getDataProvider().getDeviceId();
        touristLoginRequest.thirdId = str;
        touristLoginRequest.deviceType = "device_app";
        touristLoginRequest.site = DataProviderFactory.getDataProvider().getSite();
        HashMap map = new HashMap();
        map.put("apiVersion", "2.0");
        rpcRequest.addParam("ext", JSON.toJSONString(map));
        rpcRequest.addParam("deviceInfo", JSON.toJSONString(touristLoginRequest));
        rpcRequest.addParam("riskControlInfo", JSON.toJSONString(SecurityGuardManagerWraper.buildWSecurityData()));
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequest, DefaultLoginResponseData.class, rpcRequestCallback);
    }

    public void finger(final LoginBaseParam loginBaseParam, RpcRequestCallback rpcRequestCallback) {
        UserLoginServiceImpl.loginRpcEntranceTracker(loginBaseParam);
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.API_NAME = ApiConstants.ApiName.BIOMETRIC_LOGIN;
        TokenLoginRequest tokenLoginRequest = new TokenLoginRequest();
        UserLoginServiceImpl.getInstance();
        UserLoginServiceImpl.buildBaseRequest(loginBaseParam, tokenLoginRequest);
        tokenLoginRequest.token = loginBaseParam.token;
        tokenLoginRequest.biometricId = loginBaseParam.biometricId;
        tokenLoginRequest.site = DataProviderFactory.getDataProvider().getSite();
        rpcRequest.addParam("tokenInfo", JSON.toJSONString(tokenLoginRequest));
        rpcRequest.addParam("riskControlInfo", JSON.toJSONString(SecurityGuardManagerWraper.buildWSecurityData()));
        rpcRequest.addAfter(new IAfterFilter() { // from class: com.ali.user.mobile.login.LoginDataRepository.6
            @Override // com.ali.user.mobile.rpc.filter.IAfterFilter
            public String doAfter(RpcResponse rpcResponse) {
                UserLoginServiceImpl.getInstance().tokenLoginUT(rpcResponse, loginBaseParam, false);
                return "STOP";
            }
        });
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequest, DefaultLoginResponseData.class, rpcRequestCallback);
    }
}
