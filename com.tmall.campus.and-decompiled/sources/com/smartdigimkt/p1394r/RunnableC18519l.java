package com.smartdigimkt.p1394r;

/* JADX INFO: renamed from: com.smartdigimkt.r.l */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18519l implements Runnable {
    final /* synthetic */ C18521n this$1;

    public RunnableC18519l(C18521n c18521n) {
        this.this$1 = c18521n;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mDevListener.onAdLoaded();
        }
    }
}
