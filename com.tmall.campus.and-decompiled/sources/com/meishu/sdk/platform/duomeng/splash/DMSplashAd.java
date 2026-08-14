package com.meishu.sdk.platform.duomeng.splash;

import android.view.ViewGroup;
import com.domob.sdk.platform.interfaces.ad.DMTemplateAd;
import com.meishu.sdk.platform.custom.splash.MsCustomSplashAd;

/* JADX INFO: loaded from: classes5.dex */
public class DMSplashAd extends MsCustomSplashAd {

    /* JADX INFO: renamed from: ad */
    private DMTemplateAd f61136ad;

    public DMSplashAd(DMSplashAdapter dMSplashAdapter, DMTemplateAd dMTemplateAd) {
        super(dMSplashAdapter);
        this.f61136ad = dMTemplateAd;
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.AbstractC15937c, com.meishu.sdk.core.p1175ad.splash.ISplashAd
    public void showAd(ViewGroup viewGroup) {
        DMTemplateAd dMTemplateAd = this.f61136ad;
        if (dMTemplateAd != null) {
            dMTemplateAd.showSplashAd(viewGroup);
        }
        super.showAd(viewGroup);
    }
}
