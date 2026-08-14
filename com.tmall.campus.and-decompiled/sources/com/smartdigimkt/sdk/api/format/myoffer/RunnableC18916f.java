package com.smartdigimkt.sdk.api.format.myoffer;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.myoffer.f */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18916f implements Runnable {
    final /* synthetic */ C18919i this$2;
    final /* synthetic */ boolean val$isTimeout;

    public RunnableC18916f(C18919i c18919i, boolean z) {
        this.this$2 = c18919i;
        this.val$isTimeout = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$2.this$1.this$0.mDevListener != null) {
            this.this$2.this$1.this$0.mDevListener.onAdLoaded(this.val$isTimeout);
        }
    }
}
