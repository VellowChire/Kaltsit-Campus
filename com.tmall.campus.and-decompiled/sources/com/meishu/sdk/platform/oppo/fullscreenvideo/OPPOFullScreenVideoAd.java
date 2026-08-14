package com.meishu.sdk.platform.oppo.fullscreenvideo;

import android.app.Activity;
import com.heytap.msp.mobad.api.ad.InterstitialVideoAd;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.AbstractC15912b;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenMediaListener;

/* JADX INFO: loaded from: classes5.dex */
public class OPPOFullScreenVideoAd extends AbstractC15912b {
    private static final String TAG = "OPPOInterstitialAdLoader";
    private InterstitialVideoAd interstitialVideoAd;
    private IFullScreenMediaListener mFullScreenMediaListener;

    public OPPOFullScreenVideoAd(InterfaceC15986d interfaceC15986d) {
        super(interfaceC15986d, "OPPO");
    }

    public InterstitialVideoAd getInterstitialVideoAd() {
        return this.interstitialVideoAd;
    }

    public IFullScreenMediaListener getMediaListener() {
        return this.mFullScreenMediaListener;
    }

    public void setInterstitialVideoAd(InterstitialVideoAd interstitialVideoAd) {
        this.interstitialVideoAd = interstitialVideoAd;
    }

    @Override // com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenVideoAd
    public void setMediaListener(IFullScreenMediaListener iFullScreenMediaListener) {
        this.mFullScreenMediaListener = iFullScreenMediaListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.fullscreenvideo.AbstractC15912b, com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenVideoAd
    public void showAd() {
        this.interstitialVideoAd.showAd();
    }

    @Override // com.meishu.sdk.core.p1175ad.fullscreenvideo.AbstractC15912b, com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenVideoAd
    public void showAd(Activity activity) {
        this.interstitialVideoAd.showAd();
    }
}
