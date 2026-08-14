package com.meishu.sdk.platform.custom.reward;

import com.meishu.sdk.core.p1175ad.AbstractC15902a;
import com.meishu.sdk.core.p1175ad.reward.RewardAdMediaListener;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoAd;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MsCustomRewardAd extends AbstractC15902a implements RewardVideoAd {
    private RewardAdMediaListener rewardAdMediaListener;

    public MsCustomRewardAd(MsCustomRewardAdapter msCustomRewardAdapter) {
        this(msCustomRewardAdapter, "CUSTOM");
    }

    public RewardAdMediaListener getRewardAdMediaListener() {
        return this.rewardAdMediaListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.RewardVideoAd
    public void setMediaListener(RewardAdMediaListener rewardAdMediaListener) {
        this.rewardAdMediaListener = rewardAdMediaListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.RewardVideoAd
    public void showAd() {
    }

    public MsCustomRewardAd(MsCustomRewardAdapter msCustomRewardAdapter, String str) {
        super(msCustomRewardAdapter, str);
    }
}
