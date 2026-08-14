package com.meishu.sdk.platform.p1176bd.splash;

import android.view.ViewGroup;
import com.meishu.sdk.core.p1175ad.splash.AbstractC15937c;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.meishu_ad.splash.SplashSkipView;

/* JADX INFO: loaded from: classes5.dex */
public class BDNativeSplashAd extends AbstractC15937c {
    private BDSplashAdLoader adWrapper;
    private boolean showed;
    private SplashSkipView splashSkipView;

    public BDNativeSplashAd(BDSplashAdLoader bDSplashAdLoader) {
        super(bDSplashAdLoader, "BAIDU");
        this.adWrapper = bDSplashAdLoader;
    }

    public void setSkipView(SplashSkipView splashSkipView) {
        this.splashSkipView = splashSkipView;
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.AbstractC15937c, com.meishu.sdk.core.p1175ad.splash.ISplashAd
    public void showAd(ViewGroup viewGroup) {
        try {
            if (this.showed || this.adView == null) {
                return;
            }
            viewGroup.removeAllViews();
            viewGroup.addView(this.adView, -1, -1);
            this.showed = true;
            SplashSkipView splashSkipView = this.splashSkipView;
            if (splashSkipView != null) {
                splashSkipView.m72130c();
            }
            super.showAd(viewGroup);
            C16110p1.m71946a(viewGroup, this.adWrapper.getAdLoader().getPosId(), this.adWrapper.getSdkAdInfo().getMsLoadedTime());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
