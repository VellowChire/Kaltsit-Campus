package com.beizi.fusion.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.beizi.fusion.AbstractC6460o9;
import com.beizi.fusion.AbstractC6558ro;
import com.beizi.fusion.C6508q1;
import com.beizi.fusion.C6677w3;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.events.EventCar;
import com.beizi.fusion.model.TaskBean;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class LandingView extends WebView {

    /* JADX INFO: renamed from: a */
    private TaskBean.BackTaskArrayBean f27251a;

    /* JADX INFO: renamed from: b */
    private int f27252b;

    /* JADX INFO: renamed from: c */
    private Context f27253c;

    /* JADX INFO: renamed from: d */
    private Handler f27254d;

    /* JADX INFO: renamed from: com.beizi.fusion.widget.LandingView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class HandlerC6720a extends Handler {
        public HandlerC6720a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 1) {
                return;
            }
            if (LandingView.this.f27252b > 0) {
                LandingView.this.load();
            } else {
                LandingView.this.m25422a();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.LandingView$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6721b extends WebChromeClient {
        public C6721b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.LandingView$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6722c extends WebViewClient {

        /* JADX INFO: renamed from: com.beizi.fusion.widget.LandingView$c$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                List<String> report;
                if (LandingView.this.f27251a == null || (report = LandingView.this.f27251a.getReport()) == null || report.size() <= 0) {
                    return;
                }
                for (int i = 0; i < report.size(); i++) {
                    if (!TextUtils.isEmpty(report.get(i))) {
                        if (AbstractC6460o9.m23493a(AbstractC6558ro.m24327a(LandingView.this.f27253c, report.get(i), null), LandingView.this.f27251a.getUserAgent()) != null) {
                            EventCar.getInstance(LandingView.this.f27253c).goRoadWithoutThread(new EventBean(C6508q1.f25814u, "", "520.200", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                        } else {
                            EventCar.getInstance(LandingView.this.f27253c).goRoadWithoutThread(new EventBean(C6508q1.f25814u, "", "520.500", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                        }
                        try {
                            Thread.sleep(LandingView.this.f27251a.getSleepTime());
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }

        public C6722c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            C6677w3.m25192b().m25197f().execute(new a());
            LandingView.this.f27254d.sendEmptyMessageDelayed(1, LandingView.this.f27251a.getShowTime());
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            LandingView.this.m25423b();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            LandingView.this.m25423b();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            LandingView.this.m25423b();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            webView.loadUrl(str);
            return true;
        }
    }

    public LandingView(Context context) {
        this(context, null);
    }

    public void init() {
        WebSettings settings = getSettings();
        settings.setSavePassword(false);
        WebView.setWebContentsDebuggingEnabled(false);
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setAllowFileAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        setWebChromeClient(new C6721b());
        setWebViewClient(new C6722c());
    }

    public void load() {
        TaskBean.BackTaskArrayBean backTaskArrayBean = this.f27251a;
        if (backTaskArrayBean == null || TextUtils.isEmpty(backTaskArrayBean.getContentUrl())) {
            return;
        }
        loadUrl(this.f27251a.getContentUrl());
        this.f27252b--;
    }

    public LandingView(Context context, TaskBean.BackTaskArrayBean backTaskArrayBean) {
        this(context, null, 0);
        this.f27253c = context;
        this.f27251a = backTaskArrayBean;
        this.f27252b = backTaskArrayBean.getRepeatCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25422a() {
        try {
            EventCar.getInstance(this.f27253c).goRoad(new EventBean(C6508q1.f25814u, "", "510.200", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
            clearCache(true);
            clearHistory();
            clearFormData();
            destroy();
            Handler handler = this.f27254d;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m25423b() {
        EventCar.getInstance(this.f27253c).goRoad(new EventBean(C6508q1.f25814u, "", "510.500", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
    }

    public LandingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27252b = 1;
        this.f27254d = new HandlerC6720a();
        try {
            init();
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
