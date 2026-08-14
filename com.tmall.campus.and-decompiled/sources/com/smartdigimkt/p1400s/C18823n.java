package com.smartdigimkt.p1400s;

import com.smartdigimkt.p1292a5.AbstractC17508r;
import com.smartdigimkt.p1292a5.InterfaceC17505o;
import com.smartdigimkt.p1371n1.AbstractC18305d;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferInterstitialAd;

/* JADX INFO: renamed from: com.smartdigimkt.s.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C18823n implements InterfaceC17505o {
    final /* synthetic */ SDMMyOfferInterstitialAd this$0;

    public C18823n(SDMMyOfferInterstitialAd sDMMyOfferInterstitialAd) {
        this.this$0 = sDMMyOfferInterstitialAd;
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17505o
    public void onAdLoadFail(AdError adError) {
        if (adError != null) {
            adError.getErrorInfo();
        }
        synchronized (((AbstractC17508r) this.this$0).mLock) {
            this.this$0.isLoading = false;
        }
        C19202e.m78157a().m78162a(new RunnableC18822m(this, adError));
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17505o
    public void onAdLoaded(AbstractC18305d abstractC18305d) {
        synchronized (((AbstractC17508r) this.this$0).mLock) {
            this.this$0.isLoading = false;
            ((AbstractC17508r) this.this$0).mCacheAd = abstractC18305d;
        }
        C19202e.m78157a().m78162a(new RunnableC18821l(this));
    }
}
