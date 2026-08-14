package com.p1574uc.webview.export;

import android.content.Context;
import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.internal.C23763b;
import com.p1574uc.webview.internal.C23766e;
import com.p1574uc.webview.internal.interfaces.IWebViewDatabase;
import java.util.HashMap;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class WebViewDatabase {
    private static HashMap<Integer, WebViewDatabase> sInstances;
    private IWebViewDatabase mWebViewDatabase;

    private WebViewDatabase(IWebViewDatabase iWebViewDatabase) {
        this.mWebViewDatabase = iWebViewDatabase;
    }

    public static WebViewDatabase getInstance(Context context) throws RuntimeException {
        return getInstance(context, C23766e.m81795a());
    }

    public static WebViewDatabase getInstance(Context context, WebView webView) throws RuntimeException {
        return getInstance(context, webView.getCurrentViewCoreType());
    }

    private static synchronized WebViewDatabase getInstance(Context context, int i) throws RuntimeException {
        try {
            if (sInstances == null) {
                sInstances = new HashMap<>();
            }
            WebViewDatabase webViewDatabase = sInstances.get(Integer.valueOf(i));
            if (webViewDatabase == null) {
                IWebViewDatabase iWebViewDatabaseM81778a = C23763b.m81778a(context, i);
                if (iWebViewDatabaseM81778a == null) {
                    return null;
                }
                webViewDatabase = new WebViewDatabase(iWebViewDatabaseM81778a);
                sInstances.put(Integer.valueOf(i), webViewDatabase);
            }
            return webViewDatabase;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Deprecated
    public boolean hasUsernamePassword() {
        return this.mWebViewDatabase.hasUsernamePassword();
    }

    @Deprecated
    public void clearUsernamePassword() {
        this.mWebViewDatabase.clearUsernamePassword();
    }

    public boolean hasHttpAuthUsernamePassword() {
        return this.mWebViewDatabase.hasHttpAuthUsernamePassword();
    }

    public void clearHttpAuthUsernamePassword() {
        this.mWebViewDatabase.clearHttpAuthUsernamePassword();
    }

    public boolean hasFormData() {
        return this.mWebViewDatabase.hasFormData();
    }

    public void clearFormData() {
        this.mWebViewDatabase.clearFormData();
    }
}
