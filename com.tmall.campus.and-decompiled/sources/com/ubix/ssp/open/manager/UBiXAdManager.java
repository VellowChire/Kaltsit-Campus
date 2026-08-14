package com.ubix.ssp.open.manager;

import com.ubix.ssp.open.banner.UBiXBannerManager;
import com.ubix.ssp.open.icon.UBiXIconManager;
import com.ubix.ssp.open.interstitial.UBiXInterstitialManager;
import com.ubix.ssp.open.nativee.UBiXNativeManager;
import com.ubix.ssp.open.nativee.express.UBiXNativeExpressManager;
import com.ubix.ssp.open.splash.UBiXSplashManager;
import com.ubix.ssp.open.video.UBiXRewardVideoManager;

/* JADX INFO: loaded from: classes7.dex */
public class UBiXAdManager {
    public static UBiXBannerManager createBannerAd() {
        return new C23453a();
    }

    public static UBiXIconManager createIconAd() {
        return new C23454b();
    }

    public static UBiXInterstitialManager createInterstitialAd() {
        return new C23455c();
    }

    public static UBiXNativeManager createNativeAd() {
        return new C23457e();
    }

    public static UBiXNativeExpressManager createNativeExpressAd() {
        return new C23456d();
    }

    public static UBiXRewardVideoManager createRewardVideoAd() {
        return new C23458f();
    }

    public static UBiXSplashManager createSpreadAd() {
        return new C23459g();
    }
}
