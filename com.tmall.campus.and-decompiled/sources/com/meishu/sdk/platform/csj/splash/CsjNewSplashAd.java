package com.meishu.sdk.platform.csj.splash;

import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.CSJSplashAd;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.splash.AbstractC15937c;
import com.meishu.sdk.core.utils.C16110p1;

/* JADX INFO: loaded from: classes5.dex */
public class CsjNewSplashAd extends AbstractC15937c {
    private InterfaceC15986d adWrapper;
    private boolean showed;

    public CsjNewSplashAd(InterfaceC15986d interfaceC15986d, CSJSplashAd cSJSplashAd) {
        super(interfaceC15986d, "CSJ");
        this.adWrapper = interfaceC15986d;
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
            super.showAd(viewGroup);
            C16110p1.m71946a(viewGroup, this.adWrapper.getAdLoader().getPosId(), this.adWrapper.getSdkAdInfo().getMsLoadedTime());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
