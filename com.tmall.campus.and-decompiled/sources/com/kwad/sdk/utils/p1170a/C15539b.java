package com.kwad.sdk.utils.p1170a;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.mxchip.nordicscanner.ScanResult;
import java.nio.charset.Charset;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: renamed from: com.kwad.sdk.utils.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15539b {
    public static final Charset UTF_8 = Charset.forName("UTF-8");
    private char[] brL;
    public byte[] brM;
    public int position;

    /* JADX INFO: renamed from: gh */
    public static int m70682gh(int i) {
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

    public C15539b(int i) {
        this(new byte[i], 0);
    }

    public C15539b(byte[] bArr) {
        this(bArr, 0);
    }

    public C15539b(byte[] bArr, int i) {
        this.brL = null;
        this.brM = bArr;
        this.position = i;
    }

    public final byte get() {
        byte[] bArr = this.brM;
        int i = this.position;
        this.position = i + 1;
        return bArr[i];
    }

    /* JADX INFO: renamed from: e */
    public final void m70695e(byte b) {
        byte[] bArr = this.brM;
        int i = this.position;
        this.position = i + 1;
        bArr[i] = b;
    }

    public final short getShort() {
        byte[] bArr = this.brM;
        int i = this.position;
        int i2 = i + 1;
        int i3 = bArr[i] & 255;
        this.position = i + 2;
        return (short) ((bArr[i2] << 8) | i3);
    }

    /* JADX INFO: renamed from: a */
    public final void m70693a(short s) {
        byte[] bArr = this.brM;
        int i = this.position;
        bArr[i] = (byte) s;
        this.position = i + 2;
        bArr[i + 1] = (byte) (s >> 8);
    }

    public final int getInt() {
        byte[] bArr = this.brM;
        int i = this.position;
        int i2 = ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
        int i3 = i + 3;
        int i4 = i2 | ((bArr[i + 2] & 255) << 16);
        this.position = i + 4;
        return (bArr[i3] << 24) | i4;
    }

    /* JADX INFO: renamed from: gf */
    public final void m70696gf(int i) {
        byte[] bArr = this.brM;
        int i2 = this.position;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        this.position = i2 + 4;
        bArr[i2 + 3] = (byte) (i >> 24);
    }

    /* JADX INFO: renamed from: J */
    public final void m70690J(int i, int i2) {
        byte[] bArr = this.brM;
        bArr[i] = (byte) i2;
        bArr[i + 1] = (byte) (i2 >> 8);
        bArr[i + 2] = (byte) (i2 >> 16);
        bArr[i + 3] = (byte) (i2 >> 24);
    }

    /* JADX INFO: renamed from: Xj */
    public final int m70692Xj() {
        byte[] bArr = this.brM;
        int i = this.position;
        int i2 = i + 1;
        this.position = i2;
        byte b = bArr[i];
        if ((b >> 7) == 0) {
            return b;
        }
        int i3 = b & ByteCompanionObject.MAX_VALUE;
        int i4 = i + 2;
        this.position = i4;
        int i5 = (bArr[i2] << 7) | i3;
        if ((i5 >> 14) == 0) {
            return i5;
        }
        int i6 = i + 3;
        this.position = i6;
        int i7 = (i5 & 16383) | (bArr[i4] << 14);
        if ((i7 >> 21) == 0) {
            return i7;
        }
        int i8 = i + 4;
        this.position = i8;
        int i9 = (i7 & 2097151) | (bArr[i6] << 21);
        if ((i9 >> 28) == 0) {
            return i9;
        }
        this.position = i + 5;
        return (bArr[i8] << 28) | (i9 & 268435455);
    }

    /* JADX INFO: renamed from: K */
    private int m70681K(int i, int i2) {
        while ((i2 & C3734a.f5361g) != 0) {
            this.brM[i] = (byte) ((i2 & ScanResult.TX_POWER_NOT_PRESENT) | 128);
            i2 >>>= 7;
            i++;
        }
        int i3 = i + 1;
        this.brM[i] = (byte) i2;
        return i3;
    }

    /* JADX INFO: renamed from: gg */
    public final void m70697gg(int i) {
        this.position = m70681K(this.position, i);
    }

    /* JADX INFO: renamed from: h */
    public final void m70699h(int i, long j) {
        byte[] bArr = this.brM;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
    }

    /* JADX INFO: renamed from: bg */
    public final void m70694bg(long j) {
        m70699h(this.position, j);
        this.position += 8;
    }

    private long getLong(int i) {
        byte[] bArr = this.brM;
        int i2 = i + 6;
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i2]) & 255) << 48) | (((long) bArr[i + 7]) << 56);
    }

    public final long getLong() {
        long j = getLong(this.position);
        this.position += 8;
        return j;
    }

    public final float getFloat() {
        return Float.intBitsToFloat(getInt());
    }

    public final double getDouble() {
        return Double.longBitsToDouble(getLong());
    }

    public final byte[] getBytes(int i) {
        byte[] bArr = new byte[i];
        System.arraycopy(this.brM, this.position, bArr, 0, i);
        this.position += i;
        return bArr;
    }

    /* JADX INFO: renamed from: p */
    public final void m70701p(byte[] bArr) {
        int length = bArr.length;
        if (length > 0) {
            System.arraycopy(bArr, 0, this.brM, this.position, length);
            this.position += length;
        }
    }

    public final String getString(int i) {
        if (i < 0) {
            return null;
        }
        if (i == 0) {
            return "";
        }
        String strM70684gk = m70684gk(i);
        this.position += i;
        return strM70684gk;
    }

    /* JADX INFO: renamed from: gi */
    public final String m70698gi(int i) {
        if (i < 0) {
            return null;
        }
        if (i == 0) {
            return "";
        }
        String strM70685gl = m70685gl(i);
        this.position += i;
        return strM70685gl;
    }

    /* JADX INFO: renamed from: it */
    public final void m70700it(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        m70687iv(str);
    }

    /* JADX INFO: renamed from: iu */
    public static int m70686iu(String str) {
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

    /* JADX INFO: renamed from: gj */
    private char[] m70683gj(int i) {
        char[] cArr = this.brL;
        if (cArr == null) {
            if (i <= 256) {
                this.brL = new char[256];
            } else {
                this.brL = new char[2048];
            }
        } else if (cArr.length < i) {
            this.brL = new char[2048];
        }
        return this.brL;
    }

    /* JADX INFO: renamed from: gk */
    private String m70684gk(int i) {
        if (i > 2048) {
            return new String(this.brM, this.position, i, UTF_8);
        }
        char[] cArrM70683gj = m70683gj(i);
        byte[] bArr = this.brM;
        int i2 = this.position;
        int i3 = i + i2;
        int i4 = 0;
        while (i2 < i3) {
            int i5 = i2 + 1;
            byte b = bArr[i2];
            if (b > 0) {
                cArrM70683gj[i4] = (char) (b ^ 1);
                i4++;
                i2 = i5;
            } else if (b < -32) {
                i2 += 2;
                cArrM70683gj[i4] = (char) ((bArr[i5] & InterfaceC5106c.f17082c) | ((b & 31) << 6));
                i4++;
            } else if (b < -16) {
                int i6 = i2 + 2;
                i2 += 3;
                cArrM70683gj[i4] = (char) (((bArr[i5] & InterfaceC5106c.f17082c) << 6) | ((b & 15) << 12) | (bArr[i6] & InterfaceC5106c.f17082c));
                i4++;
            } else {
                byte b2 = bArr[i5];
                int i7 = i2 + 3;
                byte b3 = bArr[i2 + 2];
                i2 += 4;
                int i8 = ((b2 & InterfaceC5106c.f17082c) << 12) | ((b & 7) << 18) | ((b3 & InterfaceC5106c.f17082c) << 6) | (bArr[i7] & InterfaceC5106c.f17082c);
                int i9 = i4 + 1;
                cArrM70683gj[i4] = (char) ((i8 >>> 10) + 55232);
                i4 += 2;
                cArrM70683gj[i9] = (char) ((i8 & 1023) + 56320);
            }
        }
        if (i2 > i3) {
            throw new IllegalArgumentException("Invalid String");
        }
        return new String(cArrM70683gj, 0, i4);
    }

    /* JADX INFO: renamed from: gl */
    private String m70685gl(int i) {
        if (i > 2048) {
            return new String(this.brM, this.position, i, UTF_8);
        }
        char[] cArrM70683gj = m70683gj(i);
        byte[] bArr = this.brM;
        int i2 = this.position;
        int i3 = i + i2;
        int i4 = 0;
        while (i2 < i3) {
            int i5 = i2 + 1;
            byte b = bArr[i2];
            if (b > 0) {
                cArrM70683gj[i4] = (char) b;
                i4++;
                i2 = i5;
            } else if (b < -32) {
                i2 += 2;
                cArrM70683gj[i4] = (char) ((bArr[i5] & InterfaceC5106c.f17082c) | ((b & 31) << 6));
                i4++;
            } else if (b < -16) {
                int i6 = i2 + 2;
                i2 += 3;
                cArrM70683gj[i4] = (char) (((bArr[i5] & InterfaceC5106c.f17082c) << 6) | ((b & 15) << 12) | (bArr[i6] & InterfaceC5106c.f17082c));
                i4++;
            } else {
                byte b2 = bArr[i5];
                int i7 = i2 + 3;
                byte b3 = bArr[i2 + 2];
                i2 += 4;
                int i8 = ((b2 & InterfaceC5106c.f17082c) << 12) | ((b & 7) << 18) | ((b3 & InterfaceC5106c.f17082c) << 6) | (bArr[i7] & InterfaceC5106c.f17082c);
                int i9 = i4 + 1;
                cArrM70683gj[i4] = (char) ((i8 >>> 10) + 55232);
                i4 += 2;
                cArrM70683gj[i9] = (char) ((i8 & 1023) + 56320);
            }
        }
        if (i2 > i3) {
            throw new IllegalArgumentException("Invalid String");
        }
        return new String(cArrM70683gj, 0, i4);
    }

    /* JADX INFO: renamed from: j */
    public static String m70689j(byte[] bArr, int i) {
        char[] cArr = new char[bArr.length];
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b > 0) {
                cArr[i3] = (char) (b ^ 1);
                i3++;
                i2 = i4;
            } else if (b < -32) {
                i2 += 2;
                cArr[i3] = (char) ((bArr[i4] & InterfaceC5106c.f17082c) | ((b & 31) << 6));
                i3++;
            } else if (b < -16) {
                int i5 = i2 + 2;
                i2 += 3;
                cArr[i3] = (char) (((bArr[i4] & InterfaceC5106c.f17082c) << 6) | ((b & 15) << 12) | (bArr[i5] & InterfaceC5106c.f17082c));
                i3++;
            } else {
                byte b2 = bArr[i4];
                int i6 = i2 + 3;
                byte b3 = bArr[i2 + 2];
                i2 += 4;
                int i7 = ((b2 & InterfaceC5106c.f17082c) << 12) | ((b & 7) << 18) | ((b3 & InterfaceC5106c.f17082c) << 6) | (bArr[i6] & InterfaceC5106c.f17082c);
                int i8 = i3 + 1;
                cArr[i3] = (char) ((i7 >>> 10) + 55232);
                i3 += 2;
                cArr[i8] = (char) ((i7 & 1023) + 56320);
            }
        }
        if (i2 > i) {
            throw new IllegalArgumentException("Invalid String");
        }
        return new String(cArr, 0, i3);
    }

    /* JADX INFO: renamed from: iv */
    private void m70687iv(String str) {
        byte[] bArr = this.brM;
        int i = this.position;
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                bArr[i] = (byte) (cCharAt ^ 1);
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
        this.position = i;
    }

    /* JADX INFO: renamed from: iw */
    public static byte[] m70688iw(String str) {
        byte[] bArr = new byte[m70686iu(str)];
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                bArr[i2] = (byte) (cCharAt ^ 1);
                i2++;
            } else if (cCharAt < 2048) {
                int i4 = i2 + 1;
                bArr[i2] = (byte) ((cCharAt >>> 6) | 192);
                i2 += 2;
                bArr[i4] = (byte) ((cCharAt & '?') | 128);
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                bArr[i2] = (byte) ((cCharAt >>> '\f') | 224);
                int i5 = i2 + 2;
                bArr[i2 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                i2 += 3;
                bArr[i5] = (byte) ((cCharAt & '?') | 128);
            } else {
                i += 2;
                int iCharAt = ((cCharAt << '\n') + str.charAt(i3)) - 56613888;
                bArr[i2] = (byte) ((iCharAt >>> 18) | 240);
                bArr[i2 + 1] = (byte) (((iCharAt >>> 12) & 63) | 128);
                int i6 = i2 + 3;
                bArr[i2 + 2] = (byte) (((iCharAt >>> 6) & 63) | 128);
                i2 += 4;
                bArr[i6] = (byte) ((iCharAt & 63) | 128);
            }
            i = i3;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: L */
    public final long m70691L(int i, int i2) {
        long j = 0;
        if (i2 <= 0) {
            return 0L;
        }
        int i3 = i2 >> 3;
        int i4 = i2 & 7;
        int i5 = 0;
        int i6 = i;
        for (int i7 = 0; i7 < i3; i7++) {
            j ^= getLong(i6);
            i6 += 8;
        }
        int i8 = i4 << 3;
        while (i5 < i8) {
            j ^= (((long) this.brM[i6]) & 255) << i5;
            i5 += 8;
            i6++;
        }
        int i9 = (i & 7) << 3;
        return (j >>> (64 - i9)) | (j << i9);
    }
}
