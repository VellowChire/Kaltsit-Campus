package com.ali.user.open.ucc.webview;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.ali.user.mobile.p025ui.WebConstant;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.callback.CallbackManager;
import com.ali.user.open.core.config.ConfigManager;
import com.ali.user.open.core.config.WebViewOption;
import com.ali.user.open.core.service.StatusBarService;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.core.util.DialogHelper;
import com.ali.user.open.core.util.ParamsConstants;
import com.ali.user.open.core.util.ToastUtil;
import com.ali.user.open.core.webview.BaseWebViewActivity;
import com.ali.user.open.core.webview.IWebViewProxy;
import com.ali.user.open.ucc.C3077R;
import com.ali.user.open.ucc.UccCallback;
import com.ali.user.open.ucc.UccService;
import com.ali.user.open.ucc.UccServiceImpl;
import com.ali.user.open.ucc.biz.UccBindPresenter;
import com.ali.user.open.ucc.biz.UccOauthLoginPresenter;
import com.ali.user.open.ucc.biz.UccTrustLoginPresenter;
import com.ali.user.open.ucc.data.ApiConstants;
import com.ali.user.open.ucc.model.UccParams;
import com.ali.user.open.ucc.util.UTHitConstants;
import com.ali.user.open.ucc.util.UTHitUtils;
import com.ali.user.open.ucc.util.UccConstants;
import com.ali.user.open.ucc.util.Utils;
import com.alibaba.fastjson.JSON;
import com.amap.api.services.core.AMapException;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.security.util.SignConstants;

/* JADX INFO: loaded from: classes2.dex */
public class UccWebViewActivity extends BaseWebViewActivity {
    protected String mH5RequestToken;
    protected Map<String, String> mParams;
    protected String mRequestToken;
    protected UccParams mUccParams;
    public String scene;
    public String token;
    private final String TAG = BaseWebViewActivity.class.getSimpleName();
    protected String mNeedSession = "0";
    private boolean isReassignNeedSession = false;
    protected String mNeedCookieOnly = "0";
    protected String mNeedToast = "0";
    protected String mNeedLocalSession = "1";
    private String nativeBackUrl = "";

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity
    public int getLayout() {
        if (AliMemberSDK.getService(StatusBarService.class) != null && ((StatusBarService) AliMemberSDK.getService(StatusBarService.class)).getWebLayout() > 0) {
            return ((StatusBarService) AliMemberSDK.getService(StatusBarService.class)).getWebLayout();
        }
        return C3077R.layout.member_sdk_ucc_webview;
    }

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        IWebViewProxy iWebViewProxy;
        try {
            if (AliMemberSDK.getService(StatusBarService.class) != null) {
                ((StatusBarService) AliMemberSDK.getService(StatusBarService.class)).setStatusBar(this);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.onCreate(bundle);
        IWebViewProxy iWebViewProxy2 = this.memberWebView;
        if (iWebViewProxy2 == null || iWebViewProxy2.getWebView(this) == null) {
            finish();
        } else {
            if (ConfigManager.getInstance().getWebViewOption() != WebViewOption.SYSTEM || (iWebViewProxy = this.memberWebView) == null) {
                return;
            }
            iWebViewProxy.addBridgeObject(UccSystemJSBridge.ALU_SYSTEM_JSBRIDGE, new UccSystemJSBridge());
        }
    }

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity
    public String pipOrange() {
        try {
            return OrangeConfig.getInstance().getConfig("login4android", "progress", "true");
        } catch (Throwable unused) {
            return "true";
        }
    }

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        initParams(intent);
    }

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity
    public void loadUrl(String str) {
        Log.e(this.TAG, "load url:" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        IWebViewProxy iWebViewProxy = this.memberWebView;
        if (iWebViewProxy != null) {
            iWebViewProxy.loadUrl(str);
        }
        Bundle bundleSerialBundle = serialBundle(Uri.parse(str).getQuery());
        if (bundleSerialBundle != null) {
            this.mH5RequestToken = bundleSerialBundle.getString(ParamsConstants.UrlConstant.H5_REQUEST_TOKEN);
        }
    }

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity
    public void initParams(Intent intent) {
        super.initParams(intent);
        if (intent != null) {
            this.mUccParams = (UccParams) JSON.parseObject(intent.getStringExtra(UccConstants.PARAM_UCC_PARAMS), UccParams.class);
            String stringExtra = intent.getStringExtra("needSession");
            this.mNeedSession = stringExtra;
            if (!TextUtils.isEmpty(stringExtra)) {
                this.isReassignNeedSession = true;
            }
            this.mNeedCookieOnly = intent.getStringExtra(ParamsConstants.Key.PARAM_NEED_LOCAL_COOKIE_ONLY);
            this.token = intent.getStringExtra("token");
            this.scene = intent.getStringExtra("scene");
            this.mNeedToast = intent.getStringExtra(ParamsConstants.Key.PARAM_NEED_TOAST);
            String stringExtra2 = intent.getStringExtra("params");
            if (!TextUtils.isEmpty(stringExtra2)) {
                this.mParams = Utils.convertJsonStrToMap(stringExtra2);
            }
            this.mNeedLocalSession = intent.getStringExtra(ParamsConstants.Key.PARAM_NEED_LOCAL_SESSION);
            this.mRequestToken = intent.getStringExtra("requestToken");
        }
    }

    private void hideTitleBar(Uri uri) {
        SDKLogger.m1852e(this.TAG, "start hideTitleBar");
        if (uri == null) {
            return;
        }
        SDKLogger.m1852e(this.TAG, "start hideTitleBar uri not null");
        String queryParameter = uri.getQueryParameter("hideTitleBar");
        SDKLogger.m1852e(this.TAG, "start hideTitleBar:" + queryParameter);
        if (getSupportActionBar() != null) {
            SDKLogger.m1852e(this.TAG, "start hideTitleBar getSupportActionBar not null");
            if (TextUtils.equals(queryParameter, "true")) {
                getSupportActionBar().hide();
                return;
            }
            return;
        }
        try {
            if (getActionBar() != null) {
                SDKLogger.m1852e(this.TAG, "start hideTitleBar getActionBar not null");
                if (TextUtils.equals(queryParameter, "true")) {
                    getActionBar().hide();
                }
            }
        } catch (Throwable th) {
            SDKLogger.m1852e(this.TAG, "start hideTitleBar exception" + th.getMessage());
        }
    }

    private boolean isTitleBarHidden() {
        try {
            if (getSupportActionBar() != null) {
                return !getSupportActionBar().isShowing();
            }
            if (getActionBar() != null) {
                return !getActionBar().isShowing();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void showTitleBar(Uri uri) {
        if (uri == null) {
            return;
        }
        String queryParameter = uri.getQueryParameter("hideTitleBar");
        if (getSupportActionBar() != null) {
            if (TextUtils.equals(queryParameter, "true")) {
                return;
            }
            getSupportActionBar().show();
        } else {
            try {
                if (getActionBar() == null || TextUtils.equals(queryParameter, "true")) {
                    return;
                }
                getActionBar().show();
            } catch (Throwable unused) {
            }
        }
    }

    private boolean overrideCallback(Uri uri) {
        Bundle bundleSerialBundle = serialBundle(uri.getQuery());
        if (bundleSerialBundle == null) {
            bundleSerialBundle = new Bundle();
        }
        checkUccParam(bundleSerialBundle);
        String string = bundleSerialBundle.getString("action");
        if (TextUtils.isEmpty(string) || TextUtils.equals("quit", string)) {
            UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_Cancel", this.mUccParams, new HashMap());
            finish();
            UccCallback uccCallback = (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE));
            if (uccCallback == null || !TextUtils.equals("true", bundleSerialBundle.getString("isSuc"))) {
                return true;
            }
            uccCallback.onSuccess(this.mUccParams.bindSite, null);
            CallbackManager.unregisterCallback(UccConstants.UCC_H5_CALLBACK_TYPE);
            return true;
        }
        if (TextUtils.equals("close", string)) {
            UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_Cancel", this.mUccParams, new HashMap());
            UccCallback uccCallback2 = (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE));
            finish();
            if (uccCallback2 != null) {
                uccCallback2.onFail(this.mUccParams.bindSite, 1403, getResources().getString(C3077R.string.member_sdk_cancel));
                CallbackManager.unregisterCallback(UccConstants.UCC_H5_CALLBACK_TYPE);
            }
            return true;
        }
        if (TextUtils.equals("bind", string)) {
            String string2 = bundleSerialBundle.getString("requestToken");
            String string3 = bundleSerialBundle.getString("bindUserToken");
            String string4 = bundleSerialBundle.getString("type");
            if (this.mUccParams == null) {
                UccParams uccParams = new UccParams();
                this.mUccParams = uccParams;
                uccParams.traceId = Utils.generateTraceId("h5");
            }
            if (ApiConstants.ApiField.BIND_NEED_UPGRADE.equals(string4)) {
                this.mUccParams.needUpgrade = "true";
            }
            if (!TextUtils.isEmpty(bundleSerialBundle.getString("scene"))) {
                this.mUccParams.scene = bundleSerialBundle.getString("scene");
            }
            UccBindPresenter.getInstance().bindAfterRecommend(this, string2, this.mUccParams, string3, this.mNeedToast, this.mParams, (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE)));
            return true;
        }
        if (TextUtils.equals("bindAfterIdentify", string)) {
            String string5 = bundleSerialBundle.getString(ParamsConstants.UrlConstant.H5_REQUEST_TOKEN);
            String string6 = bundleSerialBundle.getString("havana_iv_token");
            String string7 = bundleSerialBundle.getString("userBindToken");
            addSessionParam(bundleSerialBundle);
            UccBindPresenter.getInstance().bindIdentify(this, string5, this.mUccParams, string6, string7, this.mNeedToast, this.mParams, (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE)));
            return true;
        }
        if (TextUtils.equals("continueLogin", string)) {
            String query = uri.getQuery();
            addSessionParam(bundleSerialBundle);
            UccTrustLoginPresenter.getInstance().tokenLogin(this, this.mUccParams, this.scene, this.token, query, this.mParams, (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE)));
            return true;
        }
        if (TextUtils.equals(ApiConstants.ApiField.TRUST_LOGIN, string)) {
            String string8 = bundleSerialBundle.getString("token");
            String string9 = bundleSerialBundle.getString("scene");
            String query2 = uri.getQuery();
            if (TextUtils.isEmpty(string9)) {
                string9 = this.scene;
            }
            UccTrustLoginPresenter.getInstance().tokenLogin(this, this.mUccParams, string9, string8, query2, null, (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE)));
            return true;
        }
        if (TextUtils.equals("login", string)) {
            Map<String, String> mapGenerateMap = generateMap(bundleSerialBundle);
            mapGenerateMap.put("needSession", "1");
            UccBindPresenter.getInstance().bindByRequestToken(this, this.mUccParams, bundleSerialBundle.getString(ParamsConstants.UrlConstant.H5_REQUEST_TOKEN), bundleSerialBundle.getString("userToken"), bundleSerialBundle.getString(WebConstant.WEB_LOGIN_TOKEN_TYPE), mapGenerateMap, (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE)));
            return true;
        }
        if (TextUtils.equals("taobao_auth_token", string)) {
            addSessionParam(bundleSerialBundle);
            Map<String, String> mapGenerateMap2 = generateMap(bundleSerialBundle);
            if (ApiConstants.ApiName.BIND_BY_REQUEST_TOKEN.equals(bundleSerialBundle.getString("api"))) {
                Map<String, String> map = this.mParams;
                if (map != null && TextUtils.equals(map.get("scene"), ParamsConstants.UrlConstant.NEW_YOUKU_UPGRADE)) {
                    mapGenerateMap2.put("needSession", "1");
                }
                this.mUccParams.topAuthCode = bundleSerialBundle.getString("top_auth_code");
                this.mUccParams.requestToken = bundleSerialBundle.getString(ParamsConstants.UrlConstant.H5_REQUEST_TOKEN);
                UccBindPresenter.getInstance().bindByRequestToken(this, this.mUccParams, bundleSerialBundle.getString(ParamsConstants.UrlConstant.H5_REQUEST_TOKEN), bundleSerialBundle.getString("top_auth_code"), "oauthcode", mapGenerateMap2, (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE)));
                return true;
            }
            Map<String, String> map2 = this.mParams;
            if (map2 != null && TextUtils.equals(map2.get("scene"), ParamsConstants.UrlConstant.NEW_YOUKU_UPGRADE)) {
                mapGenerateMap2.put("needSession", "1");
                UccBindPresenter.getInstance().getUserInfo(this, this.mUccParams, bundleSerialBundle.getString("top_auth_code"), "oauthcode", "h5", mapGenerateMap2, (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE)));
                return true;
            }
            mapGenerateMap2.put("needSession", this.mNeedSession);
            mapGenerateMap2.put(ParamsConstants.Key.PARAM_NEED_LOCAL_SESSION, this.mNeedLocalSession);
            mapGenerateMap2.put("requestToken", this.mRequestToken);
            Map<String, String> map3 = this.mParams;
            if (map3 != null) {
                mapGenerateMap2.put(ParamsConstants.Key.PARAM_NEED_LOCAL_COOKIE_ONLY, map3.get(ParamsConstants.Key.PARAM_NEED_LOCAL_COOKIE_ONLY));
            }
            UccBindPresenter.getInstance().bindByNativeAuth(this, this.mUccParams, bundleSerialBundle.getString("top_auth_code"), "oauthcode", mapGenerateMap2, (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE)));
            return true;
        }
        if (TextUtils.equals("registerSuc", string) || TextUtils.equals("afterBindMobile", string)) {
            if (TextUtils.equals("registerSuc", string)) {
                UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_registerSuc", this.mUccParams, null);
            }
            String string10 = bundleSerialBundle.getString("message");
            if (TextUtils.equals(this.mNeedSession, "1")) {
                UccBindPresenter.getInstance().tokenLoginAfterBind(this, this.mUccParams, bundleSerialBundle.getString("trustToken"), string, this.mNeedToast, string10, this.mParams, (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE)));
                return true;
            }
            if (!TextUtils.isEmpty(string10) && TextUtils.equals(this.mNeedToast, "1")) {
                ToastUtil.showToast(getApplicationContext(), string10, 0);
            }
            UccCallback uccCallback3 = (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE));
            if (uccCallback3 != null) {
                uccCallback3.onSuccess(this.mUccParams.bindSite, null);
                CallbackManager.unregisterCallback(UccConstants.UCC_H5_CALLBACK_TYPE);
            }
            finish();
            return true;
        }
        if (TextUtils.equals("UCC_ContinueLogin", string)) {
            UTHitUtils.send(UTHitConstants.PageUccBind, "UccBindWithIbb_H5Skip", this.mUccParams, null);
            String string11 = bundleSerialBundle.getString("requestToken");
            String string12 = bundleSerialBundle.getString("userToken");
            String string13 = bundleSerialBundle.getString(ApiConstants.ApiField.USER_ACTION);
            if (TextUtils.isEmpty(string11)) {
                finish();
                return true;
            }
            Map<String, String> mapGenerateMap3 = generateMap(bundleSerialBundle);
            mapGenerateMap3.put("needSession", "1");
            mapGenerateMap3.put(ParamsConstants.Key.PARAM_NEED_LOCAL_SESSION, this.mNeedLocalSession);
            UccParams uccParams2 = this.mUccParams;
            uccParams2.requestToken = string11;
            uccParams2.userToken = string12;
            uccParams2.userAction = string13;
            UccBindPresenter.getInstance().skipUpgrade(this, this.mUccParams, "h5", mapGenerateMap3, (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE)));
            return true;
        }
        if (TextUtils.equals("skip_bind", string)) {
            UTHitUtils.send(UTHitConstants.PageUccBind, "UccBindWithIbb_H5Skip", this.mUccParams, null);
            UccCallback uccCallback4 = (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE));
            if (uccCallback4 != null) {
                uccCallback4.onFail(this.mUccParams.bindSite, 1011, "跳过绑定");
                CallbackManager.unregisterCallback(UccConstants.UCC_H5_CALLBACK_TYPE);
            }
            finish();
            return true;
        }
        if (TextUtils.equals("UCC_Upgrade", string)) {
            if (this.mUccParams == null) {
                UccParams uccParams3 = new UccParams();
                this.mUccParams = uccParams3;
                uccParams3.traceId = Utils.generateTraceId("h5");
            }
            String string14 = bundleSerialBundle.getString("bindSite");
            String string15 = bundleSerialBundle.getString("requestToken");
            String string16 = bundleSerialBundle.getString(ParamsConstants.Key.PARAM_SCENE_CODE);
            String string17 = bundleSerialBundle.getString("scene");
            String string18 = bundleSerialBundle.getString(ParamsConstants.Key.PARAM_H5ONLY);
            String string19 = bundleSerialBundle.getString(ParamsConstants.Key.PARAM_H5URL);
            Map<String, String> mapGenerateMap4 = generateMap(bundleSerialBundle);
            if (this.isReassignNeedSession && !TextUtils.isEmpty(this.mNeedSession)) {
                mapGenerateMap4.put("needSession", this.mNeedSession);
            } else {
                mapGenerateMap4.put("needSession", "1");
            }
            mapGenerateMap4.put(ParamsConstants.Key.PARAM_NEED_LOCAL_SESSION, this.mNeedLocalSession);
            if (!TextUtils.isEmpty(string16)) {
                mapGenerateMap4.put(ParamsConstants.Key.PARAM_SCENE_CODE, string16);
            }
            String string20 = bundleSerialBundle.getString("type");
            if ("rpc".equals(string20)) {
                UccTrustLoginPresenter.getInstance().upgradeLogin(this, this.mUccParams, string14, string17, string15, "h5", mapGenerateMap4, (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE)));
                return true;
            }
            if ("launchTao".equals(string20)) {
                String string21 = bundleSerialBundle.getString("userToken");
                if ("true".equals(string18)) {
                    mapGenerateMap4.put(ParamsConstants.Key.PARAM_H5ONLY, "1");
                }
                if (!TextUtils.isEmpty(string19)) {
                    String str = string19 + "&request_token=" + string15;
                    String string22 = bundleSerialBundle.getString(SignConstants.MIDDLE_PARAM_ENV);
                    if (!TextUtils.isEmpty(string22)) {
                        str = str + "&env=" + string22;
                    }
                    String string23 = bundleSerialBundle.getString("appEntrance");
                    if (!TextUtils.isEmpty(string23)) {
                        str = str + "&appEntrance=" + string23;
                    }
                    String string24 = bundleSerialBundle.getString("needTopToken");
                    if (!TextUtils.isEmpty(string24)) {
                        str = str + "&needTopToken=" + string24;
                    }
                    if (!TextUtils.isEmpty(bundleSerialBundle.getString("topTokenAppName"))) {
                        str = str + "&topTokenAppName=" + bundleSerialBundle.getString("topTokenAppName");
                    }
                    String string25 = bundleSerialBundle.getString("redirectUri");
                    if (!TextUtils.isEmpty(string25)) {
                        str = str + "&redirectUri=" + string25;
                    }
                    mapGenerateMap4.put(UccConstants.PARAM_BIND_URL, str);
                }
                mapGenerateMap4.put("from", string);
                mapGenerateMap4.put("requestToken", string15);
                ((UccService) AliMemberSDK.getService(UccService.class)).bind(this, string21, string14, mapGenerateMap4, (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE)));
                return true;
            }
            finish();
            return true;
        }
        if (TextUtils.equals("agreeAuthorize", string)) {
            finish();
            UccCallback uccCallback5 = (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE));
            if (uccCallback5 == null) {
                return true;
            }
            uccCallback5.onSuccess(this.mUccParams.bindSite, null);
            CallbackManager.unregisterCallback(UccConstants.UCC_H5_CALLBACK_TYPE);
            return true;
        }
        if (TextUtils.equals("refuseAuthorize", string)) {
            finish();
            UccCallback uccCallback6 = (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE));
            if (uccCallback6 == null) {
                return true;
            }
            uccCallback6.onFail(this.mUccParams.bindSite, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, "");
            CallbackManager.unregisterCallback(UccConstants.UCC_H5_CALLBACK_TYPE);
            return true;
        }
        if (TextUtils.equals("bindAlipayFail", string)) {
            finish();
            UccCallback uccCallback7 = (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE));
            if (uccCallback7 == null) {
                return true;
            }
            uccCallback7.onFail(this.mUccParams.bindSite, 1007, "");
            CallbackManager.unregisterCallback(UccConstants.UCC_H5_CALLBACK_TYPE);
            return true;
        }
        if (!TextUtils.equals("quitAndBind", string)) {
            return false;
        }
        UccCallback uccCallback8 = (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE));
        if (uccCallback8 != null) {
            CallbackManager.unregisterCallback(UccConstants.UCC_H5_CALLBACK_TYPE);
        }
        if (this.mUccParams == null) {
            return true;
        }
        Map<String, String> map4 = this.mParams;
        if (map4 == null) {
            map4 = new HashMap<>();
        }
        Map<String, String> map5 = map4;
        map5.put("needSession", "1");
        map5.put(ParamsConstants.Key.PARAM_NEED_LOCAL_COOKIE_ONLY, UccOauthLoginPresenter.isCookieOnly(this.mParams) ? "1" : "0");
        map5.put(ParamsConstants.Key.PARAM_NEED_TOAST, "0");
        UccServiceImpl uccServiceImpl = UccServiceImpl.getInstance();
        UccParams uccParams4 = this.mUccParams;
        uccServiceImpl.bind(this, uccParams4.userToken, uccParams4.bindSite, map5, uccCallback8);
        return true;
    }

    private void addSessionParam(Bundle bundle) {
        if (this.mParams == null) {
            this.mParams = generateMap(bundle);
        }
        this.mParams.put("needSession", this.mNeedSession);
        this.mParams.put(ParamsConstants.Key.PARAM_NEED_LOCAL_SESSION, this.mNeedLocalSession);
    }

    private void checkUccParam(Bundle bundle) {
        if (this.mUccParams == null) {
            UccParams uccParams = new UccParams();
            this.mUccParams = uccParams;
            uccParams.traceId = Utils.generateTraceId("h5");
        }
        String string = bundle.getString("bindSite");
        String string2 = bundle.getString("userToken");
        if (!TextUtils.isEmpty(string)) {
            this.mUccParams.bindSite = string;
        }
        if (TextUtils.isEmpty(string2)) {
            return;
        }
        this.mUccParams.userToken = string2;
    }

    private Map<String, String> generateMap(Bundle bundle) {
        String string = bundle.getString("scene");
        String string2 = bundle.getString("site");
        String string3 = bundle.getString("bindSite");
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(string2)) {
            map.put("site", string2);
        }
        if (!TextUtils.isEmpty(string3)) {
            map.put("bindSite", string3);
        }
        if (!TextUtils.isEmpty(string)) {
            map.put("scene", string);
        }
        return map;
    }

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity
    public void onBackHistory() {
        if (!TextUtils.isEmpty(this.nativeBackUrl)) {
            loadUrl(this.nativeBackUrl);
            this.nativeBackUrl = "";
            return;
        }
        IWebViewProxy iWebViewProxy = this.memberWebView;
        if (iWebViewProxy != null && iWebViewProxy.canGoBack() && isProtocolUrl(this.memberWebView.getUrl())) {
            this.memberWebView.goBack();
            return;
        }
        Map<String, String> map = this.mParams;
        if (map != null && TextUtils.equals("1", map.get("forbidBack")) && isTitleBarHidden()) {
            return;
        }
        UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_Cancel", this.mUccParams, new HashMap());
        UccCallback uccCallback = (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE));
        if (uccCallback != null) {
            if (this.mUccParams == null) {
                this.mUccParams = new UccParams();
            }
            uccCallback.onFail(this.mUccParams.bindSite, 1403, getResources().getString(C3077R.string.member_sdk_cancel));
            CallbackManager.unregisterCallback(UccConstants.UCC_H5_CALLBACK_TYPE);
        }
        finish();
    }

    public boolean isProtocolUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("https://render.alipay.com/p/f/fd-jeqn9545") || str.startsWith("https://www.taobao.com/go/chn/member/agreement.php") || str.startsWith("https://rule.alibaba.com/rule/detail/2042.htm") || str.contains("agreement") || str.contains("authorization-notice");
    }

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity, com.ali.user.open.core.webview.IWebViewClient
    public boolean shouldOverrideUrlLoading(String str) {
        SDKLogger.m1851d(this.TAG, "shouldOverrideUrlLoading url=" + str);
        Uri uri = Uri.parse(str);
        if (checkWebviewBridge(str)) {
            return overrideCallback(uri);
        }
        if (!TextUtils.isEmpty(str) && !str.startsWith("http") && !str.startsWith("https")) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                startActivity(intent);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (uri != null && !TextUtils.isEmpty(uri.getQueryParameter("nativeBackUrl"))) {
            this.nativeBackUrl = uri.getQueryParameter("nativeBackUrl");
        } else if (isProtocolUrl(str)) {
            return false;
        }
        IWebViewProxy iWebViewProxy = this.memberWebView;
        if (iWebViewProxy != null) {
            iWebViewProxy.loadUrl(str);
        }
        return true;
    }

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity, com.ali.user.open.core.webview.IWebViewClient
    public void onPageStarted(String str) {
        hideTitleBar(Uri.parse(str));
        SDKLogger.m1851d(this.TAG, "onPageStarted url=" + str);
    }

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity, com.ali.user.open.core.webview.IWebViewClient
    public void onPageFinished(String str) {
        SDKLogger.m1851d(this.TAG, "onPageFinished url=" + str);
        showTitleBar(Uri.parse(str));
    }

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        DialogHelper.getInstance().dismissAlertDialog(this);
        super.onDestroy();
    }
}
