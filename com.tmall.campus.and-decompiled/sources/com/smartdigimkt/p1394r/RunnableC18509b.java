package com.smartdigimkt.p1394r;

/* JADX INFO: renamed from: com.smartdigimkt.r.b */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18509b implements Runnable {
    final /* synthetic */ C18512e this$1;

    public RunnableC18509b(C18512e c18512e) {
        this.this$1 = c18512e;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mDevListener.onAdShow();
        }
    }
}
