package com.smartdigimkt.sdk.api.format;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18900a implements Runnable {
    final /* synthetic */ C18902c this$1;

    public RunnableC18900a(C18902c c18902c) {
        this.this$1 = c18902c;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mDevListener.onAdLoaded();
        }
        this.this$1.this$0.controlShow();
    }
}
