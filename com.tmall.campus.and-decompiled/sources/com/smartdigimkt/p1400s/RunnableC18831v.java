package com.smartdigimkt.p1400s;

import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.s.v */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18831v implements Runnable {
    final /* synthetic */ C18832w this$1;
    final /* synthetic */ AdError val$adError;

    public RunnableC18831v(C18832w c18832w, AdError adError) {
        this.this$1 = c18832w;
        this.val$adError = adError;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mDevListener.onAdLoadFail(this.val$adError);
        }
    }
}
