package p007cj.mobile.content;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import p007cj.mobile.CJInterstitial;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class ContentWebViewActivity extends Activity {
    public Activity activity;
    public CJInterstitial cwInterstitial = new CJInterstitial();
    public String interstitialId;
    public String rewardId;
    public WebView webView;

    public class MyWebViewDownLoadListener implements DownloadListener {
        public MyWebViewDownLoadListener() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            ContentWebViewActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
    }

    @SuppressLint({"JavascriptInterface"})
    private void initWebView(WebView webView) {
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setDisplayZoomControls(false);
        settings.setDomStorageEnabled(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setUseWideViewPort(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setLoadWithOverviewMode(true);
        settings.setMixedContentMode(0);
        webView.setDownloadListener(new MyWebViewDownLoadListener());
        webView.addJavascriptInterface(new JSListener(this, webView, this.rewardId), "sdkManager");
        webView.setWebViewClient(new WebViewClient() { // from class: cj.mobile.content.ContentWebViewActivity.1
            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView2, SslErrorHandler sslErrorHandler, SslError sslError) {
                sslErrorHandler.cancel();
                super.onReceivedSslError(webView2, sslErrorHandler, sslError);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                if (str.startsWith("http")) {
                    return false;
                }
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    intent.addFlags(270532608);
                    ContentWebViewActivity.this.startActivity(intent);
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            }
        });
    }

    private void showInterstitial() {
        this.cwInterstitial.loadAd(this, this.interstitialId, new CJInterstitialListener() { // from class: cj.mobile.content.ContentWebViewActivity.2
            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onClick() {
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onClose() {
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onError(String str, String str2) {
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onLoad() {
                ContentWebViewActivity.this.cwInterstitial.showAd(ContentWebViewActivity.this.activity);
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onShow() {
            }
        });
    }

    public void loadUrl(String str) {
        this.webView.loadUrl(str);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1244R.layout.ly_activity_content_webview);
        this.webView = (WebView) findViewById(C1244R.id.web);
        this.activity = this;
        this.rewardId = getIntent().getStringExtra("rewardId");
        this.interstitialId = getIntent().getStringExtra("interstitialId");
        String stringExtra = getIntent().getStringExtra("url");
        showInterstitial();
        initWebView(this.webView);
        loadUrl(stringExtra);
    }
}
