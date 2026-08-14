package com.smartdigimkt.p1395r0;

/* JADX INFO: renamed from: com.smartdigimkt.r0.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C18558m {

    /* JADX INFO: renamed from: a */
    public final int f68499a;

    /* JADX INFO: renamed from: b */
    public final int f68500b;

    /* JADX INFO: renamed from: c */
    public final int f68501c;

    /* JADX INFO: renamed from: d */
    public final long f68502d;

    public C18558m(int i) {
        this(i, -1, -1, -1L);
    }

    /* JADX INFO: renamed from: a */
    public final C18558m m77544a(int i) {
        return this.f68499a == i ? this : new C18558m(i, this.f68500b, this.f68501c, this.f68502d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18558m.class != obj.getClass()) {
            return false;
        }
        C18558m c18558m = (C18558m) obj;
        return this.f68499a == c18558m.f68499a && this.f68500b == c18558m.f68500b && this.f68501c == c18558m.f68501c && this.f68502d == c18558m.f68502d;
    }

    public final int hashCode() {
        return ((((((this.f68499a + 527) * 31) + this.f68500b) * 31) + this.f68501c) * 31) + ((int) this.f68502d);
    }

    public C18558m(int i, int i2, int i3, long j) {
        this.f68499a = i;
        this.f68500b = i2;
        this.f68501c = i3;
        this.f68502d = j;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77545a() {
        return this.f68500b != -1;
    }
}
