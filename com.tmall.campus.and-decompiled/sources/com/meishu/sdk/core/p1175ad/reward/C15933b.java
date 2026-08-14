package com.meishu.sdk.core.p1175ad.reward;

import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.loader.AdPlatformError;
import com.meishu.sdk.core.utils.AdErrorInfo;
import java.util.Map;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.reward.b */
/* JADX INFO: compiled from: RewardVideoAdListenerAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15933b implements InterfaceC15932a {

    /* JADX INFO: renamed from: a */
    public RewardAdEventListener f59794a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f59795b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f59796c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f59797d;

    public C15933b(RewardVideoLoader rewardVideoLoader, RewardAdEventListener rewardAdEventListener) {
        this.f59794a = rewardAdEventListener;
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdClosed() {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdError() {
        if (this.f59794a == null || this.f59797d || this.f59795b) {
            return;
        }
        this.f59795b = true;
        RewardAdEventListener rewardAdEventListener = this.f59794a;
        String str = AdSdk.adConfig() == null ? "SDK IS NOT INITED ！" : ErrorCodeUtil.AD_LOAD_ERROR_MSG;
        rewardAdEventListener.onAdError(this.f59796c ? new AdErrorInfo(AdErrorInfo.RENDER_ERROR, ErrorCodeUtil.RENDER_AD_RESULT, str) : new AdErrorInfo(AdErrorInfo.LOAD_ERROR, ErrorCodeUtil.AD_LOAD_ERROR.intValue(), str));
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdExposure() {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public /* bridge */ /* synthetic */ void onAdLoaded(RewardVideoAd rewardVideoAd) {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdPlatformError(AdPlatformError adPlatformError) {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdReady(RewardVideoAd rewardVideoAd) {
        RewardVideoAd rewardVideoAd2 = rewardVideoAd;
        this.f59796c = true;
        RewardAdEventListener rewardAdEventListener = this.f59794a;
        if (rewardAdEventListener != null) {
            rewardAdEventListener.onAdReady(rewardVideoAd2);
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdRenderFail(String str, int i) {
        if (this.f59794a == null || this.f59795b || this.f59797d) {
            return;
        }
        this.f59797d = true;
        this.f59794a.onAdError(new AdErrorInfo(AdErrorInfo.RENDER_ERROR, i, str));
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.InterfaceC15932a
    public void onReward(Map<String, Object> map) {
        RewardAdEventListener rewardAdEventListener = this.f59794a;
        if (rewardAdEventListener != null) {
            rewardAdEventListener.onReward(map);
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.InterfaceC15932a
    public void onVideoCached(RewardVideoAd rewardVideoAd) {
        RewardAdEventListener rewardAdEventListener = this.f59794a;
        if (rewardAdEventListener != null) {
            rewardAdEventListener.onVideoCached(rewardVideoAd);
        }
    }
}
