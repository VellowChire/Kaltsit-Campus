package com.taobao.login4android.biz.alipaysso;

import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.base.helper.BroadCastHelper;
import com.ali.user.mobile.base.helper.LoginDataHelper;
import com.ali.user.mobile.base.helper.LoginResultHelper;
import com.ali.user.mobile.callback.DataCallback;
import com.ali.user.mobile.common.api.LoginApprearanceExtensions;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.service.impl.UserLoginServiceImpl;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.TokenType;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.taobao.login4android.constants.LoginConstants;
import com.taobao.login4android.constants.LoginStatus;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes6.dex */
public class AlipaySSOLogin {
    public static final String TAG = "Login.AlipaySSOLogin";

    public static void alipayLogin(String str, Map<String, Object> map, LoginParam loginParam) {
        try {
            alipayLoginData(str, map, UserLoginServiceImpl.getInstance().loginByAlipaySSOToken(str, map, loginParam), loginParam);
        } catch (Throwable th) {
            BroadCastHelper.sendLoginFailBroadcast(712, "");
            LoginStatus.resetLoginFlag();
            th.printStackTrace();
        }
    }

    private static void alipayLoginData(final String str, final Map<String, Object> map, RpcResponse<LoginReturnData> rpcResponse, final LoginParam loginParam) {
        String str2;
        String str3;
        LoginReturnData loginReturnData;
        if (rpcResponse != null && rpcResponse.returnValue != null && rpcResponse.code == 3000) {
            onReceiveSuccess(rpcResponse, loginParam);
            return;
        }
        if (rpcResponse != null && "H5".equals(rpcResponse.actionType) && (loginReturnData = rpcResponse.returnValue) != null) {
            LoginReturnData loginReturnData2 = loginReturnData;
            LoginParam loginParam2 = new LoginParam();
            if (loginParam != null) {
                loginParam2.sdkTraceId = loginParam.sdkTraceId;
                loginParam2.utPageName = loginParam.utPageName;
                loginParam2.spm = loginParam.spm;
                loginParam2.loginSourceType = loginParam.loginSourceType;
            }
            loginParam2.tokenType = TokenType.ALIPAY_SSO;
            if (!DataProviderFactory.getDataProvider().isTaobaoApp()) {
                loginParam2.sendLoginFailWhenWebviewCancel = true;
            }
            LoginResultHelper.gotoH5PlaceHolder(DataProviderFactory.getApplicationContext(), loginReturnData2, loginParam2);
            return;
        }
        if (rpcResponse != null && ApiConstants.ResultActionType.ALERT.equals(rpcResponse.actionType) && rpcResponse.code == 14077) {
            if (LoginApprearanceExtensions.AsoLoginFlow.getAsoLoginCallback() != null) {
                LoginApprearanceExtensions.AsoLoginFlow.getAsoLoginCallback().onNeedSwitch(rpcResponse.message, new DataCallback<Boolean>() { // from class: com.taobao.login4android.biz.alipaysso.AlipaySSOLogin.1
                    @Override // com.ali.user.mobile.callback.DataCallback
                    public void result(Boolean bool) {
                        if (bool != null && bool.booleanValue()) {
                            Map map2 = map;
                            if (map2 != null) {
                                map2.remove(AlipayConstant.LOGIN_ALIPAY_ACCOUNT_CHECK_KEY);
                                map.remove(AlipayConstant.LOGIN_ALIPAY_HAVANA_ID_KEY);
                            }
                            AlipaySSOLogin.alipayLogin(str, map, loginParam);
                            return;
                        }
                        BroadCastHelper.sendLoginFailBroadcast(712, "");
                    }
                });
            }
            LoginStatus.resetLoginFlag();
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("alipayLoginFail : code!= 3000 && actionType!= h5");
        if (rpcResponse != null) {
            str2 = rpcResponse.code + SymbolExpUtil.SYMBOL_COMMA + rpcResponse.message;
        } else {
            str2 = "";
        }
        sb.append(str2);
        TLogAdapter.m1844e(TAG, sb.toString());
        BroadCastHelper.sendLoginFailBroadcast(712, "");
        LoginStatus.resetLoginFlag();
        if (loginParam != null) {
            if (rpcResponse == null) {
                str3 = BiddingConst.ADN_ID.OTHER;
            } else {
                str3 = rpcResponse.code + "";
            }
            Properties properties = new Properties();
            properties.setProperty("sdkTraceId", loginParam.sdkTraceId + "");
            properties.setProperty("continueLogin", UTConstant.Args.UT_SUCCESS_F);
            properties.setProperty("site", loginParam.site + "");
            UserTrackAdapter.sendUT(loginParam.utPageName, UTConstant.CustomEvent.UT_LOGIN_FAIL, str3, LoginType.LocalLoginType.ALIPAY_TRUST_LOGIN, properties);
            Properties properties2 = new Properties();
            properties2.setProperty("monitor", "T");
            properties2.setProperty("site", loginParam.site + "");
            UserTrackAdapter.sendUT(loginParam.utPageName, UTConstant.CustomEvent.UT_SINGLE_LOGIN_FAILURE, str3, LoginType.LocalLoginType.ALIPAY_TRUST_LOGIN, properties2);
        }
    }

    private static void onReceiveSuccess(RpcResponse<LoginReturnData> rpcResponse, LoginParam loginParam) {
        if (loginParam != null) {
            Properties properties = new Properties();
            properties.setProperty("sdkTraceId", loginParam.sdkTraceId + "");
            properties.setProperty("continueLogin", UTConstant.Args.UT_SUCCESS_F);
            properties.setProperty("loginId", loginParam.loginId + "");
            properties.setProperty("site", loginParam.site + "");
            UserTrackAdapter.sendUT(loginParam.utPageName, UTConstant.CustomEvent.UT_LOGIN_SUCCESS, "", LoginType.LocalLoginType.ALIPAY_TRUST_LOGIN, properties);
            Properties properties2 = new Properties();
            properties2.setProperty("sdkTraceId", loginParam.sdkTraceId + "");
            properties2.setProperty("monitor", "T");
            properties2.setProperty("site", DataProviderFactory.getDataProvider().getSite() + "");
            properties2.setProperty("loginId", loginParam.loginId + "");
            UserTrackAdapter.sendUT(loginParam.utPageName, UTConstant.CustomEvent.UT_SINGLE_LOGIN_SUCCESS, "", LoginType.LocalLoginType.ALIPAY_TRUST_LOGIN, properties2);
        }
        HashMap map = new HashMap();
        map.put(LoginConstants.LOGIN_TYPE, LoginType.LocalLoginType.ASO_LOGIN);
        LoginDataHelper.processLoginReturnData(true, rpcResponse.returnValue, (Map<String, String>) map);
    }
}
