package com.smartdigimkt.sdk.api.format.myoffer;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.myoffer.h */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18918h implements Runnable {
    final /* synthetic */ C18919i this$2;

    public RunnableC18918h(C18919i c18919i) {
        this.this$2 = c18919i;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$2.this$1.this$0.mDevListener != null) {
            this.this$2.this$1.this$0.mDevListener.onAdLoadTimeout();
        }
    }
}
