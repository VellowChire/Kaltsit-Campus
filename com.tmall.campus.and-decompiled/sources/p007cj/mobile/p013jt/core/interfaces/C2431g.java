package p007cj.mobile.p013jt.core.interfaces;

/* JADX INFO: renamed from: cj.mobile.jt.core.interfaces.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2431g implements InterfaceC2425a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC2437m f3568a;

    public C2431g(AbstractC2437m abstractC2437m) {
        this.f3568a = abstractC2437m;
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2425a
    /* JADX INFO: renamed from: a */
    public final void mo1636a() {
        AbstractC2438n abstractC2438n;
        InterfaceC2425a interfaceC2425a = this.f3568a.f3587k;
        if (interfaceC2425a != null) {
            interfaceC2425a.mo1636a();
            this.f3568a.f3588l = true;
        }
        AbstractC2437m abstractC2437m = this.f3568a;
        InterfaceC2426b interfaceC2426b = abstractC2437m.f3579c;
        if (interfaceC2426b == null || (abstractC2438n = abstractC2437m.f3578b) == null || !abstractC2438n.f3599g) {
            return;
        }
        interfaceC2426b.onAdDismissed();
    }
}
