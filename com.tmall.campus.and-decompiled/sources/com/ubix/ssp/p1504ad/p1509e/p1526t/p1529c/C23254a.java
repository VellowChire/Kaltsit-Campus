package com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.c.a */
/* JADX INFO: loaded from: classes7.dex */
public final class C23254a {

    /* JADX INFO: renamed from: a */
    private final byte[] f72567a;

    /* JADX INFO: renamed from: b */
    private int f72568b;

    /* JADX INFO: renamed from: c */
    private int f72569c;

    /* JADX INFO: renamed from: d */
    private int f72570d;

    /* JADX INFO: renamed from: e */
    private int f72571e;

    /* JADX INFO: renamed from: f */
    private int f72572f;

    /* JADX INFO: renamed from: h */
    private int f72574h;

    /* JADX INFO: renamed from: g */
    private int f72573g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: i */
    private int f72575i = 64;

    /* JADX INFO: renamed from: j */
    private int f72576j = TTAdConstant.KEY_CLICK_AREA;

    private C23254a(byte[] bArr, int i, int i2) {
        this.f72567a = bArr;
        this.f72568b = i;
        this.f72569c = i2 + i;
        this.f72571e = i;
    }

    /* JADX INFO: renamed from: a */
    public static long m79651a(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    /* JADX INFO: renamed from: a */
    public static C23254a m79652a(byte[] bArr, int i, int i2) {
        return new C23254a(bArr, i, i2);
    }

    /* JADX INFO: renamed from: b */
    public static int m79653b(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    /* JADX INFO: renamed from: z */
    private void m79654z() {
        int i = this.f72569c + this.f72570d;
        this.f72569c = i;
        int i2 = this.f72573g;
        if (i <= i2) {
            this.f72570d = 0;
            return;
        }
        int i3 = i - i2;
        this.f72570d = i3;
        this.f72569c = i - i3;
    }

    /* JADX INFO: renamed from: A */
    public void m79655A() throws C23257d {
        int iM79687w;
        do {
            iM79687w = m79687w();
            if (iM79687w == 0) {
                return;
            }
        } while (m79671h(iM79687w));
    }

    /* JADX INFO: renamed from: a */
    public int m79656a() {
        int i = this.f72573g;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - this.f72571e;
    }

    /* JADX INFO: renamed from: a */
    public void m79657a(int i) throws C23257d {
        if (this.f72572f != i) {
            throw C23257d.m79790a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m79658a(AbstractC23259f abstractC23259f) throws C23257d {
        int iM79680p = m79680p();
        if (this.f72574h >= this.f72575i) {
            throw C23257d.m79795f();
        }
        int iM79662d = m79662d(iM79680p);
        this.f72574h++;
        abstractC23259f.mergeFrom(this);
        m79657a(0);
        this.f72574h--;
        m79660c(iM79662d);
    }

    /* JADX INFO: renamed from: b */
    public int m79659b() {
        return this.f72571e - this.f72568b;
    }

    /* JADX INFO: renamed from: c */
    public void m79660c(int i) {
        this.f72573g = i;
        m79654z();
    }

    /* JADX INFO: renamed from: c */
    public boolean m79661c() {
        return this.f72571e == this.f72569c;
    }

    /* JADX INFO: renamed from: d */
    public int m79662d(int i) throws C23257d {
        if (i < 0) {
            throw C23257d.m79794e();
        }
        int i2 = i + this.f72571e;
        int i3 = this.f72573g;
        if (i2 > i3) {
            throw C23257d.m79796g();
        }
        this.f72573g = i2;
        m79654z();
        return i3;
    }

    /* JADX INFO: renamed from: d */
    public boolean m79663d() {
        return m79680p() != 0;
    }

    /* JADX INFO: renamed from: e */
    public Object m79664e(int i) {
        switch (i) {
            case 1:
                return Double.valueOf(m79666f());
            case 2:
                return Float.valueOf(m79674j());
            case 3:
                return Long.valueOf(m79676l());
            case 4:
                return Long.valueOf(m79689y());
            case 5:
                return Integer.valueOf(m79675k());
            case 6:
                return Long.valueOf(m79672i());
            case 7:
                return Integer.valueOf(m79670h());
            case 8:
                return Boolean.valueOf(m79663d());
            case 9:
                return m79686v();
            case 10:
            case 11:
            default:
                throw new IllegalArgumentException("Unknown type " + i);
            case 12:
                return m79665e();
            case 13:
                return Integer.valueOf(m79688x());
            case 14:
                return Integer.valueOf(m79668g());
            case 15:
                return Integer.valueOf(m79682r());
            case 16:
                return Long.valueOf(m79683s());
            case 17:
                return Integer.valueOf(m79684t());
            case 18:
                return Long.valueOf(m79685u());
        }
    }

    /* JADX INFO: renamed from: e */
    public byte[] m79665e() throws C23257d {
        int iM79680p = m79680p();
        int i = this.f72569c;
        int i2 = this.f72571e;
        if (iM79680p > i - i2 || iM79680p <= 0) {
            return iM79680p == 0 ? C23261h.f72589h : m79667f(iM79680p);
        }
        byte[] bArr = new byte[iM79680p];
        System.arraycopy(this.f72567a, i2, bArr, 0, iM79680p);
        this.f72571e += iM79680p;
        return bArr;
    }

    /* JADX INFO: renamed from: f */
    public double m79666f() {
        return Double.longBitsToDouble(m79679o());
    }

    /* JADX INFO: renamed from: f */
    public byte[] m79667f(int i) throws C23257d {
        if (i < 0) {
            throw C23257d.m79794e();
        }
        int i2 = this.f72571e;
        int i3 = i2 + i;
        int i4 = this.f72573g;
        if (i3 > i4) {
            m79673i(i4 - i2);
            throw C23257d.m79796g();
        }
        if (i > this.f72569c - i2) {
            throw C23257d.m79796g();
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.f72567a, i2, bArr, 0, i);
        this.f72571e += i;
        return bArr;
    }

    /* JADX INFO: renamed from: g */
    public int m79668g() {
        return m79680p();
    }

    /* JADX INFO: renamed from: g */
    public void m79669g(int i) {
        int i2 = this.f72571e;
        int i3 = this.f72568b;
        if (i > i2 - i3) {
            throw new IllegalArgumentException("Position " + i + " is beyond current " + (this.f72571e - this.f72568b));
        }
        if (i >= 0) {
            this.f72571e = i3 + i;
            return;
        }
        throw new IllegalArgumentException("Bad position " + i);
    }

    /* JADX INFO: renamed from: h */
    public int m79670h() {
        return m79678n();
    }

    /* JADX INFO: renamed from: h */
    public boolean m79671h(int i) throws C23257d {
        int iM79808b = C23261h.m79808b(i);
        if (iM79808b == 0) {
            m79675k();
            return true;
        }
        if (iM79808b == 1) {
            m79679o();
            return true;
        }
        if (iM79808b == 2) {
            m79673i(m79680p());
            return true;
        }
        if (iM79808b == 3) {
            m79655A();
            m79657a(C23261h.m79806a(C23261h.m79805a(i), 4));
            return true;
        }
        if (iM79808b == 4) {
            return false;
        }
        if (iM79808b != 5) {
            throw C23257d.m79792c();
        }
        m79678n();
        return true;
    }

    /* JADX INFO: renamed from: i */
    public long m79672i() {
        return m79679o();
    }

    /* JADX INFO: renamed from: i */
    public void m79673i(int i) throws C23257d {
        if (i < 0) {
            throw C23257d.m79794e();
        }
        int i2 = this.f72571e;
        int i3 = i2 + i;
        int i4 = this.f72573g;
        if (i3 > i4) {
            m79673i(i4 - i2);
            throw C23257d.m79796g();
        }
        if (i > this.f72569c - i2) {
            throw C23257d.m79796g();
        }
        this.f72571e = i3;
    }

    /* JADX INFO: renamed from: j */
    public float m79674j() {
        return Float.intBitsToFloat(m79678n());
    }

    /* JADX INFO: renamed from: k */
    public int m79675k() {
        return m79680p();
    }

    /* JADX INFO: renamed from: l */
    public long m79676l() {
        return m79681q();
    }

    /* JADX INFO: renamed from: m */
    public byte m79677m() throws C23257d {
        int i = this.f72571e;
        if (i == this.f72569c) {
            throw C23257d.m79796g();
        }
        byte[] bArr = this.f72567a;
        this.f72571e = i + 1;
        return bArr[i];
    }

    /* JADX INFO: renamed from: n */
    public int m79678n() throws C23257d {
        return (m79677m() & 255) | ((m79677m() & 255) << 8) | ((m79677m() & 255) << 16) | ((m79677m() & 255) << 24);
    }

    /* JADX INFO: renamed from: o */
    public long m79679o() throws C23257d {
        byte bM79677m = m79677m();
        return ((((long) m79677m()) & 255) << 8) | (((long) bM79677m) & 255) | ((((long) m79677m()) & 255) << 16) | ((((long) m79677m()) & 255) << 24) | ((((long) m79677m()) & 255) << 32) | ((((long) m79677m()) & 255) << 40) | ((((long) m79677m()) & 255) << 48) | ((((long) m79677m()) & 255) << 56);
    }

    /* JADX INFO: renamed from: p */
    public int m79680p() throws C23257d {
        int i;
        byte bM79677m = m79677m();
        if (bM79677m >= 0) {
            return bM79677m;
        }
        int i2 = bM79677m & ByteCompanionObject.MAX_VALUE;
        byte bM79677m2 = m79677m();
        if (bM79677m2 >= 0) {
            i = bM79677m2 << 7;
        } else {
            i2 |= (bM79677m2 & ByteCompanionObject.MAX_VALUE) << 7;
            byte bM79677m3 = m79677m();
            if (bM79677m3 >= 0) {
                i = bM79677m3 << 14;
            } else {
                i2 |= (bM79677m3 & ByteCompanionObject.MAX_VALUE) << 14;
                byte bM79677m4 = m79677m();
                if (bM79677m4 < 0) {
                    int i3 = i2 | ((bM79677m4 & ByteCompanionObject.MAX_VALUE) << 21);
                    byte bM79677m5 = m79677m();
                    int i4 = i3 | (bM79677m5 << 28);
                    if (bM79677m5 >= 0) {
                        return i4;
                    }
                    for (int i5 = 0; i5 < 5; i5++) {
                        if (m79677m() >= 0) {
                            return i4;
                        }
                    }
                    throw C23257d.m79793d();
                }
                i = bM79677m4 << 21;
            }
        }
        return i2 | i;
    }

    /* JADX INFO: renamed from: q */
    public long m79681q() throws C23257d {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bM79677m = m79677m();
            j |= ((long) (bM79677m & ByteCompanionObject.MAX_VALUE)) << i;
            if ((bM79677m & 128) == 0) {
                return j;
            }
        }
        throw C23257d.m79793d();
    }

    /* JADX INFO: renamed from: r */
    public int m79682r() {
        return m79678n();
    }

    /* JADX INFO: renamed from: s */
    public long m79683s() {
        return m79679o();
    }

    /* JADX INFO: renamed from: t */
    public int m79684t() {
        return m79653b(m79680p());
    }

    /* JADX INFO: renamed from: u */
    public long m79685u() {
        return m79651a(m79681q());
    }

    /* JADX INFO: renamed from: v */
    public String m79686v() throws C23257d {
        int iM79680p = m79680p();
        int i = this.f72569c;
        int i2 = this.f72571e;
        if (iM79680p > i - i2 || iM79680p <= 0) {
            return new String(m79667f(iM79680p), C23256c.f72578a);
        }
        String str = new String(this.f72567a, i2, iM79680p, C23256c.f72578a);
        this.f72571e += iM79680p;
        return str;
    }

    /* JADX INFO: renamed from: w */
    public int m79687w() throws C23257d {
        if (m79661c()) {
            this.f72572f = 0;
            return 0;
        }
        int iM79680p = m79680p();
        this.f72572f = iM79680p;
        if (iM79680p != 0) {
            return iM79680p;
        }
        throw C23257d.m79791b();
    }

    /* JADX INFO: renamed from: x */
    public int m79688x() {
        return m79680p();
    }

    /* JADX INFO: renamed from: y */
    public long m79689y() {
        return m79681q();
    }
}
