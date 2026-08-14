package p007cj.mobile.p013jt.core.p014ui.gif;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.fragment.app.FragmentTransaction;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.gif.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2557a {

    /* JADX INFO: renamed from: a */
    public int[] f3938a;

    /* JADX INFO: renamed from: c */
    public ByteBuffer f3940c;

    /* JADX INFO: renamed from: d */
    public byte[] f3941d;

    /* JADX INFO: renamed from: e */
    public byte[] f3942e;

    /* JADX INFO: renamed from: h */
    public C2560d f3945h;

    /* JADX INFO: renamed from: i */
    public short[] f3946i;

    /* JADX INFO: renamed from: j */
    public byte[] f3947j;

    /* JADX INFO: renamed from: k */
    public byte[] f3948k;

    /* JADX INFO: renamed from: l */
    public byte[] f3949l;

    /* JADX INFO: renamed from: m */
    public int[] f3950m;

    /* JADX INFO: renamed from: n */
    public int f3951n;

    /* JADX INFO: renamed from: o */
    public int f3952o;

    /* JADX INFO: renamed from: q */
    public final C2568l f3954q;

    /* JADX INFO: renamed from: r */
    public Bitmap f3955r;

    /* JADX INFO: renamed from: s */
    public boolean f3956s;

    /* JADX INFO: renamed from: t */
    public int f3957t;

    /* JADX INFO: renamed from: u */
    public int f3958u;

    /* JADX INFO: renamed from: v */
    public int f3959v;

    /* JADX INFO: renamed from: w */
    public int f3960w;

    /* JADX INFO: renamed from: x */
    public boolean f3961x;

    /* JADX INFO: renamed from: b */
    public final int[] f3939b = new int[256];

    /* JADX INFO: renamed from: f */
    public int f3943f = 0;

    /* JADX INFO: renamed from: g */
    public int f3944g = 0;

    /* JADX INFO: renamed from: p */
    public C2559c f3953p = new C2559c();

    public C2557a(C2568l c2568l) {
        this.f3954q = c2568l;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m1750a(C2559c c2559c, byte[] bArr) {
        m1749a(c2559c, ByteBuffer.wrap(bArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v35, types: [short] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX INFO: renamed from: b */
    public final synchronized Bitmap m1753b() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        short s;
        int i9;
        int i10;
        try {
            int i11 = 1;
            if (this.f3953p.f3975c <= 0 || this.f3951n < 0) {
                if (Log.isLoggable("a", 3)) {
                    Log.d("a", "unable to decode frame, frameCount=" + this.f3953p.f3975c + " framePointer=" + this.f3951n);
                }
                this.f3957t = 1;
            }
            int i12 = this.f3957t;
            if (i12 != 1 && i12 != 2) {
                int i13 = 0;
                this.f3957t = 0;
                C2558b c2558b = (C2558b) this.f3953p.f3977e.get(this.f3951n);
                int i14 = this.f3951n - 1;
                C2558b c2558b2 = i14 >= 0 ? (C2558b) this.f3953p.f3977e.get(i14) : null;
                int[] iArr = c2558b.f3972k;
                if (iArr == null) {
                    iArr = this.f3953p.f3973a;
                }
                this.f3938a = iArr;
                if (iArr == null) {
                    if (Log.isLoggable("a", 3)) {
                        Log.d("a", "No Valid Color Table for frame #" + this.f3951n);
                    }
                    this.f3957t = 1;
                    return null;
                }
                if (c2558b.f3967f) {
                    System.arraycopy(iArr, 0, this.f3939b, 0, iArr.length);
                    int[] iArr2 = this.f3939b;
                    this.f3938a = iArr2;
                    iArr2[c2558b.f3969h] = 0;
                }
                int[] iArr3 = this.f3950m;
                if (c2558b2 == null) {
                    Arrays.fill(iArr3, 0);
                }
                if (c2558b2 != null && (i9 = c2558b2.f3968g) > 0) {
                    if (i9 == 2) {
                        if (!c2558b.f3967f) {
                            C2559c c2559c = this.f3953p;
                            i10 = c2559c.f3983k;
                            if (c2558b.f3972k != null && c2559c.f3982j == c2558b.f3969h) {
                            }
                            m1752a(iArr3, c2558b2, i10);
                        } else if (this.f3951n == 0) {
                            this.f3961x = true;
                        }
                        i10 = 0;
                        m1752a(iArr3, c2558b2, i10);
                    } else if (i9 == 3) {
                        Bitmap bitmap = this.f3955r;
                        if (bitmap == null) {
                            m1752a(iArr3, c2558b2, 0);
                        } else {
                            int i15 = c2558b2.f3965d;
                            int i16 = this.f3958u;
                            int i17 = c2558b2.f3963b / i16;
                            int i18 = c2558b2.f3964c / i16;
                            int i19 = c2558b2.f3962a / i16;
                            int i20 = this.f3960w;
                            bitmap.getPixels(iArr3, (i17 * i20) + i19, i20, i19, i17, i18, i15 / i16);
                        }
                    }
                }
                this.f3943f = 0;
                this.f3944g = 0;
                this.f3940c.position(c2558b.f3971j);
                int i21 = c2558b.f3965d * c2558b.f3964c;
                byte[] bArr = this.f3949l;
                if (bArr == null || bArr.length < i21) {
                    this.f3954q.getClass();
                    this.f3949l = new byte[i21];
                }
                if (this.f3946i == null) {
                    this.f3946i = new short[4096];
                }
                if (this.f3947j == null) {
                    this.f3947j = new byte[4096];
                }
                if (this.f3948k == null) {
                    this.f3948k = new byte[FragmentTransaction.TRANSIT_FRAGMENT_OPEN];
                }
                int iM1755c = m1755c();
                int i22 = 1 << iM1755c;
                int i23 = i22 + 1;
                int i24 = i22 + 2;
                int i25 = iM1755c + 1;
                int i26 = (1 << i25) - 1;
                for (int i27 = 0; i27 < i22; i27++) {
                    this.f3946i[i27] = 0;
                    this.f3947j[i27] = (byte) i27;
                }
                int i28 = 0;
                int i29 = 0;
                int i30 = 0;
                int i31 = 0;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                int i35 = 0;
                int i36 = i24;
                int i37 = i25;
                int i38 = i26;
                int i39 = -1;
                while (true) {
                    if (i29 >= i21) {
                        break;
                    }
                    if (i28 == 0) {
                        int iM1755c2 = m1755c();
                        if (iM1755c2 > 0) {
                            try {
                                if (this.f3941d == null) {
                                    this.f3954q.getClass();
                                    this.f3941d = new byte[255];
                                }
                                int i40 = this.f3943f;
                                int i41 = this.f3944g;
                                int i42 = i40 - i41;
                                if (i42 >= iM1755c2) {
                                    System.arraycopy(this.f3942e, i41, this.f3941d, i13, iM1755c2);
                                    this.f3944g += iM1755c2;
                                } else if (this.f3940c.remaining() + i42 >= iM1755c2) {
                                    System.arraycopy(this.f3942e, this.f3944g, this.f3941d, i13, i42);
                                    this.f3944g = this.f3943f;
                                    if (this.f3942e == null) {
                                        this.f3954q.getClass();
                                        this.f3942e = new byte[16384];
                                    }
                                    this.f3944g = i13;
                                    int iMin = Math.min(this.f3940c.remaining(), 16384);
                                    this.f3943f = iMin;
                                    this.f3940c.get(this.f3942e, i13, iMin);
                                    int i43 = iM1755c2 - i42;
                                    System.arraycopy(this.f3942e, i13, this.f3941d, i42, i43);
                                    this.f3944g += i43;
                                } else {
                                    this.f3957t = i11;
                                }
                            } catch (Exception e) {
                                Log.w("a", "Error Reading Block", e);
                                this.f3957t = 1;
                            }
                        }
                        if (iM1755c2 <= 0) {
                            this.f3957t = 3;
                            break;
                        }
                        i28 = iM1755c2;
                        i31 = i13;
                    }
                    i33 += (this.f3941d[i31] & 255) << i32;
                    i31++;
                    i28--;
                    int i44 = i32 + 8;
                    int i45 = i34;
                    int i46 = i39;
                    int i47 = i36;
                    int i48 = i37;
                    while (i44 >= i48) {
                        int i49 = i28;
                        int i50 = i33 & i38;
                        i33 >>= i48;
                        i44 -= i48;
                        if (i50 != i22) {
                            if (i50 > i47) {
                                i8 = i44;
                                this.f3957t = 3;
                            } else {
                                i8 = i44;
                                if (i50 != i23) {
                                    if (i46 == -1) {
                                        this.f3948k[i30] = this.f3947j[i50];
                                        i45 = i50;
                                        i30++;
                                        i44 = i8;
                                        i46 = i45;
                                        i28 = i49;
                                    } else {
                                        if (i50 >= i47) {
                                            this.f3948k[i30] = (byte) i45;
                                            s = i46;
                                            i30++;
                                        } else {
                                            s = i50;
                                        }
                                        while (s >= i22) {
                                            this.f3948k[i30] = this.f3947j[s];
                                            s = this.f3946i[s];
                                            i30++;
                                            i50 = i50;
                                        }
                                        int i51 = i50;
                                        byte[] bArr2 = this.f3947j;
                                        int i52 = bArr2[s] & 255;
                                        int i53 = i30 + 1;
                                        int i54 = i22;
                                        byte b = (byte) i52;
                                        this.f3948k[i30] = b;
                                        if (i47 < 4096) {
                                            this.f3946i[i47] = (short) i46;
                                            bArr2[i47] = b;
                                            i47++;
                                            if ((i47 & i38) == 0 && i47 < 4096) {
                                                i48++;
                                                i38 += i47;
                                            }
                                        }
                                        i30 = i53;
                                        while (i30 > 0) {
                                            i30--;
                                            this.f3949l[i35] = this.f3948k[i30];
                                            i29++;
                                            i35++;
                                        }
                                        i45 = i52;
                                        i28 = i49;
                                        i44 = i8;
                                        i46 = i51;
                                        i22 = i54;
                                    }
                                }
                            }
                            i37 = i48;
                            i36 = i47;
                            i28 = i49;
                            i32 = i8;
                            i13 = 0;
                            i34 = i45;
                            i39 = i46;
                            break;
                        }
                        i47 = i24;
                        i48 = i25;
                        i38 = i26;
                        i28 = i49;
                        i46 = -1;
                    }
                    i32 = i44;
                    i39 = i46;
                    i37 = i48;
                    i36 = i47;
                    i13 = 0;
                    i34 = i45;
                    i11 = 1;
                }
                for (int i55 = i35; i55 < i21; i55++) {
                    this.f3949l[i55] = 0;
                }
                int i56 = c2558b.f3965d;
                int i57 = this.f3958u;
                int i58 = i56 / i57;
                int i59 = c2558b.f3963b / i57;
                int i60 = c2558b.f3964c / i57;
                int i61 = c2558b.f3962a / i57;
                boolean z = this.f3951n == 0;
                int i62 = 0;
                int i63 = 0;
                int i64 = 8;
                int i65 = 1;
                while (i63 < i58) {
                    if (c2558b.f3966e) {
                        if (i62 >= i58) {
                            i65++;
                            if (i65 == 2) {
                                i62 = 4;
                            } else if (i65 == 3) {
                                i64 = 4;
                                i62 = 2;
                            } else if (i65 == 4) {
                                i64 = 2;
                                i62 = 1;
                            }
                        }
                        i2 = i62 + i64;
                    } else {
                        i2 = i62;
                        i62 = i63;
                    }
                    int i66 = i62 + i59;
                    if (i66 < this.f3959v) {
                        int i67 = this.f3960w;
                        int i68 = i66 * i67;
                        int i69 = i68 + i61;
                        int i70 = i69 + i60;
                        int i71 = i68 + i67;
                        if (i71 < i70) {
                            i70 = i71;
                        }
                        int i72 = this.f3958u;
                        int i73 = i63 * i72 * c2558b.f3964c;
                        int i74 = ((i70 - i69) * i72) + i73;
                        int i75 = i69;
                        while (i75 < i70) {
                            int i76 = i58;
                            int i77 = i70;
                            if (this.f3958u == 1) {
                                i6 = this.f3938a[this.f3949l[i73] & 255];
                                i3 = i59;
                                i4 = i60;
                                i5 = i61;
                            } else {
                                int i78 = c2558b.f3964c;
                                i3 = i59;
                                int i79 = i73;
                                int i80 = 0;
                                int i81 = 0;
                                int i82 = 0;
                                int i83 = 0;
                                int i84 = 0;
                                while (true) {
                                    if (i79 >= this.f3958u + i73) {
                                        i4 = i60;
                                        break;
                                    }
                                    byte[] bArr3 = this.f3949l;
                                    i4 = i60;
                                    if (i79 >= bArr3.length || i79 >= i74) {
                                        break;
                                    }
                                    int i85 = this.f3938a[bArr3[i79] & 255];
                                    if (i85 != 0) {
                                        i7 = i61;
                                        i83 += (i85 >> 24) & 255;
                                        i82 += (i85 >> 16) & 255;
                                        i81 += (i85 >> 8) & 255;
                                        i80 += i85 & 255;
                                        i84++;
                                    } else {
                                        i7 = i61;
                                    }
                                    i79++;
                                    i60 = i4;
                                    i61 = i7;
                                }
                                i5 = i61;
                                int i86 = i78 + i73;
                                for (int i87 = i86; i87 < this.f3958u + i86; i87++) {
                                    byte[] bArr4 = this.f3949l;
                                    if (i87 >= bArr4.length || i87 >= i74) {
                                        break;
                                    }
                                    int i88 = this.f3938a[bArr4[i87] & 255];
                                    if (i88 != 0) {
                                        i83 += (i88 >> 24) & 255;
                                        i82 += (i88 >> 16) & 255;
                                        i81 += (i88 >> 8) & 255;
                                        i80 += i88 & 255;
                                        i84++;
                                    }
                                }
                                i6 = i84 == 0 ? 0 : ((i83 / i84) << 24) | ((i82 / i84) << 16) | ((i81 / i84) << 8) | (i80 / i84);
                            }
                            if (i6 != 0) {
                                iArr3[i75] = i6;
                            } else if (!this.f3961x && z) {
                                this.f3961x = true;
                            }
                            i73 += this.f3958u;
                            i75++;
                            i58 = i76;
                            i70 = i77;
                            i59 = i3;
                            i60 = i4;
                            i61 = i5;
                        }
                    }
                    i63++;
                    i62 = i2;
                    i58 = i58;
                    i59 = i59;
                    i60 = i60;
                    i61 = i61;
                }
                if (this.f3956s && ((i = c2558b.f3968g) == 0 || i == 1)) {
                    if (this.f3955r == null) {
                        this.f3955r = m1748a();
                    }
                    Bitmap bitmap2 = this.f3955r;
                    int i89 = this.f3960w;
                    bitmap2.setPixels(iArr3, 0, i89, 0, 0, i89, this.f3959v);
                }
                Bitmap bitmapM1748a = m1748a();
                int i90 = this.f3960w;
                bitmapM1748a.setPixels(iArr3, 0, i90, 0, 0, i90, this.f3959v);
                return bitmapM1748a;
            }
            if (Log.isLoggable("a", 3)) {
                Log.d("a", "Unable to decode frame, status=" + this.f3957t);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m1755c() {
        try {
            if (this.f3943f <= this.f3944g) {
                if (this.f3942e == null) {
                    this.f3954q.getClass();
                    this.f3942e = new byte[16384];
                }
                this.f3944g = 0;
                int iMin = Math.min(this.f3940c.remaining(), 16384);
                this.f3943f = iMin;
                this.f3940c.get(this.f3942e, 0, iMin);
            }
            byte[] bArr = this.f3942e;
            int i = this.f3944g;
            this.f3944g = i + 1;
            return bArr[i] & 255;
        } catch (Exception unused) {
            this.f3957t = 1;
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m1749a(C2559c c2559c, ByteBuffer byteBuffer) {
        m1754b(c2559c, byteBuffer);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m1751a(byte[] bArr) {
        C2559c c2559c;
        try {
            if (this.f3945h == null) {
                this.f3945h = new C2560d();
            }
            C2560d c2560d = this.f3945h;
            if (bArr != null) {
                c2560d.getClass();
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                c2560d.f3986b = null;
                Arrays.fill(c2560d.f3985a, (byte) 0);
                c2560d.f3987c = new C2559c();
                c2560d.f3988d = 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBufferWrap.asReadOnlyBuffer();
                c2560d.f3986b = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                c2560d.f3986b.order(ByteOrder.LITTLE_ENDIAN);
            } else {
                c2560d.f3986b = null;
                c2560d.f3987c.f3974b = 2;
            }
            if (c2560d.f3986b != null) {
                if (c2560d.m1756a()) {
                    c2559c = c2560d.f3987c;
                } else {
                    String str = "";
                    for (int i = 0; i < 6; i++) {
                        str = str + ((char) c2560d.m1758b());
                    }
                    if (!str.startsWith("GIF")) {
                        c2560d.f3987c.f3974b = 1;
                    } else {
                        c2560d.f3987c.f3978f = c2560d.f3986b.getShort();
                        c2560d.f3987c.f3979g = c2560d.f3986b.getShort();
                        int iM1758b = c2560d.m1758b();
                        C2559c c2559c2 = c2560d.f3987c;
                        c2559c2.f3980h = (iM1758b & 128) != 0;
                        c2559c2.f3981i = 2 << (iM1758b & 7);
                        c2559c2.f3982j = c2560d.m1758b();
                        C2559c c2559c3 = c2560d.f3987c;
                        c2560d.m1758b();
                        c2559c3.getClass();
                        if (c2560d.f3987c.f3980h && !c2560d.m1756a()) {
                            C2559c c2559c4 = c2560d.f3987c;
                            c2559c4.f3973a = c2560d.m1757a(c2559c4.f3981i);
                            C2559c c2559c5 = c2560d.f3987c;
                            c2559c5.f3983k = c2559c5.f3973a[c2559c5.f3982j];
                        }
                    }
                    if (!c2560d.m1756a()) {
                        boolean z = false;
                        while (!z && !c2560d.m1756a() && c2560d.f3987c.f3975c <= Integer.MAX_VALUE) {
                            int iM1758b2 = c2560d.m1758b();
                            if (iM1758b2 == 33) {
                                int iM1758b3 = c2560d.m1758b();
                                if (iM1758b3 == 1) {
                                    c2560d.m1760d();
                                } else if (iM1758b3 == 249) {
                                    c2560d.f3987c.f3976d = new C2558b();
                                    c2560d.m1758b();
                                    int iM1758b4 = c2560d.m1758b();
                                    C2558b c2558b = c2560d.f3987c.f3976d;
                                    int i2 = (iM1758b4 & 28) >> 2;
                                    c2558b.f3968g = i2;
                                    if (i2 == 0) {
                                        c2558b.f3968g = 1;
                                    }
                                    c2558b.f3967f = (iM1758b4 & 1) != 0;
                                    short s = c2560d.f3986b.getShort();
                                    if (s < 2) {
                                        s = 10;
                                    }
                                    C2558b c2558b2 = c2560d.f3987c.f3976d;
                                    c2558b2.f3970i = s * 10;
                                    c2558b2.f3969h = c2560d.m1758b();
                                    c2560d.m1758b();
                                } else if (iM1758b3 == 254) {
                                    c2560d.m1760d();
                                } else if (iM1758b3 != 255) {
                                    c2560d.m1760d();
                                } else {
                                    c2560d.m1759c();
                                    String str2 = "";
                                    for (int i3 = 0; i3 < 11; i3++) {
                                        str2 = str2 + ((char) c2560d.f3985a[i3]);
                                    }
                                    if (str2.equals("NETSCAPE2.0")) {
                                        do {
                                            c2560d.m1759c();
                                            byte[] bArr2 = c2560d.f3985a;
                                            if (bArr2[0] == 1) {
                                                int i4 = bArr2[1] & 255;
                                                int i5 = bArr2[2] & 255;
                                                C2559c c2559c6 = c2560d.f3987c;
                                                int i6 = (i5 << 8) | i4;
                                                c2559c6.f3984l = i6;
                                                if (i6 == 0) {
                                                    c2559c6.f3984l = -1;
                                                }
                                            }
                                            if (c2560d.f3988d > 0) {
                                            }
                                        } while (!c2560d.m1756a());
                                    } else {
                                        c2560d.m1760d();
                                    }
                                }
                            } else if (iM1758b2 == 44) {
                                C2559c c2559c7 = c2560d.f3987c;
                                if (c2559c7.f3976d == null) {
                                    c2559c7.f3976d = new C2558b();
                                }
                                c2560d.f3987c.f3976d.f3962a = c2560d.f3986b.getShort();
                                c2560d.f3987c.f3976d.f3963b = c2560d.f3986b.getShort();
                                c2560d.f3987c.f3976d.f3964c = c2560d.f3986b.getShort();
                                c2560d.f3987c.f3976d.f3965d = c2560d.f3986b.getShort();
                                int iM1758b5 = c2560d.m1758b();
                                boolean z2 = (iM1758b5 & 128) != 0;
                                int iPow = (int) Math.pow(2.0d, (iM1758b5 & 7) + 1);
                                C2558b c2558b3 = c2560d.f3987c.f3976d;
                                c2558b3.f3966e = (iM1758b5 & 64) != 0;
                                if (z2) {
                                    c2558b3.f3972k = c2560d.m1757a(iPow);
                                } else {
                                    c2558b3.f3972k = null;
                                }
                                c2560d.f3987c.f3976d.f3971j = c2560d.f3986b.position();
                                c2560d.m1758b();
                                c2560d.m1760d();
                                if (!c2560d.m1756a()) {
                                    C2559c c2559c8 = c2560d.f3987c;
                                    c2559c8.f3975c++;
                                    c2559c8.f3977e.add(c2559c8.f3976d);
                                }
                            } else if (iM1758b2 != 59) {
                                c2560d.f3987c.f3974b = 1;
                            } else {
                                z = true;
                            }
                        }
                        C2559c c2559c9 = c2560d.f3987c;
                        if (c2559c9.f3975c < 0) {
                            c2559c9.f3974b = 1;
                        }
                    }
                    c2559c = c2560d.f3987c;
                }
                this.f3953p = c2559c;
                if (bArr != null) {
                    m1750a(c2559c, bArr);
                }
            } else {
                throw new IllegalStateException("You must call setData() before parseHeader()");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1752a(int[] iArr, C2558b c2558b, int i) {
        int i2 = c2558b.f3965d;
        int i3 = this.f3958u;
        int i4 = i2 / i3;
        int i5 = c2558b.f3963b / i3;
        int i6 = c2558b.f3964c / i3;
        int i7 = c2558b.f3962a / i3;
        int i8 = this.f3960w;
        int i9 = (i5 * i8) + i7;
        int i10 = (i4 * i8) + i9;
        while (i9 < i10) {
            int i11 = i9 + i6;
            for (int i12 = i9; i12 < i11; i12++) {
                iArr[i12] = i;
            }
            i9 += this.f3960w;
        }
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m1748a() {
        Bitmap bitmapCreateBitmap;
        Bitmap.Config config = this.f3961x ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        C2568l c2568l = this.f3954q;
        int i = this.f3960w;
        int i2 = this.f3959v;
        c2568l.getClass();
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(i, i2, config);
        } catch (OutOfMemoryError unused) {
            bitmapCreateBitmap = null;
        }
        bitmapCreateBitmap.setHasAlpha(true);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m1754b(C2559c c2559c, ByteBuffer byteBuffer) {
        try {
            int iHighestOneBit = Integer.highestOneBit(1);
            this.f3957t = 0;
            this.f3953p = c2559c;
            this.f3961x = false;
            this.f3951n = -1;
            this.f3952o = 0;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f3940c = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f3940c.order(ByteOrder.LITTLE_ENDIAN);
            this.f3956s = false;
            Iterator it = c2559c.f3977e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((C2558b) it.next()).f3968g == 3) {
                    this.f3956s = true;
                    break;
                }
            }
            this.f3958u = iHighestOneBit;
            int i = c2559c.f3978f;
            this.f3960w = i / iHighestOneBit;
            int i2 = c2559c.f3979g;
            this.f3959v = i2 / iHighestOneBit;
            this.f3954q.getClass();
            this.f3949l = new byte[i * i2];
            C2568l c2568l = this.f3954q;
            int i3 = this.f3960w * this.f3959v;
            c2568l.getClass();
            this.f3950m = new int[i3];
        } catch (Throwable th) {
            throw th;
        }
    }
}
