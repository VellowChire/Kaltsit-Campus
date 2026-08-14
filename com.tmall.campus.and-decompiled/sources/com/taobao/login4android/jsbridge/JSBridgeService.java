package com.taobao.login4android.jsbridge;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.standardmodal.WVStandardEventCenter;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import android.util.Log;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.base.UIBaseConstants;
import com.ali.user.mobile.base.p020ui.BaseActivity;
import com.ali.user.mobile.callback.CommonDataCallback;
import com.ali.user.mobile.callback.RpcRequestCallbackWithCode;
import com.ali.user.mobile.common.api.AliUserLogin;
import com.ali.user.mobile.coordinator.CoordinatorWrapper;
import com.ali.user.mobile.filter.PreSdkLoginFilter;
import com.ali.user.mobile.filter.PreSdkLoginFilterCallback;
import com.ali.user.mobile.info.AppInfo;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.login.LoginFrom;
import com.ali.user.mobile.login.service.impl.FingerprintLoginServiceImpl;
import com.ali.user.mobile.model.CommonCallback;
import com.ali.user.mobile.model.NumAuthTokenCallback;
import com.ali.user.mobile.model.RegistParam;
import com.ali.user.mobile.model.UrlParam;
import com.ali.user.mobile.p025ui.WebConstant;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.mobile.rpc.HistoryAccount;
import com.ali.user.mobile.rpc.RpcRequest;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.WUAData;
import com.ali.user.mobile.security.AlibabaSecurityTokenService;
import com.ali.user.mobile.security.SSOSecurityService;
import com.ali.user.mobile.security.SecurityGuardManagerWraper;
import com.ali.user.mobile.service.NavigatorService;
import com.ali.user.mobile.service.NumberAuthService;
import com.ali.user.mobile.service.RpcService;
import com.ali.user.mobile.service.ServiceFactory;
import com.ali.user.mobile.service.UIService;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.login4android.Login;
import com.taobao.login4android.biz.getAlipayCookies.mtop.GetThirdCookiesResponseData;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.login4android.broadcast.LoginBroadcastHelper;
import com.taobao.login4android.constants.LoginConstants;
import com.taobao.login4android.login.LoginController;
import com.taobao.login4android.session.constants.SessionConstants;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes6.dex */
public class JSBridgeService extends WVApiPlugin {
    private String Tag = "JSBridgeService";
    private Handler mHandler;
    private BroadcastReceiver mLoginReceiver;

    public static void register() {
        WVPluginManager.registerPlugin("aluWVJSBridge", JSBridgeService.class);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void initialize(Context context, IWVWebView iWVWebView) {
        super.initialize(context, iWVWebView);
        Context context2 = this.mContext;
        if (context2 instanceof BaseActivity) {
            this.mHandler = ((BaseActivity) context2).getHandler();
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        Log.d(this.Tag, "execute() called with: action = [" + str + "], params = [" + str2 + "]");
        if ("getUserInfo".equals(str)) {
            getUserInfo(wVCallBackContext);
        } else if ("getUmid".equals(str)) {
            getUmid(wVCallBackContext, str2);
        } else if ("getWua".equals(str)) {
            getWuaData(wVCallBackContext, str2);
        } else if ("getAppKey".equals(str)) {
            getAppKey(wVCallBackContext, str2);
        } else if ("getSdkVersion".equals(str)) {
            getSDKVersion(wVCallBackContext, str2);
        } else if ("aluOpenWebViewByUrl".equals(str)) {
            openWebViewByUrl(wVCallBackContext, str2);
        } else if ("aluCloseWebView".equals(str)) {
            closeWebViewByUrl(wVCallBackContext, str2);
        } else if ("aluMockLogin".equals(str)) {
            mockLogin(wVCallBackContext, str2);
        } else if ("refreshAlipayCookie".equals(str)) {
            refreshAlipayCookieWithRemoteBiz(wVCallBackContext, str2);
        } else if ("userIsLogin".equals(str)) {
            checkLogin(wVCallBackContext, str2);
        } else if ("isOldLogin".equals(str)) {
            isOldLogin(wVCallBackContext);
        } else if ("setNaviBarHidden".equals(str)) {
            closeNaviBar(wVCallBackContext, str2);
        } else if ("isMemberSDK".equals(str)) {
            isMemberSDK(wVCallBackContext, str2);
        } else if ("aluGetSign".equals(str)) {
            getSign(wVCallBackContext, str2);
        } else if ("aluGetAtlasSign".equals(str)) {
            getAtlasSign(wVCallBackContext, str2);
        } else if ("miniProgram".equals(str)) {
            miniProgram(wVCallBackContext, str2);
        } else if ("sdkLogin".equals(str)) {
            sdkLogin(wVCallBackContext, str2);
        } else if ("sdkRegister".equals(str)) {
            sdkRegister(wVCallBackContext);
        } else if ("sdkLogout".equals(str)) {
            sdkLogout(wVCallBackContext, str2);
        } else {
            if ("enableHookNativeBack".equals(str)) {
                enableHookNativeBack(wVCallBackContext);
                return true;
            }
            if ("getInfoByNative".equals(str)) {
                getLoginFrom(wVCallBackContext, str2);
            } else if ("toggleBiometrics".equals(str)) {
                toggleBiometrics(wVCallBackContext, str2);
            } else if ("isBiometricsOpen".equals(str)) {
                isBiometricsOpen(wVCallBackContext, str2);
            } else if ("isBiometricsSupport".equals(str)) {
                isBiometricsSupport(wVCallBackContext, str2);
            } else if ("afterCancelAccount".equals(str)) {
                afterCancelAccount(wVCallBackContext, str2);
            } else if ("getLoginMaskPhone".equals(str)) {
                getLoginMaskPhone(wVCallBackContext, str2);
            } else if ("getOneKeyToken".equals(str)) {
                getOneKeyToken(wVCallBackContext, str2);
            } else if ("openWebView".equals(str)) {
                handleOpenWebView(wVCallBackContext, str2);
            } else if ("sendEvent".equals(str)) {
                handleSendEvent(wVCallBackContext, str2);
            } else if ("closeWebView".equals(str)) {
                handleCloseWebView(wVCallBackContext, str2);
            } else {
                if (!"switchAccount".equals(str)) {
                    return false;
                }
                handleSwitchAccount(wVCallBackContext, str2);
            }
        }
        return true;
    }

    private void handleSwitchAccount(final WVCallBackContext wVCallBackContext, String str) {
        try {
            LoginBroadcastHelper.registerLoginReceiver(DataProviderFactory.getApplicationContext(), new BroadcastReceiver() { // from class: com.taobao.login4android.jsbridge.JSBridgeService.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    LoginAction loginActionValueOf;
                    if (intent == null || (loginActionValueOf = LoginAction.valueOf(intent.getAction())) == null) {
                        return;
                    }
                    if (C206248.$SwitchMap$com$taobao$login4android$broadcast$LoginAction[loginActionValueOf.ordinal()] == 1) {
                        WVCallBackContext wVCallBackContext2 = wVCallBackContext;
                        if (wVCallBackContext2 != null) {
                            wVCallBackContext2.success();
                        }
                        LoginBroadcastHelper.unregisterLoginReceiver(DataProviderFactory.getApplicationContext(), this);
                        return;
                    }
                    LoginBroadcastHelper.unregisterLoginReceiver(DataProviderFactory.getApplicationContext(), this);
                }
            });
            Intent intent = new Intent();
            intent.setAction("android.aliuser.MultiAccount");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setPackage(this.mContext.getPackageName());
            this.mContext.startActivity(intent);
        } catch (Throwable th) {
            th.printStackTrace();
            wVCallBackContext.error(WVResult.RET_FAIL);
        }
    }

    /* JADX INFO: renamed from: com.taobao.login4android.jsbridge.JSBridgeService$8 */
    public static /* synthetic */ class C206248 {
        public static final /* synthetic */ int[] $SwitchMap$com$taobao$login4android$broadcast$LoginAction;

        static {
            int[] iArr = new int[LoginAction.values().length];
            $SwitchMap$com$taobao$login4android$broadcast$LoginAction = iArr;
            try {
                iArr[LoginAction.NOTIFY_LOGIN_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$login4android$broadcast$LoginAction[LoginAction.NOTIFY_LOGIN_CANCEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$taobao$login4android$broadcast$LoginAction[LoginAction.NOTIFY_REGISTER_CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void handleCloseWebView(WVCallBackContext wVCallBackContext, String str) {
        Context context = this.mContext;
        if (context instanceof Activity) {
            ((Activity) context).finish();
        } else {
            wVCallBackContext.error(WVResult.RET_FAIL);
        }
    }

    private void handleSendEvent(WVCallBackContext wVCallBackContext, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("eventName");
            String strOptString2 = jSONObject.optString("eventData");
            if (TextUtils.isEmpty(strOptString)) {
                wVCallBackContext.error(WVResult.RET_PARAM_ERR);
            } else {
                WVStandardEventCenter.postNotificationToJS(strOptString, strOptString2);
                wVCallBackContext.success();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            wVCallBackContext.error(WVResult.RET_FAIL);
        }
    }

    private void handleOpenWebView(WVCallBackContext wVCallBackContext, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("url");
            if (TextUtils.isEmpty(string)) {
                wVCallBackContext.error(WVResult.RET_PARAM_ERR);
                return;
            }
            boolean zOptBoolean = jSONObject.optBoolean("isTransparent");
            boolean zOptBoolean2 = jSONObject.optBoolean(WebConstant.WEB_CLOSE_IF_LOAD_FAILED);
            UrlParam urlParam = new UrlParam();
            urlParam.url = string;
            urlParam.site = DataProviderFactory.getDataProvider().getSite();
            urlParam.isTransparent = zOptBoolean;
            urlParam.closeIfLoadFailed = zOptBoolean2;
            ((NavigatorService) ServiceFactory.getService(NavigatorService.class)).openWebViewPage(this.mContext, urlParam);
            wVCallBackContext.success();
        } catch (Throwable th) {
            th.printStackTrace();
            setErrorCallback(wVCallBackContext);
        }
    }

    public void getOneKeyToken(final WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "Callback is null");
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                new JSONObject(str);
                if (ServiceFactory.getService(NumberAuthService.class) != null) {
                    ((NumberAuthService) ServiceFactory.getService(NumberAuthService.class)).getLoginToken("jsbridge", new NumAuthTokenCallback() { // from class: com.taobao.login4android.jsbridge.JSBridgeService.2
                        @Override // com.ali.user.mobile.model.NumAuthTokenCallback
                        public void onGetAuthTokenSuccess(String str2) {
                            WVResult wVResult = new WVResult();
                            wVResult.addData("token", str2);
                            wVCallBackContext.success(wVResult);
                        }

                        @Override // com.ali.user.mobile.model.NumAuthTokenCallback
                        public void onGetAuthTokenFail(int i, String str2) {
                            JSBridgeService.this.failCallback(wVCallBackContext, str2, String.valueOf(i));
                        }
                    });
                } else {
                    failCallback(wVCallBackContext, "sdk not init or don't have auth service", "-199");
                }
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                setErrorCallback(wVCallBackContext);
                return;
            }
        }
        setErrorCallback(wVCallBackContext);
    }

    public void getLoginMaskPhone(final WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "Callback is null");
        } else {
            if (!TextUtils.isEmpty(str)) {
                try {
                    Login.getLoginMaskPhone(new JSONObject(str).getInt("timeout"), new CommonDataCallback() { // from class: com.taobao.login4android.jsbridge.JSBridgeService.3
                        @Override // com.ali.user.mobile.callback.CommonDataCallback
                        public void onSuccess(Map<String, String> map) {
                            if (map != null) {
                                wVCallBackContext.success(JSON.toJSONString(map));
                            }
                        }

                        @Override // com.ali.user.mobile.callback.CommonDataCallback
                        public void onFail(int i, String str2) {
                            JSBridgeService.this.failCallback(wVCallBackContext, str2, String.valueOf(i));
                        }
                    });
                    return;
                } catch (Throwable unused) {
                    setErrorCallback(wVCallBackContext);
                    return;
                }
            }
            setErrorCallback(wVCallBackContext);
        }
    }

    public void afterCancelAccount(WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "Callback is null");
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                String str2 = (String) new JSONObject(str).get("maskHid");
                if (TextUtils.isEmpty(str2)) {
                    wVCallBackContext.error();
                    return;
                }
                try {
                    SecurityGuardManagerWraper.afterCancelAccount(str2);
                    wVCallBackContext.success();
                    return;
                } catch (Throwable unused) {
                    wVCallBackContext.error();
                    return;
                }
            } catch (Throwable th) {
                wVCallBackContext.error();
                th.printStackTrace();
                return;
            }
        }
        setErrorCallback(wVCallBackContext);
    }

    public void enableHookNativeBack(WVCallBackContext wVCallBackContext) {
        Message messageObtain = Message.obtain();
        messageObtain.what = BaseActivity.HOOK_NATIVE_BACK;
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.sendMessage(messageObtain);
        }
        wVCallBackContext.success();
    }

    public void getUserInfo(WVCallBackContext wVCallBackContext) {
        com.alibaba.fastjson.JSONObject jSONObject = new com.alibaba.fastjson.JSONObject();
        jSONObject.put(SessionConstants.NICK, (Object) Login.getNick());
        jSONObject.put("userId", (Object) Login.getUserId());
        jSONObject.put("sid", (Object) Login.getSid());
        wVCallBackContext.success(jSONObject.toJSONString());
    }

    private synchronized void isOldLogin(WVCallBackContext wVCallBackContext) {
        try {
            if (TextUtils.isEmpty(Login.getOldUserId())) {
                wVCallBackContext.error();
            } else {
                wVCallBackContext.success();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void registerBroadcast(final WVCallBackContext wVCallBackContext, boolean z) {
        this.mLoginReceiver = new BroadcastReceiver() { // from class: com.taobao.login4android.jsbridge.JSBridgeService.4
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                LoginAction loginActionValueOf;
                if (intent == null || (loginActionValueOf = LoginAction.valueOf(intent.getAction())) == null) {
                    return;
                }
                int i = C206248.$SwitchMap$com$taobao$login4android$broadcast$LoginAction[loginActionValueOf.ordinal()];
                if (i == 1) {
                    JSBridgeService.this.doWhenReceiveSuccess(wVCallBackContext);
                } else if (i == 2) {
                    JSBridgeService.this.doWhenReceivedCancel(wVCallBackContext);
                } else {
                    if (i != 3) {
                        return;
                    }
                    JSBridgeService.this.doWhenReceivedCancel(wVCallBackContext);
                }
            }
        };
        LoginBroadcastHelper.registerLoginReceiver(DataProviderFactory.getApplicationContext(), this.mLoginReceiver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doWhenReceiveSuccess(WVCallBackContext wVCallBackContext) {
        if (wVCallBackContext != null) {
            wVCallBackContext.success();
        }
        if (this.mLoginReceiver != null) {
            LoginBroadcastHelper.unregisterLoginReceiver(DataProviderFactory.getApplicationContext(), this.mLoginReceiver);
            this.mLoginReceiver = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doWhenReceivedCancel(WVCallBackContext wVCallBackContext) {
        if (wVCallBackContext != null) {
            wVCallBackContext.error();
        }
        if (this.mLoginReceiver != null) {
            LoginBroadcastHelper.unregisterLoginReceiver(DataProviderFactory.getApplicationContext(), this.mLoginReceiver);
            this.mLoginReceiver = null;
        }
    }

    private void sdkLogout(WVCallBackContext wVCallBackContext, String str) {
        Login.logout();
        wVCallBackContext.success();
    }

    private void sdkLogin(final WVCallBackContext wVCallBackContext, String str) {
        PreSdkLoginFilter preSdkLoginFilter = AliUserLogin.mPreSdkLoginFilter;
        if (preSdkLoginFilter != null) {
            preSdkLoginFilter.execute(str, new PreSdkLoginFilterCallback() { // from class: com.taobao.login4android.jsbridge.JSBridgeService.5
                @Override // com.ali.user.mobile.filter.PreSdkLoginFilterCallback
                public void onSuccess() {
                    JSBridgeService.this.doWhenReceiveSuccess(wVCallBackContext);
                }

                @Override // com.ali.user.mobile.filter.PreSdkLoginFilterCallback
                public void onFail(int i, Map<String, String> map) {
                    if (wVCallBackContext != null) {
                        WVResult wVResult = new WVResult();
                        wVResult.addData("code", Integer.valueOf(i));
                        wVCallBackContext.error(wVResult);
                    }
                }
            });
            return;
        }
        registerBroadcast(wVCallBackContext, false);
        Bundle bundle = new Bundle();
        bundle.putString(LoginConstants.BROWSER_REF_URL, "jsbridge.sdkLogin");
        try {
            JSONObject jSONObject = new JSONObject(str);
            bundle.putString("source", jSONObject.getString("source"));
            bundle.putString("loginUIType", jSONObject.optString("loginUIType"));
            bundle.putString(UIBaseConstants.LoginPage.PAGE_LOGIN_TYPE, jSONObject.optString(UIBaseConstants.LoginPage.PAGE_LOGIN_TYPE));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        Login.login(true, bundle);
    }

    private void sdkRegister(WVCallBackContext wVCallBackContext) {
        registerBroadcast(wVCallBackContext, true);
        RegistParam registParam = new RegistParam();
        registParam.registSite = DataProviderFactory.getDataProvider().getSite();
        Login.goRegister(registParam);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDestroy() {
        super.onDestroy();
        if (this.mLoginReceiver != null) {
            LoginBroadcastHelper.unregisterLoginReceiver(DataProviderFactory.getApplicationContext(), this.mLoginReceiver);
        }
    }

    private synchronized void miniProgram(final WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "Callback is null");
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                LoginController.getInstance().navByScheme(jSONObject.getString("slaveAppKey"), jSONObject.getString("packageName"), jSONObject.getString("jumpPage"), null, new CommonCallback() { // from class: com.taobao.login4android.jsbridge.JSBridgeService.6
                    @Override // com.ali.user.mobile.model.CommonCallback
                    public void onSuccess() {
                        wVCallBackContext.success();
                    }

                    @Override // com.ali.user.mobile.model.CommonCallback
                    public void onFail(int i, String str2) {
                        WVResult wVResult = new WVResult();
                        wVResult.addData("code", Integer.valueOf(i));
                        wVResult.addData("msg", str2);
                        wVCallBackContext.error(wVResult);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
                setErrorCallback(wVCallBackContext);
            }
        } else {
            setErrorCallback(wVCallBackContext);
        }
    }

    private synchronized void isMemberSDK(WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "Callback is null");
            return;
        }
        if (((UIService) ServiceFactory.getService(UIService.class)).isWebViewActivity(this.mContext)) {
            WVResult wVResult = new WVResult();
            wVResult.setResult("HY_SUCCESS");
            wVCallBackContext.success(wVResult);
        } else {
            WVResult wVResult2 = new WVResult();
            wVResult2.setResult("HY_FAILED");
            wVCallBackContext.error(wVResult2);
        }
    }

    private synchronized void getWuaData(WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "Callback is null");
            return;
        }
        try {
            WUAData wua = SecurityGuardManagerWraper.getWUA();
            WVResult wVResult = new WVResult();
            wVResult.setResult("HY_SUCCESS");
            wVResult.addData("wua", JSON.toJSONString(wua));
            wVCallBackContext.success(wVResult);
        } catch (Exception unused) {
            setErrorCallback(wVCallBackContext);
        }
    }

    private synchronized void closeNaviBar(WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "Callback is null");
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                String str2 = (String) new JSONObject(str).get("hidden");
                if ("1".equals(str2)) {
                    ((UIService) ServiceFactory.getService(UIService.class)).setWebViewTitleBarVisibility(this.mContext, false);
                    wVCallBackContext.success();
                } else if ("0".equals(str2)) {
                    ((UIService) ServiceFactory.getService(UIService.class)).setWebViewTitleBarVisibility(this.mContext, true);
                    wVCallBackContext.success();
                } else {
                    setErrorCallback(wVCallBackContext);
                }
            } catch (Exception unused) {
                setErrorCallback(wVCallBackContext);
            }
        } else {
            setErrorCallback(wVCallBackContext);
        }
    }

    private synchronized void checkLogin(WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            return;
        }
        if (Login.checkSessionValid()) {
            WVResult wVResult = new WVResult();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("isLogin", true);
            } catch (Exception unused) {
            }
            wVResult.setData(jSONObject);
            wVCallBackContext.success(wVResult);
        } else {
            WVResult wVResult2 = new WVResult();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("isLogin", false);
            } catch (Exception unused2) {
            }
            wVResult2.setData(jSONObject2);
            wVCallBackContext.success(wVResult2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void failCallback(WVCallBackContext wVCallBackContext, String str, String str2) {
        WVResult wVResult = new WVResult();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("message", str);
            jSONObject.put("code", str2);
        } catch (Exception unused) {
        }
        wVResult.setData(jSONObject);
        wVResult.setResult("HY_FAILED");
        wVCallBackContext.error(wVResult);
    }

    private synchronized void mockLogin(WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "Callback is null");
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String str2 = (String) jSONObject.opt(SessionConstants.USERNAME);
                String str3 = (String) jSONObject.opt(MUSConstants.PASSWORD);
                Bundle bundle = new Bundle();
                bundle.putBoolean("easylogin2", true);
                bundle.putString(SessionConstants.USERNAME, str2);
                bundle.putString(MUSConstants.PASSWORD, str3);
                Login.login(true, bundle);
            } catch (Exception e) {
                e.printStackTrace();
                setErrorCallback(wVCallBackContext);
            }
        } else {
            setErrorCallback(wVCallBackContext);
        }
    }

    private void setErrorCallback(WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        wVResult.setResult("HY_PARAM_ERR");
        wVCallBackContext.error(wVResult);
    }

    public synchronized void closeWebViewByUrl(WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "Callback is null");
        } else {
            if (!((UIService) ServiceFactory.getService(UIService.class)).finishWebViewActivity(this.mContext)) {
                setErrorCallback(wVCallBackContext);
            }
        }
    }

    public synchronized void openWebViewByUrl(WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            try {
                TLogAdapter.m1844e(this.Tag, "Callback is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                String str2 = (String) new JSONObject(str).get("url");
                UrlParam urlParam = new UrlParam();
                urlParam.scene = "";
                urlParam.url = str2;
                urlParam.site = DataProviderFactory.getDataProvider().getSite();
                ((NavigatorService) ServiceFactory.getService(NavigatorService.class)).openWebViewPage(this.mContext, urlParam);
                WVResult wVResult = new WVResult();
                wVResult.setResult("success !!!");
                wVCallBackContext.success(wVResult);
            } catch (Exception e) {
                e.printStackTrace();
                setErrorCallback(wVCallBackContext);
            }
        } else {
            setErrorCallback(wVCallBackContext);
        }
    }

    public synchronized void getUmid(WVCallBackContext wVCallBackContext, String str) {
        getUMID(wVCallBackContext, str);
    }

    public void getUMID(WVCallBackContext wVCallBackContext, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            WVResult wVResult = new WVResult();
            wVResult.setResult("HY_SUCCESS");
            wVResult.addData("aluUmid", AppInfo.getInstance().getUmidToken());
            wVCallBackContext.success(wVResult);
        } catch (Exception unused) {
            setErrorCallback(wVCallBackContext);
        } catch (Throwable unused2) {
            setErrorCallback(wVCallBackContext);
        }
    }

    public void getAppKey(WVCallBackContext wVCallBackContext, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            WVResult wVResult = new WVResult();
            wVResult.setResult("HY_SUCCESS");
            wVResult.addData("aluAppKey", DataProviderFactory.getDataProvider().getAppkey());
            wVCallBackContext.success(wVResult);
        } catch (Exception unused) {
            setErrorCallback(wVCallBackContext);
        }
    }

    private synchronized void getSDKVersion(WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "Callback is null");
            return;
        }
        try {
            WVResult wVResult = new WVResult();
            wVResult.setResult("HY_SUCCESS");
            wVResult.addData("sdkVersion", AppInfo.getInstance().getSdkVersion());
            wVCallBackContext.success(wVResult);
        } catch (Exception unused) {
            setErrorCallback(wVCallBackContext);
        }
    }

    private synchronized void getAtlasSign(WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "Callback is null");
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                String string = new JSONObject(str).getString("data");
                if (!TextUtils.isEmpty(string) && string.length() < 64) {
                    SSOSecurityService.getInstace(DataProviderFactory.getApplicationContext());
                    String strSign = SSOSecurityService.sign(DataProviderFactory.getDataProvider().getAppkey(), string);
                    if (!TextUtils.isEmpty(strSign)) {
                        WVResult wVResult = new WVResult();
                        wVResult.setResult("HY_SUCCESS");
                        wVResult.addData("signedData", strSign);
                        wVResult.addData("appKey", DataProviderFactory.getDataProvider().getAppkey());
                        wVCallBackContext.success(wVResult);
                        return;
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        setErrorCallback(wVCallBackContext);
    }

    private synchronized void getSign(WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "Callback is null");
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                String string = new JSONObject(str).getString("data");
                String userId = Login.getUserId();
                if (!TextUtils.isEmpty(userId) && !TextUtils.isEmpty(string) && string.length() < 128) {
                    HistoryAccount historyAccountFindHistoryAccount = SecurityGuardManagerWraper.findHistoryAccount(Long.parseLong(userId));
                    String strSign = AlibabaSecurityTokenService.sign(historyAccountFindHistoryAccount.tokenKey, string);
                    if (!TextUtils.isEmpty(strSign)) {
                        WVResult wVResult = new WVResult();
                        wVResult.setResult("HY_SUCCESS");
                        wVResult.addData("signedData", strSign);
                        wVResult.addData("tokenKey", historyAccountFindHistoryAccount.tokenKey);
                        wVCallBackContext.success(wVResult);
                        return;
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        setErrorCallback(wVCallBackContext);
    }

    private synchronized void refreshAlipayCookieWithRemoteBiz(WVCallBackContext wVCallBackContext, String str) {
        refreshThirdCookie(ApiConstants.ApiName.GET_ALIPAY_COOKIES, wVCallBackContext, str);
    }

    private synchronized void refreshThirdCookie(String str, final WVCallBackContext wVCallBackContext, String str2) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "callback is null");
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            setErrorCallback(wVCallBackContext);
            return;
        }
        try {
            new JSONObject(str2);
            RpcRequest rpcRequest = new RpcRequest();
            rpcRequest.API_NAME = str;
            rpcRequest.VERSION = "1.0";
            rpcRequest.NEED_SESSION = true;
            rpcRequest.NEED_ECODE = true;
            rpcRequest.addParam("umidToken", AppInfo.getInstance().getUmidToken());
            rpcRequest.addParam("ext", str2);
            rpcRequest.requestSite = DataProviderFactory.getDataProvider().getSite();
            ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequest, GetThirdCookiesResponseData.class, new RpcRequestCallbackWithCode() { // from class: com.taobao.login4android.jsbridge.JSBridgeService.7
                @Override // com.ali.user.mobile.callback.RpcRequestCallbackWithCode
                public void onSuccess(RpcResponse rpcResponse) {
                    if (rpcResponse == null) {
                        JSBridgeService.this.failCallback(wVCallBackContext, "mtop response=null", BiddingConst.ADN_ID.OTHER);
                        return;
                    }
                    if (!(rpcResponse instanceof GetThirdCookiesResponseData)) {
                        JSBridgeService.this.failCallback(wVCallBackContext, "mtop response=null", BiddingConst.ADN_ID.OTHER);
                        return;
                    }
                    final String[] strArr = ((GetThirdCookiesResponseData) rpcResponse).returnValue;
                    if (strArr == null || strArr.length <= 0) {
                        JSBridgeService.this.failCallback(wVCallBackContext, "mtop response=null", BiddingConst.ADN_ID.OTHER);
                    } else {
                        new CoordinatorWrapper().execute(new AsyncTask<Object, Void, RpcResponse>() { // from class: com.taobao.login4android.jsbridge.JSBridgeService.7.1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // android.os.AsyncTask
                            public RpcResponse doInBackground(Object... objArr) {
                                Login.session.injectExternalCookies(strArr);
                                return null;
                            }

                            @Override // android.os.AsyncTask
                            public void onPostExecute(RpcResponse rpcResponse2) {
                                WVResult wVResult = new WVResult();
                                wVResult.setResult("HY_SUCCESS");
                                wVCallBackContext.success(wVResult);
                            }
                        }, new Object[0]);
                    }
                }

                @Override // com.ali.user.mobile.callback.RpcRequestCallbackWithCode
                public void onSystemError(String str3, RpcResponse rpcResponse) {
                    JSBridgeService.this.failCallback(wVCallBackContext, str3, BiddingConst.ADN_ID.OTHER);
                }

                @Override // com.ali.user.mobile.callback.RpcRequestCallbackWithCode
                public void onError(String str3, RpcResponse rpcResponse) {
                    String strValueOf;
                    if (rpcResponse == null) {
                        strValueOf = BiddingConst.ADN_ID.OTHER;
                    } else {
                        strValueOf = String.valueOf(rpcResponse.code);
                    }
                    JSBridgeService.this.failCallback(wVCallBackContext, str3, strValueOf);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            setErrorCallback(wVCallBackContext);
        }
    }

    private synchronized void getLoginFrom(WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "Callback is null");
            return;
        }
        try {
            String loginFrom = LoginFrom.getLoginFrom();
            WVResult wVResult = new WVResult();
            wVResult.setResult("HY_SUCCESS");
            wVResult.addData("loginEntrance", loginFrom);
            wVResult.addData("isLogin", Boolean.valueOf(Login.checkSessionValid()));
            wVResult.addData("hasLoginToken", Boolean.valueOf(!TextUtils.isEmpty(Login.getLoginToken())));
            if (!Login.checkSessionValid() && TextUtils.isEmpty(Login.getLoginToken())) {
                wVResult.addData("isNew", Boolean.TRUE);
            } else {
                wVResult.addData("isNew", Boolean.FALSE);
            }
            wVCallBackContext.success(wVResult);
        } catch (Exception unused) {
            setErrorCallback(wVCallBackContext);
        }
    }

    private synchronized void toggleBiometrics(WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "Callback is null");
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                if ("1".equals((String) new JSONObject(str).get("action"))) {
                    FingerprintLoginServiceImpl.getInstance().openFingerprintLoginSet();
                } else {
                    FingerprintLoginServiceImpl.getInstance().closeFingerprintLoginSet();
                }
                WVResult wVResult = new WVResult();
                wVResult.setResult("HY_SUCCESS");
                wVCallBackContext.success(wVResult);
            } catch (Throwable unused) {
                setErrorCallback(wVCallBackContext);
            }
        } else {
            setErrorCallback(wVCallBackContext);
        }
    }

    private synchronized void isBiometricsOpen(WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "Callback is null");
            return;
        }
        WVResult wVResult = new WVResult();
        wVResult.setResult("HY_SUCCESS");
        wVResult.addData("enabled", String.valueOf(FingerprintLoginServiceImpl.getInstance().isFingerprintLoginOpen()));
        wVCallBackContext.success(wVResult);
    }

    private synchronized void isBiometricsSupport(WVCallBackContext wVCallBackContext, String str) {
        if (wVCallBackContext == null) {
            TLogAdapter.m1844e(this.Tag, "Callback is null");
            return;
        }
        WVResult wVResult = new WVResult();
        wVResult.setResult("HY_SUCCESS");
        wVResult.addData("supported", String.valueOf(FingerprintLoginServiceImpl.getInstance().isFingerprintLoginSetable()));
        wVCallBackContext.success(wVResult);
    }
}
