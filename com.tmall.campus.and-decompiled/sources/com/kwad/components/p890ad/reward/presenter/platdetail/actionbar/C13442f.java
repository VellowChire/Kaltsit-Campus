package com.kwad.components.p890ad.reward.presenter.platdetail.actionbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.SystemClock;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.p1037t.C13981x;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.playable.PlayableSource;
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
import com.kwad.components.core.webview.tachikoma.p1043b.C14110f;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.components.p890ad.reward.p942e.AbstractC13273a;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.p946i.C13299b;
import com.kwad.components.p890ad.reward.p948k.C13325q;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.utils.C15564as;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13442f extends C13385b {

    /* JADX INFO: renamed from: ff */
    @Nullable
    private KsAdWebView f57505ff;

    /* JADX INFO: renamed from: fg */
    private C14045al.a f57506fg;

    /* JADX INFO: renamed from: fh */
    private C14013a f57507fh;

    /* JADX INFO: renamed from: fi */
    private C15229b f57508fi;

    /* JADX INFO: renamed from: fk */
    private C14059az f57510fk;

    /* JADX INFO: renamed from: fp */
    private ValueAnimator f57515fp;

    /* JADX INFO: renamed from: fq */
    private ValueAnimator f57516fq;
    private C13609d mApkDownloadHelper;
    private String mUrl;

    /* JADX INFO: renamed from: sB */
    private RewardActionBarControl f57517sB;

    /* JADX INFO: renamed from: wL */
    private KsLogoView f57518wL;

    /* JADX INFO: renamed from: zs */
    private boolean f57520zs;

    /* JADX INFO: renamed from: zt */
    private long f57521zt;

    /* JADX INFO: renamed from: fj */
    private int f57509fj = -1;

    /* JADX INFO: renamed from: za */
    private RewardActionBarControl.InterfaceC13436d f57519za = new RewardActionBarControl.InterfaceC13436d() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f.1
        @Override // com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.RewardActionBarControl.InterfaceC13436d
        /* JADX INFO: renamed from: f */
        public final boolean mo61961f(InterfaceC13437a interfaceC13437a) {
            C13442f c13442f = C13442f.this;
            c13442f.f57520zs = c13442f.m62026f(interfaceC13437a);
            return C13442f.this.f57520zs;
        }
    };
    private InterfaceC13279g mPlayEndPageListener = new AbstractC13273a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f.2
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
        /* JADX INFO: renamed from: dd */
        public final void mo59968dd() {
            C13442f.this.release();
        }
    };

    /* JADX INFO: renamed from: fl */
    private InterfaceC15249a f57511fl = new InterfaceC15249a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f.3
        @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
        /* JADX INFO: renamed from: a */
        public final void mo59194a(C15252a c15252a) {
            C13442f.this.f57143uj.f56632sy.mo60066dc();
        }
    };

    /* JADX INFO: renamed from: fm */
    private C14045al.b f57512fm = new C14045al.b() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f.5
        @Override // com.kwad.components.core.webview.jshandler.C14045al.b
        /* JADX INFO: renamed from: a */
        public final void mo59364a(C14045al.a aVar) {
            C13442f.this.f57506fg = aVar;
            C13442f.this.f57505ff.setTranslationY(aVar.height + aVar.bottomMargin);
        }
    };

    /* JADX INFO: renamed from: fn */
    private C14044ak.b f57513fn = new C14044ak.b() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f.6
        @Override // com.kwad.components.core.webview.jshandler.C14044ak.b
        /* JADX INFO: renamed from: a */
        public final void mo59365a(C14044ak.a aVar) {
            C13442f.this.f57520zs = false;
            C13442f.this.m62017bp();
        }
    };

    /* JADX INFO: renamed from: fo */
    private C14052as.b f57514fo = new C14052as.b() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f.7
        @Override // com.kwad.components.core.webview.jshandler.C14052as.b
        /* JADX INFO: renamed from: a */
        public final void mo59366a(C14052as.a aVar) {
            C13442f.this.f57509fj = aVar.status;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - C13442f.this.f57521zt;
            C14994c.m68254i("RewardActionBarWeb", "load time:" + jElapsedRealtime + ", pageStatus: " + C13442f.this.f57509fj);
            if (C13442f.this.f57509fj == 1) {
                C13823a.m64115vL().m64138i(C13442f.this.f57143uj.mAdTemplate, jElapsedRealtime);
            } else {
                C13350d.m61338a(C13442f.this.f57143uj.mAdTemplate, C13442f.this.f57143uj.f56619sO, "play_card", C15133b.m68998cV(C13442f.this.f57143uj.mAdTemplate), System.currentTimeMillis() - C13442f.this.f57505ff.getLoadTime(), 3);
            }
            if (C13442f.this.f57143uj.m61087gY()) {
                return;
            }
            C13442f.this.f57517sB.m61954jC();
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57505ff = (KsAdWebView) findViewById(C14385R.id.ksad_play_web_card_webView);
        this.f57518wL = (KsLogoView) findViewById(C14385R.id.ksad_ad_label_play_bar);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13290g c13290g = this.f57143uj;
        C13350d.m61335a(c13290g.mAdTemplate, c13290g.f56619sO, "play_card");
        RewardActionBarControl rewardActionBarControl = this.f57143uj.f56606sB;
        this.f57517sB = rewardActionBarControl;
        rewardActionBarControl.m61951a(this.f57519za);
        m62023ds();
    }

    /* JADX INFO: renamed from: ds */
    private void m62023ds() {
        if (this.f57505ff == null || !C15133b.m69000cX(this.f57143uj.mAdTemplate)) {
            return;
        }
        this.mApkDownloadHelper = this.f57143uj.mApkDownloadHelper;
        m62012bi();
        m62013bj();
        this.f57143uj.m61068b(this.mPlayEndPageListener);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        RewardActionBarControl rewardActionBarControl = this.f57517sB;
        if (rewardActionBarControl != null) {
            rewardActionBarControl.m61951a((RewardActionBarControl.InterfaceC13436d) null);
        }
        this.f57143uj.m61077c(this.mPlayEndPageListener);
        m62019br();
        release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release() {
        this.f57509fj = -1;
        KsAdWebView ksAdWebView = this.f57505ff;
        if (ksAdWebView != null) {
            ksAdWebView.setVisibility(8);
        }
        m62015bl();
    }

    /* JADX INFO: renamed from: bi */
    private void m62012bi() {
        C15229b c15229b = new C15229b();
        this.f57508fi = c15229b;
        c15229b.setAdTemplate(this.f57143uj.mAdTemplate);
        C15229b c15229b2 = this.f57508fi;
        C13290g c13290g = this.f57143uj;
        c15229b2.mScreenOrientation = c13290g.mScreenOrientation;
        AdBaseFrameLayout adBaseFrameLayout = c13290g.mRootContainer;
        c15229b2.bbV = adBaseFrameLayout;
        c15229b2.adW = adBaseFrameLayout;
        c15229b2.ade = this.f57505ff;
    }

    /* JADX INFO: renamed from: bj */
    private void m62013bj() {
        this.f57509fj = -1;
        m62014bk();
        this.f57505ff.setBackgroundColor(0);
        this.f57505ff.getBackground().setAlpha(0);
        this.f57505ff.setVisibility(4);
        this.f57505ff.setClientConfig(this.f57505ff.getClientConfig().m69495fo(this.f57143uj.mAdTemplate).m69485b(m62032jG()));
        this.f57521zt = SystemClock.elapsedRealtime();
        this.mUrl = C15133b.m68998cV(this.f57143uj.mAdTemplate);
        C14994c.m68247d("RewardActionBarWeb", "startPreloadWebView url: " + this.mUrl);
        C13290g c13290g = this.f57143uj;
        C13350d.m61336a(c13290g.mAdTemplate, c13290g.f56619sO, "play_card", this.mUrl);
        this.f57505ff.loadUrl(this.mUrl);
    }

    /* JADX INFO: renamed from: jG */
    private KsAdWebView.InterfaceC15224e m62032jG() {
        return new KsAdWebView.InterfaceC15224e() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f.4
            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onPageStart() {
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onReceivedHttpError(int i, String str, String str2) {
                C13350d.m61338a(C13442f.this.f57143uj.mAdTemplate, C13442f.this.f57143uj.f56619sO, "play_card", C15133b.m68998cV(C13442f.this.f57143uj.mAdTemplate), System.currentTimeMillis() - C13442f.this.f57505ff.getLoadTime(), 2);
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onPageFinished() {
                C13350d.m61337a(C13442f.this.f57143uj.mAdTemplate, C13442f.this.f57143uj.f56619sO, "play_card", C13442f.this.mUrl, System.currentTimeMillis() - C13442f.this.f57505ff.getLoadTime());
            }
        };
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    /* JADX INFO: renamed from: bk */
    private void m62014bk() {
        m62015bl();
        C14013a c14013a = new C14013a(this.f57505ff);
        this.f57507fh = c14013a;
        m62006a(c14013a);
        this.f57505ff.addJavascriptInterface(this.f57507fh, "KwaiAd");
    }

    /* JADX INFO: renamed from: bl */
    private void m62015bl() {
        C14013a c14013a = this.f57507fh;
        if (c14013a != null) {
            c14013a.destroy();
            this.f57507fh = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m62006a(C14013a c14013a) {
        c14013a.m64923a(new C14036ac(this.f57508fi, this.mApkDownloadHelper, this.f57511fl, (byte) 0));
        c14013a.m64923a(new C14110f());
        c14013a.m64923a(new C13325q(this.f57508fi, this.mApkDownloadHelper, this.f57143uj, -1L, this.f57511fl, null));
        c14013a.m64923a(new C14039af(this.f57508fi));
        c14013a.m64923a(new C14042ai(this.f57508fi));
        c14013a.m64923a(new C14038ae(this.f57508fi));
        c14013a.m64923a(new C14045al(this.f57508fi, this.f57512fm));
        c14013a.m64923a(new C14052as(this.f57514fo, C15133b.m68998cV(this.f57143uj.mAdTemplate)));
        C14059az c14059az = new C14059az();
        this.f57510fk = c14059az;
        c14013a.m64923a(c14059az);
        c14013a.m64923a(new C14063bc(this.f57508fi, this.mApkDownloadHelper));
        c14013a.m64923a(new C14044ak(this.f57513fn));
        c14013a.m64923a(new C14046am(this.f57508fi));
        c14013a.m64924b(new C14084o(this.f57508fi));
        c14013a.m64924b(new C14083n(this.f57508fi));
        c14013a.m64923a(new C13299b(getContext(), this.f57143uj.mAdTemplate, PlayableSource.ACTIONBAR_CLICK));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public boolean m62026f(InterfaceC13437a interfaceC13437a) {
        KsAdWebView ksAdWebView = this.f57505ff;
        if (ksAdWebView == null) {
            return false;
        }
        if (ksAdWebView.getVisibility() == 0) {
            return true;
        }
        if (this.f57509fj == 1) {
            m62028g(interfaceC13437a);
            return true;
        }
        m62020bs();
        return false;
    }

    /* JADX INFO: renamed from: g */
    private void m62028g(final InterfaceC13437a interfaceC13437a) {
        if (this.f57506fg == null) {
            m62016bo();
            return;
        }
        m62010ab(this.f57143uj.mAdTemplate);
        m62019br();
        this.f57505ff.setVisibility(0);
        KsAdWebView ksAdWebView = this.f57505ff;
        C14045al.a aVar = this.f57506fg;
        ValueAnimator valueAnimatorM64766c = C13981x.m64766c(ksAdWebView, aVar.height + aVar.bottomMargin, 0);
        this.f57515fp = valueAnimatorM64766c;
        valueAnimatorM64766c.setInterpolator(new DecelerateInterpolator(2.0f));
        this.f57515fp.setDuration(500L);
        this.f57515fp.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f.8
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                if (C13442f.this.f57510fk != null) {
                    C13442f.this.f57510fk.m65092yx();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (C13442f.this.f57510fk != null) {
                    C13442f.this.f57510fk.m65093yy();
                }
                InterfaceC13437a interfaceC13437a2 = interfaceC13437a;
                if (interfaceC13437a2 != null) {
                    interfaceC13437a2.mo61576a(RewardActionBarControl.ShowActionBarResult.SHOW_H5_SUCCESS, C13442f.this.f57505ff);
                }
            }
        });
        this.f57515fp.start();
    }

    /* JADX INFO: renamed from: bo */
    private void m62016bo() {
        m62010ab(this.f57143uj.mAdTemplate);
        C14059az c14059az = this.f57510fk;
        if (c14059az != null) {
            c14059az.m65092yx();
        }
        this.f57505ff.setVisibility(0);
        C14059az c14059az2 = this.f57510fk;
        if (c14059az2 != null) {
            c14059az2.m65093yy();
        }
    }

    /* JADX INFO: renamed from: ab */
    private void m62010ab(AdTemplate adTemplate) {
        KsLogoView ksLogoView;
        if (!C15132a.m68919cS(C15136e.m69168eO(adTemplate)) || C15564as.isOrientationPortrait() || (ksLogoView = this.f57518wL) == null) {
            return;
        }
        ksLogoView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bp */
    public void m62017bp() {
        if (this.f57505ff.getVisibility() != 0) {
            return;
        }
        if (this.f57506fg == null) {
            m62018bq();
            return;
        }
        m62019br();
        KsAdWebView ksAdWebView = this.f57505ff;
        C14045al.a aVar = this.f57506fg;
        ValueAnimator valueAnimatorM64766c = C13981x.m64766c(ksAdWebView, 0, aVar.height + aVar.bottomMargin);
        this.f57516fq = valueAnimatorM64766c;
        valueAnimatorM64766c.setInterpolator(new DecelerateInterpolator(2.0f));
        this.f57516fq.setDuration(300L);
        this.f57516fq.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.f.9
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                if (C13442f.this.f57510fk != null) {
                    C13442f.this.f57510fk.m65094yz();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                C13442f.this.f57505ff.setVisibility(4);
                if (C13442f.this.f57510fk != null) {
                    C13442f.this.f57510fk.m65089yA();
                }
            }
        });
        this.f57516fq.start();
    }

    /* JADX INFO: renamed from: bq */
    private void m62018bq() {
        if (this.f57505ff.getVisibility() != 0) {
            return;
        }
        C14059az c14059az = this.f57510fk;
        if (c14059az != null) {
            c14059az.m65094yz();
        }
        this.f57505ff.setVisibility(4);
        C14059az c14059az2 = this.f57510fk;
        if (c14059az2 != null) {
            c14059az2.m65089yA();
        }
    }

    /* JADX INFO: renamed from: br */
    private void m62019br() {
        ValueAnimator valueAnimator = this.f57515fp;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f57515fp.cancel();
        }
        ValueAnimator valueAnimator2 = this.f57516fq;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.f57516fq.cancel();
        }
    }

    /* JADX INFO: renamed from: bs */
    private void m62020bs() {
        String str;
        int i = this.f57509fj;
        if (i == -1) {
            str = "timeout";
        } else if (i != 1) {
            str = "h5error";
        } else {
            str = "others";
        }
        C14994c.m68256w("RewardActionBarWeb", "show webCard fail, reason: " + str);
    }
}
