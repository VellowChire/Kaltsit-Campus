package com.meishu.sdk.platform.oppo.interstitial;

import android.app.Activity;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd;

/* JADX INFO: loaded from: classes5.dex */
public class OPPOInterstitialAd extends InterstitialAd {
    private com.heytap.msp.mobad.api.ad.InterstitialAd interstitialAd;

    public OPPOInterstitialAd(InterfaceC15986d interfaceC15986d) {
        super(interfaceC15986d, "OPPO");
    }

    public com.heytap.msp.mobad.api.ad.InterstitialAd getInterstitialAd() {
        return this.interstitialAd;
    }

    public void setInterstitialAd(com.heytap.msp.mobad.api.ad.InterstitialAd interstitialAd) {
        this.interstitialAd = interstitialAd;
    }

    @Override // com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd
    public void showAd() {
        this.interstitialAd.showAd();
    }

    @Override // com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd
    public void showAd(Activity activity) {
    }
}
