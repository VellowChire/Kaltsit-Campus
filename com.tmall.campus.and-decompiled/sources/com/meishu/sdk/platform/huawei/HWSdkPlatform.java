package com.meishu.sdk.platform.huawei;

import com.meishu.sdk.core.AbstractC15952c;
import com.meishu.sdk.core.InterfaceC15960d;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.banner.BannerAdLoader;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAdLoader;
import com.meishu.sdk.core.p1175ad.paster.PasterAdLoader;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerMixAdLoader;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoLoader;
import com.meishu.sdk.core.p1175ad.splash.SplashAdLoader;
import com.meishu.sdk.platform.huawei.banner.HWBannerAdWrapper;
import com.meishu.sdk.platform.huawei.interstitial.HWInterstitialAdWrapper;
import com.meishu.sdk.platform.huawei.paster.HWPasterAdWrapper;
import com.meishu.sdk.platform.huawei.recycler.HWRecyclerAdWrapper;
import com.meishu.sdk.platform.huawei.reward.HWRewardVideoAdWrapper;
import com.meishu.sdk.platform.huawei.splash.HWSplashAdWrapper;

/* JADX INFO: loaded from: classes5.dex */
public class HWSdkPlatform extends AbstractC15952c {
    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d bannerLoader(BannerAdLoader bannerAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return new HWBannerAdWrapper(bannerAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.AbstractC15952c
    public InterfaceC15960d createConfig() {
        return new HWAdConfig();
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d interstitialLoader(InterstitialAdLoader interstitialAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return new HWInterstitialAdWrapper(interstitialAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d pasterLoader(PasterAdLoader pasterAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return new HWPasterAdWrapper(pasterAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d recyclerLoader(RecyclerMixAdLoader recyclerMixAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return new HWRecyclerAdWrapper(recyclerMixAdLoader, sdkAdInfo, meishuAdInfo);
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d rewardLoader(RewardVideoLoader rewardVideoLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return new HWRewardVideoAdWrapper(rewardVideoLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d splashLoader(SplashAdLoader splashAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return new HWSplashAdWrapper(splashAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.InterfaceC15970e
    public AdType[] support() {
        return new AdType[]{AdType.FEED, AdType.FEED_MIX, AdType.BANNER, AdType.SPLASH, AdType.INTERSTITIAL, AdType.PASTER, AdType.REWARD};
    }
}
