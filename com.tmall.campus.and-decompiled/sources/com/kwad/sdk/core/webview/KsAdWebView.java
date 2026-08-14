package com.kwad.sdk.core.webview;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1119i.C15046a;
import com.kwad.sdk.core.p1119i.InterfaceC15048c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.webview.p1133a.C15226a;
import com.kwad.sdk.core.webview.p1133a.C15227b;
import com.kwad.sdk.core.webview.p1133a.C15228c;
import com.kwad.sdk.core.webview.p1134b.p1137c.C15237b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15523a;
import com.kwad.sdk.utils.C15609cb;
import com.kwad.sdk.utils.C15611cd;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class KsAdWebView extends C15239c {

    /* JADX INFO: renamed from: HK */
    private long f59656HK;

    /* JADX INFO: renamed from: NL */
    private C15228c.a f59657NL;
    private C15228c bcc;
    private String bcd;
    private boolean bce;

    @Nullable
    private C15247d bcf;
    private String mUniqueId;

    /* JADX INFO: renamed from: com.kwad.sdk.core.webview.KsAdWebView$b */
    public interface InterfaceC15221b {
        void onFailed();

        void onSuccess();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.webview.KsAdWebView$c */
    public interface InterfaceC15222c {
        /* JADX INFO: renamed from: uu */
        void mo64250uu();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.webview.KsAdWebView$d */
    public interface InterfaceC15223d {
        boolean shouldOverrideUrlLoading(WebView webView, String str);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.webview.KsAdWebView$e */
    public interface InterfaceC15224e {
        void onPageFinished();

        void onPageStart();

        void onReceivedHttpError(int i, String str, String str2);
    }

    private void setAccessibilityStateDisable(Context context) {
    }

    public KsAdWebView(Context context) {
        super(context);
        this.bce = false;
        init(context);
    }

    public KsAdWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.bce = false;
        init(context);
    }

    public KsAdWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.bce = false;
        init(context);
    }

    public KsAdWebView(Context context, AttributeSet attributeSet, int i, boolean z) {
        super(context, attributeSet, i, z);
        this.bce = false;
        init(context);
    }

    public void setClientConfig(C15228c.a aVar) {
        this.bcc.setClientConfig(aVar);
        C15228c.a aVar2 = this.f59657NL;
        if (aVar2 == null || !aVar2.m69475PD()) {
            return;
        }
        this.bcf = new C15247d();
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C15228c.a aVar;
        if (motionEvent.getAction() == 1 && (aVar = this.f59657NL) != null) {
            aVar.m69484aR(System.currentTimeMillis());
        }
        return super.onTouchEvent(motionEvent);
    }

    public String getUniqueId() {
        return this.mUniqueId;
    }

    public String getLoadUrl() {
        return this.bcd;
    }

    public long getLoadTime() {
        return this.f59656HK;
    }

    public C15228c.a getClientConfig() {
        return this.f59657NL;
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        m69460a(getContext(), getSettings());
        C15237b.m69570fT(this.mUniqueId);
        this.bcd = str;
        this.f59656HK = System.currentTimeMillis();
        super.loadUrl(str);
    }

    private void init(Context context) {
        C14994c.m68254i("KsAdWebView", "init");
        setAccessibilityStateDisable(context);
        WebSettings webSettingsM71323b = C15611cd.m71323b(this);
        webSettingsM71323b.setUseWideViewPort(true);
        webSettingsM71323b.setDomStorageEnabled(true);
        setVerticalScrollBarEnabled(false);
        C15228c c15228c = new C15228c() { // from class: com.kwad.sdk.core.webview.KsAdWebView.1
            @Override // com.kwad.sdk.core.webview.p1133a.C15228c, android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                if (KsAdWebView.this.bcf != null) {
                    C15247d unused = KsAdWebView.this.bcf;
                    C15247d.m69573d(KsAdWebView.this.f59657NL);
                }
            }

            @Override // com.kwad.sdk.core.webview.p1133a.C15228c, android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (KsAdWebView.this.bcf != null) {
                    KsAdWebView.this.bcf.m69576c(KsAdWebView.this.f59657NL);
                }
                if (KsAdWebView.this.bcf == null || KsAdWebView.this.bce || KsAdWebView.this.getProgress() < 100) {
                    return;
                }
                KsAdWebView.this.bcf.m69577e(KsAdWebView.this.f59657NL);
            }
        };
        this.bcc = c15228c;
        c15228c.m69470S(this.mUniqueId);
        setWebViewClient(this.bcc);
        setWebChromeClient(new C15227b());
        setDownloadListener(new C15220a(this, (byte) 0));
        this.f59657NL = new C15228c.a(getContext());
    }

    /* JADX INFO: renamed from: a */
    private void m69460a(Context context, WebSettings webSettings) {
        boolean zM69477PF;
        boolean zM69478PG;
        String userAgentString = webSettings.getUserAgentString();
        C15228c.a aVar = this.f59657NL;
        if (aVar != null) {
            zM69477PF = aVar.m69477PF();
            zM69478PG = this.f59657NL.m69478PG();
        } else {
            zM69477PF = false;
            zM69478PG = false;
        }
        InterfaceC15048c interfaceC15048cM68528k = C15046a.m68528k(zM69477PF, zM69478PG);
        C14994c.m68247d("KsAdWebView", "setWebViewUserAgent: uaGetter：" + interfaceC15048cM68528k);
        String str = userAgentString + interfaceC15048cM68528k.mo68542ce(context);
        C14994c.m68247d("KsAdWebView", "setWebViewUserAgent: " + str);
        webSettings.setUserAgentString(str);
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        if (C14250a.f59543pe.booleanValue() && !(webViewClient instanceof C15226a)) {
            throw new IllegalArgumentException("Not supported set webViewClient, please check it");
        }
        super.setWebViewClient(webViewClient);
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        if (C14250a.f59543pe.booleanValue() && !(webChromeClient instanceof C15227b)) {
            throw new IllegalArgumentException("client is not instanceof KSWebChromeClient");
        }
        super.setWebChromeClient(webChromeClient);
    }

    @Override // com.kwad.sdk.core.webview.C15239c, android.webkit.WebView
    public void destroy() {
        this.bce = true;
        super.destroy();
        C15228c.a aVar = this.f59657NL;
        if (aVar != null) {
            aVar.release();
            this.f59657NL = null;
        }
        C15228c c15228c = this.bcc;
        if (c15228c != null) {
            c15228c.destroy();
            this.bcc = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C15228c.a getReadyClientConfig() {
        C15228c c15228c = this.bcc;
        if (c15228c == null || c15228c.getClientConfig() == null) {
            return null;
        }
        return this.bcc.getClientConfig();
    }

    public final void onActivityCreate() {
        C15247d c15247d = this.bcf;
        if (c15247d != null) {
            c15247d.m69574a(this.f59657NL);
        }
    }

    public final void onActivityDestroy() {
        this.bce = true;
        release();
        C15247d c15247d = this.bcf;
        if (c15247d != null) {
            c15247d.m69575b(this.f59657NL);
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.webview.KsAdWebView$a */
    public class C15220a implements DownloadListener {
        private C15220a() {
        }

        public /* synthetic */ C15220a(KsAdWebView ksAdWebView, byte b) {
            this();
        }

        @Override // android.webkit.DownloadListener
        public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            boolean zM71322r = C15609cb.m71322r(KsAdWebView.this, 100);
            C14994c.m68247d("KsAdWebView", "onDownloadStart: currentVisible " + zM71322r);
            if (zM71322r) {
                if (KsAdWebView.this.f59657NL == null || KsAdWebView.this.f59657NL.m69476PE()) {
                    if (KsAdWebView.this.f59657NL != null && KsAdWebView.this.f59657NL.getAdTemplate() != null && KsAdWebView.this.f59657NL.m69474PC()) {
                        C15136e.m69168eO(KsAdWebView.this.f59657NL.getAdTemplate()).adConversionInfo.appDownloadUrl = str;
                        KsAdWebView.this.f59657NL.getAdTemplate().isWebViewDownload = true;
                        C15228c.a readyClientConfig = KsAdWebView.this.getReadyClientConfig();
                        if (readyClientConfig != null) {
                            readyClientConfig.m69495fo(KsAdWebView.this.f59657NL.getAdTemplate());
                        }
                        ((InterfaceC15523a) ServiceProvider.get(InterfaceC15523a.class)).mo70107k(C15668m.wrapContextIfNeed(KsAdWebView.this.getContext()), KsAdWebView.this.f59657NL.getAdTemplate());
                        return;
                    }
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                        intent.setFlags(268435456);
                        KsAdWebView.this.getContext().startActivity(intent);
                    } catch (Exception e) {
                        C14994c.printStackTrace(e);
                    }
                }
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        C15228c.a aVar = this.f59657NL;
        if (aVar == null || aVar.m69499ut() == null) {
            return;
        }
        this.f59657NL.m69499ut().mo64250uu();
    }
}
