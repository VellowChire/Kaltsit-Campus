package com.kwad.sdk.core.webview.p1133a;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.taobao.windvane.extra.p001uc.WVUCWebViewClient;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14553a;
import com.kwad.sdk.core.download.p1111a.C15005b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1134b.p1137c.C15237b;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.a.c */
/* JADX INFO: loaded from: classes5.dex */
public class C15228c extends C15226a {

    /* JADX INFO: renamed from: NL */
    private a f59658NL;
    private boolean bcm = false;
    private boolean bcn = false;
    private boolean bco = false;
    private boolean bcp = false;
    private boolean aeI = false;

    /* JADX INFO: renamed from: S */
    public final void m69470S(String str) {
        this.mUniqueId = str;
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return (renderProcessGoneDetail != null && renderProcessGoneDetail.didCrash()) || super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        C14994c.m68247d("KsAdWebViewClient", "onReceivedError " + i);
        a aVar = this.f59658NL;
        if (aVar != null && aVar.m69496jG() != null) {
            this.f59658NL.m69496jG().onReceivedHttpError(i, str, str2);
        }
        C15237b.m69565aj(str2, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        try {
            String string = webResourceRequest.getUrl().toString();
            int statusCode = webResourceResponse.getStatusCode();
            a aVar = this.f59658NL;
            if (aVar == null || aVar.m69496jG() == null) {
                return;
            }
            this.f59658NL.m69496jG().onReceivedHttpError(statusCode, "http errorCode: " + statusCode, string);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        try {
            String url = sslError.getUrl();
            int primaryError = sslError.getPrimaryError();
            a aVar = this.f59658NL;
            if (aVar == null || aVar.m69496jG() == null) {
                return;
            }
            this.f59658NL.m69496jG().onReceivedHttpError(primaryError, "SSL errorCode: " + primaryError, url);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        C15237b.m69563ah(this.mUniqueId, "onPageStart");
        a aVar = this.f59658NL;
        if (aVar == null || aVar.m69496jG() == null) {
            return;
        }
        this.f59658NL.m69496jG().onPageStart();
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        C15237b.m69563ah(this.mUniqueId, "onPageFinished");
        a aVar = this.f59658NL;
        if (aVar == null || aVar.m69496jG() == null) {
            return;
        }
        this.f59658NL.m69496jG().onPageFinished();
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        C14994c.m68256w("KsAdWebViewClient", "shouldOverrideUrlLoading url=" + str);
        C15237b.m69563ah(this.mUniqueId, "shouldOverrideUrlLoading");
        a aVar = this.f59658NL;
        if (aVar == null || !aVar.m69476PE() || ((this.f59658NL.m69479Pw() != null && this.f59658NL.m69479Pw().shouldOverrideUrlLoading(webView, str)) || m69468fH(str))) {
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    /* JADX INFO: renamed from: fH */
    private boolean m69468fH(String str) {
        int iM68863bS;
        try {
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
        if (!str.startsWith("http") && !str.startsWith("https")) {
            if (!str.startsWith("tel:") && !str.startsWith(WVUCWebViewClient.SCHEME_SMS)) {
                a aVar = this.f59658NL;
                if (aVar != null) {
                    try {
                        iM68863bS = C15132a.m68863bS(C15136e.m69168eO(aVar.getAdTemplate()));
                    } catch (Throwable unused) {
                        iM68863bS = -1000;
                    }
                    if (!this.f59658NL.m69481Pz() && !this.bcm) {
                        this.bcm = true;
                        C14552c.m67202v(this.f59658NL.getAdTemplate(), iM68863bS);
                    }
                    if (this.f59658NL.m69480Py()) {
                        m69466eS(iM68863bS);
                        m69465a(this.f59658NL, str);
                        return true;
                    }
                    if (m69469fI(str)) {
                        m69467eT(iM68863bS);
                        return true;
                    }
                    m69467eT(iM68863bS);
                }
                return false;
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            a aVar2 = this.f59658NL;
            if (aVar2 != null) {
                aVar2.getContext().startActivity(intent);
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: eS */
    private void m69466eS(int i) {
        if (this.f59658NL.m69481Pz()) {
            if (this.bcp) {
                return;
            }
            this.bcp = true;
            C14552c.m67152cB(this.f59658NL.getAdTemplate());
            return;
        }
        if (this.bco) {
            return;
        }
        this.bco = true;
        if (this.f59658NL.m69472PA()) {
            C14552c.m67195p(this.f59658NL.getAdTemplate(), i, 2);
        } else if (i == 0) {
            C14552c.m67195p(this.f59658NL.getAdTemplate(), i, 1);
        } else {
            C14552c.m67195p(this.f59658NL.getAdTemplate(), i, 0);
        }
    }

    /* JADX INFO: renamed from: eT */
    private void m69467eT(int i) {
        if (this.bcn) {
            return;
        }
        this.bcn = true;
        if (!this.f59658NL.m69481Pz()) {
            if (i < 0 && i != -1000) {
                C14552c.m67197q(this.f59658NL.getAdTemplate(), i, 1);
                return;
            } else if (!this.f59658NL.m69472PA() && i > 0) {
                C14552c.m67197q(this.f59658NL.getAdTemplate(), i, 2);
                return;
            }
        }
        C14552c.m67197q(this.f59658NL.getAdTemplate(), i, 0);
    }

    /* JADX INFO: renamed from: a */
    private int m69465a(@NonNull a aVar, String str) {
        boolean zM68944cr;
        int iM68358I;
        try {
            zM68944cr = C15132a.m68944cr(C15136e.m69168eO(aVar.getAdTemplate()));
        } catch (Throwable unused) {
            zM68944cr = false;
        }
        C14553a c14553a = new C14553a();
        if (zM68944cr) {
            if (c14553a.f59590QZ == null) {
                c14553a.f59590QZ = new C14543a.a();
            }
            c14553a.f59590QZ.aLr = true;
            iM68358I = C15005b.m68359a(aVar.getContext(), str, new C15005b.a() { // from class: com.kwad.sdk.core.webview.a.c.1
                @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
                /* JADX INFO: renamed from: aT */
                public final void mo63345aT(int i) {
                }

                @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
                public final void onError(Throwable th) {
                }

                @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
                public final void onPreStart() {
                }

                @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
                public final void onStart() {
                }

                @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
                public final void onSuccess() {
                }

                @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
                /* JADX INFO: renamed from: qG */
                public final void mo63346qG() {
                }

                @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
                /* JADX INFO: renamed from: qH */
                public final boolean mo63347qH() {
                    return true;
                }
            });
        } else {
            iM68358I = C15005b.m68358I(aVar.getContext(), str);
        }
        if (iM68358I == 1) {
            if (aVar.m69497oq() != null) {
                aVar.m69497oq().onSuccess();
            }
            C14552c.m67148c(aVar.getAdTemplate(), "", 2, c14553a);
            C14552c.m67188m(aVar.getAdTemplate(), zM68944cr);
        } else {
            if (aVar.m69497oq() != null) {
                aVar.m69497oq().onFailed();
            }
            if (iM68358I == -1 && !this.aeI) {
                this.aeI = true;
                C14552c.m67169d(aVar.getAdTemplate(), "", 2, c14553a);
                C14552c.m67137a(aVar.getAdTemplate(), zM68944cr, 0);
            } else if (iM68358I == 0 && TextUtils.isEmpty(str)) {
                C14552c.m67137a(aVar.getAdTemplate(), zM68944cr, 3);
            } else if (iM68358I == 0 && aVar.getContext() == null) {
                C14552c.m67137a(aVar.getAdTemplate(), zM68944cr, 4);
            }
        }
        return iM68358I;
    }

    /* JADX INFO: renamed from: fI */
    private static boolean m69469fI(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("hwfastapp://") || str.startsWith("hap://app") || str.startsWith("intent://hapjs.org/") || str.startsWith("intent://");
    }

    public final void setClientConfig(a aVar) {
        this.f59658NL = aVar;
        setNeedHybridLoad(aVar.m69473PB());
    }

    public final a getClientConfig() {
        return this.f59658NL;
    }

    public final void destroy() {
        a aVar = this.f59658NL;
        if (aVar != null) {
            aVar.release();
            this.f59658NL = null;
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.webview.a.c$a */
    public static class a {
        private int ads;
        private KsAdWebView.InterfaceC15222c aec;
        private KsAdWebView.InterfaceC15221b atg;
        private KsAdWebView.InterfaceC15224e bcr;
        private KsAdWebView.InterfaceC15223d bcs;
        private boolean bct;
        private boolean bcy;
        private AdTemplate mAdTemplate;
        private Context mContext;
        private boolean bcu = true;
        private boolean bcv = true;
        private boolean bcw = false;
        private boolean bcx = false;
        private boolean bcl = true;
        private boolean bcz = false;
        private long bcA = 600;
        private long bcB = 0;

        public a(Context context) {
            this.mContext = context;
        }

        public final void release() {
            this.atg = null;
            this.bcs = null;
            this.aec = null;
            this.bcr = null;
            this.mContext = null;
            this.mAdTemplate = null;
        }

        /* JADX INFO: renamed from: fo */
        public final a m69495fo(AdTemplate adTemplate) {
            this.mAdTemplate = adTemplate;
            return this;
        }

        public final AdTemplate getAdTemplate() {
            return this.mAdTemplate;
        }

        public final Context getContext() {
            return this.mContext;
        }

        /* JADX INFO: renamed from: jG */
        public final KsAdWebView.InterfaceC15224e m69496jG() {
            return this.bcr;
        }

        /* JADX INFO: renamed from: Pw */
        public final KsAdWebView.InterfaceC15223d m69479Pw() {
            return this.bcs;
        }

        /* JADX INFO: renamed from: b */
        public final a m69485b(KsAdWebView.InterfaceC15224e interfaceC15224e) {
            this.bcr = interfaceC15224e;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m69483a(KsAdWebView.InterfaceC15223d interfaceC15223d) {
            this.bcs = interfaceC15223d;
            return this;
        }

        /* JADX INFO: renamed from: oq */
        public final KsAdWebView.InterfaceC15221b m69497oq() {
            return this.atg;
        }

        /* JADX INFO: renamed from: a */
        public final a m69482a(KsAdWebView.InterfaceC15221b interfaceC15221b) {
            this.atg = interfaceC15221b;
            return this;
        }

        /* JADX INFO: renamed from: Px */
        private boolean m69471Px() {
            return this.bcz;
        }

        /* JADX INFO: renamed from: bP */
        public final a m69486bP(boolean z) {
            this.bcz = true;
            return this;
        }

        /* JADX INFO: renamed from: qa */
        public final C14553a m69498qa() {
            return C14553a.m67204Jf().m67218ea(this.ads).m67219eb(this.bct ? 1 : 0);
        }

        /* JADX INFO: renamed from: bQ */
        public final a m69487bQ(boolean z) {
            this.bct = true;
            return this;
        }

        /* JADX INFO: renamed from: eU */
        public final a m69494eU(int i) {
            this.ads = i;
            return this;
        }

        /* JADX INFO: renamed from: Py */
        public final boolean m69480Py() {
            return this.bcv;
        }

        /* JADX INFO: renamed from: bR */
        public final a m69488bR(boolean z) {
            this.bcv = z;
            return this;
        }

        /* JADX INFO: renamed from: Pz */
        public final boolean m69481Pz() {
            return this.bcw;
        }

        /* JADX INFO: renamed from: bS */
        public final a m69489bS(boolean z) {
            this.bcw = true;
            return this;
        }

        /* JADX INFO: renamed from: PA */
        public final boolean m69472PA() {
            return this.bcx;
        }

        /* JADX INFO: renamed from: bT */
        public final a m69490bT(boolean z) {
            this.bcx = true;
            return this;
        }

        /* JADX INFO: renamed from: PB */
        public final boolean m69473PB() {
            return this.bcl;
        }

        /* JADX INFO: renamed from: PC */
        public final boolean m69474PC() {
            return this.bcu;
        }

        /* JADX INFO: renamed from: bU */
        public final a m69491bU(boolean z) {
            this.bcu = z;
            return this;
        }

        /* JADX INFO: renamed from: ut */
        public final KsAdWebView.InterfaceC15222c m69499ut() {
            return this.aec;
        }

        /* JADX INFO: renamed from: c */
        public final a m69493c(KsAdWebView.InterfaceC15222c interfaceC15222c) {
            this.aec = interfaceC15222c;
            return this;
        }

        /* JADX INFO: renamed from: PD */
        public final boolean m69475PD() {
            return this.bcy;
        }

        /* JADX INFO: renamed from: bV */
        public final a m69492bV(boolean z) {
            this.bcy = true;
            return this;
        }

        /* JADX INFO: renamed from: aR */
        public final void m69484aR(long j) {
            this.bcB = j;
        }

        /* JADX INFO: renamed from: PE */
        public final boolean m69476PE() {
            if (!m69471Px()) {
                return true;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.bcB;
            return j > 0 && jCurrentTimeMillis - j <= this.bcA;
        }

        /* JADX INFO: renamed from: PF */
        public final boolean m69477PF() {
            AdTemplate adTemplate = this.mAdTemplate;
            if (adTemplate == null) {
                return false;
            }
            return C15132a.m68957dE(C15136e.m69168eO(adTemplate));
        }

        /* JADX INFO: renamed from: PG */
        public final boolean m69478PG() {
            AdTemplate adTemplate = this.mAdTemplate;
            if (adTemplate == null) {
                return false;
            }
            return C15132a.m68958dF(C15136e.m69168eO(adTemplate));
        }
    }
}
