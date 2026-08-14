package com.meishu.sdk.core;

import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.banner.BannerAdLoader;
import com.meishu.sdk.core.p1175ad.draw.DrawAdLoader;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.FullScreenVideoAdLoader;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAdLoader;
import com.meishu.sdk.core.p1175ad.paster.PasterAdLoader;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerMixAdLoader;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoLoader;
import com.meishu.sdk.core.p1175ad.splash.SplashAdLoader;

/* JADX INFO: renamed from: com.meishu.sdk.core.c */
/* JADX INFO: compiled from: BasePlatform.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15952c implements InterfaceC15970e {
    public InterfaceC15960d config;

    @Override // com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d bannerLoader(BannerAdLoader bannerAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return null;
    }

    @Override // com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15960d config() {
        if (this.config == null) {
            this.config = createConfig();
        }
        return this.config;
    }

    public abstract InterfaceC15960d createConfig();

    @Override // com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d drawLoader(DrawAdLoader drawAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return null;
    }

    @Override // com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d fullScreenVideoLoader(FullScreenVideoAdLoader fullScreenVideoAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return null;
    }

    @Override // com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d interstitialLoader(InterstitialAdLoader interstitialAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return null;
    }

    @Override // com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d pasterLoader(PasterAdLoader pasterAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return null;
    }

    @Override // com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d recyclerLoader(RecyclerMixAdLoader recyclerMixAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return null;
    }

    @Override // com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d rewardLoader(RewardVideoLoader rewardVideoLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return null;
    }

    @Override // com.meishu.sdk.core.InterfaceC15970e
    public InterfaceC15986d splashLoader(SplashAdLoader splashAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        return null;
    }
}
