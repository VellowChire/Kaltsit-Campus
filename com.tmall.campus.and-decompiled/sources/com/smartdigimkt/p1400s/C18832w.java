package com.smartdigimkt.p1400s;

import com.smartdigimkt.p1292a5.AbstractC17508r;
import com.smartdigimkt.p1292a5.InterfaceC17505o;
import com.smartdigimkt.p1371n1.AbstractC18305d;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferRewardedVideoAd;

/* JADX INFO: renamed from: com.smartdigimkt.s.w */
/* JADX INFO: loaded from: classes6.dex */
public final class C18832w implements InterfaceC17505o {
    final /* synthetic */ SDMMyOfferRewardedVideoAd this$0;

    public C18832w(SDMMyOfferRewardedVideoAd sDMMyOfferRewardedVideoAd) {
        this.this$0 = sDMMyOfferRewardedVideoAd;
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17505o
    public void onAdLoadFail(AdError adError) {
        synchronized (((AbstractC17508r) this.this$0).mLock) {
            this.this$0.isLoading = false;
        }
        C19202e.m78157a().m78162a(new RunnableC18831v(this, adError));
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17505o
    public void onAdLoaded(AbstractC18305d abstractC18305d) {
        synchronized (((AbstractC17508r) this.this$0).mLock) {
            this.this$0.isLoading = false;
            ((AbstractC17508r) this.this$0).mCacheAd = abstractC18305d;
        }
        C19202e.m78157a().m78162a(new RunnableC18830u(this));
    }
}
