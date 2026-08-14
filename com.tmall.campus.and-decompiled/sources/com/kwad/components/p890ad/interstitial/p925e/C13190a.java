package com.kwad.components.p890ad.interstitial.p925e;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.kwad.components.core.internal.api.InterfaceC13756a;
import com.kwad.components.p890ad.C13025b;
import com.kwad.components.p890ad.fullscreen.C13159g;
import com.kwad.components.p890ad.interstitial.C13180b;
import com.kwad.components.p890ad.interstitial.C13183c;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.core.response.model.AdResultData;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.e.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13190a extends C13025b implements InterfaceC13756a, KsInterstitialAd {

    /* JADX INFO: renamed from: mE */
    private final boolean f55941mE;

    /* JADX INFO: renamed from: mF */
    private C13159g f55942mF;

    /* JADX INFO: renamed from: mG */
    private C13180b f55943mG;

    /* JADX INFO: renamed from: mH */
    @NonNull
    private final C13183c f55944mH;

    public C13190a(boolean z, @NonNull AdResultData adResultData) {
        super(adResultData);
        this.f55941mE = z;
        if (z) {
            this.f55942mF = new C13159g(adResultData);
        } else {
            this.f55943mG = new C13180b(adResultData);
        }
        this.f55944mH = new C13183c();
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd
    public final void showInterstitialAd(Activity activity, KsVideoPlayConfig ksVideoPlayConfig) {
        if (this.f55941mE) {
            this.f55942mF.showFullScreenVideoAd(activity, ksVideoPlayConfig);
        } else {
            this.f55943mG.showInterstitialAd(activity, ksVideoPlayConfig);
        }
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd
    public final void setAdInteractionListener(KsInterstitialAd.AdInteractionListener adInteractionListener) {
        this.f55944mH.m60215a(adInteractionListener);
        if (this.f55941mE) {
            this.f55942mF.setFullScreenVideoAdInteractionListener(this.f55944mH);
        } else {
            this.f55943mG.setAdInteractionListener(this.f55944mH);
        }
    }
}
