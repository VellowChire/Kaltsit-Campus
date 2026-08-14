package com.meishu.sdk.platform.oppo.banner;

import android.app.Activity;
import android.view.ViewGroup;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.AbstractC15902a;
import com.meishu.sdk.core.p1175ad.banner.IBannerAd;

/* JADX INFO: loaded from: classes5.dex */
public class OPPOBannerAd extends AbstractC15902a implements IBannerAd {
    public OPPOBannerAd(InterfaceC15986d interfaceC15986d) {
        super(interfaceC15986d, "OPPO");
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void setCloseButtonVisible(boolean z) {
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void setWidthAndHeight(int i, int i2) {
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void showAd(ViewGroup viewGroup) {
        viewGroup.addView(this.adView);
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void showAd(Activity activity, ViewGroup viewGroup) {
        viewGroup.addView(this.adView);
    }
}
