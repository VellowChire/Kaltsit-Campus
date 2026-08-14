package com.smartdigimkt.p1394r;

/* JADX INFO: renamed from: com.smartdigimkt.r.u */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18528u implements Runnable {
    final /* synthetic */ C18530w this$1;

    public RunnableC18528u(C18530w c18530w) {
        this.this$1 = c18530w;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.this$0.mDevListener != null) {
            this.this$1.this$0.mDevListener.onAdLoaded();
        }
    }
}
