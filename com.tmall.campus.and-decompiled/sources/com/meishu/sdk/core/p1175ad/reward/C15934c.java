package com.meishu.sdk.core.p1175ad.reward;

import com.meishu.sdk.core.loader.C15974b;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import java.util.Map;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.reward.c */
/* JADX INFO: compiled from: RewardVideoAdListenerProxy.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15934c extends C15974b<RewardVideoAd, InterfaceC15932a> implements InterfaceC15932a {
    public C15934c(InterfaceC15986d interfaceC15986d, InterfaceC15932a interfaceC15932a) {
        super(interfaceC15986d, interfaceC15932a);
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.InterfaceC15932a
    public void onReward(Map<String, Object> map) {
        K k = this.f59880b;
        if (k != 0) {
            ((InterfaceC15932a) k).onReward(map);
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.InterfaceC15932a
    public void onVideoCached(RewardVideoAd rewardVideoAd) {
        K k = this.f59880b;
        if (k != 0) {
            ((InterfaceC15932a) k).onVideoCached(rewardVideoAd);
        }
    }
}
