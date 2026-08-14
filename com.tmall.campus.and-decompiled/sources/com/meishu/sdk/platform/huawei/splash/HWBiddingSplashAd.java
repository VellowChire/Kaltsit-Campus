package com.meishu.sdk.platform.huawei.splash;

import android.view.ViewGroup;
import com.huawei.hms.ads.splash.SplashAd;
import com.meishu.sdk.core.p1175ad.splash.AbstractC15937c;
import com.meishu.sdk.core.utils.C16110p1;

/* JADX INFO: loaded from: classes5.dex */
public class HWBiddingSplashAd extends AbstractC15937c {
    private final HWSplashAdWrapper adWrapper;
    private boolean showed;
    private final SplashAd splashAd;

    public HWBiddingSplashAd(HWSplashAdWrapper hWSplashAdWrapper, SplashAd splashAd) {
        super(hWSplashAdWrapper, "HW");
        this.adWrapper = hWSplashAdWrapper;
        this.splashAd = splashAd;
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.AbstractC15937c, com.meishu.sdk.core.p1175ad.splash.ISplashAd
    public void showAd(ViewGroup viewGroup) {
        if (this.showed || this.adView == null) {
            return;
        }
        viewGroup.removeAllViews();
        viewGroup.addView(this.adView, -1, -1);
        this.showed = true;
        viewGroup.bringToFront();
        SplashAd splashAd = this.splashAd;
        if (splashAd != null) {
            splashAd.showAd(false);
        }
        super.showAd(viewGroup);
        C16110p1.m71946a(viewGroup, this.adWrapper.getAdLoader().getPosId(), this.adWrapper.getSdkAdInfo().getMsLoadedTime());
    }
}
