package com.meishu.sdk.platform.oppo.reward;

import android.app.Activity;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.AbstractC15902a;
import com.meishu.sdk.core.p1175ad.reward.RewardAdMediaListener;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoAd;

/* JADX INFO: loaded from: classes5.dex */
class OPPORewardAd extends AbstractC15902a implements RewardVideoAd {
    private RewardAdMediaListener rewardAdMediaListener;
    private com.heytap.msp.mobad.api.ad.RewardVideoAd rewardVideoAd;
    private boolean showed;

    public OPPORewardAd(InterfaceC15986d interfaceC15986d) {
        super(interfaceC15986d, "OPPO");
        this.showed = false;
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.RewardVideoAd
    public void destroy() {
        com.heytap.msp.mobad.api.ad.RewardVideoAd rewardVideoAd = this.rewardVideoAd;
        if (rewardVideoAd != null) {
            rewardVideoAd.destroyAd();
        }
    }

    public RewardAdMediaListener getRewardAdMediaListener() {
        return this.rewardAdMediaListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.RewardVideoAd
    public void setMediaListener(RewardAdMediaListener rewardAdMediaListener) {
        this.rewardAdMediaListener = rewardAdMediaListener;
    }

    public void setRewardAd(com.heytap.msp.mobad.api.ad.RewardVideoAd rewardVideoAd) {
        this.rewardVideoAd = rewardVideoAd;
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.RewardVideoAd
    public void showAd() {
        if (this.showed) {
            return;
        }
        this.showed = true;
        com.heytap.msp.mobad.api.ad.RewardVideoAd rewardVideoAd = this.rewardVideoAd;
        if (rewardVideoAd != null) {
            rewardVideoAd.showAd();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.RewardVideoAd
    public void showAd(Activity activity) {
    }
}
