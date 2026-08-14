package com.smartdigimkt.p1394r;

import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.r.r */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18525r implements Runnable {
    final /* synthetic */ C18526s this$1;
    final /* synthetic */ AdError val$adError;

    public RunnableC18525r(C18526s c18526s, AdError adError) {
        this.this$1 = c18526s;
        this.val$adError = adError;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mDevListener.onAdLoadFail(this.val$adError);
        }
    }
}
