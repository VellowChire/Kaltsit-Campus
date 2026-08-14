package com.meishu.sdk.platform.gdt.fullscreenvideo;

import android.app.Activity;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.AbstractC15912b;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenMediaListener;
import com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialAD;

/* JADX INFO: loaded from: classes5.dex */
public class GDTFullScreenVideoAd extends AbstractC15912b {
    private GDTFullScreenVideoAdWrapper adWrapper;
    private IFullScreenMediaListener mFullScreenMediaListener;
    private UnifiedInterstitialAD unifiedInterstitialAD;

    public GDTFullScreenVideoAd(GDTFullScreenVideoAdWrapper gDTFullScreenVideoAdWrapper) {
        super(gDTFullScreenVideoAdWrapper, "GDT");
        this.adWrapper = gDTFullScreenVideoAdWrapper;
    }

    public IFullScreenMediaListener getMediaListener() {
        return this.mFullScreenMediaListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a
    public Object getSdkAd() {
        return this.unifiedInterstitialAD;
    }

    public UnifiedInterstitialAD getUnifiedInterstitialAD() {
        return this.unifiedInterstitialAD;
    }

    @Override // com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenVideoAd
    public void setMediaListener(IFullScreenMediaListener iFullScreenMediaListener) {
        this.mFullScreenMediaListener = iFullScreenMediaListener;
    }

    public void setUnifiedInterstitialAD(UnifiedInterstitialAD unifiedInterstitialAD) {
        this.unifiedInterstitialAD = unifiedInterstitialAD;
    }

    @Override // com.meishu.sdk.core.p1175ad.fullscreenvideo.AbstractC15912b, com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenVideoAd
    public void showAd() {
        GDTFullScreenVideoAdWrapper gDTFullScreenVideoAdWrapper;
        try {
            UnifiedInterstitialAD unifiedInterstitialAD = this.unifiedInterstitialAD;
            if (unifiedInterstitialAD != null && (gDTFullScreenVideoAdWrapper = this.adWrapper) != null) {
                unifiedInterstitialAD.showFullScreenAD((Activity) gDTFullScreenVideoAdWrapper.getContext());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.showAd();
    }

    @Override // com.meishu.sdk.core.p1175ad.fullscreenvideo.AbstractC15912b, com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenVideoAd
    public void showAd(Activity activity) {
        try {
            UnifiedInterstitialAD unifiedInterstitialAD = this.unifiedInterstitialAD;
            if (unifiedInterstitialAD != null) {
                unifiedInterstitialAD.showFullScreenAD(activity);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.showAd(activity);
    }
}
