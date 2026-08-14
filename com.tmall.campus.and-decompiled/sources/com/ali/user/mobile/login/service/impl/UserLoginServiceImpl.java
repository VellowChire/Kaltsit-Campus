package com.ali.user.mobile.login.service.impl;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ali.user.mobile.app.LoginContext;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.exception.RpcException;
import com.ali.user.mobile.info.AppInfo;
import com.ali.user.mobile.log.ApiReferer;
import com.ali.user.mobile.log.AppMonitorAdapter;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.AccountType;
import com.ali.user.mobile.login.model.AppLaunchInfoResponseData;
import com.ali.user.mobile.login.model.GetVerifyTokenResponseData;
import com.ali.user.mobile.login.presenter.ExtRiskData;
import com.ali.user.mobile.login.presenter.ScanFaceWSecurityData;
import com.ali.user.mobile.model.DeviceTokenSignParam;
import com.ali.user.mobile.model.LoginBaseParam;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.TokenType;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.mobile.rpc.HistoryAccount;
import com.ali.user.mobile.rpc.RpcRequest;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.ApplyTokenRequest;
import com.ali.user.mobile.rpc.login.model.DefaultLoginResponseData;
import com.ali.user.mobile.rpc.login.model.LoginRequestBase;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.ali.user.mobile.rpc.login.model.LoginTokenResponseData;
import com.ali.user.mobile.rpc.login.model.MLoginTokenReturnValue;
import com.ali.user.mobile.rpc.login.model.MemberRequestBase;
import com.ali.user.mobile.rpc.login.model.PasswordLoginRequest;
import com.ali.user.mobile.rpc.login.model.SimLoginRequest;
import com.ali.user.mobile.rpc.login.model.TokenLoginRequest;
import com.ali.user.mobile.rpc.login.model.WSecurityData;
import com.ali.user.mobile.rpc.safe.RSAKey;
import com.ali.user.mobile.rpc.safe.Rsa;
import com.ali.user.mobile.security.AlibabaSecurityTokenService;
import com.ali.user.mobile.security.SecurityGuardManagerWraper;
import com.ali.user.mobile.service.FingerprintService;
import com.ali.user.mobile.service.NumberAuthService;
import com.ali.user.mobile.service.RpcService;
import com.ali.user.mobile.service.ServiceFactory;
import com.ali.user.mobile.utils.FileUtil;
import com.ali.user.mobile.utils.ResourceUtil;
import com.ali.user.mobile.utils.ScreenUtil;
import com.alibaba.fastjson.JSON;
import com.taobao.android.sns4android.SnsLoginRequest;
import com.taobao.login4android.config.LoginSwitch;
import com.taobao.login4android.constants.LoginStatus;
import com.taobao.login4android.session.SessionManager;
import com.taobao.login4android.session.cookies.LoginCookieUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes.dex */
public class UserLoginServiceImpl {
    private static UserLoginServiceImpl instance;
    private final String TAG = "login.UserLoginServiceImpl";

    public static UserLoginServiceImpl getInstance() {
        if (instance == null) {
            instance = new UserLoginServiceImpl();
        }
        return instance;
    }

    private UserLoginServiceImpl() {
    }

    public RpcResponse easyLogin(LoginParam loginParam) {
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.API_NAME = ApiConstants.ApiName.EASY_LOGIN;
        rpcRequest.VERSION = "1.0";
        PasswordLoginRequest passwordLoginRequest = new PasswordLoginRequest();
        passwordLoginRequest.loginId = loginParam.loginId;
        passwordLoginRequest.password = loginParam.password;
        int i = loginParam.site;
        passwordLoginRequest.site = i;
        if (i == 4) {
            passwordLoginRequest.loginType = AccountType.ICBU_ACCOUNT.getType();
        } else {
            passwordLoginRequest.loginType = (DataProviderFactory.getDataProvider().isYoukuApps() ? AccountType.YOUKU_ACCOUNT : AccountType.TAOBAO_ACCOUNT).getType();
        }
        rpcRequest.requestSite = loginParam.site;
        rpcRequest.addParam("loginInfo", JSON.toJSONString(passwordLoginRequest));
        return ((RpcService) ServiceFactory.getService(RpcService.class)).post(rpcRequest, DefaultLoginResponseData.class, String.valueOf(loginParam.hid));
    }

    public RpcRequest buildPwdLoginRequest(LoginBaseParam loginBaseParam) {
        loginRpcEntranceTracker(loginBaseParam);
        RpcRequest rpcRequest = new RpcRequest();
        PasswordLoginRequest passwordLoginRequest = new PasswordLoginRequest();
        Map map = loginBaseParam.ext;
        if (map == null) {
            map = new HashMap();
        }
        map.put("apiVersion", "2.0");
        try {
            map.put("deviceName", Build.MODEL);
            map.put("sdkTraceId", loginBaseParam.sdkTraceId);
        } catch (Exception e) {
            e.printStackTrace();
        }
        String str = loginBaseParam.h5QueryString;
        if (str != null) {
            map.put(ApiConstants.ApiField.H5_QUERY_STRING, str);
        }
        if (LoginSwitch.getSwitch("pwd2sms_pwdpage", "true")) {
            map.put("scene", "recommendLogin");
            map.remove(ApiConstants.ApiField.SNS_BIND_TITLE);
            map.remove(ApiConstants.ApiField.SNS_BIND_CONTENT);
        }
        if (LoginSwitch.getSwitch(LoginSwitch.PWD_ERROR_TO_ALIPAY, "true")) {
            map.put("alipayInstalled", String.valueOf(loginBaseParam.alipayInstalled));
        }
        if (loginBaseParam.site == 4) {
            rpcRequest.API_NAME = ApiConstants.ApiName.OCEAN_PW_LOGIN;
            rpcRequest.VERSION = "1.0";
            passwordLoginRequest.loginType = AccountType.ICBU_ACCOUNT.getType();
            if (!TextUtils.isEmpty(loginBaseParam.snsTrustLoginToken)) {
                map.put(ApiConstants.ApiField.SNS_TRUST_LOGIN_TOKEN, loginBaseParam.snsTrustLoginToken);
            }
            map.put(ApiConstants.ApiField.OCEAN_APPKEY, DataProviderFactory.getDataProvider().getOceanAppkey());
        } else {
            rpcRequest.API_NAME = ApiConstants.ApiName.PW_LOGIN;
            rpcRequest.VERSION = "1.0";
            passwordLoginRequest.loginType = (DataProviderFactory.getDataProvider().isYoukuApps() ? AccountType.YOUKU_ACCOUNT : AccountType.TAOBAO_ACCOUNT).getType();
            if (!TextUtils.isEmpty(loginBaseParam.snsTrustLoginToken)) {
                map.put(ApiConstants.ApiField.SNS_TRUST_LOGIN_TOKEN, loginBaseParam.snsTrustLoginToken);
            }
        }
        addEaExt(map);
        rpcRequest.addParam("ext", JSON.toJSONString(map));
        int i = loginBaseParam.site;
        rpcRequest.requestSite = i;
        passwordLoginRequest.site = i;
        passwordLoginRequest.locale = ResourceUtil.getLocaleStr();
        passwordLoginRequest.loginId = loginBaseParam.loginId;
        if (!TextUtils.isEmpty(loginBaseParam.password)) {
            try {
                String rsaPubkey = RSAKey.getRsaPubkey();
                if (TextUtils.isEmpty(rsaPubkey)) {
                    TLogAdapter.m1844e("login.UserLoginServiceImpl", "RSAKey == null");
                    throw new RpcException("getRsaKeyResult is null");
                }
                passwordLoginRequest.password = Rsa.encrypt(loginBaseParam.password, rsaPubkey);
            } catch (RpcException e2) {
                throw new RpcException("get RSA exception===> " + e2.getMessage());
            }
        }
        passwordLoginRequest.pwdEncrypted = true;
        passwordLoginRequest.deviceId = DataProviderFactory.getDataProvider().getDeviceId();
        buildBaseRequest(loginBaseParam, passwordLoginRequest);
        passwordLoginRequest.f4300t = System.currentTimeMillis();
        if (!TextUtils.isEmpty(loginBaseParam.deviceTokenKey)) {
            passwordLoginRequest.deviceTokenKey = loginBaseParam.deviceTokenKey;
            DeviceTokenSignParam deviceTokenSignParam = new DeviceTokenSignParam();
            deviceTokenSignParam.addAppKey(DataProviderFactory.getDataProvider().getAppkey());
            deviceTokenSignParam.addAppVersion(AppInfo.getInstance().getAndroidAppVersion());
            deviceTokenSignParam.addHavanaId(String.valueOf(loginBaseParam.hid));
            deviceTokenSignParam.addTimestamp(String.valueOf(passwordLoginRequest.f4300t));
            deviceTokenSignParam.addSDKVersion(passwordLoginRequest.sdkVersion);
            passwordLoginRequest.deviceTokenSign = AlibabaSecurityTokenService.sign(passwordLoginRequest.deviceTokenKey, deviceTokenSignParam.build());
            passwordLoginRequest.hid = loginBaseParam.hid + "";
        }
        rpcRequest.addParam("loginInfo", JSON.toJSONString(passwordLoginRequest));
        rpcRequest.addParam("riskControlInfo", JSON.toJSONString(getScanFaceWSecurityData(loginBaseParam)));
        return rpcRequest;
    }

    public RpcRequest buildSimLoginRequest(LoginBaseParam loginBaseParam) {
        return buildSimLoginRequestInner(loginBaseParam, ApiConstants.ApiName.API_SIM_LOGIN, "", null);
    }

    public RpcRequest buildSimLoginWithUserInputRequest(LoginBaseParam loginBaseParam) {
        return buildSimLoginRequestInner(loginBaseParam, ApiConstants.ApiName.API_SIM_MOBILE_LOGIN, loginBaseParam.loginId, null);
    }

    public RpcRequest buildSimLoginRequestInner(LoginBaseParam loginBaseParam, String str, String str2, Map<String, String> map) {
        loginRpcEntranceTracker(loginBaseParam);
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.API_NAME = str;
        rpcRequest.VERSION = "1.0";
        SimLoginRequest simLoginRequest = new SimLoginRequest();
        buildBaseRequest(loginBaseParam, simLoginRequest);
        simLoginRequest.deviceId = DataProviderFactory.getDataProvider().getDeviceId();
        simLoginRequest.accessCode = loginBaseParam.token;
        if (!TextUtils.isEmpty(str2)) {
            simLoginRequest.loginId = loginBaseParam.loginId;
        }
        simLoginRequest.site = loginBaseParam.site;
        Map map2 = loginBaseParam.ext;
        if (map2 == null) {
            map2 = new HashMap();
        }
        if (ApiConstants.ApiName.API_SIM_LOGIN.equals(str)) {
            map2.put("syncMobileReopenCheck", "true");
        }
        map2.put("apiVersion", "2.0");
        try {
            map2.put("deviceName", Build.MODEL);
            map2.put("newSimLogin", "true");
            map2.put("sdkTraceId", loginBaseParam.sdkTraceId);
            if (map != null) {
                map2.putAll(map);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!TextUtils.isEmpty(loginBaseParam.snsTrustLoginToken)) {
            map2.put(ApiConstants.ApiField.SNS_TRUST_LOGIN_TOKEN, loginBaseParam.snsTrustLoginToken);
        }
        addEaExt(map2);
        rpcRequest.addParam("ext", JSON.toJSONString(map2));
        rpcRequest.addParam("loginInfo", JSON.toJSONString(simLoginRequest));
        rpcRequest.addParam("riskControlInfo", JSON.toJSONString(SecurityGuardManagerWraper.buildWSecurityData()));
        return rpcRequest;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.ali.user.mobile.rpc.login.model.MemberRequestBase] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.ali.user.mobile.rpc.login.model.MemberRequestBase] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00d3 -> B:44:0x00d6). Please report as a decompilation issue!!! */
    public static void buildExt(MemberRequestBase memberRequestBase) {
        try {
            if (memberRequestBase.ext == null) {
                memberRequestBase.ext = new HashMap();
            }
            memberRequestBase.ext.put("huaweiLogin", Boolean.valueOf(LoginStatus.huaweiLogin));
            if (DataProviderFactory.getDataProvider().isYoukuApps()) {
                memberRequestBase.ext.put("firstLogin", Boolean.valueOf(LoginStatus.youkuFirstLogin));
            } else {
                boolean zIsEmpty = TextUtils.isEmpty(SessionManager.getInstance(DataProviderFactory.getApplicationContext()).getOldUserId());
                LoginStatus.firstLogin = zIsEmpty;
                memberRequestBase.ext.put("firstLogin", Boolean.valueOf(zIsEmpty));
            }
            String apiRefer = ApiReferer.getApiRefer();
            if (!TextUtils.isEmpty(LoginStatus.mFrom)) {
                memberRequestBase.ext.put("aFrom", LoginStatus.mFrom);
            } else if (!TextUtils.isEmpty(apiRefer)) {
                memberRequestBase.ext.put("aFrom", apiRefer);
            }
            if (!TextUtils.isEmpty(LoginStatus.benifit_id)) {
                memberRequestBase.ext.put("benifit_id", LoginStatus.benifit_id);
            }
            if (DataProviderFactory.getDataProvider().getExternalData() != null) {
                memberRequestBase.ext.putAll(DataProviderFactory.getDataProvider().getExternalData());
            }
            ?? r4 = memberRequestBase;
            if (LoginSwitch.getSwitch("add_miid", "true")) {
                try {
                    String value = LoginCookieUtils.getValue("miid");
                    if (!TextUtils.isEmpty(value)) {
                        memberRequestBase.ext.put("miid", value);
                        TLogAdapter.m1844e("Ext", "miid =" + value);
                        r4 = memberRequestBase;
                    } else {
                        TLogAdapter.m1844e("Ext", "miid is null");
                        r4 = memberRequestBase;
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                    r4 = memberRequestBase;
                }
            }
            try {
                boolean zIsPad = ScreenUtil.isPad(DataProviderFactory.getApplicationContext());
                r4.ext.put("pad", Boolean.valueOf(zIsPad));
                memberRequestBase = "pad:" + zIsPad;
                TLogAdapter.m1843d("Ext", memberRequestBase);
            } catch (Exception e) {
                TLogAdapter.m1844e("Ext", "pad error:" + e.getMessage());
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void getScanToken(LoginBaseParam loginBaseParam, RpcRequestCallback rpcRequestCallback) {
        RpcRequest rpcRequestBuildScanRequest = buildScanRequest(loginBaseParam, ApiConstants.ApiName.FETCH_LOING_SCAN_TOKEN);
        HashMap map = new HashMap();
        map.put("apiVersion", "2.0");
        try {
            map.put("deviceName", Build.MODEL);
            map.put("sdkTraceId", loginBaseParam.sdkTraceId);
        } catch (Exception e) {
            e.printStackTrace();
        }
        rpcRequestBuildScanRequest.addParam("ext", JSON.toJSONString(map));
        rpcRequestBuildScanRequest.addParam("riskControlInfo", JSON.toJSONString(getScanFaceWSecurityData(loginBaseParam)));
        requestWithRemoteBusiness(rpcRequestBuildScanRequest, new GetVerifyTokenResponseData(), rpcRequestCallback);
    }

    public static ScanFaceWSecurityData getScanFaceWSecurityData() {
        return getScanFaceWSecurityData(null);
    }

    @NonNull
    public static ScanFaceWSecurityData getScanFaceWSecurityData(LoginBaseParam loginBaseParam) {
        WSecurityData wSecurityDataBuildWSecurityData;
        ScanFaceWSecurityData scanFaceWSecurityData = new ScanFaceWSecurityData();
        if (loginBaseParam == null || (wSecurityDataBuildWSecurityData = loginBaseParam.wua) == null) {
            wSecurityDataBuildWSecurityData = SecurityGuardManagerWraper.buildWSecurityData();
        }
        scanFaceWSecurityData.apdId = wSecurityDataBuildWSecurityData.apdId;
        scanFaceWSecurityData.f4301t = wSecurityDataBuildWSecurityData.f4301t;
        scanFaceWSecurityData.umidToken = wSecurityDataBuildWSecurityData.umidToken;
        scanFaceWSecurityData.wua = wSecurityDataBuildWSecurityData.wua;
        try {
            ExtRiskData extRiskData = new ExtRiskData();
            scanFaceWSecurityData.extRiskData = extRiskData;
            extRiskData.scanfaceWua = SecurityGuardManagerWraper.buildRPSecurityData().wua;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return scanFaceWSecurityData;
    }

    private RpcRequest buildScanRequest(LoginBaseParam loginBaseParam, String str) {
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.API_NAME = str;
        rpcRequest.VERSION = "1.0";
        rpcRequest.NEED_ECODE = false;
        rpcRequest.NEED_SESSION = false;
        LoginRequestBase loginRequestBase = new LoginRequestBase();
        loginRequestBase.hid = String.valueOf(loginBaseParam.hid);
        if (!TextUtils.isEmpty(loginBaseParam.deviceTokenKey)) {
            loginRequestBase.deviceTokenKey = loginBaseParam.deviceTokenKey;
            DeviceTokenSignParam deviceTokenSignParam = new DeviceTokenSignParam();
            deviceTokenSignParam.addAppKey(DataProviderFactory.getDataProvider().getAppkey());
            deviceTokenSignParam.addAppVersion(AppInfo.getInstance().getAndroidAppVersion());
            deviceTokenSignParam.addHavanaId(String.valueOf(loginBaseParam.hid));
            deviceTokenSignParam.addTimestamp(String.valueOf(loginRequestBase.f4300t));
            deviceTokenSignParam.addSDKVersion(loginRequestBase.sdkVersion);
            loginRequestBase.deviceTokenSign = AlibabaSecurityTokenService.sign(loginRequestBase.deviceTokenKey, deviceTokenSignParam.build());
            loginRequestBase.hid = loginBaseParam.hid + "";
        }
        HashMap map = new HashMap();
        map.put("apiVersion", "2.0");
        buildExt(map);
        loginRequestBase.appName = DataProviderFactory.getDataProvider().getAppkey();
        loginRequestBase.deviceId = DataProviderFactory.getDataProvider().getDeviceId();
        loginRequestBase.site = DataProviderFactory.getDataProvider().getSite();
        buildBaseRequest(loginBaseParam, loginRequestBase);
        loginRequestBase.f4300t = System.currentTimeMillis();
        rpcRequest.addParam("loginInfo", JSON.toJSONString(loginRequestBase));
        return rpcRequest;
    }

    private void buildExt(Map<String, String> map) {
        try {
            map.put("deviceName", Build.MODEL);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static <V extends RpcResponse<?>> void requestWithRemoteBusiness(RpcRequest rpcRequest, V v, RpcRequestCallback rpcRequestCallback) {
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequest, v.getClass(), rpcRequestCallback);
    }

    public static void loginRpcEntranceTracker(LoginBaseParam loginBaseParam) {
        if (loginBaseParam != null) {
            Properties properties = new Properties();
            properties.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
            properties.setProperty("loginId", loginBaseParam.loginId + "");
            properties.setProperty("site", loginBaseParam.site + "");
            properties.setProperty("monitor", "T");
            UserTrackAdapter.sendUT(loginBaseParam.utPageName, UTConstant.CustomEvent.UT_LOGIN_RPC, "", loginBaseParam.loginSourceType, properties);
            AppMonitorAdapter.commitSuccess("Page_Member_Login", "loginMonitorPoint", "action=loginRpc;biz=" + loginBaseParam.loginSourceType + ";page=" + loginBaseParam.utPageName);
        }
    }

    public void pwdLoginUT(LoginBaseParam loginBaseParam, RpcResponse rpcResponse) {
        String str;
        if (rpcResponse != null) {
            try {
                if (rpcResponse.actionType != null) {
                    if (loginBaseParam != null && !TextUtils.isEmpty(loginBaseParam.utPageName)) {
                        str = loginBaseParam.utPageName;
                    } else if (loginBaseParam != null && loginBaseParam.isFromAccount) {
                        str = UTConstant.PageName.UT_PAGE_HISTORY_LOGIN;
                    } else {
                        str = UTConstant.PageName.UT_PAGE_FIRST_LOGIN;
                    }
                    if ("SUCCESS".equals(rpcResponse.actionType)) {
                        Properties properties = new Properties();
                        properties.setProperty(UTConstant.Args.UT_PROPERTY_SUCCESS, "T");
                        if (!TextUtils.isEmpty(loginBaseParam.source)) {
                            if (TextUtils.equals("Page_Login5-Reg", loginBaseParam.source)) {
                                properties.setProperty("source", "Page_Login5-RegistSuc");
                            } else if (TextUtils.equals("Page_Login5-Login", loginBaseParam.source)) {
                                properties.setProperty("source", "Page_Login5-LoginSuc");
                            }
                        }
                        properties.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
                        properties.setProperty("continueLogin", UTConstant.Args.UT_SUCCESS_F);
                        if (loginBaseParam.isFromAccount) {
                            properties.setProperty("type", "NoFirstLoginSuccessByTb");
                        } else {
                            properties.setProperty("type", "TbLoginSuccess");
                        }
                        properties.setProperty("loginId", loginBaseParam.loginId + "");
                        properties.setProperty("site", loginBaseParam.site + "");
                        UserTrackAdapter.sendUT(str, UTConstant.CustomEvent.UT_LOGIN_SUCCESS, null, LoginType.LocalLoginType.PWD_LOGIN, properties);
                        Properties properties2 = new Properties();
                        properties2.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
                        properties2.setProperty("monitor", "T");
                        properties2.setProperty("site", DataProviderFactory.getDataProvider().getSite() + "");
                        properties2.setProperty("loginId", loginBaseParam.loginId + "");
                        UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstant.CustomEvent.UT_SINGLE_LOGIN_SUCCESS, "", LoginType.LocalLoginType.PWD_LOGIN, properties2);
                        return;
                    }
                    if ("H5".equals(rpcResponse.actionType)) {
                        Properties properties3 = new Properties();
                        properties3.setProperty(UTConstant.Args.UT_PROPERTY_SUCCESS, UTConstant.Args.UT_SUCCESS_F);
                        properties3.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
                        properties3.setProperty("continueLogin", UTConstant.Args.UT_SUCCESS_F);
                        if (loginBaseParam.isFromAccount) {
                            properties3.setProperty("type", "NoFirstLoginH5");
                        } else {
                            properties3.setProperty("type", "TbLoginH5");
                        }
                        properties3.setProperty("loginId", loginBaseParam.loginId + "");
                        properties3.setProperty("site", loginBaseParam.site + "");
                        UserTrackAdapter.sendUT(str, UTConstant.CustomEvent.UT_LOGIN_FAIL, String.valueOf(rpcResponse.code), LoginType.LocalLoginType.PWD_LOGIN, properties3);
                        return;
                    }
                    pwdFailUT(loginBaseParam, rpcResponse);
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
                pwdFailUT(loginBaseParam, rpcResponse);
                return;
            }
        }
        pwdFailUT(loginBaseParam, rpcResponse);
    }

    public void pwdFailUT(LoginBaseParam loginBaseParam, RpcResponse rpcResponse) {
        String strValueOf;
        String str;
        Properties properties = new Properties();
        properties.setProperty(UTConstant.Args.UT_PROPERTY_SUCCESS, UTConstant.Args.UT_SUCCESS_F);
        if (rpcResponse == null) {
            strValueOf = UTConstant.CustomEvent.UT_NETWORK_FAIL;
        } else {
            strValueOf = String.valueOf(rpcResponse.code);
        }
        if (loginBaseParam != null && !TextUtils.isEmpty(loginBaseParam.utPageName)) {
            str = loginBaseParam.utPageName;
        } else if (loginBaseParam == null || !loginBaseParam.isFromAccount) {
            properties.setProperty("type", "TbLoginFailure");
            str = UTConstant.PageName.UT_PAGE_FIRST_LOGIN;
        } else {
            properties.setProperty("type", "NoFirstLoginFailure");
            str = UTConstant.PageName.UT_PAGE_HISTORY_LOGIN;
        }
        properties.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
        properties.setProperty("loginId", loginBaseParam.loginId + "");
        properties.setProperty("site", loginBaseParam.site + "");
        UserTrackAdapter.sendUT(str, UTConstant.CustomEvent.UT_LOGIN_FAIL, strValueOf, LoginType.LocalLoginType.PWD_LOGIN, properties);
        Properties properties2 = new Properties();
        properties2.setProperty("monitor", "T");
        properties2.setProperty("loginId", loginBaseParam.loginId + "");
        properties2.setProperty("site", loginBaseParam.site + "");
        UserTrackAdapter.sendUT(str, UTConstant.CustomEvent.UT_SINGLE_LOGIN_FAILURE, strValueOf, LoginType.LocalLoginType.PWD_LOGIN, properties2);
    }

    public RpcRequest buildLoginByTokenRequest(LoginBaseParam loginBaseParam) {
        loginRpcEntranceTracker(loginBaseParam);
        return getTokenLoginRpcRequest(loginBaseParam);
    }

    public RpcResponse loginByToken(LoginParam loginParam) {
        RpcResponse rpcResponsePost = ((RpcService) ServiceFactory.getService(RpcService.class)).post(buildLoginByTokenRequest(loginParam), DefaultLoginResponseData.class, String.valueOf(loginParam.hid));
        tokenLoginUT(rpcResponsePost, loginParam, true);
        return rpcResponsePost;
    }

    @NonNull
    public RpcRequest getTokenLoginRpcRequest(LoginBaseParam loginBaseParam) {
        RpcRequest rpcRequest = new RpcRequest();
        TokenLoginRequest tokenLoginRequest = new TokenLoginRequest();
        Map map = loginBaseParam.ext;
        if (map == null) {
            map = new HashMap();
        }
        map.put("apiVersion", "2.0");
        try {
            map.put("deviceName", Build.MODEL);
            map.put("sdkTraceId", loginBaseParam.sdkTraceId);
        } catch (Exception e) {
            e.printStackTrace();
        }
        String str = loginBaseParam.h5QueryString;
        if (str != null) {
            map.put(ApiConstants.ApiField.H5_QUERY_STRING, str);
        }
        addEaExt(map);
        if (loginBaseParam.site == 4) {
            rpcRequest.API_NAME = ApiConstants.ApiName.OCEAN_TOKEN_LOGIN;
            rpcRequest.VERSION = "1.0";
            if (!TextUtils.isEmpty(loginBaseParam.snsTrustLoginToken)) {
                map.put(ApiConstants.ApiField.SNS_TRUST_LOGIN_TOKEN, loginBaseParam.snsTrustLoginToken);
            }
            map.put(ApiConstants.ApiField.OCEAN_APPKEY, DataProviderFactory.getDataProvider().getOceanAppkey());
            tokenLoginRequest.locale = ResourceUtil.getLocaleStr();
        } else {
            rpcRequest.API_NAME = ApiConstants.ApiName.TOKEN_LOGIN;
            rpcRequest.VERSION = "1.0";
            if (!TextUtils.isEmpty(loginBaseParam.snsTrustLoginToken)) {
                map.put(ApiConstants.ApiField.SNS_TRUST_LOGIN_TOKEN, loginBaseParam.snsTrustLoginToken);
            }
        }
        rpcRequest.addParam("ext", JSON.toJSONString(map));
        int i = loginBaseParam.site;
        rpcRequest.requestSite = i;
        tokenLoginRequest.site = i;
        buildBaseRequest(loginBaseParam, tokenLoginRequest);
        tokenLoginRequest.deviceId = DataProviderFactory.getDataProvider().getDeviceId();
        tokenLoginRequest.tokenType = TokenType.MLOGIN_TOKEN;
        tokenLoginRequest.scene = loginBaseParam.scene;
        tokenLoginRequest.token = loginBaseParam.token;
        rpcRequest.addParam("tokenInfo", JSON.toJSONString(tokenLoginRequest));
        rpcRequest.addParam("riskControlInfo", JSON.toJSONString(SecurityGuardManagerWraper.buildWSecurityData()));
        return rpcRequest;
    }

    public void tokenLoginUT(RpcResponse rpcResponse, LoginBaseParam loginBaseParam, boolean z) {
        String str;
        if (loginBaseParam == null) {
            try {
                loginBaseParam = new LoginParam();
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        String str2 = UTConstant.PageName.UT_PAGE_EXTEND;
        if (!TextUtils.isEmpty(loginBaseParam.utPageName)) {
            str2 = loginBaseParam.utPageName;
        }
        if (rpcResponse != null && (str = rpcResponse.actionType) != null) {
            boolean zEquals = "SUCCESS".equals(str);
            String str3 = UTConstant.Args.UT_SUCCESS_F;
            if (zEquals) {
                Properties properties = new Properties();
                properties.setProperty(UTConstant.Args.UT_PROPERTY_SUCCESS, "T");
                properties.setProperty("type", "ContinueLoginSuccess");
                if (!TextUtils.isEmpty(loginBaseParam.source)) {
                    if (TextUtils.equals("Page_Login5-Reg", loginBaseParam.source)) {
                        properties.setProperty("source", "Page_Login5-RegistSuc");
                    } else if (TextUtils.equals("Page_Login5-Login", loginBaseParam.source)) {
                        properties.setProperty("source", "Page_Login5-LoginSuc");
                    }
                }
                properties.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
                if (z) {
                    str3 = "T";
                }
                properties.setProperty("continueLogin", str3);
                String loginTypeByTraceId = UTConstant.getLoginTypeByTraceId(loginBaseParam.sdkTraceId);
                if (TextUtils.isEmpty(loginTypeByTraceId)) {
                    loginTypeByTraceId = UTConstant.getLoginTypeByTokenType(loginBaseParam.tokenType);
                }
                properties.setProperty("loginId", loginBaseParam.loginId + "");
                properties.setProperty("site", loginBaseParam.site + "");
                UserTrackAdapter.sendUT(str2, UTConstant.CustomEvent.UT_LOGIN_SUCCESS, null, loginTypeByTraceId, properties);
                Properties properties2 = new Properties();
                properties2.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
                properties2.setProperty("monitor", "T");
                properties2.setProperty("site", DataProviderFactory.getDataProvider().getSite() + "");
                properties2.setProperty("loginId", loginBaseParam.loginId + "");
                UserTrackAdapter.sendUT(str2, UTConstant.CustomEvent.UT_SINGLE_LOGIN_SUCCESS, "", loginTypeByTraceId, properties2);
                return;
            }
            if ("H5".equals(rpcResponse.actionType)) {
                Properties properties3 = new Properties();
                properties3.setProperty(UTConstant.Args.UT_PROPERTY_SUCCESS, UTConstant.Args.UT_SUCCESS_F);
                properties3.setProperty("type", "ContinueLoginH5");
                properties3.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
                if (z) {
                    str3 = "T";
                }
                properties3.setProperty("continueLogin", str3);
                properties3.setProperty("loginId", loginBaseParam.loginId + "");
                properties3.setProperty("site", loginBaseParam.site + "");
                String loginTypeByTraceId2 = UTConstant.getLoginTypeByTraceId(loginBaseParam.sdkTraceId);
                if (TextUtils.isEmpty(loginTypeByTraceId2)) {
                    loginTypeByTraceId2 = UTConstant.getLoginTypeByTokenType(loginBaseParam.tokenType);
                }
                UserTrackAdapter.sendUT(str2, UTConstant.CustomEvent.UT_LOGIN_FAIL, rpcResponse.code + "", loginTypeByTraceId2, properties3);
                return;
            }
            if (!ApiConstants.ResultActionType.REGISTER.equals(rpcResponse.actionType) && !ApiConstants.ResultActionType.TOKENLOGIN.equals(rpcResponse.actionType)) {
                tokenLoginFailure(str2, loginBaseParam, rpcResponse, z);
                return;
            }
            return;
        }
        tokenLoginFailure(str2, loginBaseParam, rpcResponse, z);
    }

    private void tokenLoginFailure(String str, LoginBaseParam loginBaseParam, RpcResponse rpcResponse, boolean z) {
        String loginTypeByTraceId;
        String str2;
        Properties properties = new Properties();
        if (loginBaseParam != null) {
            properties.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
            properties.setProperty("continueLogin", z ? "T" : UTConstant.Args.UT_SUCCESS_F);
            properties.setProperty("loginId", loginBaseParam.loginId + "");
            properties.setProperty("site", loginBaseParam.site + "");
        }
        if (loginBaseParam != null) {
            loginTypeByTraceId = UTConstant.getLoginTypeByTraceId(loginBaseParam.sdkTraceId);
            if (TextUtils.isEmpty(loginTypeByTraceId)) {
                loginTypeByTraceId = UTConstant.getLoginTypeByTokenType(loginBaseParam.tokenType);
            }
        } else {
            loginTypeByTraceId = "";
        }
        if (rpcResponse == null) {
            str2 = BiddingConst.ADN_ID.OTHER;
        } else {
            str2 = rpcResponse.code + "";
        }
        UserTrackAdapter.sendUT(str, UTConstant.CustomEvent.UT_LOGIN_FAIL, str2, loginTypeByTraceId, properties);
        Properties properties2 = new Properties();
        properties2.setProperty("monitor", "T");
        if (loginBaseParam != null) {
            properties2.setProperty("loginId", loginBaseParam.loginId + "");
            properties2.setProperty("site", loginBaseParam.site + "");
        }
        UserTrackAdapter.sendUT(str, UTConstant.CustomEvent.UT_SINGLE_LOGIN_FAILURE, str2, loginTypeByTraceId, properties2);
    }

    public RpcResponse<LoginReturnData> loginByAlipaySSOToken(String str, Map<String, Object> map, LoginParam loginParam) {
        loginRpcEntranceTracker(loginParam);
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.API_NAME = ApiConstants.ApiName.ALIPAY_SSO_LOGIN;
        rpcRequest.VERSION = "2.0";
        TokenLoginRequest tokenLoginRequest = new TokenLoginRequest();
        buildBaseRequest(loginParam, tokenLoginRequest);
        tokenLoginRequest.deviceId = DataProviderFactory.getDataProvider().getDeviceId();
        tokenLoginRequest.token = str;
        tokenLoginRequest.ext = map;
        int site = DataProviderFactory.getDataProvider().getSite();
        tokenLoginRequest.site = site;
        rpcRequest.requestSite = site;
        tokenLoginRequest.locale = ResourceUtil.getLocaleStr();
        rpcRequest.addParam("tokenInfo", JSON.toJSONString(tokenLoginRequest));
        try {
            HashMap map2 = new HashMap();
            map2.put("deviceName", Build.MODEL);
            map2.put("apiReferer", ApiReferer.getApiRefer());
            if (loginParam != null) {
                map2.put("sdkTraceId", loginParam.sdkTraceId);
            }
            rpcRequest.addParam("ext", JSON.toJSONString(map2));
        } catch (Exception e) {
            e.printStackTrace();
        }
        rpcRequest.addParam("riskControlInfo", JSON.toJSONString(getScanFaceWSecurityData(loginParam)));
        return ((RpcService) ServiceFactory.getService(RpcService.class)).post(rpcRequest, DefaultLoginResponseData.class);
    }

    public RpcResponse<MLoginTokenReturnValue> applyToken(int i, String str, Map<String, String> map) {
        HistoryAccount historyAccountFindHistoryAccount;
        RpcRequest rpcRequest = new RpcRequest();
        if (map == null) {
            map = new HashMap<>();
        }
        rpcRequest.requestSite = i;
        if (i == 4) {
            rpcRequest.API_NAME = ApiConstants.ApiName.OCEAN_APPLY_SSO_TOKEN;
            rpcRequest.VERSION = "1.0";
            rpcRequest.addParam("userId", str);
            map.put(ApiConstants.ApiField.OCEAN_APPKEY, DataProviderFactory.getDataProvider().getOceanAppkey());
        } else {
            rpcRequest.API_NAME = "com.taobao.mtop.mLoginTokenService.applySsoToken";
            rpcRequest.VERSION = "1.1";
        }
        rpcRequest.addParam("ext", JSON.toJSONString(map));
        rpcRequest.NEED_ECODE = true;
        rpcRequest.NEED_SESSION = true;
        ApplyTokenRequest applyTokenRequest = new ApplyTokenRequest();
        applyTokenRequest.appName = DataProviderFactory.getDataProvider().getAppkey();
        applyTokenRequest.f4299t = System.currentTimeMillis();
        applyTokenRequest.appVersion = AppInfo.getInstance().getAndroidAppVersion();
        applyTokenRequest.sdkVersion = AppInfo.getInstance().getSdkVersion();
        applyTokenRequest.site = i;
        if (!TextUtils.isEmpty(str) && (historyAccountFindHistoryAccount = SecurityGuardManagerWraper.findHistoryAccount(Long.parseLong(str))) != null) {
            applyTokenRequest.deviceTokenKey = historyAccountFindHistoryAccount.tokenKey;
            DeviceTokenSignParam deviceTokenSignParam = new DeviceTokenSignParam();
            if (!TextUtils.isEmpty(DataProviderFactory.getDataProvider().getAppkey())) {
                deviceTokenSignParam.addAppKey(DataProviderFactory.getDataProvider().getAppkey());
            }
            deviceTokenSignParam.addAppVersion(AppInfo.getInstance().getAndroidAppVersion());
            deviceTokenSignParam.addHavanaId(str);
            deviceTokenSignParam.addTimestamp(String.valueOf(applyTokenRequest.f4299t));
            deviceTokenSignParam.addSDKVersion(AppInfo.getInstance().getSdkVersion());
            if (!TextUtils.isEmpty(historyAccountFindHistoryAccount.tokenKey)) {
                applyTokenRequest.deviceTokenSign = AlibabaSecurityTokenService.sign(historyAccountFindHistoryAccount.tokenKey, deviceTokenSignParam.build());
            }
        }
        rpcRequest.addParam("request", JSON.toJSONString(applyTokenRequest));
        return ((RpcService) ServiceFactory.getService(RpcService.class)).post(rpcRequest, LoginTokenResponseData.class, str);
    }

    public RpcResponse unifySsoTokenLogin(LoginParam loginParam) {
        return ((RpcService) ServiceFactory.getService(RpcService.class)).post(buildUnifySsoTokenLoginRequest(loginParam), DefaultLoginResponseData.class, String.valueOf(loginParam.hid));
    }

    public RpcRequest buildUnifySsoTokenLoginRequest(LoginParam loginParam) {
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.API_NAME = ApiConstants.ApiName.UNIFY_SSO_LOGIN;
        rpcRequest.VERSION = "1.0";
        TokenLoginRequest tokenLoginRequest = new TokenLoginRequest();
        buildBaseRequest(loginParam, tokenLoginRequest);
        tokenLoginRequest.token = loginParam.token;
        int i = loginParam.site;
        rpcRequest.requestSite = i;
        tokenLoginRequest.site = i;
        tokenLoginRequest.locale = ResourceUtil.getLocaleStr();
        rpcRequest.addParam("tokenInfo", JSON.toJSONString(tokenLoginRequest));
        rpcRequest.addParam("riskControlInfo", JSON.toJSONString(SecurityGuardManagerWraper.buildWSecurityData()));
        return rpcRequest;
    }

    public RpcResponse getAppLaunchInfo(LoginParam loginParam) {
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.API_NAME = ApiConstants.ApiName.GET_APP_LAUNCH_INFO;
        rpcRequest.VERSION = "1.0";
        MemberRequestBase memberRequestBase = new MemberRequestBase();
        memberRequestBase.appName = DataProviderFactory.getDataProvider().getAppkey();
        memberRequestBase.sdkVersion = AppInfo.getInstance().getSdkVersion();
        memberRequestBase.ttid = DataProviderFactory.getDataProvider().getTTID();
        memberRequestBase.utdid = AppInfo.getInstance().getUtdid();
        memberRequestBase.deviceId = DataProviderFactory.getDataProvider().getDeviceId();
        memberRequestBase.locale = ResourceUtil.getLocaleStr();
        return ((RpcService) ServiceFactory.getService(RpcService.class)).post(rpcRequest, AppLaunchInfoResponseData.class);
    }

    public static void addEaExt(Map<String, String> map) {
        if (map == null || DataProviderFactory.getDataProvider().getSite() != 21) {
            return;
        }
        if (TextUtils.isEmpty(DataProviderFactory.getDataProvider().getEaDeviceId())) {
            String eaDeviceId = FileUtil.getEaDeviceId();
            if (TextUtils.isEmpty(eaDeviceId)) {
                return;
            }
            map.put("oaDeviceId", eaDeviceId);
            return;
        }
        map.put("oaDeviceId", DataProviderFactory.getDataProvider().getEaDeviceId());
    }

    public void getAppLaunchInfo(LoginParam loginParam, RpcRequestCallback rpcRequestCallback) {
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.API_NAME = ApiConstants.ApiName.API_SNS_INIT;
        rpcRequest.VERSION = "1.0";
        rpcRequest.connectionTimeoutMilliSecond = 2000;
        rpcRequest.socketTimeoutMilliSecond = 2000;
        MemberRequestBase memberRequestBase = new MemberRequestBase();
        memberRequestBase.appName = DataProviderFactory.getDataProvider().getAppkey();
        memberRequestBase.sdkVersion = AppInfo.getInstance().getSdkVersion();
        memberRequestBase.ttid = DataProviderFactory.getDataProvider().getTTID();
        memberRequestBase.utdid = AppInfo.getInstance().getUtdid();
        memberRequestBase.deviceId = DataProviderFactory.getDataProvider().getDeviceId();
        buildExt(memberRequestBase);
        memberRequestBase.locale = ResourceUtil.getLocaleStr();
        rpcRequest.addParam("loginInfo", JSON.toJSONString(memberRequestBase));
        rpcRequest.addParam("riskControlInfo", JSON.toJSONString(SecurityGuardManagerWraper.buildWSecurityData()));
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequest, AppLaunchInfoResponseData.class, rpcRequestCallback);
    }

    public static void buildBaseRequest(LoginBaseParam loginBaseParam, LoginRequestBase loginRequestBase) {
        Map<String, String> authInfoMap;
        loginRequestBase.appName = DataProviderFactory.getDataProvider().getAppkey();
        loginRequestBase.sdkVersion = AppInfo.getInstance().getSdkVersion();
        loginRequestBase.ttid = DataProviderFactory.getDataProvider().getTTID();
        loginRequestBase.utdid = AppInfo.getInstance().getUtdid();
        loginRequestBase.deviceId = DataProviderFactory.getDataProvider().getDeviceId();
        if (ServiceFactory.getService(FingerprintService.class) != null) {
            if (((FingerprintService) ServiceFactory.getService(FingerprintService.class)).isFingerprintSetable()) {
                loginRequestBase.supportBiometricType = "fingerprint";
            }
            if (((FingerprintService) ServiceFactory.getService(FingerprintService.class)).isFingerprintAvailable()) {
                loginRequestBase.biometricState = "available";
            }
        }
        NumberAuthService numberAuthService = (NumberAuthService) ServiceFactory.getService(NumberAuthService.class);
        if (numberAuthService != null && (authInfoMap = numberAuthService.getAuthInfoMap()) != null) {
            loginRequestBase.maskMobile = authInfoMap.get("number");
        }
        buildExt(loginRequestBase);
    }

    public static void addExt(LoginRequestBase loginRequestBase) {
        if (loginRequestBase == null) {
            return;
        }
        if (loginRequestBase.ext == null) {
            loginRequestBase.ext = new HashMap();
        }
        if (TextUtils.isEmpty(LoginContext.mFrom)) {
            return;
        }
        loginRequestBase.ext.put("aFrom", LoginContext.mFrom);
    }

    public static void addFrom(Properties properties) {
        if (!TextUtils.isEmpty(LoginStatus.mFrom)) {
            properties.setProperty("aFrom", LoginStatus.mFrom);
        } else {
            if (TextUtils.isEmpty(ApiReferer.getApiRefer())) {
                return;
            }
            properties.setProperty("aFrom", ApiReferer.getApiRefer());
        }
    }

    public void snslogin(LoginBaseParam loginBaseParam, RpcRequestCallback rpcRequestCallback) {
        RpcRequest rpcRequest = new RpcRequest();
        if (DataProviderFactory.getDataProvider().getSite() == 4) {
            rpcRequest.API_NAME = ApiConstants.ApiName.OCEAN_SNS_LOGIN;
            rpcRequest.VERSION = "1.0";
        } else {
            rpcRequest.API_NAME = ApiConstants.ApiName.SNS_LOGIN;
            rpcRequest.VERSION = "1.0";
        }
        SnsLoginRequest snsLoginRequest = new SnsLoginRequest();
        snsLoginRequest.site = DataProviderFactory.getDataProvider().getSite();
        rpcRequest.requestSite = DataProviderFactory.getDataProvider().getSite();
        snsLoginRequest.snsType = loginBaseParam.snsType;
        snsLoginRequest.token = loginBaseParam.snsTrustLoginToken;
        getInstance();
        buildBaseRequest(null, snsLoginRequest);
        snsLoginRequest.locale = ResourceUtil.getLocaleStr();
        if (DataProviderFactory.getDataProvider().getExternalData() != null) {
            if (snsLoginRequest.ext == null) {
                snsLoginRequest.ext = new HashMap();
            }
            snsLoginRequest.ext.putAll(DataProviderFactory.getDataProvider().getExternalData());
        }
        rpcRequest.addParam(ApiConstants.ApiField.SNS_LOGIN_INFO, JSON.toJSONString(snsLoginRequest));
        rpcRequest.addParam("riskControlInfo", JSON.toJSONString(SecurityGuardManagerWraper.buildWSecurityData()));
        HashMap map = new HashMap();
        map.put(ApiConstants.ApiField.OCEAN_APPKEY, DataProviderFactory.getDataProvider().getOceanAppkey());
        Map<String, String> map2 = loginBaseParam.ext;
        if (map2 != null) {
            map.putAll(map2);
        }
        rpcRequest.addParam("ext", JSON.toJSONString(map));
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequest, DefaultLoginResponseData.class, rpcRequestCallback);
    }
}
