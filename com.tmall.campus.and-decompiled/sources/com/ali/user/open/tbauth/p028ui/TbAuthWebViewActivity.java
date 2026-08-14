package com.ali.user.open.tbauth.p028ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.open.core.config.ConfigManager;
import com.ali.user.open.core.config.WebViewOption;
import com.ali.user.open.core.model.ResultCode;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.core.webview.BaseWebViewActivity;
import com.ali.user.open.tbauth.bridge.SDKBridge;
import com.ali.user.open.tbauth.context.TbAuthContext;

/* JADX INFO: loaded from: classes2.dex */
public class TbAuthWebViewActivity extends BaseWebViewActivity {
    public static final String TAG = "TbAuthWebViewActivity";
    public static String scene;
    public static String token;

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            getWindow().addFlags(8192);
        } catch (Throwable unused) {
        }
        if (ConfigManager.getInstance().getWebViewOption() == WebViewOption.SYSTEM) {
            this.memberWebView.addBridgeObject(TbAuthContext.sdkBridgeName, new SDKBridge());
        }
    }

    private boolean overrideCallback(Uri uri) {
        Bundle bundleSerialBundle = serialBundle(uri.getQuery());
        if (bundleSerialBundle == null) {
            bundleSerialBundle = new Bundle();
        }
        String string = bundleSerialBundle.getString("action");
        if (TextUtils.isEmpty(string) || "quit".equals(string)) {
            setResult(ResultCode.SUCCESS.code, getIntent().putExtra("iv_token", bundleSerialBundle.getString("havana_iv_token")));
            finish();
            return true;
        }
        if ("relogin".equals(string)) {
            finish();
            return true;
        }
        if ("mobile_confirm_login".equals(string) || ApiConstants.ApiField.TRUST_LOGIN.equals(string)) {
            return true;
        }
        if ("continueLogin".equals(string)) {
            bundleSerialBundle.putString(ApiConstants.ApiField.H5_QUERY_STRING, uri.getQuery());
            bundleSerialBundle.putString("token", token);
            bundleSerialBundle.putString("scene", scene);
            setResult(ResultCode.CHECK.code, getIntent().putExtras(bundleSerialBundle));
            finish();
            return true;
        }
        if ("taobao_auth_token".equals(string)) {
            Intent intent = new Intent();
            intent.putExtra("result", bundleSerialBundle.getString("top_auth_code"));
            setResult(ResultCode.SUCCESS.code, intent);
            finish();
            return true;
        }
        if (!"icbu-oauth".equals(string)) {
            return false;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("result", bundleSerialBundle.getString("auth_code"));
        setResult(ResultCode.SUCCESS.code, intent2);
        finish();
        return true;
    }

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity
    public void onBackHistory() {
        if (this.memberWebView.canGoBack() && (this.memberWebView.getUrl().contains("authorization-notice") || this.memberWebView.getUrl().contains("agreement"))) {
            this.memberWebView.goBack();
            return;
        }
        setResult(ResultCode.USER_CANCEL.code, new Intent());
        finish();
    }

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity, com.ali.user.open.core.webview.IWebViewClient
    public boolean shouldOverrideUrlLoading(String str) {
        SDKLogger.m1851d(TAG, "shouldOverrideUrlLoading url=" + str);
        Uri uri = Uri.parse(str);
        if (checkWebviewBridge(str)) {
            return overrideCallback(uri);
        }
        this.memberWebView.loadUrl(str);
        return true;
    }

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity, com.ali.user.open.core.webview.IWebViewClient
    public void onPageStarted(String str) {
        SDKLogger.m1851d(TAG, "onPageStarted url=" + str);
    }

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity, com.ali.user.open.core.webview.IWebViewClient
    public void onPageFinished(String str) {
        SDKLogger.m1851d(TAG, "onPageFinished url=" + str);
    }
}
