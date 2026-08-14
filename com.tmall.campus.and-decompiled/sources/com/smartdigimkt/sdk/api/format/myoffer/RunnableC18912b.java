package com.smartdigimkt.sdk.api.format.myoffer;

import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.myoffer.b */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18912b implements Runnable {
    final /* synthetic */ C18913c this$1;
    final /* synthetic */ AdError val$adError;

    public RunnableC18912b(C18913c c18913c, AdError adError) {
        this.this$1 = c18913c;
        this.val$adError = adError;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener == null || !this.this$1.this$0.canRenderBanner) {
            return;
        }
        SDMMyOfferBannerView sDMMyOfferBannerView = this.this$1.this$0;
        if (sDMMyOfferBannerView.mIsRefresh) {
            return;
        }
        sDMMyOfferBannerView.mDevListener.onAdLoadFail(this.val$adError);
    }
}
