package com.smartdigimkt.p1408t0;

import com.smartdigimkt.p1315e0.C17775s;

/* JADX INFO: renamed from: com.smartdigimkt.t0.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18936b implements Comparable {

    /* JADX INFO: renamed from: a */
    public final C18938d f69956a;

    /* JADX INFO: renamed from: b */
    public final int f69957b;

    /* JADX INFO: renamed from: c */
    public final int f69958c;

    /* JADX INFO: renamed from: d */
    public final int f69959d;

    /* JADX INFO: renamed from: e */
    public final int f69960e;

    /* JADX INFO: renamed from: f */
    public final int f69961f;

    /* JADX INFO: renamed from: g */
    public final int f69962g;

    public C18936b(C17775s c17775s, C18938d c18938d, int i) {
        this.f69956a = c18938d;
        this.f69957b = C18941g.m77873a(i, false) ? 1 : 0;
        this.f69958c = C18941g.m77874a(c17775s, c18938d.f69966c) ? 1 : 0;
        this.f69959d = (c17775s.f65806x & 1) != 0 ? 1 : 0;
        this.f69960e = c17775s.f65801s;
        this.f69961f = c17775s.f65802t;
        this.f69962g = c17775s.f65784b;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C18936b c18936b) {
        int i = this.f69957b;
        int i2 = c18936b.f69957b;
        if (i != i2) {
            return C18941g.m77872a(i, i2);
        }
        int i3 = this.f69958c;
        int i4 = c18936b.f69958c;
        if (i3 != i4) {
            return C18941g.m77872a(i3, i4);
        }
        int i5 = this.f69959d;
        int i6 = c18936b.f69959d;
        if (i5 != i6) {
            return C18941g.m77872a(i5, i6);
        }
        if (this.f69956a.f69977n) {
            return C18941g.m77872a(c18936b.f69962g, this.f69962g);
        }
        int i7 = i != 1 ? -1 : 1;
        int i8 = this.f69960e;
        int i9 = c18936b.f69960e;
        if (i8 != i9) {
            return C18941g.m77872a(i8, i9) * i7;
        }
        int i10 = this.f69961f;
        int i11 = c18936b.f69961f;
        return i10 != i11 ? C18941g.m77872a(i10, i11) * i7 : C18941g.m77872a(this.f69962g, c18936b.f69962g) * i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18936b.class != obj.getClass()) {
            return false;
        }
        C18936b c18936b = (C18936b) obj;
        return this.f69957b == c18936b.f69957b && this.f69958c == c18936b.f69958c && this.f69959d == c18936b.f69959d && this.f69960e == c18936b.f69960e && this.f69961f == c18936b.f69961f && this.f69962g == c18936b.f69962g;
    }

    public final int hashCode() {
        return (((((((((this.f69957b * 31) + this.f69958c) * 31) + this.f69959d) * 31) + this.f69960e) * 31) + this.f69961f) * 31) + this.f69962g;
    }
}
