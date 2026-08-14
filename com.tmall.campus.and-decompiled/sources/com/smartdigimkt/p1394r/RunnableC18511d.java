package com.smartdigimkt.p1394r;

/* JADX INFO: renamed from: com.smartdigimkt.r.d */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18511d implements Runnable {
    final /* synthetic */ C18512e this$1;
    final /* synthetic */ boolean val$isSuccess;

    public RunnableC18511d(C18512e c18512e, boolean z) {
        this.this$1 = c18512e;
        this.val$isSuccess = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mDevListener.onDeeplinkCallback(this.val$isSuccess);
        }
    }
}
