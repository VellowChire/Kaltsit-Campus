package com.anythink.core.common.p164n.p165a;

import java.io.IOException;
import java.net.IDN;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.core.common.n.a.e */
/* JADX INFO: loaded from: classes2.dex */
final class C4927e extends C4923a {

    /* JADX INFO: renamed from: i */
    private long f15416i;

    /* JADX INFO: renamed from: j */
    private int f15417j;

    /* JADX INFO: renamed from: k */
    private String f15418k;

    /* JADX INFO: renamed from: l */
    private C4924b f15419l;

    /* JADX INFO: renamed from: m */
    private byte[] f15420m;

    /* JADX INFO: renamed from: n */
    private int f15421n;

    /* JADX INFO: renamed from: o */
    private int f15422o;

    /* JADX INFO: renamed from: p */
    private List<C4934l> f15423p;

    /* JADX INFO: renamed from: q */
    private List<C4934l> f15424q;

    /* JADX INFO: renamed from: r */
    private List<C4934l> f15425r;

    public C4927e(String str, C4924b c4924b, byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            throw new IOException("response data is empty");
        }
        this.f15418k = str;
        this.f15417j = 4;
        this.f15419l = c4924b;
        this.f15420m = bArr;
        this.f15416i = new Date().getTime() / 1000;
        if (this.f15420m.length < 12) {
            throw new IOException("response data too small");
        }
        byte b2 = 0;
        short sM11841c = m11841c(0);
        this.f15400e = sM11841c;
        if (sM11841c != this.f15419l.f15400e) {
            throw new IOException("question id error");
        }
        int iM11839b = m11839b(2);
        if ((m11839b(2) & 128) == 0) {
            throw new IOException("not a response data");
        }
        this.f15401f = (iM11839b >> 3) & 7;
        this.f15421n = (iM11839b >> 2) & 1;
        this.f15402g = iM11839b & 1;
        int iM11839b2 = m11839b(3);
        this.f15403h = (iM11839b2 >> 7) & 1;
        this.f15422o = iM11839b2 & 15;
        int iM11843d = m11843d();
        b bVar = new b("answer", m11841c(6), iM11843d, b2);
        m11838a(bVar);
        this.f15423p = bVar.f15432e;
        int i = iM11843d + bVar.f15431d;
        b bVar2 = new b("authority", m11841c(8), i, b2);
        m11838a(bVar2);
        this.f15424q = bVar2.f15432e;
        String str2 = "additional";
        b bVar3 = new b(str2, m11841c(10), i + bVar2.f15431d, b2);
        m11838a(bVar3);
        this.f15425r = bVar3.f15432e;
    }

    /* JADX INFO: renamed from: b */
    private void m11840b() throws IOException {
        if (this.f15420m.length < 12) {
            throw new IOException("response data too small");
        }
        byte b2 = 0;
        short sM11841c = m11841c(0);
        this.f15400e = sM11841c;
        if (sM11841c != this.f15419l.f15400e) {
            throw new IOException("question id error");
        }
        int iM11839b = m11839b(2);
        if ((m11839b(2) & 128) == 0) {
            throw new IOException("not a response data");
        }
        this.f15401f = (iM11839b >> 3) & 7;
        this.f15421n = (iM11839b >> 2) & 1;
        this.f15402g = iM11839b & 1;
        int iM11839b2 = m11839b(3);
        this.f15403h = (iM11839b2 >> 7) & 1;
        this.f15422o = iM11839b2 & 15;
        int iM11843d = m11843d();
        b bVar = new b("answer", m11841c(6), iM11843d, b2);
        m11838a(bVar);
        this.f15423p = bVar.f15432e;
        int i = iM11843d + bVar.f15431d;
        b bVar2 = new b("authority", m11841c(8), i, b2);
        m11838a(bVar2);
        this.f15424q = bVar2.f15432e;
        String str = "additional";
        b bVar3 = new b(str, m11841c(10), i + bVar2.f15431d, b2);
        m11838a(bVar3);
        this.f15425r = bVar3.f15432e;
    }

    /* JADX INFO: renamed from: c */
    private void m11842c() throws IOException {
        short sM11841c = m11841c(0);
        this.f15400e = sM11841c;
        if (sM11841c != this.f15419l.f15400e) {
            throw new IOException("question id error");
        }
        int iM11839b = m11839b(2);
        if ((m11839b(2) & 128) == 0) {
            throw new IOException("not a response data");
        }
        this.f15401f = (iM11839b >> 3) & 7;
        this.f15421n = (iM11839b >> 2) & 1;
        this.f15402g = iM11839b & 1;
        int iM11839b2 = m11839b(3);
        this.f15403h = (iM11839b2 >> 7) & 1;
        this.f15422o = iM11839b2 & 15;
    }

    /* JADX INFO: renamed from: d */
    private int m11843d() throws IOException {
        int i = 12;
        for (int iM11841c = m11841c(4); iM11841c > 0; iM11841c--) {
            a aVarM11836a = m11836a(i);
            if (aVarM11836a == null) {
                throw new IOException("read Question error");
            }
            i += aVarM11836a.f15426a + 4;
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    private void m11838a(b bVar) throws IOException {
        int i = bVar.f15430c;
        for (int i2 = bVar.f15429b; i2 > 0; i2--) {
            a aVarM11836a = m11836a(i);
            if (aVarM11836a == null) {
                throw new IOException("read " + bVar.f15428a + " error");
            }
            int i3 = i + aVarM11836a.f15426a;
            short sM11841c = m11841c(i3);
            short sM11841c2 = m11841c(i3 + 2);
            int i4 = i3 + 4;
            int i5 = i3 + 7;
            byte[] bArr = this.f15420m;
            if (i5 >= bArr.length) {
                throw new IOException("read response data out of range");
            }
            int i6 = (bArr[i5] & 255) + ((bArr[i4] & 255) << 24) + ((bArr[i3 + 5] & 255) << 16) + ((bArr[i3 + 6] & 255) << 8);
            short sM11841c3 = m11841c(i3 + 8);
            int i7 = i3 + 10;
            String strM11837a = m11837a(sM11841c, i7, sM11841c3);
            if (sM11841c2 == 1 && (sM11841c == 5 || sM11841c == this.f15419l.m11815a())) {
                b.m11856a(bVar, new C4934l(strM11837a, sM11841c, i6, this.f15416i, this.f15417j, this.f15418k));
            }
            i = i7 + sM11841c3;
        }
        bVar.f15431d = i - bVar.f15430c;
    }

    /* JADX INFO: renamed from: a */
    private a m11836a(int i) throws IOException {
        StringBuilder sb = new StringBuilder();
        a aVar = new a((byte) 0);
        int i2 = 128;
        int iM11839b = i;
        do {
            int iM11839b2 = m11839b(iM11839b);
            int i3 = iM11839b2 & 192;
            if (i3 == 192) {
                if (aVar.f15426a <= 0) {
                    aVar.f15426a = (iM11839b + 2) - i;
                }
                iM11839b = m11839b(iM11839b + 1) | ((iM11839b2 & 63) << 8);
            } else {
                if (i3 > 0) {
                    return null;
                }
                iM11839b++;
                if (iM11839b2 > 0) {
                    if (sb.length() > 0) {
                        sb.append(".");
                    }
                    int i4 = iM11839b + iM11839b2;
                    sb.append(IDN.toUnicode(new String(Arrays.copyOfRange(this.f15420m, iM11839b, i4))));
                    iM11839b = i4;
                }
            }
            if (iM11839b2 <= 0) {
                break;
            }
            i2--;
        } while (i2 > 0);
        aVar.f15427b = sb.toString();
        if (aVar.f15426a <= 0) {
            aVar.f15426a = iM11839b - i;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    private String m11837a(int i, int i2, int i3) {
        if (i != 1) {
            if (i != 5) {
                if (i != 16) {
                    if (i == 28 && i3 == 16) {
                        StringBuilder sb = new StringBuilder();
                        int i4 = 0;
                        while (i4 < 16) {
                            sb.append(i4 > 0 ? SymbolExpUtil.SYMBOL_COLON : "");
                            int i5 = i2 + i4;
                            sb.append(m11839b(i5));
                            sb.append(m11839b(i5 + 1));
                            i4 += 2;
                        }
                        return sb.toString();
                    }
                } else if (i3 > 0) {
                    int i6 = i3 + i2;
                    byte[] bArr = this.f15420m;
                    if (i6 < bArr.length) {
                        return IDN.toUnicode(new String(Arrays.copyOfRange(bArr, i2, i6)));
                    }
                }
            } else if (i3 > 1) {
                return m11836a(i2).f15427b;
            }
        } else if (i3 == 4) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m11839b(i2));
            for (int i7 = 1; i7 < 4; i7++) {
                sb2.append(".");
                sb2.append(m11839b(i2 + i7));
            }
            return sb2.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private int m11839b(int i) throws IOException {
        byte[] bArr = this.f15420m;
        if (i >= bArr.length) {
            throw new IOException("read response data out of range");
        }
        return bArr[i] & 255;
    }

    /* JADX INFO: renamed from: c */
    private short m11841c(int i) throws IOException {
        int i2 = i + 1;
        byte[] bArr = this.f15420m;
        if (i2 >= bArr.length) {
            throw new IOException("read response data out of range");
        }
        return (short) (((bArr[i] & 255) << 8) + (bArr[i2] & 255));
    }

    /* JADX INFO: renamed from: d */
    private int m11844d(int i) throws IOException {
        int i2 = i + 3;
        byte[] bArr = this.f15420m;
        if (i2 >= bArr.length) {
            throw new IOException("read response data out of range");
        }
        int i3 = (bArr[i] & 255) << 24;
        int i4 = (bArr[i + 1] & 255) << 16;
        return i3 + i4 + ((bArr[i + 2] & 255) << 8) + (bArr[i2] & 255);
    }

    /* JADX INFO: renamed from: e */
    private int m11845e() {
        return this.f15421n;
    }

    /* JADX INFO: renamed from: f */
    private int m11846f() {
        return this.f15422o;
    }

    /* JADX INFO: renamed from: a */
    public final List<C4934l> m11849a() {
        return this.f15423p;
    }

    /* JADX INFO: renamed from: g */
    private List<C4934l> m11847g() {
        return this.f15425r;
    }

    /* JADX INFO: renamed from: h */
    private List<C4934l> m11848h() {
        return this.f15424q;
    }

    public final String toString() {
        return String.format(Locale.getDefault(), "{messageId:%d, rd:%d, ra:%d, aa:%d, rCode:%d, server:%s, request:%s, answerArray:%s, authorityArray:%s, additionalArray:%s}", Short.valueOf(this.f15400e), Integer.valueOf(this.f15402g), Integer.valueOf(this.f15403h), Integer.valueOf(this.f15421n), Integer.valueOf(this.f15422o), this.f15418k, this.f15419l, this.f15423p, this.f15424q, this.f15425r);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.a.e$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final String f15428a;

        /* JADX INFO: renamed from: b */
        private final int f15429b;

        /* JADX INFO: renamed from: c */
        private final int f15430c;

        /* JADX INFO: renamed from: d */
        private int f15431d;

        /* JADX INFO: renamed from: e */
        private final List<C4934l> f15432e;

        public /* synthetic */ b(String str, int i, int i2, byte b) {
            this(str, i, i2);
        }

        private b(String str, int i, int i2) {
            this.f15428a = str;
            this.f15429b = i;
            this.f15430c = i2;
            this.f15431d = 0;
            this.f15432e = new ArrayList();
        }

        /* JADX INFO: renamed from: a */
        private void m11857a(C4934l c4934l) {
            if (c4934l != null) {
                this.f15432e.add(c4934l);
            }
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m11856a(b bVar, C4934l c4934l) {
            bVar.f15432e.add(c4934l);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.a.e$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private int f15426a;

        /* JADX INFO: renamed from: b */
        private String f15427b;

        private a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }
}
