package com.smartdigimkt.p1394r;

import com.smartdigimkt.sdk.api.format.SDMSplashAd;

/* JADX INFO: renamed from: com.smartdigimkt.r.a0 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18508a0 implements Runnable {
    final /* synthetic */ SDMSplashAd this$0;

    public RunnableC18508a0(SDMSplashAd sDMSplashAd) {
        this.this$0 = sDMSplashAd;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdLoaded(false);
        }
    }
}
