package com.kwad.components.p890ad.interstitial;

import android.app.Activity;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.internal.api.C13758c;
import com.kwad.components.core.internal.api.InterfaceC13756a;
import com.kwad.components.p890ad.C13025b;
import com.kwad.components.p890ad.interstitial.p923c.C13185b;
import com.kwad.components.p890ad.interstitial.report.C13209a;
import com.kwad.components.p890ad.interstitial.report.C13211c;
import com.kwad.components.p890ad.interstitial.report.realtime.C13213a;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.commercial.convert.C14477c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1079a.p1080a.C14391c;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13180b extends C13025b implements InterfaceC13756a, KsInterstitialAd {

    /* JADX INFO: renamed from: bz */
    private C13758c f55909bz;

    /* JADX INFO: renamed from: lk */
    private C13183c f55910lk;

    /* JADX INFO: renamed from: ll */
    private AlertDialogC13186d f55911ll;

    @NonNull
    private final AdResultData mAdResultData;

    @NonNull
    private final AdTemplate mAdTemplate;

    public C13180b(@NonNull AdResultData adResultData) {
        super(adResultData);
        this.f55909bz = new C13758c();
        this.mAdResultData = adResultData;
        this.mAdTemplate = C15134c.m69145r(adResultData);
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd
    public final void showInterstitialAd(Activity activity, @Nullable KsVideoPlayConfig ksVideoPlayConfig) {
        C13211c.m60505eZ().m60506C(this.mAdTemplate);
        if (C14969e.m68139Jq() && (activity == null || activity.isFinishing())) {
            C14962b.m68046LW();
            activity = C14962b.getCurrentActivity();
        }
        if (activity == null || activity.isFinishing()) {
            C14994c.m68249e("InterstitialAdControl", "showInterstitialAd activity must not be null");
            C13213a.m60530fd();
            C13213a.m60526K(this.mAdTemplate);
            C13211c c13211cM60505eZ = C13211c.m60505eZ();
            AdTemplate adTemplate = this.mAdTemplate;
            C15085e c15085e = C15085e.aTk;
            c13211cM60505eZ.m60513a(adTemplate, c15085e.errorCode, c15085e.msg);
            return;
        }
        if (!C15472o.m70427Gs().m70448Fx()) {
            C13211c c13211cM60505eZ2 = C13211c.m60505eZ();
            AdTemplate adTemplate2 = this.mAdTemplate;
            C15085e c15085e2 = C15085e.aTl;
            c13211cM60505eZ2.m60513a(adTemplate2, c15085e2.errorCode, c15085e2.msg);
            C14994c.m68249e("InterstitialAdControl", "showInterstitialAd please init sdk first");
            return;
        }
        if (ksVideoPlayConfig == null) {
            ksVideoPlayConfig = new KsVideoPlayConfig.Builder().build();
        }
        C14477c.m66871cg(this.mAdTemplate);
        this.mAdTemplate.adShowStartTimeStamp = SystemClock.elapsedRealtime();
        if (ksVideoPlayConfig.isVideoSoundEnable()) {
            this.mAdTemplate.mInitVoiceStatus = 2;
        } else {
            this.mAdTemplate.mInitVoiceStatus = 1;
        }
        C14391c.m66332Hl().m66356bB(true);
        if (this.f55911ll == null) {
            try {
                AlertDialogC13186d alertDialogC13186d = new AlertDialogC13186d(activity, this.mAdResultData, ksVideoPlayConfig, this.f55910lk);
                this.f55911ll = alertDialogC13186d;
                alertDialogC13186d.show();
                C13185b.m60216J(activity);
            } catch (Throwable th) {
                C13213a.m60530fd();
                C13213a.m60528a(th.getMessage(), this.mAdTemplate);
            }
            C13211c.m60505eZ().m60507D(this.mAdTemplate);
        }
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd
    public final void setAdInteractionListener(@NonNull KsInterstitialAd.AdInteractionListener adInteractionListener) {
        if (this.f55910lk == null) {
            this.f55910lk = new C13183c() { // from class: com.kwad.components.ad.interstitial.b.1
                @Override // com.kwad.components.p890ad.interstitial.C13183c, com.kwad.components.p890ad.fullscreen.InterfaceC13160h
                public final void onAdShow() {
                    super.onAdShow();
                    C13209a.m60492eV().m60497z(C13180b.this.mAdTemplate);
                    C13180b.this.f55909bz.m63938h(C13180b.this);
                }

                @Override // com.kwad.components.p890ad.interstitial.C13183c, com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
                public final void onPageDismiss() {
                    super.onPageDismiss();
                    C13209a.m60492eV().m60493A(C13180b.this.mAdTemplate);
                    C13180b.this.f55909bz.m63939i(C13180b.this);
                }
            };
        }
        this.f55910lk.m60215a(adInteractionListener);
        AlertDialogC13186d alertDialogC13186d = this.f55911ll;
        if (alertDialogC13186d != null) {
            alertDialogC13186d.setAdInteractionListener(this.f55910lk);
        }
    }
}
