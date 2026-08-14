package com.ali.user.mobile.data;

import android.os.Build;
import android.text.TextUtils;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.app.init.Debuggable;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.info.AppInfo;
import com.ali.user.mobile.log.AppMonitorAdapter;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.AccountType;
import com.ali.user.mobile.login.service.impl.UserLoginServiceImpl;
import com.ali.user.mobile.model.DeviceTokenSignParam;
import com.ali.user.mobile.model.LoginBaseParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.register.model.MtopRegisterInitcontextResponseData;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.mobile.rpc.RpcRequest;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.filter.IAfterFilter;
import com.ali.user.mobile.rpc.login.model.DefaultLoginResponseData;
import com.ali.user.mobile.rpc.login.model.LoginRequestBase;
import com.ali.user.mobile.rpc.login.model.PasswordLoginRequest;
import com.ali.user.mobile.rpc.login.model.SMSLoginRequest;
import com.ali.user.mobile.security.AlibabaSecurityTokenService;
import com.ali.user.mobile.security.SecurityGuardManagerWraper;
import com.ali.user.mobile.service.RpcService;
import com.ali.user.mobile.service.ServiceFactory;
import com.ali.user.mobile.utils.ResourceUtil;
import com.ali.user.mobile.utils.UTConstans;
import com.alibaba.fastjson.JSON;
import com.taobao.login4android.config.LoginSwitch;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class LoginComponent {
    private static LoginComponent mRegisterComponent;
    private final String TAG = "login.RegisterComponent";

    private LoginComponent() {
    }

    public static LoginComponent getInstance() {
        if (mRegisterComponent == null) {
            synchronized (LoginComponent.class) {
                try {
                    if (mRegisterComponent == null) {
                        mRegisterComponent = new LoginComponent();
                    }
                } finally {
                }
            }
        }
        return mRegisterComponent;
    }

    public void sendSmsByLogin(final LoginBaseParam loginBaseParam, RpcRequestCallback rpcRequestCallback) {
        RpcRequest rpcRequestBuildSendSmsByLoginRequest = buildSendSmsByLoginRequest(loginBaseParam);
        rpcRequestBuildSendSmsByLoginRequest.addAfter(new IAfterFilter() { // from class: com.ali.user.mobile.data.LoginComponent.1
            @Override // com.ali.user.mobile.rpc.filter.IAfterFilter
            public String doAfter(RpcResponse rpcResponse) {
                LoginComponent.this.sendSMSUT(loginBaseParam, rpcResponse, false);
                return "STOP";
            }
        });
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequestBuildSendSmsByLoginRequest, DefaultLoginResponseData.class, String.valueOf(loginBaseParam.hid), rpcRequestCallback);
    }

    public void sendSmsByLoginWithNick(final LoginBaseParam loginBaseParam, RpcRequestCallback rpcRequestCallback) {
        RpcRequest rpcRequestBuildSendSmsByLoginRequest = buildSendSmsByLoginRequest(loginBaseParam, true);
        rpcRequestBuildSendSmsByLoginRequest.addAfter(new IAfterFilter() { // from class: com.ali.user.mobile.data.LoginComponent.2
            @Override // com.ali.user.mobile.rpc.filter.IAfterFilter
            public String doAfter(RpcResponse rpcResponse) {
                LoginComponent.this.sendSMSUT(loginBaseParam, rpcResponse, true);
                return "STOP";
            }
        });
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequestBuildSendSmsByLoginRequest, DefaultLoginResponseData.class, String.valueOf(loginBaseParam.hid), rpcRequestCallback);
    }

    public RpcRequest buildSendSmsByLoginRequest(LoginBaseParam loginBaseParam) {
        return buildSendSmsByLoginRequest(loginBaseParam, false);
    }

    public RpcRequest buildSendSmsByLoginRequest(LoginBaseParam loginBaseParam, boolean z) {
        if (loginBaseParam != null) {
            Properties properties = new Properties();
            properties.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
            properties.setProperty("monitor", "T");
            UserTrackAdapter.sendUT(loginBaseParam.utPageName, UTConstans.CustomEvent.UT_SMS_SEND, "", z ? LoginType.LocalLoginType.NICK_SMS_LOGIN : LoginType.LocalLoginType.SMS_LOGIN, properties);
        }
        RpcRequest rpcRequest = new RpcRequest();
        if (z) {
            rpcRequest.API_NAME = ApiConstants.ApiName.API_LOGIN_SEND_SMS_NICK;
            rpcRequest.VERSION = "1.0";
        } else {
            rpcRequest.API_NAME = ApiConstants.ApiName.API_LOGIN_SEND_SMS;
            rpcRequest.VERSION = "1.0";
        }
        SMSLoginRequest sMSLoginRequest = new SMSLoginRequest();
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
        sMSLoginRequest.resendAlert = loginBaseParam.resendAlert;
        if (loginBaseParam.sendAudio) {
            map.put("sendAudio", "true");
        }
        String str = loginBaseParam.h5QueryString;
        if (str != null) {
            map.put(ApiConstants.ApiField.H5_QUERY_STRING, str);
        }
        sMSLoginRequest.loginType = (DataProviderFactory.getDataProvider().isYoukuApps() ? AccountType.YOUKU_ACCOUNT : AccountType.TAOBAO_ACCOUNT).getType();
        rpcRequest.addParam("ext", JSON.toJSONString(map));
        int i = loginBaseParam.site;
        rpcRequest.requestSite = i;
        sMSLoginRequest.site = i;
        sMSLoginRequest.locale = ResourceUtil.getLocaleStr();
        if (z) {
            sMSLoginRequest.nick = loginBaseParam.loginId;
        } else {
            sMSLoginRequest.loginId = loginBaseParam.loginId;
        }
        sMSLoginRequest.countryCode = loginBaseParam.countryCode;
        sMSLoginRequest.phoneCode = loginBaseParam.phoneCode;
        sMSLoginRequest.smsSid = loginBaseParam.smsSid;
        if (LoginSwitch.isInABTestRegion(LoginSwitch.SMSCODE_LENGTH, -1) || DataProviderFactory.getDataProvider().getSmsLength() == 4) {
            sMSLoginRequest.codeLength = "4";
        } else {
            sMSLoginRequest.codeLength = "6";
        }
        UserLoginServiceImpl.getInstance();
        UserLoginServiceImpl.buildBaseRequest(loginBaseParam, sMSLoginRequest);
        sMSLoginRequest.f4300t = System.currentTimeMillis();
        if (!TextUtils.isEmpty(loginBaseParam.deviceTokenKey)) {
            sMSLoginRequest.deviceTokenKey = loginBaseParam.deviceTokenKey;
            DeviceTokenSignParam deviceTokenSignParam = new DeviceTokenSignParam();
            deviceTokenSignParam.addAppKey(DataProviderFactory.getDataProvider().getAppkey());
            deviceTokenSignParam.addAppVersion(AppInfo.getInstance().getAndroidAppVersion());
            deviceTokenSignParam.addHavanaId(String.valueOf(loginBaseParam.hid));
            deviceTokenSignParam.addTimestamp(String.valueOf(sMSLoginRequest.f4300t));
            deviceTokenSignParam.addSDKVersion(sMSLoginRequest.sdkVersion);
            sMSLoginRequest.deviceTokenSign = AlibabaSecurityTokenService.sign(sMSLoginRequest.deviceTokenKey, deviceTokenSignParam.build());
            if (Debuggable.isDebug()) {
                TLogAdapter.m1843d("login.RegisterComponent", "mtop key=" + sMSLoginRequest.deviceTokenKey);
                TLogAdapter.m1843d("login.RegisterComponent", "mtop sign=" + sMSLoginRequest.deviceTokenSign);
            }
            ((PasswordLoginRequest) sMSLoginRequest).hid = loginBaseParam.hid + "";
        }
        rpcRequest.addParam("loginInfo", JSON.toJSONString(sMSLoginRequest));
        rpcRequest.addParam("riskControlInfo", JSON.toJSONString(SecurityGuardManagerWraper.buildWSecurityData()));
        return rpcRequest;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void sendSMSUT(LoginBaseParam loginBaseParam, RpcResponse rpcResponse, boolean z) {
        String str;
        String str2;
        if (loginBaseParam != null) {
            try {
                if (!TextUtils.isEmpty(loginBaseParam.utPageName)) {
                    str = loginBaseParam.utPageName;
                } else if (loginBaseParam != null && loginBaseParam.isFromAccount) {
                    str = UTConstant.PageName.UT_PAGE_SMS_LOGIN2;
                } else {
                    str = UTConstant.PageName.UT_PAGE_SMS_LOGIN1;
                }
            } catch (Exception unused) {
                sendSMSFailUT(loginBaseParam, rpcResponse, z);
                return;
            }
        }
        if (rpcResponse != null && (str2 = rpcResponse.actionType) != null) {
            if ("SUCCESS".equals(str2)) {
                Properties properties = new Properties();
                if (loginBaseParam != null) {
                    properties.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
                }
                properties.setProperty("continueLogin", UTConstant.Args.UT_SUCCESS_F);
                properties.setProperty("monitor", "T");
                UserTrackAdapter.sendUT(str, UTConstans.CustomEvent.UT_SMS_SEND_SUCCESS, "", z ? LoginType.LocalLoginType.NICK_SMS_LOGIN : LoginType.LocalLoginType.SMS_LOGIN, properties);
                return;
            }
            sendSMSFailUT(loginBaseParam, rpcResponse, z);
            return;
        }
        sendSMSFailUT(loginBaseParam, rpcResponse, z);
    }

    private void sendSMSFailUT(LoginBaseParam loginBaseParam, RpcResponse rpcResponse, boolean z) {
        String strValueOf;
        String str;
        if (rpcResponse == null) {
            strValueOf = UTConstant.CustomEvent.UT_NETWORK_FAIL;
        } else {
            strValueOf = String.valueOf(rpcResponse.code);
        }
        if (loginBaseParam != null && !TextUtils.isEmpty(loginBaseParam.utPageName)) {
            str = loginBaseParam.utPageName;
        } else if (loginBaseParam != null && loginBaseParam.isFromAccount) {
            str = UTConstant.PageName.UT_PAGE_SMS_LOGIN2;
        } else {
            str = UTConstant.PageName.UT_PAGE_SMS_LOGIN1;
        }
        Properties properties = new Properties();
        if (loginBaseParam != null) {
            properties.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
        }
        properties.setProperty("continueLogin", UTConstant.Args.UT_SUCCESS_F);
        UserTrackAdapter.sendUT(str, UTConstans.CustomEvent.UT_SMS_SEND_FAIL, strValueOf, z ? LoginType.LocalLoginType.NICK_SMS_LOGIN : LoginType.LocalLoginType.SMS_LOGIN, properties);
        AppMonitorAdapter.commitFail("Page_Member_Login", "loginMonitorPoint", strValueOf, "action=result;biz=smssend;page=" + str);
    }

    public RpcRequest buildSmsLoginRequest(LoginBaseParam loginBaseParam) {
        return buildSmsLoginRequest(loginBaseParam, false);
    }

    public RpcRequest buildSmsLoginRequest(LoginBaseParam loginBaseParam, boolean z) {
        if (loginBaseParam != null) {
            Properties properties = new Properties();
            properties.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
            properties.setProperty("monitor", "T");
            properties.setProperty("site", loginBaseParam.site + "");
            properties.setProperty("loginId", loginBaseParam.loginId + "");
            UserTrackAdapter.sendUT(loginBaseParam.utPageName, UTConstant.CustomEvent.UT_LOGIN_RPC, properties);
        }
        RpcRequest rpcRequest = new RpcRequest();
        if (z) {
            rpcRequest.API_NAME = ApiConstants.ApiName.API_SMS_LOGIN_NICK;
            rpcRequest.VERSION = "1.0";
        } else {
            rpcRequest.API_NAME = ApiConstants.ApiName.API_SMS_LOGIN;
            rpcRequest.VERSION = "1.0";
        }
        SMSLoginRequest sMSLoginRequest = new SMSLoginRequest();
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
        if (loginBaseParam.sendAudio) {
            map.put("checkAudio", "true");
        }
        if (!TextUtils.isEmpty(loginBaseParam.snsTrustLoginToken)) {
            map.put(ApiConstants.ApiField.SNS_TRUST_LOGIN_TOKEN, loginBaseParam.snsTrustLoginToken);
        }
        sMSLoginRequest.loginType = (DataProviderFactory.getDataProvider().isYoukuApps() ? AccountType.YOUKU_ACCOUNT : AccountType.TAOBAO_ACCOUNT).getType();
        rpcRequest.addParam("ext", JSON.toJSONString(map));
        int i = loginBaseParam.site;
        rpcRequest.requestSite = i;
        sMSLoginRequest.site = i;
        sMSLoginRequest.locale = ResourceUtil.getLocaleStr();
        if (z) {
            sMSLoginRequest.nick = loginBaseParam.loginId;
        } else {
            sMSLoginRequest.loginId = loginBaseParam.loginId;
        }
        sMSLoginRequest.countryCode = loginBaseParam.countryCode;
        sMSLoginRequest.phoneCode = loginBaseParam.phoneCode;
        sMSLoginRequest.smsCode = loginBaseParam.smsCode;
        sMSLoginRequest.smsSid = loginBaseParam.smsSid;
        UserLoginServiceImpl.getInstance();
        UserLoginServiceImpl.buildBaseRequest(loginBaseParam, sMSLoginRequest);
        sMSLoginRequest.f4300t = System.currentTimeMillis();
        if (!TextUtils.isEmpty(loginBaseParam.deviceTokenKey)) {
            sMSLoginRequest.deviceTokenKey = loginBaseParam.deviceTokenKey;
            DeviceTokenSignParam deviceTokenSignParam = new DeviceTokenSignParam();
            deviceTokenSignParam.addAppKey(DataProviderFactory.getDataProvider().getAppkey());
            deviceTokenSignParam.addAppVersion(AppInfo.getInstance().getAndroidAppVersion());
            deviceTokenSignParam.addHavanaId(String.valueOf(loginBaseParam.hid));
            deviceTokenSignParam.addTimestamp(String.valueOf(sMSLoginRequest.f4300t));
            deviceTokenSignParam.addSDKVersion(sMSLoginRequest.sdkVersion);
            sMSLoginRequest.deviceTokenSign = AlibabaSecurityTokenService.sign(sMSLoginRequest.deviceTokenKey, deviceTokenSignParam.build());
            ((PasswordLoginRequest) sMSLoginRequest).hid = loginBaseParam.hid + "";
        }
        rpcRequest.addParam("loginInfo", JSON.toJSONString(sMSLoginRequest));
        rpcRequest.addParam("riskControlInfo", JSON.toJSONString(UserLoginServiceImpl.getScanFaceWSecurityData()));
        return rpcRequest;
    }

    public void smsLogin(final LoginBaseParam loginBaseParam, RpcRequestCallback rpcRequestCallback) {
        RpcRequest rpcRequestBuildSmsLoginRequest = buildSmsLoginRequest(loginBaseParam);
        rpcRequestBuildSmsLoginRequest.addAfter(new IAfterFilter() { // from class: com.ali.user.mobile.data.LoginComponent.3
            @Override // com.ali.user.mobile.rpc.filter.IAfterFilter
            public String doAfter(RpcResponse rpcResponse) {
                LoginComponent.this.smsLoginUT(loginBaseParam, rpcResponse, false);
                return "STOP";
            }
        });
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequestBuildSmsLoginRequest, DefaultLoginResponseData.class, String.valueOf(loginBaseParam.hid), rpcRequestCallback);
    }

    public void smsLoginWithNick(final LoginBaseParam loginBaseParam, RpcRequestCallback rpcRequestCallback) {
        RpcRequest rpcRequestBuildSmsLoginRequest = buildSmsLoginRequest(loginBaseParam, true);
        rpcRequestBuildSmsLoginRequest.addAfter(new IAfterFilter() { // from class: com.ali.user.mobile.data.LoginComponent.4
            @Override // com.ali.user.mobile.rpc.filter.IAfterFilter
            public String doAfter(RpcResponse rpcResponse) {
                LoginComponent.this.smsLoginUT(loginBaseParam, rpcResponse, true);
                return "STOP";
            }
        });
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequestBuildSmsLoginRequest, DefaultLoginResponseData.class, String.valueOf(loginBaseParam.hid), rpcRequestCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void smsLoginUT(LoginBaseParam loginBaseParam, RpcResponse rpcResponse, boolean z) {
        String str;
        String str2;
        if (loginBaseParam != null) {
            try {
                if (!TextUtils.isEmpty(loginBaseParam.utPageName)) {
                    str = loginBaseParam.utPageName;
                } else if (loginBaseParam != null && loginBaseParam.isFromAccount) {
                    str = UTConstant.PageName.UT_PAGE_SMS_LOGIN2;
                } else {
                    str = UTConstant.PageName.UT_PAGE_SMS_LOGIN1;
                }
            } catch (Exception e) {
                e.printStackTrace();
                smsLoginFailureUT(loginBaseParam, rpcResponse, z);
                return;
            }
        }
        String str3 = LoginType.LocalLoginType.SMS_LOGIN;
        if (z) {
            str3 = LoginType.LocalLoginType.NICK_SMS_LOGIN;
        }
        if (rpcResponse != null && (str2 = rpcResponse.actionType) != null) {
            if ("SUCCESS".equals(str2)) {
                Properties properties = new Properties();
                properties.setProperty(UTConstant.Args.UT_PROPERTY_SUCCESS, "T");
                properties.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
                properties.setProperty("continueLogin", UTConstant.Args.UT_SUCCESS_F);
                if (!TextUtils.isEmpty(loginBaseParam.source)) {
                    if (TextUtils.equals("Page_Login5-Reg", loginBaseParam.source)) {
                        properties.setProperty("source", "Page_Login5-RegistSuc");
                    } else if (TextUtils.equals("Page_Login5-Login", loginBaseParam.source)) {
                        properties.setProperty("source", "Page_Login5-LoginSuc");
                    }
                }
                properties.setProperty("loginId", loginBaseParam.loginId + "");
                properties.setProperty("site", loginBaseParam.site + "");
                UserLoginServiceImpl.addFrom(properties);
                UserTrackAdapter.sendUT(str, UTConstant.CustomEvent.UT_LOGIN_SUCCESS, null, str3, properties);
                Properties properties2 = new Properties();
                properties2.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
                properties2.setProperty("monitor", "T");
                properties2.setProperty("site", DataProviderFactory.getDataProvider().getSite() + "");
                properties2.setProperty("loginId", loginBaseParam.loginId + "");
                UserTrackAdapter.sendUT(str, UTConstant.CustomEvent.UT_SINGLE_LOGIN_SUCCESS, "", str3, properties2);
                return;
            }
            if ("H5".equals(rpcResponse.actionType)) {
                Properties properties3 = new Properties();
                properties3.setProperty(UTConstant.Args.UT_PROPERTY_SUCCESS, UTConstant.Args.UT_SUCCESS_F);
                properties3.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
                properties3.setProperty("continueLogin", UTConstant.Args.UT_SUCCESS_F);
                properties3.setProperty("loginId", loginBaseParam.loginId + "");
                properties3.setProperty("site", loginBaseParam.site + "");
                UserTrackAdapter.sendUT(str, UTConstant.CustomEvent.UT_LOGIN_FAIL, String.valueOf(rpcResponse.code), str3, properties3);
                return;
            }
            if (ApiConstants.ResultActionType.REGISTER.equals(rpcResponse.actionType)) {
                Properties properties4 = new Properties();
                properties4.setProperty(UTConstant.Args.UT_PROPERTY_SUCCESS, UTConstant.Args.UT_SUCCESS_F);
                properties4.setProperty("type", UTConstant.Args.UT_SMS_TO_LOGIN);
                properties4.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
                properties4.setProperty("continueLogin", UTConstant.Args.UT_SUCCESS_F);
                properties4.setProperty("loginId", loginBaseParam.loginId + "");
                properties4.setProperty("site", loginBaseParam.site + "");
                UserTrackAdapter.sendUT(str, UTConstant.CustomEvent.UT_LOGIN_FAIL, String.valueOf(rpcResponse.code), str3, properties4);
                return;
            }
            if (ApiConstants.ResultActionType.UCC_H5.equals(rpcResponse.actionType)) {
                return;
            }
            smsLoginFailureUT(loginBaseParam, rpcResponse, z);
            return;
        }
        smsLoginFailureUT(loginBaseParam, rpcResponse, z);
    }

    private void smsLoginFailureUT(LoginBaseParam loginBaseParam, RpcResponse rpcResponse, boolean z) {
        String str;
        try {
            Properties properties = new Properties();
            properties.setProperty(UTConstant.Args.UT_PROPERTY_SUCCESS, UTConstant.Args.UT_SUCCESS_F);
            properties.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
            properties.setProperty("continueLogin", UTConstant.Args.UT_SUCCESS_F);
            String strValueOf = UTConstant.CustomEvent.UT_NETWORK_FAIL;
            if (rpcResponse != null) {
                strValueOf = String.valueOf(rpcResponse.code);
            }
            if (!TextUtils.isEmpty(loginBaseParam.utPageName)) {
                str = loginBaseParam.utPageName;
            } else if (loginBaseParam.isFromAccount) {
                str = UTConstant.PageName.UT_PAGE_SMS_LOGIN2;
            } else {
                str = UTConstant.PageName.UT_PAGE_SMS_LOGIN1;
            }
            String str2 = LoginType.LocalLoginType.SMS_LOGIN;
            if (z) {
                str2 = LoginType.LocalLoginType.NICK_SMS_LOGIN;
            }
            properties.setProperty("loginId", loginBaseParam.loginId + "");
            properties.setProperty("site", loginBaseParam.site + "");
            UserTrackAdapter.sendUT(str, UTConstant.CustomEvent.UT_LOGIN_FAIL, strValueOf, str2, properties);
            Properties properties2 = new Properties();
            properties2.setProperty("sdkTraceId", loginBaseParam.sdkTraceId + "");
            properties2.setProperty("monitor", "T");
            properties2.setProperty("loginId", loginBaseParam.loginId + "");
            properties2.setProperty("site", loginBaseParam.site + "");
            UserTrackAdapter.sendUT(str, UTConstant.CustomEvent.UT_SINGLE_LOGIN_FAILURE, strValueOf, str2, properties2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public RpcResponse getCountryList() {
        return getCountryList(ResourceUtil.getLocaleStr());
    }

    public RpcResponse getCountryList(String str) {
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.API_NAME = ApiConstants.ApiName.API_LOGIN_COUNTRY;
        rpcRequest.VERSION = "1.0";
        LoginRequestBase loginRequestBase = new LoginRequestBase();
        HashMap map = new HashMap();
        map.put("apiVersion", "2.0");
        try {
            map.put("deviceName", Build.MODEL);
        } catch (Exception e) {
            e.printStackTrace();
        }
        rpcRequest.addParam("ext", JSON.toJSONString(map));
        loginRequestBase.locale = str;
        loginRequestBase.appName = DataProviderFactory.getDataProvider().getAppkey();
        loginRequestBase.deviceId = DataProviderFactory.getDataProvider().getDeviceId();
        loginRequestBase.site = DataProviderFactory.getDataProvider().getSite();
        loginRequestBase.sdkVersion = AppInfo.getInstance().getSdkVersion();
        loginRequestBase.ttid = DataProviderFactory.getDataProvider().getTTID();
        loginRequestBase.utdid = AppInfo.getInstance().getUtdid();
        rpcRequest.addParam(ApiConstants.ApiField.INFO, JSON.toJSONString(loginRequestBase));
        rpcRequest.addParam("riskControlInfo", JSON.toJSONString(SecurityGuardManagerWraper.buildWSecurityData()));
        return ((RpcService) ServiceFactory.getService(RpcService.class)).post(rpcRequest, MtopRegisterInitcontextResponseData.class);
    }
}
