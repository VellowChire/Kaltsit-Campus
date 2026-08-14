package com.ali.user.mobile.webview;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.taobao.windvane.extra.p001uc.WVUCWebChromeClient;
import android.taobao.windvane.extra.p001uc.WVUCWebViewClient;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.util.EnvUtil;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.webkit.ValueCallback;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.app.init.Debuggable;
import com.ali.user.mobile.base.UIBaseConstants;
import com.ali.user.mobile.base.helper.BroadCastHelper;
import com.ali.user.mobile.base.p020ui.BaseActivity;
import com.ali.user.mobile.callback.LoginTasksCallback;
import com.ali.user.mobile.common.api.AliUserLogin;
import com.ali.user.mobile.common.api.LoginApprearanceExtensions;
import com.ali.user.mobile.coordinator.CoordinatorWrapper;
import com.ali.user.mobile.eventbus.EventBus;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.ali.user.mobile.exception.LoginException;
import com.ali.user.mobile.filter.LoginFilterCallback;
import com.ali.user.mobile.log.ApiReferer;
import com.ali.user.mobile.log.AppMonitorAdapter;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.LoginApi;
import com.ali.user.mobile.login.action.LoginResActions;
import com.ali.user.mobile.login.model.LoginConstant;
import com.ali.user.mobile.login.p022ui.UserLoginActivity;
import com.ali.user.mobile.model.LoginBaseParam;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.TokenType;
import com.ali.user.mobile.model.UrlParam;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.p025ui.WebConstant;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.ali.user.mobile.service.NavigatorService;
import com.ali.user.mobile.service.ServiceFactory;
import com.ali.user.mobile.utils.BundleUtil;
import com.ali.user.mobile.utils.ResourceUtil;
import com.ali.user.mobile.utils.StringUtil;
import com.ali.user.mobile.verify.impl.VerifyServiceImpl;
import com.ali.user.mobile.verify.model.VerifyParam;
import com.ali.user.mobile.verify.model.VerifyTokenConsumedResponse;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baidu.mobads.sdk.internal.C5750cb;
import com.beizi.fusion.BeiZiBiddingConstant;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.p1574uc.webview.export.JsPromptResult;
import com.p1574uc.webview.export.JsResult;
import com.p1574uc.webview.export.WebView;
import com.p1580ut.mini.UTAnalytics;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.login4android.biz.unifysso.UnifySsoLogin;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.login4android.config.LoginSwitch;
import com.taobao.login4android.constants.LoginConstants;
import com.taobao.login4android.constants.LoginSceneConstants;
import com.taobao.login4android.constants.LoginStatus;
import com.taobao.login4android.session.SessionManager;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class WebViewActivity extends BaseActivity {
    public static final String PAGE_NAME = "Page_LoginH5";
    public static final String TAG = "login.web";
    protected static final String WINDVANECLOSEALL = "aliusersdkwindvane=closeAll";
    protected String eventName;
    protected RelativeLayout mAPRelativeLayout;
    private String mHelpUrl;
    protected String mIVScene;
    protected String mLoginId;
    protected String mLoginType;
    protected String mNativeLoginType;
    protected String mOriginalLoginParam;
    protected ProgressBar mProgressBar;
    protected int mRequestCode;
    protected String mSNSTrustLoginToken;
    protected String mScene;
    protected String mSecurityId;
    protected int mSite;
    protected String mToken;
    protected String mTokenType;
    protected String mUrl;
    protected String mUserId;
    protected LoginWebView mWebView;
    protected boolean needCancelBroadcast;
    private LoginParam ssoLoginParam;
    public boolean allowReadTitle = true;
    protected boolean isWebviewAlive = true;
    protected boolean isLoginPost = false;
    protected boolean skipLogin = false;
    protected boolean loadFinishedOnce = false;
    private boolean isShowHelpMenu = false;
    private boolean isShowSkipMenu = false;
    private final int SKIP_MENU_ITEM_ID = 257;

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity
    public boolean needToolbar() {
        return true;
    }

    public void onWebViewReceivedError(int i, String str, String str2) {
    }

    public static Intent getCallingIntent(Activity activity, UrlParam urlParam) {
        Intent intent = new Intent(activity, (Class<?>) WebViewActivity.class);
        if (urlParam != null && urlParam.isTransparent) {
            intent = new Intent(activity, (Class<?>) TransparentWebViewActivity.class);
        }
        intent.putExtra(WebConstant.WEBURL, urlParam.url);
        LoginBaseParam loginBaseParam = urlParam.loginParam;
        if (loginBaseParam != null) {
            intent.putExtra(WebConstant.WEB_NATIVE_LOGIN_TYPE, loginBaseParam.nativeLoginType);
            intent.putExtra(WebConstant.WEB_SNS_TRUST_LOGIN_TOKEN, urlParam.loginParam.snsTrustLoginToken);
            intent.putExtra(WebConstant.WEB_LOGIN_TOKEN_TYPE, urlParam.loginParam.tokenType);
            intent.putExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, JSON.toJSONString(urlParam.loginParam));
            intent.putExtra(WebConstant.WEB_CANCEL_BROADCAST, urlParam.loginParam.sendLoginFailWhenWebviewCancel);
        }
        intent.putExtra("scene", urlParam.scene);
        intent.putExtra("token", urlParam.token);
        String str = urlParam.loginId;
        if (str != null) {
            intent.putExtra(WebConstant.WEB_LOGIN_ID, str);
        } else {
            LoginBaseParam loginBaseParam2 = urlParam.loginParam;
            if (loginBaseParam2 != null && !TextUtils.isEmpty(loginBaseParam2.loginId)) {
                intent.putExtra(WebConstant.WEB_LOGIN_ID, urlParam.loginParam.loginId);
            }
        }
        intent.putExtra("site", urlParam.site);
        intent.putExtra(WebConstant.WEB_ALLOW_TITLE, urlParam.needTitle);
        return intent;
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        LoginParam loginParam;
        try {
            Intent intent = getIntent();
            this.mToken = intent.getStringExtra("token");
            this.mTokenType = intent.getStringExtra(WebConstant.WEB_LOGIN_TOKEN_TYPE);
            this.mUrl = intent.getStringExtra(WebConstant.WEBURL);
            this.mSecurityId = intent.getStringExtra("securityId");
            this.mLoginId = intent.getStringExtra(WebConstant.WEB_LOGIN_ID);
            String stringExtra = intent.getStringExtra("scene");
            this.mScene = stringExtra;
            if (stringExtra == null) {
                this.mScene = "";
            }
            this.mNativeLoginType = intent.getStringExtra(WebConstant.WEB_NATIVE_LOGIN_TYPE);
            this.mSNSTrustLoginToken = intent.getStringExtra(WebConstant.WEB_SNS_TRUST_LOGIN_TOKEN);
            this.mSite = intent.getIntExtra("site", DataProviderFactory.getDataProvider().getSite());
            this.mTokenType = intent.getStringExtra(WebConstant.WEB_LOGIN_TOKEN_TYPE);
            this.mIVScene = intent.getStringExtra(WebConstant.WEB_IV_SCENE);
            this.mUserId = intent.getStringExtra(WebConstant.WEB_IV_USERID);
            this.eventName = intent.getStringExtra("eventName");
            this.mOriginalLoginParam = intent.getStringExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM);
            JSONObject object = JSON.parseObject(intent.getStringExtra("ext"));
            if (object != null && object.containsKey(WebConstant.SHOW_SKIP_MENU)) {
                this.isShowSkipMenu = ((Boolean) object.get(WebConstant.SHOW_SKIP_MENU)).booleanValue();
            }
            if (object != null && object.containsKey(WebConstant.SKIP_LOGIN)) {
                this.skipLogin = ((Boolean) object.get(WebConstant.SKIP_LOGIN)).booleanValue();
            }
            this.needCancelBroadcast = getIntent().getBooleanExtra(WebConstant.WEB_CANCEL_BROADCAST, false);
            this.mRequestCode = intent.getIntExtra("requestCode", 0);
            this.isLoginPost = intent.getBooleanExtra(WebConstant.WEB_POST_LOGIN, false);
            if (!TextUtils.isEmpty(this.mOriginalLoginParam) && (loginParam = (LoginParam) JSON.parseObject(this.mOriginalLoginParam, LoginParam.class)) != null) {
                String loginTypeByTraceId = UTConstant.getLoginTypeByTraceId(loginParam.sdkTraceId + "");
                if (TextUtils.isEmpty(loginTypeByTraceId)) {
                    loginTypeByTraceId = UTConstant.getLoginTypeByTokenType(loginParam.tokenType);
                }
                if (!TextUtils.isEmpty(loginTypeByTraceId)) {
                    Properties properties = new Properties();
                    properties.setProperty("monitor", "T");
                    properties.setProperty("h5_code", loginParam.errorCode + "");
                    properties.setProperty("h5_scene", this.mScene + "");
                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstant.CustomEvent.UT_LOGIN_TO_H5_COMMIT, "", loginTypeByTraceId, properties);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        registerPlugin();
        initDataFromIntent();
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        initDataFromIntent();
        loadUrl(this.mUrl);
    }

    public void registerPlugin() {
        WVPluginManager.registerPlugin("Verify", SecurityGuardBridge.class);
    }

    private void initDataFromIntent() {
        try {
            LoginParam loginParam = (LoginParam) getIntent().getSerializableExtra("loginParam");
            this.ssoLoginParam = loginParam;
            if (loginParam != null) {
                this.mOriginalLoginParam = JSON.toJSONString(loginParam);
                String loginTypeByTraceId = UTConstant.getLoginTypeByTraceId(this.ssoLoginParam.sdkTraceId + "");
                if (TextUtils.isEmpty(loginTypeByTraceId)) {
                    loginTypeByTraceId = UTConstant.getLoginTypeByTokenType(this.ssoLoginParam.tokenType);
                }
                if (TextUtils.isEmpty(loginTypeByTraceId)) {
                    return;
                }
                Properties properties = new Properties();
                properties.setProperty("monitor", "T");
                properties.setProperty("h5_code", this.ssoLoginParam.errorCode + "");
                properties.setProperty("h5_scene", this.mScene + "");
                UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstant.CustomEvent.UT_LOGIN_TO_H5_COMMIT, "", loginTypeByTraceId, properties);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity
    public int getLayoutContent() {
        return C2956R.layout.aliuser_activity_webview;
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity
    public void initViews() {
        this.mAPRelativeLayout = (RelativeLayout) findViewById(C2956R.id.aliuser_id_webview);
        this.mProgressBar = (ProgressBar) findViewById(C2956R.id.aliuser_web_progress_bar);
        try {
            createWebView();
            init();
        } catch (Throwable th) {
            th.printStackTrace();
            if (!TextUtils.isEmpty(this.eventName)) {
                HashMap map = new HashMap();
                map.put("result", EventBusEnum.ResultType.RESULT_CANCEL);
                EventBus.getDefault().sendEvent(this.eventName, map);
            }
            finish();
        }
    }

    public void createWebView() {
        this.mWebView = new LoginWebView(this);
        this.mWebView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
    }

    @SuppressLint({"SetJavaScriptEnabled", "NewApi"})
    public void init() {
        this.mAPRelativeLayout.addView(this.mWebView);
        this.mWebView.init();
        setWebChromClient();
        setWebViewClient();
        loadUrl(this.mUrl);
    }

    public void loadUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TLogAdapter.m1843d(TAG, "load url=" + str);
        this.mWebView.loadUrl(str);
    }

    public static class LoginWebChromeClient extends WVUCWebChromeClient {
        private static final String KEY_CANCEL;
        private static final String KEY_CONFIRM;
        private static final String KEY_FROM;
        WeakReference<WebViewActivity> reference;

        public LoginWebChromeClient(WebViewActivity webViewActivity) {
            super(webViewActivity);
            this.reference = new WeakReference<>(webViewActivity);
        }

        @Override // android.taobao.windvane.extra.p001uc.WVUCWebChromeClient, com.p1574uc.webview.export.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            WebViewActivity webViewActivity = this.reference.get();
            if (webViewActivity != null && webViewActivity.allowReadTitle && webViewActivity.getSupportActionBar() != null) {
                try {
                    webViewActivity.getSupportActionBar().setTitle(str);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            super.onReceivedTitle(webView, str);
        }

        @Override // android.taobao.windvane.extra.p001uc.WVUCWebChromeClient, com.p1574uc.webview.export.WebChromeClient
        public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            try {
                return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
            } catch (Throwable unused) {
                return false;
            }
        }

        static {
            KEY_FROM = EnvUtil.isCN() ? "来自于：" : "From: ";
            KEY_CONFIRM = EnvUtil.isCN() ? "确定" : C5750cb.f21390k;
            KEY_CANCEL = EnvUtil.isCN() ? "取消" : "Cancel";
        }

        @Override // android.taobao.windvane.extra.p001uc.WVUCWebChromeClient, com.p1574uc.webview.export.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, final JsResult jsResult) {
            if ((webView.getContext() instanceof Activity) && ((Activity) webView.getContext()).isFinishing()) {
                jsResult.confirm();
                return true;
            }
            try {
                AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper((Activity) webView.getContext(), R.style.Theme.Holo.Light.Dialog));
                builder.setTitle(KEY_FROM + Uri.parse(str).getHost()).setMessage(str2).setPositiveButton(KEY_CONFIRM, new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.webview.WebViewActivity.LoginWebChromeClient.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        jsResult.confirm();
                    }
                });
                builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.ali.user.mobile.webview.WebViewActivity.LoginWebChromeClient.2
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialogInterface) {
                        jsResult.cancel();
                    }
                });
                AlertDialog alertDialogCreate = builder.create();
                alertDialogCreate.setCanceledOnTouchOutside(false);
                alertDialogCreate.show();
            } catch (Throwable th) {
                TaoLog.m19e(WebViewActivity.TAG, th.getMessage());
                jsResult.confirm();
            }
            return true;
        }
    }

    public static class MyLoginWebViewClient extends LoginWebViewClient {
        WeakReference<WebViewActivity> reference;

        public MyLoginWebViewClient(WebViewActivity webViewActivity) {
            super(webViewActivity);
            this.reference = new WeakReference<>(webViewActivity);
        }

        @Override // com.ali.user.mobile.webview.LoginWebViewClient
        public boolean overrideUrlLoading(WebView webView, String str) {
            WebViewActivity webViewActivity = this.reference.get();
            if (webViewActivity != null) {
                return webViewActivity.overrideUrlLoading(webView, str);
            }
            return false;
        }

        @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            ProgressBar progressBar;
            WebViewActivity webViewActivity = this.reference.get();
            if (webViewActivity != null && (progressBar = webViewActivity.mProgressBar) != null) {
                progressBar.setVisibility(8);
                webViewActivity.loadFinishedOnce = true;
            }
            super.onPageFinished(webView, str);
        }

        @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            WebViewActivity webViewActivity = this.reference.get();
            if (webViewActivity != null) {
                webViewActivity.onWebViewReceivedError(i, str, str2);
            }
        }
    }

    public void setWebViewClient() {
        try {
            this.mWebView.setWebViewClient(new MyLoginWebViewClient(this));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setWebChromClient() {
        this.mWebView.setWebChromeClient(new LoginWebChromeClient(this));
    }

    @SuppressLint({"NewApi"})
    public boolean overrideUrlLoading(WebView webView, String str) {
        LoginFilterCallback loginFilterCallback;
        if (Debuggable.isDebug()) {
            TLogAdapter.m1843d(TAG, "override url=" + str);
        }
        Uri uri = Uri.parse(str);
        Bundle bundleSerialBundle = BundleUtil.serialBundle(uri.getQuery());
        if (bundleSerialBundle == null) {
            bundleSerialBundle = new Bundle();
        }
        bundleSerialBundle.putInt("site", this.mSite);
        String string = bundleSerialBundle.getString("havana_mobile_reg_otherWebView");
        boolean zStartsWith = str.startsWith(WVUCWebViewClient.SCHEME_SMS);
        String str2 = PAGE_NAME;
        if (zStartsWith) {
            UserTrackAdapter.sendUT(PAGE_NAME, "SMS");
            try {
                startActivity(new Intent("android.intent.action.SENDTO", Uri.parse(str)));
            } catch (Exception unused) {
                TLogAdapter.m1844e("WebViewActivity", "sms exception" + str);
            }
            return true;
        }
        if (StringUtil.checkWebviewBridge(str)) {
            if (!TextUtils.isEmpty(this.mSecurityId)) {
                bundleSerialBundle.putString("securityId", this.mSecurityId);
            }
            String string2 = bundleSerialBundle.getString("action");
            String string3 = bundleSerialBundle.getString("loginId");
            String string4 = bundleSerialBundle.getString("token");
            String str3 = "scene";
            String string5 = bundleSerialBundle.getString("scene");
            String string6 = bundleSerialBundle.getString("actionType");
            String string7 = bundleSerialBundle.getString("mergedAccount");
            if ("open_password_logincheck".equals(string6)) {
                goLogin(string3, bundleSerialBundle.getString("havana_iv_token"), null, true, "open_password_logincheck", uri.getQuery(), false, true, false, this.mTokenType);
                return true;
            }
            if (TextUtils.isEmpty(string2) || "quit".equals(string2) || "close".equals(string2)) {
                if (this.isLoginPost && (loginFilterCallback = LoginPostHandler.sCallback) != null) {
                    loginFilterCallback.onSuccess();
                    LoginPostHandler.sCallback = null;
                    UserTrackAdapter.sendUT("QuitPostUrl");
                    finish();
                    return true;
                }
                try {
                    if (TextUtils.isEmpty(this.mOriginalLoginParam)) {
                        str3 = "";
                        UserTrackAdapter.sendUT(PAGE_NAME, UTConstant.CustomEvent.UT_LOGIN_TO_H5_QUIT);
                    } else {
                        LoginParam loginParam = (LoginParam) JSON.parseObject(this.mOriginalLoginParam, LoginParam.class);
                        if (loginParam == null) {
                            str3 = "";
                        } else {
                            Properties properties = new Properties();
                            StringBuilder sb = new StringBuilder();
                            sb.append(loginParam.sdkTraceId);
                            str3 = "";
                            sb.append(str3);
                            properties.setProperty("sdkTraceId", sb.toString());
                            if (!TextUtils.isEmpty(loginParam.utPageName)) {
                                str2 = loginParam.utPageName;
                            }
                            UserTrackAdapter.sendUT(str2, UTConstant.CustomEvent.UT_LOGIN_TO_H5_QUIT, properties);
                        }
                    }
                } catch (Exception unused2) {
                }
                boolean z = LoginSwitch.getSwitch(LoginSwitch.ENABLE_WEBVIEW_QUIT_DIRECTLY, "true");
                if (this.ssoLoginParam == null) {
                    Intent intent = new Intent(LoginResActions.WEB_ACTIVITY_RESULT);
                    intent.putExtras(bundleSerialBundle);
                    BroadCastHelper.sendLocalBroadCast(intent);
                    bundleSerialBundle.putSerializable("loginParam", this.ssoLoginParam);
                    setResult(258, getIntent().putExtras(bundleSerialBundle));
                    finish();
                } else if (z && "quit".equals(string2)) {
                    finish();
                } else {
                    goLogin(str3, true, false, this.ssoLoginParam);
                    return true;
                }
                return true;
            }
            if ("relogin".equals(string2)) {
                UserTrackAdapter.sendUT(PAGE_NAME, "LoginH5_Relogin");
                bundleSerialBundle.putString(ApiConstants.ApiField.H5_QUERY_STRING, uri.getQuery());
                setResult(257, getIntent().putExtras(bundleSerialBundle));
                finish();
                return true;
            }
            if ("mobile_confirm_login".equals(string2)) {
                UserTrackAdapter.sendUT(PAGE_NAME, "LoginH5_MobileConfirmLogin");
                goLogin((TextUtils.isEmpty(string3) || string3.equals("null")) ? this.mLoginId : string3, string4, this.mLoginType, true, "1014", null, false, true, false, this.mTokenType);
                return true;
            }
            if (ApiConstants.ApiField.TRUST_LOGIN.equals(string2)) {
                loginHit(UTConstant.CustomEvent.UT_LOGIN_TO_H5_TRUST_LOGIN, UTConstant.CustomEvent.UT_LOGIN_TO_H5_SUCCESS, ApiConstants.ApiField.TRUST_LOGIN);
                if (this.skipLogin && TextUtils.equals(this.mScene, LoginSceneConstants.SCENE_CHANGEPASSWORD)) {
                    Intent intent2 = new Intent(LoginResActions.WEB_ACTIVITY_RESULT);
                    Bundle bundle = new Bundle();
                    bundle.putString("bizType", LoginSceneConstants.SCENE_CHANGEPASSWORD);
                    bundle.putString("isSuc", "true");
                    intent2.putExtras(bundle);
                    BroadCastHelper.sendLocalBroadCast(intent2);
                    finish();
                    return true;
                }
                String str4 = (TextUtils.isEmpty(string3) || string3.equals("null")) ? this.mLoginId : string3;
                String str5 = TextUtils.isEmpty(string5) ? this.mScene : string5;
                if ("true".equals(string7)) {
                    BroadCastHelper.sendBroadcast(LoginAction.NOTIFY_ACCOUNT_MERGERED_SUCCESS);
                    this.mTokenType = TokenType.MERGE_ACCOUNT;
                } else {
                    BroadCastHelper.sendBroadcast(LoginAction.NOTIFY_FOUND_PASSWORD_SUCCESS);
                }
                goLogin(str4, string4, this.mLoginType, true, true, str5, null, false, true, false, this.mTokenType);
                return true;
            }
            if (TextUtils.equals("continueLogin", string2)) {
                loginHit(UTConstant.CustomEvent.UT_LOGIN_TO_H5_CONTINUE_LOGIN, UTConstant.CustomEvent.UT_LOGIN_TO_H5_SUCCESS, "continueLogin");
                goLogin(this.mLoginId, this.mToken, this.mLoginType, true, true, this.mScene, uri.getQuery(), false, true, false, this.mTokenType);
                return true;
            }
            if (TextUtils.equals("passIVToken", string2)) {
                UserTrackAdapter.sendUT(PAGE_NAME, "LoginH5_passIVToken");
                String string8 = bundleSerialBundle.getString("havana_iv_token");
                HashMap map = new HashMap();
                map.put("token", string8);
                map.put("scene", string5);
                BroadCastHelper.sendBroadcast(LoginAction.NOTIFY_IV_SUCCESS, false, 0, "", (Map<String, String>) map, "");
                finish();
                return true;
            }
            if (TextUtils.equals("consumeIVToken", string2)) {
                VerifyParam verifyParam = new VerifyParam();
                verifyParam.userId = this.mUserId;
                verifyParam.actionType = this.mIVScene;
                verifyParam.ivToken = bundleSerialBundle.getString("havana_iv_token");
                verifyParam.fromSite = DataProviderFactory.getDataProvider().getSite();
                goConsumeIV(verifyParam);
                return true;
            }
            if (TextUtils.equals("testAccountSso", string2)) {
                UnifySsoLogin.tokenLogin(DataProviderFactory.getDataProvider().getSite(), string4, SessionManager.getInstance(DataProviderFactory.getApplicationContext()));
                finish();
                return true;
            }
            if (TextUtils.equals("unityTrustLogin", string2)) {
                loginHit(UTConstant.CustomEvent.UT_LOGIN_TO_H5_CONTINUE_LOGIN, UTConstant.CustomEvent.UT_LOGIN_TO_H5_SUCCESS, "unityTrustLogin");
                UnifySsoLogin.tokenLogin(DataProviderFactory.getDataProvider().getSite(), string4, SessionManager.getInstance(DataProviderFactory.getApplicationContext()));
                finish();
                return true;
            }
            if ("loginAfterRegister".equals(string2)) {
                AppMonitorAdapter.commitSuccess("Page_Member_Register", "Register_Result_AutoLogin");
                finish();
                goLogin(string3, bundleSerialBundle.getString("token"), "", true, BeiZiBiddingConstant.Adn.ADN_GDT, null, true, false, false, UTConstant.CustomEvent.UT_TYPE_SMS_LOGIN_TO_REG);
                return true;
            }
            if ("h5_fingerprint_open".equals(string2)) {
                return sendTokenBack(bundleSerialBundle.getString("havana_iv_token"));
            }
            if ("jumpToLoginPage".equals(string2)) {
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean(LoginConstant.LAUNCH_PASS_GUIDE_FRAGMENT, true);
                bundle2.putBoolean(LoginConstant.FORCE_NORMAL_MODE, true);
                ((NavigatorService) ServiceFactory.getService(NavigatorService.class)).openLoginPage(DataProviderFactory.getApplicationContext(), ApiReferer.generateApiReferer(), bundle2);
                return true;
            }
            if (!"switchAccount".equals(string2)) {
                return false;
            }
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean(LoginConstant.LAUNCH_PASS_GUIDE_FRAGMENT, true);
            bundle3.putBoolean(LoginConstant.FORCE_NORMAL_MODE, true);
            bundle3.putString(UIBaseConstants.LoginPage.PAGE_LOGIN_TYPE, UIBaseConstants.LoginPage.PAGE_RECOMMEND_LOGIN);
            ((NavigatorService) ServiceFactory.getService(NavigatorService.class)).openLoginPage(DataProviderFactory.getApplicationContext(), ApiReferer.generateApiReferer(), bundle3);
            finish();
            return true;
        }
        if (isProtocalUrl(str)) {
            Intent intent3 = new Intent();
            intent3.setClass(this, HtmlActivity.class);
            intent3.putExtra(WebConstant.WEBURL, str);
            startActivity(intent3);
            return true;
        }
        if (string != null && "true".equals(string)) {
            Intent intent4 = new Intent();
            intent4.setClass(this, HtmlActivity.class);
            intent4.putExtra(WebConstant.WEBURL, str);
            startActivity(intent4);
            return true;
        }
        if (!str.contains(WINDVANECLOSEALL)) {
            return false;
        }
        finish();
        return true;
    }

    public boolean sendTokenBack(String str) {
        try {
            if (!TextUtils.isEmpty(this.eventName)) {
                HashMap map = new HashMap();
                map.put("token", str);
                map.put("result", "success");
                EventBus.getDefault().sendEvent(this.eventName, map);
            }
            finish();
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    private void loginHit(String str, String str2, String str3) {
        LoginParam loginParam;
        try {
            if (TextUtils.isEmpty(this.mOriginalLoginParam) || (loginParam = (LoginParam) JSON.parseObject(this.mOriginalLoginParam, LoginParam.class)) == null) {
                return;
            }
            Properties properties = new Properties();
            properties.setProperty("sdkTraceId", loginParam.sdkTraceId + "");
            UserTrackAdapter.sendUT(TextUtils.isEmpty(loginParam.utPageName) ? PAGE_NAME : loginParam.utPageName, str, properties);
            String loginTypeByTraceId = UTConstant.getLoginTypeByTraceId(loginParam.sdkTraceId + "");
            if (TextUtils.isEmpty(loginTypeByTraceId)) {
                loginTypeByTraceId = UTConstant.getLoginTypeByTokenType(loginParam.tokenType);
            }
            if (TextUtils.isEmpty(loginTypeByTraceId)) {
                return;
            }
            Properties properties2 = new Properties();
            properties2.setProperty("monitor", "T");
            properties2.setProperty("scene", str3 + "");
            properties2.setProperty("h5_code", loginParam.errorCode + "");
            properties2.setProperty("h5_scene", this.mScene + "");
            UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, str2, "", loginTypeByTraceId, properties2);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == 720) {
            loadUrl(intent.getStringExtra("windvane"));
        } else if (i2 == 721) {
            finish();
        } else {
            LoginWebView loginWebView = this.mWebView;
            if (loginWebView != null) {
                loginWebView.onActivityResult(i, i2, intent);
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    public void cancleOperation() {
        LoginFilterCallback loginFilterCallback;
        LoginParam loginParam;
        if (onPanelKeyDown()) {
            return;
        }
        if (isProtocalUrl(this.mWebView.getUrl())) {
            if (this.mWebView.canGoBack()) {
                this.mWebView.goBack();
                return;
            } else {
                finish();
                return;
            }
        }
        setResult(0);
        sendCancelBroadcast();
        if (!TextUtils.isEmpty(this.eventName)) {
            HashMap map = new HashMap();
            map.put("result", EventBusEnum.ResultType.RESULT_CANCEL);
            EventBus.getDefault().sendEvent(this.eventName, map);
        }
        if (!TextUtils.isEmpty(this.mOriginalLoginParam) && (loginParam = (LoginParam) JSON.parseObject(this.mOriginalLoginParam, LoginParam.class)) != null) {
            String str = loginParam.sdkTraceId + "";
            String loginTypeByTraceId = UTConstant.getLoginTypeByTraceId(str);
            if (TextUtils.isEmpty(loginTypeByTraceId)) {
                loginTypeByTraceId = UTConstant.getLoginTypeByTokenType(loginParam.tokenType);
            }
            if (!TextUtils.isEmpty(loginTypeByTraceId)) {
                Properties properties = new Properties();
                properties.setProperty("sdkTraceId", str + "");
                properties.setProperty("monitor", "T");
                properties.setProperty("site", loginParam.site + "");
                UserTrackAdapter.sendUT(TextUtils.isEmpty(loginParam.utPageName) ? PAGE_NAME : loginParam.utPageName, UTConstant.CustomEvent.UT_SINGLE_LOGIN_CANCEL, "", loginTypeByTraceId, properties);
                properties.setProperty("h5_code", loginParam.errorCode + "");
                properties.setProperty("h5_scene", this.mScene + "");
                UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, UTConstant.CustomEvent.UT_LOGIN_TO_H5_CANCEL, "", loginTypeByTraceId, properties);
            }
        }
        if (this.isLoginPost && (loginFilterCallback = LoginPostHandler.sCallback) != null) {
            loginFilterCallback.onSuccess();
            LoginPostHandler.sCallback = null;
            UserTrackAdapter.sendUT("UserCancelPostUrl");
        }
        finish();
    }

    public void sendCancelBroadcast() {
        if (!TextUtils.isEmpty(this.mIVScene)) {
            BroadCastHelper.sendBroadcast(LoginAction.NOTIFY_IV_FAIL, false, -5, LoginConstant.FETCH_IV_FAIL_CANCEL, "");
            return;
        }
        Intent intent = new Intent(LoginResActions.WEB_ACTIVITY_CANCEL);
        intent.putExtra(LoginConstants.H5_SEND_CANCEL_BROADCAST, this.needCancelBroadcast);
        BroadCastHelper.sendLocalBroadCast(intent);
    }

    public boolean onPanelKeyDown() {
        LoginWebView loginWebView = this.mWebView;
        if (loginWebView == null) {
            return false;
        }
        if (this.isHookNativeBack && !this.isHookNativeBackByJs) {
            loginWebView.evaluateJavascript("(function() {if(typeof(_windvane_backControl)!=='undefined') return _windvane_backControl(); else return 'false';})()", new ValueCallback<String>() { // from class: com.ali.user.mobile.webview.WebViewActivity.1
                @Override // android.webkit.ValueCallback
                public void onReceiveValue(String str) {
                    if (WebViewActivity.this.mWebView == null) {
                        return;
                    }
                    if (!TextUtils.isEmpty(str) && (!"false".equals(str.replace("\"", "").replace(DXBindingXConstant.SINGLE_QUOTE, "")))) {
                        WebViewActivity.this.mWebView.getWVCallBackContext().fireEvent("wvBackClickEvent", "{}");
                        return;
                    }
                    try {
                        Runtime.getRuntime().exec("input keyevent 4");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    WebViewActivity.this.isHookNativeBackByJs = true;
                }
            });
            return true;
        }
        this.isHookNativeBackByJs = false;
        loginWebView.getWVCallBackContext().fireEvent("WV.Event.Key.Back", "{}");
        return false;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        cancleOperation();
    }

    private boolean isProtocalUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http://ab.alipay.com/agreement/contract.htm") || str.startsWith("http://www.taobao.com/go/chn/member/agreement.php") || str.startsWith("https://rule.alibaba.com/rule/detail/2042.htm") || str.startsWith("https://render.alipay.com/p/f/fd-j1m1vl4o/index.html") || str.startsWith("https://render.alipay.com/p/f/fd-jm7jym6r/alipay/multi-agreement.html") || str.startsWith("https://terms.alicdn.com/legal-agreement/terms") || str.contains("agreement");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            cancleOperation();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.isWebviewAlive) {
            try {
                this.mAPRelativeLayout.removeView(this.mWebView);
                this.mWebView.removeAllViews();
                this.mWebView.setVisibility(8);
                this.mWebView.destroy();
            } finally {
                try {
                } finally {
                }
            }
        }
        if (LoginSwitch.getSwitch("reset_in_destroy", "false")) {
            LoginStatus.resetLoginFlag();
        }
        WVPluginManager.unregisterPlugin("Verify");
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        UTAnalytics.getInstance().getDefaultTracker().pageDisAppear(this);
        LoginWebView loginWebView = this.mWebView;
        if (loginWebView != null) {
            loginWebView.onPause();
        }
        super.onPause();
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        UTAnalytics.getInstance().getDefaultTracker().updatePageName(this, PAGE_NAME);
        LoginWebView loginWebView = this.mWebView;
        if (loginWebView != null) {
            loginWebView.onResume();
        }
        super.onResume();
    }

    public void goLogin(String str, String str2, String str3, boolean z, String str4, String str5, boolean z2, boolean z3, boolean z4, String str6) {
        goLogin(str2, false, z, z2, getLoginParam(str, str2, str3, str4, str5, z2, z3, str6));
    }

    public void goLogin(String str, String str2, String str3, boolean z, boolean z2, String str4, String str5, boolean z3, boolean z4, boolean z5, String str6) {
        goLogin(str2, z, z2, z3, getLoginParam(str, str2, str3, str4, str5, z3, z4, str6));
    }

    public void goLogin(String str, boolean z, boolean z2, LoginParam loginParam) {
        goLogin(str, false, z, z2, loginParam);
    }

    public void goLogin(String str, boolean z, final boolean z2, boolean z3, LoginParam loginParam) {
        try {
            if (!TextUtils.isEmpty(this.mOriginalLoginParam)) {
                LoginParam loginParam2 = (LoginParam) JSON.parseObject(this.mOriginalLoginParam, LoginParam.class);
                loginParam.utPageName = loginParam2.utPageName;
                loginParam.spm = loginParam2.spm;
                loginParam.loginSourceType = loginParam2.loginSourceType;
                loginParam.sdkTraceId = loginParam2.sdkTraceId;
                loginParam.source = loginParam2.source;
                String str2 = loginParam2.sdkTraceId + "";
                if (!TextUtils.isEmpty(str) && TextUtils.equals(LoginType.LocalLoginType.RETRIVE_PWD_LOGIN, UTConstant.getLoginTypeByTraceId(str2))) {
                    Properties properties = new Properties();
                    properties.setProperty("sdkTraceId", str2 + "");
                    properties.setProperty("monitor", "T");
                    UserTrackAdapter.sendUT(loginParam.utPageName, UTConstant.CustomEvent.UT_SINGLE_LOGIN_COMMIT, "", LoginType.LocalLoginType.RETRIVE_PWD_LOGIN, properties);
                }
            }
            if (!TextUtils.isEmpty(this.eventName)) {
                HashMap map = new HashMap();
                map.put(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, JSON.toJSONString(loginParam));
                map.put("result", "success");
                EventBus.getDefault().sendEvent(this.eventName, map);
                finish();
                return;
            }
            if (z && LoginSwitch.getSwitch("loginInWebActivity", "true")) {
                LoginApi.tokenLogin(loginParam, null, null, new LoginTasksCallback<LoginReturnData>() { // from class: com.ali.user.mobile.webview.WebViewActivity.2
                    @Override // com.ali.user.mobile.callback.LoginTasksCallback
                    public void onCancel() {
                    }

                    @Override // com.ali.user.mobile.callback.LoginTasksCallback
                    public void onSuccess(RpcResponse<LoginReturnData> rpcResponse) {
                        if (z2) {
                            WebViewActivity.this.finish();
                        }
                    }

                    @Override // com.ali.user.mobile.callback.LoginTasksCallback
                    public void onFail(LoginException<LoginReturnData> loginException) {
                        if (loginException != null) {
                            String msg = loginException.getMsg();
                            if (TextUtils.isEmpty(msg)) {
                                msg = ResourceUtil.getNetworkError();
                            }
                            WebViewActivity.this.toast(msg, 0);
                        }
                    }
                });
            } else {
                goFistLoginPage(this, z2, z3, loginParam);
            }
        } catch (Exception unused) {
        }
    }

    public static void goFistLoginPage(Activity activity, boolean z, boolean z2, LoginParam loginParam) {
        Class<?> userLoginActivity;
        if (activity == null) {
            return;
        }
        LoginApprearanceExtensions loginApprearanceExtensions = AliUserLogin.mAppreanceExtentions;
        if (loginApprearanceExtensions != null && loginApprearanceExtensions.getUserLoginActivity() != null) {
            userLoginActivity = AliUserLogin.mAppreanceExtentions.getUserLoginActivity();
        } else {
            userLoginActivity = UserLoginActivity.class;
        }
        Intent intent = new Intent(activity, userLoginActivity);
        intent.putExtra(LoginConstant.LAUNCH_PASS_GUIDE_FRAGMENT, true);
        intent.putExtra(LoginConstant.LAUCNH_MOBILE_LOGIN_FRAGMENT_LABEL, true);
        intent.putExtra(UIBaseConstants.UT_FROM_REGIST_KEY, z2);
        if (loginParam != null) {
            intent.putExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM, JSON.toJSONString(loginParam));
        }
        intent.putExtra(LoginConstant.FORCE_HIDE_ALL, true);
        if (z) {
            intent.addFlags(TTAdConstant.KEY_CLICK_AREA);
            intent.addFlags(536870912);
            activity.finish();
        }
        intent.putExtra("check", true);
        intent.putExtra(LoginConstant.FORCE_NORMAL_MODE, true);
        activity.startActivity(intent);
    }

    @NonNull
    private LoginParam getLoginParam(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, String str6) {
        LoginParam loginParam = new LoginParam();
        if (str != null && !str.equals("null")) {
            loginParam.loginId = str;
        }
        loginParam.h5QueryString = str5;
        loginParam.isFromRegister = z;
        loginParam.isFoundPassword = z2;
        loginParam.site = this.mSite;
        if (str2 != null) {
            loginParam.token = str2;
            loginParam.scene = str4;
            loginParam.tokenType = str6;
        }
        loginParam.snsTrustLoginToken = this.mSNSTrustLoginToken;
        loginParam.nativeLoginType = this.mNativeLoginType;
        return loginParam;
    }

    public void goConsumeIV(final VerifyParam verifyParam) {
        new CoordinatorWrapper().execute(new AsyncTask<Object, Void, VerifyTokenConsumedResponse>() { // from class: com.ali.user.mobile.webview.WebViewActivity.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.AsyncTask
            public VerifyTokenConsumedResponse doInBackground(Object[] objArr) {
                try {
                    return VerifyServiceImpl.getInstance().goNonLoginConsume(verifyParam);
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }

            @Override // android.os.AsyncTask
            public void onPostExecute(VerifyTokenConsumedResponse verifyTokenConsumedResponse) {
                if (verifyTokenConsumedResponse == null) {
                    BroadCastHelper.sendBroadcast(LoginAction.NOTIFY_IV_FAIL, false, -1, "RET_NULL", "");
                    WebViewActivity.this.finish();
                    return;
                }
                int i = verifyTokenConsumedResponse.code;
                if (i != 3000) {
                    BroadCastHelper.sendBroadcast(LoginAction.NOTIFY_IV_FAIL, false, i, verifyTokenConsumedResponse.message, "");
                    WebViewActivity.this.finish();
                } else {
                    BroadCastHelper.sendBroadcast(LoginAction.NOTIFY_IV_SUCCESS);
                    WebViewActivity.this.finish();
                }
            }
        }, new Object[0]);
    }

    @SuppressLint({"RestrictedApi"})
    public void switchHelpMenu(boolean z, String str) {
        this.mHelpUrl = str;
        this.isShowHelpMenu = z;
        invalidateOptionsMenu();
    }

    public void switchSkipMenu(boolean z) {
        this.isShowSkipMenu = z;
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(C2956R.menu.aliuser_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        if (menu != null && menu.findItem(C2956R.id.aliuser_menu_item_more) != null && menu.findItem(C2956R.id.aliuser_menu_item_help) != null) {
            menu.findItem(C2956R.id.aliuser_menu_item_more).setVisible(false);
            if (this.isShowHelpMenu && !TextUtils.isEmpty(this.mHelpUrl)) {
                if (AliUserLogin.getAppreanceExtentions() != null && !AliUserLogin.getAppreanceExtentions().needHelp()) {
                    menu.findItem(C2956R.id.aliuser_menu_item_help).setVisible(false);
                } else {
                    menu.findItem(C2956R.id.aliuser_menu_item_help).setVisible(true);
                }
            } else {
                menu.findItem(C2956R.id.aliuser_menu_item_help).setVisible(false);
            }
            if (this.isShowSkipMenu) {
                if (menu.findItem(257) == null) {
                    menu.add(0, 257, 0, C2956R.string.aliuser_skip).setVisible(true).setShowAsAction(1);
                }
            } else if (menu.findItem(257) != null) {
                menu.removeItem(257);
            }
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == C2956R.id.aliuser_menu_item_help) {
            UrlParam urlParam = new UrlParam();
            urlParam.scene = "";
            urlParam.url = this.mHelpUrl;
            urlParam.site = DataProviderFactory.getDataProvider().getSite();
            ((NavigatorService) ServiceFactory.getService(NavigatorService.class)).openWebViewPage(this, urlParam);
        } else if (itemId == 257) {
            BroadCastHelper.sendBroadcast(LoginAction.WEB_ACTIVITY_SKIP);
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
