package com.ubix.ssp.p1504ad.p1509e.p1515o.p1516a;

import android.graphics.Bitmap;
import androidx.fragment.app.FragmentTransaction;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.o.a.c */
/* JADX INFO: loaded from: classes7.dex */
public class C23198c extends Thread {

    /* JADX INFO: renamed from: A */
    private C23199d f72259A;

    /* JADX INFO: renamed from: B */
    private boolean f72260B;

    /* JADX INFO: renamed from: C */
    private byte[] f72261C;

    /* JADX INFO: renamed from: D */
    private int f72262D;

    /* JADX INFO: renamed from: E */
    private int f72263E;

    /* JADX INFO: renamed from: F */
    private int f72264F;

    /* JADX INFO: renamed from: G */
    private int f72265G;

    /* JADX INFO: renamed from: H */
    private boolean f72266H;

    /* JADX INFO: renamed from: I */
    private int f72267I;

    /* JADX INFO: renamed from: J */
    private int f72268J;

    /* JADX INFO: renamed from: K */
    private short[] f72269K;

    /* JADX INFO: renamed from: L */
    private byte[] f72270L;

    /* JADX INFO: renamed from: M */
    private byte[] f72271M;

    /* JADX INFO: renamed from: N */
    private byte[] f72272N;

    /* JADX INFO: renamed from: O */
    private C23199d f72273O;

    /* JADX INFO: renamed from: P */
    private C23199d f72274P;

    /* JADX INFO: renamed from: Q */
    private int f72275Q;

    /* JADX INFO: renamed from: R */
    private InterfaceC23197b f72276R;

    /* JADX INFO: renamed from: S */
    private byte[] f72277S;

    /* JADX INFO: renamed from: a */
    public int f72278a;

    /* JADX INFO: renamed from: b */
    public int f72279b;

    /* JADX INFO: renamed from: c */
    private InputStream f72280c;

    /* JADX INFO: renamed from: d */
    private int f72281d;

    /* JADX INFO: renamed from: e */
    private boolean f72282e;

    /* JADX INFO: renamed from: f */
    private int f72283f;

    /* JADX INFO: renamed from: g */
    private int f72284g;

    /* JADX INFO: renamed from: h */
    private int[] f72285h;

    /* JADX INFO: renamed from: i */
    private int[] f72286i;

    /* JADX INFO: renamed from: j */
    private int[] f72287j;

    /* JADX INFO: renamed from: k */
    private int f72288k;

    /* JADX INFO: renamed from: l */
    private int f72289l;

    /* JADX INFO: renamed from: m */
    private int f72290m;

    /* JADX INFO: renamed from: n */
    private boolean f72291n;

    /* JADX INFO: renamed from: o */
    private boolean f72292o;

    /* JADX INFO: renamed from: p */
    private int f72293p;

    /* JADX INFO: renamed from: q */
    private int f72294q;

    /* JADX INFO: renamed from: r */
    private int f72295r;

    /* JADX INFO: renamed from: s */
    private int f72296s;

    /* JADX INFO: renamed from: t */
    private int f72297t;

    /* JADX INFO: renamed from: u */
    private int f72298u;

    /* JADX INFO: renamed from: v */
    private int f72299v;

    /* JADX INFO: renamed from: w */
    private int f72300w;

    /* JADX INFO: renamed from: x */
    private int f72301x;

    /* JADX INFO: renamed from: y */
    private Bitmap f72302y;

    /* JADX INFO: renamed from: z */
    private Bitmap f72303z;

    public C23198c(InputStream inputStream, InterfaceC23197b interfaceC23197b) {
        this.f72284g = 1;
        this.f72259A = null;
        this.f72260B = false;
        this.f72261C = new byte[256];
        this.f72262D = 0;
        this.f72264F = 0;
        this.f72265G = 0;
        this.f72266H = false;
        this.f72267I = 0;
        this.f72277S = null;
        this.f72280c = inputStream;
        this.f72276R = interfaceC23197b;
    }

    public C23198c(byte[] bArr, InterfaceC23197b interfaceC23197b) {
        this.f72284g = 1;
        this.f72259A = null;
        this.f72260B = false;
        this.f72261C = new byte[256];
        this.f72262D = 0;
        this.f72264F = 0;
        this.f72265G = 0;
        this.f72266H = false;
        this.f72267I = 0;
        this.f72277S = bArr;
        this.f72276R = interfaceC23197b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [short] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX INFO: renamed from: a */
    private void m79350a() {
        int i;
        short s;
        int i2 = this.f72296s * this.f72297t;
        byte[] bArr = this.f72272N;
        if (bArr == null || bArr.length < i2) {
            this.f72272N = new byte[i2];
        }
        if (this.f72269K == null) {
            this.f72269K = new short[4096];
        }
        if (this.f72270L == null) {
            this.f72270L = new byte[4096];
        }
        if (this.f72271M == null) {
            this.f72271M = new byte[FragmentTransaction.TRANSIT_FRAGMENT_OPEN];
        }
        int iM79354h = m79354h();
        int i3 = 1 << iM79354h;
        int i4 = i3 + 1;
        int i5 = i3 + 2;
        int i6 = iM79354h + 1;
        int i7 = (1 << i6) - 1;
        for (int i8 = 0; i8 < i3; i8++) {
            this.f72269K[i8] = 0;
            this.f72270L[i8] = (byte) i8;
        }
        int i9 = i6;
        int i10 = i7;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int iM79355i = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = -1;
        int i19 = i5;
        while (i12 < i2) {
            if (i13 != 0) {
                i = i6;
            } else if (i14 < i9) {
                if (iM79355i == 0) {
                    iM79355i = m79355i();
                    if (iM79355i <= 0) {
                        break;
                    } else {
                        i16 = 0;
                    }
                }
                i15 += (this.f72261C[i16] & 255) << i14;
                i14 += 8;
                i16++;
                iM79355i--;
            } else {
                int i20 = i15 & i10;
                i15 >>= i9;
                i14 -= i9;
                if (i20 > i19 || i20 == i4) {
                    break;
                }
                if (i20 == i3) {
                    i9 = i6;
                    i19 = i5;
                    i10 = i7;
                    i18 = -1;
                } else if (i18 == -1) {
                    this.f72271M[i13] = this.f72270L[i20];
                    i11 = i20;
                    i18 = i11;
                    i13++;
                } else {
                    if (i20 == i19) {
                        this.f72271M[i13] = (byte) i11;
                        s = i18;
                        i13++;
                    } else {
                        s = i20;
                    }
                    while (s > i3) {
                        this.f72271M[i13] = this.f72270L[s];
                        s = this.f72269K[s];
                        i13++;
                        i6 = i6;
                    }
                    i = i6;
                    byte[] bArr2 = this.f72270L;
                    i11 = bArr2[s] & 255;
                    if (i19 >= 4096) {
                        break;
                    }
                    int i21 = i13 + 1;
                    byte b = (byte) i11;
                    this.f72271M[i13] = b;
                    this.f72269K[i19] = (short) i18;
                    bArr2[i19] = b;
                    i19++;
                    if ((i19 & i10) == 0 && i19 < 4096) {
                        i9++;
                        i10 += i19;
                    }
                    i13 = i21;
                    i18 = i20;
                }
            }
            i13--;
            this.f72272N[i17] = this.f72271M[i13];
            i12++;
            i17++;
            i6 = i;
        }
        for (int i22 = i17; i22 < i2; i22++) {
            this.f72272N[i22] = 0;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m79351b() {
        return this.f72281d != 0;
    }

    /* JADX INFO: renamed from: c */
    private int[] m79352c(int i) {
        int i2;
        int i3 = i * 3;
        byte[] bArr = new byte[i3];
        try {
            i2 = this.f72280c.read(bArr);
        } catch (Exception e) {
            e.printStackTrace();
            i2 = 0;
        }
        if (i2 < i3) {
            this.f72281d = 1;
            return null;
        }
        int[] iArr = new int[256];
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            int i6 = bArr[i4] & 255;
            int i7 = i4 + 2;
            int i8 = bArr[i4 + 1] & 255;
            i4 += 3;
            iArr[i5] = (i8 << 8) | (i6 << 16) | (-16777216) | (bArr[i7] & 255);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: f */
    private void m79353f() {
        this.f72281d = 0;
        this.f72275Q = 0;
        this.f72273O = null;
        this.f72285h = null;
        this.f72286i = null;
    }

    /* JADX INFO: renamed from: h */
    private int m79354h() {
        try {
            return this.f72280c.read();
        } catch (Exception unused) {
            this.f72281d = 1;
            return 0;
        }
    }

    /* JADX INFO: renamed from: i */
    private int m79355i() {
        int iM79354h = m79354h();
        this.f72262D = iM79354h;
        int i = 0;
        if (iM79354h > 0) {
            while (true) {
                try {
                    int i2 = this.f72262D;
                    if (i >= i2) {
                        break;
                    }
                    int i3 = this.f72280c.read(this.f72261C, i, i2 - i);
                    if (i3 == -1) {
                        break;
                    }
                    i += i3;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (i < this.f72262D) {
                this.f72281d = 1;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: j */
    private int m79356j() {
        this.f72280c = new ByteArrayInputStream(this.f72277S);
        this.f72277S = null;
        return m79364r();
    }

    /* JADX INFO: renamed from: k */
    private void m79357k() {
        boolean z = false;
        while (!z && !m79351b()) {
            int iM79354h = m79354h();
            if (iM79354h != 0) {
                if (iM79354h == 33) {
                    int iM79354h2 = m79354h();
                    if (iM79354h2 != 249) {
                        if (iM79354h2 == 255) {
                            m79355i();
                            StringBuffer stringBuffer = new StringBuffer();
                            for (int i = 0; i < 11; i++) {
                                stringBuffer.append((char) this.f72261C[i]);
                            }
                            if (stringBuffer.toString().equals("NETSCAPE2.0")) {
                                m79362p();
                            }
                        }
                        m79367u();
                    } else {
                        m79358l();
                    }
                } else if (iM79354h == 44) {
                    m79360n();
                } else if (iM79354h != 59) {
                    this.f72281d = 1;
                } else {
                    z = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m79358l() {
        m79354h();
        int iM79354h = m79354h();
        int i = (iM79354h & 28) >> 2;
        this.f72264F = i;
        if (i == 0) {
            this.f72264F = 1;
        }
        this.f72266H = (iM79354h & 1) != 0;
        this.f72267I = m79363q() * 10;
        this.f72268J = m79354h();
        m79354h();
    }

    /* JADX INFO: renamed from: m */
    private void m79359m() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < 6; i++) {
            stringBuffer.append((char) m79354h());
        }
        if (!stringBuffer.toString().startsWith("GIF")) {
            this.f72281d = 1;
            return;
        }
        m79361o();
        if (!this.f72282e || m79351b()) {
            return;
        }
        int[] iArrM79352c = m79352c(this.f72283f);
        this.f72285h = iArrM79352c;
        this.f72289l = iArrM79352c[this.f72288k];
    }

    /* JADX INFO: renamed from: n */
    private void m79360n() {
        this.f72294q = m79363q();
        this.f72295r = m79363q();
        this.f72296s = m79363q();
        this.f72297t = m79363q();
        int iM79354h = m79354h();
        int i = 0;
        boolean z = (iM79354h & 128) != 0;
        this.f72291n = z;
        this.f72292o = (iM79354h & 64) != 0;
        int i2 = 2 << (iM79354h & 7);
        this.f72293p = i2;
        if (z) {
            int[] iArrM79352c = m79352c(i2);
            this.f72286i = iArrM79352c;
            this.f72287j = iArrM79352c;
        } else {
            this.f72287j = this.f72285h;
            if (this.f72288k == this.f72268J) {
                this.f72289l = 0;
            }
        }
        if (this.f72266H) {
            int[] iArr = this.f72287j;
            int i3 = this.f72268J;
            int i4 = iArr[i3];
            iArr[i3] = 0;
            i = i4;
        }
        if (this.f72287j == null) {
            this.f72281d = 1;
        }
        if (m79351b()) {
            return;
        }
        m79350a();
        m79367u();
        if (m79351b()) {
            return;
        }
        this.f72275Q++;
        Bitmap bitmapM79345a = C23196a.m79344a().m79345a(1);
        this.f72302y = bitmapM79345a;
        if (bitmapM79345a == null) {
            this.f72302y = Bitmap.createBitmap(this.f72278a, this.f72279b, Bitmap.Config.ARGB_4444);
            C23196a.m79344a().m79346a(1, this.f72302y);
        }
        m79366t();
        int iHashCode = this.f72302y.hashCode();
        C23196a.m79344a().m79347a(this.f72302y);
        if (this.f72273O == null) {
            C23199d c23199d = new C23199d(C23196a.m79344a().m79345a(iHashCode), this.f72267I);
            this.f72273O = c23199d;
            this.f72259A = c23199d;
        } else {
            C23199d c23199d2 = this.f72274P;
            if (c23199d2 == null) {
                this.f72274P = new C23199d(C23196a.m79344a().m79345a(iHashCode), this.f72267I);
            } else {
                c23199d2.f72306c = new C23199d(C23196a.m79344a().m79345a(iHashCode), this.f72267I);
                this.f72274P = this.f72274P.f72306c;
            }
            C23199d c23199d3 = this.f72273O;
            if (c23199d3.f72306c == null) {
                c23199d3.f72306c = this.f72274P;
            }
        }
        if (this.f72266H) {
            this.f72287j[this.f72268J] = i;
        }
        m79365s();
        this.f72276R.mo79348a(true, this.f72275Q);
    }

    /* JADX INFO: renamed from: o */
    private void m79361o() {
        this.f72278a = m79363q();
        this.f72279b = m79363q();
        int iM79354h = m79354h();
        this.f72282e = (iM79354h & 128) != 0;
        this.f72283f = 2 << (iM79354h & 7);
        this.f72288k = m79354h();
        this.f72263E = m79354h();
    }

    /* JADX INFO: renamed from: p */
    private void m79362p() {
        do {
            m79355i();
            byte[] bArr = this.f72261C;
            if (bArr[0] == 1) {
                this.f72284g = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f72262D <= 0) {
                return;
            }
        } while (!m79351b());
    }

    /* JADX INFO: renamed from: q */
    private int m79363q() {
        return m79354h() | (m79354h() << 8);
    }

    /* JADX INFO: renamed from: r */
    private int m79364r() {
        m79353f();
        if (this.f72280c != null) {
            m79359m();
            if (!m79351b()) {
                m79357k();
                if (this.f72275Q < 0) {
                    this.f72281d = 1;
                    this.f72276R.mo79348a(false, -1);
                } else {
                    this.f72281d = -1;
                    this.f72276R.mo79348a(true, -1);
                }
            }
            InputStream inputStream = this.f72280c;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } else {
            this.f72281d = 2;
            this.f72276R.mo79348a(false, -1);
        }
        return this.f72281d;
    }

    /* JADX INFO: renamed from: s */
    private void m79365s() {
        this.f72265G = this.f72264F;
        this.f72298u = this.f72294q;
        this.f72299v = this.f72295r;
        this.f72300w = this.f72296s;
        this.f72301x = this.f72297t;
        this.f72303z = this.f72302y;
        this.f72290m = this.f72289l;
        this.f72264F = 0;
        this.f72266H = false;
        this.f72267I = 0;
        this.f72286i = null;
    }

    /* JADX INFO: renamed from: t */
    private void m79366t() {
        int i;
        int[] iArr = new int[this.f72278a * this.f72279b];
        int i2 = this.f72265G;
        int i3 = 0;
        if (i2 > 0) {
            if (i2 == 3) {
                int i4 = this.f72275Q;
                this.f72303z = i4 + (-2) > 0 ? m79369b(i4 - 3) : null;
            }
            Bitmap bitmap = this.f72303z;
            if (bitmap != null) {
                int i5 = this.f72278a;
                bitmap.getPixels(iArr, 0, i5, 0, 0, i5, this.f72279b);
                if (this.f72265G == 2) {
                    int i6 = !this.f72266H ? this.f72290m : 0;
                    for (int i7 = 0; i7 < this.f72301x; i7++) {
                        int i8 = ((this.f72299v + i7) * this.f72278a) + this.f72298u;
                        int i9 = this.f72300w + i8;
                        while (i8 < i9) {
                            iArr[i8] = i6;
                            i8++;
                        }
                    }
                }
            }
        }
        int i10 = 8;
        int i11 = 1;
        int i12 = 0;
        while (true) {
            int i13 = this.f72297t;
            if (i3 >= i13) {
                this.f72302y = Bitmap.createBitmap(iArr, this.f72278a, this.f72279b, Bitmap.Config.ARGB_4444);
                return;
            }
            if (this.f72292o) {
                if (i12 >= i13) {
                    i11++;
                    if (i11 == 2) {
                        i12 = 4;
                    } else if (i11 == 3) {
                        i10 = 4;
                        i12 = 2;
                    } else if (i11 == 4) {
                        i12 = 1;
                        i10 = 2;
                    }
                }
                i = i12 + i10;
            } else {
                i = i12;
                i12 = i3;
            }
            int i14 = i12 + this.f72295r;
            if (i14 < this.f72279b) {
                int i15 = this.f72278a;
                int i16 = i14 * i15;
                int i17 = this.f72294q + i16;
                int i18 = this.f72296s;
                int i19 = i17 + i18;
                int i20 = i16 + i15;
                if (i20 < i19) {
                    i19 = i20;
                }
                int i21 = i18 * i3;
                while (i17 < i19) {
                    int i22 = i21 + 1;
                    int i23 = this.f72287j[this.f72272N[i21] & 255];
                    if (i23 != 0) {
                        iArr[i17] = i23;
                    }
                    i17++;
                    i21 = i22;
                }
            }
            i3++;
            i12 = i;
        }
    }

    /* JADX INFO: renamed from: u */
    private void m79367u() {
        do {
            m79355i();
            if (this.f72262D <= 0) {
                return;
            }
        } while (!m79351b());
    }

    /* JADX INFO: renamed from: a */
    public C23199d m79368a(int i) {
        C23199d c23199d = this.f72273O;
        int i2 = 0;
        while (c23199d != null) {
            if (i2 == i) {
                return c23199d;
            }
            c23199d = c23199d.f72306c;
            i2++;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public Bitmap m79369b(int i) {
        C23199d c23199dM79368a = m79368a(i);
        if (c23199dM79368a == null) {
            return null;
        }
        return c23199dM79368a.f72304a;
    }

    /* JADX INFO: renamed from: c */
    public void m79370c() {
        C23199d c23199d = this.f72273O;
        while (c23199d != null) {
            if (!c23199d.f72304a.isRecycled()) {
                c23199d.f72304a.recycle();
                c23199d.f72304a = null;
            }
            c23199d = this.f72273O.f72306c;
            this.f72273O = c23199d;
        }
        InputStream inputStream = this.f72280c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        this.f72277S = null;
    }

    /* JADX INFO: renamed from: d */
    public int m79371d() {
        return this.f72275Q;
    }

    /* JADX INFO: renamed from: e */
    public Bitmap m79372e() {
        return m79369b(0);
    }

    /* JADX INFO: renamed from: g */
    public C23199d m79373g() {
        C23199d c23199d;
        if (!this.f72260B) {
            this.f72260B = true;
            return this.f72273O;
        }
        if (this.f72281d == 0) {
            c23199d = this.f72259A.f72306c;
            if (c23199d != null) {
                this.f72259A = c23199d;
            }
        } else {
            C23199d c23199d2 = this.f72259A.f72306c;
            this.f72259A = c23199d2;
            if (c23199d2 == null) {
                c23199d = this.f72273O;
                this.f72259A = c23199d;
            }
        }
        return this.f72259A;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            if (this.f72280c != null) {
                m79364r();
            } else if (this.f72277S != null) {
                m79356j();
            }
        } catch (Exception e) {
            e.printStackTrace();
            m79370c();
        } catch (Throwable unused) {
            m79370c();
            this.f72276R.mo79349a(this.f72277S);
        }
    }
}
