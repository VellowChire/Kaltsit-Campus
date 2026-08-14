package com.meishu.sdk.platform.p1176bd.reward;

import android.app.Activity;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.p1175ad.AbstractC15902a;
import com.meishu.sdk.core.p1175ad.reward.RewardAdMediaListener;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoAd;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.LogUtil;

/* JADX INFO: loaded from: classes5.dex */
public class BDRewardAd extends AbstractC15902a implements RewardVideoAd {
    private static final String TAG = "BDRewardAd";
    private BDRewardVideoLoader bdRewardVideoLoader;
    public com.baidu.mobads.sdk.api.RewardVideoAd mRewardVideoAd;
    public RewardAdMediaListener rewardAdMediaListener;
    private SdkAdInfo sdkAdInfo;

    public BDRewardAd(com.baidu.mobads.sdk.api.RewardVideoAd rewardVideoAd, BDRewardVideoLoader bDRewardVideoLoader) {
        super(bDRewardVideoLoader, "BAIDU");
        this.mRewardVideoAd = rewardVideoAd;
        this.bdRewardVideoLoader = bDRewardVideoLoader;
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.RewardVideoAd
    public void destroy() {
    }

    public RewardAdMediaListener getMediaListener() {
        return this.rewardAdMediaListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.RewardVideoAd
    public void setMediaListener(RewardAdMediaListener rewardAdMediaListener) {
        this.rewardAdMediaListener = rewardAdMediaListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.RewardVideoAd
    public void showAd() {
        try {
            if (this.mRewardVideoAd.isReady()) {
                this.mRewardVideoAd.show();
                BDRewardVideoLoader bDRewardVideoLoader = this.bdRewardVideoLoader;
                if (bDRewardVideoLoader == null || bDRewardVideoLoader.getSdkAdInfo() == null) {
                    return;
                }
                C16110p1.m71953b(this.bdRewardVideoLoader.getSdkAdInfo().getEventUrl());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.RewardVideoAd
    public void showAd(Activity activity) {
        try {
            LogUtil.m71802e(TAG, "" + this.mRewardVideoAd.isReady());
            if (this.mRewardVideoAd.isReady()) {
                this.mRewardVideoAd.show();
                BDRewardVideoLoader bDRewardVideoLoader = this.bdRewardVideoLoader;
                if (bDRewardVideoLoader == null || bDRewardVideoLoader.getSdkAdInfo() == null) {
                    return;
                }
                C16110p1.m71953b(this.bdRewardVideoLoader.getSdkAdInfo().getEventUrl());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
