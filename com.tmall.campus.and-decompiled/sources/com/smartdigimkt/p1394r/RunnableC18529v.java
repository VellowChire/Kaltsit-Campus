package com.smartdigimkt.p1394r;

import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.r.v */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18529v implements Runnable {
    final /* synthetic */ C18530w this$1;
    final /* synthetic */ AdError val$adError;

    public RunnableC18529v(C18530w c18530w, AdError adError) {
        this.this$1 = c18530w;
        this.val$adError = adError;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mDevListener.onAdLoadFail(this.val$adError);
        }
    }
}
