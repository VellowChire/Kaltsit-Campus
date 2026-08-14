package com.smartdigimkt.p1400s;

import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferSplashAd;

/* JADX INFO: renamed from: com.smartdigimkt.s.a0 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18809a0 implements Runnable {
    final /* synthetic */ SDMMyOfferSplashAd this$0;

    public RunnableC18809a0(SDMMyOfferSplashAd sDMMyOfferSplashAd) {
        this.this$0 = sDMMyOfferSplashAd;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdLoaded(false);
        }
    }
}
