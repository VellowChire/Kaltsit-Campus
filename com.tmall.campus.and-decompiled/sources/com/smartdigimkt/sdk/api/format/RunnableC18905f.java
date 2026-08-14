package com.smartdigimkt.sdk.api.format;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.f */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18905f implements Runnable {
    final /* synthetic */ C18908i this$2;
    final /* synthetic */ boolean val$isTimeout;

    public RunnableC18905f(C18908i c18908i, boolean z) {
        this.this$2 = c18908i;
        this.val$isTimeout = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$2.this$1.this$0.mDevListener != null) {
            this.this$2.this$1.this$0.mDevListener.onAdLoaded(this.val$isTimeout);
        }
    }
}
