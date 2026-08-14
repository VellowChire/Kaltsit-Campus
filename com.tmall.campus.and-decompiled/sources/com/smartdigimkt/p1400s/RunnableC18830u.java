package com.smartdigimkt.p1400s;

/* JADX INFO: renamed from: com.smartdigimkt.s.u */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18830u implements Runnable {
    final /* synthetic */ C18832w this$1;

    public RunnableC18830u(C18832w c18832w) {
        this.this$1 = c18832w;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mDevListener.onAdLoaded();
        }
    }
}
