package com.alipay.sdk.p048m.p090x;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.JsPromptResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p087u.C3783k;
import com.alipay.sdk.p048m.p087u.C3786n;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.alipay.sdk.m.x.e */
/* JADX INFO: loaded from: classes2.dex */
public class C3794e extends LinearLayout {

    /* JADX INFO: renamed from: m */
    public static Handler f5720m = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public ImageView f5721a;

    /* JADX INFO: renamed from: b */
    public TextView f5722b;

    /* JADX INFO: renamed from: c */
    public ImageView f5723c;

    /* JADX INFO: renamed from: d */
    public ProgressBar f5724d;

    /* JADX INFO: renamed from: e */
    public WebView f5725e;

    /* JADX INFO: renamed from: f */
    public final e f5726f;

    /* JADX INFO: renamed from: g */
    public f f5727g;

    /* JADX INFO: renamed from: h */
    public g f5728h;

    /* JADX INFO: renamed from: i */
    public h f5729i;

    /* JADX INFO: renamed from: j */
    public final C3770a f5730j;

    /* JADX INFO: renamed from: k */
    public View.OnClickListener f5731k;

    /* JADX INFO: renamed from: l */
    public final float f5732l;

    /* JADX INFO: renamed from: com.alipay.sdk.m.x.e$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: com.alipay.sdk.m.x.e$a$a, reason: collision with other inner class name */
        public class RunnableC25884a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ View f5734a;

            public RunnableC25884a(View view) {
                this.f5734a = view;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f5734a.setEnabled(true);
            }
        }

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h hVar = C3794e.this.f5729i;
            if (hVar != null) {
                view.setEnabled(false);
                C3794e.f5720m.postDelayed(new RunnableC25884a(view), 256L);
                if (view == C3794e.this.f5721a) {
                    hVar.mo3107b(C3794e.this);
                } else if (view == C3794e.this.f5723c) {
                    hVar.mo3101a(C3794e.this);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.x.e$b */
    public class b implements DownloadListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f5736a;

        public b(Context context) {
            this.f5736a = context;
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                this.f5736a.startActivity(intent);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.x.e$c */
    public class c extends WebChromeClient {
        public c() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            return C3794e.this.f5727g.mo3106a(C3794e.this, str, str2, str3, jsPromptResult);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (!C3794e.this.f5726f.f5741b) {
                C3794e.this.f5724d.setVisibility(8);
            } else {
                if (i > 90) {
                    C3794e.this.f5724d.setVisibility(4);
                    return;
                }
                if (C3794e.this.f5724d.getVisibility() == 4) {
                    C3794e.this.f5724d.setVisibility(0);
                }
                C3794e.this.f5724d.setProgress(i);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            C3794e.this.f5727g.mo3109c(C3794e.this, str);
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.x.e$d */
    public class d extends WebViewClient {
        public d() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if (C3794e.this.f5728h.mo3108b(C3794e.this, str)) {
                return;
            }
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            if (C3794e.this.f5728h.mo3111d(C3794e.this, str)) {
                return;
            }
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            if (C3794e.this.f5728h.mo3103a(C3794e.this, i, str, str2)) {
                return;
            }
            super.onReceivedError(webView, i, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            if (C3794e.this.f5728h.mo3104a(C3794e.this, sslErrorHandler, sslError)) {
                return;
            }
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (C3794e.this.f5728h.mo3105a(C3794e.this, str)) {
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.x.e$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public boolean f5740a;

        /* JADX INFO: renamed from: b */
        public boolean f5741b;

        public e(boolean z, boolean z2) {
            this.f5740a = z;
            this.f5741b = z2;
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.x.e$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        boolean mo3106a(C3794e c3794e, String str, String str2, String str3, JsPromptResult jsPromptResult);

        /* JADX INFO: renamed from: c */
        void mo3109c(C3794e c3794e, String str);
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.x.e$g */
    public interface g {
        /* JADX INFO: renamed from: a */
        boolean mo3103a(C3794e c3794e, int i, String str, String str2);

        /* JADX INFO: renamed from: a */
        boolean mo3104a(C3794e c3794e, SslErrorHandler sslErrorHandler, SslError sslError);

        /* JADX INFO: renamed from: a */
        boolean mo3105a(C3794e c3794e, String str);

        /* JADX INFO: renamed from: b */
        boolean mo3108b(C3794e c3794e, String str);

        /* JADX INFO: renamed from: d */
        boolean mo3111d(C3794e c3794e, String str);
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.x.e$h */
    public interface h {
        /* JADX INFO: renamed from: a */
        void mo3101a(C3794e c3794e);

        /* JADX INFO: renamed from: b */
        void mo3107b(C3794e c3794e);
    }

    public C3794e(Context context, C3770a c3770a, e eVar) {
        this(context, null, c3770a, eVar);
    }

    public ImageView getBackButton() {
        return this.f5721a;
    }

    public ProgressBar getProgressbar() {
        return this.f5724d;
    }

    public ImageView getRefreshButton() {
        return this.f5723c;
    }

    public TextView getTitle() {
        return this.f5722b;
    }

    public String getUrl() {
        return this.f5725e.getUrl();
    }

    public WebView getWebView() {
        return this.f5725e;
    }

    public void setChromeProxy(f fVar) {
        this.f5727g = fVar;
        if (fVar == null) {
            this.f5725e.setWebChromeClient(null);
        } else {
            this.f5725e.setWebChromeClient(new c());
        }
    }

    public void setWebClientProxy(g gVar) {
        this.f5728h = gVar;
        if (gVar == null) {
            this.f5725e.setWebViewClient(null);
        } else {
            this.f5725e.setWebViewClient(new d());
        }
    }

    public void setWebEventProxy(h hVar) {
        this.f5729i = hVar;
    }

    public C3794e(Context context, AttributeSet attributeSet, C3770a c3770a, e eVar) {
        super(context, attributeSet);
        this.f5731k = new a();
        this.f5726f = eVar == null ? new e(false, false) : eVar;
        this.f5730j = c3770a;
        this.f5732l = context.getResources().getDisplayMetrics().density;
        setOrientation(1);
        m3116a(context);
        m3119b(context);
        m3121c(context);
    }

    /* JADX INFO: renamed from: a */
    private void m3116a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setBackgroundColor(-218103809);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setVisibility(this.f5726f.f5740a ? 0 : 8);
        ImageView imageView = new ImageView(context);
        this.f5721a = imageView;
        imageView.setOnClickListener(this.f5731k);
        ImageView imageView2 = this.f5721a;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        this.f5721a.setImageDrawable(C3783k.m2986a(C3783k.f5613a, context));
        this.f5721a.setPadding(m3114a(12), 0, m3114a(12), 0);
        linearLayout.addView(this.f5721a, new LinearLayout.LayoutParams(-2, -2));
        View view = new View(context);
        view.setBackgroundColor(-2500135);
        linearLayout.addView(view, new LinearLayout.LayoutParams(m3114a(1), m3114a(25)));
        TextView textView = new TextView(context);
        this.f5722b = textView;
        textView.setTextColor(-15658735);
        this.f5722b.setTextSize(17.0f);
        this.f5722b.setMaxLines(1);
        this.f5722b.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(m3114a(17), 0, 0, 0);
        layoutParams.weight = 1.0f;
        linearLayout.addView(this.f5722b, layoutParams);
        ImageView imageView3 = new ImageView(context);
        this.f5723c = imageView3;
        imageView3.setOnClickListener(this.f5731k);
        this.f5723c.setScaleType(scaleType);
        this.f5723c.setImageDrawable(C3783k.m2986a(C3783k.f5614b, context));
        this.f5723c.setPadding(m3114a(12), 0, m3114a(12), 0);
        linearLayout.addView(this.f5723c, new LinearLayout.LayoutParams(-2, -2));
        addView(linearLayout, new LinearLayout.LayoutParams(-1, m3114a(48)));
    }

    /* JADX INFO: renamed from: c */
    private void m3121c(Context context) {
        WebView webView = new WebView(context);
        this.f5725e = webView;
        webView.setVerticalScrollbarOverlay(true);
        m3127a(this.f5725e, context);
        WebSettings settings = this.f5725e.getSettings();
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setSupportMultipleWindows(true);
        settings.setUseWideViewPort(true);
        settings.setAppCacheMaxSize(5242880L);
        settings.setAppCachePath(context.getCacheDir().getAbsolutePath());
        settings.setAllowFileAccess(false);
        settings.setTextSize(WebSettings.TextSize.NORMAL);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setAppCacheEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setCacheMode(1);
        settings.setDomStorageEnabled(true);
        settings.setAllowContentAccess(false);
        this.f5725e.setVerticalScrollbarOverlay(true);
        this.f5725e.setDownloadListener(new b(context));
        try {
            try {
                this.f5725e.removeJavascriptInterface("searchBoxJavaBridge_");
                this.f5725e.removeJavascriptInterface("accessibility");
                this.f5725e.removeJavascriptInterface("accessibilityTraversal");
            } catch (Exception unused) {
                Method method = this.f5725e.getClass().getMethod("removeJavascriptInterface", new Class[0]);
                if (method != null) {
                    method.invoke(this.f5725e, "searchBoxJavaBridge_");
                    method.invoke(this.f5725e, "accessibility");
                    method.invoke(this.f5725e, "accessibilityTraversal");
                }
            }
        } catch (Throwable unused2) {
        }
        AbstractC3792c.m3083a(this.f5725e);
        addView(this.f5725e, new LinearLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: renamed from: b */
    private void m3119b(Context context) {
        ProgressBar progressBar = new ProgressBar(context, null, R.style.Widget.ProgressBar.Horizontal);
        this.f5724d = progressBar;
        progressBar.setProgressDrawable(context.getResources().getDrawable(R.drawable.progress_horizontal));
        this.f5724d.setMax(100);
        this.f5724d.setBackgroundColor(-218103809);
        addView(this.f5724d, new LinearLayout.LayoutParams(-1, m3114a(2)));
    }

    /* JADX INFO: renamed from: a */
    public void m3127a(WebView webView, Context context) {
        String userAgentString = webView.getSettings().getUserAgentString();
        webView.getSettings().setUserAgentString(userAgentString + C3786n.m3048g(context));
    }

    /* JADX INFO: renamed from: a */
    public void m3128a(String str) {
        this.f5725e.loadUrl(str);
        AbstractC3792c.m3083a(this.f5725e);
    }

    /* JADX INFO: renamed from: a */
    public void m3129a(String str, byte[] bArr) {
        this.f5725e.postUrl(str, bArr);
    }

    /* JADX INFO: renamed from: a */
    public void m3126a() {
        removeAllViews();
        this.f5725e.removeAllViews();
        this.f5725e.setWebViewClient(null);
        this.f5725e.setWebChromeClient(null);
        this.f5725e.destroy();
    }

    /* JADX INFO: renamed from: a */
    private int m3114a(int i) {
        return (int) (i * this.f5732l);
    }
}
