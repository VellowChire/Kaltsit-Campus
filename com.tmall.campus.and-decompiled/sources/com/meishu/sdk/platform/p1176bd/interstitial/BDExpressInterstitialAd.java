package com.meishu.sdk.platform.p1176bd.interstitial;

import android.app.Activity;
import android.content.Context;
import com.baidu.mobads.sdk.api.ExpressInterstitialAd;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd;

/* JADX INFO: loaded from: classes5.dex */
public class BDExpressInterstitialAd extends InterstitialAd {
    private Context activity;
    private BDInterstitialAdLoader adWrapper;
    private ExpressInterstitialAd interstitialAd;

    public BDExpressInterstitialAd(ExpressInterstitialAd expressInterstitialAd, Context context, BDInterstitialAdLoader bDInterstitialAdLoader) {
        super(bDInterstitialAdLoader, "BAIDU");
        this.interstitialAd = expressInterstitialAd;
        this.activity = context;
        this.adWrapper = bDInterstitialAdLoader;
    }

    @Override // com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd
    public void showAd() {
        try {
            this.interstitialAd.show((Activity) this.activity);
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.showAd();
    }

    @Override // com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd
    public void showAd(Activity activity) {
        try {
            ExpressInterstitialAd expressInterstitialAd = this.interstitialAd;
            if (expressInterstitialAd != null) {
                expressInterstitialAd.show(activity);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.showAd(activity);
    }
}
