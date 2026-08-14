package com.anythink.core.common.p186s.p187a;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.anythink.core.common.p186s.p187a.p188a.InterfaceC5102a;
import com.mxchip.nordicscanner.ScanResult;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: renamed from: com.anythink.core.common.s.a.f */
/* JADX INFO: loaded from: classes2.dex */
final class C5109f {

    /* JADX INFO: renamed from: c */
    private static final int f17097c = 2048;

    /* JADX INFO: renamed from: d */
    private static final String f17098d = "Invalid String";

    /* JADX INFO: renamed from: a */
    public byte[] f17099a;

    /* JADX INFO: renamed from: b */
    public int f17100b;

    /* JADX INFO: renamed from: e */
    private char[] f17101e;

    /* JADX INFO: renamed from: f */
    private static int m13715f(int i) {
        if ((i >> 7) == 0) {
            return 1;
        }
        if ((i >> 14) == 0) {
            return 2;
        }
        if ((i >> 21) == 0) {
            return 3;
        }
        return (i >> 28) == 0 ? 4 : 5;
    }

    public C5109f(int i) {
        this(new byte[i], 0);
    }

    public C5109f(byte[] bArr) {
        this(bArr, 0);
    }

    public C5109f(byte[] bArr, int i) {
        this.f17101e = null;
        this.f17099a = bArr;
        this.f17100b = i;
    }

    /* JADX INFO: renamed from: a */
    public final byte m13718a() {
        byte[] bArr = this.f17099a;
        int i = this.f17100b;
        this.f17100b = i + 1;
        return bArr[i];
    }

    /* JADX INFO: renamed from: a */
    public final void m13723a(byte b) {
        byte[] bArr = this.f17099a;
        int i = this.f17100b;
        this.f17100b = i + 1;
        bArr[i] = b;
    }

    /* JADX INFO: renamed from: b */
    public final short m13732b() {
        byte[] bArr = this.f17099a;
        int i = this.f17100b;
        int i2 = i + 1;
        int i3 = bArr[i] & 255;
        this.f17100b = i + 2;
        return (short) ((bArr[i2] << 8) | i3);
    }

    /* JADX INFO: renamed from: a */
    public final void m13728a(short s) {
        byte[] bArr = this.f17099a;
        int i = this.f17100b;
        bArr[i] = (byte) s;
        this.f17100b = i + 2;
        bArr[i + 1] = (byte) (s >> 8);
    }

    /* JADX INFO: renamed from: a */
    public final int m13719a(int i) {
        byte[] bArr = this.f17099a;
        int i2 = ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
        return (bArr[i + 3] << 24) | i2 | ((bArr[i + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: c */
    public final int m13734c() {
        byte[] bArr = this.f17099a;
        int i = this.f17100b;
        int i2 = ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
        int i3 = i + 3;
        int i4 = i2 | ((bArr[i + 2] & 255) << 16);
        this.f17100b = i + 4;
        return (bArr[i3] << 24) | i4;
    }

    /* JADX INFO: renamed from: a */
    public final int m13720a(InterfaceC5102a interfaceC5102a) {
        return interfaceC5102a != null ? interfaceC5102a.m13691d() : m13734c();
    }

    /* JADX INFO: renamed from: b */
    public final void m13733b(int i) {
        byte[] bArr = this.f17099a;
        int i2 = this.f17100b;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        this.f17100b = i2 + 4;
        bArr[i2 + 3] = (byte) (i >> 24);
    }

    /* JADX INFO: renamed from: a */
    public final void m13724a(int i, int i2) {
        byte[] bArr = this.f17099a;
        bArr[i] = (byte) i2;
        bArr[i + 1] = (byte) (i2 >> 8);
        bArr[i + 2] = (byte) (i2 >> 16);
        bArr[i + 3] = (byte) (i2 >> 24);
    }

    /* JADX INFO: renamed from: e */
    private int m13713e() {
        byte[] bArr = this.f17099a;
        int i = this.f17100b;
        int i2 = i + 1;
        this.f17100b = i2;
        byte b = bArr[i];
        if ((b >> 7) == 0) {
            return b;
        }
        int i3 = b & ByteCompanionObject.MAX_VALUE;
        int i4 = i + 2;
        this.f17100b = i4;
        int i5 = (bArr[i2] << 7) | i3;
        if ((i5 >> 14) == 0) {
            return i5;
        }
        int i6 = i + 3;
        this.f17100b = i6;
        int i7 = (i5 & 16383) | (bArr[i4] << 14);
        if ((i7 >> 21) == 0) {
            return i7;
        }
        int i8 = i + 4;
        this.f17100b = i8;
        int i9 = (i7 & 2097151) | (bArr[i6] << 21);
        if ((i9 >> 28) == 0) {
            return i9;
        }
        this.f17100b = i + 5;
        return (bArr[i8] << 28) | (i9 & 268435455);
    }

    /* JADX INFO: renamed from: c */
    private int m13710c(int i, int i2) {
        while ((i2 & C3734a.f5361g) != 0) {
            this.f17099a[i] = (byte) ((i2 & ScanResult.TX_POWER_NOT_PRESENT) | 128);
            i2 >>>= 7;
            i++;
        }
        int i3 = i + 1;
        this.f17099a[i] = (byte) i2;
        return i3;
    }

    /* JADX INFO: renamed from: e */
    private void m13714e(int i) {
        int i2 = this.f17100b;
        while ((i & C3734a.f5361g) != 0) {
            this.f17099a[i2] = (byte) ((i & ScanResult.TX_POWER_NOT_PRESENT) | 128);
            i >>>= 7;
            i2++;
        }
        this.f17099a[i2] = (byte) i;
        this.f17100b = i2 + 1;
    }

    /* JADX INFO: renamed from: a */
    public final void m13725a(int i, long j) {
        byte[] bArr = this.f17099a;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
    }

    /* JADX INFO: renamed from: a */
    public final void m13726a(long j) {
        m13725a(this.f17100b, j);
        this.f17100b += 8;
    }

    /* JADX INFO: renamed from: c */
    public final long m13735c(int i) {
        byte[] bArr = this.f17099a;
        int i2 = i + 6;
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i2]) & 255) << 48) | (((long) bArr[i + 7]) << 56);
    }

    /* JADX INFO: renamed from: d */
    public final long m13736d() {
        long jM13735c = m13735c(this.f17100b);
        this.f17100b += 8;
        return jM13735c;
    }

    /* JADX INFO: renamed from: b */
    public final long m13731b(InterfaceC5102a interfaceC5102a) {
        return interfaceC5102a != null ? interfaceC5102a.m13693f() : m13736d();
    }

    /* JADX INFO: renamed from: c */
    private float m13709c(InterfaceC5102a interfaceC5102a) {
        return Float.intBitsToFloat(m13720a(interfaceC5102a));
    }

    /* JADX INFO: renamed from: d */
    private double m13712d(InterfaceC5102a interfaceC5102a) {
        return Double.longBitsToDouble(m13731b(interfaceC5102a));
    }

    /* JADX INFO: renamed from: g */
    private byte[] m13716g(int i) {
        byte[] bArr = new byte[i];
        System.arraycopy(this.f17099a, this.f17100b, bArr, 0, i);
        this.f17100b += i;
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m13729a(byte[] bArr) {
        int length = bArr.length;
        if (length > 0) {
            System.arraycopy(bArr, 0, this.f17099a, this.f17100b, length);
            this.f17100b += length;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m13721a(InterfaceC5102a interfaceC5102a, int i) {
        String str;
        if (interfaceC5102a == null || i <= 0) {
            return m13737d(i);
        }
        byte[] bArr = this.f17099a;
        int i2 = this.f17100b;
        Arrays.copyOfRange(bArr, i2, i2 + i);
        byte[] bArrM13689b = interfaceC5102a.m13689b();
        if (bArrM13689b == null) {
            str = null;
        } else {
            str = bArrM13689b.length > 2048 ? new String(bArrM13689b, StandardCharsets.UTF_8) : m13722a(bArrM13689b, 0, bArrM13689b.length);
        }
        this.f17100b += i;
        return str;
    }

    /* JADX INFO: renamed from: d */
    public final String m13737d(int i) {
        if (i < 0) {
            return null;
        }
        if (i == 0) {
            return "";
        }
        String str = i > 2048 ? new String(this.f17099a, this.f17100b, i, StandardCharsets.UTF_8) : m13722a(this.f17099a, this.f17100b, i);
        this.f17100b += i;
        return str;
    }

    /* JADX INFO: renamed from: a */
    public final void m13727a(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        byte[] bArr = this.f17099a;
        int i = this.f17100b;
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                bArr[i] = (byte) cCharAt;
                i++;
            } else if (cCharAt < 2048) {
                int i4 = i + 1;
                bArr[i] = (byte) ((cCharAt >>> 6) | 192);
                i += 2;
                bArr[i4] = (byte) ((cCharAt & '?') | 128);
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                bArr[i] = (byte) ((cCharAt >>> '\f') | 224);
                int i5 = i + 2;
                bArr[i + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                i += 3;
                bArr[i5] = (byte) ((cCharAt & '?') | 128);
            } else {
                i2 += 2;
                int iCharAt = ((cCharAt << '\n') + str.charAt(i3)) - 56613888;
                bArr[i] = (byte) ((iCharAt >>> 18) | 240);
                bArr[i + 1] = (byte) (((iCharAt >>> 12) & 63) | 128);
                int i6 = i + 3;
                bArr[i + 2] = (byte) (((iCharAt >>> 6) & 63) | 128);
                i += 4;
                bArr[i6] = (byte) ((iCharAt & 63) | 128);
            }
            i2 = i3;
        }
        this.f17100b = i;
    }

    /* JADX INFO: renamed from: b */
    public static int m13707b(String str) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                i2++;
            } else if (cCharAt < 2048) {
                i2 += 2;
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                i2 += 3;
            } else {
                i += 2;
                i2 += 4;
            }
            i = i3;
        }
        return i2;
    }

    /* JADX INFO: renamed from: h */
    private char[] m13717h(int i) {
        char[] cArr;
        char[] cArr2 = this.f17101e;
        if (cArr2 == null) {
            if (i <= 256) {
                cArr = new char[256];
            } else {
                cArr = new char[2048];
            }
            char[] cArr3 = cArr;
            this.f17101e = cArr3;
            return cArr3;
        }
        if (cArr2.length >= i) {
            return cArr2;
        }
        char[] cArr4 = new char[2048];
        this.f17101e = cArr4;
        return cArr4;
    }

    /* JADX INFO: renamed from: c */
    private void m13711c(String str) {
        byte[] bArr = this.f17099a;
        int i = this.f17100b;
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                bArr[i] = (byte) cCharAt;
                i++;
            } else if (cCharAt < 2048) {
                int i4 = i + 1;
                bArr[i] = (byte) ((cCharAt >>> 6) | 192);
                i += 2;
                bArr[i4] = (byte) ((cCharAt & '?') | 128);
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                bArr[i] = (byte) ((cCharAt >>> '\f') | 224);
                int i5 = i + 2;
                bArr[i + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                i += 3;
                bArr[i5] = (byte) ((cCharAt & '?') | 128);
            } else {
                i2 += 2;
                int iCharAt = ((cCharAt << '\n') + str.charAt(i3)) - 56613888;
                bArr[i] = (byte) ((iCharAt >>> 18) | 240);
                bArr[i + 1] = (byte) (((iCharAt >>> 12) & 63) | 128);
                int i6 = i + 3;
                bArr[i + 2] = (byte) (((iCharAt >>> 6) & 63) | 128);
                i += 4;
                bArr[i6] = (byte) ((iCharAt & 63) | 128);
            }
            i2 = i3;
        }
        this.f17100b = i;
    }

    /* JADX INFO: renamed from: b */
    public final long m13730b(int i, int i2) {
        long jM13735c = 0;
        if (i2 <= 0) {
            return 0L;
        }
        int i3 = i2 >> 3;
        int i4 = i2 & 7;
        int i5 = 0;
        int i6 = i;
        for (int i7 = 0; i7 < i3; i7++) {
            jM13735c ^= m13735c(i6);
            i6 += 8;
        }
        int i8 = i4 << 3;
        while (i5 < i8) {
            jM13735c ^= (((long) this.f17099a[i6]) & 255) << i5;
            i5 += 8;
            i6++;
        }
        int i9 = (i & 7) << 3;
        return (jM13735c >>> (64 - i9)) | (jM13735c << i9);
    }

    /* JADX INFO: renamed from: b */
    private byte[] m13708b(InterfaceC5102a interfaceC5102a, int i) {
        byte[] bArr = new byte[i];
        System.arraycopy(this.f17099a, this.f17100b, bArr, 0, i);
        this.f17100b += i;
        return interfaceC5102a != null ? interfaceC5102a.m13689b() : bArr;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized String m13722a(byte[] bArr, int i, int i2) {
        char[] cArr;
        int i3;
        int i4;
        try {
            cArr = this.f17101e;
            if (cArr == null) {
                if (i2 <= 256) {
                    cArr = new char[256];
                } else {
                    cArr = new char[2048];
                }
                this.f17101e = cArr;
            } else if (cArr.length < i2) {
                cArr = new char[2048];
                this.f17101e = cArr;
            }
            int i5 = i2 + i;
            i3 = 0;
            while (i < i5) {
                int i6 = i + 1;
                byte b = bArr[i];
                if (b > 0) {
                    cArr[i3] = (char) b;
                    i3++;
                    i = i6;
                } else {
                    if (b < -32) {
                        i += 2;
                        byte b2 = bArr[i6];
                        if (b < -62 || b2 > -65) {
                            throw new IllegalArgumentException(f17098d);
                        }
                        i4 = i3 + 1;
                        cArr[i3] = (char) ((b2 & InterfaceC5106c.f17082c) | ((b & 31) << 6));
                    } else if (b < -16) {
                        int i7 = i + 2;
                        byte b3 = bArr[i6];
                        i += 3;
                        byte b4 = bArr[i7];
                        if ((b == -32 && b3 < -96) || ((b == -19 && b3 >= -96) || b3 > -65 || b4 > -65)) {
                            throw new IllegalArgumentException(f17098d);
                        }
                        i4 = i3 + 1;
                        cArr[i3] = (char) (((b3 & InterfaceC5106c.f17082c) << 6) | ((b & 15) << 12) | (b4 & InterfaceC5106c.f17082c));
                    } else {
                        byte b5 = bArr[i6];
                        int i8 = i + 3;
                        byte b6 = bArr[i + 2];
                        i += 4;
                        byte b7 = bArr[i8];
                        if (b5 > -65 || (((b << 28) + (b5 + 112)) >> 30) != 0 || b6 > -65 || b7 > -65) {
                            throw new IllegalArgumentException(f17098d);
                        }
                        int i9 = ((b5 & InterfaceC5106c.f17082c) << 12) | ((b & 7) << 18) | ((b6 & InterfaceC5106c.f17082c) << 6) | (b7 & InterfaceC5106c.f17082c);
                        int i10 = i3 + 1;
                        cArr[i3] = (char) ((i9 >>> 10) + 55232);
                        i3 += 2;
                        cArr[i10] = (char) ((i9 & 1023) + 56320);
                    }
                    i3 = i4;
                }
            }
            if (i > i5) {
                throw new IllegalArgumentException(f17098d);
            }
        } catch (Throwable th) {
            throw th;
        }
        return new String(cArr, 0, i3);
    }
}
