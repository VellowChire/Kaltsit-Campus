package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.CookieManager;
import android.webkit.GeolocationPermissions;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class BasicWebView extends WebView {

    /* JADX INFO: renamed from: a */
    protected InterfaceC6027d f22886a;

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.BasicWebView$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class C6025b extends WebChromeClient {
        private C6025b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
            if (callback != null) {
                callback.invoke(str, false, false);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.BasicWebView$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface InterfaceC6027d {
        /* JADX INFO: renamed from: a */
        void mo19670a();

        /* JADX INFO: renamed from: a */
        void mo19671a(Context context, String str, boolean z);
    }

    public BasicWebView(@NonNull Context context) {
        super(context);
        m19665a();
    }

    /* JADX INFO: renamed from: a */
    private void m19665a() {
        m19667d();
        m19666c();
    }

    /* JADX INFO: renamed from: c */
    private void m19666c() {
        setWebViewClient(new C6026c());
        setWebChromeClient(new C6025b());
    }

    /* JADX INFO: renamed from: d */
    private void m19667d() {
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setBuiltInZoomControls(false);
        settings.setLoadsImagesAutomatically(true);
        settings.setSupportZoom(false);
        settings.setUseWideViewPort(false);
        settings.setEnableSmoothTransition(true);
        settings.setLightTouchEnabled(false);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setSavePassword(false);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setMixedContentMode(0);
        WebView.setWebContentsDebuggingEnabled(false);
        settings.setCacheMode(-1);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setGeolocationEnabled(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        CookieManager cookieManager = CookieManager.getInstance();
        if (cookieManager != null) {
            cookieManager.setAcceptThirdPartyCookies(this, true);
        }
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setScrollBarStyle(0);
        setHorizontalScrollbarOverlay(false);
        setVerticalScrollbarOverlay(false);
    }

    /* JADX INFO: renamed from: b */
    public boolean m19669b() {
        int type = getHitTestResult().getType();
        return type == 7 || type == 8 || type == 4 || type == 2 || type == 3;
    }

    public void setWebViewClientListener(InterfaceC6027d interfaceC6027d) {
        this.f22886a = interfaceC6027d;
    }

    public BasicWebView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m19665a();
    }

    /* JADX INFO: renamed from: a */
    public boolean mo19668a(String str) {
        return str.startsWith("http");
    }

    public BasicWebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m19665a();
    }

    public BasicWebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m19665a();
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.BasicWebView$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6026c extends WebViewClient {
        private C6026c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            InterfaceC6027d interfaceC6027d = BasicWebView.this.f22886a;
            if (interfaceC6027d != null) {
                interfaceC6027d.mo19670a();
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
            }
            String string = webResourceRequest.getUrl().toString();
            if (!BasicWebView.this.mo19668a(string)) {
                return true;
            }
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            if (requestHeaders == null || requestHeaders.isEmpty()) {
                requestHeaders = new HashMap<>();
            }
            requestHeaders.put("X-Requested-With", "");
            webView.loadUrl(string, requestHeaders);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!BasicWebView.this.mo19668a(str)) {
                return true;
            }
            HashMap map = new HashMap();
            map.put("X-Requested-With", "");
            webView.loadUrl(str, map);
            return true;
        }
    }
}
