package com.meishu.sdk.platform.huawei.banner;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.ads.banner.BannerView;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.banner.AbstractC15904a;

/* JADX INFO: loaded from: classes5.dex */
public class HWBannerAd extends AbstractC15904a {
    private static final String TAG = "HWBannerAd";
    private BannerView bannerView;

    public HWBannerAd(InterfaceC15986d interfaceC15986d, BannerView bannerView) {
        super(interfaceC15986d, "HW");
        this.bannerView = bannerView;
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.AbstractC15904a, com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void showAd(Activity activity, ViewGroup viewGroup) {
        View view = this.adView;
        if (view == null) {
            return;
        }
        if (view.getParent() != null && (this.adView.getParent() instanceof ViewGroup)) {
            ((ViewGroup) this.adView.getParent()).removeView(this.adView);
        }
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            viewGroup.addView(this.adView);
        }
        super.showAd(activity, viewGroup);
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.AbstractC15904a, com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void showAd(ViewGroup viewGroup) {
        View view = this.adView;
        if (view == null) {
            return;
        }
        if (view.getParent() != null && (this.adView.getParent() instanceof ViewGroup)) {
            ((ViewGroup) this.adView.getParent()).removeView(this.adView);
        }
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            viewGroup.addView(this.adView);
        }
        super.showAd(viewGroup);
    }
}
