package com.meishu.sdk.platform.csj.banner;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.p1175ad.banner.AbstractC15904a;
import com.meishu.sdk.core.p1175ad.banner.InterfaceC15905b;
import com.meishu.sdk.core.utils.C16094k0;
import com.meishu.sdk.core.utils.C16110p1;

/* JADX INFO: loaded from: classes5.dex */
public class CSJBannerAd extends AbstractC15904a {

    /* JADX INFO: renamed from: ad */
    private TTNativeExpressAd f61128ad;
    private CSJBannerAdWrapper adNativeWrapper;
    private InterfaceC15905b bannerAdListener;
    private SdkAdInfo sdkAdInfo;

    public CSJBannerAd(SdkAdInfo sdkAdInfo, InterfaceC15905b interfaceC15905b, CSJBannerAdWrapper cSJBannerAdWrapper, TTNativeExpressAd tTNativeExpressAd) {
        super(cSJBannerAdWrapper, "CSJ");
        this.sdkAdInfo = sdkAdInfo;
        this.bannerAdListener = interfaceC15905b;
        this.adNativeWrapper = cSJBannerAdWrapper;
        this.f61128ad = tTNativeExpressAd;
    }

    public InterfaceC15905b getBannerAdListener() {
        return this.bannerAdListener;
    }

    public SdkAdInfo getSdkAdInfo() {
        return this.sdkAdInfo;
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.AbstractC15904a, com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void showAd(ViewGroup viewGroup) {
        try {
            TTNativeExpressAd tTNativeExpressAd = this.f61128ad;
            if (tTNativeExpressAd != null) {
                if (C16094k0.f60216b) {
                    setAdView(tTNativeExpressAd.getExpressAdView());
                }
                this.f61128ad.setDislikeCallback((Activity) this.adNativeWrapper.getContext(), new CSJBannerDisLikeCallback(this.adNativeWrapper, this.f61128ad, this));
            }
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
            C16110p1.m71946a(viewGroup, this.adNativeWrapper.getAdLoader().getPosId(), this.sdkAdInfo.getMsLoadedTime());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.AbstractC15904a, com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void showAd(Activity activity, ViewGroup viewGroup) {
        try {
            TTNativeExpressAd tTNativeExpressAd = this.f61128ad;
            if (tTNativeExpressAd != null && activity != null) {
                tTNativeExpressAd.setDislikeCallback(activity, new CSJBannerDisLikeCallback(this.adNativeWrapper, tTNativeExpressAd, this));
            }
            TTNativeExpressAd tTNativeExpressAd2 = this.f61128ad;
            if (tTNativeExpressAd2 != null && C16094k0.f60216b) {
                setAdView(tTNativeExpressAd2.getExpressAdView());
            }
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
            C16110p1.m71946a(viewGroup, this.adNativeWrapper.getAdLoader().getPosId(), this.sdkAdInfo.getMsLoadedTime());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
