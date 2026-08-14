package p007cj.mobile.p013jt.common.utils;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2303c0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bitmap f3226a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC2315g0 f3227b;

    public RunnableC2303c0(Bitmap bitmap, InterfaceC2315g0 interfaceC2315g0) {
        this.f3226a = bitmap;
        this.f3227b = interfaceC2315g0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap = this.f3226a;
        if (bitmap != null && !bitmap.isRecycled()) {
            InterfaceC2315g0 interfaceC2315g0 = this.f3227b;
            if (interfaceC2315g0 != null) {
                interfaceC2315g0.mo1465a(this.f3226a);
                return;
            }
            return;
        }
        InterfaceC2315g0 interfaceC2315g02 = this.f3227b;
        if (interfaceC2315g02 != null) {
            new RuntimeException("bitmap is null or recycled");
            interfaceC2315g02.mo1464a();
        }
    }
}
