package com.smartdigimkt.p1315e0;

import com.smartdigimkt.p1395r0.C18555k0;
import com.smartdigimkt.p1395r0.C18558m;
import com.smartdigimkt.p1408t0.C18947m;

/* JADX INFO: renamed from: com.smartdigimkt.e0.z */
/* JADX INFO: loaded from: classes6.dex */
public final class C17782z {

    /* JADX INFO: renamed from: a */
    public final AbstractC17770n0 f65844a;

    /* JADX INFO: renamed from: b */
    public final Object f65845b;

    /* JADX INFO: renamed from: c */
    public final C18558m f65846c;

    /* JADX INFO: renamed from: d */
    public final long f65847d;

    /* JADX INFO: renamed from: e */
    public final long f65848e;

    /* JADX INFO: renamed from: f */
    public final int f65849f;

    /* JADX INFO: renamed from: g */
    public final boolean f65850g;

    /* JADX INFO: renamed from: h */
    public final C18555k0 f65851h;

    /* JADX INFO: renamed from: i */
    public final C18947m f65852i;

    /* JADX INFO: renamed from: j */
    public volatile long f65853j;

    /* JADX INFO: renamed from: k */
    public volatile long f65854k;

    public C17782z(long j, C18947m c18947m) {
        this(AbstractC17770n0.f65748a, null, new C18558m(0), j, -9223372036854775807L, 1, false, C18555k0.f68495d, c18947m);
    }

    /* JADX INFO: renamed from: a */
    public final C17782z m76767a(C18558m c18558m, long j, long j2) {
        return new C17782z(this.f65844a, this.f65845b, c18558m, j, c18558m.m77545a() ? j2 : -9223372036854775807L, this.f65849f, this.f65850g, this.f65851h, this.f65852i);
    }

    public C17782z(AbstractC17770n0 abstractC17770n0, Object obj, C18558m c18558m, long j, long j2, int i, boolean z, C18555k0 c18555k0, C18947m c18947m) {
        this.f65844a = abstractC17770n0;
        this.f65845b = obj;
        this.f65846c = c18558m;
        this.f65847d = j;
        this.f65848e = j2;
        this.f65853j = j;
        this.f65854k = j;
        this.f65849f = i;
        this.f65850g = z;
        this.f65851h = c18555k0;
        this.f65852i = c18947m;
    }
}
