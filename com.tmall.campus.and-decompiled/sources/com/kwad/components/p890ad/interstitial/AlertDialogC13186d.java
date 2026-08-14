package com.kwad.components.p890ad.interstitial;

import android.app.Activity;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.kwad.components.core.p976e.p977a.C13597h;
import com.kwad.components.core.p983g.C13623a;
import com.kwad.components.core.proxy.AbstractAlertDialogC13917g;
import com.kwad.components.core.widget.C14210f;
import com.kwad.components.core.widget.InterfaceC14211g;
import com.kwad.components.p890ad.interstitial.aggregate.C13178b;
import com.kwad.components.p890ad.interstitial.aggregate.C13179c;
import com.kwad.components.p890ad.interstitial.p922b.C13182b;
import com.kwad.components.p890ad.interstitial.p928g.C13203b;
import com.kwad.components.p890ad.interstitial.p929h.AbstractC13204a;
import com.kwad.components.p890ad.interstitial.p929h.C13206c;
import com.kwad.components.p890ad.interstitial.report.C13211c;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.commercial.convert.C14477c;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1079a.p1080a.C14391c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15598bx;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.d */
/* JADX INFO: loaded from: classes5.dex */
public final class AlertDialogC13186d extends AbstractAlertDialogC13917g {

    /* JADX INFO: renamed from: lo */
    private AbstractC13204a f55930lo;

    /* JADX INFO: renamed from: lp */
    private boolean f55931lp;

    /* JADX INFO: renamed from: lq */
    private C13203b f55932lq;

    /* JADX INFO: renamed from: lr */
    @NonNull
    private final KsAdVideoPlayConfig f55933lr;

    /* JADX INFO: renamed from: ls */
    private KsInterstitialAd.AdInteractionListener f55934ls;

    /* JADX INFO: renamed from: lt */
    private final InterfaceC14211g f55935lt;
    private final AdResultData mAdResultData;
    private final AdTemplate mAdTemplate;
    public long mStartRenderTime;
    private C15598bx mTimerHelper;

    @Override // com.kwad.components.core.proxy.AbstractAlertDialogC13917g
    /* JADX INFO: renamed from: dB */
    public final float mo60229dB() {
        return 0.0f;
    }

    @Override // com.kwad.components.core.proxy.AbstractAlertDialogC13917g
    public final int getLayoutId() {
        return 0;
    }

    public final void setAdInteractionListener(KsInterstitialAd.AdInteractionListener adInteractionListener) {
        this.f55934ls = adInteractionListener;
        AbstractC13204a abstractC13204a = this.f55930lo;
        if (abstractC13204a != null) {
            abstractC13204a.setAdInteractionListener(adInteractionListener);
        }
    }

    public final C15598bx getTimerHelper() {
        if (this.mTimerHelper == null) {
            this.mTimerHelper = new C15598bx();
        }
        return this.mTimerHelper;
    }

    public AlertDialogC13186d(@NonNull Activity activity, @NonNull AdResultData adResultData, KsVideoPlayConfig ksVideoPlayConfig, KsInterstitialAd.AdInteractionListener adInteractionListener) {
        super(activity);
        this.mStartRenderTime = -1L;
        this.f55935lt = new InterfaceC14211g() { // from class: com.kwad.components.ad.interstitial.d.1
            @Override // com.kwad.components.core.widget.InterfaceC14211g
            /* JADX INFO: renamed from: k */
            public final void mo60232k(boolean z) {
                if (AlertDialogC13186d.this.f55931lp) {
                    Activity activity2 = AlertDialogC13186d.this.mActivity;
                    C14962b.m68046LW();
                    if (activity2 == C14962b.getCurrentActivity()) {
                        C14552c.m67186m(AlertDialogC13186d.this.mAdTemplate, z ? 2 : 1);
                        AlertDialogC13186d.this.m60226dE();
                    }
                }
            }
        };
        this.mStartRenderTime = SystemClock.elapsedRealtime();
        this.f55934ls = adInteractionListener;
        this.f55933lr = new KsAdVideoPlayConfig.Builder().videoSoundEnable(ksVideoPlayConfig != null && ksVideoPlayConfig.isVideoSoundEnable()).dataFlowAutoStart(C13182b.m60208dO()).build();
        this.mAdResultData = adResultData;
        this.mAdTemplate = C15134c.m69145r(adResultData);
    }

    @Override // com.kwad.components.core.proxy.AbstractAlertDialogC13917g
    /* JADX INFO: renamed from: dC */
    public final ViewGroup mo60230dC() {
        C14210f c14210f = new C14210f(this.mContext);
        c14210f.setOrientationChangeListener(this.f55935lt);
        return c14210f;
    }

    @Override // com.kwad.components.core.proxy.AbstractAlertDialogC13917g
    /* JADX INFO: renamed from: g */
    public final void mo60231g(View view) {
        C13597h.m63118a(getWindow());
        m60226dE();
        C13211c.m60505eZ().m60508E(this.mAdTemplate);
        C14477c.m66872ch(this.mAdTemplate);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m60228e(AdResultData adResultData) {
        return C15134c.m69148u(adResultData);
    }

    /* JADX INFO: renamed from: dD */
    private static boolean m60225dD() {
        return C14969e.m68201La();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dE */
    public void m60226dE() {
        if (m60225dD()) {
            this.f55930lo = new C13179c(this.mContext);
        } else if (m60228e(this.mAdResultData)) {
            this.f55930lo = new C13178b(this.mContext);
        } else {
            this.f55930lo = new C13206c(this.mContext);
        }
        this.f55930lo.mo60193a(this.mAdResultData, this, this.f55933lr, this.f55934ls, 0);
        this.f59380DY.removeAllViews();
        this.f59380DY.addView(this.f55930lo);
        m60227dF();
    }

    /* JADX INFO: renamed from: dF */
    private void m60227dF() {
        C13203b c13203b = new C13203b(this.f55930lo, 100);
        this.f55932lq = c13203b;
        c13203b.mo65466a(new InterfaceC15067c() { // from class: com.kwad.components.ad.interstitial.d.2
            @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
            /* JADX INFO: renamed from: bz */
            public final void mo59300bz() {
                AlertDialogC13186d.this.getTimerHelper().m71272Xe();
            }

            @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
            /* JADX INFO: renamed from: bA */
            public final void mo59299bA() {
                AlertDialogC13186d.this.getTimerHelper().m71273Xf();
            }
        });
        this.f55932lq.m65462Aa();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C13203b c13203b = this.f55932lq;
        if (c13203b != null) {
            c13203b.release();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.f55931lp = z;
        AbstractC13204a abstractC13204a = this.f55930lo;
        if (abstractC13204a != null) {
            if (z) {
                abstractC13204a.mo60195dH();
            } else {
                abstractC13204a.mo60196dI();
            }
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractAlertDialogC13917g, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        try {
            super.dismiss();
            C14391c.m66332Hl().m66354Ho();
            KsInterstitialAd.AdInteractionListener adInteractionListener = this.f55934ls;
            if (adInteractionListener != null) {
                adInteractionListener.onPageDismiss();
            }
            AbstractC13204a abstractC13204a = this.f55930lo;
            if ((abstractC13204a instanceof C13206c) && !((C13206c) abstractC13204a).m60458fk() && C15132a.m68926cZ(C15136e.m69168eO(this.mAdTemplate))) {
                C14552c.m67196q(this.mAdTemplate, (int) Math.ceil(getTimerHelper().getTime() / 1000.0f));
            }
            C13597h.m63121pB();
            C13623a.m63383a(C14484e.m66910bA(this.mAdTemplate));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (C13182b.m60212dS()) {
            super.onBackPressed();
        }
    }
}
