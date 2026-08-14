package com.smartdigimkt.sdk.api.format.myoffer;

import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.myoffer.g */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18917g implements Runnable {
    final /* synthetic */ C18919i this$2;
    final /* synthetic */ AdError val$adError;

    public RunnableC18917g(C18919i c18919i, AdError adError) {
        this.this$2 = c18919i;
        this.val$adError = adError;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$2.this$1.this$0.mDevListener != null) {
            this.this$2.this$1.this$0.mDevListener.onAdLoadFail(this.val$adError);
        }
    }
}
