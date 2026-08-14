package com.meishu.sdk.platform.custom.interstitial;

import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MsCustomInterstitialAd extends InterstitialAd {
    private MsCustomInterstitialAdapter adWrapper;

    public MsCustomInterstitialAd(MsCustomInterstitialAdapter msCustomInterstitialAdapter) {
        this(msCustomInterstitialAdapter, "CUSTOM");
    }

    @Override // com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd
    public void showAd() {
    }

    public MsCustomInterstitialAd(MsCustomInterstitialAdapter msCustomInterstitialAdapter, String str) {
        super(msCustomInterstitialAdapter, str);
        this.adWrapper = msCustomInterstitialAdapter;
    }
}
