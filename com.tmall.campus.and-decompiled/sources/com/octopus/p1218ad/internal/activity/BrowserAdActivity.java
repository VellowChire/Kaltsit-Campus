package com.octopus.p1218ad.internal.activity;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.octopus.p1218ad.C17080R;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.p1260c.C17248p;
import com.octopus.p1218ad.internal.utilities.ViewUtil;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes6.dex */
public class BrowserAdActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public static LinkedList<WebView> f63226a = new LinkedList<>();

    /* JADX INFO: renamed from: b */
    private int f63227b;

    /* JADX INFO: renamed from: c */
    private WebView f63228c;

    /* JADX INFO: renamed from: d */
    private TextView f63229d;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C17080R.layout.oct_activity_in_app_browser);
        WebView webViewPoll = f63226a.poll();
        this.f63228c = webViewPoll;
        if (webViewPoll == null) {
            m74644a();
            return;
        }
        webViewPoll.getSettings();
        this.f63227b = getIntent().getIntExtra("REPEAT_NUM", 0);
        this.f63229d = (TextView) findViewById(C17080R.id.tv_title);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        getWindow().setAttributes(attributes);
        WebView webView = (WebView) findViewById(C17080R.id.web_view);
        webView.getSettings().setSavePassword(false);
        ViewGroup.LayoutParams layoutParams = webView.getLayoutParams();
        ViewGroup viewGroup = (ViewGroup) webView.getParent();
        int iIndexOfChild = viewGroup.indexOfChild(webView);
        viewGroup.removeView(webView);
        ViewUtil.removeChildFromParent(this.f63228c);
        this.f63228c.setLayoutParams(layoutParams);
        this.f63228c.getSettings().setUseWideViewPort(true);
        this.f63228c.getSettings().setLoadWithOverviewMode(true);
        WebView.setWebContentsDebuggingEnabled(false);
        viewGroup.addView(this.f63228c, iIndexOfChild);
        final ProgressBar progressBar = (ProgressBar) findViewById(C17080R.id.progress_bar);
        this.f63228c.setDownloadListener(new DownloadListener() { // from class: com.octopus.ad.internal.activity.BrowserAdActivity.1
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                try {
                    BrowserAdActivity.this.f63228c.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    BrowserAdActivity.this.m74644a();
                } catch (Exception e) {
                    C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                }
            }
        });
        this.f63228c.setWebViewClient(new WebViewClient() { // from class: com.octopus.ad.internal.activity.BrowserAdActivity.2
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                return true;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                if (str.startsWith("http")) {
                    return false;
                }
                BrowserAdActivity.this.m74646a(str);
                return true;
            }
        });
        this.f63228c.setWebChromeClient(new WebChromeClient() { // from class: com.octopus.ad.internal.activity.BrowserAdActivity.3
            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView2, String str) {
                super.onReceivedTitle(webView2, str);
                if (BrowserAdActivity.this.f63229d == null || TextUtils.isEmpty(str) || str.startsWith("http")) {
                    return;
                }
                BrowserAdActivity.this.f63229d.setText(str);
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView2, int i) {
                if (i < 100 && progressBar.getVisibility() == 8) {
                    progressBar.setVisibility(0);
                }
                progressBar.setProgress(i);
                if (i == 100) {
                    progressBar.setVisibility(8);
                }
            }
        });
        ((ImageView) findViewById(C17080R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: com.octopus.ad.internal.activity.BrowserAdActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BrowserAdActivity.this.m74644a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74646a(String str) {
        Uri uri = C17248p.m75148a(str) ? null : Uri.parse(str);
        if (uri == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.setFlags(268435456);
        try {
            startActivity(intent);
            if (this.f63227b == 0) {
                m74644a();
            }
            this.f63227b--;
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        C17177f.m74449a("OctopusAd", "...........................backPressed...........................");
        WebView webView = this.f63228c;
        if (webView != null && webView.canGoBack()) {
            this.f63228c.goBack();
            C17177f.m74449a("OctopusAd", " mWebView.goBack()");
        } else {
            m74644a();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        C17306q.m75560a().f64258m.remove("dpForbid");
        WebView webView = this.f63228c;
        if (webView != null) {
            webView.setDownloadListener(null);
            this.f63228c.setWebChromeClient(null);
            this.f63228c.setWebViewClient(null);
            ViewUtil.removeChildFromParent(this.f63228c);
        }
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74644a() {
        if (this.f63227b != 100) {
            finish();
        }
    }
}
