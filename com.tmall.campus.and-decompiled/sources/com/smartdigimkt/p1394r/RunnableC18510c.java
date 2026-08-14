package com.smartdigimkt.p1394r;

/* JADX INFO: renamed from: com.smartdigimkt.r.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18510c implements Runnable {
    final /* synthetic */ C18512e this$1;

    public RunnableC18510c(C18512e c18512e) {
        this.this$1 = c18512e;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mDevListener.onAdClose();
        }
    }
}
