package p007cj.mobile.p013jt.common.lifecycle;

/* JADX INFO: renamed from: cj.mobile.jt.common.lifecycle.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2163b implements InterfaceC2162a {

    /* JADX INFO: renamed from: a */
    public final C2167f f3041a;

    public C2163b(C2167f c2167f) {
        this.f3041a = c2167f;
    }

    @Override // p007cj.mobile.p013jt.common.lifecycle.InterfaceC2162a
    /* JADX INFO: renamed from: a */
    public final void mo1325a() {
        for (InterfaceC2162a interfaceC2162a : this.f3041a.f3050d) {
            if (interfaceC2162a != null) {
                interfaceC2162a.mo1325a();
            }
        }
        this.f3041a.f3048b.compareAndSet(false, true);
    }

    @Override // p007cj.mobile.p013jt.common.lifecycle.InterfaceC2162a
    /* JADX INFO: renamed from: b */
    public final void mo1326b() {
        for (InterfaceC2162a interfaceC2162a : this.f3041a.f3050d) {
            if (interfaceC2162a != null) {
                interfaceC2162a.mo1326b();
            }
        }
        this.f3041a.f3048b.compareAndSet(true, false);
    }
}
