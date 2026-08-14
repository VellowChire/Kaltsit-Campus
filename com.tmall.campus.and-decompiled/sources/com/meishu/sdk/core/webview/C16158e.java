package com.meishu.sdk.core.webview;

import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.meishu.sdk.core.utils.LogUtil;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.e */
/* JADX INFO: compiled from: FreedomWebChromeClient.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16158e extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    public final C16160g f60410a;

    public C16158e(String str, @NotNull C16160g c16160g) {
        this.f60410a = c16160g;
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        int iM72047a;
        super.onReceivedTitle(webView, str);
        LogUtil.dev("FreedomWebViewClient", "onReceivedTitle:" + str);
        try {
            String url = webView.getUrl();
            if (!C16181q.m72068a(url) && ((iM72047a = this.f60410a.m72047a(url)) == 404 || iM72047a >= 500)) {
                webView.stopLoading();
                try {
                    String str2 = C16181q.f60439h;
                    if (!TextUtils.isEmpty(str2)) {
                        webView.loadDataWithBaseURL("file:///android_asset/", str2, "text/html", "UTF-8", null);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
