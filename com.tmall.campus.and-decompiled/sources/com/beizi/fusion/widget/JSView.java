package com.beizi.fusion.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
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
public class JSView extends WebView {

    /* JADX INFO: renamed from: a */
    private TaskBean.BackTaskArrayBean f27242a;

    /* JADX INFO: renamed from: b */
    private int f27243b;

    /* JADX INFO: renamed from: c */
    private Context f27244c;

    /* JADX INFO: renamed from: d */
    private Handler f27245d;

    /* JADX INFO: renamed from: com.beizi.fusion.widget.JSView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class HandlerC6717a extends Handler {
        public HandlerC6717a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 1) {
                return;
            }
            if (JSView.this.f27243b > 0) {
                JSView.this.load();
            } else {
                JSView.this.m25413a();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.JSView$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6718b extends WebChromeClient {
        public C6718b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.JSView$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6719c extends WebViewClient {

        /* JADX INFO: renamed from: com.beizi.fusion.widget.JSView$c$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements ValueCallback {
            public a() {
            }

            @Override // android.webkit.ValueCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onReceiveValue(String str) {
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.widget.JSView$c$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                List<String> report;
                if (JSView.this.f27242a == null || (report = JSView.this.f27242a.getReport()) == null || report.size() <= 0) {
                    return;
                }
                for (int i = 0; i < report.size(); i++) {
                    if (!TextUtils.isEmpty(report.get(i))) {
                        if (AbstractC6460o9.m23493a(AbstractC6558ro.m24327a(JSView.this.f27244c, report.get(i), null), JSView.this.f27242a.getUserAgent()) != null) {
                            EventCar.getInstance(JSView.this.f27244c).goRoadWithoutThread(new EventBean(C6508q1.f25814u, "", "520.200", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                        } else {
                            EventCar.getInstance(JSView.this.f27244c).goRoadWithoutThread(new EventBean(C6508q1.f25814u, "", "520.500", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                        }
                        try {
                            Thread.sleep(JSView.this.f27242a.getSleepTime());
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }

        public C6719c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            List<String> action = JSView.this.f27242a.getAction();
            if (action != null && action.size() > 0) {
                for (int i = 0; i < action.size(); i++) {
                    if (!TextUtils.isEmpty(action.get(i))) {
                        JSView.this.evaluateJavascript("javascript:" + action.get(i) + "()", new a());
                    }
                }
            }
            C6677w3.m25192b().m25197f().execute(new b());
            JSView.this.f27245d.sendEmptyMessageDelayed(1, JSView.this.f27242a.getShowTime());
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            JSView.this.m25414b();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            JSView.this.m25414b();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            JSView.this.m25414b();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            webView.loadUrl(str);
            return true;
        }
    }

    public JSView(Context context) {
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
        setWebChromeClient(new C6718b());
        setWebViewClient(new C6719c());
    }

    public void load() {
        TaskBean.BackTaskArrayBean backTaskArrayBean = this.f27242a;
        if (backTaskArrayBean == null || TextUtils.isEmpty(backTaskArrayBean.getContentUrl())) {
            return;
        }
        loadUrl(this.f27242a.getContentUrl());
        this.f27243b--;
    }

    public JSView(Context context, TaskBean.BackTaskArrayBean backTaskArrayBean) {
        this(context, null, 0);
        this.f27244c = context;
        this.f27242a = backTaskArrayBean;
        this.f27243b = backTaskArrayBean.getRepeatCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25413a() {
        try {
            EventCar.getInstance(this.f27244c).goRoad(new EventBean(C6508q1.f25814u, "", "510.200", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
            clearCache(true);
            clearHistory();
            clearFormData();
            destroy();
            Handler handler = this.f27245d;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m25414b() {
        EventCar.getInstance(this.f27244c).goRoad(new EventBean(C6508q1.f25814u, "", "510.500", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
    }

    public JSView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27243b = 1;
        this.f27245d = new HandlerC6717a();
        try {
            init();
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
