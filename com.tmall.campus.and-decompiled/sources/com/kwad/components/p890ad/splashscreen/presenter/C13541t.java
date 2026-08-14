package com.kwad.components.p890ad.splashscreen.presenter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kwad.components.core.p976e.p979c.AlertDialogC13602b;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.webview.C14013a;
import com.kwad.components.core.webview.jshandler.C14036ac;
import com.kwad.components.core.webview.jshandler.C14039af;
import com.kwad.components.core.webview.jshandler.C14046am;
import com.kwad.components.core.webview.jshandler.C14052as;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14062bb;
import com.kwad.components.core.webview.jshandler.C14063bc;
import com.kwad.components.core.webview.jshandler.C14083n;
import com.kwad.components.core.webview.jshandler.C14084o;
import com.kwad.components.core.webview.jshandler.C14095z;
import com.kwad.components.core.webview.tachikoma.p1043b.C14110f;
import com.kwad.components.core.webview.tachikoma.p1046e.C14164a;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.components.p890ad.splashscreen.InterfaceC13494e;
import com.kwad.components.p890ad.splashscreen.InterfaceC13500g;
import com.kwad.components.p890ad.splashscreen.local.C13503b;
import com.kwad.components.p890ad.splashscreen.monitor.C13506c;
import com.kwad.components.p890ad.splashscreen.p969d.C13493a;
import com.kwad.components.p890ad.splashscreen.p970e.C13496b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1117g.C15044d;
import com.kwad.sdk.core.p1117g.InterfaceC15042b;
import com.kwad.sdk.core.p1120j.InterfaceC15065a;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15135d;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.C15257f;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.utils.C15599by;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C13541t extends C13514e implements InterfaceC13494e, InterfaceC13500g, InterfaceC15067c {

    /* JADX INFO: renamed from: Jj */
    private C13496b f58232Jj;

    /* JADX INFO: renamed from: Jk */
    private boolean f58233Jk;

    /* JADX INFO: renamed from: Jm */
    private long f58235Jm;

    /* JADX INFO: renamed from: Jn */
    private C14059az f58236Jn;

    /* JADX INFO: renamed from: Jp */
    private ViewGroup f58238Jp;

    /* JADX INFO: renamed from: ff */
    @Nullable
    private KsAdWebView f58240ff;

    /* JADX INFO: renamed from: fh */
    private C14013a f58241fh;

    /* JADX INFO: renamed from: fi */
    private C15229b f58242fi;

    /* JADX INFO: renamed from: hu */
    private C15044d f58243hu;

    /* JADX INFO: renamed from: hw */
    private Vibrator f58244hw;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;
    private long mStartTime;

    /* JADX INFO: renamed from: Jl */
    private boolean f58234Jl = false;

    /* JADX INFO: renamed from: Jo */
    private boolean f58237Jo = false;

    /* JADX INFO: renamed from: Jq */
    private final Runnable f58239Jq = new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.t.1
        @Override // java.lang.Runnable
        public final void run() {
            C13541t.m62792a(C13541t.this, true);
            C13506c.m62411a(C13541t.this.mAdTemplate, C15133b.m68996cT(C13541t.this.mAdTemplate), SystemClock.elapsedRealtime() - C13541t.this.f58235Jm, 1, "");
            C13541t.this.m62810ng();
        }
    };

    @Override // com.kwad.components.p890ad.splashscreen.InterfaceC13500g
    /* JADX INFO: renamed from: aw */
    public final void mo62319aw(int i) {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m62792a(C13541t c13541t, boolean z) {
        c13541t.f58237Jo = true;
        return true;
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.mStartTime = SystemClock.elapsedRealtime();
        this.f57954HC.f57892GP.mo65466a(this);
        ViewGroup viewGroup = (ViewGroup) findViewById(C14385R.id.ksad_splash_webview_container);
        this.f58238Jp = viewGroup;
        viewGroup.setVisibility(0);
        try {
            this.f58240ff = new KsAdWebView(getContext());
            this.f58240ff.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.f58238Jp.addView(this.f58240ff);
        } catch (Throwable unused) {
        }
        AdTemplate adTemplate = this.f57954HC.mAdTemplate;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
        this.f58233Jk = false;
        this.f58234Jl = false;
        String strM68996cT = C15133b.m68996cT(this.mAdTemplate);
        if (this.f58240ff != null && !TextUtils.isEmpty(strM68996cT) && !this.f57954HC.f57897GU) {
            this.f58235Jm = SystemClock.elapsedRealtime();
            C13506c.m62413ay(this.mAdTemplate);
            m62790a(this.f58240ff, strM68996cT);
            C15599by.m71276a(this.f58239Jq, null, C15133b.m69124et(this.mAdInfo));
        } else {
            m62810ng();
        }
        this.f57954HC.m62331a(this);
    }

    /* JADX INFO: renamed from: bi */
    private void m62794bi() {
        C15229b c15229b = new C15229b();
        this.f58242fi = c15229b;
        c15229b.setAdTemplate(this.mAdTemplate);
        C15229b c15229b2 = this.f58242fi;
        c15229b2.mScreenOrientation = 0;
        AdBaseFrameLayout adBaseFrameLayout = this.f57954HC.mRootContainer;
        c15229b2.bbV = adBaseFrameLayout;
        c15229b2.adW = adBaseFrameLayout;
        c15229b2.ade = this.f58240ff;
        c15229b2.mReportExtData = null;
        c15229b2.bbX = false;
        c15229b2.bbY = C13501h.m62326o(this.mAdInfo);
    }

    /* JADX INFO: renamed from: a */
    private void m62790a(KsAdWebView ksAdWebView, final String str) {
        ksAdWebView.setBackgroundColor(0);
        ksAdWebView.setVisibility(0);
        m62794bi();
        m62786a((WebView) ksAdWebView, str);
        ksAdWebView.setClientConfig(ksAdWebView.getClientConfig().m69495fo(this.f57954HC.mAdTemplate).m69485b(new C15257f() { // from class: com.kwad.components.ad.splashscreen.presenter.t.3
            @Override // com.kwad.sdk.core.webview.C15257f, com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onReceivedHttpError(int i, String str2, String str3) {
                super.onReceivedHttpError(i, str2, str3);
                C15599by.m71278b(C13541t.this.f58239Jq);
                C13541t.this.m62810ng();
                C13506c.m62411a(C13541t.this.mAdTemplate, str, SystemClock.elapsedRealtime() - C13541t.this.f58235Jm, 2, str2);
            }

            @Override // com.kwad.sdk.core.webview.C15257f, com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onPageFinished() {
                super.onPageFinished();
                C13506c.m62414b(C13541t.this.mAdTemplate, str, SystemClock.elapsedRealtime() - C13541t.this.f58235Jm);
            }
        }));
        C13506c.m62415d(str, this.mAdTemplate);
        try {
            ksAdWebView.loadUrl(str);
        } catch (Throwable unused) {
            m62810ng();
        }
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    /* JADX INFO: renamed from: a */
    private void m62786a(WebView webView, String str) {
        m62795bl();
        webView.getSettings().setAllowFileAccess(true);
        C14013a c14013a = new C14013a(webView);
        this.f58241fh = c14013a;
        m62789a(c14013a, str);
        webView.addJavascriptInterface(this.f58241fh, "KwaiAd");
    }

    /* JADX INFO: renamed from: bl */
    private void m62795bl() {
        C14013a c14013a = this.f58241fh;
        if (c14013a != null) {
            c14013a.destroy();
            this.f58241fh = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m62789a(C14013a c14013a, final String str) {
        c14013a.m64923a(new C14063bc(this.f58242fi, this.f57954HC.mApkDownloadHelper));
        c14013a.m64923a(m62813nj());
        c14013a.m64923a(m62812ni());
        c14013a.m64923a(new C14039af(this.f58242fi));
        c14013a.m64923a(new C14110f());
        c14013a.m64923a(new C14052as(new C14052as.b() { // from class: com.kwad.components.ad.splashscreen.presenter.t.4
            @Override // com.kwad.components.core.webview.jshandler.C14052as.b
            /* JADX INFO: renamed from: a */
            public final void mo59366a(C14052as.a aVar) {
                C14994c.m68247d("SplashWebViewPresenter", "updatePageStatus: " + aVar);
                C15599by.m71278b(C13541t.this.f58239Jq);
                if (aVar.status == 1) {
                    C13541t.this.f57954HC.f57908Hf = SystemClock.elapsedRealtime() - C13541t.this.mStartTime;
                    if (!C13541t.this.f58237Jo) {
                        if (C13541t.this.f58236Jn != null) {
                            C13541t.this.f58236Jn.m65092yx();
                            C13541t.this.f58236Jn.m65093yy();
                        }
                    } else {
                        C13541t.this.f57954HC.isWebTimeout = true;
                    }
                    if (C15133b.m69121er(C13541t.this.mAdInfo)) {
                        C13541t.this.m62815nf();
                        return;
                    }
                    return;
                }
                C13506c.m62411a(C13541t.this.mAdTemplate, str, SystemClock.elapsedRealtime() - C13541t.this.f58235Jm, 3, "");
                C13541t.this.m62810ng();
            }
        }, str));
        c14013a.m64923a(new C14062bb(new C14062bb.a() { // from class: com.kwad.components.ad.splashscreen.presenter.t.5
            @Override // com.kwad.components.core.webview.jshandler.C14062bb.a
            /* JADX INFO: renamed from: cR */
            public final void mo59859cR() {
                C13541t.this.m62797cL();
            }
        }));
        c14013a.m64923a(new C14046am(this.f58242fi));
        c14013a.m64924b(new C14084o(this.f58242fi));
        c14013a.m64924b(new C14083n(this.f58242fi));
        C14059az c14059az = new C14059az();
        this.f58236Jn = c14059az;
        c14013a.m64923a(c14059az);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cL */
    public void m62797cL() {
        if (this.f58243hu != null || this.f58234Jl) {
            return;
        }
        float fM69015dK = C15133b.m69015dK(this.f57954HC.mAdTemplate);
        boolean zM69046dZ = C15133b.m69046dZ(C15136e.m69168eO(this.f57954HC.mAdTemplate));
        boolean zM69086ea = C15133b.m69086ea(C15136e.m69168eO(this.f57954HC.mAdTemplate));
        C15044d c15044d = new C15044d(zM69046dZ, fM69015dK);
        this.f58243hu = c15044d;
        c15044d.m68504bG(zM69086ea);
        this.f58243hu.m68503a(new InterfaceC15042b() { // from class: com.kwad.components.ad.splashscreen.presenter.t.6
            @Override // com.kwad.sdk.core.p1117g.InterfaceC15042b
            /* JADX INFO: renamed from: cj */
            public final void mo59570cj() {
            }

            @Override // com.kwad.sdk.core.p1117g.InterfaceC15042b
            /* JADX INFO: renamed from: a */
            public final void mo59569a(double d) {
                boolean zM63143pG = AlertDialogC13602b.m63143pG();
                if (!C13541t.this.f57954HC.f57892GP.mo65465Ae() || zM63143pG) {
                    return;
                }
                C13541t.this.m62800f(d);
                if (C13541t.this.f58244hw == null) {
                    C13541t c13541t = C13541t.this;
                    c13541t.f58244hw = c13541t.m62782F(c13541t.getContext());
                }
                C15599by.m71275a(C13541t.this.getContext(), C13541t.this.f58244hw);
                C13541t.this.f58243hu.m68506cc(C13541t.this.getContext());
            }
        });
        this.f58243hu.m68505cb(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public Vibrator m62782F(Context context) {
        if (context != null) {
            return (Vibrator) getContext().getSystemService("vibrator");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m62800f(final double d) {
        C13501h c13501h = this.f57954HC;
        if (c13501h != null) {
            c13501h.m62329a(1, getContext(), 157, 2, new C13501h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.t.7
                @Override // com.kwad.components.p890ad.splashscreen.C13501h.a
                /* JADX INFO: renamed from: b */
                public final void mo62353b(@NonNull C14554b c14554b) {
                    c14554b.m67246j(d);
                }
            });
        }
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: nf */
    public final void m62815nf() {
        if (this.f58233Jk) {
            return;
        }
        this.f58233Jk = true;
        C14543a.a aVar = new C14543a.a();
        aVar.aLk = C13503b.m62356t(this.mAdInfo);
        C14552c.m67171d(this.f57954HC.mAdTemplate, (JSONObject) null, new C14554b().m67229ee(SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE).m67223b(aVar));
        C14164a.m65237zA().m65239cl(SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ng */
    public void m62810ng() {
        this.f58234Jl = true;
        KsAdWebView ksAdWebView = this.f58240ff;
        if (ksAdWebView != null) {
            ksAdWebView.setVisibility(8);
        }
        ViewGroup viewGroup = this.f58238Jp;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        final Presenter presenterM62814z = m62814z(this.mAdInfo);
        if (presenterM62814z != null) {
            C15599by.postOnUiThread(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.t.8
                @Override // java.lang.Runnable
                public final void run() {
                    C13541t.this.m70402a(presenterM62814z, true);
                }
            });
        } else {
            m62811nh();
        }
    }

    /* JADX INFO: renamed from: z */
    private Presenter m62814z(AdInfo adInfo) {
        if (C15132a.m68982dv(C15136e.m69168eO(this.f57954HC.mAdTemplate))) {
            if (C15133b.m69103ei(adInfo)) {
                return new ViewOnClickListenerC13530m();
            }
            return null;
        }
        if (C15133b.m69099eg(this.mAdInfo)) {
            return new ViewOnClickListenerC13532o();
        }
        if (C15133b.m69103ei(this.mAdInfo)) {
            return new ViewOnClickListenerC13530m();
        }
        if (C15133b.m69109el(this.mAdInfo)) {
            return new C13539r();
        }
        if (C15564as.isOrientationPortrait() && C15133b.m69111em(this.mAdInfo)) {
            return new ViewOnClickListenerC13529l();
        }
        if (C15564as.isOrientationPortrait() && C15133b.m69113en(this.mAdInfo)) {
            return new ViewOnClickListenerC13531n();
        }
        if (C15564as.isOrientationPortrait() && C15133b.m69115eo(this.mAdInfo)) {
            return new C13538q();
        }
        if (C15564as.isOrientationPortrait() && C15133b.m69117ep(this.mAdInfo)) {
            return new C13533p();
        }
        return null;
    }

    /* JADX INFO: renamed from: nh */
    private void m62811nh() {
        m62815nf();
        C13496b c13496b = new C13496b((ViewGroup) getRootView(), (ViewStub) findViewById(C14385R.id.ksad_splash_actionbar_native_stub), C15135d.m69152eD(this.mAdTemplate), this.f57954HC.mApkDownloadHelper);
        this.f58232Jj = c13496b;
        c13496b.m62313az(this.mAdTemplate);
        this.f58232Jj.m62312a(this);
        this.f58232Jj.m62314ng();
    }

    @Override // com.kwad.components.p890ad.splashscreen.InterfaceC13500g
    /* JADX INFO: renamed from: mc */
    public final void mo62320mc() {
        C15044d c15044d = this.f58243hu;
        if (c15044d != null) {
            c15044d.m68506cc(getContext());
        }
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bz */
    public final void mo59300bz() {
        C15044d c15044d = this.f58243hu;
        if (c15044d != null) {
            c15044d.m68505cb(getContext());
        }
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bA */
    public final void mo59299bA() {
        C15044d c15044d = this.f58243hu;
        if (c15044d != null) {
            c15044d.m68506cc(getContext());
        }
    }

    /* JADX INFO: renamed from: ni */
    private C14095z m62812ni() {
        return new C14095z(this.f58242fi, this.f57954HC.mApkDownloadHelper, new InterfaceC15249a() { // from class: com.kwad.components.ad.splashscreen.presenter.t.9
            @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
            /* JADX INFO: renamed from: a */
            public final void mo59194a(C15252a c15252a) {
                if (C14445a.m66629HW()) {
                    return;
                }
                if (c15252a.m69582PM() || C13501h.m62326o(C13541t.this.mAdInfo)) {
                    C13541t.this.m62791a(false, c15252a.ara, c15252a.f59666nm, c15252a.arb.f59669QY);
                }
            }
        });
    }

    /* JADX INFO: renamed from: nj */
    private C14036ac m62813nj() {
        return new C14036ac(this.f58242fi, this.f57954HC.mApkDownloadHelper, new InterfaceC15249a() { // from class: com.kwad.components.ad.splashscreen.presenter.t.10
            @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
            /* JADX INFO: renamed from: a */
            public final void mo59194a(C15252a c15252a) {
                if (c15252a.aqY || !C13501h.m62326o(C13541t.this.mAdInfo)) {
                    C13541t.this.m62791a(false, c15252a.aqY ? 1 : 3, c15252a.f59666nm, "");
                }
            }
        }, (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m62791a(boolean z, int i, int i2, String str) {
        this.f57954HC.m62333ab();
        boolean z2 = !TextUtils.isEmpty(str);
        int i3 = 0;
        boolean z3 = i == 1;
        if (!z2) {
            JSONObject jSONObject = new JSONObject();
            try {
                C13501h c13501h = this.f57954HC;
                if (c13501h != null) {
                    C13493a c13493a = c13501h.f57890GN;
                    if (c13493a != null) {
                        jSONObject.put("duration", c13493a.getCurrentPosition());
                    }
                    if (z) {
                        i3 = 153;
                    } else if (z3) {
                        i3 = MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA;
                    }
                    try {
                        C14552c.m67132a(this.f57954HC.mAdTemplate, new C14554b().m67225ec(i3), jSONObject);
                    } catch (JSONException e) {
                        e = e;
                        C14994c.printStackTrace(e);
                    }
                } else {
                    i3 = i2;
                }
            } catch (JSONException e2) {
                e = e2;
                i3 = i2;
            }
        }
        C13606a.a aVarM63210aN = new C13606a.a(this.f57954HC.mRootContainer.getContext()).m63206aJ(this.f57954HC.mAdTemplate).m63229b(this.f57954HC.mApkDownloadHelper).m63221as(z3).m63210aN(i);
        if (!z2) {
            i2 = i3;
        }
        C13606a.m63178a(aVarM63210aN.m63209aM(i2).m63218aq(str).m63208aL(1).m63223au(z2).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.splashscreen.presenter.t.2
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
            }
        }));
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        InterfaceC15065a interfaceC15065a;
        super.onUnbind();
        C13496b c13496b = this.f58232Jj;
        if (c13496b != null) {
            c13496b.onUnbind();
        }
        C15044d c15044d = this.f58243hu;
        if (c15044d != null) {
            c15044d.m68506cc(getContext());
        }
        C14059az c14059az = this.f58236Jn;
        if (c14059az != null) {
            c14059az.m65094yz();
            this.f58236Jn.m65089yA();
        }
        C13501h c13501h = this.f57954HC;
        if (c13501h != null && (interfaceC15065a = c13501h.f57892GP) != null) {
            interfaceC15065a.mo65467b(this);
        }
        m62795bl();
    }

    @Override // com.kwad.components.p890ad.splashscreen.InterfaceC13494e
    /* JADX INFO: renamed from: i */
    public final void mo62304i(boolean z, boolean z2) {
        C14994c.m68247d("SplashWebViewPresenter", "isClick: " + z + ", isActionBar: " + z2);
        m62791a(!z, z2 ? 1 : 3, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA, null);
    }
}
