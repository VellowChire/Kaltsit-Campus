package com.smartdigimkt.sdk.api.format.myoffer;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.myoffer.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18911a implements Runnable {
    final /* synthetic */ C18913c this$1;

    public RunnableC18911a(C18913c c18913c) {
        this.this$1 = c18913c;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mDevListener.onAdLoaded();
        }
        this.this$1.this$0.controlShow();
    }
}
