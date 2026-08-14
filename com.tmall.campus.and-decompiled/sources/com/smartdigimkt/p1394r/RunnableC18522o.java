package com.smartdigimkt.p1394r;

import com.anythink.core.api.ErrorCode;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.sdk.api.format.SDMInterstitialAd;

/* JADX INFO: renamed from: com.smartdigimkt.r.o */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18522o implements Runnable {
    final /* synthetic */ SDMInterstitialAd this$0;

    public RunnableC18522o(SDMInterstitialAd sDMInterstitialAd) {
        this.this$0 = sDMInterstitialAd;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdLoadFail(AbstractC17996b.m77003a(ErrorCode.placementIdError, ""));
        }
    }
}
