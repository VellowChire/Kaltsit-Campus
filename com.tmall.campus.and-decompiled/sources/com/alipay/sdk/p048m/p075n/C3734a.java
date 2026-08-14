package com.alipay.sdk.p048m.p075n;

import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;

/* JADX INFO: renamed from: com.alipay.sdk.m.n.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3734a {

    /* JADX INFO: renamed from: a */
    public static final int f5355a = 128;

    /* JADX INFO: renamed from: b */
    public static final int f5356b = 64;

    /* JADX INFO: renamed from: c */
    public static final int f5357c = 24;

    /* JADX INFO: renamed from: d */
    public static final int f5358d = 8;

    /* JADX INFO: renamed from: e */
    public static final int f5359e = 16;

    /* JADX INFO: renamed from: f */
    public static final int f5360f = 4;

    /* JADX INFO: renamed from: g */
    public static final int f5361g = -128;

    /* JADX INFO: renamed from: h */
    public static final char f5362h = '=';

    /* JADX INFO: renamed from: i */
    public static final byte[] f5363i = new byte[128];

    /* JADX INFO: renamed from: j */
    public static final char[] f5364j = new char[64];

    static {
        int i = 0;
        for (int i2 = 0; i2 < 128; i2++) {
            f5363i[i2] = -1;
        }
        for (int i3 = 90; i3 >= 65; i3--) {
            f5363i[i3] = (byte) (i3 - 65);
        }
        for (int i4 = 122; i4 >= 97; i4--) {
            f5363i[i4] = (byte) (i4 - 71);
        }
        for (int i5 = 57; i5 >= 48; i5--) {
            f5363i[i5] = (byte) (i5 + 4);
        }
        byte[] bArr = f5363i;
        bArr[43] = 62;
        bArr[47] = InterfaceC5106c.f17082c;
        for (int i6 = 0; i6 <= 25; i6++) {
            f5364j[i6] = (char) (i6 + 65);
        }
        int i7 = 26;
        int i8 = 0;
        while (i7 <= 51) {
            f5364j[i7] = (char) (i8 + 97);
            i7++;
            i8++;
        }
        int i9 = 52;
        while (i9 <= 61) {
            f5364j[i9] = (char) (i + 48);
            i9++;
            i++;
        }
        char[] cArr = f5364j;
        cArr[62] = '+';
        cArr[63] = DXTemplateNamePathUtil.DIR;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2735a(char c) {
        return c < 128 && f5363i[c] != -1;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2737b(char c) {
        return c == '=';
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2738c(char c) {
        return c == ' ' || c == '\r' || c == '\n' || c == '\t';
    }

    /* JADX INFO: renamed from: a */
    public static String m2734a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length * 8;
        if (length == 0) {
            return "";
        }
        int i = length % 24;
        int i2 = length / 24;
        char[] cArr = new char[(i != 0 ? i2 + 1 : i2) * 4];
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            byte b = bArr[i3];
            int i6 = i3 + 2;
            byte b2 = bArr[i3 + 1];
            i3 += 3;
            byte b3 = bArr[i6];
            byte b4 = (byte) (b2 & 15);
            byte b5 = (byte) (b & 3);
            int i7 = b & (-128);
            int i8 = b >> 2;
            if (i7 != 0) {
                i8 ^= 192;
            }
            byte b6 = (byte) i8;
            int i9 = b2 & (-128);
            int i10 = b2 >> 4;
            if (i9 != 0) {
                i10 ^= 240;
            }
            byte b7 = (byte) i10;
            byte b8 = (byte) ((b3 & (-128)) == 0 ? b3 >> 6 : (b3 >> 6) ^ MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF);
            char[] cArr2 = f5364j;
            cArr[i4] = cArr2[b6];
            cArr[i4 + 1] = cArr2[b7 | (b5 << 4)];
            int i11 = i4 + 3;
            cArr[i4 + 2] = cArr2[(b4 << 2) | b8];
            i4 += 4;
            cArr[i11] = cArr2[b3 & InterfaceC5106c.f17082c];
        }
        if (i == 8) {
            byte b9 = bArr[i3];
            byte b10 = (byte) (b9 & 3);
            int i12 = b9 & (-128);
            int i13 = b9 >> 2;
            if (i12 != 0) {
                i13 ^= 192;
            }
            byte b11 = (byte) i13;
            char[] cArr3 = f5364j;
            cArr[i4] = cArr3[b11];
            cArr[i4 + 1] = cArr3[b10 << 4];
            cArr[i4 + 2] = f5362h;
            cArr[i4 + 3] = f5362h;
        } else if (i == 16) {
            byte b12 = bArr[i3];
            byte b13 = bArr[i3 + 1];
            byte b14 = (byte) (b13 & 15);
            byte b15 = (byte) (b12 & 3);
            int i14 = b12 & (-128);
            int i15 = b12 >> 2;
            if (i14 != 0) {
                i15 ^= 192;
            }
            byte b16 = (byte) i15;
            int i16 = b13 & (-128);
            int i17 = b13 >> 4;
            if (i16 != 0) {
                i17 ^= 240;
            }
            byte b17 = (byte) i17;
            char[] cArr4 = f5364j;
            cArr[i4] = cArr4[b16];
            cArr[i4 + 1] = cArr4[b17 | (b15 << 4)];
            cArr[i4 + 2] = cArr4[b14 << 2];
            cArr[i4 + 3] = f5362h;
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m2736a(String str) {
        if (str == null) {
            return null;
        }
        char[] charArray = str.toCharArray();
        int iM2733a = m2733a(charArray);
        if (iM2733a % 4 != 0) {
            return null;
        }
        int i = iM2733a / 4;
        if (i == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i * 3];
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < i - 1) {
            int i5 = i3 + 1;
            char c = charArray[i3];
            if (m2735a(c)) {
                int i6 = i3 + 2;
                char c2 = charArray[i5];
                if (m2735a(c2)) {
                    int i7 = i3 + 3;
                    char c3 = charArray[i6];
                    if (m2735a(c3)) {
                        i3 += 4;
                        char c4 = charArray[i7];
                        if (m2735a(c4)) {
                            byte[] bArr2 = f5363i;
                            byte b = bArr2[c];
                            byte b2 = bArr2[c2];
                            byte b3 = bArr2[c3];
                            byte b4 = bArr2[c4];
                            bArr[i4] = (byte) ((b << 2) | (b2 >> 4));
                            int i8 = i4 + 2;
                            bArr[i4 + 1] = (byte) (((b2 & 15) << 4) | ((b3 >> 2) & 15));
                            i4 += 3;
                            bArr[i8] = (byte) ((b3 << 6) | b4);
                            i2++;
                        }
                    }
                }
            }
            return null;
        }
        int i9 = i3 + 1;
        char c5 = charArray[i3];
        if (!m2735a(c5)) {
            return null;
        }
        int i10 = i3 + 2;
        char c6 = charArray[i9];
        if (!m2735a(c6)) {
            return null;
        }
        byte[] bArr3 = f5363i;
        byte b5 = bArr3[c5];
        byte b6 = bArr3[c6];
        char c7 = charArray[i10];
        char c8 = charArray[i3 + 3];
        if (m2735a(c7) && m2735a(c8)) {
            byte b7 = bArr3[c7];
            byte b8 = bArr3[c8];
            bArr[i4] = (byte) ((b5 << 2) | (b6 >> 4));
            bArr[i4 + 1] = (byte) (((b6 & 15) << 4) | ((b7 >> 2) & 15));
            bArr[i4 + 2] = (byte) (b8 | (b7 << 6));
            return bArr;
        }
        if (m2737b(c7) && m2737b(c8)) {
            if ((b6 & 15) != 0) {
                return null;
            }
            int i11 = i2 * 3;
            byte[] bArr4 = new byte[i11 + 1];
            System.arraycopy(bArr, 0, bArr4, 0, i11);
            bArr4[i4] = (byte) ((b5 << 2) | (b6 >> 4));
            return bArr4;
        }
        if (m2737b(c7) || !m2737b(c8)) {
            return null;
        }
        byte b9 = bArr3[c7];
        if ((b9 & 3) != 0) {
            return null;
        }
        int i12 = i2 * 3;
        byte[] bArr5 = new byte[i12 + 2];
        System.arraycopy(bArr, 0, bArr5, 0, i12);
        bArr5[i4] = (byte) ((b5 << 2) | (b6 >> 4));
        bArr5[i4 + 1] = (byte) (((b9 >> 2) & 15) | ((b6 & 15) << 4));
        return bArr5;
    }

    /* JADX INFO: renamed from: a */
    public static int m2733a(char[] cArr) {
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (!m2738c(cArr[i2])) {
                cArr[i] = cArr[i2];
                i++;
            }
        }
        return i;
    }
}
