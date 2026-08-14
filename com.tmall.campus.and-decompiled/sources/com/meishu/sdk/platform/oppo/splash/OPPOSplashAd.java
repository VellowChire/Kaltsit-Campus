package com.meishu.sdk.platform.oppo.splash;

import android.view.ViewGroup;
import com.heytap.msp.mobad.api.ad.SplashAd;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.splash.AbstractC15937c;

/* JADX INFO: loaded from: classes5.dex */
class OPPOSplashAd extends AbstractC15937c {
    private SplashAd splashAd;

    public OPPOSplashAd(InterfaceC15986d interfaceC15986d) {
        super(interfaceC15986d, "OPPO");
    }

    public void destroy() {
        SplashAd splashAd = this.splashAd;
        if (splashAd != null) {
            splashAd.destroyAd();
        }
    }

    public void setOPPOSplashAd(SplashAd splashAd) {
        this.splashAd = splashAd;
    }

    @Override // com.meishu.sdk.core.p1175ad.splash.AbstractC15937c, com.meishu.sdk.core.p1175ad.splash.ISplashAd
    public void showAd(ViewGroup viewGroup) {
    }
}
