package com.meishu.sdk.core.p1175ad.reward;

import com.meishu.sdk.core.loader.IAdLoadListener;
import java.util.Map;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.reward.a */
/* JADX INFO: compiled from: RewardVideoAdListener.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC15932a extends IAdLoadListener<RewardVideoAd> {
    void onReward(Map<String, Object> map);

    void onVideoCached(RewardVideoAd rewardVideoAd);
}
