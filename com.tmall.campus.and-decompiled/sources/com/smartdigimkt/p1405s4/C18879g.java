package com.smartdigimkt.p1405s4;

/* JADX INFO: renamed from: com.smartdigimkt.s4.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C18879g extends AbstractC18874d {

    /* JADX INFO: renamed from: b */
    public float f68928b;

    public C18879g(int i, float f) {
        this.f68922a = i;
        this.f68928b = f;
    }

    @Override // com.smartdigimkt.p1405s4.AbstractC18874d
    /* JADX INFO: renamed from: a */
    public final byte mo77659a() {
        return (byte) 3;
    }

    @Override // com.smartdigimkt.p1405s4.AbstractC18874d
    /* JADX INFO: renamed from: a */
    public final boolean mo77660a(AbstractC18874d abstractC18874d) {
        return abstractC18874d.mo77659a() == 3 && ((C18879g) abstractC18874d).f68928b == this.f68928b;
    }
}
