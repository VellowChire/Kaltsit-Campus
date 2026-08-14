package com.alibaba.wireless.security.open.middletier.p036fc.p037ui;

import android.content.Context;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.extra.p001uc.WVUCWebViewClient;
import com.alibaba.wireless.security.open.middletier.p036fc.p037ui.IBXWebview;
import com.p1574uc.webview.export.DownloadListener;
import com.p1574uc.webview.export.WebView;

/* JADX INFO: loaded from: classes2.dex */
public class BXWVWebview extends WVUCWebView implements IBXWebview {

    /* JADX INFO: renamed from: a */
    IUrlVerifyCallback f4592a;

    public BXWVWebview(Context context, String str) {
        super(context);
        this.f4592a = null;
        getSettings().setTextZoom(100);
        try {
            removeJavascriptInterface("searchBoxJavaBridge_");
            removeJavascriptInterface("accessibility");
            removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable unused) {
        }
    }

    @Override // com.alibaba.wireless.security.open.middletier.p036fc.p037ui.IBXWebview
    public void bxDestroy() {
        setVisibility(8);
        removeAllViews();
        coreDestroy();
    }

    @Override // com.alibaba.wireless.security.open.middletier.p036fc.p037ui.IBXWebview
    public void bxLoadUrl(String str) {
        loadUrl(str);
    }

    @Override // com.alibaba.wireless.security.open.middletier.p036fc.p037ui.IBXWebview
    public void bxSetUp(Context context, IUrlVerifyCallback iUrlVerifyCallback, final IBXWebview.IBXDownloadService iBXDownloadService) {
        this.f4592a = iUrlVerifyCallback;
        setWebViewClient(new WVUCWebViewClient(context) { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.BXWVWebview.1
            @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                IUrlVerifyCallback iUrlVerifyCallback2 = BXWVWebview.this.f4592a;
                if (iUrlVerifyCallback2 == null || !iUrlVerifyCallback2.shouldOverrideUrlLoading(str)) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                return true;
            }
        });
        if (iBXDownloadService != null) {
            setDownloadListener(new DownloadListener(this) { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.BXWVWebview.2
                @Override // com.p1574uc.webview.export.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    iBXDownloadService.startDownload(str, str3);
                }
            });
        }
    }
}
