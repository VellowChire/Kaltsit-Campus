package com.smartdigimkt.p1394r;

import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.r.m */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18520m implements Runnable {
    final /* synthetic */ C18521n this$1;
    final /* synthetic */ AdError val$adError;

    public RunnableC18520m(C18521n c18521n, AdError adError) {
        this.this$1 = c18521n;
        this.val$adError = adError;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mDevListener.onAdLoadFail(this.val$adError);
        }
    }
}
