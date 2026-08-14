package com.smartdigimkt.p1405s4;

/* JADX INFO: renamed from: com.smartdigimkt.s4.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C18876e extends AbstractC18874d {

    /* JADX INFO: renamed from: b */
    public boolean f68924b;

    public C18876e(int i, boolean z) {
        this.f68922a = i;
        this.f68924b = z;
    }

    @Override // com.smartdigimkt.p1405s4.AbstractC18874d
    /* JADX INFO: renamed from: a */
    public final byte mo77659a() {
        return (byte) 1;
    }

    @Override // com.smartdigimkt.p1405s4.AbstractC18874d
    /* JADX INFO: renamed from: a */
    public final boolean mo77660a(AbstractC18874d abstractC18874d) {
        return abstractC18874d.mo77659a() == 1 && ((C18876e) abstractC18874d).f68924b == this.f68924b;
    }
}
