package com.smartdigimkt.p1400s;

import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.s.m */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18822m implements Runnable {
    final /* synthetic */ C18823n this$1;
    final /* synthetic */ AdError val$adError;

    public RunnableC18822m(C18823n c18823n, AdError adError) {
        this.this$1 = c18823n;
        this.val$adError = adError;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mDevListener.onAdLoadFail(this.val$adError);
        }
    }
}
