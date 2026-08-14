package com.meishu.sdk.platform.mimo.reward;

import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.p1175ad.reward.InterfaceC15932a;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoLoader;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.BasePlatformLoader;
import com.meishu.sdk.platform.mimo.MimoPlatformError;
import com.miui.zeus.mimo.sdk.RewardVideoAd;

/* JADX INFO: loaded from: classes5.dex */
public class MimoRewardAdWrapper extends BasePlatformLoader<RewardVideoLoader, InterfaceC15932a> {
    private static final String TAG = "MimoRewardAdWrapper";

    public MimoRewardAdWrapper(RewardVideoLoader rewardVideoLoader, SdkAdInfo sdkAdInfo) {
        super(rewardVideoLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        C16063a0.m71815a(((RewardVideoLoader) this.adLoader).getContext(), C16088i0.m71902a(getSdkAdInfo().getReq()), new C16087i());
        final RewardVideoAd rewardVideoAd = new RewardVideoAd();
        rewardVideoAd.loadAd(this.sdkAdInfo.getPid(), new RewardVideoAd.RewardVideoLoadListener() { // from class: com.meishu.sdk.platform.mimo.reward.MimoRewardAdWrapper.1
            public void onAdLoadFailed(int i, String str) {
                LogUtil.m71802e(MimoRewardAdWrapper.TAG, "onAdLoadFailed, code: " + i + ", msg: " + str);
                new MimoPlatformError(str, Integer.valueOf(i), MimoRewardAdWrapper.this.getSdkAdInfo()).post(MimoRewardAdWrapper.this.loadListener);
            }

            public void onAdLoadSuccess() {
                LogUtil.m71801d(MimoRewardAdWrapper.TAG, "send onBannerAdLoadSuccess");
                if (MimoRewardAdWrapper.this.loadListener != null) {
                    MimoRewardAd mimoRewardAd = new MimoRewardAd(rewardVideoAd, MimoRewardAdWrapper.this);
                    ((InterfaceC15932a) MimoRewardAdWrapper.this.loadListener).onAdLoaded(mimoRewardAd);
                    ((InterfaceC15932a) MimoRewardAdWrapper.this.loadListener).onAdReady(mimoRewardAd);
                }
            }

            public void onAdRequestSuccess() {
            }
        });
    }
}
