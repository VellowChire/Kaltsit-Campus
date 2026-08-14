package com.meishu.sdk.core.p1175ad.banner;

import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.loader.AdPlatformError;
import com.meishu.sdk.core.utils.AdErrorInfo;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.banner.c */
/* JADX INFO: compiled from: BannerAdListenerAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15906c implements InterfaceC15905b {

    /* JADX INFO: renamed from: a */
    public BannerAdEventListener f59773a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f59774b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f59775c;

    public C15906c(BannerAdLoader bannerAdLoader, BannerAdEventListener bannerAdEventListener) {
        this.f59773a = bannerAdEventListener;
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdClosed() {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdError() {
        if (this.f59773a == null || this.f59774b || this.f59775c) {
            return;
        }
        this.f59774b = true;
        if (AdSdk.adConfig() == null) {
            this.f59773a.onAdError(new AdErrorInfo(AdErrorInfo.LOAD_ERROR, ErrorCodeUtil.AD_LOAD_ERROR.intValue(), "SDK IS NOT INITED ！"));
        } else {
            this.f59773a.onAdError(new AdErrorInfo(AdErrorInfo.LOAD_ERROR, ErrorCodeUtil.AD_LOAD_ERROR.intValue(), ErrorCodeUtil.AD_LOAD_ERROR_MSG));
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdExposure() {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public /* bridge */ /* synthetic */ void onAdLoaded(IBannerAd iBannerAd) {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdPlatformError(AdPlatformError adPlatformError) {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdReady(IBannerAd iBannerAd) {
        IBannerAd iBannerAd2 = iBannerAd;
        BannerAdEventListener bannerAdEventListener = this.f59773a;
        if (bannerAdEventListener != null) {
            bannerAdEventListener.onAdReady(iBannerAd2);
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdRenderFail(String str, int i) {
        if (this.f59773a == null || this.f59774b || this.f59775c) {
            return;
        }
        this.f59775c = true;
        this.f59773a.onAdError(new AdErrorInfo(AdErrorInfo.RENDER_ERROR, i, str));
    }
}
