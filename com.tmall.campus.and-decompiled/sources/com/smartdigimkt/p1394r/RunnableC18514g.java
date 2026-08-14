package com.smartdigimkt.p1394r;

import com.anythink.core.api.ErrorCode;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.sdk.api.format.SDMBannerView;

/* JADX INFO: renamed from: com.smartdigimkt.r.g */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18514g implements Runnable {
    final /* synthetic */ SDMBannerView this$0;

    public RunnableC18514g(SDMBannerView sDMBannerView) {
        this.this$0 = sDMBannerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdLoadFail(AbstractC17996b.m77003a(ErrorCode.placementIdError, ""));
        }
    }
}
