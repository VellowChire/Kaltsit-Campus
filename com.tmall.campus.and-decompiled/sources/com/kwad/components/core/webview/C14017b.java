package com.kwad.components.core.webview;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.p976e.p979c.AlertDialogC13602b;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.webview.jsPublicBridge.KSAdChinaMobileJSBridge;
import com.kwad.components.core.webview.jsPublicBridge.KSAdPublicJSBridge;
import com.kwad.components.core.webview.jshandler.C14034aa;
import com.kwad.components.core.webview.jshandler.C14036ac;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14039af;
import com.kwad.components.core.webview.jshandler.C14042ai;
import com.kwad.components.core.webview.jshandler.C14043aj;
import com.kwad.components.core.webview.jshandler.C14045al;
import com.kwad.components.core.webview.jshandler.C14046am;
import com.kwad.components.core.webview.jshandler.C14051ar;
import com.kwad.components.core.webview.jshandler.C14052as;
import com.kwad.components.core.webview.jshandler.C14054au;
import com.kwad.components.core.webview.jshandler.C14056aw;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14063bc;
import com.kwad.components.core.webview.jshandler.C14068bh;
import com.kwad.components.core.webview.jshandler.C14073d;
import com.kwad.components.core.webview.jshandler.C14074e;
import com.kwad.components.core.webview.jshandler.C14075f;
import com.kwad.components.core.webview.jshandler.C14078i;
import com.kwad.components.core.webview.jshandler.C14080k;
import com.kwad.components.core.webview.jshandler.C14081l;
import com.kwad.components.core.webview.jshandler.C14082m;
import com.kwad.components.core.webview.jshandler.C14083n;
import com.kwad.components.core.webview.jshandler.C14084o;
import com.kwad.components.core.webview.jshandler.C14086q;
import com.kwad.components.core.webview.jshandler.C14087r;
import com.kwad.components.core.webview.jshandler.C14088s;
import com.kwad.components.core.webview.jshandler.C14089t;
import com.kwad.components.core.webview.jshandler.C14090u;
import com.kwad.components.core.webview.jshandler.C14091v;
import com.kwad.components.core.webview.jshandler.C14092w;
import com.kwad.components.core.webview.jshandler.C14095z;
import com.kwad.components.core.webview.jshandler.p1041a.C14028a;
import com.kwad.components.core.webview.jshandler.p1041a.C14029b;
import com.kwad.components.core.webview.jshandler.p1041a.C14031d;
import com.kwad.components.core.webview.jshandler.p1041a.C14032e;
import com.kwad.components.core.webview.jshandler.p1041a.C14033f;
import com.kwad.components.core.webview.jshandler.p1041a.InterfaceC14030c;
import com.kwad.components.core.webview.p1039a.C14014a;
import com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14108d;
import com.kwad.components.core.webview.tachikoma.p1043b.C14110f;
import com.kwad.components.core.webview.tachikoma.p1043b.C14114j;
import com.kwad.components.core.webview.tachikoma.p1043b.C14115k;
import com.kwad.components.core.webview.tachikoma.p1043b.C14116l;
import com.kwad.components.core.webview.tachikoma.p1043b.C14123s;
import com.kwad.components.core.webview.tachikoma.p1044c.C14132b;
import com.kwad.components.core.webview.tachikoma.p1044c.C14137g;
import com.kwad.components.core.webview.tachikoma.p1044c.C14145o;
import com.kwad.components.core.webview.tachikoma.p1044c.C14150t;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.download.C15007b;
import com.kwad.sdk.core.download.C15012d;
import com.kwad.sdk.core.download.C15013e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15250b;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.utils.C15550ae;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14017b {

    /* JADX INFO: renamed from: ND */
    private KsAdWebView f59425ND;
    private KsAdWebView.InterfaceC15222c aec;
    private C14014a aoA;
    private C14056aw aoB;
    private C15012d aoC;
    private boolean aoD;
    private InterfaceC14030c aoE;
    private KSAdPublicJSBridge aoF;
    private KSAdChinaMobileJSBridge aoG;
    private boolean aoH = false;
    private C14052as.b aoI = new C14052as.b() { // from class: com.kwad.components.core.webview.b.13
        @Override // com.kwad.components.core.webview.jshandler.C14052as.b
        /* JADX INFO: renamed from: a */
        public final void mo59366a(C14052as.a aVar) {
            if (C14017b.this.f59428jq != null) {
                C14017b.this.f59428jq.mo59853a(aVar);
            }
        }
    };
    private ViewGroup aoz;

    /* JADX INFO: renamed from: fh */
    private C14013a f59426fh;

    /* JADX INFO: renamed from: fi */
    private C15229b f59427fi;

    /* JADX INFO: renamed from: jq */
    private AbstractC14018c f59428jq;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;
    private String mPageUrl;

    /* JADX INFO: renamed from: yb */
    private boolean m64951yb() {
        return false;
    }

    /* JADX INFO: renamed from: bi */
    public final void m64957bi(boolean z) {
        this.aoH = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m64956a(a aVar) {
        this.mPageUrl = aVar.m64975tT();
        this.mAdTemplate = aVar.getAdTemplate();
        this.aoz = aVar.m64977yh();
        this.f59425ND = aVar.m64978yi();
        this.f59428jq = aVar.m64979yj();
        this.mApkDownloadHelper = aVar.m64973iv();
        this.aoD = aVar.m64980yk();
        this.aec = aVar.m64976ut();
        this.aoE = aVar.m64981yl();
        m64949fA();
        m64936a(this.f59428jq, this.f59425ND);
        m64941bi();
        if (C14969e.m68173KY().contains(m64943bt(this.mPageUrl)) && this.aoH) {
            return;
        }
        if (C15132a.m68781R(C15136e.m69168eO(this.mAdTemplate))) {
            m64948e(this.f59425ND);
        } else if (C15133b.m69137fm(this.mPageUrl)) {
            m64940b(this.f59425ND);
        }
        m64945c(this.f59425ND);
        m64947d(this.f59425ND);
    }

    /* JADX INFO: renamed from: bt */
    private static String m64943bt(String str) {
        if (str != null && !str.trim().isEmpty()) {
            try {
                return Uri.parse(str).getHost();
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: fA */
    private void m64949fA() {
        this.f59425ND.setClientConfig(this.f59425ND.getClientConfig().m69495fo(this.mAdTemplate).m69494eU(m64955yf()).m69485b(m64954ye()).m69482a(m64953yd()).m69493c(this.aec));
    }

    /* JADX INFO: renamed from: bi */
    private void m64941bi() {
        C15229b c15229b = new C15229b();
        this.f59427fi = c15229b;
        c15229b.setAdTemplate(this.mAdTemplate);
        C15229b c15229b2 = this.f59427fi;
        c15229b2.mScreenOrientation = 0;
        c15229b2.ade = this.f59425ND;
        c15229b2.adW = this.aoz;
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    /* JADX INFO: renamed from: b */
    private void m64940b(KsAdWebView ksAdWebView) {
        m64942bl();
        C14013a c14013a = new C14013a(ksAdWebView);
        this.f59426fh = c14013a;
        m64939b(c14013a, this.f59427fi);
        AbstractC14018c abstractC14018c = this.f59428jq;
        if (abstractC14018c != null) {
            abstractC14018c.mo59851a(this.f59426fh, this.f59427fi);
        }
        ksAdWebView.addJavascriptInterface(this.f59426fh, "KwaiAd");
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    /* JADX INFO: renamed from: c */
    private void m64945c(KsAdWebView ksAdWebView) {
        KSAdPublicJSBridge kSAdPublicJSBridge = new KSAdPublicJSBridge(ksAdWebView);
        this.aoF = kSAdPublicJSBridge;
        ksAdWebView.addJavascriptInterface(kSAdPublicJSBridge, "KwaiAdPublic");
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    /* JADX INFO: renamed from: d */
    private void m64947d(KsAdWebView ksAdWebView) {
        KSAdChinaMobileJSBridge kSAdChinaMobileJSBridge = new KSAdChinaMobileJSBridge(ksAdWebView);
        this.aoG = kSAdChinaMobileJSBridge;
        ksAdWebView.addJavascriptInterface(kSAdChinaMobileJSBridge, "KSAdChinaMobile");
    }

    /* JADX INFO: renamed from: e */
    private void m64948e(KsAdWebView ksAdWebView) {
        m64942bl();
        C14014a c14014a = new C14014a(ksAdWebView, this.f59427fi);
        this.aoA = c14014a;
        ksAdWebView.addJavascriptInterface(c14014a, "KwaiAdForThird");
    }

    /* JADX INFO: renamed from: b */
    private void m64939b(C14013a c14013a, C15229b c15229b) {
        C14059az c14059az = new C14059az();
        c14013a.m64923a(c14059az);
        m64937a(c14059az);
        c14013a.m64923a(new C14091v());
        c14013a.m64923a(new C14073d());
        c14013a.m64923a(new C14092w());
        c14013a.m64923a(new C14086q());
        c14013a.m64923a(new C14087r());
        C14046am c14046am = new C14046am(c15229b);
        c14013a.m64924b(new C14084o(c15229b));
        c14013a.m64924b(new C14083n(c15229b));
        c14046am.m65054a(m64952yc());
        c14013a.m64923a(c14046am);
        c14013a.m64923a(new C14039af(c15229b));
        c14013a.m64923a(new C14110f());
        if (this.mApkDownloadHelper == null) {
            this.mApkDownloadHelper = new C13609d(this.mAdTemplate);
        }
        if (!this.aoD) {
            c14013a.m64923a(new C14036ac(this.f59427fi, this.mApkDownloadHelper, getClickListener(), m64950ya(), false, true));
            c14013a.m64923a(new C14095z(this.f59427fi, this.mApkDownloadHelper, getClickListener(), m64950ya(), 0, m64951yb(), true));
        }
        c14013a.m64923a(new C14063bc(this.f59427fi, this.mApkDownloadHelper));
        c14013a.m64923a(new C14054au(this.f59427fi));
        c14013a.m64923a(new C14051ar(this.f59427fi.ade.getContext(), this.mAdTemplate));
        c14013a.m64923a(new C14068bh(new C14068bh.a() { // from class: com.kwad.components.core.webview.b.1
            @Override // com.kwad.components.core.webview.jshandler.C14068bh.a
            /* JADX INFO: renamed from: yg */
            public final void mo64959yg() {
                if (C15133b.m69028dQ(C14017b.this.mAdTemplate)) {
                    AlertDialogC13602b.m63142a(C14017b.this.f59427fi.ade.getContext(), new AlertDialogC13602b.a().m63152aH(C14017b.this.mAdTemplate).m63153ao(C15133b.m69025dP(C14017b.this.mAdTemplate)).m63155pJ());
                }
            }
        }));
        c14013a.m64923a(new C14043aj(this.f59427fi));
        c14013a.m64923a(new C14052as(this.aoI, this.mPageUrl));
        C14056aw c14056aw = new C14056aw();
        this.aoB = c14056aw;
        c14013a.m64923a(c14056aw);
        c14013a.m64923a(new C14034aa(new InterfaceC15250b() { // from class: com.kwad.components.core.webview.b.6
            @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15250b
            /* JADX INFO: renamed from: b */
            public final void mo64152b(WebCloseStatus webCloseStatus) {
                if (C14017b.this.f59428jq != null) {
                    C14017b.this.f59428jq.mo60614a(webCloseStatus);
                }
            }
        }));
        C14123s c14123s = new C14123s();
        c14123s.m65184a(new C14123s.a() { // from class: com.kwad.components.core.webview.b.7
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14123s.a
            /* JADX INFO: renamed from: a */
            public final void mo64962a(C14150t c14150t) {
                if (TextUtils.isEmpty(c14150t.message)) {
                    return;
                }
                C15550ae.m70831d(C14017b.this.f59427fi.ade.getContext(), c14150t.message, 0L);
            }
        });
        c14013a.m64923a(c14123s);
        c14013a.m64923a(new C14115k());
        c14013a.m64923a(new C14042ai(c15229b));
        if (C15132a.m68802aL(C15136e.m69168eO(this.mAdTemplate))) {
            final C14116l c14116l = new C14116l();
            c14013a.m64923a(c14116l);
            this.aoC = new C15012d(this.mAdTemplate) { // from class: com.kwad.components.core.webview.b.8
                @Override // com.kwad.sdk.core.download.C15012d, com.kwad.sdk.core.download.InterfaceC15011c
                /* JADX INFO: renamed from: b */
                public final void mo63301b(String str, String str2, C15013e c15013e) {
                    super.mo63301b(str, str2, c15013e);
                    C14132b c14132b = new C14132b();
                    c14132b.aui = 1;
                    c14116l.m65178a(c14132b);
                }
            };
            C15007b.m68362Lz().m68375a(this.aoC, this.mAdTemplate);
        }
        c14013a.m64923a(new AbstractC14108d() { // from class: com.kwad.components.core.webview.b.9
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14108d
            /* JADX INFO: renamed from: a */
            public final void mo64963a(C14137g c14137g) {
                C13823a.m64115vL().m64116a(c14137g.actionType, C14017b.this.mAdTemplate, c14137g.f59494QY);
            }
        });
        c14013a.m64923a(new C14114j() { // from class: com.kwad.components.core.webview.b.10
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14114j
            /* JADX INFO: renamed from: a */
            public final void mo64960a(C14145o c14145o) {
                super.mo64960a(c14145o);
                AdWebViewActivityProxy.launch(C14017b.this.f59427fi.ade.getContext(), new AdWebViewActivityProxy.C13832a.a().m64179aY(c14145o.title).m64180aZ(c14145o.url).m64175aQ(true).m64178aY(C14017b.this.mAdTemplate).m64184ua());
            }
        });
        c14013a.m64923a(new C14075f());
        c14013a.m64923a(new C14078i());
        c14013a.m64923a(new C14081l());
        c14013a.m64923a(new C14074e());
        C14038ae c14038ae = new C14038ae(this.f59427fi);
        c14038ae.m65032a(new C14038ae.c() { // from class: com.kwad.components.core.webview.b.11
            @Override // com.kwad.components.core.webview.jshandler.C14038ae.c
            /* JADX INFO: renamed from: c */
            public final void mo64961c(C14038ae.a aVar) {
                if (C14017b.this.f59428jq != null) {
                    C14017b.this.f59428jq.mo59856b(aVar);
                }
            }
        });
        c14013a.m64923a(c14038ae);
        c14013a.m64923a(new C14082m(this.f59427fi.ade.getContext(), this.mAdTemplate));
        c14013a.m64923a(new C14045al(this.f59427fi, new C14045al.b() { // from class: com.kwad.components.core.webview.b.12
            @Override // com.kwad.components.core.webview.jshandler.C14045al.b
            /* JADX INFO: renamed from: a */
            public final void mo59364a(C14045al.a aVar) {
                if (C14017b.this.f59428jq != null) {
                    C14017b.this.f59428jq.mo59852a(aVar);
                }
            }
        }));
        c14013a.m64923a(new C14080k());
        c14013a.m64923a(new C14090u());
        c14013a.m64923a(new C14089t());
        c14013a.m64923a(new C14088s());
        c14013a.m64923a(new C14033f(this.f59427fi.getContext()));
        c14013a.m64923a(new C14031d(this.f59427fi.getContext()));
        c14013a.m64923a(new C14029b(this.aoE));
        c14013a.m64923a(new C14028a());
        c14013a.m64923a(new C14032e(this.f59427fi.getContext()));
    }

    /* JADX INFO: renamed from: ya */
    private boolean m64950ya() {
        AbstractC14018c abstractC14018c = this.f59428jq;
        if (abstractC14018c == null) {
            return false;
        }
        return abstractC14018c.mo64278uz();
    }

    /* JADX INFO: renamed from: a */
    private void m64937a(C14059az c14059az) {
        AbstractC14018c abstractC14018c = this.f59428jq;
        if (abstractC14018c == null) {
            return;
        }
        abstractC14018c.mo59854a(c14059az);
    }

    @NonNull
    private InterfaceC15249a getClickListener() {
        return new InterfaceC15249a() { // from class: com.kwad.components.core.webview.b.2
            @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
            /* JADX INFO: renamed from: a */
            public final void mo59194a(C15252a c15252a) {
                if (C14017b.this.f59428jq != null) {
                    C14017b.this.f59428jq.mo59855a(c15252a);
                }
            }
        };
    }

    /* JADX INFO: renamed from: yc */
    private C14046am.a m64952yc() {
        return new C14046am.a() { // from class: com.kwad.components.core.webview.b.3
            @Override // com.kwad.components.core.webview.jshandler.C14046am.a
            public final void onAdShow() {
                if (C14017b.this.f59428jq != null) {
                    C14017b.this.f59428jq.onAdShow();
                }
            }
        };
    }

    @NonNull
    /* JADX INFO: renamed from: yd */
    private KsAdWebView.InterfaceC15221b m64953yd() {
        return new KsAdWebView.InterfaceC15221b() { // from class: com.kwad.components.core.webview.b.4
            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15221b
            public final void onSuccess() {
                if (C14017b.this.aoB != null) {
                    C14017b.this.aoB.onSuccess();
                }
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15221b
            public final void onFailed() {
                if (C14017b.this.aoB != null) {
                    C14017b.this.aoB.onFailed();
                }
            }
        };
    }

    /* JADX INFO: renamed from: ye */
    private KsAdWebView.InterfaceC15224e m64954ye() {
        return new KsAdWebView.InterfaceC15224e() { // from class: com.kwad.components.core.webview.b.5
            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onPageStart() {
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onReceivedHttpError(int i, String str, String str2) {
                if (C14017b.this.f59428jq != null) {
                    C14017b.this.f59428jq.onReceivedHttpError(i, str, str2);
                }
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onPageFinished() {
                if (C14017b.this.f59428jq != null) {
                    C14017b.this.f59428jq.onPageFinished();
                }
            }
        };
    }

    /* JADX INFO: renamed from: yf */
    private int m64955yf() {
        return C15132a.m68785V(C15136e.m69168eO(this.mAdTemplate)) ? 5 : 1;
    }

    /* JADX INFO: renamed from: bl */
    private void m64942bl() {
        C14013a c14013a = this.f59426fh;
        if (c14013a != null) {
            c14013a.destroy();
            this.f59426fh = null;
        }
        C14014a c14014a = this.aoA;
        if (c14014a != null) {
            c14014a.destroy();
            this.aoA = null;
        }
        KSAdPublicJSBridge kSAdPublicJSBridge = this.aoF;
        if (kSAdPublicJSBridge != null) {
            kSAdPublicJSBridge.destroy();
            this.aoF = null;
        }
        if (this.aoG != null) {
            this.aoG = null;
        }
    }

    /* JADX INFO: renamed from: kV */
    public final void m64958kV() {
        m64942bl();
        if (this.aoC != null) {
            C15007b.m68362Lz().m68374a(this.aoC);
        }
        this.aoE = null;
    }

    /* JADX INFO: renamed from: a */
    private static void m64936a(AbstractC14018c abstractC14018c, WebView webView) {
        if (abstractC14018c == null || !abstractC14018c.mo64277uy()) {
            return;
        }
        webView.getSettings().setAllowFileAccess(true);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.b$a */
    public static class a {

        /* JADX INFO: renamed from: ND */
        private KsAdWebView f59429ND;
        private KsAdWebView.InterfaceC15222c aec;
        private boolean aoD;
        private InterfaceC14030c aoE;
        private ViewGroup aoz;

        /* JADX INFO: renamed from: jq */
        private AbstractC14018c f59430jq;
        private AdTemplate mAdTemplate;
        private C13609d mApkDownloadHelper;
        private String mPageUrl;
        private JSONObject mReportExtData;

        /* JADX INFO: renamed from: tT */
        public final String m64975tT() {
            return this.mPageUrl;
        }

        @NonNull
        /* JADX INFO: renamed from: bu */
        public final a m64969bu(String str) {
            this.mPageUrl = str;
            return this;
        }

        public final AdTemplate getAdTemplate() {
            return this.mAdTemplate;
        }

        @Nullable
        /* JADX INFO: renamed from: bi */
        public final a m64967bi(AdTemplate adTemplate) {
            this.mAdTemplate = adTemplate;
            return this;
        }

        /* JADX INFO: renamed from: yh */
        public final ViewGroup m64977yh() {
            return this.aoz;
        }

        @NonNull
        /* JADX INFO: renamed from: m */
        public final a m64974m(ViewGroup viewGroup) {
            this.aoz = viewGroup;
            return this;
        }

        /* JADX INFO: renamed from: yi */
        public final KsAdWebView m64978yi() {
            return this.f59429ND;
        }

        @NonNull
        /* JADX INFO: renamed from: f */
        public final a m64971f(KsAdWebView ksAdWebView) {
            this.f59429ND = ksAdWebView;
            return this;
        }

        /* JADX INFO: renamed from: yj */
        public final AbstractC14018c m64979yj() {
            return this.f59430jq;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final a m64964a(AbstractC14018c abstractC14018c) {
            this.f59430jq = abstractC14018c;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final a m64970f(C13609d c13609d) {
            this.mApkDownloadHelper = c13609d;
            return this;
        }

        /* JADX INFO: renamed from: iv */
        public final C13609d m64973iv() {
            return this.mApkDownloadHelper;
        }

        /* JADX INFO: renamed from: ut */
        public final KsAdWebView.InterfaceC15222c m64976ut() {
            return this.aec;
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final a m64966b(KsAdWebView.InterfaceC15222c interfaceC15222c) {
            this.aec = interfaceC15222c;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final a m64972f(JSONObject jSONObject) {
            this.mReportExtData = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: yk */
        public final boolean m64980yk() {
            return this.aoD;
        }

        /* JADX INFO: renamed from: bj */
        public final a m64968bj(boolean z) {
            this.aoD = z;
            return this;
        }

        /* JADX INFO: renamed from: yl */
        public final InterfaceC14030c m64981yl() {
            return this.aoE;
        }

        /* JADX INFO: renamed from: a */
        public final a m64965a(InterfaceC14030c interfaceC14030c) {
            this.aoE = interfaceC14030c;
            return this;
        }
    }
}
