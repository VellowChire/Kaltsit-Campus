package com.taobao.android.dinamicx_v4.expr;

/* JADX INFO: loaded from: classes6.dex */
public class DXExpressionUtil {
    public static int btoi(int i, byte[] bArr, int i2) {
        if (i == 1) {
            return b1toi(bArr, i2);
        }
        if (i == 2) {
            return b2toi(bArr, i2);
        }
        if (i == 3) {
            return b3toi(bArr, i2);
        }
        if (i != 4) {
            return 0;
        }
        return b4toi(bArr, i2);
    }

    public static int b1toi(byte[] bArr, int i) {
        return bArr[i] & 255;
    }

    public static int b2toi(byte[] bArr, int i) {
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }

    public static int b3toi(byte[] bArr, int i) {
        return (bArr[i + 2] & 255) | ((bArr[i] & 255) << 16) | ((bArr[i + 1] & 255) << 8);
    }

    public static int b4toi(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static float b4tof(byte[] bArr, int i) {
        return Float.intBitsToFloat(b4toi(bArr, i));
    }

    public static double b8tod(byte[] bArr, int i) {
        return Double.longBitsToDouble(b8toi(bArr, i));
    }

    public static long b8toi(byte[] bArr, int i) {
        return ((long) (bArr[i] & 255)) | (((long) (bArr[i + 7] & 255)) << 56) | (((long) (bArr[i + 6] & 255)) << 48) | (((long) (bArr[i + 5] & 255)) << 40) | (((long) (bArr[i + 4] & 255)) << 32) | (((long) (bArr[i + 3] & 255)) << 24) | (((long) (bArr[i + 2] & 255)) << 16) | (((long) (bArr[i + 1] & 255)) << 8);
    }

    public static void itob1(byte[] bArr, int i, int i2) {
        if (i2 >= 255) {
            throw new IllegalArgumentException("itob1 to large:" + i2);
        }
        bArr[i] = (byte) i2;
    }

    public static void itob2(byte[] bArr, int i, int i2) {
        if (i2 >= 65535) {
            throw new IllegalArgumentException("itob2 to large:" + i2);
        }
        bArr[i + 1] = (byte) (i2 & 255);
        bArr[i] = (byte) ((i2 >> 8) & 255);
    }

    public static void itob3(byte[] bArr, int i, int i2) {
        if (i2 >= 16777215) {
            throw new IllegalArgumentException("itob3 to large:" + i2);
        }
        bArr[i + 2] = (byte) (i2 & 255);
        bArr[i + 1] = (byte) ((i2 >> 8) & 255);
        bArr[i] = (byte) ((i2 >> 16) & 255);
    }

    public static void itob4(byte[] bArr, int i, int i2) {
        bArr[i + 3] = (byte) (i2 & 255);
        bArr[i + 2] = (byte) ((i2 >> 8) & 255);
        bArr[i + 1] = (byte) ((i2 >> 16) & 255);
        bArr[i] = (byte) ((i2 >> 24) & 255);
    }

    public static void itob8(byte[] bArr, int i, long j) {
        bArr[i + 7] = (byte) (j & 255);
        bArr[i + 6] = (byte) ((j >> 8) & 255);
        bArr[i + 5] = (byte) ((j >> 16) & 255);
        bArr[i + 4] = (byte) ((j >> 24) & 255);
        bArr[i + 3] = (byte) ((j >> 32) & 255);
        bArr[i + 2] = (byte) ((j >> 40) & 255);
        bArr[i + 1] = (byte) ((j >> 48) & 255);
        bArr[i] = (byte) ((j >> 56) & 255);
    }

    public static void ftob4(byte[] bArr, int i, float f) {
        itob4(bArr, i, Float.floatToIntBits(f));
    }

    public static void dtob8(byte[] bArr, int i, double d) {
        itob8(bArr, i, Double.doubleToLongBits(d));
    }
}
