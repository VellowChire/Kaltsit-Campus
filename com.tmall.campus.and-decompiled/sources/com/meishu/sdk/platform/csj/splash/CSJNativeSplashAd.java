package com.meishu.sdk.platform.csj.splash;

import android.view.ViewGroup;
import com.meishu.sdk.core.p1175ad.splash.AbstractC15937c;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.meishu_ad.splash.SplashSkipView;

/* JADX INFO: loaded from: classes5.dex */
public class CSJNativeSplashAd extends AbstractC15937c {
    private CSJTTAdNativeWrapper adWrapper;
    private boolean showed;
    private SplashSkipView skipView;

    public CSJNativeSplashAd(CSJTTAdNativeWrapper cSJTTAdNativeWrapper) {
        super(cSJTTAdNativeWrapper, "CSJ");
        this.adWrapper = cSJTTAdNativeWrapper;
    }

    public void setSkipView(SplashSkipView splashSkipView) {
        this.skipView = splashSkipView;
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
            SplashSkipView splashSkipView = this.skipView;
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
