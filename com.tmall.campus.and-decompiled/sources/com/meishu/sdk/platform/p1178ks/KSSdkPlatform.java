package com.meishu.sdk.platform.p1178ks;

import com.meishu.sdk.core.AbstractC15952c;
import com.meishu.sdk.core.InterfaceC15960d;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.banner.BannerAdLoader;
import com.meishu.sdk.core.p1175ad.draw.DrawAdLoader;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.FullScreenVideoAdLoader;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAdLoader;
import com.meishu.sdk.core.p1175ad.paster.PasterAdLoader;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerMixAdLoader;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoLoader;
import com.meishu.sdk.core.p1175ad.splash.SplashAdLoader;
import com.meishu.sdk.platform.p1178ks.draw.KSDrawAdWrapper;
import com.meishu.sdk.platform.p1178ks.fullscreenvideo.KSFullScreenAdWrapper;
import com.meishu.sdk.platform.p1178ks.interstitial.KSIntersititialAdWrapper;
import com.meishu.sdk.platform.p1178ks.recycler.KSRecyclerAdWrapper;
import com.meishu.sdk.platform.p1178ks.reward.KSRewardVideoAdWrapper;
import com.meishu.sdk.platform.p1178ks.splash.KSSplashAdWrapper;

/* JADX INFO: loaded from: classes5.dex */
public class KSSdkPlatform extends AbstractC15952c {
    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d bannerLoader(BannerAdLoader bannerAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return null;
    }

    @Override // com.meishu.sdk.core.AbstractC15952c
    public InterfaceC15960d createConfig() {
        return new KSAdConfig();
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d drawLoader(DrawAdLoader drawAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return new KSDrawAdWrapper(drawAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d fullScreenVideoLoader(FullScreenVideoAdLoader fullScreenVideoAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return new KSFullScreenAdWrapper(fullScreenVideoAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d interstitialLoader(InterstitialAdLoader interstitialAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return new KSIntersititialAdWrapper(interstitialAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d pasterLoader(PasterAdLoader pasterAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return null;
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d recyclerLoader(RecyclerMixAdLoader recyclerMixAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return new KSRecyclerAdWrapper(recyclerMixAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d rewardLoader(RewardVideoLoader rewardVideoLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return new KSRewardVideoAdWrapper(rewardVideoLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d splashLoader(SplashAdLoader splashAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return new KSSplashAdWrapper(splashAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.InterfaceC15970e
    public AdType[] support() {
        return new AdType[]{AdType.FEED, AdType.FEED_PRE_RENDER, AdType.FEED_MIX, AdType.SPLASH, AdType.FULL_SCREEN_VIDEO, AdType.INTERSTITIAL, AdType.REWARD, AdType.DRAW};
    }
}
