package com.kwad.components.p890ad.draw.presenter;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.C13981x;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.p890ad.draw.p902b.C13069a;
import com.kwad.components.p890ad.draw.view.DrawDownloadProgressBar;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.presenter.c */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13080c extends C13069a implements View.OnClickListener {

    /* JADX INFO: renamed from: ee */
    private ViewGroup f55184ee;

    /* JADX INFO: renamed from: ef */
    private TextView f55185ef;

    /* JADX INFO: renamed from: eg */
    private TextView f55186eg;

    /* JADX INFO: renamed from: eh */
    private TextView f55187eh;

    /* JADX INFO: renamed from: ei */
    private DrawDownloadProgressBar f55188ei;

    /* JADX INFO: renamed from: ej */
    private ValueAnimator f55189ej;

    /* JADX INFO: renamed from: ek */
    private int f55190ek;

    /* JADX INFO: renamed from: el */
    private int f55191el;

    /* JADX INFO: renamed from: em */
    private int f55192em;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;

    @Nullable
    private C13609d mApkDownloadHelper;
    private KsLogoView mLogoView;
    private InterfaceC14011l mVideoPlayStateListener = new C14012m() { // from class: com.kwad.components.ad.draw.presenter.c.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayStart() {
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            if (j2 >= ViewOnClickListenerC13080c.this.f55192em * 1000) {
                ViewOnClickListenerC13080c.this.f55094dQ.f55100dV.m59328ba();
            } else if (j2 >= ViewOnClickListenerC13080c.this.f55191el * 1000) {
                ViewOnClickListenerC13080c.this.m59372aX();
            } else if (j2 >= ViewOnClickListenerC13080c.this.f55190ek * 1000) {
                ViewOnClickListenerC13080c.this.m59370aV();
            }
        }
    };

    /* JADX INFO: renamed from: en */
    private KsAppDownloadListener f55193en = new AbstractC15004a() { // from class: com.kwad.components.ad.draw.presenter.c.2
        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onIdle() {
            ViewOnClickListenerC13080c.this.f55187eh.setText(C15132a.m68801aK(ViewOnClickListenerC13080c.this.mAdInfo));
            ViewOnClickListenerC13080c.this.f55188ei.m59407e(C15132a.m68801aK(ViewOnClickListenerC13080c.this.mAdInfo), ViewOnClickListenerC13080c.this.f55188ei.getMax());
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onProgressUpdate(int i) {
            ViewOnClickListenerC13080c.this.f55187eh.setText(i + "%");
            ViewOnClickListenerC13080c.this.f55188ei.m59407e(i + "%", i);
        }

        @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
        public final void onPaused(int i) {
            super.onPaused(i);
            ViewOnClickListenerC13080c.this.f55187eh.setText(C15132a.m68777Nx());
            ViewOnClickListenerC13080c.this.f55188ei.m59407e(C15132a.m68777Nx(), i);
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadFinished() {
            ViewOnClickListenerC13080c.this.f55187eh.setText(C15132a.m68907cK(ViewOnClickListenerC13080c.this.mAdTemplate));
            ViewOnClickListenerC13080c.this.f55188ei.m59407e(C15132a.m68907cK(ViewOnClickListenerC13080c.this.mAdTemplate), ViewOnClickListenerC13080c.this.f55188ei.getMax());
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadFailed() {
            ViewOnClickListenerC13080c.this.f55187eh.setText(C15132a.m68801aK(ViewOnClickListenerC13080c.this.mAdInfo));
            ViewOnClickListenerC13080c.this.f55188ei.m59407e(C15132a.m68801aK(ViewOnClickListenerC13080c.this.mAdInfo), ViewOnClickListenerC13080c.this.f55188ei.getMax());
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onInstalled() {
            ViewOnClickListenerC13080c.this.f55187eh.setText(C15132a.m68822af(ViewOnClickListenerC13080c.this.mAdInfo));
            ViewOnClickListenerC13080c.this.f55188ei.m59407e(C15132a.m68822af(ViewOnClickListenerC13080c.this.mAdInfo), ViewOnClickListenerC13080c.this.f55188ei.getMax());
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f55184ee = (ViewGroup) findViewById(C14385R.id.ksad_ad_normal_container);
        this.f55185ef = (TextView) findViewById(C14385R.id.ksad_ad_normal_title);
        this.f55186eg = (TextView) findViewById(C14385R.id.ksad_ad_normal_des);
        this.mLogoView = (KsLogoView) findViewById(C14385R.id.ksad_ad_normal_logo);
        this.f55187eh = (TextView) findViewById(C14385R.id.ksad_ad_normal_convert_btn);
        DrawDownloadProgressBar drawDownloadProgressBar = (DrawDownloadProgressBar) findViewById(C14385R.id.ksad_ad_light_convert_btn);
        this.f55188ei = drawDownloadProgressBar;
        drawDownloadProgressBar.setTextSize(16);
    }

    @Override // com.kwad.components.p890ad.draw.p902b.C13069a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        AdTemplate adTemplate = this.f55094dQ.mAdTemplate;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
        this.mApkDownloadHelper = this.f55094dQ.mApkDownloadHelper;
        m59369aU();
        this.mLogoView.m65454bl(this.mAdTemplate);
        this.f55187eh.setText(C15132a.m68801aK(this.mAdInfo));
        this.f55187eh.setVisibility(8);
        this.f55188ei.m59407e(C15132a.m68801aK(this.mAdInfo), this.f55188ei.getMax());
        this.f55188ei.setVisibility(8);
        this.f55184ee.setVisibility(0);
        this.f55184ee.setOnClickListener(this);
        if (C15132a.m68802aL(this.mAdInfo)) {
            this.f55185ef.setText(C15132a.m68792aB(this.mAdInfo));
            this.f55185ef.setVisibility(0);
            C13609d c13609d = this.mApkDownloadHelper;
            if (c13609d != null) {
                c13609d.m63299b(this.f55193en);
            }
        } else {
            this.f55185ef.setVisibility(8);
        }
        this.f55186eg.setText(C15132a.m68791aA(this.mAdInfo));
        this.f55094dQ.f55097dS.mo60550b(this.mVideoPlayStateListener);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        KsAppDownloadListener ksAppDownloadListener;
        super.onUnbind();
        m59371aW();
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d != null && (ksAppDownloadListener = this.f55193en) != null) {
            c13609d.m63302c(ksAppDownloadListener);
        }
        this.f55094dQ.f55097dS.mo60549a(this.mVideoPlayStateListener);
    }

    /* JADX INFO: renamed from: aU */
    private void m59369aU() {
        this.f55190ek = C15132a.m68894bx(this.mAdInfo);
        this.f55191el = C15132a.m68895by(this.mAdInfo);
        this.f55192em = C15132a.m68896bz(this.mAdInfo);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f55184ee) {
            m59372aX();
            m59368a(false, 2);
        } else if (view == this.f55187eh) {
            m59372aX();
            m59368a(true, 1);
        } else if (view == this.f55188ei) {
            m59368a(true, 1);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m59368a(boolean z, int i) {
        C13606a.m63178a(new C13606a.a(this.f55184ee.getContext()).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63210aN(i).m63221as(z).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.draw.presenter.c.3
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                C14552c.m67123a(ViewOnClickListenerC13080c.this.mAdTemplate, 1, ViewOnClickListenerC13080c.this.f55094dQ.mRootContainer.getTouchCoords());
                if (ViewOnClickListenerC13080c.this.f55094dQ.f55095dB != null) {
                    ViewOnClickListenerC13080c.this.f55094dQ.f55095dB.onAdClicked();
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aV */
    public void m59370aV() {
        if (this.f55187eh.getVisibility() == 0 || this.f55188ei.getVisibility() == 0) {
            return;
        }
        this.f55187eh.setOnClickListener(this);
        this.f55187eh.setVisibility(0);
        TextView textView = this.f55187eh;
        ValueAnimator valueAnimatorM64765b = C13981x.m64765b(textView, 0, C14445a.m66635a(textView.getContext(), 44.0f));
        this.f55189ej = valueAnimatorM64765b;
        valueAnimatorM64765b.setInterpolator(new DecelerateInterpolator(2.0f));
        this.f55189ej.setDuration(300L);
        this.f55189ej.start();
    }

    /* JADX INFO: renamed from: aW */
    private void m59371aW() {
        ValueAnimator valueAnimator = this.f55189ej;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f55189ej.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aX */
    public void m59372aX() {
        if (this.f55188ei.getVisibility() == 0) {
            return;
        }
        this.f55188ei.setOnClickListener(this);
        this.f55188ei.setVisibility(0);
        this.f55187eh.setVisibility(8);
    }
}
