package com.smartdigimkt.p1400s;

import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.s.r */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18827r implements Runnable {
    final /* synthetic */ C18828s this$1;
    final /* synthetic */ AdError val$adError;

    public RunnableC18827r(C18828s c18828s, AdError adError) {
        this.this$1 = c18828s;
        this.val$adError = adError;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mDevListener.onAdLoadFail(this.val$adError);
        }
    }
}
