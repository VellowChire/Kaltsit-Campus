package com.smartdigimkt.p1405s4;

/* JADX INFO: renamed from: com.smartdigimkt.s4.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C18881i extends AbstractC18874d {

    /* JADX INFO: renamed from: b */
    public long f68930b;

    public C18881i(int i, long j) {
        this.f68922a = i;
        this.f68930b = j;
    }

    @Override // com.smartdigimkt.p1405s4.AbstractC18874d
    /* JADX INFO: renamed from: a */
    public final byte mo77659a() {
        return (byte) 4;
    }

    @Override // com.smartdigimkt.p1405s4.AbstractC18874d
    /* JADX INFO: renamed from: a */
    public final boolean mo77660a(AbstractC18874d abstractC18874d) {
        return abstractC18874d.mo77659a() == 4 && ((C18881i) abstractC18874d).f68930b == this.f68930b;
    }
}
