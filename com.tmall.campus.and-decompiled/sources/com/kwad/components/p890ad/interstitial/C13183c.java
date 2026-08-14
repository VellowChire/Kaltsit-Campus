package com.kwad.components.p890ad.interstitial;

import androidx.annotation.Nullable;
import com.kwad.components.p890ad.interstitial.p925e.InterfaceC13191b;
import com.kwad.sdk.api.KsInterstitialAd;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.c */
/* JADX INFO: loaded from: classes5.dex */
public class C13183c implements InterfaceC13191b {

    /* JADX INFO: renamed from: ln */
    @Nullable
    private KsInterstitialAd.AdInteractionListener f55922ln;

    /* JADX INFO: renamed from: a */
    public final void m60215a(@Nullable KsInterstitialAd.AdInteractionListener adInteractionListener) {
        this.f55922ln = adInteractionListener;
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
    public void onAdClicked() {
        KsInterstitialAd.AdInteractionListener adInteractionListener = this.f55922ln;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClicked();
        }
    }

    @Override // com.kwad.components.p890ad.fullscreen.InterfaceC13160h
    public void onAdShow() {
        KsInterstitialAd.AdInteractionListener adInteractionListener = this.f55922ln;
        if (adInteractionListener != null) {
            adInteractionListener.onAdShow();
        }
    }

    @Override // com.kwad.components.p890ad.fullscreen.InterfaceC13160h
    public void onAdClosed() {
        KsInterstitialAd.AdInteractionListener adInteractionListener = this.f55922ln;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClosed();
        }
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
    public void onPageDismiss() {
        KsInterstitialAd.AdInteractionListener adInteractionListener = this.f55922ln;
        if (adInteractionListener != null) {
            adInteractionListener.onPageDismiss();
        }
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
    public void onVideoPlayError(int i, int i2) {
        KsInterstitialAd.AdInteractionListener adInteractionListener = this.f55922ln;
        if (adInteractionListener != null) {
            adInteractionListener.onVideoPlayError(i, i2);
        }
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
    public void onVideoPlayEnd() {
        KsInterstitialAd.AdInteractionListener adInteractionListener = this.f55922ln;
        if (adInteractionListener != null) {
            adInteractionListener.onVideoPlayEnd();
        }
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
    public void onVideoPlayStart() {
        KsInterstitialAd.AdInteractionListener adInteractionListener = this.f55922ln;
        if (adInteractionListener != null) {
            adInteractionListener.onVideoPlayStart();
        }
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
    public void onSkippedVideo() {
        onSkippedAd();
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
    public void onSkippedAd() {
        KsInterstitialAd.AdInteractionListener adInteractionListener = this.f55922ln;
        if (adInteractionListener != null) {
            adInteractionListener.onSkippedAd();
        }
    }
}
