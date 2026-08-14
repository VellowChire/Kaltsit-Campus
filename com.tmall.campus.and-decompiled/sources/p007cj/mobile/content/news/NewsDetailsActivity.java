package p007cj.mobile.content.news;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.CJInterstitial;
import p007cj.mobile.content.ContentCommon;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.view.ScrollWebView;
import p007cj.mobile.view.ext.WebViewScrollListener;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class NewsDetailsActivity extends Activity {
    public Activity activity;
    public int clickCountNow;
    public int downTimeNow;
    public String html_data;
    public String interstitialId;
    public TextView tvReward;
    public String url;
    public ScrollWebView webView;
    public CJInterstitial cjInterstitial = new CJInterstitial();
    public int readCount = 3;
    public int downTempTime = 5000;
    public boolean isReward = false;
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.content.news.NewsDetailsActivity.4
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (NewsDetailsActivity.this.downTimeNow > 0 && NewsDetailsActivity.this.downTempTime <= 0) {
                NewsDetailsActivity.this.tvReward.setText("继续浏览" + (NewsDetailsActivity.this.downTimeNow / 1000) + "秒并且阅读" + NewsDetailsActivity.this.readCount + "篇新闻即可获得奖励，" + NewsDetailsActivity.this.clickCountNow + "/" + NewsDetailsActivity.this.readCount + "篇");
                NewsDetailsActivity.this.handler.sendEmptyMessageDelayed(1, 50L);
                return;
            }
            if (NewsDetailsActivity.this.downTimeNow <= 0 && NewsDetailsActivity.this.clickCountNow >= NewsDetailsActivity.this.readCount) {
                ContentCommon.rewardListener.onReward("");
                NewsDetailsActivity.this.tvReward.setVisibility(8);
                NewsDetailsActivity.this.isReward = false;
                Toast.makeText(NewsDetailsActivity.this.activity, "任务完成", 0).show();
                return;
            }
            if (NewsDetailsActivity.this.downTimeNow > 0) {
                NewsDetailsActivity newsDetailsActivity = NewsDetailsActivity.this;
                newsDetailsActivity.downTimeNow -= 50;
            }
            NewsDetailsActivity newsDetailsActivity2 = NewsDetailsActivity.this;
            newsDetailsActivity2.downTempTime -= 50;
            NewsDetailsActivity.this.tvReward.setText("继续浏览" + (NewsDetailsActivity.this.downTimeNow / 1000) + "秒并且阅读" + NewsDetailsActivity.this.readCount + "篇新闻即可获得奖励，" + NewsDetailsActivity.this.clickCountNow + "/" + NewsDetailsActivity.this.readCount + "篇");
            NewsDetailsActivity.this.handler.sendEmptyMessageDelayed(1, 50L);
        }
    };

    public class MyWebViewDownLoadListener implements DownloadListener {
        public MyWebViewDownLoadListener() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            NewsDetailsActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
    }

    private void initWebView(WebView webView) {
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDisplayZoomControls(false);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setUseWideViewPort(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setLoadWithOverviewMode(true);
        settings.setMixedContentMode(0);
        webView.setDownloadListener(new MyWebViewDownLoadListener());
        webView.setWebViewClient(new WebViewClient() { // from class: cj.mobile.content.news.NewsDetailsActivity.2
            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView2, SslErrorHandler sslErrorHandler, SslError sslError) {
                sslErrorHandler.cancel();
                super.onReceivedSslError(webView2, sslErrorHandler, sslError);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, WebResourceRequest webResourceRequest) {
                webView2.loadUrl(webResourceRequest.getUrl().toString());
                return true;
            }
        });
    }

    private void loadWeb(WebView webView, String str, String str2) {
        if (str2 != null && !str2.equals("")) {
            webView.loadDataWithBaseURL(null, str2.replaceAll("src=\"//", "src=\"http://"), "text/html", SymbolExpUtil.CHARSET_UTF8, null);
            return;
        }
        if (str.indexOf("http") != 0) {
            str = "https://" + str;
        }
        webView.loadUrl(str);
    }

    private void showInterstitial() {
        this.cjInterstitial.loadAd(this.activity, this.interstitialId, new CJInterstitialListener() { // from class: cj.mobile.content.news.NewsDetailsActivity.3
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
                NewsDetailsActivity.this.cjInterstitial.showAd(NewsDetailsActivity.this.activity);
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onShow() {
            }
        });
    }

    public void back(View view) {
        this.handler.removeMessages(1);
        Intent intent = new Intent();
        intent.putExtra("downTimeNow", this.downTimeNow);
        intent.putExtra("isReward", this.isReward);
        setResult(100, intent);
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1244R.layout.ly_activity_news_details);
        this.activity = this;
        this.html_data = getIntent().getStringExtra("html_data");
        this.url = getIntent().getStringExtra("url");
        this.interstitialId = getIntent().getStringExtra("interstitialId");
        this.downTimeNow = getIntent().getIntExtra("downTimeNow", 60000);
        this.clickCountNow = getIntent().getIntExtra("clickCountNow", 0);
        this.readCount = getIntent().getIntExtra("readCount", 3);
        this.isReward = getIntent().getBooleanExtra("isReward", false);
        this.webView = (ScrollWebView) findViewById(C1244R.id.web);
        this.tvReward = (TextView) findViewById(C1244R.id.tv_reward);
        initWebView(this.webView);
        loadWeb(this.webView, this.url, this.html_data);
        showInterstitial();
        this.webView.setScrollListener(new WebViewScrollListener() { // from class: cj.mobile.content.news.NewsDetailsActivity.1
            @Override // p007cj.mobile.view.ext.WebViewScrollListener
            public void onScroll(int i, int i2, int i3, int i4) {
                NewsDetailsActivity.this.downTempTime = 5000;
            }
        });
        if (this.isReward) {
            this.tvReward.setVisibility(0);
            this.handler.sendEmptyMessageDelayed(1, 50L);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return true;
    }
}
