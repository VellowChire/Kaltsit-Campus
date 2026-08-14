package com.smartdigimkt.p1315e0;

import android.util.Pair;
import com.smartdigimkt.p1395r0.C18558m;
import com.smartdigimkt.p1401s0.C18836a;
import com.smartdigimkt.p1401s0.C18837b;

/* JADX INFO: renamed from: com.smartdigimkt.e0.x */
/* JADX INFO: loaded from: classes6.dex */
public final class C17780x {

    /* JADX INFO: renamed from: a */
    public final C17766l0 f65832a = new C17766l0();

    /* JADX INFO: renamed from: b */
    public final C17768m0 f65833b = new C17768m0();

    /* JADX INFO: renamed from: c */
    public long f65834c;

    /* JADX INFO: renamed from: d */
    public AbstractC17770n0 f65835d;

    /* JADX INFO: renamed from: e */
    public int f65836e;

    /* JADX INFO: renamed from: f */
    public boolean f65837f;

    /* JADX INFO: renamed from: g */
    public C17778v f65838g;

    /* JADX INFO: renamed from: h */
    public C17778v f65839h;

    /* JADX INFO: renamed from: i */
    public C17778v f65840i;

    /* JADX INFO: renamed from: j */
    public int f65841j;

    /* JADX INFO: renamed from: k */
    public Object f65842k;

    /* JADX INFO: renamed from: l */
    public long f65843l;

    /* JADX INFO: renamed from: a */
    public final C17778v m76755a() {
        C17778v c17778v = this.f65838g;
        if (c17778v != null) {
            if (c17778v == this.f65839h) {
                this.f65839h = c17778v.f65818i;
            }
            c17778v.m76752a();
            int i = this.f65841j - 1;
            this.f65841j = i;
            if (i == 0) {
                this.f65840i = null;
                C17778v c17778v2 = this.f65838g;
                this.f65842k = c17778v2.f65811b;
                this.f65843l = c17778v2.f65817h.f65825a.f68502d;
            }
            this.f65838g = this.f65838g.f65818i;
        } else {
            C17778v c17778v3 = this.f65840i;
            this.f65838g = c17778v3;
            this.f65839h = c17778v3;
        }
        return this.f65838g;
    }

    /* JADX INFO: renamed from: b */
    public final C17778v m76764b() {
        return m76765c() ? this.f65838g : this.f65840i;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m76765c() {
        return this.f65838g != null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m76766d() {
        C17778v c17778v;
        C17778v c17778vM76764b = m76764b();
        if (c17778vM76764b == null) {
            return true;
        }
        while (true) {
            int iM76710a = this.f65835d.m76710a(c17778vM76764b.f65817h.f65825a.f68499a, this.f65832a, this.f65833b, this.f65836e, this.f65837f);
            while (true) {
                c17778v = c17778vM76764b.f65818i;
                if (c17778v == null || c17778vM76764b.f65817h.f65830f) {
                    break;
                }
                c17778vM76764b = c17778v;
            }
            if (iM76710a == -1 || c17778v == null || c17778v.f65817h.f65825a.f68499a != iM76710a) {
                break;
            }
            c17778vM76764b = c17778v;
        }
        boolean zM76761a = m76761a(c17778vM76764b);
        C17779w c17779w = c17778vM76764b.f65817h;
        c17778vM76764b.f65817h = m76758a(c17779w, c17779w.f65825a);
        return (zM76761a && m76765c()) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m76761a(C17778v c17778v) {
        if (c17778v != null) {
            this.f65840i = c17778v;
            boolean z = false;
            while (true) {
                c17778v = c17778v.f65818i;
                if (c17778v != null) {
                    if (c17778v == this.f65839h) {
                        this.f65839h = this.f65838g;
                        z = true;
                    }
                    c17778v.m76752a();
                    this.f65841j--;
                } else {
                    this.f65840i.f65818i = null;
                    return z;
                }
            }
        } else {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76760a(boolean z) {
        C17778v c17778vM76764b = m76764b();
        if (c17778vM76764b != null) {
            this.f65842k = z ? c17778vM76764b.f65811b : null;
            this.f65843l = c17778vM76764b.f65817h.f65825a.f68502d;
            c17778vM76764b.m76752a();
            m76761a(c17778vM76764b);
        } else if (!z) {
            this.f65842k = null;
        }
        this.f65838g = null;
        this.f65840i = null;
        this.f65839h = null;
        this.f65841j = 0;
    }

    /* JADX INFO: renamed from: a */
    public final C18558m m76759a(int i, long j) {
        long j2;
        int i2;
        int iMo76703a;
        Object obj = this.f65835d.mo76704a(i, this.f65832a, true).f65729a;
        int i3 = this.f65832a.f65730b;
        Object obj2 = this.f65842k;
        int i4 = 0;
        if (obj2 != null && (iMo76703a = this.f65835d.mo76703a(obj2)) != -1 && this.f65835d.mo76704a(iMo76703a, this.f65832a, false).f65730b == i3) {
            j2 = this.f65843l;
        } else {
            C17778v c17778vM76764b = m76764b();
            while (true) {
                if (c17778vM76764b != null) {
                    if (c17778vM76764b.f65811b.equals(obj)) {
                        j2 = c17778vM76764b.f65817h.f65825a.f68502d;
                        break;
                    }
                    c17778vM76764b = c17778vM76764b.f65818i;
                } else {
                    C17778v c17778vM76764b2 = m76764b();
                    while (true) {
                        if (c17778vM76764b2 != null) {
                            int iMo76703a2 = this.f65835d.mo76703a(c17778vM76764b2.f65811b);
                            if (iMo76703a2 != -1 && this.f65835d.mo76704a(iMo76703a2, this.f65832a, false).f65730b == i3) {
                                j2 = c17778vM76764b2.f65817h.f65825a.f68502d;
                                break;
                            }
                            c17778vM76764b2 = c17778vM76764b2.f65818i;
                        } else {
                            j2 = this.f65834c;
                            this.f65834c = 1 + j2;
                            break;
                        }
                    }
                }
            }
        }
        this.f65835d.mo76704a(i, this.f65832a, false);
        int iM76708b = this.f65832a.m76708b(j);
        if (iM76708b == -1) {
            return new C18558m(i, -1, -1, j2);
        }
        C18836a c18836a = this.f65832a.f65733e.f68825c[iM76708b];
        while (true) {
            int[] iArr = c18836a.f68821a;
            if (i4 >= iArr.length || (i2 = iArr[i4]) == 0 || i2 == 1) {
                break;
            }
            i4++;
        }
        return new C18558m(i, iM76708b, i4, j2);
    }

    /* JADX INFO: renamed from: a */
    public final C17779w m76757a(C17778v c17778v, long j) {
        int i;
        int i2;
        long j2;
        long jLongValue;
        C18558m c18558m;
        int i3;
        long j3;
        C17779w c17779w = c17778v.f65817h;
        int i4 = 0;
        if (c17779w.f65830f) {
            int iM76710a = this.f65835d.m76710a(c17779w.f65825a.f68499a, this.f65832a, this.f65833b, this.f65836e, this.f65837f);
            if (iM76710a == -1) {
                return null;
            }
            int i5 = this.f65835d.mo76704a(iM76710a, this.f65832a, true).f65730b;
            Object obj = this.f65832a.f65729a;
            long j4 = c17779w.f65825a.f68502d;
            if (this.f65835d.mo76705a(i5, this.f65833b, 0L).f65739c == iM76710a) {
                Pair pairM76711a = this.f65835d.m76711a(this.f65833b, this.f65832a, i5, -9223372036854775807L, Math.max(0L, (c17778v.f65814e + c17779w.f65829e) - j));
                if (pairM76711a == null) {
                    return null;
                }
                iM76710a = ((Integer) pairM76711a.first).intValue();
                jLongValue = ((Long) pairM76711a.second).longValue();
                C17778v c17778v2 = c17778v.f65818i;
                if (c17778v2 != null && c17778v2.f65811b.equals(obj)) {
                    j3 = c17778v.f65818i.f65817h.f65825a.f68502d;
                } else {
                    j3 = this.f65834c;
                    this.f65834c = 1 + j3;
                }
                j2 = j3;
            } else {
                j2 = j4;
                jLongValue = 0;
            }
            int i6 = iM76710a;
            this.f65835d.mo76704a(i6, this.f65832a, false);
            int iM76708b = this.f65832a.m76708b(jLongValue);
            if (iM76708b == -1) {
                c18558m = new C18558m(i6, -1, -1, j2);
            } else {
                C18836a c18836a = this.f65832a.f65733e.f68825c[iM76708b];
                int i7 = 0;
                while (true) {
                    int[] iArr = c18836a.f68821a;
                    if (i7 >= iArr.length || (i3 = iArr[i7]) == 0 || i3 == 1) {
                        break;
                    }
                    i7++;
                }
                c18558m = new C18558m(i6, iM76708b, i7, j2);
            }
            this.f65835d.mo76704a(c18558m.f68499a, this.f65832a, false);
            if (c18558m.m77545a()) {
                this.f65832a.f65733e.f68825c[c18558m.f68500b].getClass();
                return null;
            }
            return m76756a(c18558m.f68499a, jLongValue, c18558m.f68502d);
        }
        C18558m c18558m2 = c17779w.f65825a;
        this.f65835d.mo76704a(c18558m2.f68499a, this.f65832a, false);
        if (c18558m2.m77545a()) {
            this.f65832a.f65733e.f68825c[c18558m2.f68500b].getClass();
            return null;
        }
        long j5 = c17779w.f65827c;
        if (j5 != Long.MIN_VALUE) {
            int iM76708b2 = this.f65832a.m76708b(j5);
            if (iM76708b2 == -1) {
                return m76756a(c18558m2.f68499a, c17779w.f65827c, c18558m2.f68502d);
            }
            C18836a c18836a2 = this.f65832a.f65733e.f68825c[iM76708b2];
            while (true) {
                int[] iArr2 = c18836a2.f68821a;
                if (i4 >= iArr2.length || (i2 = iArr2[i4]) == 0 || i2 == 1) {
                    break;
                }
                i4++;
            }
            this.f65832a.f65733e.f68825c[iM76708b2].getClass();
            return null;
        }
        C18837b c18837b = this.f65832a.f65733e;
        int i8 = c18837b.f68823a;
        if (i8 == 0) {
            return null;
        }
        int i9 = i8 - 1;
        if (c18837b.f68824b[i9] == Long.MIN_VALUE) {
            c18837b.f68825c[i9].getClass();
            C18836a c18836a3 = this.f65832a.f65733e.f68825c[i9];
            while (true) {
                int[] iArr3 = c18836a3.f68821a;
                if (i4 >= iArr3.length || (i = iArr3[i4]) == 0 || i == 1) {
                    break;
                }
                i4++;
            }
            this.f65832a.f65733e.f68825c[i9].getClass();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final C17779w m76758a(C17779w c17779w, C18558m c18558m) {
        long j;
        long j2;
        long j3 = c17779w.f65826b;
        long j4 = c17779w.f65827c;
        boolean zM76762a = m76762a(c18558m, j4);
        boolean zM76763a = m76763a(c18558m, zM76762a);
        this.f65835d.mo76704a(c18558m.f68499a, this.f65832a, false);
        if (c18558m.m77545a()) {
            C17766l0 c17766l0 = this.f65832a;
            c17766l0.f65733e.f68825c[c18558m.f68500b].getClass();
            j2 = -9223372036854775807L;
        } else if (j4 == Long.MIN_VALUE) {
            j2 = this.f65832a.f65731c;
        } else {
            j = j4;
            return new C17779w(c18558m, j3, j4, c17779w.f65828d, j, zM76762a, zM76763a);
        }
        j = j2;
        return new C17779w(c18558m, j3, j4, c17779w.f65828d, j, zM76762a, zM76763a);
    }

    /* JADX INFO: renamed from: a */
    public final C17779w m76756a(int i, long j, long j2) {
        C18558m c18558m = new C18558m(i, -1, -1, j2);
        this.f65835d.mo76704a(i, this.f65832a, false);
        int iM76707a = this.f65832a.m76707a(j);
        long j3 = iM76707a == -1 ? Long.MIN_VALUE : this.f65832a.f65733e.f68824b[iM76707a];
        boolean zM76762a = m76762a(c18558m, j3);
        return new C17779w(c18558m, j, j3, -9223372036854775807L, j3 == Long.MIN_VALUE ? this.f65832a.f65731c : j3, zM76762a, m76763a(c18558m, zM76762a));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m76762a(C18558m c18558m, long j) {
        int i = this.f65835d.mo76704a(c18558m.f68499a, this.f65832a, false).f65733e.f68823a;
        if (i == 0) {
            return true;
        }
        int i2 = i - 1;
        boolean zM77545a = c18558m.m77545a();
        C18837b c18837b = this.f65832a.f65733e;
        if (c18837b.f68824b[i2] != Long.MIN_VALUE) {
            return !zM77545a && j == Long.MIN_VALUE;
        }
        c18837b.f68825c[i2].getClass();
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m76763a(C18558m c18558m, boolean z) {
        return !this.f65835d.m76712a(this.f65835d.mo76704a(c18558m.f68499a, this.f65832a, false).f65730b, this.f65833b).f65738b && this.f65835d.m76710a(c18558m.f68499a, this.f65832a, this.f65833b, this.f65836e, this.f65837f) == -1 && z;
    }
}
