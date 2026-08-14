package com.ali.user.mobile.webview;

import android.os.Bundle;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.p025ui.WebConstant;

/* JADX INFO: loaded from: classes.dex */
public class TransparentWebViewActivity extends WebViewActivity {
    boolean closeIfLoadFailed = false;

    @Override // com.ali.user.mobile.webview.WebViewActivity, com.ali.user.mobile.base.p020ui.BaseActivity
    public boolean needToolbar() {
        return false;
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity
    public void setDefaultTheme() {
    }

    @Override // com.ali.user.mobile.webview.WebViewActivity, com.ali.user.mobile.base.p020ui.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.activityIsTranslucent = true;
        super.onCreate(bundle);
    }

    @Override // com.ali.user.mobile.webview.WebViewActivity, com.ali.user.mobile.base.p020ui.BaseActivity
    public int getLayoutContent() {
        return C2956R.layout.aliuser_activity_transparent_webview;
    }

    @Override // com.ali.user.mobile.webview.WebViewActivity
    public void init() {
        super.init();
        this.mAPRelativeLayout.setBackgroundColor(0);
        LoginWebView loginWebView = this.mWebView;
        if (loginWebView != null) {
            try {
                loginWebView.setBackgroundColor(0);
                this.mWebView.getBackground().setAlpha(0);
            } catch (Exception e) {
                e.printStackTrace();
                this.mWebView.setBackgroundColor(0);
            }
        }
        try {
            this.closeIfLoadFailed = getIntent().getBooleanExtra(WebConstant.WEB_CLOSE_IF_LOAD_FAILED, false);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.mProgressBar.setVisibility(0);
    }

    @Override // com.ali.user.mobile.webview.WebViewActivity
    public void onWebViewReceivedError(int i, String str, String str2) {
        super.onWebViewReceivedError(i, str, str2);
        if (!this.closeIfLoadFailed || this.loadFinishedOnce) {
            return;
        }
        finish();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }
}
