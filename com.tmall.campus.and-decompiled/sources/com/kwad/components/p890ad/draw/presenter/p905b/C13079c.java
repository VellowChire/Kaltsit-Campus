package com.kwad.components.p890ad.draw.presenter.p905b;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import com.kwad.components.core.p1037t.C13981x;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.InterfaceC14011l;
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
import com.kwad.components.p890ad.draw.p902b.C13069a;
import com.kwad.components.p890ad.draw.p902b.C13070b;
import com.kwad.components.p890ad.draw.presenter.p905b.C13077a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.presenter.b.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13079c extends C13069a {

    /* JADX INFO: renamed from: ee */
    private ViewGroup f55163ee;

    /* JADX INFO: renamed from: ff */
    private KsAdWebView f55164ff;

    /* JADX INFO: renamed from: fg */
    private C14045al.a f55165fg;

    /* JADX INFO: renamed from: fh */
    private C14013a f55166fh;

    /* JADX INFO: renamed from: fi */
    private C15229b f55167fi;

    /* JADX INFO: renamed from: fk */
    private C14059az f55169fk;

    /* JADX INFO: renamed from: fp */
    private ValueAnimator f55174fp;

    /* JADX INFO: renamed from: fq */
    private ValueAnimator f55175fq;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;

    /* JADX INFO: renamed from: fj */
    private int f55168fj = -1;
    private InterfaceC14011l mVideoPlayStateListener = new C14012m() { // from class: com.kwad.components.ad.draw.presenter.b.c.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayCompleted() {
            super.onMediaPlayCompleted();
            C13079c.this.release();
        }
    };

    /* JADX INFO: renamed from: eZ */
    private C13077a.b f55162eZ = new C13077a.b() { // from class: com.kwad.components.ad.draw.presenter.b.c.2
        @Override // com.kwad.components.p890ad.draw.presenter.p905b.C13077a.b
        /* JADX INFO: renamed from: bc */
        public final boolean mo59330bc() {
            return C13079c.this.m59351bm();
        }
    };

    /* JADX INFO: renamed from: fl */
    private InterfaceC15249a f55170fl = new InterfaceC15249a() { // from class: com.kwad.components.ad.draw.presenter.b.c.3
        @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
        /* JADX INFO: renamed from: a */
        public final void mo59194a(C15252a c15252a) {
            if (C13079c.this.f55094dQ.f55095dB != null) {
                C13079c.this.f55094dQ.f55095dB.onAdClicked();
            }
        }
    };

    /* JADX INFO: renamed from: fm */
    private C14045al.b f55171fm = new C14045al.b() { // from class: com.kwad.components.ad.draw.presenter.b.c.4
        @Override // com.kwad.components.core.webview.jshandler.C14045al.b
        /* JADX INFO: renamed from: a */
        public final void mo59364a(C14045al.a aVar) {
            C13079c.this.f55165fg = aVar;
            C13079c.this.f55164ff.setTranslationY(aVar.height + aVar.bottomMargin);
        }
    };

    /* JADX INFO: renamed from: fn */
    private C14044ak.b f55172fn = new C14044ak.b() { // from class: com.kwad.components.ad.draw.presenter.b.c.5
        @Override // com.kwad.components.core.webview.jshandler.C14044ak.b
        /* JADX INFO: renamed from: a */
        public final void mo59365a(C14044ak.a aVar) {
            C13079c.this.m59354bp();
        }
    };

    /* JADX INFO: renamed from: fo */
    private C14052as.b f55173fo = new C14052as.b() { // from class: com.kwad.components.ad.draw.presenter.b.c.6
        @Override // com.kwad.components.core.webview.jshandler.C14052as.b
        /* JADX INFO: renamed from: a */
        public final void mo59366a(C14052as.a aVar) {
            C13079c.this.f55168fj = aVar.status;
            C14994c.m68254i("DrawPlayWebCard", "updatePageStatus mPageState: " + aVar);
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f55163ee = (ViewGroup) findViewById(C14385R.id.ksad_ad_normal_container);
        this.f55164ff = (KsAdWebView) findViewById(C14385R.id.ksad_play_web_card_webView);
    }

    @Override // com.kwad.components.p890ad.draw.p902b.C13069a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13070b c13070b = this.f55094dQ;
        this.mAdTemplate = c13070b.mAdTemplate;
        c13070b.f55100dV.m59327a(this.f55162eZ);
        C13070b c13070b2 = this.f55094dQ;
        this.mApkDownloadHelper = c13070b2.mApkDownloadHelper;
        c13070b2.f55097dS.mo60550b(this.mVideoPlayStateListener);
        m59347bi();
        m59348bj();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f55094dQ.f55100dV.m59327a((C13077a.b) null);
        this.f55094dQ.f55097dS.mo60549a(this.mVideoPlayStateListener);
        m59356br();
        release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release() {
        this.f55168fj = -1;
        this.f55164ff.setVisibility(8);
        m59350bl();
    }

    /* JADX INFO: renamed from: bi */
    private void m59347bi() {
        C15229b c15229b = new C15229b();
        this.f55167fi = c15229b;
        c15229b.setAdTemplate(this.f55094dQ.mAdTemplate);
        C15229b c15229b2 = this.f55167fi;
        c15229b2.mScreenOrientation = 0;
        AdBaseFrameLayout adBaseFrameLayout = this.f55094dQ.mRootContainer;
        c15229b2.bbV = adBaseFrameLayout;
        c15229b2.adW = adBaseFrameLayout;
        c15229b2.ade = this.f55164ff;
    }

    /* JADX INFO: renamed from: bj */
    private void m59348bj() {
        this.f55168fj = -1;
        m59349bk();
        this.f55164ff.setBackgroundColor(0);
        this.f55164ff.getBackground().setAlpha(0);
        this.f55164ff.setVisibility(4);
        this.f55164ff.loadUrl(C15133b.m68998cV(this.mAdTemplate));
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    /* JADX INFO: renamed from: bk */
    private void m59349bk() {
        m59350bl();
        C14013a c14013a = new C14013a(this.f55164ff);
        this.f55166fh = c14013a;
        m59345a(c14013a);
        this.f55164ff.addJavascriptInterface(this.f55166fh, "KwaiAd");
    }

    /* JADX INFO: renamed from: bl */
    private void m59350bl() {
        C14013a c14013a = this.f55166fh;
        if (c14013a != null) {
            c14013a.destroy();
            this.f55166fh = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m59345a(C14013a c14013a) {
        c14013a.m64923a(new C14036ac(this.f55167fi, this.mApkDownloadHelper, this.f55170fl, (byte) 0));
        c14013a.m64923a(new C14095z(this.f55167fi, this.mApkDownloadHelper, this.f55170fl));
        c14013a.m64923a(new C14039af(this.f55167fi));
        c14013a.m64923a(new C14042ai(this.f55167fi));
        c14013a.m64923a(new C14038ae(this.f55167fi));
        c14013a.m64923a(new C14045al(this.f55167fi, this.f55171fm));
        c14013a.m64923a(new C14052as(this.f55173fo, C15133b.m68998cV(this.mAdTemplate)));
        C14059az c14059az = new C14059az();
        this.f55169fk = c14059az;
        c14013a.m64923a(c14059az);
        c14013a.m64923a(new C14063bc(this.f55167fi, this.mApkDownloadHelper));
        c14013a.m64923a(new C14044ak(this.f55172fn));
        c14013a.m64923a(new C14046am(this.f55167fi));
        c14013a.m64924b(new C14084o(this.f55167fi));
        c14013a.m64924b(new C14083n(this.f55167fi));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bm */
    public boolean m59351bm() {
        if (this.f55168fj == 1) {
            m59352bn();
            return true;
        }
        m59357bs();
        return false;
    }

    /* JADX INFO: renamed from: bn */
    private void m59352bn() {
        if (this.f55165fg == null) {
            m59353bo();
            return;
        }
        m59356br();
        this.f55163ee.setVisibility(8);
        this.f55164ff.setVisibility(0);
        KsAdWebView ksAdWebView = this.f55164ff;
        C14045al.a aVar = this.f55165fg;
        ValueAnimator valueAnimatorM64766c = C13981x.m64766c(ksAdWebView, aVar.height + aVar.bottomMargin, 0);
        this.f55174fp = valueAnimatorM64766c;
        valueAnimatorM64766c.setInterpolator(new DecelerateInterpolator(2.0f));
        this.f55174fp.setDuration(300L);
        this.f55174fp.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.draw.presenter.b.c.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                if (C13079c.this.f55169fk != null) {
                    C13079c.this.f55169fk.m65092yx();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (C13079c.this.f55169fk != null) {
                    C13079c.this.f55169fk.m65093yy();
                }
            }
        });
        this.f55174fp.start();
    }

    /* JADX INFO: renamed from: bo */
    private void m59353bo() {
        C14059az c14059az = this.f55169fk;
        if (c14059az != null) {
            c14059az.m65092yx();
        }
        this.f55163ee.setVisibility(8);
        this.f55164ff.setVisibility(0);
        C14059az c14059az2 = this.f55169fk;
        if (c14059az2 != null) {
            c14059az2.m65093yy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bp */
    public void m59354bp() {
        if (this.f55164ff.getVisibility() != 0) {
            return;
        }
        if (this.f55165fg == null) {
            m59355bq();
            return;
        }
        m59356br();
        KsAdWebView ksAdWebView = this.f55164ff;
        C14045al.a aVar = this.f55165fg;
        ValueAnimator valueAnimatorM64766c = C13981x.m64766c(ksAdWebView, 0, aVar.height + aVar.bottomMargin);
        this.f55175fq = valueAnimatorM64766c;
        valueAnimatorM64766c.setInterpolator(new DecelerateInterpolator(2.0f));
        this.f55175fq.setDuration(300L);
        this.f55175fq.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.draw.presenter.b.c.8
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                if (C13079c.this.f55169fk != null) {
                    C13079c.this.f55169fk.m65094yz();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                C13079c.this.f55164ff.setVisibility(4);
                C13079c.this.f55163ee.setVisibility(0);
                if (C13079c.this.f55169fk != null) {
                    C13079c.this.f55169fk.m65089yA();
                }
            }
        });
        this.f55175fq.start();
    }

    /* JADX INFO: renamed from: bq */
    private void m59355bq() {
        if (this.f55164ff.getVisibility() != 0) {
            return;
        }
        C14059az c14059az = this.f55169fk;
        if (c14059az != null) {
            c14059az.m65094yz();
        }
        this.f55164ff.setVisibility(4);
        this.f55163ee.setVisibility(0);
        C14059az c14059az2 = this.f55169fk;
        if (c14059az2 != null) {
            c14059az2.m65089yA();
        }
    }

    /* JADX INFO: renamed from: br */
    private void m59356br() {
        ValueAnimator valueAnimator = this.f55174fp;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f55174fp.cancel();
        }
        ValueAnimator valueAnimator2 = this.f55175fq;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.f55175fq.cancel();
        }
    }

    /* JADX INFO: renamed from: bs */
    private void m59357bs() {
        String str;
        int i = this.f55168fj;
        if (i == -1) {
            str = "timeout";
        } else if (i != 1) {
            str = "h5error";
        } else {
            str = "others";
        }
        C14994c.m68256w("DrawPlayWebCard", "show webCard fail, reason: " + str);
    }
}
