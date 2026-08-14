package com.meishu.sdk.platform.oppo;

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
import com.meishu.sdk.platform.oppo.banner.OPPOBannerAdLoader;
import com.meishu.sdk.platform.oppo.fullscreenvideo.OPPOFullScreenVideoAdLoader;
import com.meishu.sdk.platform.oppo.interstitial.OPPOInterstitialAdLoader;
import com.meishu.sdk.platform.oppo.recycler.OPPORecyclerAdLoader;
import com.meishu.sdk.platform.oppo.reward.OPPORewardAdLoader;
import com.meishu.sdk.platform.oppo.splash.OPPOSplashAdLoader;

/* JADX INFO: loaded from: classes5.dex */
public class OPPOSdkPlatform extends AbstractC15952c {
    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d bannerLoader(BannerAdLoader bannerAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return new OPPOBannerAdLoader(bannerAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.AbstractC15952c
    public InterfaceC15960d createConfig() {
        return new OPPOAdConfig();
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d fullScreenVideoLoader(FullScreenVideoAdLoader fullScreenVideoAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return new OPPOFullScreenVideoAdLoader(fullScreenVideoAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d interstitialLoader(InterstitialAdLoader interstitialAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return new OPPOInterstitialAdLoader(interstitialAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d pasterLoader(PasterAdLoader pasterAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return null;
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d recyclerLoader(RecyclerMixAdLoader recyclerMixAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return new OPPORecyclerAdLoader(recyclerMixAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d rewardLoader(RewardVideoLoader rewardVideoLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return new OPPORewardAdLoader(rewardVideoLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.AbstractC15952c, com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d splashLoader(SplashAdLoader splashAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return new OPPOSplashAdLoader(splashAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.InterfaceC15970e
    public AdType[] support() {
        return new AdType[0];
    }
}
