package com.kwad.components.p890ad.interstitial.p926f;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.kwad.components.core.p1037t.C13959b;
import com.kwad.components.core.video.ViewOnClickListenerC13995a;
import com.kwad.components.core.widget.KsAutoCloseView;
import com.kwad.components.core.widget.p1048a.C14205c;
import com.kwad.components.p890ad.interstitial.p923c.C13185b;
import com.kwad.components.p890ad.interstitial.p924d.C13188b;
import com.kwad.components.p890ad.interstitial.p926f.C13197c;
import com.kwad.components.p890ad.interstitial.p928g.C13202a;
import com.kwad.components.p890ad.interstitial.p929h.C13207d;
import com.kwad.components.p890ad.interstitial.p929h.InterfaceC13208e;
import com.kwad.components.p890ad.interstitial.report.C13209a;
import com.kwad.components.p890ad.interstitial.report.C13211c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.p1120j.C15068d;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.videoview.TextureViewSurfaceTextureListenerC15175a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.widget.KSFrameLayout;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13198d extends C13196b {

    /* JADX INFO: renamed from: nt */
    public static float f56041nt = 1.3333334f;

    /* JADX INFO: renamed from: nu */
    private static float f56042nu = 0.749f;

    /* JADX INFO: renamed from: nv */
    private static float f56043nv = 0.8f;

    /* JADX INFO: renamed from: nw */
    private static float f56044nw = 1.0f;

    /* JADX INFO: renamed from: cB */
    private TextureViewSurfaceTextureListenerC15175a f56045cB;

    /* JADX INFO: renamed from: fx */
    private C14205c f56046fx;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;

    /* JADX INFO: renamed from: mK */
    private KsAutoCloseView f56047mK;

    /* JADX INFO: renamed from: mN */
    private C13197c f56048mN;

    /* JADX INFO: renamed from: nr */
    private boolean f56049nr;

    /* JADX INFO: renamed from: ns */
    private KSFrameLayout f56050ns;

    /* JADX INFO: renamed from: nx */
    private C13197c.b f56051nx;

    /* JADX INFO: renamed from: ny */
    private C15068d f56052ny = new C15068d() { // from class: com.kwad.components.ad.interstitial.f.d.5
        @Override // com.kwad.sdk.core.p1120j.C15068d, com.kwad.sdk.core.p1120j.InterfaceC15067c
        /* JADX INFO: renamed from: bz */
        public final void mo59300bz() {
            if (!C13198d.this.mAdTemplate.mPvReported && !C13198d.this.f56048mN.f56009mR && C13198d.this.f56048mN.f56004ls != null) {
                C13198d.this.f56048mN.f56004ls.onAdShow();
                C13198d.this.f56048mN.f56005lx.getTimerHelper().startTiming();
                C13211c.m60505eZ().m60516c(C13198d.this.f56048mN.mAdTemplate, 1);
            }
            C14554b c14554bM67241eo = new C14554b().m67241eo(C13198d.this.f56048mN.f56019nb);
            if (!C13198d.this.mAdTemplate.mPvReported) {
                C13211c.m60505eZ().m60511H(C13198d.this.mAdTemplate);
            }
            C13959b.m64682wF().m64683a(C13198d.this.mAdTemplate, null, c14554bM67241eo);
            C13198d.this.f56047mK.setCountDownPaused(false);
        }

        @Override // com.kwad.sdk.core.p1120j.C15068d, com.kwad.sdk.core.p1120j.InterfaceC15067c
        /* JADX INFO: renamed from: bA */
        public final void mo59299bA() {
            C13198d.this.f56047mK.setCountDownPaused(true);
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        KsAutoCloseView ksAutoCloseView = (KsAutoCloseView) findViewById(C14385R.id.ksad_interstitial_auto_close);
        this.f56047mK = ksAutoCloseView;
        ksAutoCloseView.setViewListener(new KsAutoCloseView.InterfaceC14199a() { // from class: com.kwad.components.ad.interstitial.f.d.1
            @Override // com.kwad.components.core.widget.KsAutoCloseView.InterfaceC14199a
            /* JADX INFO: renamed from: en */
            public final void mo60385en() {
                C13198d.this.m60384o(true);
            }

            @Override // com.kwad.components.core.widget.KsAutoCloseView.InterfaceC14199a
            /* JADX INFO: renamed from: eo */
            public final void mo60386eo() {
                C13198d.this.m60384o(false);
            }
        });
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f56048mN.m60342b(this.f56051nx);
        C14205c c14205c = this.f56046fx;
        if (c14205c != null) {
            c14205c.mo65467b(this.f56052ny);
            this.f56046fx.m65463Ab();
        }
    }

    @Override // com.kwad.components.p890ad.interstitial.p926f.C13196b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13197c c13197c = (C13197c) m70400SB();
        this.f56048mN = c13197c;
        this.mAdTemplate = c13197c.mAdTemplate;
        C13211c.m60505eZ().m60510G(this.f56048mN.mAdTemplate);
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.f56048mN.mAdTemplate);
        this.mAdInfo = adInfoM69168eO;
        int i = C15132a.m68874bd(adInfoM69168eO).width;
        if (i > 0) {
            f56041nt = r0.height / i;
        }
        this.f56048mN.f56001gp.setBackgroundColor(Color.parseColor("#99000000"));
        this.f56048mN.f56006mO.setVisibility(0);
        this.f56048mN.f56006mO.m60468L(this.mAdTemplate);
        this.f56048mN.m60336a(m60381ek());
        m60382el();
        this.f56048mN.f56006mO.setViewListener(new InterfaceC13208e() { // from class: com.kwad.components.ad.interstitial.f.d.2
            @Override // com.kwad.components.p890ad.interstitial.p929h.InterfaceC13208e
            /* JADX INFO: renamed from: ep */
            public final void mo60391ep() {
                C13198d.this.m60380e(3, C13198d.this.f56048mN.f56006mO.m60480fq() ? 53 : 85);
            }

            @Override // com.kwad.components.p890ad.interstitial.p929h.InterfaceC13208e
            /* JADX INFO: renamed from: p */
            public final void mo60402p(boolean z) {
                if (C13198d.this.f56045cB != null) {
                    C13198d.this.f56045cB.setVideoSoundEnable(z);
                }
            }

            @Override // com.kwad.components.p890ad.interstitial.p929h.InterfaceC13208e
            /* JADX INFO: renamed from: eo */
            public final void mo60390eo() {
                C13198d.this.m60384o(false);
            }

            @Override // com.kwad.components.p890ad.interstitial.p929h.InterfaceC13208e
            /* JADX INFO: renamed from: eq */
            public final void mo60392eq() {
                C13198d.this.m60380e(1, 39);
            }

            @Override // com.kwad.components.p890ad.interstitial.p929h.InterfaceC13208e
            /* JADX INFO: renamed from: er */
            public final void mo60393er() {
                C13198d.this.m60380e(1, 29);
            }

            @Override // com.kwad.components.p890ad.interstitial.p929h.InterfaceC13208e
            /* JADX INFO: renamed from: es */
            public final void mo60394es() {
                C13198d.this.m60380e(3, 85);
            }

            @Override // com.kwad.components.p890ad.interstitial.p929h.InterfaceC13208e
            /* JADX INFO: renamed from: et */
            public final void mo60395et() {
                C13198d.this.m60380e(3, 85);
            }

            @Override // com.kwad.components.p890ad.interstitial.p929h.InterfaceC13208e
            /* JADX INFO: renamed from: eu */
            public final void mo60396eu() {
                C13198d.this.m60380e(2, 53);
            }

            @Override // com.kwad.components.p890ad.interstitial.p929h.InterfaceC13208e
            /* JADX INFO: renamed from: q */
            public final void mo60403q(boolean z) {
                C13198d.this.f56049nr = z;
            }

            @Override // com.kwad.components.p890ad.interstitial.p929h.InterfaceC13208e
            /* JADX INFO: renamed from: a */
            public final void mo60387a(KSFrameLayout kSFrameLayout) {
                C13198d.this.f56050ns = kSFrameLayout;
            }

            @Override // com.kwad.components.p890ad.interstitial.p929h.InterfaceC13208e
            /* JADX INFO: renamed from: ev */
            public final void mo60397ev() {
                C13198d.this.m60380e(2, 30);
            }

            @Override // com.kwad.components.p890ad.interstitial.p929h.InterfaceC13208e
            /* JADX INFO: renamed from: ew */
            public final void mo60398ew() {
                C13198d.this.m60380e(2, 31);
            }

            @Override // com.kwad.components.p890ad.interstitial.p929h.InterfaceC13208e
            /* JADX INFO: renamed from: ex */
            public final void mo60399ex() {
                C13198d.this.m60380e(2, 32);
            }

            @Override // com.kwad.components.p890ad.interstitial.p929h.InterfaceC13208e
            /* JADX INFO: renamed from: ey */
            public final void mo60400ey() {
                C13198d.this.m60380e(3, 15);
            }

            @Override // com.kwad.components.p890ad.interstitial.p929h.InterfaceC13208e
            /* JADX INFO: renamed from: ez */
            public final void mo60401ez() {
                C13198d.this.m60380e(3, 16);
            }

            @Override // com.kwad.components.p890ad.interstitial.p929h.InterfaceC13208e
            /* JADX INFO: renamed from: eA */
            public final void mo60388eA() {
                C13198d.this.m60380e(3, 17);
            }

            @Override // com.kwad.components.p890ad.interstitial.p929h.InterfaceC13208e
            /* JADX INFO: renamed from: eB */
            public final void mo60389eB() {
                C13198d.this.m60380e(3, 35);
            }
        });
        C14205c c14205c = new C14205c(this.f56048mN.f56006mO, 100);
        this.f56046fx = c14205c;
        c14205c.mo65466a(this.f56052ny);
        this.f56046fx.m65462Aa();
        final boolean zM68873bc = C15132a.m68873bc(this.mAdInfo);
        getContext();
        final boolean zM71004VM = C15564as.m71004VM();
        this.f56048mN.f56006mO.setRatio(m60375c(zM71004VM, zM68873bc));
        final ViewGroup viewGroup = (ViewGroup) findViewById(C14385R.id.ksad_interstitial_native);
        viewGroup.setVisibility(0);
        viewGroup.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.interstitial.f.d.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ViewGroup.LayoutParams layoutParamsM60367a = zM71004VM ? C13198d.m60367a(C13198d.this.getRootView().getWidth(), zM68873bc) : C13198d.m60365Y(C13198d.this.getRootView().getHeight());
                ViewParent parent = C13198d.this.f56048mN.f56006mO.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(C13198d.this.f56048mN.f56006mO);
                }
                viewGroup.addView(C13198d.this.f56048mN.f56006mO);
                C13198d.this.f56048mN.f56006mO.m60474f(layoutParamsM60367a.width, layoutParamsM60367a.height);
                viewGroup.requestLayout();
                viewGroup.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.interstitial.f.d.3.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        if (C13198d.this.f56045cB != null) {
                            C13198d.this.f56045cB.requestLayout();
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: renamed from: ek */
    private C13197c.b m60381ek() {
        C13197c.b bVar = new C13197c.b() { // from class: com.kwad.components.ad.interstitial.f.d.4
            @Override // com.kwad.components.p890ad.interstitial.p926f.C13197c.b
            /* JADX INFO: renamed from: c */
            public final void mo60319c(long j, long j2) {
                C13209a.m60492eV().m60496b(C13198d.this.mAdTemplate, j, j2);
            }
        };
        this.f56051nx = bVar;
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static ViewGroup.LayoutParams m60367a(int i, boolean z) {
        float f;
        if (z) {
            f = f56043nv;
        } else {
            f = f56044nw;
        }
        int i2 = (int) (i * f);
        return new ViewGroup.LayoutParams(i2, (int) (i2 * (z ? f56041nt : 0.749f)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static ViewGroup.LayoutParams m60365Y(int i) {
        int i2 = (int) (i * f56042nu);
        return new ViewGroup.LayoutParams((int) (i2 / 0.749f), i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m60380e(int i, int i2) {
        if (this.f56048mN.m60340a(new C13197c.c(getContext()).m60361l(this.f56049nr).m60354a(this.f56050ns.getTouchCoords()).m60352W(i).m60353X(i2)) && C13188b.m60236x(this.mAdTemplate)) {
            C13197c c13197c = this.f56048mN;
            if (c13197c.f56005lx != null) {
                c13197c.m60339a(false, -1, c13197c.f55999cB);
                this.f56048mN.f56005lx.dismiss();
                this.f56048mN.m60341ac();
            }
        }
    }

    /* JADX INFO: renamed from: el */
    private void m60382el() {
        final C13207d c13207d = this.f56048mN.f56006mO;
        c13207d.setAdTemplate(this.mAdTemplate);
        if (C15132a.m68880bj(this.mAdInfo)) {
            c13207d.m60472c(C15132a.m68871ba(this.mAdInfo).materialUrl, this.mAdTemplate);
            c13207d.m60473d(true, true);
            c13207d.m60481u(false);
        } else {
            c13207d.m60481u(true);
            String url = C15132a.m68845bA(this.mAdInfo).getUrl();
            if (!TextUtils.isEmpty(url)) {
                c13207d.m60472c(url, this.mAdTemplate);
                c13207d.m60473d(true, false);
            } else {
                c13207d.m60473d(false, false);
            }
            TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = this.f56048mN.f55999cB;
            this.f56045cB = textureViewSurfaceTextureListenerC15175a;
            if (textureViewSurfaceTextureListenerC15175a.getParent() != null) {
                ((ViewGroup) this.f56045cB.getParent()).removeView(this.f56045cB);
            }
            if (C15132a.m68879bi(this.mAdInfo)) {
                c13207d.m60469a(C15132a.m68872bb(this.mAdInfo).height / C15132a.m68872bb(this.mAdInfo).width, this.f56045cB);
            }
            c13207d.m60482v(this.f56048mN.f56000ce.isVideoSoundEnable());
            final int iM68776N = C15132a.m68776N(this.mAdInfo);
            this.f56048mN.m60337a(new ViewOnClickListenerC13995a.c() { // from class: com.kwad.components.ad.interstitial.f.d.6
                @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
                @SuppressLint({"SetTextI18n"})
                /* JADX INFO: renamed from: d */
                public final void mo59086d(long j) {
                    int i = iM68776N - ((int) (j / 1000));
                    if (i >= 0) {
                        c13207d.m60467C(String.valueOf(i));
                    } else {
                        c13207d.m60476fm();
                    }
                }

                @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
                public final void onVideoPlayStart() {
                    c13207d.m60481u(true);
                }

                @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
                /* JADX INFO: renamed from: as */
                public final void mo59084as() {
                    c13207d.m60473d(false, false);
                }

                @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
                /* JADX INFO: renamed from: at */
                public final void mo59085at() {
                    C13198d.this.f56045cB.setVisibility(8);
                    if (C13198d.this.f56048mN.m60333M(C13198d.this.getContext())) {
                        return;
                    }
                    c13207d.m60478fo();
                }
            });
            c13207d.m60470a(this.mAdTemplate, this.mAdInfo);
            c13207d.m60481u(true);
            this.f56048mN.f56014mW.add(new C13197c.d() { // from class: com.kwad.components.ad.interstitial.f.d.7
                @Override // com.kwad.components.p890ad.interstitial.p926f.C13197c.d
                /* JADX INFO: renamed from: ei */
                public final void mo60321ei() {
                    c13207d.m60479fp();
                    C13198d.this.f56045cB.setVisibility(0);
                }
            });
        }
        this.f56048mN.m60335a(getContext(), this.mAdInfo, this.mAdTemplate, c13207d.getBlurBgView());
        String strM68780Q = C15132a.m68780Q(this.mAdInfo);
        if (TextUtils.isEmpty(strM68780Q)) {
            strM68780Q = C15132a.m68817aa(this.mAdInfo);
        }
        KSImageLoader.loadImage(c13207d.getTailFrameView(), strM68780Q, this.mAdTemplate);
        if (m60377c(this.mAdInfo)) {
            this.f56047mK.m65447bq(true);
            m60383em();
        } else {
            this.f56047mK.m65447bq(false);
        }
    }

    /* JADX INFO: renamed from: c */
    private static float m60375c(boolean z, boolean z2) {
        if (z && z2) {
            return f56041nt;
        }
        return 0.749f;
    }

    /* JADX INFO: renamed from: em */
    private void m60383em() {
        AdInfo adInfo = this.mAdInfo;
        int iMin = adInfo.adInsertScreenInfo.autoCloseTime;
        if (C15132a.m68879bi(adInfo)) {
            iMin = Math.min(iMin, C15132a.m68776N(this.mAdInfo));
            this.f56048mN.f56006mO.m60476fm();
            this.f56048mN.f56006mO.m60477fn();
        }
        this.f56047mK.m65446au(iMin);
        C14552c.m67139b(this.mAdTemplate, 165, (JSONObject) null);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m60377c(AdInfo adInfo) {
        return adInfo.adInsertScreenInfo.autoCloseTime > 0 && !C15132a.m68861bQ(adInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m60384o(boolean z) {
        C13197c c13197c = this.f56048mN;
        if (!c13197c.f56009mR && !z && !c13197c.f56007mP && !c13197c.f56008mQ && C13202a.m60443e(c13197c)) {
            this.f56048mN.f56008mQ = true;
            C13185b.m60217K(getContext());
            return;
        }
        this.f56048mN.m60339a(z, -1, this.f56045cB);
        this.f56048mN.f56005lx.dismiss();
        TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = this.f56045cB;
        if (textureViewSurfaceTextureListenerC15175a != null) {
            textureViewSurfaceTextureListenerC15175a.release();
        }
        this.f56048mN.m60341ac();
    }
}
