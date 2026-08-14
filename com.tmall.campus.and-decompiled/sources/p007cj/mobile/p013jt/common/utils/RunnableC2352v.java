package p007cj.mobile.p013jt.common.utils;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.v */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2352v implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f3340a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC2320i f3341b;

    public RunnableC2352v(String str, InterfaceC2320i interfaceC2320i) {
        this.f3340a = str;
        this.f3341b = interfaceC2320i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C2358y.f3345a.post(new RunnableC2348t(this, C2356x.m1553a(0, this.f3340a)));
        } catch (Exception unused) {
            C2358y.f3345a.post(new RunnableC2350u(this));
        }
    }
}
