package com.smartdigimkt.p1400s;

/* JADX INFO: renamed from: com.smartdigimkt.s.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18808a implements Runnable {
    final /* synthetic */ C18814e this$1;

    public RunnableC18808a(C18814e c18814e) {
        this.this$1 = c18814e;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mDevListener.onAdClick();
        }
    }
}
