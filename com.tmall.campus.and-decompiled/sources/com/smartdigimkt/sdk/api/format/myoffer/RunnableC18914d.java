package com.smartdigimkt.sdk.api.format.myoffer;

import com.smartdigimkt.p1371n1.C18302a;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.myoffer.d */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18914d implements Runnable {
    final /* synthetic */ RunnableC18915e this$1;
    final /* synthetic */ C18302a val$adCacheInfo;

    public RunnableC18914d(RunnableC18915e runnableC18915e, C18302a c18302a) {
        this.this$1 = runnableC18915e;
        this.val$adCacheInfo = c18302a;
    }

    @Override // java.lang.Runnable
    public void run() {
        RunnableC18915e runnableC18915e = this.this$1;
        runnableC18915e.this$0.renderBannerView(this.val$adCacheInfo, runnableC18915e.val$currentRefreshStatus);
    }
}
