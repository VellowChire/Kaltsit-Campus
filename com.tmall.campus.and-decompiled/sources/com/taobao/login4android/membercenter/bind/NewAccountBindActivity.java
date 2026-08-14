package com.taobao.login4android.membercenter.bind;

import android.content.Intent;
import android.net.Uri;
import android.view.KeyEvent;
import com.ali.user.mobile.utils.StringUtil;
import com.ali.user.mobile.webview.WebViewActivity;
import com.p1574uc.webview.export.WebView;

/* JADX INFO: loaded from: classes6.dex */
public class NewAccountBindActivity extends WebViewActivity {
    private static final int BIND_ERROR = -1;
    private static final int BIND_SUCCESS = 0;
    private int mBindRet = -1;

    @Override // com.ali.user.mobile.webview.WebViewActivity
    public boolean overrideUrlLoading(WebView webView, String str) {
        if (str.startsWith("mailto:") || str.startsWith("tel:")) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            OnBindCaller onBindCaller = BindAlipay.mBindCaller;
            if (onBindCaller != null) {
                onBindCaller.onBindError(null);
            }
            setResult(0);
            finish();
            return true;
        }
        if (StringUtil.checkWebviewBridge(str)) {
            if ("true".equalsIgnoreCase(Uri.parse(str).getQueryParameter("isSuc"))) {
                this.mBindRet = 0;
                OnBindCaller onBindCaller2 = BindAlipay.mBindCaller;
                if (onBindCaller2 != null) {
                    onBindCaller2.onBindSuccess(null);
                }
                setResult(-1);
                finish();
            }
            return true;
        }
        return super.overrideUrlLoading(webView, str);
    }

    @Override // com.ali.user.mobile.webview.WebViewActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        bindCallerCallback();
        cancleOperation();
    }

    @Override // com.ali.user.mobile.webview.WebViewActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            bindCallerCallback();
            finish();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    private void bindCallerCallback() {
        OnBindCaller onBindCaller = BindAlipay.mBindCaller;
        if (onBindCaller != null) {
            if (this.mBindRet == 0) {
                onBindCaller.onBindSuccess(null);
                setResult(-1);
            } else {
                onBindCaller.onBindError(null);
                setResult(0);
            }
        }
    }
}
