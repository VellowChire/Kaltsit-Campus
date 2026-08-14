package com.smartdigimkt.p1405s4;

import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: com.smartdigimkt.s4.q */
/* JADX INFO: loaded from: classes6.dex */
public final class C18889q {

    /* JADX INFO: renamed from: a */
    public char[] f68940a = null;

    /* JADX INFO: renamed from: b */
    public byte[] f68941b;

    /* JADX INFO: renamed from: c */
    public int f68942c;

    public C18889q(int i, byte[] bArr) {
        this.f68941b = bArr;
        this.f68942c = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m77681a(byte b) {
        byte[] bArr = this.f68941b;
        int i = this.f68942c;
        this.f68942c = i + 1;
        bArr[i] = b;
    }

    /* JADX INFO: renamed from: b */
    public final void m77684b(int i, int i2) {
        byte[] bArr = this.f68941b;
        bArr[i] = (byte) i2;
        bArr[i + 1] = (byte) (i2 >> 8);
        bArr[i + 2] = (byte) (i2 >> 16);
        bArr[i + 3] = (byte) (i2 >> 24);
    }

    /* JADX INFO: renamed from: c */
    public final String m77686c(int i) {
        if (i < 0) {
            return null;
        }
        if (i == 0) {
            return "";
        }
        String str = i > 2048 ? new String(this.f68941b, this.f68942c, i, StandardCharsets.UTF_8) : m77680a(this.f68941b, this.f68942c, i);
        this.f68942c += i;
        return str;
    }

    /* JADX INFO: renamed from: a */
    public final int m77677a() {
        byte[] bArr = this.f68941b;
        int i = this.f68942c;
        int i2 = ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
        int i3 = i + 3;
        int i4 = i2 | ((bArr[i + 2] & 255) << 16);
        this.f68942c = i + 4;
        return (bArr[i3] << 24) | i4;
    }

    /* JADX INFO: renamed from: a */
    public final void m77682a(int i, long j) {
        byte[] bArr = this.f68941b;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
    }

    /* JADX INFO: renamed from: b */
    public final String m77683b(int i) {
        return m77686c(i);
    }

    /* JADX INFO: renamed from: b */
    public final void m77685b(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        byte[] bArr = this.f68941b;
        int i = this.f68942c;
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
            } else if (cCharAt >= 55296 && cCharAt <= 57343) {
                i2 += 2;
                int iCharAt = ((cCharAt << '\n') + str.charAt(i3)) - 56613888;
                bArr[i] = (byte) ((iCharAt >>> 18) | 240);
                bArr[i + 1] = (byte) (((iCharAt >>> 12) & 63) | 128);
                int i5 = i + 3;
                bArr[i + 2] = (byte) (((iCharAt >>> 6) & 63) | 128);
                i += 4;
                bArr[i5] = (byte) ((iCharAt & 63) | 128);
            } else {
                bArr[i] = (byte) ((cCharAt >>> '\f') | 224);
                int i6 = i + 2;
                bArr[i + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                i += 3;
                bArr[i6] = (byte) ((cCharAt & '?') | 128);
            }
            i2 = i3;
        }
        this.f68942c = i;
    }

    /* JADX INFO: renamed from: a */
    public final long m77678a(int i) {
        byte[] bArr = this.f68941b;
        int i2 = i + 6;
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i2]) & 255) << 48) | (((long) bArr[i + 7]) << 56);
    }

    /* JADX INFO: renamed from: a */
    public static int m77676a(String str) {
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

    /* JADX INFO: renamed from: a */
    public final synchronized String m77680a(byte[] bArr, int i, int i2) {
        char[] cArr;
        int i3;
        int i4;
        try {
            cArr = this.f68940a;
            if (cArr == null) {
                if (i2 <= 256) {
                    cArr = new char[256];
                } else {
                    cArr = new char[2048];
                }
                this.f68940a = cArr;
            } else if (cArr.length < i2) {
                cArr = new char[2048];
                this.f68940a = cArr;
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
                        if (b >= -62 && b2 <= -65) {
                            i4 = i3 + 1;
                            cArr[i3] = (char) ((b2 & InterfaceC5106c.f17082c) | ((b & 31) << 6));
                        } else {
                            throw new IllegalArgumentException("Invalid String");
                        }
                    } else if (b < -16) {
                        int i7 = i + 2;
                        byte b3 = bArr[i6];
                        i += 3;
                        byte b4 = bArr[i7];
                        if ((b != -32 || b3 >= -96) && ((b != -19 || b3 < -96) && b3 <= -65 && b4 <= -65)) {
                            i4 = i3 + 1;
                            cArr[i3] = (char) (((b3 & InterfaceC5106c.f17082c) << 6) | ((b & 15) << 12) | (b4 & InterfaceC5106c.f17082c));
                        } else {
                            throw new IllegalArgumentException("Invalid String");
                        }
                    } else {
                        byte b5 = bArr[i6];
                        int i8 = i + 3;
                        byte b6 = bArr[i + 2];
                        i += 4;
                        byte b7 = bArr[i8];
                        if (b5 <= -65) {
                            if ((((b5 + 112) + (b << 28)) >> 30) == 0 && b6 <= -65 && b7 <= -65) {
                                int i9 = ((b5 & InterfaceC5106c.f17082c) << 12) | ((b & 7) << 18) | ((b6 & InterfaceC5106c.f17082c) << 6) | (b7 & InterfaceC5106c.f17082c);
                                int i10 = i3 + 1;
                                cArr[i3] = (char) ((i9 >>> 10) + 55232);
                                i3 += 2;
                                cArr[i10] = (char) ((i9 & 1023) + 56320);
                            }
                        }
                        throw new IllegalArgumentException("Invalid String");
                    }
                    i3 = i4;
                }
            }
            if (i <= i5) {
            } else {
                throw new IllegalArgumentException("Invalid String");
            }
        } catch (Throwable th) {
            throw th;
        }
        return new String(cArr, 0, i3);
    }

    /* JADX INFO: renamed from: a */
    public final long m77679a(int i, int i2) {
        long jM77678a = 0;
        if (i2 <= 0) {
            return 0L;
        }
        int i3 = i2 >> 3;
        int i4 = i2 & 7;
        int i5 = 0;
        int i6 = i;
        for (int i7 = 0; i7 < i3; i7++) {
            jM77678a ^= m77678a(i6);
            i6 += 8;
        }
        int i8 = i4 << 3;
        while (i5 < i8) {
            jM77678a ^= (((long) this.f68941b[i6]) & 255) << i5;
            i5 += 8;
            i6++;
        }
        int i9 = (i & 7) << 3;
        return (jM77678a >>> (64 - i9)) | (jM77678a << i9);
    }
}
