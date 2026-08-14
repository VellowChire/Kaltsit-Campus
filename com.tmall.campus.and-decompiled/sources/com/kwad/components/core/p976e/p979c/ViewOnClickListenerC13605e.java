package com.kwad.components.core.p976e.p979c;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1033r.C13935a;
import com.kwad.components.core.p976e.p979c.AlertDialogC13602b;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.webview.C14013a;
import com.kwad.components.core.webview.jshandler.C14036ac;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14039af;
import com.kwad.components.core.webview.jshandler.C14042ai;
import com.kwad.components.core.webview.jshandler.C14044ak;
import com.kwad.components.core.webview.jshandler.C14045al;
import com.kwad.components.core.webview.jshandler.C14046am;
import com.kwad.components.core.webview.jshandler.C14052as;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14063bc;
import com.kwad.components.core.webview.jshandler.C14083n;
import com.kwad.components.core.webview.jshandler.C14084o;
import com.kwad.components.core.webview.jshandler.C14095z;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.download.p1111a.C15006c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.utils.C15550ae;
import com.kwad.sdk.utils.C15552ag;
import com.kwad.sdk.utils.C15566au;

/* JADX INFO: renamed from: com.kwad.components.core.e.c.e */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13605e extends C13603c implements View.OnClickListener {

    /* JADX INFO: renamed from: QE */
    private Runnable f58654QE;

    /* JADX INFO: renamed from: Qv */
    @Nullable
    public AlertDialogC13602b f58656Qv;

    /* JADX INFO: renamed from: Qw */
    public AlertDialogC13602b.b f58657Qw;

    /* JADX INFO: renamed from: ff */
    private KsAdWebView f58658ff;

    /* JADX INFO: renamed from: fh */
    private C14013a f58659fh;

    /* JADX INFO: renamed from: fi */
    private C15229b f58660fi;

    /* JADX INFO: renamed from: fk */
    private C14059az f58661fk;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;

    /* JADX INFO: renamed from: QF */
    private boolean f58655QF = false;

    /* JADX INFO: renamed from: fl */
    private InterfaceC15249a f58662fl = new InterfaceC15249a() { // from class: com.kwad.components.core.e.c.e.1
        @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
        /* JADX INFO: renamed from: a */
        public final void mo59194a(C15252a c15252a) {
            C14994c.m68247d("DownloadTipsDialogWebCardPresenter", "onAdClicked convertBridgeClicked: " + ViewOnClickListenerC13605e.this.f58655QF);
            ViewOnClickListenerC13605e.m63158a(ViewOnClickListenerC13605e.this, true);
        }
    };

    /* JADX INFO: renamed from: fm */
    private C14045al.b f58663fm = new C14045al.b() { // from class: com.kwad.components.core.e.c.e.4
        @Override // com.kwad.components.core.webview.jshandler.C14045al.b
        /* JADX INFO: renamed from: a */
        public final void mo59364a(C14045al.a aVar) {
            C14994c.m68247d("DownloadTipsDialogWebCardPresenter", "onAdFrameValid=" + aVar);
            ViewOnClickListenerC13605e.this.f58658ff.setTranslationY((float) (aVar.height + aVar.bottomMargin));
        }
    };

    /* JADX INFO: renamed from: fn */
    private C14044ak.b f58664fn = new C14044ak.b() { // from class: com.kwad.components.core.e.c.e.5
        @Override // com.kwad.components.core.webview.jshandler.C14044ak.b
        /* JADX INFO: renamed from: a */
        public final void mo59365a(C14044ak.a aVar) {
            C14994c.m68247d("DownloadTipsDialogWebCardPresenter", "handleWebCardHide");
            ViewOnClickListenerC13605e.this.m63163bq();
        }
    };

    /* JADX INFO: renamed from: fo */
    private C14052as.b f58665fo = new C14052as.b() { // from class: com.kwad.components.core.e.c.e.6
        @Override // com.kwad.components.core.webview.jshandler.C14052as.b
        /* JADX INFO: renamed from: a */
        public final void mo59366a(C14052as.a aVar) {
            C14994c.m68254i("DownloadTipsDialogWebCardPresenter", "updatePageStatus mPageState: " + aVar);
            if (aVar.status == 1) {
                ViewOnClickListenerC13605e.this.m63176pM();
                return;
            }
            ViewOnClickListenerC13605e.this.m63163bq();
            if (ViewOnClickListenerC13605e.this.getContext() != null) {
                C15550ae.m70825V(ViewOnClickListenerC13605e.this.getContext(), C15552ag.m70837dl(ViewOnClickListenerC13605e.this.getContext()));
            }
        }
    };

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m63158a(ViewOnClickListenerC13605e viewOnClickListenerC13605e, boolean z) {
        viewOnClickListenerC13605e.f58655QF = true;
        return true;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f58658ff = (KsAdWebView) findViewById(C14385R.id.ksad_download_tips_web_card_webView);
    }

    @Override // com.kwad.components.core.p976e.p979c.C13603c, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13604d c13604d = this.f58651Qx;
        this.f58656Qv = c13604d.f58652Qv;
        this.f58657Qw = c13604d.f58653Qw;
        this.mAdTemplate = c13604d.mAdTemplate;
        c13604d.mRootContainer.setOnClickListener(this);
        this.mApkDownloadHelper = this.f58651Qx.mApkDownloadHelper;
        m63160bi();
        m63174pK();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        m63176pM();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        release();
    }

    private void release() {
        this.f58658ff.setVisibility(8);
        this.f58658ff.release();
        m63162bl();
    }

    /* JADX INFO: renamed from: bi */
    private void m63160bi() {
        C15229b c15229b = new C15229b();
        this.f58660fi = c15229b;
        c15229b.setAdTemplate(this.f58651Qx.mAdTemplate);
        C15229b c15229b2 = this.f58660fi;
        AdBaseFrameLayout adBaseFrameLayout = this.f58651Qx.mRootContainer;
        c15229b2.bbV = adBaseFrameLayout;
        c15229b2.adW = adBaseFrameLayout;
        c15229b2.ade = this.f58658ff;
    }

    /* JADX INFO: renamed from: pK */
    private void m63174pK() {
        m63161bk();
        this.f58658ff.loadUrl(this.f58657Qw.url);
        this.f58658ff.postDelayed(m63175pL(), 1500L);
        this.f58658ff.setBackgroundColor(0);
        this.f58658ff.getBackground().setAlpha(0);
        this.f58658ff.setVisibility(0);
    }

    /* JADX INFO: renamed from: pL */
    private Runnable m63175pL() {
        if (this.f58654QE == null) {
            this.f58654QE = new Runnable() { // from class: com.kwad.components.core.e.c.e.2
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnClickListenerC13605e.this.m63163bq();
                    if (ViewOnClickListenerC13605e.this.getContext() != null) {
                        C15550ae.m70825V(ViewOnClickListenerC13605e.this.getContext(), C15552ag.m70837dl(ViewOnClickListenerC13605e.this.getContext()));
                    }
                }
            };
        }
        return this.f58654QE;
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    /* JADX INFO: renamed from: bk */
    private void m63161bk() {
        C14994c.m68247d("DownloadTipsDialogWebCardPresenter", "setupJsBridge");
        m63162bl();
        C14013a c14013a = new C14013a(this.f58658ff);
        this.f58659fh = c14013a;
        m63156a(c14013a);
        this.f58658ff.addJavascriptInterface(this.f58659fh, "KwaiAd");
    }

    /* JADX INFO: renamed from: bl */
    private void m63162bl() {
        C14013a c14013a = this.f58659fh;
        if (c14013a != null) {
            c14013a.destroy();
            this.f58659fh = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m63156a(C14013a c14013a) {
        c14013a.m64923a(new C14036ac(this.f58660fi, this.mApkDownloadHelper, this.f58662fl));
        c14013a.m64923a(new C14095z(this.f58660fi, this.mApkDownloadHelper, this.f58662fl, 1));
        c14013a.m64923a(new C14039af(this.f58660fi));
        c14013a.m64923a(new C14042ai(this.f58660fi));
        c14013a.m64923a(new C14038ae(this.f58660fi));
        c14013a.m64923a(new C14045al(this.f58660fi, this.f58663fm));
        c14013a.m64923a(new C14052as(this.f58665fo, this.f58657Qw.url));
        C14059az c14059az = new C14059az();
        this.f58661fk = c14059az;
        c14013a.m64923a(c14059az);
        c14013a.m64923a(new C14063bc(this.f58660fi, this.mApkDownloadHelper, new C15006c() { // from class: com.kwad.components.core.e.c.e.3
            @Override // com.kwad.sdk.core.download.p1111a.C15006c, com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                super.onInstalled();
                AdInfo adInfoM69168eO = C15136e.m69168eO(ViewOnClickListenerC13605e.this.mAdTemplate);
                String strM68795aE = C15132a.m68795aE(adInfoM69168eO);
                if (C15132a.m68811aU(adInfoM69168eO) && C15132a.m68802aL(adInfoM69168eO) && C15566au.m71035aw(ViewOnClickListenerC13605e.this.getContext(), strM68795aE) && C13935a.m64598wm().m64608wq() && C15132a.m68810aT(adInfoM69168eO) == 1) {
                    ViewOnClickListenerC13605e.this.f58656Qv.dismiss();
                }
            }
        }));
        c14013a.m64923a(new C14044ak(this.f58664fn));
        c14013a.m64923a(new C14046am(this.f58660fi));
        c14013a.m64924b(new C14084o(this.f58660fi));
        c14013a.m64924b(new C14083n(this.f58660fi));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: pM */
    public void m63176pM() {
        Runnable runnable = this.f58654QE;
        if (runnable != null) {
            this.f58658ff.removeCallbacks(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bq */
    public void m63163bq() {
        C14994c.m68247d("DownloadTipsDialogWebCardPresenter", "hideWithOutAnimation  convertBridgeClicked: " + this.f58655QF);
        if (this.f58658ff.getVisibility() != 0) {
            return;
        }
        C14059az c14059az = this.f58661fk;
        if (c14059az != null) {
            c14059az.m65094yz();
        }
        this.f58658ff.setVisibility(4);
        C14059az c14059az2 = this.f58661fk;
        if (c14059az2 != null) {
            c14059az2.m65089yA();
        }
        if (this.f58655QF) {
            C14552c.m67164cx(this.mAdTemplate);
        }
        AlertDialogC13602b alertDialogC13602b = this.f58656Qv;
        if (alertDialogC13602b == null || !alertDialogC13602b.isShowing()) {
            return;
        }
        this.f58656Qv.m63144an(this.f58655QF);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C14552c.m67164cx(this.mAdTemplate);
        AlertDialogC13602b alertDialogC13602b = this.f58656Qv;
        if (alertDialogC13602b != null) {
            alertDialogC13602b.dismiss();
        }
    }
}
