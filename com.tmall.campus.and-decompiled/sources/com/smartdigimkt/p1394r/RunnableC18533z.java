package com.smartdigimkt.p1394r;

import com.anythink.core.api.ErrorCode;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.sdk.api.format.SDMSplashAd;

/* JADX INFO: renamed from: com.smartdigimkt.r.z */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18533z implements Runnable {
    final /* synthetic */ SDMSplashAd this$0;

    public RunnableC18533z(SDMSplashAd sDMSplashAd) {
        this.this$0 = sDMSplashAd;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdLoadFail(AbstractC17996b.m77003a(ErrorCode.placementIdError, ""));
        }
    }
}
