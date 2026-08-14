package com.smartdigimkt.sdk.api.format;

import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.g */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18906g implements Runnable {
    final /* synthetic */ C18908i this$2;
    final /* synthetic */ AdError val$adError;

    public RunnableC18906g(C18908i c18908i, AdError adError) {
        this.this$2 = c18908i;
        this.val$adError = adError;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$2.this$1.this$0.mDevListener != null) {
            this.this$2.this$1.this$0.mDevListener.onAdLoadFail(this.val$adError);
        }
    }
}
