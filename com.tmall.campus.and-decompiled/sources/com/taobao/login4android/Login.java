package com.taobao.login4android;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProvider;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.app.init.AliUserInit;
import com.ali.user.mobile.app.init.Debuggable;
import com.ali.user.mobile.base.helper.BroadCastHelper;
import com.ali.user.mobile.base.helper.LoginDataHelper;
import com.ali.user.mobile.callback.CommonDataCallback;
import com.ali.user.mobile.common.api.AliUserLogin;
import com.ali.user.mobile.coordinator.CoordinatorWrapper;
import com.ali.user.mobile.info.AppInfo;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.action.LoginResActions;
import com.ali.user.mobile.login.model.LoginConstant;
import com.ali.user.mobile.model.CommonCallback;
import com.ali.user.mobile.model.RegistParam;
import com.ali.user.mobile.model.UrlParam;
import com.ali.user.mobile.security.SecurityGuardManagerWraper;
import com.ali.user.mobile.service.LoginService;
import com.ali.user.mobile.service.MemberCenterService;
import com.ali.user.mobile.service.NavigatorService;
import com.ali.user.mobile.service.NumberAuthService;
import com.ali.user.mobile.service.RpcService;
import com.ali.user.mobile.service.ServiceFactory;
import com.ali.user.mobile.service.StorageService;
import com.ali.user.mobile.utils.BackgroundExecutor;
import com.ali.user.mobile.utils.StringUtil;
import com.ali.user.mobile.utils.UTConstans;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.login4android.broadcast.LoginBroadcastHelper;
import com.taobao.login4android.broadcast.LoginBroadcastReceiver;
import com.taobao.login4android.config.LoginSwitch;
import com.taobao.login4android.config.OrangeCacheHelper;
import com.taobao.login4android.constants.LoginConstants;
import com.taobao.login4android.constants.LoginEnvType;
import com.taobao.login4android.constants.LoginStatus;
import com.taobao.login4android.constants.LoginUrlConstants;
import com.taobao.login4android.log.LoginTLogAdapter;
import com.taobao.login4android.login.CheckResultCallback;
import com.taobao.login4android.login.DefaultTaobaoAppProvider;
import com.taobao.login4android.login.InternalTokenCallback;
import com.taobao.login4android.login.LoginController;
import com.taobao.login4android.membercenter.bind.BindAlipay;
import com.taobao.login4android.session.ISession;
import com.taobao.login4android.session.SessionManager;
import com.taobao.login4android.session.SuccessTip;
import com.taobao.login4android.session.constants.SessionConstants;
import com.taobao.login4android.thread.LoginAsyncTask;
import com.taobao.login4android.thread.LoginThreadHelper;
import com.taobao.login4android.utils.ReflectionHelper;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class Login {
    private static final long COOKIES_REFRESH_INTERVAL = 1800000;
    private static final long COOKIES_REFRESH_SHRINK = 1680000;
    private static final String REFRESH_RESULT = "refreshResult";
    public static final String TAG = "login.Login";
    public static Bundle launchBundle;
    private static AsyncTask loginTask;
    private static BroadcastReceiver mReceiver;
    public static ISession session;
    private static final Object lock = new Object();
    private static Object mLock = new Object();

    static {
        if (LoginSwitch.getSwitch(LoginSwitch.STATIC_INIT_SDK, "true")) {
            try {
                staticInit((DataProvider) Class.forName("com.login4android.LoginDataProvider").getConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void setLaunchBundle(Bundle bundle) {
        TLogAdapter.m1844e("login.Login", "setLaunchBundle," + bundle.getString("loginToken"));
        launchBundle = bundle;
    }

    public static void staticInit(DataProvider dataProvider) {
        if (DataProviderFactory.getDataProvider() != null && (DataProviderFactory.getDataProvider() instanceof DefaultTaobaoAppProvider) && DataProviderFactory.getApplicationContext() != null) {
            TLogAdapter.m1844e("login.Login", "Login has inited, discard current request.");
        } else {
            if (dataProvider == null) {
                TLogAdapter.m1844e("login.Login", "Login  inited failed, dataProvider is null");
                return;
            }
            if (dataProvider.getContext() == null) {
                dataProvider.setContext(DataProviderFactory.getSystemApp());
            }
            init(dataProvider.getContext(), dataProvider.getTTID(), "", LoginEnvType.getType(dataProvider.getEnvType()), dataProvider);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void init(Context context, String str, String str2, LoginEnvType loginEnvType) {
        boolean z;
        if (loginEnvType != null) {
            z = loginEnvType.getSdkEnvType() == 1;
        }
        init(context, str, str2, loginEnvType, new DefaultTaobaoAppProvider(), z);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void init(Context context, String str, String str2, LoginEnvType loginEnvType, DataProvider dataProvider) {
        boolean z;
        if (loginEnvType != null) {
            z = loginEnvType.getSdkEnvType() == 1;
        }
        init(context, str, str2, loginEnvType, dataProvider, z);
    }

    public static synchronized void init(Context context, String str, String str2, LoginEnvType loginEnvType, boolean z) {
        init(context, str, str2, loginEnvType, new DefaultTaobaoAppProvider(), z);
    }

    private static synchronized void init(final Context context, String str, String str2, LoginEnvType loginEnvType, final DataProvider dataProvider, boolean z) {
        if (DataProviderFactory.getDataProvider() != null && (DataProviderFactory.getDataProvider() instanceof DefaultTaobaoAppProvider) && DataProviderFactory.getApplicationContext() != null) {
            TLogAdapter.m1844e("login.Login", "Login has inited, discard current request.");
            return;
        }
        Debuggable.init(context);
        LoginSwitch.initOrangeListener();
        Properties properties = new Properties();
        properties.setProperty("monitor", "T");
        UserTrackAdapter.sendUT("sdk_init_commit", properties);
        session = SessionManager.getInstance(context);
        boolean z2 = false;
        try {
            HashMap map = new HashMap();
            boolean z3 = !TextUtils.isEmpty(getLoginToken());
            map.put("isValidLogin", String.valueOf(checkSessionValid()));
            map.put("canAutoLogin", String.valueOf(z3));
            map.put("onceLogined", String.valueOf(!TextUtils.isEmpty(getOldUserId())));
            UserTrackAdapter.sendUserTrack(UTConstant.PageName.UT_PAGE_EXTEND, "loginValid", map);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        TLogAdapter.m1844e("login.Login", " start Login init.");
        dataProvider.setContext(context);
        dataProvider.setTTID(str);
        dataProvider.setEnvType(loginEnvType.getSdkEnvType());
        DataProviderFactory.setDataProvider(dataProvider);
        TLogAdapter.m1844e("login.Login", " start Login init.app version = " + AppInfo.getInstance().getAppVersion());
        if (ServiceFactory.getService(StorageService.class) != null) {
            ((StorageService) ServiceFactory.getService(StorageService.class)).init(context.getApplicationContext());
        }
        ISession iSession = session;
        if (DataProviderFactory.getDataProvider().registerSidToMtop() && DataProviderFactory.getDataProvider().isNeedUpdateUTAccount()) {
            z2 = true;
        }
        iSession.setWriteUT(z2);
        preFetchAliComInfo();
        new CoordinatorWrapper().execute(new Runnable() { // from class: com.taobao.login4android.Login.1
            /* JADX WARN: Removed duplicated region for block: B:101:0x0248 A[Catch: all -> 0x00ce, Exception -> 0x00d1, TryCatch #4 {Exception -> 0x00d1, all -> 0x00ce, blocks: (B:3:0x0005, B:5:0x0015, B:10:0x0048, B:14:0x0058, B:18:0x0068, B:20:0x0078, B:23:0x0086, B:25:0x008e, B:31:0x00b8, B:33:0x00c0, B:35:0x00c8, B:44:0x00e2, B:40:0x00d4, B:43:0x00dd, B:87:0x01d7, B:102:0x025d, B:104:0x0263, B:101:0x0248, B:100:0x0244, B:17:0x0062, B:13:0x0052, B:9:0x0042, B:105:0x026c, B:107:0x0278, B:89:0x01df, B:91:0x01f0, B:93:0x01f8, B:96:0x021c, B:98:0x0226), top: B:117:0x0005, inners: #1 }] */
            /* JADX WARN: Removed duplicated region for block: B:104:0x0263 A[Catch: all -> 0x00ce, Exception -> 0x00d1, TryCatch #4 {Exception -> 0x00d1, all -> 0x00ce, blocks: (B:3:0x0005, B:5:0x0015, B:10:0x0048, B:14:0x0058, B:18:0x0068, B:20:0x0078, B:23:0x0086, B:25:0x008e, B:31:0x00b8, B:33:0x00c0, B:35:0x00c8, B:44:0x00e2, B:40:0x00d4, B:43:0x00dd, B:87:0x01d7, B:102:0x025d, B:104:0x0263, B:101:0x0248, B:100:0x0244, B:17:0x0062, B:13:0x0052, B:9:0x0042, B:105:0x026c, B:107:0x0278, B:89:0x01df, B:91:0x01f0, B:93:0x01f8, B:96:0x021c, B:98:0x0226), top: B:117:0x0005, inners: #1 }] */
            /* JADX WARN: Removed duplicated region for block: B:115:0x01df A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                String cookie;
                try {
                    AliUserInit.initSystemService();
                    LoginController.getInstance().initAliuserSDK(dataProvider);
                    ISession iSession2 = Login.session;
                    if (iSession2 != null) {
                        LoginDataHelper.registerSessionInfo(iSession2.getSid(), Login.session.getUserId(), Login.session.getSessionDisastergrd());
                        String str3 = "";
                        SessionManager.getInstance(context).updateUserAccount(DataProviderFactory.getDataProvider().isNeedUpdateUTAccount(), Login.session.getNick() == null ? "" : Login.session.getNick(), Login.session.getUserId() == null ? "" : Login.session.getUserId(), Login.session.getUidDigest() == null ? "" : Login.session.getUidDigest());
                        UserTrackAdapter.sendUT("init_step_update_usertrack");
                        if (Login.session.checkSessionValid()) {
                            if (DataProviderFactory.getDataProvider().isCheckCookieValid() && LoginSwitch.getSwitch("login_init_check", "true") && TextUtils.equals(LoginThreadHelper.getCurProcessName(context), context.getPackageName())) {
                                try {
                                    SessionConstants.IS_CHECK_COOKIE_VALID = true;
                                    CookieManager cookieManager = CookieManager.getInstance();
                                    cookieManager.setAcceptCookie(true);
                                    cookie = cookieManager.getCookie(".taobao.com");
                                } catch (Throwable unused) {
                                }
                                if (TextUtils.isEmpty(cookie)) {
                                    if (LoginSwitch.getSwitch("login_init_recovercookie_v3", "true")) {
                                        if (!Login.session.recoverCookie()) {
                                            Login.session.setSessionExpiredTime(1L);
                                        }
                                    } else if (!LoginSwitch.getSwitch("login_init_recovercookie2", "false")) {
                                        Login.session.setSessionExpiredTime(1L);
                                    }
                                    TLogAdapter.m1844e("login.Login", "CookieIsNull:  sid:" + Login.getSid());
                                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "CookieIsNull");
                                } else {
                                    String str4 = "";
                                    for (String str5 : cookie.split(";")) {
                                        if (!TextUtils.isEmpty(str5) && str5.trim().startsWith("unb")) {
                                            str3 = str5.split("=")[1];
                                        } else if (!TextUtils.isEmpty(str5) && str5.trim().startsWith("munb")) {
                                            str4 = str5.split("=")[1];
                                        }
                                    }
                                    if (!TextUtils.equals(Login.session.getUserId(), str3) && (!TextUtils.isEmpty(str3) || !TextUtils.equals(Login.session.getUserId(), str4))) {
                                        if (TextUtils.isEmpty(str3) && TextUtils.isEmpty(str4)) {
                                            if (!LoginSwitch.getSwitch("login_init_validcookie", "false")) {
                                                if (LoginSwitch.getSwitch("login_init_refreshcookie", "true") && !Login.session.recoverCookie()) {
                                                    Login.session.setSessionExpiredTime(1L);
                                                }
                                            } else {
                                                Login.session.setSessionExpiredTime(1L);
                                            }
                                            UserTrackAdapter.sendUT(UTConstans.PageName.UT_PAGE_SMS, "unbIsNull");
                                        } else {
                                            if (LoginSwitch.getSwitch("login_init_recovercookie", "false")) {
                                                Login.session.recoverCookie();
                                            } else {
                                                Login.session.setSessionExpiredTime(1L);
                                            }
                                            TLogAdapter.m1844e("login.Login", "SessionNotEqual:  cookie:" + cookie);
                                            UserTrackAdapter.sendUT(UTConstans.PageName.UT_PAGE_SMS, "SessionNotEqual");
                                        }
                                    }
                                    if (!LoginSwitch.getSwitch(LoginSwitch.FORCE_SID_CHECK, "false")) {
                                    }
                                    if (SecurityGuardManagerWraper.getSessionListFromFile() == null) {
                                    }
                                }
                            } else {
                                if (!LoginSwitch.getSwitch(LoginSwitch.FORCE_SID_CHECK, "false")) {
                                    try {
                                        String strEncode = URLEncoder.encode(Login.getSid(), SymbolExpUtil.CHARSET_UTF8);
                                        if (!TextUtils.isEmpty(strEncode) && strEncode.contains("%")) {
                                            TLogAdapter.m1844e("login.Login", "sid encode is invalid: urlEncodeSid=" + strEncode + ",sid=" + Login.getSid());
                                        } else if (DataProviderFactory.getDataProvider().registerSidToMtop()) {
                                            ((RpcService) ServiceFactory.getService(RpcService.class)).registerSessionInfo(Login.session.getSid(), Login.session.getUserId(), Login.session.getSessionDisastergrd());
                                        }
                                    } catch (Throwable th2) {
                                        th2.printStackTrace();
                                    }
                                } else {
                                    LoginDataHelper.registerSessionInfo(Login.session.getSid(), Login.session.getUserId(), Login.session.getSessionDisastergrd());
                                }
                                if (SecurityGuardManagerWraper.getSessionListFromFile() == null) {
                                    SecurityGuardManagerWraper.putSessionModelToFile(LoginDataHelper.sessionToModel(Login.session));
                                }
                            }
                        }
                    }
                    if (TextUtils.isEmpty(dataProvider.getAppkey())) {
                        LoginBroadcastHelper.sentInitFailBroadcast(DataProviderFactory.getApplicationContext());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
            }
        });
        if (mReceiver == null) {
            synchronized (lock) {
                try {
                    if (mReceiver == null) {
                        mReceiver = new LoginBroadcastReceiver();
                        LoginBroadcastHelper.registerLoginReceiver(DataProviderFactory.getApplicationContext(), mReceiver);
                    }
                } finally {
                }
            }
        }
    }

    private static void preFetchAliComInfo() {
        if (ServiceFactory.getService(NumberAuthService.class) != null) {
            boolean z = OrangeCacheHelper.getInstance().getBoolean(LoginSwitch.KEY_ENABLE_AUTH_PREFETCH, true);
            boolean z2 = OrangeCacheHelper.getInstance().getBoolean(LoginSwitch.KEY_AUTH_PREFETCH_ASYNC, false);
            TLogAdapter.m1844e("login.Login", "preFetchAliComInfo  enablePreFetch:" + z + " asyncPreFetch:" + z2);
            if (z) {
                try {
                    if (TextUtils.isEmpty(getLoginToken())) {
                        TLogAdapter.m1844e("login.Login", "call authsdk prefetch,no loginToken");
                        if (z2) {
                            BackgroundExecutor.execute(new Runnable() { // from class: com.taobao.login4android.Login.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ((NumberAuthService) ServiceFactory.getService(NumberAuthService.class)).preFecth();
                                }
                            });
                        } else {
                            ((NumberAuthService) ServiceFactory.getService(NumberAuthService.class)).preFecth();
                        }
                    } else if (LoginSwitch.getSwitch("enable_auth_prefecth_hasLoginToken", "false")) {
                        TLogAdapter.m1844e("login.Login", "call authsdk prefetch,has loginToken");
                        ((NumberAuthService) ServiceFactory.getService(NumberAuthService.class)).preFecth();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    public static void login(boolean z) {
        login(z, null);
    }

    public static void login(final boolean z, final Bundle bundle) {
        TLogAdapter.m1844e("login.Login", "start login: showUI:" + z);
        if (!LoginController.getInstance().isLoginSDKInited()) {
            TLogAdapter.m1844e("login.Login", "loginsdk has not inited, return");
            return;
        }
        if (bundle != null) {
            LoginStatus.browserRefUrl = bundle.getString(LoginConstants.BROWSER_REF_URL);
        }
        if (!LoginStatus.compareAndSetLogining(false, true)) {
            UserTrackAdapter.sendUT("login_api_login_exist");
            StringBuilder sb = new StringBuilder();
            sb.append("login: return because is logining right now. isLogining=true, userLogin=");
            sb.append(LoginStatus.isUserLogin());
            sb.append(", lastLoginTime=");
            sb.append(LoginStatus.getLastLoginTime());
            sb.append(", extraData = ");
            sb.append(bundle == null ? "null" : bundle.toString());
            TLogAdapter.m1844e("login.Login", sb.toString());
            long jCurrentTimeMillis = System.currentTimeMillis() - LoginStatus.getLastLoginTime();
            Log.e("login.Login", "t = " + jCurrentTimeMillis);
            if (jCurrentTimeMillis >= 180000) {
                TLogAdapter.m1844e("login.Login", "reset login status after 3min");
                LoginStatus.resetLoginFlag();
            } else {
                if (z && LoginStatus.isUserLogin()) {
                    AsyncTask asyncTask = loginTask;
                    if (asyncTask != null && !asyncTask.isCancelled() && loginTask.getStatus() != AsyncTask.Status.FINISHED) {
                        TLogAdapter.m1844e("login.Login", "cancel last login task");
                        try {
                            loginTask.cancel(true);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                    if (LoginSwitch.getSwitch(LoginSwitch.OPEN_LOGIN_PAGE_WHEN_IS_LOGIN, "false")) {
                        loginTask = new LoginAsyncTask() { // from class: com.taobao.login4android.Login.3
                            @Override // com.taobao.login4android.thread.LoginAsyncTask
                            public Object excuteTask(Object[] objArr) throws Exception {
                                LoginTLogAdapter.m78552e(LoginAsyncTask.TAG, "loginWithBundle finish");
                                UserTrackAdapter.sendUT("OPEN_LOGIN_PAGE_WHEN_TIMEOUT");
                                BroadCastHelper.sendLocalBroadCast(new Intent(LoginResActions.LOGIN_CLOSE_ACTION));
                                LoginController.getInstance().userLogin(z, true, bundle);
                                return null;
                            }
                        };
                        new CoordinatorWrapper().execute(loginTask, new Object[0]);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        loginTask = new LoginAsyncTask<Object, Void, Void>() { // from class: com.taobao.login4android.Login.4
            @Override // com.taobao.login4android.thread.LoginAsyncTask
            public Void excuteTask(Object... objArr) throws RemoteException {
                TLogAdapter.m1844e(LoginAsyncTask.TAG, "login progress: excuteTask");
                LoginController.getInstance().autoLogin(z, bundle);
                TLogAdapter.m1843d(LoginAsyncTask.TAG, "loginWithBundle finish");
                return null;
            }
        };
        new CoordinatorWrapper().execute(loginTask, new Object[0]);
    }

    public static void bindAlipay(String str, String str2) {
        try {
            ReflectionHelper.invokeMethod(BindAlipay.class, BindAlipay.class.getDeclaredMethod("bindAlipay", String.class, String.class), str, str2);
        } catch (Throwable unused) {
        }
    }

    public static void goRegister(final RegistParam registParam) {
        new CoordinatorWrapper().execute(new LoginAsyncTask() { // from class: com.taobao.login4android.Login.5
            @Override // com.taobao.login4android.thread.LoginAsyncTask
            public Object excuteTask(Object[] objArr) throws Exception {
                LoginController.getInstance().openRegisterPage(DataProviderFactory.getApplicationContext(), registParam);
                TLogAdapter.m1843d(LoginAsyncTask.TAG, "goRegister finish");
                return null;
            }
        }, new Object[0]);
    }

    public static void applyToken(InternalTokenCallback internalTokenCallback) {
        UserTrackAdapter.sendUT("LoginAPI_ApplyToken");
        LoginController.getInstance().applyToken(internalTokenCallback);
        TLogAdapter.m1843d("login.Login", "applyToken finish");
    }

    public static void applyTokenWithRemoteBiz(InternalTokenCallback internalTokenCallback) {
        UserTrackAdapter.sendUT("LoginAPI_ApplyTokenRemoteBiz");
        LoginController.getInstance().applyTokenWithRemoteBiz(DataProviderFactory.getDataProvider().getSite(), getUserId(), internalTokenCallback);
        TLogAdapter.m1843d("login.Login", "applyToken finish");
    }

    public static void logout(final Context context, int i, String str, String str2, String str3, boolean z) {
        UserTrackAdapter.sendUT("LoginAPI_Logout");
        LoginController.getInstance().logout(i, str, str2, str3, z, new CommonCallback() { // from class: com.taobao.login4android.Login.6
            @Override // com.ali.user.mobile.model.CommonCallback
            public void onSuccess() {
                AliUserLogin.clearCacheData(LoginConstant.FILE_NAME);
                AliUserLogin.clearCacheData(LoginConstant.FILE_NAME_HISTORY);
                LoginTLogAdapter.m78552e("login.Login", "logout finish");
                if (context != null) {
                    if (!LoginStatus.compareAndSetLogining(false, true)) {
                        TLogAdapter.m1844e("login.Login", "logout: return because is logining right now. isLogining=true, userLogin=" + LoginStatus.isUserLogin() + ", lastLoginTime=" + LoginStatus.getLastLoginTime());
                        return;
                    }
                    LoginController.getInstance().openLoginPage(context);
                }
            }

            @Override // com.ali.user.mobile.model.CommonCallback
            public void onFail(int i2, String str4) {
                onSuccess();
            }
        });
    }

    public static void logout(Context context) {
        logout(context, getLoginSite(), getSid(), getLoginToken(), getUserId(), false);
    }

    public static void logout() {
        logout(null);
    }

    public static void navByScene(Context context, String str) {
        navByScene(context, str, DataProviderFactory.getDataProvider().getSite());
    }

    public static void navByScene(Context context, String str, Map<String, Object> map) {
        LoginController.getInstance().navToWebViewByScene(context, str, DataProviderFactory.getDataProvider().getSite(), map);
    }

    public static void navByScene(Context context, String str, int i) {
        Properties properties = new Properties();
        if (!TextUtils.isEmpty(str)) {
            properties.put("scene", str);
        }
        UserTrackAdapter.sendUT("LoginAPI_NavByScene", properties);
        LoginController.getInstance().navToWebViewByScene(context, str, i);
    }

    public static void navByScene(Context context, String str, boolean z) {
        if (z && ServiceFactory.getService(MemberCenterService.class) != null) {
            ((MemberCenterService) ServiceFactory.getService(MemberCenterService.class)).navByScene(context, str);
        } else {
            navByScene(context, str, DataProviderFactory.getDataProvider().getSite());
        }
    }

    public static void navToIVByScene(Context context, String str) {
        navToIVByScene(context, str, null);
    }

    public static void navToIVByScene(Context context, String str, Bundle bundle) {
        navToIVByScene(context, str, DataProviderFactory.getDataProvider().getSite(), bundle);
    }

    public static void navToIVByScene(Context context, String str, int i, Bundle bundle) {
        Properties properties = new Properties();
        if (!TextUtils.isEmpty(str)) {
            properties.put("scene", str);
        }
        UserTrackAdapter.sendUT("LoginAPI_navToIV", properties);
        LoginController.getInstance().navToIVByScene(context, str, i, bundle);
    }

    public static void navToIVWithUserId(Context context, String str, String str2) {
        LoginController.getInstance().navToIVWithUserId(context, str, str2);
    }

    public static void openUrl(Context context, String str) {
        UrlParam urlParam = new UrlParam();
        urlParam.url = str;
        LoginController.getInstance().openUrl(context, urlParam);
    }

    public static void openScheme(Context context, String str) {
        UrlParam urlParam = new UrlParam();
        urlParam.url = str;
        LoginController.getInstance().openScheme(context, urlParam);
    }

    public static void checkNickModifiable(CheckResultCallback checkResultCallback) {
        LoginController.getInstance().checkNickModifiable(checkResultCallback);
    }

    public static void refreshCookies() {
        boolean z;
        UserTrackAdapter.sendUT("LoginAPI_RefreshCookies");
        if (!checkSessionValid()) {
            LoginTLogAdapter.m78551d("login.Login", "SessionManager invalid, discard refresh cookies");
            notifyRefreshResult(false);
            return;
        }
        synchronized (mLock) {
            try {
                if (System.currentTimeMillis() - LoginStatus.getLastRefreshCookieTime() > 1800000) {
                    LoginStatus.setLastRefreshCookieTime(System.currentTimeMillis());
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            new CoordinatorWrapper().execute(new LoginAsyncTask<Object, Void, Boolean>() { // from class: com.taobao.login4android.Login.7
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.taobao.login4android.thread.LoginAsyncTask
                public Boolean excuteTask(Object... objArr) throws RemoteException {
                    return Boolean.valueOf(LoginController.getInstance().refreshCookies(true, false));
                }

                @Override // android.os.AsyncTask
                public void onPostExecute(Boolean bool) {
                    if (bool != null && bool.booleanValue()) {
                        LoginStatus.setLastRefreshCookieTime(System.currentTimeMillis());
                        Login.notifyRefreshResult(true);
                    } else {
                        LoginStatus.setLastRefreshCookieTime(System.currentTimeMillis() - Login.COOKIES_REFRESH_SHRINK);
                        Login.notifyRefreshResult(false);
                    }
                    LoginTLogAdapter.m78551d(LoginAsyncTask.TAG, "refreshCookies finish");
                }
            }, new Object[0]);
        } else {
            notifyRefreshResult(false);
            LoginTLogAdapter.m78551d("login.Login", "No need to refresh cookies");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notifyRefreshResult(boolean z) {
        try {
            LoginAction loginAction = LoginAction.NOTIFY_REFRESH_COOKIES;
            Intent intent = new Intent(loginAction.name());
            intent.putExtra(REFRESH_RESULT, z);
            intent.setPackage(DataProviderFactory.getApplicationContext().getPackageName());
            DataProviderFactory.getApplicationContext().sendBroadcast(intent);
            LoginTLogAdapter.m78551d("login.Login", "sendBroadcast:" + loginAction.name());
        } catch (NullPointerException unused) {
        }
    }

    public static boolean checkSessionValid() {
        ISession iSession = session;
        if (iSession != null) {
            return iSession.checkSessionValid();
        }
        return false;
    }

    public static boolean checkSessionValidWithMinusSeconds(long j) {
        return (session == null || TextUtils.isEmpty(getSid()) || System.currentTimeMillis() / 1000 >= session.getSessionExpiredTime() - j) ? false : true;
    }

    public static String getSid() {
        ISession iSession = session;
        if (iSession != null) {
            return iSession.getSid();
        }
        return "";
    }

    public static String getSubSid() {
        ISession iSession = session;
        if (iSession != null) {
            return iSession.getSubSid();
        }
        return "";
    }

    public static String getNick() {
        ISession iSession = session;
        if (iSession != null) {
            return iSession.getNick();
        }
        return "";
    }

    public static String getEcode() {
        ISession iSession = session;
        if (iSession != null) {
            return iSession.getEcode();
        }
        return "";
    }

    @Deprecated
    public static String getUserName() {
        ISession iSession = session;
        if (iSession != null) {
            return iSession.getUserName();
        }
        return "";
    }

    public static String getUserId() {
        ISession iSession = session;
        if (iSession != null) {
            return iSession.getUserId();
        }
        return "";
    }

    public static String getOldUserId() {
        ISession iSession = session;
        if (iSession != null) {
            return iSession.getOldUserId();
        }
        return "";
    }

    public static String getOldEncryptedUserId() {
        ISession iSession = session;
        return iSession != null ? iSession.getOldEncryptedUserId() : "";
    }

    public static String getEmail() {
        ISession iSession = session;
        if (iSession != null) {
            return iSession.getEmail();
        }
        return "";
    }

    public static int getLoginSite() {
        ISession iSession = session;
        if (iSession != null) {
            return iSession.getLoginSite();
        }
        return 0;
    }

    public static String getHeadPicLink() {
        ISession iSession = session;
        if (iSession != null) {
            return iSession.getHeadPicLink();
        }
        return "";
    }

    public static String getLoginToken() {
        ISession iSession = session;
        if (iSession != null) {
            return iSession.getLoginToken();
        }
        return "";
    }

    public static String getDisplayNick() {
        ISession iSession = session;
        if (iSession != null) {
            return iSession.getDisplayNick();
        }
        return "";
    }

    public static String getOneTimeToken() {
        ISession iSession = session;
        if (iSession != null) {
            return iSession.getOneTimeToken();
        }
        return "";
    }

    public static String getAlipayLoginId() {
        ISession iSession = session;
        if (iSession != null) {
            try {
                JSONObject object = JSON.parseObject(iSession.getExtJson());
                if (object != null) {
                    return StringUtil.dataMasking(object.getString(SessionConstants.ALIPAY_LOGIN_ID));
                }
                return "";
            } catch (Throwable th) {
                th.printStackTrace();
                return "";
            }
        }
        return "";
    }

    public static String getSnsNick() {
        ISession iSession = session;
        if (iSession != null) {
            try {
                JSONObject object = JSON.parseObject(iSession.getExtJson());
                if (object != null) {
                    return object.getString(SessionConstants.TAOBAO_NICK_NAME);
                }
                return "";
            } catch (Throwable th) {
                th.printStackTrace();
                return "";
            }
        }
        return "";
    }

    public static String getLoginPhone() {
        ISession iSession = session;
        if (iSession == null) {
            return "";
        }
        String loginPhone = iSession.getLoginPhone();
        return TextUtils.isEmpty(loginPhone) ? "" : StringUtil.dataMasking(loginPhone);
    }

    public static void setOneTimeToken(String str) {
        ISession iSession = session;
        if (iSession != null) {
            iSession.setOneTimeToken(str);
        }
    }

    public static void setHavanaSsoTokenExpiredTime(long j) {
        ISession iSession = session;
        if (iSession != null) {
            iSession.setHavanaSsoTokenExpiredTime(j);
        }
    }

    public static long getHavanaSsoTokenExpiredTime() {
        ISession iSession = session;
        if (iSession != null) {
            return iSession.getHavanaSsoTokenExpiredTime();
        }
        return 0L;
    }

    public static boolean getCommentUsed() {
        ISession iSession = session;
        if (iSession != null) {
            return iSession.isCommentTokenUsed();
        }
        return true;
    }

    public static String getExtJson() {
        ISession iSession = session;
        if (iSession != null) {
            return iSession.getExtJson();
        }
        return "";
    }

    public static void setCommentUsed(boolean z) {
        ISession iSession = session;
        if (iSession != null) {
            iSession.setCommentTokenUsed(z);
        }
    }

    public static String getDeviceTokenKey(String str) {
        return SecurityGuardManagerWraper.getDeviceTokenKey(str);
    }

    public static SuccessTip getSuccessTip() {
        ISession iSession = session;
        if (iSession != null) {
            return iSession.getSuccessTip();
        }
        return null;
    }

    private static boolean isUrlValid(String str, String str2) {
        Pattern[] patternArr;
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            patternArr = null;
        } else {
            String[] strArrSplit = str.split("[;]");
            int length = strArrSplit.length;
            patternArr = new Pattern[length];
            for (int i = 0; i < length; i++) {
                patternArr[i] = Pattern.compile(strArrSplit[i]);
            }
        }
        if (patternArr != null) {
            for (Pattern pattern : patternArr) {
                if (pattern.matcher(str2).matches()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isLoginUrl(String str) {
        return isLoginUrl(LoginUrlConstants.getLoginUrls(), str);
    }

    public static boolean isLoginUrl(String str, String str2) {
        try {
            return isUrlValid(str, str2);
        } catch (Throwable th) {
            LoginTLogAdapter.m78552e("login.Login", th.getMessage());
            return false;
        }
    }

    public static boolean isLogoutUrl(String str) {
        try {
            return isUrlValid(LoginUrlConstants.getLogoutUrls(), str);
        } catch (Throwable th) {
            LoginTLogAdapter.m78552e("login.Login", th.getMessage());
            return false;
        }
    }

    public static void qrLogin(Context context, String str) {
        if (ServiceFactory.getService(NavigatorService.class) != null) {
            ((NavigatorService) ServiceFactory.getService(NavigatorService.class)).openScanActivity(context, str);
        }
    }

    public static void qrLogin(Context context, String str, boolean z) {
        if (ServiceFactory.getService(NavigatorService.class) != null) {
            ((NavigatorService) ServiceFactory.getService(NavigatorService.class)).openScanActivity(context, str, z);
        }
    }

    public static boolean isQRLoginUrl(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return str.contains("qrcodeCheck.htm");
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void getLoginMaskPhone(int i, CommonDataCallback commonDataCallback) {
        if (commonDataCallback == null) {
            return;
        }
        if (ServiceFactory.getService(NumberAuthService.class) != null) {
            ((NumberAuthService) ServiceFactory.getService(NumberAuthService.class)).getLoginMaskPhone(i, commonDataCallback);
        } else {
            commonDataCallback.onFail(-199, "sdk not init");
        }
    }

    public static void onekeyLogin(Context context, Map<String, String> map, CommonCallback commonCallback) {
        ((LoginService) ServiceFactory.getService(LoginService.class)).onekeyLogin(context, map, commonCallback);
    }

    public static void touristLogin(String str) {
        if (ServiceFactory.getService(LoginService.class) != null) {
            ((LoginService) ServiceFactory.getService(LoginService.class)).touristLogin(str, null);
        }
    }
}
