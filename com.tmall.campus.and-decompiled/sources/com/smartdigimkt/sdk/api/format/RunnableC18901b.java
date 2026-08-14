package com.smartdigimkt.sdk.api.format;

import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.b */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18901b implements Runnable {
    final /* synthetic */ C18902c this$1;
    final /* synthetic */ AdError val$adError;

    public RunnableC18901b(C18902c c18902c, AdError adError) {
        this.this$1 = c18902c;
        this.val$adError = adError;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener == null || !this.this$1.this$0.canRenderBanner) {
            return;
        }
        SDMBannerView sDMBannerView = this.this$1.this$0;
        if (sDMBannerView.mIsRefresh) {
            return;
        }
        sDMBannerView.mDevListener.onAdLoadFail(this.val$adError);
    }
}
