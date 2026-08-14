package com.smartdigimkt.p1396r1;

/* JADX INFO: renamed from: com.smartdigimkt.r1.i3 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18640i3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18648j3 f68604a;

    public RunnableC18640i3(C18648j3 c18648j3) {
        this.f68604a = c18648j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f68604a.f68613b.clearAnimation();
            this.f68604a.f68613b.setAlpha(0.0f);
            C18648j3 c18648j3 = this.f68604a;
            c18648j3.f68612a.removeView(c18648j3.f68613b);
        } catch (Throwable unused) {
        }
    }
}
