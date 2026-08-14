package com.smartdigimkt.sdk.api.format;

import com.smartdigimkt.p1323f1.C17847a;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.d */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18903d implements Runnable {
    final /* synthetic */ RunnableC18904e this$1;
    final /* synthetic */ C17847a val$adCacheInfo;

    public RunnableC18903d(RunnableC18904e runnableC18904e, C17847a c17847a) {
        this.this$1 = runnableC18904e;
        this.val$adCacheInfo = c17847a;
    }

    @Override // java.lang.Runnable
    public void run() {
        RunnableC18904e runnableC18904e = this.this$1;
        runnableC18904e.this$0.renderBannerView(this.val$adCacheInfo, runnableC18904e.val$currentRefreshStatus);
    }
}
