package p007cj.mobile.p013jt.core.interstitial;

import p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.IJuTuiBiddingAdData;

/* JADX INFO: loaded from: classes.dex */
public interface JuTuiInterstitialListener extends InterfaceC2439o {
    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    /* synthetic */ void onAdClicked();

    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    /* synthetic */ void onAdDismissed();

    void onAdLoaded(IJuTuiBiddingAdData iJuTuiBiddingAdData);

    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    /* synthetic */ void onAdPresent();

    void onNoAd(AdError adError);

    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
    /* synthetic */ void onShowError(AdError adError);
}
