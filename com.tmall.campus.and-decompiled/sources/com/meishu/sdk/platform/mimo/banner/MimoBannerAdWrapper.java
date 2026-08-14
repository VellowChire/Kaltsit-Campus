package com.meishu.sdk.platform.mimo.banner;

import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.p1175ad.banner.BannerAdLoader;
import com.meishu.sdk.core.p1175ad.banner.InterfaceC15905b;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.BasePlatformLoader;
import com.meishu.sdk.platform.mimo.MimoPlatformError;
import com.miui.zeus.mimo.sdk.BannerAd;

/* JADX INFO: loaded from: classes5.dex */
public class MimoBannerAdWrapper extends BasePlatformLoader<BannerAdLoader, InterfaceC15905b> {
    private static final String TAG = "MimoBannerAdWrapper";
    private BannerAd bannerAd;

    public MimoBannerAdWrapper(BannerAdLoader bannerAdLoader, SdkAdInfo sdkAdInfo) {
        super(bannerAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.platform.BasePlatformLoader, com.meishu.sdk.core.loader.IAdLoader
    public void destroy() {
        BannerAd bannerAd = this.bannerAd;
        if (bannerAd != null) {
            bannerAd.destroy();
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        C16063a0.m71815a(((BannerAdLoader) this.adLoader).getContext(), C16088i0.m71902a(getSdkAdInfo().getReq()), new C16087i());
        BannerAd bannerAd = new BannerAd();
        this.bannerAd = bannerAd;
        bannerAd.loadAd(this.sdkAdInfo.getPid(), new BannerAd.BannerLoadListener() { // from class: com.meishu.sdk.platform.mimo.banner.MimoBannerAdWrapper.1
            public void onAdLoadFailed(int i, String str) {
                LogUtil.m71802e(MimoBannerAdWrapper.TAG, "onAdLoadFailed, code: " + i + ", msg: " + str);
                new MimoPlatformError(str, Integer.valueOf(i), MimoBannerAdWrapper.this.getSdkAdInfo()).post(MimoBannerAdWrapper.this.loadListener);
            }

            public void onBannerAdLoadSuccess() {
                LogUtil.m71801d(MimoBannerAdWrapper.TAG, "send onBannerAdLoadSuccess");
                if (MimoBannerAdWrapper.this.getLoaderListener() != null) {
                    MimoBannerAdWrapper.this.getLoaderListener().onAdLoaded(new MimoBannerAd(MimoBannerAdWrapper.this.bannerAd, MimoBannerAdWrapper.this));
                    MimoBannerAdWrapper.this.getLoaderListener().onAdReady(new MimoBannerAd(MimoBannerAdWrapper.this.bannerAd, MimoBannerAdWrapper.this));
                }
            }
        });
    }
}
