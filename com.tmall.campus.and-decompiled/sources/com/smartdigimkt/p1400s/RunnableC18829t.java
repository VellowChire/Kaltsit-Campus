package com.smartdigimkt.p1400s;

import com.anythink.core.api.ErrorCode;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferNative;

/* JADX INFO: renamed from: com.smartdigimkt.s.t */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18829t implements Runnable {
    final /* synthetic */ SDMMyOfferNative this$0;

    public RunnableC18829t(SDMMyOfferNative sDMMyOfferNative) {
        this.this$0 = sDMMyOfferNative;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdLoadFail(AbstractC17996b.m77003a(ErrorCode.placementIdError, ""));
        }
    }
}
