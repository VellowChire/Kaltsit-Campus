package com.meishu.sdk.platform.p1177jd;

import com.meishu.sdk.core.AbstractC15952c;
import com.meishu.sdk.core.InterfaceC15960d;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.banner.BannerAdLoader;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.FullScreenVideoAdLoader;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAdLoader;
import com.meishu.sdk.core.p1175ad.paster.PasterAdLoader;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerMixAdLoader;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoLoader;
import com.meishu.sdk.core.p1175ad.splash.SplashAdLoader;
import com.meishu.sdk.platform.p1177jd.banner.JDBannerAdWrapper;
import com.meishu.sdk.platform.p1177jd.interstitial.JDInterstitialAdWrapper;
import com.meishu.sdk.platform.p1177jd.recycler.JDFeedAdWrapper;
import com.meishu.sdk.platform.p1177jd.splash.JDSplashAdWrapper;

/* JADX INFO: loaded from: classes5.dex */
public class JDSdkPlatform extends AbstractC15952c {
    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d bannerLoader(BannerAdLoader bannerAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        try {
            Class.forName("com.jd.ad.sdk.banner.JADBanner");
            return new JDBannerAdWrapper(bannerAdLoader, sdkAdInfo, meishuAdInfo);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.meishu.sdk.core.AbstractC15952c
    public InterfaceC15960d createConfig() {
        return new JDAdConfig();
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d fullScreenVideoLoader(FullScreenVideoAdLoader fullScreenVideoAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return null;
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d interstitialLoader(InterstitialAdLoader interstitialAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        try {
            Class.forName("com.jd.ad.sdk.interstitial.JADInterstitial");
            return new JDInterstitialAdWrapper(interstitialAdLoader, sdkAdInfo, meishuAdInfo);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d pasterLoader(PasterAdLoader pasterAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return null;
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d recyclerLoader(RecyclerMixAdLoader recyclerMixAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        try {
            Class.forName("com.jd.ad.sdk.feed.JADFeed");
            return new JDFeedAdWrapper(recyclerMixAdLoader, sdkAdInfo, meishuAdInfo);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d rewardLoader(RewardVideoLoader rewardVideoLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return null;
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d splashLoader(SplashAdLoader splashAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        try {
            Class.forName("com.jd.ad.sdk.splash.JADSplash");
            return new JDSplashAdWrapper(splashAdLoader, sdkAdInfo, meishuAdInfo);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.meishu.sdk.core.InterfaceC15970e
    public AdType[] support() {
        return new AdType[]{AdType.FEED, AdType.FEED_PRE_RENDER, AdType.FEED_MIX, AdType.BANNER, AdType.SPLASH, AdType.INTERSTITIAL};
    }
}
