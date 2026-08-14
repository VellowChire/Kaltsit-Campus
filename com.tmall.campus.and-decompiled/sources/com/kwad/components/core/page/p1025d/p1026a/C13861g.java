package com.kwad.components.core.page.p1025d.p1026a;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.kwad.components.core.p975d.C13589a;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.p1025d.p1026a.C13860f;
import com.kwad.components.core.urlReplace.C13986c;
import com.kwad.components.core.urlReplace.InterfaceC13984a;
import com.kwad.components.core.webview.AbstractC14018c;
import com.kwad.components.core.webview.C14013a;
import com.kwad.components.core.webview.C14017b;
import com.kwad.components.core.webview.jshandler.C14052as;
import com.kwad.components.core.webview.jshandler.C14055av;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14067bg;
import com.kwad.components.core.webview.jshandler.C14069bi;
import com.kwad.components.core.webview.jshandler.InterfaceC14060b;
import com.kwad.components.core.webview.jshandler.p1041a.InterfaceC14030c;
import com.kwad.components.core.webview.tachikoma.p1043b.C14106b;
import com.kwad.components.core.webview.tachikoma.p1043b.C14111g;
import com.kwad.components.core.webview.tachikoma.p1044c.C14142l;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.commercial.p1093f.C14488a;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14553a;
import com.kwad.sdk.core.download.p1111a.C15005b;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1106c.InterfaceC14963c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1133a.C15228c;
import com.kwad.sdk.core.webview.p1134b.p1137c.C15237b;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15250b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15560ao;
import com.kwad.sdk.utils.C15599by;
import java.net.URI;

/* JADX INFO: renamed from: com.kwad.components.core.page.d.a.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13861g extends AbstractC13855a implements InterfaceC14030c {

    /* JADX INFO: renamed from: jk */
    private static final Handler f59349jk = new Handler(Looper.getMainLooper());
    public AdWebViewActivityProxy.C13832a adC;
    private C14059az aeD;
    private C14055av aeE;
    private C14069bi aeF;
    private String aeG;
    private Runnable aeH;

    /* JADX INFO: renamed from: jp */
    private C14017b f59351jp;
    public AdTemplate mAdTemplate;
    private KsAdWebView mAdWebView;
    private boolean adK = false;
    private boolean aeC = false;
    private boolean aeI = false;

    /* JADX INFO: renamed from: Bq */
    private final InterfaceC14963c f59350Bq = new AbstractC14964d() { // from class: com.kwad.components.core.page.d.a.g.3
        @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
        /* JADX INFO: renamed from: onActivityResumed */
        public final void mo60123d(Activity activity) {
            super.mo60123d(activity);
            C13861g.this.show();
        }

        @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
        /* JADX INFO: renamed from: onActivityPaused */
        public final void mo60122c(Activity activity) {
            super.mo60122c(activity);
            C13861g.this.hide();
        }

        @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
        /* JADX INFO: renamed from: onActivityDestroyed */
        public final void mo59445b(Activity activity) {
            super.mo59445b(activity);
            if (C13861g.this.mAdWebView == null || C13861g.this.getActivity() == null || !C13861g.this.getActivity().equals(activity)) {
                return;
            }
            C13861g.this.mAdWebView.onActivityDestroy();
            C13861g.m64261a(C13861g.this, (KsAdWebView) null);
        }
    };
    private InterfaceC14060b aee = new InterfaceC14060b() { // from class: com.kwad.components.core.page.d.a.g.4
        @Override // com.kwad.components.core.webview.jshandler.InterfaceC14060b
        /* JADX INFO: renamed from: ux */
        public final void mo64276ux() {
            if (C13861g.this.aeE != null) {
                C13861g.this.aeE.m65083yw();
            }
        }
    };

    /* JADX INFO: renamed from: jq */
    private AbstractC14018c f59352jq = new AbstractC14018c() { // from class: com.kwad.components.core.page.d.a.g.5
        @Override // com.kwad.components.core.webview.AbstractC14018c
        /* JADX INFO: renamed from: uy */
        public final boolean mo64277uy() {
            return true;
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        /* JADX INFO: renamed from: uz */
        public final boolean mo64278uz() {
            return true;
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        /* JADX INFO: renamed from: a */
        public final void mo59851a(C14013a c14013a, C15229b c15229b) {
            c14013a.m64923a(new C14067bg(new C14067bg.b() { // from class: com.kwad.components.core.page.d.a.g.5.1
                @Override // com.kwad.components.core.webview.jshandler.C14067bg.b
                /* JADX INFO: renamed from: a */
                public final void mo64279a(C14067bg.a aVar) {
                    C13860f.a aVar2 = C13861g.this.adZ.aed;
                    if (aVar2 == null || aVar == null) {
                        return;
                    }
                    aVar2.mo64217bx(aVar.visibility);
                }
            }));
            C13861g.this.aeE = new C14055av(new C14055av.b() { // from class: com.kwad.components.core.page.d.a.g.5.2
                @Override // com.kwad.components.core.webview.jshandler.C14055av.b
                /* JADX INFO: renamed from: uA */
                public final void mo64280uA() {
                    C13861g c13861g = C13861g.this;
                    c13861g.adZ.m64220a(c13861g.aee);
                }
            });
            C13861g.this.aeF = new C14069bi(new C14069bi.a() { // from class: com.kwad.components.core.page.d.a.g.5.3
                @Override // com.kwad.components.core.webview.jshandler.C14069bi.a
                /* JADX INFO: renamed from: uB */
                public final void mo64281uB() {
                    C13861g.this.adZ.m64226ul();
                }
            });
            c14013a.m64923a(C13861g.this.aeE);
            c14013a.m64923a(C13861g.this.aeF);
            c14013a.m64923a(new C14106b(c15229b, C13861g.this.adZ.mAdTemplate));
            C14142l c14142l = new C14142l();
            c14142l.aur = C13861g.this.adZ.mAutoShow ? 1 : 0;
            c14013a.m64923a(new C14111g(c14142l));
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        /* JADX INFO: renamed from: a */
        public final void mo59854a(C14059az c14059az) {
            C13861g.this.aeD = c14059az;
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        /* JADX INFO: renamed from: a */
        public final void mo59853a(C14052as.a aVar) {
            C13861g.this.adZ.aeh = aVar.isSuccess();
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        public final void onReceivedHttpError(int i, String str, String str2) {
            String string;
            C13861g.this.adK = false;
            try {
                URI uri = new URI(C13861g.this.adC.m64168tT());
                if (TextUtils.isEmpty(uri.getPath())) {
                    string = new URI(C13861g.this.adC.m64168tT() + "/").normalize().toString();
                } else {
                    string = uri.normalize().toString();
                }
                if (!TextUtils.equals(str2, C13861g.this.adC.m64168tT()) && !TextUtils.equals(str2, string)) {
                    C13861g c13861g = C13861g.this;
                    C14488a.m66933b(c13861g.mAdTemplate, c13861g.adC.m64169tU(), C13861g.this.adC.m64168tT(), i, str);
                    return;
                }
                C13861g c13861g2 = C13861g.this;
                C14488a.m66929a(c13861g2.mAdTemplate, c13861g2.adC.m64169tU(), C13861g.this.adC.m64168tT(), i, str);
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        public final void onPageFinished() {
            C13861g.this.adK = true;
            if (!C13861g.this.aeC) {
                C13861g.m64266b(C13861g.this, true);
                C13861g c13861g = C13861g.this;
                C14488a.m66938n(c13861g.mAdTemplate, c13861g.adC.m64169tU(), C13861g.this.adC.m64168tT());
            }
            if (C13861g.this.adZ.m64227um()) {
                C13861g.this.show();
            }
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        /* JADX INFO: renamed from: a */
        public final void mo60614a(WebCloseStatus webCloseStatus) {
            InterfaceC15250b interfaceC15250b = C13861g.this.adZ.mWebCardCloseListener;
            if (interfaceC15250b != null) {
                interfaceC15250b.mo64152b(webCloseStatus);
            }
        }
    };

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ KsAdWebView m64261a(C13861g c13861g, KsAdWebView ksAdWebView) {
        c13861g.mAdWebView = null;
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m64266b(C13861g c13861g, boolean z) {
        c13861g.aeC = true;
        return true;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.mAdWebView = (KsAdWebView) findViewById(C14385R.id.ksad_video_webview);
    }

    @Override // com.kwad.components.core.page.p1025d.p1026a.AbstractC13855a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13856b c13856b = this.adZ;
        this.adC = c13856b.adC;
        this.mAdTemplate = c13856b.mAdTemplate;
        m64271fA();
        C14962b.m68046LW();
        C14962b.m68049a(this.f59350Bq);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f59351jp.m64958kV();
        C14962b.m68046LW();
        C14962b.m68050b(this.f59350Bq);
    }

    /* JADX INFO: renamed from: fA */
    private void m64271fA() {
        C14017b c14017b = new C14017b();
        this.f59351jp = c14017b;
        c14017b.m64957bi(true);
        this.f59351jp.m64956a(new C14017b.a().m64967bi(this.adZ.mAdTemplate).m64969bu(this.adZ.mPageUrl).m64971f(this.mAdWebView).m64974m(this.adZ.mRootContainer).m64964a(this.f59352jq).m64966b(this.adZ.aec).m64965a(this));
        m64273uv();
        C14488a.m66937m(this.mAdTemplate, this.adC.m64169tU(), this.adC.m64168tT());
        if (this.mAdWebView.getClientConfig() != null) {
            this.mAdWebView.getClientConfig().m69483a(new KsAdWebView.InterfaceC15223d() { // from class: com.kwad.components.core.page.d.a.g.1
                @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15223d
                public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    C14994c.m68256w("LandPageWebViewLoadPresenter", "shouldOverrideUrlLoading url=" + str);
                    C15237b.m69563ah(C13861g.this.mAdWebView.getUniqueId(), "shouldOverrideUrlLoading");
                    AdInfo adInfoM69168eO = C15136e.m69168eO(C13861g.this.mAdTemplate);
                    C13861g.this.aeG = str;
                    if (!C15132a.m68887bq(adInfoM69168eO) || !C15560ao.m70984dy(C13861g.this.adZ.mContext) || !C15560ao.m70985hP(str)) {
                        return false;
                    }
                    final C15228c.a clientConfig = C13861g.this.mAdWebView.getClientConfig();
                    final C13986c c13986c = new C13986c();
                    final Object obj = new Object();
                    C13861g.this.aeH = new Runnable() { // from class: com.kwad.components.core.page.d.a.g.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            synchronized (obj) {
                                try {
                                    C13986c c13986c2 = c13986c;
                                    if (c13986c2 != null) {
                                        c13986c2.m64771wB();
                                    }
                                    C15228c.a aVar = clientConfig;
                                    if (aVar != null && aVar.m69476PE() && clientConfig.m69480Py()) {
                                        C13861g c13861g = C13861g.this;
                                        if (c13861g.m64275a(clientConfig, c13861g.aeG) == 1) {
                                            C14552c.m67178i(C13861g.this.mAdTemplate, false);
                                        } else {
                                            C14552c.m67180j(C13861g.this.mAdTemplate, false);
                                        }
                                    } else {
                                        C14994c.m68254i("LandPageWebViewLoadPresenter", "deeplink unable");
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    };
                    C13861g.f59349jk.postDelayed(C13861g.this.aeH, C15132a.m68888br(adInfoM69168eO));
                    c13986c.m64770a(str, new InterfaceC13984a() { // from class: com.kwad.components.core.page.d.a.g.1.2
                        @Override // com.kwad.components.core.urlReplace.InterfaceC13984a
                        public final void onSuccess(String str2) {
                            synchronized (obj) {
                                try {
                                    C13861g.this.aeG = str2;
                                    if (C13861g.this.aeH != null) {
                                        C13861g.f59349jk.removeCallbacks(C13861g.this.aeH);
                                    }
                                    C15228c.a aVar = clientConfig;
                                    if (aVar != null && aVar.m69476PE() && clientConfig.m69480Py()) {
                                        C13861g c13861g = C13861g.this;
                                        if (c13861g.m64275a(clientConfig, c13861g.aeG) == 1) {
                                            C14552c.m67178i(C13861g.this.mAdTemplate, true);
                                        } else {
                                            C14552c.m67180j(C13861g.this.mAdTemplate, true);
                                        }
                                    } else {
                                        C14994c.m68254i("LandPageWebViewLoadPresenter", "deeplink unable");
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    });
                    return true;
                }
            });
        }
        this.mAdWebView.loadUrl(this.adZ.mPageUrl);
        this.mAdWebView.onActivityCreate();
    }

    /* JADX INFO: renamed from: a */
    public final int m64275a(@NonNull C15228c.a aVar, String str) {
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
            iM68358I = C15005b.m68359a(aVar.getContext(), str, new C15005b.a() { // from class: com.kwad.components.core.page.d.a.g.2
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

    public final void show() {
        if (this.adK) {
            C14059az c14059az = this.aeD;
            if (c14059az != null) {
                c14059az.m65092yx();
            }
            try {
                KsAdWebView ksAdWebView = this.adZ.mAdWebView;
                if (ksAdWebView != null) {
                    ksAdWebView.setVisibility(0);
                }
            } catch (Exception e) {
                C13589a.reportSdkCaughtException(e);
            }
            C14059az c14059az2 = this.aeD;
            if (c14059az2 != null) {
                c14059az2.m65093yy();
            }
        }
    }

    public final void hide() {
        C14059az c14059az = this.aeD;
        if (c14059az != null) {
            c14059az.m65094yz();
        }
        KsAdWebView ksAdWebView = this.adZ.mAdWebView;
        if (ksAdWebView != null) {
            ksAdWebView.setVisibility(8);
        }
        C14059az c14059az2 = this.aeD;
        if (c14059az2 != null) {
            c14059az2.m65089yA();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: uv */
    private void m64273uv() {
        KsAdWebView ksAdWebView;
        this.mAdWebView.setClientConfig(this.mAdWebView.getClientConfig().m69492bV(true).m69495fo(this.adZ.mAdTemplate).m69488bR(false));
        if (C15132a.m68862bR(C15136e.m69168eO(this.adZ.mAdTemplate)) > 0) {
            C15599by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.core.page.d.a.g.6
                @Override // java.lang.Runnable
                @SuppressLint({"SetTextI18n"})
                public final void run() {
                    if (C13861g.this.mAdWebView != null) {
                        C13861g.this.mAdWebView.getClientConfig().m69488bR(true);
                        C13861g.this.mAdWebView.getClientConfig().m69490bT(true);
                    }
                }
            }, C15132a.m68862bR(C15136e.m69168eO(this.adZ.mAdTemplate)));
        } else if (C15132a.m68862bR(C15136e.m69168eO(this.adZ.mAdTemplate)) == 0 && (ksAdWebView = this.mAdWebView) != null) {
            ksAdWebView.getClientConfig().m69488bR(true);
        }
        this.mAdWebView.setOnTouchListener(new View.OnTouchListener() { // from class: com.kwad.components.core.page.d.a.g.7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return false;
                }
                C13861g.this.mAdWebView.getClientConfig().m69488bR(true);
                C13861g.this.mAdWebView.getClientConfig().m69489bS(true);
                return false;
            }
        });
    }

    @Override // com.kwad.components.core.webview.jshandler.p1041a.InterfaceC14030c
    /* JADX INFO: renamed from: ug */
    public final void mo64216ug() {
        Activity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
