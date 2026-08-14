package com.ali.user.mobile.base.helper;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.app.init.Debuggable;
import com.ali.user.mobile.coordinator.CoordinatorWrapper;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.action.LoginResActions;
import com.ali.user.mobile.login.model.LoginConstant;
import com.ali.user.mobile.login.service.impl.FingerprintLoginServiceImpl;
import com.ali.user.mobile.model.FingerInfo;
import com.ali.user.mobile.model.LoginBaseParam;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.TokenType;
import com.ali.user.mobile.rpc.HistoryAccount;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.AliUserResponseData;
import com.ali.user.mobile.rpc.login.model.DeviceTokenRO;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.ali.user.mobile.rpc.login.model.SessionModel;
import com.ali.user.mobile.security.SecurityGuardManagerWraper;
import com.ali.user.mobile.service.RpcService;
import com.ali.user.mobile.service.ServiceFactory;
import com.ali.user.mobile.utils.SharedPreferencesUtil;
import com.ali.user.mobile.utils.StringUtil;
import com.ali.user.mobile.verify.VerifyApi;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.login4android.config.LoginSwitch;
import com.taobao.login4android.constants.LoginConstants;
import com.taobao.login4android.constants.LoginStatus;
import com.taobao.login4android.log.LoginTLogAdapter;
import com.taobao.login4android.session.ISession;
import com.taobao.login4android.session.SessionManager;
import com.taobao.login4android.session.SuccessTip;
import com.taobao.login4android.session.constants.SessionConstants;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import com.taobao.wireless.security.sdk.datacollection.IDataCollectionComponent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class LoginDataHelper {
    public static final String TAG = "login.LoginDataHelper";

    public static boolean processLoginReturnData(boolean z, LoginReturnData loginReturnData) {
        return processLoginReturnData(z, loginReturnData, null, "", null);
    }

    public static boolean processLoginReturnData(boolean z, LoginReturnData loginReturnData, String str) {
        return processLoginReturnData(z, loginReturnData, null, "", null);
    }

    public static boolean processLoginReturnData(boolean z, LoginReturnData loginReturnData, Map<String, String> map) {
        return processLoginReturnData(z, loginReturnData, null, "", map);
    }

    public static boolean processLoginReturnData(boolean z, LoginReturnData loginReturnData, LoginBaseParam loginBaseParam, String str, Map<String, String> map) {
        String str2;
        String str3;
        if (loginReturnData != null && loginReturnData.data != null) {
            if (LoginSwitch.getSwitch("login_data_async2", "true")) {
                new CoordinatorWrapper().execute(new LoginDataHelperTask(z, loginReturnData, loginBaseParam, str, map), new Object[0]);
                return true;
            }
            if (Debuggable.isDebug()) {
                LoginTLogAdapter.m78551d(TAG, "LoginResponse Data=" + loginReturnData.data);
            }
            try {
                AliUserResponseData aliUserResponseData = (AliUserResponseData) JSON.parseObject(loginReturnData.data, AliUserResponseData.class);
                beforeProcessLoginData(z, aliUserResponseData, str);
                SessionManager sessionManager = SessionManager.getInstance(DataProviderFactory.getApplicationContext());
                onLoginSuccess(loginReturnData, aliUserResponseData, sessionManager);
                handleHistory(loginReturnData, sessionManager, aliUserResponseData, map);
                if (map == null || TextUtils.isEmpty(map.get(LoginConstants.LOGIN_TYPE))) {
                    str2 = "";
                } else {
                    str2 = map.get(LoginConstants.LOGIN_TYPE);
                }
                if (map == null || TextUtils.isEmpty(map.get(LoginConstants.LOGIN_ACCOUNT))) {
                    str3 = "";
                } else {
                    str3 = map.get(LoginConstants.LOGIN_ACCOUNT);
                }
                sendLoginResultBroadcast(z, aliUserResponseData.userId, aliUserResponseData.nick, loginBaseParam, loginReturnData, aliUserResponseData, str2, str3);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    private static void clearAppLaunchSharedPreferencesCache() {
        try {
            DataProviderFactory.getApplicationContext().getSharedPreferences(LoginConstant.FILE_NAME, 0).edit().clear().apply();
            DataProviderFactory.getApplicationContext().getSharedPreferences(LoginConstant.FILE_NAME_HISTORY, 0).edit().clear().apply();
        } catch (Exception unused) {
        }
    }

    public static void beforeProcessLoginData(boolean z, AliUserResponseData aliUserResponseData, String str) {
        if (LoginStatus.isFromChangeAccount() && z) {
            SessionManager sessionManager = SessionManager.getInstance(DataProviderFactory.getApplicationContext());
            if (aliUserResponseData == null || sessionManager == null || !LoginSwitch.getSwitch(LoginSwitch.NEW_LOGOUT_BROADCAST_SWITCH, "true") || !TextUtils.equals(sessionManager.getUserId(), aliUserResponseData.userId)) {
                HashMap map = new HashMap();
                map.put(LoginConstants.LOGOUT_TYPE, LoginConstants.LogoutType.CHANGE_ACCOUNT.getType());
                map.put(SessionConstants.NICK, SessionManager.getInstance(DataProviderFactory.getApplicationContext()).getOldNick());
                map.put("uid", SessionManager.getInstance(DataProviderFactory.getApplicationContext()).getOldUserId());
                BroadCastHelper.sendBroadcast(LoginAction.NOTIFY_LOGOUT, false, 0, str, (Map<String, String>) map, "before recover account");
                UserTrackAdapter.sendUT("SEND_LOGOUT_BROADCAST");
            }
        }
    }

    public static void sendLoginResultBroadcast(boolean z, String str, String str2, LoginBaseParam loginBaseParam, LoginReturnData loginReturnData, AliUserResponseData aliUserResponseData, String str3, String str4) {
        Map<String, String> map;
        Map<String, String> map2;
        if (z) {
            String str5 = "";
            if (!TextUtils.isEmpty(str)) {
                Intent intent = new Intent(LoginResActions.LOGIN_SUCCESS_ACTION);
                intent.putExtra(SessionConstants.NICK, str2);
                intent.putExtra("uid", str);
                if (loginBaseParam != null && TokenType.MERGE_ACCOUNT.equals(loginBaseParam.tokenType)) {
                    intent.putExtra("message", TokenType.MERGE_ACCOUNT);
                }
                if (LoginStatus.isFromChangeAccount()) {
                    intent.putExtra(LoginConstants.LOGIN_FROM, LoginConstants.LOGIN_FROM_MULTI_ACCOUNT);
                }
                if (aliUserResponseData != null && (map2 = aliUserResponseData.loginServiceExt) != null) {
                    str5 = map2.get(LoginConstants.LOGIN_TYPE);
                }
                if (TextUtils.isEmpty(str5) && (map = loginReturnData.extMap) != null) {
                    str5 = map.get(LoginConstants.LOGIN_TYPE);
                    if (TextUtils.isEmpty(str5)) {
                        str5 = loginReturnData.extMap.get("rootLoginType");
                    }
                }
                if (TextUtils.isEmpty(str3)) {
                    str3 = str5;
                }
                intent.putExtra(LoginConstants.LOGIN_TYPE, str3);
                intent.putExtra(LoginConstants.LOGIN_ACCOUNT, str4);
                intent.putExtra("serverLoginType", str5);
                BroadCastHelper.sendLocalBroadCast(intent);
                return;
            }
            BroadCastHelper.sendLoginFailBroadcast(711, "");
            LoginStatus.resetLoginFlag();
        }
    }

    public static void handleHistory(LoginReturnData loginReturnData, ISession iSession, AliUserResponseData aliUserResponseData, Map<String, String> map) {
        String str;
        String str2;
        String str3;
        if (map != null && !TextUtils.isEmpty(map.get(LoginConstants.LOGIN_TYPE))) {
            str = map.get(LoginConstants.LOGIN_TYPE);
        } else {
            str = "";
        }
        LoginType.ServerLoginType serverLoginType = LoginType.ServerLoginType.AutoLogin;
        if (!TextUtils.equals(str, serverLoginType.getType()) && !TextUtils.equals(str, LoginType.ServerLoginType.FingerPrint.getType())) {
            SharedPreferencesUtil.saveData(DataProviderFactory.getApplicationContext(), "login_type", str);
        }
        if (DataProviderFactory.getDataProvider().isYoukuApps()) {
            return;
        }
        DeviceTokenRO deviceTokenRO = loginReturnData.deviceToken;
        if (deviceTokenRO != null) {
            String str4 = deviceTokenRO.key;
            str2 = deviceTokenRO.salt;
            str3 = str4;
        } else {
            str2 = null;
            str3 = null;
        }
        int i = loginReturnData.site;
        String str5 = loginReturnData.showLoginId;
        if (TextUtils.isEmpty(str5)) {
            str5 = loginReturnData.taobaoNick;
        }
        String str6 = str5;
        String str7 = loginReturnData.mobile;
        String str8 = aliUserResponseData.headPicLink;
        Long l = loginReturnData.hid;
        long jLongValue = l == null ? 0L : l.longValue();
        Long l2 = loginReturnData.alipayHid;
        long jLongValue2 = l2 == null ? 0L : l2.longValue();
        String str9 = aliUserResponseData.autoLoginToken;
        long j = aliUserResponseData.loginTime;
        String str10 = str2;
        HistoryAccount historyAccount = new HistoryAccount(str6, str7, str8, jLongValue, jLongValue2, str9, j <= 0 ? System.currentTimeMillis() / 1000 : j, str3, "", loginReturnData.taobaoNick, loginReturnData.email, loginReturnData.alipayCrossed, i);
        if (!TextUtils.isEmpty(loginReturnData.accountId)) {
            historyAccount.setAccountId(loginReturnData.accountId);
        }
        Map<String, String> map2 = loginReturnData.extMap;
        if (map2 != null) {
            historyAccount.biometricId = map2.get(SessionConstants.BIOMETRIC);
        }
        historyAccount.setLoginPhone(aliUserResponseData.loginPhone);
        if (aliUserResponseData.loginServiceExt != null) {
            if (TextUtils.isEmpty(str)) {
                str = aliUserResponseData.loginServiceExt.get(LoginConstants.LOGIN_TYPE);
            }
            String str11 = aliUserResponseData.loginServiceExt.get("loginEntrance");
            if (!TextUtils.isEmpty(str11)) {
                SharedPreferencesUtil.saveData(DataProviderFactory.getApplicationContext(), LoginConstant.LOGIN_ENTRANCE, str11);
            }
            if (aliUserResponseData.loginServiceExt.containsKey("hasPwd")) {
                if (TextUtils.equals("true", aliUserResponseData.loginServiceExt.get("hasPwd"))) {
                    historyAccount.hasPwd = 1;
                } else {
                    historyAccount.hasPwd = 0;
                }
            } else {
                historyAccount.hasPwd = -1;
            }
        }
        if (!TextUtils.equals(str, serverLoginType.getType()) && !TextUtils.equals(str, LoginType.ServerLoginType.FingerPrint.getType())) {
            historyAccount.loginType = str;
            SharedPreferencesUtil.saveData(DataProviderFactory.getApplicationContext(), "login_type", str);
        }
        if (loginReturnData.deviceToken != null) {
            SecurityGuardManagerWraper.putLoginHistory(historyAccount, str10);
        } else if (DataProviderFactory.getDataProvider().isSaveHistoryWithoutSalt()) {
            SecurityGuardManagerWraper.saveHistoryOnly(historyAccount);
        } else if (loginReturnData.hid != null) {
            SecurityGuardManagerWraper.updateLoginHistoryIndex(historyAccount);
        }
        SessionModel sessionModel = new SessionModel();
        sessionModel.sid = aliUserResponseData.sid;
        sessionModel.ecode = aliUserResponseData.ecode;
        sessionModel.nick = aliUserResponseData.nick;
        sessionModel.userId = aliUserResponseData.userId;
        sessionModel.email = aliUserResponseData.email;
        sessionModel.havanaId = aliUserResponseData.havanaId;
        sessionModel.alipayHid = aliUserResponseData.alipayHid;
        sessionModel.loginTime = aliUserResponseData.loginTime;
        sessionModel.autoLoginToken = aliUserResponseData.autoLoginToken;
        sessionModel.headPicLink = aliUserResponseData.headPicLink;
        sessionModel.havanaSsoToken = aliUserResponseData.havanaSsoToken;
        sessionModel.havanaSsoTokenExpiredTime = aliUserResponseData.havanaSsoTokenExpiredTime;
        sessionModel.externalCookies = aliUserResponseData.externalCookies;
        sessionModel.cookies = aliUserResponseData.cookies;
        sessionModel.ssoToken = aliUserResponseData.ssoToken;
        sessionModel.expires = aliUserResponseData.expires;
        sessionModel.extendAttribute = aliUserResponseData.extendAttribute;
        sessionModel.loginServiceExt = aliUserResponseData.loginServiceExt;
        sessionModel.site = loginReturnData.site;
        sessionModel.showLoginId = loginReturnData.showLoginId;
        SecurityGuardManagerWraper.putSessionModelToFile(sessionModel);
    }

    public static SessionModel sessionToModel(ISession iSession) {
        SessionModel sessionModel = new SessionModel();
        sessionModel.sid = iSession.getSid();
        sessionModel.ecode = iSession.getEcode();
        sessionModel.nick = iSession.getNick();
        sessionModel.userId = iSession.getUserId();
        sessionModel.email = iSession.getEmail();
        sessionModel.autoLoginToken = iSession.getLoginToken();
        sessionModel.havanaSsoToken = iSession.getOneTimeToken();
        sessionModel.havanaSsoTokenExpiredTime = iSession.getHavanaSsoTokenExpiredTime();
        sessionModel.ssoToken = iSession.getSsoToken();
        sessionModel.expires = iSession.getSessionExpiredTime();
        if (!TextUtils.isEmpty(iSession.getExtJson())) {
            try {
                sessionModel.loginServiceExt = (Map) JSON.parseObject(iSession.getExtJson(), new TypeReference<Map<String, String>>() { // from class: com.ali.user.mobile.base.helper.LoginDataHelper.1
                }, new Feature[0]);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        sessionModel.site = iSession.getLoginSite();
        String email = iSession.getEmail();
        sessionModel.showLoginId = email;
        if (TextUtils.isEmpty(email)) {
            sessionModel.showLoginId = iSession.getNick();
        }
        return sessionModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2 A[Catch: Exception -> 0x00d2, TryCatch #2 {Exception -> 0x00d2, blocks: (B:31:0x00a3, B:35:0x00b6, B:37:0x00c2, B:40:0x00c9, B:34:0x00b2), top: B:82:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c2 A[Catch: Exception -> 0x00d2, TryCatch #2 {Exception -> 0x00d2, blocks: (B:31:0x00a3, B:35:0x00b6, B:37:0x00c2, B:40:0x00c9, B:34:0x00b2), top: B:82:0x00a3 }] */
    @SuppressLint({"CommitPrefEdits"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void onLoginSuccess(LoginReturnData loginReturnData, AliUserResponseData aliUserResponseData, SessionManager sessionManager) {
        long j;
        String str;
        String str2;
        SuccessTip successTip;
        String[] strArr;
        String[] strArr2;
        String str3;
        int i;
        Map<String, String> map;
        IDataCollectionComponent dataCollectionComp;
        if (sessionManager == null) {
            LoginTLogAdapter.m78552e(TAG, "session is null, cannot write session");
            UserTrackAdapter.sendUT("SessionNull");
            return;
        }
        String str4 = aliUserResponseData.sid;
        String str5 = aliUserResponseData.subSid;
        String str6 = aliUserResponseData.ecode;
        String str7 = aliUserResponseData.nick;
        String str8 = aliUserResponseData.userId;
        Map<String, Object> map2 = aliUserResponseData.extendAttribute;
        String str9 = aliUserResponseData.headPicLink;
        String str10 = aliUserResponseData.autoLoginToken;
        String str11 = aliUserResponseData.ssoToken;
        String str12 = aliUserResponseData.havanaSsoToken;
        long j2 = aliUserResponseData.havanaSsoTokenExpiredTime;
        long j3 = aliUserResponseData.expires;
        long j4 = aliUserResponseData.loginTime;
        String[] strArr3 = aliUserResponseData.externalCookies;
        String[] strArr4 = aliUserResponseData.cookies;
        String str13 = aliUserResponseData.email;
        String str14 = aliUserResponseData.loginPhone;
        String str15 = "";
        if (loginReturnData == null || (str = loginReturnData.sessionDisastergrd) == null) {
            j = j3;
            str = "";
        } else {
            j = j3;
        }
        SuccessTip successTip2 = aliUserResponseData.successTips;
        if (loginReturnData == null) {
            successTip = successTip2;
            str2 = "";
        } else {
            str2 = loginReturnData.displayNick;
            successTip = successTip2;
        }
        String str16 = aliUserResponseData.uidDigest;
        SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(DataProviderFactory.getApplicationContext());
        if (securityGuardManager != null && (dataCollectionComp = securityGuardManager.getDataCollectionComp()) != null) {
            dataCollectionComp.setNick(str7);
        }
        if (map2 != null) {
            try {
                if (map2.get(SessionConstants.SSO_DOMAIN_LIST) == null) {
                    strArr = null;
                    try {
                        StringBuilder sb = new StringBuilder();
                        sb.append("domainList: ");
                        sb.append(strArr == null ? "" : JSON.toJSON(strArr));
                        LoginTLogAdapter.m78551d(TAG, sb.toString());
                        if (map2 != null && map2.get("silentSsoLoginToken") != null) {
                            str15 = (String) map2.get("silentSsoLoginToken");
                        }
                        strArr2 = strArr;
                        str3 = str15;
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        strArr2 = strArr;
                        str3 = null;
                    }
                } else {
                    strArr = (String[]) ((JSONArray) map2.get(SessionConstants.SSO_DOMAIN_LIST)).toArray(new String[0]);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("domainList: ");
                    sb2.append(strArr == null ? "" : JSON.toJSON(strArr));
                    LoginTLogAdapter.m78551d(TAG, sb2.toString());
                    if (map2 != null) {
                        str15 = (String) map2.get("silentSsoLoginToken");
                    }
                    strArr2 = strArr;
                    str3 = str15;
                }
            } catch (Exception e2) {
                e = e2;
                strArr = null;
            }
            e.printStackTrace();
            strArr2 = strArr;
            str3 = null;
        } else {
            strArr = null;
            StringBuilder sb22 = new StringBuilder();
            sb22.append("domainList: ");
            sb22.append(strArr == null ? "" : JSON.toJSON(strArr));
            LoginTLogAdapter.m78551d(TAG, sb22.toString());
            if (map2 != null) {
            }
            strArr2 = strArr;
            str3 = str15;
        }
        sessionManager.setEmail(str13);
        sessionManager.setSubSid(str5);
        sessionManager.setDisplayNick(str2);
        sessionManager.setUidDigest(str16);
        sessionManager.setSessionDisastergrd(str);
        if (loginReturnData != null && (map = loginReturnData.extMap) != null) {
            sessionManager.setOldEncryptedUserId(map.get("encryptUserId"));
            Map<String, String> map3 = loginReturnData.extMap;
            if (map3 != null) {
                String str17 = map3.get(SessionConstants.BIOMETRIC);
                sessionManager.setbiometricId(str17);
                try {
                    String str18 = loginReturnData.extMap.get("biometricKey");
                    if (!TextUtils.isEmpty(str18) && TextUtils.isEmpty(SecurityGuardManagerWraper.getFingerValue(str17))) {
                        UserTrackAdapter.sendUT("SaveFingerAgain");
                        ArrayList arrayList = (ArrayList) JSON.parseObject(loginReturnData.extMap.get("biometricIdList"), ArrayList.class);
                        FingerInfo fingerInfo = new FingerInfo();
                        fingerInfo.key = str17;
                        fingerInfo.value = str18;
                        VerifyApi.saveFingerInBackground(fingerInfo, arrayList);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        Map<String, String> map4 = aliUserResponseData.loginServiceExt;
        if (map4 != null) {
            Map<String, String> map5 = loginReturnData.extMap;
            if (map5 != null) {
                map4.putAll(map5);
            }
            UserTrackAdapter.sendUT("LoginExtNotEmpty");
            sessionManager.setExtJson(JSON.toJSONString(aliUserResponseData.loginServiceExt));
        } else {
            UserTrackAdapter.sendUT("LoginExtEmpty");
        }
        if (loginReturnData != null && (i = loginReturnData.site) != -1) {
            sessionManager.setLoginSite(i);
        }
        sessionManager.updateUserAccount(DataProviderFactory.getDataProvider().isNeedUpdateUTAccount(), str7, str8, str16);
        String str19 = str3;
        sessionManager.onLoginSuccess(str4, str6, str7, str8, str9, str10, str11, str12, j2, strArr3, strArr4, strArr2, adjustSessionExpireTime(j, j4), j4, str14);
        sessionManager.setSuccessTip(successTip);
        registerSessionInfo(str4, str8, str);
        LoginStatus.setLastRefreshCookieTime(System.currentTimeMillis());
        if (!TextUtils.isEmpty(str19)) {
            saveCp(str19, str9, str7);
            UserTrackAdapter.sendUT("saveCpToken");
        } else {
            UserTrackAdapter.sendUT("cpTokenNull");
        }
        clearAppLaunchSharedPreferencesCache();
        FingerprintLoginServiceImpl.getInstance().clearFingerprintInfo(aliUserResponseData);
    }

    public static void registerSessionInfo(String str, String str2, String str3) {
        if (DataProviderFactory.getDataProvider().registerSidToMtop()) {
            UserTrackAdapter.sendUT("step_register_mtop");
            ((RpcService) ServiceFactory.getService(RpcService.class)).registerSessionInfo(str, str2, str3);
            TLogAdapter.m1844e(TAG, "register SessionInfo to mtopsdk:(sid:" + str);
            LoginTLogAdapter.m78551d(TAG, "registerSessionInfo to mtopsdk:(sid:" + str + ",userId:" + str2 + ").");
        }
    }

    private static void saveCp(String str, String str2, String str3) {
        try {
            if (DataProviderFactory.getDataProvider().isTaobaoApp()) {
                Context applicationContext = DataProviderFactory.getApplicationContext();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("token", (Object) str);
                jSONObject.put(SessionConstants.NICK, (Object) StringUtil.dataMasking(str3));
                jSONObject.put("avatar", (Object) str2);
                CPHelper.save(applicationContext, "account", jSONObject.toString());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static long adjustSessionExpireTime(long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        return jCurrentTimeMillis > j2 ? j > 0 ? j + (jCurrentTimeMillis - j2) : 86400 + jCurrentTimeMillis : j;
    }

    public static void onLoginSuccess(LoginParam loginParam, RpcResponse<LoginReturnData> rpcResponse) {
        LoginReturnData loginReturnData;
        if (rpcResponse == null || (loginReturnData = rpcResponse.returnValue) == null) {
            return;
        }
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(loginParam.snsType)) {
            map.put(LoginConstants.LOGIN_TYPE, loginParam.snsType);
        } else if (TextUtils.equals(loginParam.tokenType, TokenType.FIND_PWD)) {
            map.put(LoginConstants.LOGIN_TYPE, TokenType.FIND_PWD);
        } else if (!TextUtils.isEmpty(loginParam.nativeLoginType)) {
            map.put(LoginConstants.LOGIN_TYPE, loginParam.nativeLoginType);
        } else if (!TextUtils.isEmpty(loginReturnData.extMap.get(LoginConstants.LOGIN_TYPE))) {
            map.put(LoginConstants.LOGIN_TYPE, loginReturnData.extMap.get(LoginConstants.LOGIN_TYPE));
        }
        if (!TextUtils.isEmpty(loginParam.loginId)) {
            map.put(LoginConstants.LOGIN_ACCOUNT, loginParam.loginId);
        }
        processLoginReturnData(true, loginReturnData, (Map<String, String>) map);
    }
}
