package com.ali.user.mobile.webview;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.p1574uc.webview.export.WebView;
import io.noties.markwon.image.file.FileSchemeHandler;

/* JADX INFO: loaded from: classes.dex */
public class HtmlActivity extends WebViewActivity {
    @Override // com.ali.user.mobile.webview.WebViewActivity, com.ali.user.mobile.base.p020ui.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.ali.user.mobile.webview.WebViewActivity
    @SuppressLint({"NewApi"})
    public boolean overrideUrlLoading(WebView webView, String str) {
        Uri uri = Uri.parse(str);
        if (uri == null || uri.getScheme().equals("http") || uri.getScheme().equals("https") || uri.getScheme().equals(FileSchemeHandler.SCHEME)) {
            return false;
        }
        try {
            startActivity(new Intent("android.intent.action.VIEW", uri));
            closeWebView();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public void closeWebView() {
        runOnUiThread(new Runnable() { // from class: com.ali.user.mobile.webview.HtmlActivity.1
            @Override // java.lang.Runnable
            public void run() {
                HtmlActivity.this.finish();
            }
        });
    }
}
