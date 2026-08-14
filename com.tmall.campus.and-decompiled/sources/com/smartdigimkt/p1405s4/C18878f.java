package com.smartdigimkt.p1405s4;

/* JADX INFO: renamed from: com.smartdigimkt.s4.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18878f extends AbstractC18874d {

    /* JADX INFO: renamed from: b */
    public double f68927b;

    public C18878f(int i, double d) {
        this.f68922a = i;
        this.f68927b = d;
    }

    @Override // com.smartdigimkt.p1405s4.AbstractC18874d
    /* JADX INFO: renamed from: a */
    public final byte mo77659a() {
        return (byte) 5;
    }

    @Override // com.smartdigimkt.p1405s4.AbstractC18874d
    /* JADX INFO: renamed from: a */
    public final boolean mo77660a(AbstractC18874d abstractC18874d) {
        return abstractC18874d.mo77659a() == 5 && ((C18878f) abstractC18874d).f68927b == this.f68927b;
    }
}
