package com.smartdigimkt.p1400s;

/* JADX INFO: renamed from: com.smartdigimkt.s.b */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18810b implements Runnable {
    final /* synthetic */ C18814e this$1;

    public RunnableC18810b(C18814e c18814e) {
        this.this$1 = c18814e;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mDevListener.onAdShow();
        }
    }
}
