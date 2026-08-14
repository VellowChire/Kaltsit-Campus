package com.meishu.sdk.platform.p1179ms.reward;

import com.meishu.sdk.core.loader.IAdLoadListener;
import com.meishu.sdk.core.p1175ad.AbstractC15903b;
import com.meishu.sdk.core.p1175ad.reward.InterfaceC15932a;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoLoader;
import com.meishu.sdk.meishu_ad.C16276v;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.platform.p1179ms.AbstractC16477g;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.reward.b */
/* JADX INFO: compiled from: MeishuRewardVideoAdWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16506b extends AbstractC16477g<C16233f, RewardVideoLoader, InterfaceC15932a> {

    /* JADX INFO: renamed from: b */
    public C16276v f61406b;

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.reward.b$a */
    /* JADX INFO: compiled from: MeishuRewardVideoAdWrapper.java */
    public class a extends AbstractC16505a {
        public a(C16506b c16506b, AbstractC16477g abstractC16477g, IAdLoadListener iAdLoadListener, C16233f c16233f) {
            super(abstractC16477g, iAdLoadListener, c16233f);
        }
    }

    public C16506b(RewardVideoLoader rewardVideoLoader, C16233f c16233f) {
        super(rewardVideoLoader, c16233f);
        this.f61406b = new C16276v(rewardVideoLoader.getContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.meishu.sdk.core.loader.IAdLoadListener] */
    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        try {
            if (getLoaderListener() != 0) {
                ((InterfaceC15932a) getLoaderListener()).onAdLoaded(null);
            }
            ?? loaderListener = getLoaderListener();
            T t = this.f61198a;
            this.f61406b.m72165a((C16233f) t, new a(this, this, loaderListener, (C16233f) t), (AbstractC15903b) getAdLoader());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
