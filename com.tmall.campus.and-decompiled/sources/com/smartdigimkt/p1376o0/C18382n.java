package com.smartdigimkt.p1376o0;

import android.util.Log;
import com.alibaba.dingpaas.aim.AIMFileMimeType;
import com.smartdigimkt.p1364m0.C18201c;
import com.smartdigimkt.p1364m0.C18204f;
import com.smartdigimkt.p1364m0.InterfaceC18202d;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import com.smartdigimkt.p1420v0.C19092l;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.smartdigimkt.o0.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C18382n implements InterfaceC18202d {

    /* JADX INFO: renamed from: a */
    public static final int f68070a = AbstractC19100t.m78036a("ID3");

    /* JADX INFO: renamed from: a */
    public static int m77368a(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    /* JADX INFO: renamed from: b */
    public static C18376h m77378b(C19092l c19092l, int i, int i2, boolean z, int i3) {
        int i4 = c19092l.f70349b;
        int iM77369a = m77369a(i4, c19092l.f70348a);
        String str = new String(c19092l.f70348a, i4, iM77369a - i4, "ISO-8859-1");
        c19092l.m78014c(iM77369a + 1);
        int iM78016e = c19092l.m78016e();
        boolean z2 = (iM78016e & 2) != 0;
        boolean z3 = (iM78016e & 1) != 0;
        int iM78016e2 = c19092l.m78016e();
        String[] strArr = new String[iM78016e2];
        for (int i5 = 0; i5 < iM78016e2; i5++) {
            int i6 = c19092l.f70349b;
            int iM77369a2 = m77369a(i6, c19092l.f70348a);
            strArr[i5] = new String(c19092l.f70348a, i6, iM77369a2 - i6, "ISO-8859-1");
            c19092l.m78014c(iM77369a2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = i4 + i;
        while (c19092l.f70349b < i7) {
            AbstractC18383o abstractC18383oM77374a = m77374a(i2, i3, c19092l, z);
            if (abstractC18383oM77374a != null) {
                arrayList.add(abstractC18383oM77374a);
            }
        }
        AbstractC18383o[] abstractC18383oArr = new AbstractC18383o[arrayList.size()];
        arrayList.toArray(abstractC18383oArr);
        return new C18376h(str, z2, z3, strArr, abstractC18383oArr);
    }

    /* JADX INFO: renamed from: c */
    public static C18387s m77383c(int i, C19092l c19092l) {
        byte[] bArr = new byte[i];
        c19092l.m78010a(bArr, 0, i);
        int iM77369a = m77369a(0, bArr);
        String str = new String(bArr, 0, iM77369a, "ISO-8859-1");
        int i2 = iM77369a + 1;
        return new C18387s(str, i <= i2 ? new byte[0] : Arrays.copyOfRange(bArr, i2, i));
    }

    /* JADX INFO: renamed from: d */
    public static C18389u m77384d(int i, C19092l c19092l) {
        if (i < 1) {
            return null;
        }
        int iM78016e = c19092l.m78016e();
        String strM77381b = m77381b(iM78016e);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c19092l.m78010a(bArr, 0, i2);
        int iM77370a = m77370a(bArr, 0, iM78016e);
        String str = new String(bArr, 0, iM77370a, strM77381b);
        int iM77368a = m77368a(iM78016e) + iM77370a;
        return new C18389u("TXXX", str, m77377a(bArr, iM77368a, m77370a(bArr, iM77368a, iM78016e), strM77381b));
    }

    /* JADX INFO: renamed from: e */
    public static C18391w m77385e(int i, C19092l c19092l) {
        if (i < 1) {
            return null;
        }
        int iM78016e = c19092l.m78016e();
        String strM77381b = m77381b(iM78016e);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c19092l.m78010a(bArr, 0, i2);
        int iM77370a = m77370a(bArr, 0, iM78016e);
        String str = new String(bArr, 0, iM77370a, strM77381b);
        int iM77368a = m77368a(iM78016e) + iM77370a;
        return new C18391w("WXXX", str, m77377a(bArr, iM77368a, m77369a(iM77368a, bArr), "ISO-8859-1"));
    }

    /* JADX INFO: renamed from: f */
    public static int m77386f(int i, C19092l c19092l) {
        byte[] bArr = c19092l.f70348a;
        int i2 = c19092l.f70349b;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= i) {
                return i;
            }
            if ((bArr[i2] & 255) == 255 && bArr[i3] == 0) {
                System.arraycopy(bArr, i2 + 2, bArr, i3, (i - i2) - 2);
                i--;
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    @Override // com.smartdigimkt.p1364m0.InterfaceC18202d
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C18201c mo77273a(C18204f c18204f) {
        C18381m c18381m;
        ByteBuffer byteBuffer = c18204f.f66569c;
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        ArrayList arrayList = new ArrayList();
        C19092l c19092l = new C19092l(iLimit, bArrArray);
        boolean z = false;
        if (iLimit - c19092l.f70349b < 10) {
            Log.w("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int iM78018g = c19092l.m78018g();
            if (iM78018g == f68070a) {
                int iM78016e = c19092l.m78016e();
                c19092l.m78014c(c19092l.f70349b + 1);
                int iM78016e2 = c19092l.m78016e();
                int iM78016e3 = (c19092l.m78016e() << 21) | (c19092l.m78016e() << 14) | (c19092l.m78016e() << 7) | c19092l.m78016e();
                if (iM78016e == 2) {
                    if ((iM78016e2 & 64) != 0) {
                        Log.w("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                    }
                    c18381m = new C18381m(iM78016e, iM78016e3, iM78016e >= 4 && (iM78016e2 & 128) != 0);
                } else {
                    if (iM78016e == 3) {
                        if ((iM78016e2 & 64) != 0) {
                            int iM78008a = c19092l.m78008a();
                            c19092l.m78014c(c19092l.f70349b + iM78008a);
                            iM78016e3 -= iM78008a + 4;
                        }
                    } else if (iM78016e == 4) {
                        if ((iM78016e2 & 64) != 0) {
                            int iM78016e4 = (c19092l.m78016e() << 21) | (c19092l.m78016e() << 14) | (c19092l.m78016e() << 7) | c19092l.m78016e();
                            c19092l.m78014c(c19092l.f70349b + (iM78016e4 - 4));
                            iM78016e3 -= iM78016e4;
                        }
                        if ((iM78016e2 & 16) != 0) {
                            iM78016e3 -= 10;
                        }
                    } else {
                        Log.w("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iM78016e);
                    }
                    if (iM78016e >= 4) {
                        c18381m = new C18381m(iM78016e, iM78016e3, iM78016e >= 4 && (iM78016e2 & 128) != 0);
                    }
                }
                if (c18381m != null) {
                    return null;
                }
                int i = c19092l.f70349b;
                int i2 = c18381m.f68067a == 2 ? 6 : 10;
                int iM77386f = c18381m.f68069c;
                if (c18381m.f68068b) {
                    iM77386f = m77386f(iM77386f, c19092l);
                }
                int i3 = i + iM77386f;
                if (i3 < 0 || i3 > c19092l.f70348a.length) {
                    throw new IllegalArgumentException();
                }
                c19092l.f70350c = i3;
                if (!m77382b(c18381m.f68067a, i2, c19092l, false)) {
                    if (c18381m.f68067a != 4 || !m77382b(4, i2, c19092l, true)) {
                        Log.w("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + c18381m.f68067a);
                        return null;
                    }
                    z = true;
                }
                while (c19092l.f70350c - c19092l.f70349b >= i2) {
                    AbstractC18383o abstractC18383oM77374a = m77374a(c18381m.f68067a, i2, c19092l, z);
                    if (abstractC18383oM77374a != null) {
                        arrayList.add(abstractC18383oM77374a);
                    }
                }
                return new C18201c(arrayList);
            }
            Log.w("Id3Decoder", "Unexpected first three bytes of ID3 tag header: " + iM78018g);
        }
        c18381m = null;
        if (c18381m != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0089 A[PHI: r3
  0x0089: PHI (r3v17 int) = (r3v6 int), (r3v20 int) binds: [B:41:0x0086, B:33:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m77382b(int i, int i2, C19092l c19092l, boolean z) {
        int iM78018g;
        long jM78018g;
        int iM78021j;
        int i3;
        int i4 = c19092l.f70349b;
        while (true) {
            try {
                boolean z2 = true;
                if (c19092l.f70350c - c19092l.f70349b < i2) {
                    c19092l.m78014c(i4);
                    return true;
                }
                if (i >= 3) {
                    iM78018g = c19092l.m78008a();
                    jM78018g = c19092l.m78017f();
                    iM78021j = c19092l.m78021j();
                } else {
                    iM78018g = c19092l.m78018g();
                    jM78018g = c19092l.m78018g();
                    iM78021j = 0;
                }
                if (iM78018g == 0 && jM78018g == 0 && iM78021j == 0) {
                    c19092l.m78014c(i4);
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & jM78018g) != 0) {
                        c19092l.m78014c(i4);
                        return false;
                    }
                    jM78018g = (((jM78018g >> 24) & 255) << 21) | (jM78018g & 255) | (((jM78018g >> 8) & 255) << 7) | (((jM78018g >> 16) & 255) << 14);
                }
                if (i == 4) {
                    i3 = (iM78021j & 64) != 0 ? 1 : 0;
                    if ((iM78021j & 1) == 0) {
                        z2 = false;
                    }
                } else if (i == 3) {
                    i3 = (iM78021j & 32) != 0 ? 1 : 0;
                    if ((iM78021j & 128) == 0) {
                    }
                } else {
                    i3 = 0;
                    z2 = false;
                }
                if (z2) {
                    i3 += 4;
                }
                if (jM78018g < i3) {
                    c19092l.m78014c(i4);
                    return false;
                }
                int i5 = c19092l.f70350c;
                int i6 = c19092l.f70349b;
                if (i5 - i6 < jM78018g) {
                    c19092l.m78014c(i4);
                    return false;
                }
                c19092l.m78014c(i6 + ((int) jM78018g));
            } catch (Throwable th) {
                c19092l.m78014c(i4);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C18374f m77372a(C19092l c19092l, int i, int i2, boolean z, int i3) {
        int i4 = c19092l.f70349b;
        int iM77369a = m77369a(i4, c19092l.f70348a);
        String str = new String(c19092l.f70348a, i4, iM77369a - i4, "ISO-8859-1");
        c19092l.m78014c(iM77369a + 1);
        int iM78008a = c19092l.m78008a();
        int iM78008a2 = c19092l.m78008a();
        long jM78017f = c19092l.m78017f();
        long j = jM78017f == 4294967295L ? -1L : jM78017f;
        long jM78017f2 = c19092l.m78017f();
        long j2 = jM78017f2 == 4294967295L ? -1L : jM78017f2;
        ArrayList arrayList = new ArrayList();
        int i5 = i4 + i;
        while (c19092l.f70349b < i5) {
            AbstractC18383o abstractC18383oM77374a = m77374a(i2, i3, c19092l, z);
            if (abstractC18383oM77374a != null) {
                arrayList.add(abstractC18383oM77374a);
            }
        }
        AbstractC18383o[] abstractC18383oArr = new AbstractC18383o[arrayList.size()];
        arrayList.toArray(abstractC18383oArr);
        return new C18374f(str, iM78008a, iM78008a2, j, j2, abstractC18383oArr);
    }

    /* JADX INFO: renamed from: b */
    public static C18391w m77380b(int i, C19092l c19092l, String str) {
        byte[] bArr = new byte[i];
        c19092l.m78010a(bArr, 0, i);
        return new C18391w(str, null, new String(bArr, 0, m77369a(0, bArr), "ISO-8859-1"));
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01bb A[Catch: all -> 0x010e, UnsupportedEncodingException -> 0x01ec, TryCatch #0 {UnsupportedEncodingException -> 0x01ec, blocks: (B:83:0x0108, B:151:0x01cd, B:87:0x0113, B:94:0x0129, B:96:0x0131, B:104:0x014b, B:113:0x0163, B:126:0x0182, B:135:0x0196, B:141:0x01a5, B:148:0x01b6, B:149:0x01bb), top: B:161:0x00fe, outer: #1 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC18383o m77374a(int i, int i2, C19092l c19092l, boolean z) {
        int iM78018g;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        AbstractC18383o c18372d;
        int iM78016e = c19092l.m78016e();
        int iM78016e2 = c19092l.m78016e();
        int iM78016e3 = c19092l.m78016e();
        int iM78016e4 = i >= 3 ? c19092l.m78016e() : 0;
        if (i == 4) {
            iM78018g = c19092l.m78019h();
            if (!z) {
                iM78018g = (((iM78018g >> 24) & 255) << 21) | (iM78018g & 255) | (((iM78018g >> 8) & 255) << 7) | (((iM78018g >> 16) & 255) << 14);
            }
        } else if (i == 3) {
            iM78018g = c19092l.m78019h();
        } else {
            iM78018g = c19092l.m78018g();
        }
        int iM78021j = i >= 3 ? c19092l.m78021j() : 0;
        if (iM78016e == 0 && iM78016e2 == 0 && iM78016e3 == 0 && iM78016e4 == 0 && iM78018g == 0 && iM78021j == 0) {
            c19092l.m78014c(c19092l.f70350c);
            return null;
        }
        int i3 = c19092l.f70349b;
        int i4 = i3 + iM78018g;
        if (i4 > c19092l.f70350c) {
            Log.w("Id3Decoder", "Frame size exceeds remaining tag data");
            c19092l.m78014c(c19092l.f70350c);
            return null;
        }
        if (i == 3) {
            z3 = (iM78021j & 128) != 0;
            boolean z7 = (iM78021j & 64) != 0;
            z2 = (iM78021j & 32) != 0;
            z5 = z7;
            z6 = false;
            z4 = z3;
        } else if (i == 4) {
            boolean z8 = (iM78021j & 64) != 0;
            boolean z9 = (iM78021j & 8) != 0;
            z5 = (iM78021j & 4) != 0;
            z6 = (iM78021j & 2) != 0;
            if ((iM78021j & 1) != 0) {
                z2 = z8;
                z3 = z9;
                z4 = true;
            } else {
                z2 = z8;
                z3 = z9;
                z4 = false;
            }
        } else {
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
        }
        if (!z3 && !z5) {
            if (z2) {
                iM78018g--;
                c19092l.m78014c(i3 + 1);
            }
            if (z4) {
                iM78018g -= 4;
                c19092l.m78014c(c19092l.f70349b + 4);
            }
            if (z6) {
                iM78018g = m77386f(iM78018g, c19092l);
            }
            try {
                try {
                    if (iM78016e == 84 && iM78016e2 == 88 && iM78016e3 == 88 && (i == 2 || iM78016e4 == 88)) {
                        c18372d = m77384d(iM78018g, c19092l);
                    } else if (iM78016e == 84) {
                        c18372d = m77375a(iM78018g, c19092l, m77376a(i, iM78016e, iM78016e2, iM78016e3, iM78016e4));
                    } else if (iM78016e == 87 && iM78016e2 == 88 && iM78016e3 == 88 && (i == 2 || iM78016e4 == 88)) {
                        c18372d = m77385e(iM78018g, c19092l);
                    } else if (iM78016e == 87) {
                        c18372d = m77380b(iM78018g, c19092l, m77376a(i, iM78016e, iM78016e2, iM78016e3, iM78016e4));
                    } else if (iM78016e == 80 && iM78016e2 == 82 && iM78016e3 == 73 && iM78016e4 == 86) {
                        c18372d = m77383c(iM78018g, c19092l);
                    } else if (iM78016e == 71 && iM78016e2 == 69 && iM78016e3 == 79 && (iM78016e4 == 66 || i == 2)) {
                        c18372d = m77379b(iM78018g, c19092l);
                    } else if (i == 2) {
                        if (iM78016e == 80 && iM78016e2 == 73 && iM78016e3 == 67) {
                            c18372d = m77371a(c19092l, iM78018g, i);
                        }
                        if (iM78016e != 67 && iM78016e2 == 79 && iM78016e3 == 77 && (iM78016e4 == 77 || i == 2)) {
                            c18372d = m77373a(iM78018g, c19092l);
                        } else if (iM78016e != 67 && iM78016e2 == 72 && iM78016e3 == 65 && iM78016e4 == 80) {
                            c18372d = m77372a(c19092l, iM78018g, i, z, i2);
                        } else if (iM78016e != 67 && iM78016e2 == 84 && iM78016e3 == 79 && iM78016e4 == 67) {
                            c18372d = m77378b(c19092l, iM78018g, i, z, i2);
                        } else {
                            String strM77376a = m77376a(i, iM78016e, iM78016e2, iM78016e3, iM78016e4);
                            byte[] bArr = new byte[iM78018g];
                            c19092l.m78010a(bArr, 0, iM78018g);
                            c18372d = new C18372d(strM77376a, bArr);
                        }
                    } else if (iM78016e == 65 && iM78016e2 == 80 && iM78016e3 == 73 && iM78016e4 == 67) {
                        c18372d = m77371a(c19092l, iM78018g, i);
                    } else if (iM78016e != 67) {
                        if (iM78016e != 67) {
                            if (iM78016e != 67) {
                                String strM77376a2 = m77376a(i, iM78016e, iM78016e2, iM78016e3, iM78016e4);
                                byte[] bArr2 = new byte[iM78018g];
                                c19092l.m78010a(bArr2, 0, iM78018g);
                                c18372d = new C18372d(strM77376a2, bArr2);
                            }
                        }
                    }
                    if (c18372d == null) {
                        Log.w("Id3Decoder", "Failed to decode frame: id=" + m77376a(i, iM78016e, iM78016e2, iM78016e3, iM78016e4) + ", frameSize=" + iM78018g);
                    }
                    c19092l.m78014c(i4);
                    return c18372d;
                } catch (UnsupportedEncodingException unused) {
                    Log.w("Id3Decoder", "Unsupported character encoding");
                    c19092l.m78014c(i4);
                    return null;
                }
            } catch (Throwable th) {
                c19092l.m78014c(i4);
                throw th;
            }
        }
        Log.w("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
        c19092l.m78014c(i4);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static C18380l m77379b(int i, C19092l c19092l) {
        byte[] bArrCopyOfRange;
        int iM78016e = c19092l.m78016e();
        String strM77381b = m77381b(iM78016e);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c19092l.m78010a(bArr, 0, i2);
        int iM77369a = m77369a(0, bArr);
        String str = new String(bArr, 0, iM77369a, "ISO-8859-1");
        int i3 = iM77369a + 1;
        int iM77370a = m77370a(bArr, i3, iM78016e);
        String strM77377a = m77377a(bArr, i3, iM77370a, strM77381b);
        int iM77368a = m77368a(iM78016e) + iM77370a;
        int iM77370a2 = m77370a(bArr, iM77368a, iM78016e);
        String strM77377a2 = m77377a(bArr, iM77368a, iM77370a2, strM77381b);
        int iM77368a2 = m77368a(iM78016e) + iM77370a2;
        if (i2 <= iM77368a2) {
            bArrCopyOfRange = new byte[0];
        } else {
            bArrCopyOfRange = Arrays.copyOfRange(bArr, iM77368a2, i2);
        }
        return new C18380l(str, strM77377a, strM77377a2, bArrCopyOfRange);
    }

    /* JADX INFO: renamed from: b */
    public static String m77381b(int i) {
        if (i == 1) {
            return "UTF-16";
        }
        if (i == 2) {
            return "UTF-16BE";
        }
        if (i != 3) {
            return "ISO-8859-1";
        }
        return "UTF-8";
    }

    /* JADX INFO: renamed from: a */
    public static C18389u m77375a(int i, C19092l c19092l, String str) {
        if (i < 1) {
            return null;
        }
        int iM78016e = c19092l.m78016e();
        String strM77381b = m77381b(iM78016e);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c19092l.m78010a(bArr, 0, i2);
        return new C18389u(str, null, new String(bArr, 0, m77370a(bArr, 0, iM78016e), strM77381b));
    }

    /* JADX INFO: renamed from: a */
    public static C18370b m77371a(C19092l c19092l, int i, int i2) {
        int iM77369a;
        String lowerCase;
        byte[] bArrCopyOfRange;
        int iM78016e = c19092l.m78016e();
        String strM77381b = m77381b(iM78016e);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        c19092l.m78010a(bArr, 0, i3);
        if (i2 == 2) {
            lowerCase = "image/" + new String(bArr, 0, 3, "ISO-8859-1").toLowerCase(Locale.US);
            if (AIMFileMimeType.MT_IMAGE_JPG.equals(lowerCase)) {
                lowerCase = "image/jpeg";
            }
            iM77369a = 2;
        } else {
            iM77369a = m77369a(0, bArr);
            lowerCase = new String(bArr, 0, iM77369a, "ISO-8859-1").toLowerCase(Locale.US);
            if (lowerCase.indexOf(47) == -1) {
                lowerCase = "image/".concat(lowerCase);
            }
        }
        int i4 = bArr[iM77369a + 1] & 255;
        int i5 = iM77369a + 2;
        int iM77370a = m77370a(bArr, i5, iM78016e);
        String str = new String(bArr, i5, iM77370a - i5, strM77381b);
        int iM77368a = m77368a(iM78016e) + iM77370a;
        if (i3 <= iM77368a) {
            bArrCopyOfRange = new byte[0];
        } else {
            bArrCopyOfRange = Arrays.copyOfRange(bArr, iM77368a, i3);
        }
        return new C18370b(lowerCase, str, i4, bArrCopyOfRange);
    }

    /* JADX INFO: renamed from: a */
    public static C18378j m77373a(int i, C19092l c19092l) {
        if (i < 4) {
            return null;
        }
        int iM78016e = c19092l.m78016e();
        String strM77381b = m77381b(iM78016e);
        byte[] bArr = new byte[3];
        c19092l.m78010a(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        c19092l.m78010a(bArr2, 0, i2);
        int iM77370a = m77370a(bArr2, 0, iM78016e);
        String str2 = new String(bArr2, 0, iM77370a, strM77381b);
        int iM77368a = m77368a(iM78016e) + iM77370a;
        return new C18378j(str, str2, m77377a(bArr2, iM77368a, m77370a(bArr2, iM77368a, iM78016e), strM77381b));
    }

    /* JADX INFO: renamed from: a */
    public static String m77376a(int i, int i2, int i3, int i4, int i5) {
        if (i == 2) {
            return String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }
        return String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* JADX INFO: renamed from: a */
    public static int m77370a(byte[] bArr, int i, int i2) {
        int iM77369a = m77369a(i, bArr);
        if (i2 == 0 || i2 == 3) {
            return iM77369a;
        }
        while (iM77369a < bArr.length - 1) {
            if (iM77369a % 2 == 0 && bArr[iM77369a + 1] == 0) {
                return iM77369a;
            }
            iM77369a = m77369a(iM77369a + 1, bArr);
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: a */
    public static int m77369a(int i, byte[] bArr) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: a */
    public static String m77377a(byte[] bArr, int i, int i2, String str) {
        if (i2 > i && i2 <= bArr.length) {
            return new String(bArr, i, i2 - i, str);
        }
        return "";
    }
}
