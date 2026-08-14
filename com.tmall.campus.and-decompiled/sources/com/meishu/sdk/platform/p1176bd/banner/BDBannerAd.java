package com.meishu.sdk.platform.p1176bd.banner;

import android.app.Activity;
import android.view.ViewGroup;
import com.meishu.sdk.core.p1175ad.banner.AbstractC15904a;

/* JADX INFO: loaded from: classes5.dex */
public class BDBannerAd extends AbstractC15904a {
    private BDBannerAdLoader bdBannerAdLoader;

    public BDBannerAd(BDBannerAdLoader bDBannerAdLoader) {
        super(bDBannerAdLoader, "BAIDU");
        this.bdBannerAdLoader = bDBannerAdLoader;
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.AbstractC15904a, com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void showAd(Activity activity, ViewGroup viewGroup) {
        super.showAd(activity, viewGroup);
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.AbstractC15904a, com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void showAd(ViewGroup viewGroup) {
        super.showAd(viewGroup);
    }
}
