package com.smartdigimkt.p1346j0;

/* JADX INFO: renamed from: com.smartdigimkt.j0.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C18099j implements InterfaceC18100k {

    /* JADX INFO: renamed from: a */
    public final long f67126a;

    /* JADX INFO: renamed from: b */
    public final C18098i f67127b;

    public C18099j(long j, long j2) {
        this.f67126a = j;
        C18101l c18101l = j2 == 0 ? C18101l.f67128c : new C18101l(0L, j2);
        this.f67127b = new C18098i(c18101l, c18101l);
    }

    @Override // com.smartdigimkt.p1346j0.InterfaceC18100k
    /* JADX INFO: renamed from: a */
    public final boolean mo77181a() {
        return false;
    }

    @Override // com.smartdigimkt.p1346j0.InterfaceC18100k
    /* JADX INFO: renamed from: b */
    public final long mo77182b() {
        return this.f67126a;
    }

    @Override // com.smartdigimkt.p1346j0.InterfaceC18100k
    /* JADX INFO: renamed from: a */
    public final C18098i mo77180a(long j) {
        return this.f67127b;
    }
}
