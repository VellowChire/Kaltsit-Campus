package com.smartdigimkt.p1411t3;

/* JADX INFO: renamed from: com.smartdigimkt.t3.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C18969g implements InterfaceC18963a {

    /* JADX INFO: renamed from: b */
    public static volatile C18969g f70061b;

    /* JADX INFO: renamed from: a */
    public final C18968f f70062a = new C18968f();

    /* JADX INFO: renamed from: a */
    public static C18969g m77886a() {
        if (f70061b == null) {
            synchronized (C18969g.class) {
                try {
                    if (f70061b == null) {
                        f70061b = new C18969g();
                    }
                } finally {
                }
            }
        }
        return f70061b;
    }

    @Override // com.smartdigimkt.p1411t3.InterfaceC18963a
    /* JADX INFO: renamed from: a */
    public final void mo77882a(InterfaceRunnableC18964b interfaceRunnableC18964b, long j) {
        this.f70062a.mo77882a(interfaceRunnableC18964b, j);
    }

    @Override // com.smartdigimkt.p1411t3.InterfaceC18963a
    /* JADX INFO: renamed from: a */
    public final void mo77881a(InterfaceRunnableC18964b interfaceRunnableC18964b) {
        if (interfaceRunnableC18964b != null) {
            this.f70062a.mo77881a(interfaceRunnableC18964b);
        }
    }
}
