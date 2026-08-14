package com.smartdigimkt.p1400s;

/* JADX INFO: renamed from: com.smartdigimkt.s.l */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18821l implements Runnable {
    final /* synthetic */ C18823n this$1;

    public RunnableC18821l(C18823n c18823n) {
        this.this$1 = c18823n;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mDevListener.onAdLoaded();
        }
    }
}
