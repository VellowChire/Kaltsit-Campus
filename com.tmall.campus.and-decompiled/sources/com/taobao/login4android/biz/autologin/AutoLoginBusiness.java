package com.taobao.login4android.biz.autologin;

import android.text.TextUtils;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.base.BaseView;
import com.ali.user.mobile.base.helper.BroadCastHelper;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.exception.RpcException;
import com.ali.user.mobile.info.AppInfo;
import com.ali.user.mobile.log.ApiReferer;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.service.impl.UserLoginServiceImpl;
import com.ali.user.mobile.model.DeviceTokenSignParam;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.mobile.rpc.HistoryAccount;
import com.ali.user.mobile.rpc.RpcRequest;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.DefaultLoginResponseData;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.ali.user.mobile.rpc.login.model.TokenLoginRequest;
import com.ali.user.mobile.security.AlibabaSecurityTokenService;
import com.ali.user.mobile.security.SecurityGuardManagerWraper;
import com.ali.user.mobile.service.RpcService;
import com.ali.user.mobile.service.ServiceFactory;
import com.ali.user.mobile.utils.ResourceUtil;
import com.alibaba.fastjson.JSON;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.login4android.session.SessionManager;
import java.util.HashMap;
import java.util.Properties;

/* JADX INFO: loaded from: classes6.dex */
public class AutoLoginBusiness {
    public static final String TAG = "loginsdk.AutoLoginBusiness";

    public RpcResponse<LoginReturnData> autoLogin(String str, String str2, int i, boolean z, String str3) {
        return autoLogin(str, str2, i, str3);
    }

    public RpcResponse<LoginReturnData> autoLogin(String str, String str2, int i, String str3) {
        return autoLogin(str, str2, i, str3, false, "");
    }

    private RpcResponse<LoginReturnData> autoLogin(String str, String str2, int i, String str3, boolean z, String str4) {
        RpcResponse<LoginReturnData> rpcResponse;
        RpcResponse<LoginReturnData> rpcResponsePost;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!z && TextUtils.isEmpty(str2)) {
            return null;
        }
        Properties properties = new Properties();
        properties.setProperty("monitor", "T");
        UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "autoLogin_commit", properties);
        try {
            rpcResponsePost = ((RpcService) ServiceFactory.getService(RpcService.class)).post(createAutoLoginRpcRequest(str, str2, i, str3, z, str4), DefaultLoginResponseData.class, String.valueOf(str2));
        } catch (RpcException e) {
            rpcResponse = new RpcResponse<>();
            rpcResponse.code = e.getCode();
            rpcResponse.message = e.getMsg();
            rpcResponsePost = rpcResponse;
        } catch (Exception e2) {
            rpcResponse = new RpcResponse<>();
            rpcResponse.code = 3001;
            TLogAdapter.m1845e(TAG, "MtopResponse error", e2);
            e2.printStackTrace();
            rpcResponsePost = rpcResponse;
        }
        SessionManager sessionManager = SessionManager.getInstance(DataProviderFactory.getApplicationContext());
        if (rpcResponsePost == null || !"SUCCESS".equals(rpcResponsePost.actionType)) {
            int i2 = rpcResponsePost != null ? rpcResponsePost.code : 3001;
            try {
                Properties properties2 = new Properties();
                properties2.setProperty("monitor", "T");
                UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "autoLogin_failure", String.valueOf(i2), properties2);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            if (rpcResponsePost != null && !RpcException.isSystemError(i2)) {
                TLogAdapter.m1844e(TAG, "clear SessionInfo in auto login fail");
                if (TextUtils.equals(str2, sessionManager.getUserId())) {
                    sessionManager.clearSessionInfo();
                    sessionManager.clearAutoLoginInfo();
                    TLogAdapter.m1844e(TAG, "call mtop logout");
                    ((RpcService) ServiceFactory.getService(RpcService.class)).logout();
                    BroadCastHelper.sendBroadcast(LoginAction.AUTOLOGIN_FAIL_WITH_CLEARSESSION);
                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "autoLogin_need_clear_session");
                }
                SecurityGuardManagerWraper.clearAutologinTokenFromFile(str2);
            }
            appendRefer(rpcResponsePost, sessionManager);
        } else {
            Properties properties3 = new Properties();
            properties3.setProperty("monitor", "T");
            UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "autoLogin_success", properties3);
        }
        return rpcResponsePost;
    }

    public void autoLogin(BaseView baseView, String str, String str2, int i, String str3, boolean z, String str4, RpcRequestCallback<LoginReturnData> rpcRequestCallback) {
        if (baseView == null || TextUtils.isEmpty(str) || (!z && TextUtils.isEmpty(str2))) {
            if (rpcRequestCallback != null) {
                rpcRequestCallback.onError(new RpcResponse<>());
            }
        } else {
            try {
                ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(createAutoLoginRpcRequest(str, str2, i, str3, z, str4), DefaultLoginResponseData.class, rpcRequestCallback);
            } catch (Exception e) {
                TLogAdapter.m1845e(TAG, "MtopResponse error", e);
                e.printStackTrace();
            }
        }
    }

    public RpcRequest createAutoLoginRpcRequest(String str, String str2, int i, String str3, boolean z, String str4) {
        long j;
        HistoryAccount historyAccountFindHistoryAccount;
        RpcRequest rpcRequest = new RpcRequest();
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str3)) {
            map.put("apiReferer", str3);
        }
        rpcRequest.VERSION = "1.0";
        if (i == 4) {
            rpcRequest.API_NAME = ApiConstants.ApiName.OCEAN_AUTO_LOGIN;
            map.put(ApiConstants.ApiField.OCEAN_APPKEY, DataProviderFactory.getDataProvider().getOceanAppkey());
        } else if (z) {
            rpcRequest.API_NAME = ApiConstants.ApiName.OLD_TO_NEW_AUTO_LOGIN;
        } else {
            rpcRequest.API_NAME = ApiConstants.ApiName.AUTO_LOGIN;
        }
        if (i == 13 && SessionManager.getInstance(DataProviderFactory.getApplicationContext()).getExtJson() != null) {
            try {
                String string = JSON.parseObject(SessionManager.getInstance(DataProviderFactory.getApplicationContext()).getExtJson()).getJSONObject("aeExt").getString("refreshToken");
                if (!TextUtils.isEmpty(string)) {
                    map.put("refreshToken", string);
                }
            } catch (Throwable unused) {
            }
        }
        rpcRequest.addParam("ext", JSON.toJSONString(map));
        rpcRequest.NEED_SESSION = true;
        if (!z) {
            try {
                j = Long.parseLong(str2);
            } catch (Throwable unused2) {
                j = 0;
            }
            rpcRequest.addParam("userId", Long.valueOf(j));
        }
        TokenLoginRequest tokenLoginRequest = new TokenLoginRequest();
        tokenLoginRequest.token = str;
        if (z) {
            tokenLoginRequest.tokenType = str4;
        }
        tokenLoginRequest.site = i;
        rpcRequest.requestSite = i;
        tokenLoginRequest.locale = ResourceUtil.getLocaleStr();
        tokenLoginRequest.sdkVersion = AppInfo.getInstance().getSdkVersion();
        tokenLoginRequest.f4300t = System.currentTimeMillis();
        if (!z && !TextUtils.isEmpty(str2) && (historyAccountFindHistoryAccount = SecurityGuardManagerWraper.findHistoryAccount(Long.parseLong(str2))) != null) {
            tokenLoginRequest.deviceTokenKey = historyAccountFindHistoryAccount.tokenKey;
            tokenLoginRequest.appVersion = AppInfo.getInstance().getAndroidAppVersion();
            DeviceTokenSignParam deviceTokenSignParam = new DeviceTokenSignParam();
            deviceTokenSignParam.addAppKey(DataProviderFactory.getDataProvider().getAppkey());
            deviceTokenSignParam.addAppVersion(AppInfo.getInstance().getAndroidAppVersion());
            deviceTokenSignParam.addHavanaId(str2);
            deviceTokenSignParam.addTimestamp(String.valueOf(tokenLoginRequest.f4300t));
            deviceTokenSignParam.addAutoLoginToken(str);
            deviceTokenSignParam.addSDKVersion(AppInfo.getInstance().getSdkVersion());
            if (!TextUtils.isEmpty(historyAccountFindHistoryAccount.tokenKey)) {
                tokenLoginRequest.deviceTokenSign = AlibabaSecurityTokenService.sign(tokenLoginRequest.deviceTokenKey, deviceTokenSignParam.build());
            }
        }
        UserLoginServiceImpl.buildBaseRequest(new LoginParam(), tokenLoginRequest);
        if (DataProviderFactory.getDataProvider().getExternalData() != null) {
            if (tokenLoginRequest.ext == null) {
                tokenLoginRequest.ext = new HashMap();
            }
            tokenLoginRequest.ext.putAll(DataProviderFactory.getDataProvider().getExternalData());
        }
        rpcRequest.addParam("tokenInfo", JSON.toJSONString(tokenLoginRequest));
        rpcRequest.addParam("riskControlInfo", JSON.toJSONString(SecurityGuardManagerWraper.buildWSecurityData()));
        return rpcRequest;
    }

    public static void appendRefer(RpcResponse<LoginReturnData> rpcResponse, SessionManager sessionManager) {
        ApiReferer.Refer refer = new ApiReferer.Refer();
        refer.eventName = "autologinFailed";
        if (rpcResponse != null) {
            refer.errorCode = String.valueOf(rpcResponse.code);
        }
        sessionManager.appendEventTrace(JSON.toJSONString(refer));
    }

    public RpcResponse<LoginReturnData> oldLogin(String str, String str2, int i, String str3) {
        return autoLogin(str, "", i, str3, true, str2);
    }
}
