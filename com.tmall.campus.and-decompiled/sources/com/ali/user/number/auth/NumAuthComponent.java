package com.ali.user.number.auth;

import android.content.Context;
import android.text.TextUtils;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.callback.CommonDataCallback;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.model.NumAuthCallback;
import com.ali.user.mobile.model.NumAuthTokenCallback;
import com.ali.user.mobile.service.NumberAuthService;
import com.alibaba.fastjson.JSON;
import com.mobile.auth.gatewayauth.OnLoginPhoneListener;
import com.mobile.auth.gatewayauth.PhoneNumberAuthHelper;
import com.mobile.auth.gatewayauth.PnsLoggerHandler;
import com.mobile.auth.gatewayauth.TokenResultListener;
import com.mobile.auth.gatewayauth.model.LoginPhoneInfo;
import com.mobile.auth.gatewayauth.model.TokenRet;
import com.taobao.login4android.config.LoginSwitch;
import com.taobao.login4android.qrcode.result.Result;
import com.taobao.login4android.session.SessionManager;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class NumAuthComponent implements NumberAuthService {
    public static String LOGIN_TOKEN_TIMEOUT = "loginTokenTimout";
    public static String PREFETCH_TIMEOUT = "preFetchTimout";
    private PhoneNumberAuthHelper mAuthHelper;
    private boolean isInited = false;
    private boolean support4G = false;
    public boolean hasPreFecthMaskPhone = false;
    private Map<String, String> authInfoMap = new HashMap();

    @Override // com.ali.user.mobile.service.NumberAuthService
    public Map<String, String> getAuthInfoMap() {
        return this.authInfoMap;
    }

    @Override // com.ali.user.mobile.service.NumberAuthService
    public boolean isInited() {
        return this.isInited;
    }

    @Override // com.ali.user.mobile.service.NumberAuthService
    public boolean hasPreFecthMaskPhone() {
        return this.hasPreFecthMaskPhone;
    }

    @Override // com.ali.user.mobile.service.NumberAuthService
    public void init(Context context, NumAuthCallback numAuthCallback) {
        try {
            initCheck(numAuthCallback);
        } catch (Throwable th) {
            th.printStackTrace();
            if (numAuthCallback != null) {
                numAuthCallback.onInit(false);
            }
        }
    }

    @Override // com.ali.user.mobile.service.NumberAuthService
    public void getToken(final NumAuthTokenCallback numAuthTokenCallback) {
        initCheck(null);
        if (this.mAuthHelper != null) {
            this.mAuthHelper.getVerifyToken(LoginSwitch.getSwitch(LOGIN_TOKEN_TIMEOUT, 5000), new TokenResultListener() { // from class: com.ali.user.number.auth.NumAuthComponent.1
                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                public void onTokenSuccess(String str) {
                    NumAuthTokenCallback numAuthTokenCallback2;
                    if (TextUtils.isEmpty(str)) {
                        NumAuthComponent.this.onFail(numAuthTokenCallback, -101, NumAuthCallback.RPC_PARSE_ERROR_MSG);
                        return;
                    }
                    try {
                        TokenRet tokenRet = (TokenRet) JSON.parseObject(str, TokenRet.class);
                        if (tokenRet == null || (numAuthTokenCallback2 = numAuthTokenCallback) == null) {
                            return;
                        }
                        numAuthTokenCallback2.onGetAuthTokenSuccess(tokenRet.getToken());
                    } catch (Throwable unused) {
                        NumAuthComponent.this.onFail(numAuthTokenCallback, Result.ERROR_PARAM_INVALID, str);
                    }
                }

                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                public void onTokenFailed(String str) {
                    int i;
                    try {
                        TokenRet tokenRet = (TokenRet) JSON.parseObject(str, TokenRet.class);
                        try {
                            i = Integer.parseInt(tokenRet.getCode());
                        } catch (Throwable th) {
                            th.printStackTrace();
                            i = -104;
                        }
                        NumAuthComponent.this.onFail(numAuthTokenCallback, i, tokenRet.getMsg());
                    } catch (Throwable unused) {
                        NumAuthComponent.this.onFail(numAuthTokenCallback, Result.ERROR_PARAM_INVALID, str);
                    }
                }
            });
        } else {
            onFail(numAuthTokenCallback, -103, NumAuthCallback.INIT_ERROR_MSG);
        }
    }

    @Override // com.ali.user.mobile.service.NumberAuthService
    public void preFecth() {
        preFecth("init");
    }

    @Override // com.ali.user.mobile.service.NumberAuthService
    public void preFecth(final String str) {
        try {
            initCheck(null);
            PhoneNumberAuthHelper phoneNumberAuthHelper = this.mAuthHelper;
            if (phoneNumberAuthHelper != null && phoneNumberAuthHelper.getReporter() != null) {
                this.mAuthHelper.getReporter().setLogExtension(str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            final Properties properties = new Properties();
            properties.setProperty("monitor", "T");
            if (this.mAuthHelper != null) {
                UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "get_onekey_login_number_commit", "", str, properties);
                this.mAuthHelper.getLoginMaskPhone(LoginSwitch.getSwitch(PREFETCH_TIMEOUT, 5000), new OnLoginPhoneListener() { // from class: com.ali.user.number.auth.NumAuthComponent.2
                    @Override // com.mobile.auth.gatewayauth.OnLoginPhoneListener
                    public void onGetLoginPhone(LoginPhoneInfo loginPhoneInfo) {
                        NumAuthComponent.this.authInfoMap.put("number", loginPhoneInfo.getPhoneNumber());
                        NumAuthComponent.this.authInfoMap.put("protocolName", loginPhoneInfo.getProtocolName());
                        NumAuthComponent.this.authInfoMap.put("protocolURL", loginPhoneInfo.getProtocolUrl());
                        if (!TextUtils.isEmpty(str)) {
                            NumAuthComponent.this.authInfoMap.put("scene", str);
                        }
                        NumAuthComponent.this.hasPreFecthMaskPhone = true;
                        Properties properties2 = new Properties();
                        properties2.setProperty("scene", str + "");
                        try {
                            properties2.setProperty("newUser", TextUtils.isEmpty(SessionManager.getInstance(DataProviderFactory.getApplicationContext()).getOldUserId()) ? "true" : "false");
                        } catch (Throwable unused) {
                        }
                        properties2.setProperty("monitor", "NONE");
                        UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "get_login_number_success", properties2);
                        UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "get_onekey_login_number_success", "", str, properties);
                    }

                    @Override // com.mobile.auth.gatewayauth.OnLoginPhoneListener
                    public void onGetFailed(String str2) {
                        TokenRet tokenRet;
                        try {
                            tokenRet = (TokenRet) JSON.parseObject(str2, TokenRet.class);
                        } catch (Throwable unused) {
                            tokenRet = null;
                        }
                        Properties properties2 = new Properties();
                        if (tokenRet != null) {
                            properties2.setProperty("code", tokenRet.getCode() + "");
                            properties2.setProperty("cause", tokenRet.getMsg() + "");
                        } else {
                            properties2.setProperty("code", "-104");
                            properties2.setProperty("cause", str2 + "");
                        }
                        properties2.setProperty("scene", str + "");
                        try {
                            properties2.setProperty("newUser", TextUtils.isEmpty(SessionManager.getInstance(DataProviderFactory.getApplicationContext()).getOldUserId()) ? "true" : "false");
                        } catch (Throwable unused2) {
                        }
                        UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "get_login_number_fail", properties2);
                        UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "get_onekey_login_number_failure", tokenRet == null ? "-100" : tokenRet.getCode(), str, properties);
                    }
                });
                return;
            }
            Properties properties2 = new Properties();
            properties2.setProperty("code", "-103");
            properties2.setProperty("cause", NumAuthCallback.INIT_ERROR_MSG);
            properties2.setProperty("scene", str + "");
            try {
                properties2.setProperty("newUser", TextUtils.isEmpty(SessionManager.getInstance(DataProviderFactory.getApplicationContext()).getOldUserId()) ? "true" : "false");
            } catch (Throwable unused) {
            }
            UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "get_login_number_fail", properties2);
            UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "get_onekey_login_number_failure", "-103", str, properties);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFail(NumAuthTokenCallback numAuthTokenCallback, int i, String str) {
        if (numAuthTokenCallback != null) {
            numAuthTokenCallback.onGetAuthTokenFail(i, str);
        }
    }

    @Override // com.ali.user.mobile.service.NumberAuthService
    public void getLoginMaskPhone(int i, CommonDataCallback commonDataCallback) {
        getLoginMaskPhone(i, "openLoginView", commonDataCallback);
    }

    @Override // com.ali.user.mobile.service.NumberAuthService
    public void getLoginMaskPhone(final int i, final String str, final CommonDataCallback commonDataCallback) {
        try {
            initCheck(null);
            PhoneNumberAuthHelper phoneNumberAuthHelper = this.mAuthHelper;
            if (phoneNumberAuthHelper != null && phoneNumberAuthHelper.getReporter() != null) {
                this.mAuthHelper.getReporter().setLogExtension(str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (this.mAuthHelper != null) {
            final Properties properties = new Properties();
            properties.setProperty("monitor", "T");
            UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "get_onekey_login_number_commit", String.valueOf(i), str, properties);
            this.mAuthHelper.getLoginMaskPhone(i, new OnLoginPhoneListener() { // from class: com.ali.user.number.auth.NumAuthComponent.3
                @Override // com.mobile.auth.gatewayauth.OnLoginPhoneListener
                public void onGetLoginPhone(LoginPhoneInfo loginPhoneInfo) {
                    HashMap map = new HashMap();
                    map.put("number", loginPhoneInfo.getPhoneNumber());
                    map.put("protocolName", loginPhoneInfo.getProtocolName());
                    map.put("protocolURL", loginPhoneInfo.getProtocolUrl());
                    map.put("scene", str);
                    CommonDataCallback commonDataCallback2 = commonDataCallback;
                    if (commonDataCallback2 != null) {
                        commonDataCallback2.onSuccess(map);
                    }
                    NumAuthComponent.this.authInfoMap.putAll(map);
                    Properties properties2 = new Properties();
                    properties2.setProperty("scene", str);
                    properties2.setProperty("wait_time", String.valueOf(i));
                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "get_login_number_success", properties2);
                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "get_onekey_login_number_success", String.valueOf(i), str, properties);
                }

                @Override // com.mobile.auth.gatewayauth.OnLoginPhoneListener
                public void onGetFailed(String str2) {
                    TokenRet tokenRet;
                    String code;
                    if (commonDataCallback == null) {
                        return;
                    }
                    Properties properties2 = new Properties();
                    properties2.setProperty("wait_time", String.valueOf(i));
                    try {
                        tokenRet = (TokenRet) JSON.parseObject(str2, TokenRet.class);
                    } catch (Throwable unused) {
                        tokenRet = null;
                    }
                    int i2 = Result.ERROR_PARAM_INVALID;
                    if (tokenRet != null) {
                        try {
                            i2 = Integer.parseInt(tokenRet.getCode());
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        commonDataCallback.onFail(i2, tokenRet.getMsg());
                        code = tokenRet.getCode();
                        properties2.setProperty("code", tokenRet.getCode() + "");
                        properties2.setProperty("cause", tokenRet.getMsg() + "");
                    } else {
                        commonDataCallback.onFail(Result.ERROR_PARAM_INVALID, str2);
                        properties2.setProperty("code", "-104");
                        properties2.setProperty("cause", str2);
                        code = "-104";
                    }
                    properties2.setProperty("scene", str);
                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "get_login_number_fail", properties2);
                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "get_onekey_login_number_failure", code + "", str, properties);
                }
            });
            return;
        }
        commonDataCallback.onFail(-103, NumAuthCallback.INIT_ERROR_MSG);
    }

    @Override // com.ali.user.mobile.service.NumberAuthService
    public void getLoginToken(String str, final NumAuthTokenCallback numAuthTokenCallback) {
        initCheck(null);
        try {
            PhoneNumberAuthHelper phoneNumberAuthHelper = this.mAuthHelper;
            if (phoneNumberAuthHelper != null && phoneNumberAuthHelper.getReporter() != null) {
                this.mAuthHelper.getReporter().setLogExtension(str);
            }
        } catch (Throwable unused) {
        }
        if (this.mAuthHelper != null) {
            this.mAuthHelper.getLoginToken(LoginSwitch.getSwitch(LOGIN_TOKEN_TIMEOUT, 5000), new TokenResultListener() { // from class: com.ali.user.number.auth.NumAuthComponent.4
                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                public void onTokenSuccess(String str2) {
                    NumAuthTokenCallback numAuthTokenCallback2;
                    if (TextUtils.isEmpty(str2)) {
                        NumAuthComponent.this.onFail(numAuthTokenCallback, -101, NumAuthCallback.RPC_PARSE_ERROR_MSG);
                        return;
                    }
                    try {
                        TokenRet tokenRet = (TokenRet) JSON.parseObject(str2, TokenRet.class);
                        if (tokenRet == null || (numAuthTokenCallback2 = numAuthTokenCallback) == null) {
                            NumAuthComponent.this.onFail(numAuthTokenCallback, -101, NumAuthCallback.RPC_PARSE_ERROR_MSG);
                        } else {
                            numAuthTokenCallback2.onGetAuthTokenSuccess(tokenRet.getToken());
                        }
                    } catch (Throwable unused2) {
                        NumAuthComponent.this.onFail(numAuthTokenCallback, -101, NumAuthCallback.RPC_PARSE_ERROR_MSG);
                    }
                }

                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                public void onTokenFailed(String str2) {
                    int i;
                    try {
                        TokenRet tokenRet = (TokenRet) JSON.parseObject(str2, TokenRet.class);
                        try {
                            i = Integer.parseInt(tokenRet.getCode());
                        } catch (Throwable th) {
                            th.printStackTrace();
                            i = -104;
                        }
                        NumAuthComponent.this.onFail(numAuthTokenCallback, i, tokenRet.getMsg());
                    } catch (Throwable unused2) {
                        NumAuthComponent.this.onFail(numAuthTokenCallback, Result.ERROR_PARAM_INVALID, str2);
                    }
                }
            });
        } else {
            onFail(numAuthTokenCallback, -103, NumAuthCallback.INIT_ERROR_MSG);
        }
    }

    @Override // com.ali.user.mobile.service.NumberAuthService
    public boolean needPrefetch() {
        Map<String, String> map = this.authInfoMap;
        if (map == null || map.size() == 0) {
            return true;
        }
        PhoneNumberAuthHelper phoneNumberAuthHelper = this.mAuthHelper;
        if (phoneNumberAuthHelper != null) {
            return phoneNumberAuthHelper.isNeedUpdateMaskPhone();
        }
        return false;
    }

    @Override // com.ali.user.mobile.service.NumberAuthService
    public boolean checkAuth() {
        initCheck(null);
        PhoneNumberAuthHelper phoneNumberAuthHelper = this.mAuthHelper;
        if (phoneNumberAuthHelper != null) {
            return phoneNumberAuthHelper.checkEnvAvailable();
        }
        return true;
    }

    private void initCheck(final NumAuthCallback numAuthCallback) {
        Properties properties = new Properties();
        if (this.mAuthHelper == null) {
            PhoneNumberAuthHelper phoneNumberAuthHelper = PhoneNumberAuthHelper.getInstance(DataProviderFactory.getApplicationContext());
            this.mAuthHelper = phoneNumberAuthHelper;
            if (phoneNumberAuthHelper != null) {
                UserTrackAdapter.sendUT("sim_sdk_init", "1");
                this.mAuthHelper.setAuthSDKInfo(DataProviderFactory.getDataProvider().getAuthSDKInfo());
                this.mAuthHelper.checkEnvAvailable(2, new TokenResultListener() { // from class: com.ali.user.number.auth.NumAuthComponent.5
                    @Override // com.mobile.auth.gatewayauth.TokenResultListener
                    public void onTokenSuccess(String str) {
                        NumAuthComponent.this.isInited = true;
                        NumAuthComponent.this.support4G = true;
                        NumAuthCallback numAuthCallback2 = numAuthCallback;
                        if (numAuthCallback2 != null) {
                            numAuthCallback2.onInit(NumAuthComponent.this.support4G);
                        }
                    }

                    @Override // com.mobile.auth.gatewayauth.TokenResultListener
                    public void onTokenFailed(String str) {
                        NumAuthComponent.this.support4G = false;
                        NumAuthCallback numAuthCallback2 = numAuthCallback;
                        if (numAuthCallback2 != null) {
                            numAuthCallback2.onInit(NumAuthComponent.this.support4G);
                        }
                    }
                });
                try {
                    if (this.mAuthHelper.getReporter() == null) {
                        return;
                    }
                    try {
                        this.mAuthHelper.getReporter().setLoggerEnable(SessionManager.isDebug());
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (DataProviderFactory.getDataProvider().isTaobaoApp()) {
                        this.mAuthHelper.getReporter().setLoggerHandler(new PnsLoggerHandler() { // from class: com.ali.user.number.auth.NumAuthComponent.6
                            @Override // com.mobile.auth.gatewayauth.PnsLoggerHandler
                            public void error(String str) {
                            }

                            @Override // com.mobile.auth.gatewayauth.PnsLoggerHandler
                            public void monitor(String str) {
                                try {
                                    Properties properties2 = new Properties();
                                    if (!TextUtils.isEmpty(str)) {
                                        properties2.put("auth", str);
                                    }
                                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "AuthSDK", properties2);
                                } catch (Throwable th2) {
                                    th2.printStackTrace();
                                }
                            }

                            @Override // com.mobile.auth.gatewayauth.PnsLoggerHandler
                            public void verbose(String str) {
                                error(str);
                            }

                            @Override // com.mobile.auth.gatewayauth.PnsLoggerHandler
                            public void info(String str) {
                                error(str);
                            }

                            @Override // com.mobile.auth.gatewayauth.PnsLoggerHandler
                            public void debug(String str) {
                                error(str);
                            }

                            @Override // com.mobile.auth.gatewayauth.PnsLoggerHandler
                            public void warning(String str) {
                                error(str);
                            }
                        });
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    if (numAuthCallback != null) {
                        numAuthCallback.onInit(false);
                        return;
                    }
                    return;
                }
            }
            UserTrackAdapter.sendUT("sim_sdk_init", "0");
            if (numAuthCallback != null) {
                numAuthCallback.onInit(false);
                return;
            }
            return;
        }
        try {
            UserTrackAdapter.sendUT("sim_check_gateway", properties);
            this.mAuthHelper.checkEnvAvailable(2, new TokenResultListener() { // from class: com.ali.user.number.auth.NumAuthComponent.7
                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                public void onTokenSuccess(String str) {
                    NumAuthComponent.this.isInited = true;
                    NumAuthComponent.this.support4G = true;
                    NumAuthCallback numAuthCallback2 = numAuthCallback;
                    if (numAuthCallback2 != null) {
                        numAuthCallback2.onInit(NumAuthComponent.this.support4G);
                    }
                }

                @Override // com.mobile.auth.gatewayauth.TokenResultListener
                public void onTokenFailed(String str) {
                    NumAuthComponent.this.support4G = false;
                    NumAuthCallback numAuthCallback2 = numAuthCallback;
                    if (numAuthCallback2 != null) {
                        numAuthCallback2.onInit(NumAuthComponent.this.support4G);
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            if (numAuthCallback != null) {
                numAuthCallback.onInit(false);
            }
        }
    }
}
