package com.meishu.sdk.core.p1175ad.reward;

import com.meishu.sdk.core.p1175ad.IAdEventListener;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface RewardAdEventListener extends IAdEventListener<RewardVideoAd> {
    void onReward(Map<String, Object> map);

    void onVideoCached(RewardVideoAd rewardVideoAd);
}
