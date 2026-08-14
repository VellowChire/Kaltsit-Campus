package com.smartdigimkt.p1405s4;

/* JADX INFO: renamed from: com.smartdigimkt.s4.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C18880h extends AbstractC18874d {

    /* JADX INFO: renamed from: b */
    public int f68929b;

    public C18880h(int i, int i2) {
        this.f68922a = i;
        this.f68929b = i2;
    }

    @Override // com.smartdigimkt.p1405s4.AbstractC18874d
    /* JADX INFO: renamed from: a */
    public final byte mo77659a() {
        return (byte) 2;
    }

    @Override // com.smartdigimkt.p1405s4.AbstractC18874d
    /* JADX INFO: renamed from: a */
    public final boolean mo77660a(AbstractC18874d abstractC18874d) {
        return abstractC18874d.mo77659a() == 2 && ((C18880h) abstractC18874d).f68929b == this.f68929b;
    }
}
