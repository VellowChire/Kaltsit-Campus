package com.kwad.sdk.pngencrypt;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C15515n {
    public static Charset bld = Charset.forName("ISO-8859-1");
    public static Charset ble = Charset.forName("UTF-8");
    private static ThreadLocal<Boolean> blf = new ThreadLocal<Boolean>() { // from class: com.kwad.sdk.pngencrypt.n.1
        @Override // java.lang.ThreadLocal
        public final /* synthetic */ Boolean initialValue() {
            return m70593Th();
        }

        /* JADX INFO: renamed from: Th */
        private static Boolean m70593Th() {
            return Boolean.FALSE;
        }
    };

    /* JADX INFO: renamed from: d */
    public static final int m70587d(int i, int i2, int i3) {
        int i4 = (i + i2) - i3;
        int i5 = i4 >= i ? i4 - i : i - i4;
        int i6 = i4 >= i2 ? i4 - i2 : i2 - i4;
        int i7 = i4 >= i3 ? i4 - i3 : i3 - i4;
        return (i5 > i6 || i5 > i7) ? i6 <= i7 ? i2 : i3 : i;
    }

    /* JADX INFO: renamed from: Tg */
    public static byte[] m70586Tg() {
        return new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
    }

    /* JADX INFO: renamed from: e */
    public static int m70588e(InputStream inputStream) {
        try {
            return inputStream.read();
        } catch (IOException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m70590f(InputStream inputStream) {
        try {
            int i = inputStream.read();
            int i2 = inputStream.read();
            int i3 = inputStream.read();
            int i4 = inputStream.read();
            if (i != -1 && i2 != -1 && i3 != -1 && i4 != -1) {
                return (i << 24) | (i2 << 16) | ((i3 << 8) + i4);
            }
        } catch (IOException unused) {
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public static int m70589e(byte[] bArr, int i) {
        return bArr[i] & 255;
    }

    /* JADX INFO: renamed from: f */
    public static int m70591f(byte[] bArr, int i) {
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }

    /* JADX INFO: renamed from: g */
    public static final int m70592g(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
