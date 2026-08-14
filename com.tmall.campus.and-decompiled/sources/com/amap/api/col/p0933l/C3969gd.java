package com.amap.api.col.p0933l;

/* JADX INFO: renamed from: com.amap.api.col.3l.gd */
/* JADX INFO: compiled from: AMapRecallLogUpdateStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3969gd extends AbstractC4043ix {

    /* JADX INFO: renamed from: a */
    public int f7009a;

    /* JADX INFO: renamed from: b */
    public long f7010b;

    /* JADX INFO: renamed from: d */
    public boolean f7011d;

    /* JADX INFO: renamed from: e */
    public boolean f7012e;

    /* JADX INFO: renamed from: f */
    public int f7013f;

    /* JADX INFO: renamed from: h */
    public long f7014h;

    @Override // com.amap.api.col.p0933l.AbstractC4043ix
    /* JADX INFO: renamed from: a */
    public final int mo4678a() {
        return 320000;
    }

    public C3969gd(boolean z, AbstractC4043ix abstractC4043ix, long j, int i) {
        super(abstractC4043ix);
        this.f7012e = false;
        this.f7011d = z;
        this.f7009a = 600000;
        this.f7014h = j;
        this.f7013f = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m4680a(boolean z) {
        this.f7012e = z;
    }

    /* JADX INFO: renamed from: a */
    public final void m4679a(int i) {
        if (i <= 0) {
            return;
        }
        this.f7014h += (long) i;
    }

    /* JADX INFO: renamed from: b */
    public final long m4681b() {
        return this.f7014h;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4043ix
    /* JADX INFO: renamed from: c */
    public final boolean mo4682c() {
        if (this.f7012e && this.f7014h <= this.f7013f) {
            return true;
        }
        if (!this.f7011d || this.f7014h >= this.f7013f) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f7010b < this.f7009a) {
            return false;
        }
        this.f7010b = jCurrentTimeMillis;
        return true;
    }
}
