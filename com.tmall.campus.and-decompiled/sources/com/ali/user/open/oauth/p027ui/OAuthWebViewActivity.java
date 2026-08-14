package com.ali.user.open.oauth.p027ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.ali.user.open.core.model.ResultCode;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.core.webview.BaseWebViewActivity;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;

/* JADX INFO: loaded from: classes2.dex */
public class OAuthWebViewActivity extends BaseWebViewActivity {
    public static final String TAG = "OAuthWebViewActivity";
    private String snsType;

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity
    public void loadUrl(String str) {
        if (getIntent() != null) {
            this.CALLBACK = getIntent().getStringExtra("redirectUri");
            this.snsType = getIntent().getStringExtra("snsType");
        }
        super.loadUrl(str);
    }

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity
    public void setActionBar() {
        super.setActionBar();
        if (getIntent() == null || !getIntent().getBooleanExtra("hideToolBar", false)) {
            return;
        }
        try {
            getActionBar().hide();
        } catch (Throwable unused) {
        }
    }

    private boolean overrideCallback(Uri uri) {
        Bundle bundleSerialBundle = serialBundle(uri.getQuery());
        if (bundleSerialBundle == null) {
            bundleSerialBundle = new Bundle();
        }
        if (!TextUtils.equals("jiuyou", this.snsType)) {
            return false;
        }
        String string = bundleSerialBundle.getString("service_ticket");
        if (!TextUtils.isEmpty(string)) {
            Intent intent = new Intent();
            intent.putExtra("token", string);
            setResult(-1, intent);
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("tokerrorCodeen", "0");
            intent2.putExtra(ErrorMessageInfo.KEY, "");
            setResult(0, intent2);
        }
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
