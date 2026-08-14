package com.p1274qq.p1275e.ads.interstitial2;

import com.p1274qq.p1275e.comm.util.AdError;

/* JADX INFO: loaded from: classes6.dex */
public interface UnifiedInterstitialADListener {
    void onADClicked();

    void onADClosed();

    void onADExposure();

    void onADLeftApplication();

    void onADOpened();

    void onADReceive();

    void onNoAD(AdError adError);

    void onRenderFail();

    void onRenderSuccess();

    void onVideoCached();
}
