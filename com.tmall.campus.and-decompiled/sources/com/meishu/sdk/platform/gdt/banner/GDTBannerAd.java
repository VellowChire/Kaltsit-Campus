package com.meishu.sdk.platform.gdt.banner;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.meishu.sdk.core.p1175ad.banner.AbstractC15904a;
import com.meishu.sdk.core.utils.C16110p1;
import com.p1274qq.p1275e.ads.banner2.UnifiedBannerView;

/* JADX INFO: loaded from: classes5.dex */
public class GDTBannerAd extends AbstractC15904a {
    private static final String TAG = "GDTBannerAd";
    private GDTViewWrapper adWrapper;
    private UnifiedBannerView gdtBannerView;

    public GDTBannerAd(GDTViewWrapper gDTViewWrapper, UnifiedBannerView unifiedBannerView) {
        super(gDTViewWrapper, "GDT");
        this.adWrapper = gDTViewWrapper;
        this.gdtBannerView = unifiedBannerView;
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a
    public Object getSdkAd() {
        return this.gdtBannerView;
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.AbstractC15904a, com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void showAd(ViewGroup viewGroup) {
        try {
            View view = this.adView;
            if (view == null) {
                return;
            }
            if (view.getParent() != null && (this.adView.getParent() instanceof ViewGroup)) {
                ((ViewGroup) this.adView.getParent()).removeView(this.adView);
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(this.adView, new ViewGroup.LayoutParams(-1, Math.round(this.adView.getContext().getResources().getDisplayMetrics().widthPixels / 6.4f)));
                C16110p1.m71946a(viewGroup, this.adWrapper.getAdLoader().getPosId(), this.adWrapper.getSdkAdInfo().getMsLoadedTime());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.showAd(viewGroup);
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.AbstractC15904a, com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void showAd(Activity activity, ViewGroup viewGroup) {
        try {
            View view = this.adView;
            if (view == null) {
                return;
            }
            if (view.getParent() != null && (this.adView.getParent() instanceof ViewGroup)) {
                ((ViewGroup) this.adView.getParent()).removeView(this.adView);
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(this.adView, new ViewGroup.LayoutParams(-1, Math.round(this.adView.getContext().getResources().getDisplayMetrics().widthPixels / 6.4f)));
                C16110p1.m71946a(viewGroup, this.adWrapper.getAdLoader().getPosId(), this.adWrapper.getSdkAdInfo().getMsLoadedTime());
            }
            super.showAd(viewGroup);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
