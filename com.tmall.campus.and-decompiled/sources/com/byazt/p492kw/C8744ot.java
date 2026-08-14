package com.byazt.p492kw;

import com.byazt.p675tg.InterfaceC10114vf;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.byazt.kw.ot */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1074, 5})
public final class C8744ot {

    /* JADX INFO: renamed from: vf */
    public static final Charset f38799vf = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: vf */
    public static int m40596vf(int i) {
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    /* JADX INFO: renamed from: vf */
    public static short m40597vf(short s) {
        return (short) (((s & 255) << 8) | ((65280 & s) >>> 8));
    }

    /* JADX INFO: renamed from: vf */
    public static void m40598vf(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException(String.format("size=%s offset=%s byteCount=%s", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3)));
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m40599vf(Throwable th) throws Throwable {
        m40595a(th);
    }

    /* JADX INFO: renamed from: a */
    private static <T extends Throwable> void m40595a(Throwable th) throws Throwable {
        throw th;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m40600vf(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }
}
