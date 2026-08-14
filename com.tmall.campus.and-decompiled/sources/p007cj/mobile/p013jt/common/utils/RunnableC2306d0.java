package p007cj.mobile.p013jt.common.utils;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2306d0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2315g0 f3236a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ byte[] f3237b;

    public RunnableC2306d0(InterfaceC2315g0 interfaceC2315g0, byte[] bArr) {
        this.f3236a = interfaceC2315g0;
        this.f3237b = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2315g0 interfaceC2315g0 = this.f3236a;
        if (interfaceC2315g0 != null) {
            interfaceC2315g0.mo1466a(this.f3237b);
        }
    }
}
