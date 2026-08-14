package com.smartdigimkt.p1394r;

import com.smartdigimkt.sdk.api.format.SDMBannerView;

/* JADX INFO: renamed from: com.smartdigimkt.r.h */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18515h implements Runnable {
    final /* synthetic */ SDMBannerView this$0;

    public RunnableC18515h(SDMBannerView sDMBannerView) {
        this.this$0 = sDMBannerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdLoaded();
        }
    }
}
