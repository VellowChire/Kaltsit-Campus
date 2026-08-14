package com.smartdigimkt.p1400s;

/* JADX INFO: renamed from: com.smartdigimkt.s.d */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18813d implements Runnable {
    final /* synthetic */ C18814e this$1;
    final /* synthetic */ boolean val$isSuccess;

    public RunnableC18813d(C18814e c18814e, boolean z) {
        this.this$1 = c18814e;
        this.val$isSuccess = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mDevListener.onDeeplinkCallback(this.val$isSuccess);
        }
    }
}
