package com.smartdigimkt.sdk.api.format;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.h */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18907h implements Runnable {
    final /* synthetic */ C18908i this$2;

    public RunnableC18907h(C18908i c18908i) {
        this.this$2 = c18908i;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$2.this$1.this$0.mDevListener != null) {
            this.this$2.this$1.this$0.mDevListener.onAdLoadTimeout();
        }
    }
}
