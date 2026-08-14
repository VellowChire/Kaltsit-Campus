package com.smartdigimkt.p1395r0;

import com.smartdigimkt.p1315e0.C17775s;
import com.smartdigimkt.p1346j0.C18091b;
import com.smartdigimkt.p1346j0.C18102m;
import com.smartdigimkt.p1414u0.C18972a;
import com.smartdigimkt.p1414u0.C18986l;
import com.smartdigimkt.p1414u0.InterfaceC18974b;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import com.smartdigimkt.p1420v0.C19092l;
import java.io.EOFException;

/* JADX INFO: renamed from: com.smartdigimkt.r0.e0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18543e0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18974b f68409a;

    /* JADX INFO: renamed from: b */
    public final int f68410b;

    /* JADX INFO: renamed from: c */
    public final C18537b0 f68411c;

    /* JADX INFO: renamed from: d */
    public final C18535a0 f68412d;

    /* JADX INFO: renamed from: e */
    public final C19092l f68413e;

    /* JADX INFO: renamed from: f */
    public C18539c0 f68414f;

    /* JADX INFO: renamed from: g */
    public C18539c0 f68415g;

    /* JADX INFO: renamed from: h */
    public C18539c0 f68416h;

    /* JADX INFO: renamed from: i */
    public C17775s f68417i;

    /* JADX INFO: renamed from: j */
    public long f68418j;

    /* JADX INFO: renamed from: k */
    public InterfaceC18541d0 f68419k;

    public C18543e0(InterfaceC18974b interfaceC18974b) {
        this.f68409a = interfaceC18974b;
        ((C18986l) interfaceC18974b).getClass();
        this.f68410b = 65536;
        this.f68411c = new C18537b0();
        this.f68412d = new C18535a0();
        this.f68413e = new C19092l(32);
        C18539c0 c18539c0 = new C18539c0(65536, 0L);
        this.f68414f = c18539c0;
        this.f68415g = c18539c0;
        this.f68416h = c18539c0;
    }

    /* JADX INFO: renamed from: a */
    public final void m77524a() {
        long jM77515a;
        C18537b0 c18537b0 = this.f68411c;
        synchronized (c18537b0) {
            int i = c18537b0.f68393i;
            if (i == 0) {
                jM77515a = -1;
            } else {
                jM77515a = c18537b0.m77515a(i);
            }
        }
        m77526a(jM77515a);
    }

    /* JADX INFO: renamed from: b */
    public final long m77530b() {
        long j;
        C18537b0 c18537b0 = this.f68411c;
        synchronized (c18537b0) {
            j = c18537b0.f68398n;
        }
        return j;
    }

    /* JADX INFO: renamed from: c */
    public final C17775s m77531c() {
        C17775s c17775s;
        C18537b0 c18537b0 = this.f68411c;
        synchronized (c18537b0) {
            c17775s = c18537b0.f68400p ? null : c18537b0.f68401q;
        }
        return c17775s;
    }

    /* JADX INFO: renamed from: d */
    public final void m77532d() {
        C18537b0 c18537b0 = this.f68411c;
        int i = 0;
        c18537b0.f68393i = 0;
        c18537b0.f68394j = 0;
        c18537b0.f68395k = 0;
        c18537b0.f68396l = 0;
        c18537b0.f68399o = true;
        c18537b0.f68397m = Long.MIN_VALUE;
        c18537b0.f68398n = Long.MIN_VALUE;
        C18539c0 c18539c0 = this.f68414f;
        if (c18539c0.f68404c) {
            C18539c0 c18539c02 = this.f68416h;
            int i2 = (((int) (c18539c02.f68402a - c18539c0.f68402a)) / this.f68410b) + (c18539c02.f68404c ? 1 : 0);
            C18972a[] c18972aArr = new C18972a[i2];
            while (i < i2) {
                c18972aArr[i] = c18539c0.f68405d;
                c18539c0.f68405d = null;
                C18539c0 c18539c03 = c18539c0.f68406e;
                c18539c0.f68406e = null;
                i++;
                c18539c0 = c18539c03;
            }
            ((C18986l) this.f68409a).m77896a(c18972aArr);
        }
        C18539c0 c18539c04 = new C18539c0(this.f68410b, 0L);
        this.f68414f = c18539c04;
        this.f68415g = c18539c04;
        this.f68416h = c18539c04;
        this.f68418j = 0L;
        ((C18986l) this.f68409a).m77894a();
    }

    /* JADX INFO: renamed from: a */
    public final int m77522a(long j, boolean z) {
        C18537b0 c18537b0 = this.f68411c;
        synchronized (c18537b0) {
            int iM77520c = c18537b0.m77520c(c18537b0.f68396l);
            if (c18537b0.m77518a() && j >= c18537b0.f68390f[iM77520c] && (j <= c18537b0.f68398n || z)) {
                int iM77514a = c18537b0.m77514a(iM77520c, c18537b0.f68393i - c18537b0.f68396l, j, true);
                if (iM77514a == -1) {
                    return -1;
                }
                c18537b0.f68396l += iM77514a;
                return iM77514a;
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77528a(long j, byte[] bArr, int i) {
        while (true) {
            C18539c0 c18539c0 = this.f68415g;
            if (j < c18539c0.f68403b) {
                break;
            } else {
                this.f68415g = c18539c0.f68406e;
            }
        }
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (this.f68415g.f68403b - j));
            C18539c0 c18539c02 = this.f68415g;
            C18972a c18972a = c18539c02.f68405d;
            System.arraycopy(c18972a.f70065a, ((int) (j - c18539c02.f68402a)) + c18972a.f70066b, bArr, i - i2, iMin);
            i2 -= iMin;
            j += (long) iMin;
            C18539c0 c18539c03 = this.f68415g;
            if (j == c18539c03.f68403b) {
                this.f68415g = c18539c03.f68406e;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77526a(long j) {
        C18539c0 c18539c0;
        if (j == -1) {
            return;
        }
        while (true) {
            c18539c0 = this.f68414f;
            if (j < c18539c0.f68403b) {
                break;
            }
            InterfaceC18974b interfaceC18974b = this.f68409a;
            C18972a c18972a = c18539c0.f68405d;
            C18986l c18986l = (C18986l) interfaceC18974b;
            synchronized (c18986l) {
                C18972a[] c18972aArr = c18986l.f70094a;
                c18972aArr[0] = c18972a;
                c18986l.m77896a(c18972aArr);
            }
            C18539c0 c18539c02 = this.f68414f;
            c18539c02.f68405d = null;
            C18539c0 c18539c03 = c18539c02.f68406e;
            c18539c02.f68406e = null;
            this.f68414f = c18539c03;
        }
        if (this.f68415g.f68402a < c18539c0.f68402a) {
            this.f68415g = c18539c0;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77529a(C17775s c17775s) {
        boolean z;
        if (c17775s == null) {
            c17775s = null;
        }
        C18537b0 c18537b0 = this.f68411c;
        synchronized (c18537b0) {
            z = true;
            if (c17775s == null) {
                c18537b0.f68400p = true;
            } else {
                c18537b0.f68400p = false;
                if (!AbstractC19100t.m78043a(c17775s, c18537b0.f68401q)) {
                    c18537b0.f68401q = c17775s;
                }
            }
            z = false;
        }
        InterfaceC18541d0 interfaceC18541d0 = this.f68419k;
        if (interfaceC18541d0 == null || !z) {
            return;
        }
        C18550i c18550i = (C18550i) interfaceC18541d0;
        c18550i.f68465n.post(c18550i.f68463l);
    }

    /* JADX INFO: renamed from: a */
    public final int m77523a(C18091b c18091b, int i) throws InterruptedException, EOFException {
        int iM77521a = m77521a(i);
        C18539c0 c18539c0 = this.f68416h;
        C18972a c18972a = c18539c0.f68405d;
        byte[] bArr = c18972a.f70065a;
        int i2 = ((int) (this.f68418j - c18539c0.f68402a)) + c18972a.f70066b;
        int i3 = c18091b.f67118g;
        int iM77183a = 0;
        if (i3 != 0) {
            int iMin = Math.min(i3, iM77521a);
            System.arraycopy(c18091b.f67116e, 0, bArr, i2, iMin);
            int i4 = c18091b.f67118g - iMin;
            c18091b.f67118g = i4;
            c18091b.f67117f = 0;
            byte[] bArr2 = c18091b.f67116e;
            byte[] bArr3 = i4 < bArr2.length - 524288 ? new byte[65536 + i4] : bArr2;
            System.arraycopy(bArr2, iMin, bArr3, 0, i4);
            c18091b.f67116e = bArr3;
            iM77183a = iMin;
        }
        if (iM77183a == 0) {
            iM77183a = c18091b.m77183a(bArr, i2, iM77521a, 0, true);
        }
        if (iM77183a != -1) {
            c18091b.f67115d += (long) iM77183a;
        }
        if (iM77183a != -1) {
            long j = this.f68418j + ((long) iM77183a);
            this.f68418j = j;
            C18539c0 c18539c02 = this.f68416h;
            if (j == c18539c02.f68403b) {
                this.f68416h = c18539c02.f68406e;
            }
            return iM77183a;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: a */
    public final void m77525a(int i, C19092l c19092l) {
        while (i > 0) {
            int iM77521a = m77521a(i);
            C18539c0 c18539c0 = this.f68416h;
            C18972a c18972a = c18539c0.f68405d;
            c19092l.m78010a(c18972a.f70065a, ((int) (this.f68418j - c18539c0.f68402a)) + c18972a.f70066b, iM77521a);
            i -= iM77521a;
            long j = this.f68418j + ((long) iM77521a);
            this.f68418j = j;
            C18539c0 c18539c02 = this.f68416h;
            if (j == c18539c02.f68403b) {
                this.f68416h = c18539c02.f68406e;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77527a(long j, int i, int i2, int i3, C18102m c18102m) {
        this.f68411c.m77517a(j, i, (this.f68418j - ((long) i2)) - ((long) i3), i2, c18102m);
    }

    /* JADX INFO: renamed from: a */
    public final int m77521a(int i) {
        C18972a c18972a;
        C18539c0 c18539c0 = this.f68416h;
        if (!c18539c0.f68404c) {
            C18986l c18986l = (C18986l) this.f68409a;
            synchronized (c18986l) {
                try {
                    c18986l.f70096c++;
                    int i2 = c18986l.f70097d;
                    if (i2 > 0) {
                        C18972a[] c18972aArr = c18986l.f70098e;
                        int i3 = i2 - 1;
                        c18986l.f70097d = i3;
                        c18972a = c18972aArr[i3];
                        c18972aArr[i3] = null;
                    } else {
                        c18972a = new C18972a(0, new byte[65536]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C18539c0 c18539c02 = new C18539c0(this.f68410b, this.f68416h.f68403b);
            c18539c0.f68405d = c18972a;
            c18539c0.f68406e = c18539c02;
            c18539c0.f68404c = true;
        }
        return Math.min(i, (int) (this.f68416h.f68403b - this.f68418j));
    }
}
