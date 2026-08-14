package com.meizu.cloud.pushsdk.p1186c.p1193g;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.g.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C16622o {

    /* JADX INFO: renamed from: a */
    public static final Charset f61864a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public static void m72768a(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException(String.format("size=%s offset=%s byteCount=%s", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3)));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m72769a(Throwable th) throws Throwable {
        m72771b(th);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m72770a(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static <T extends Throwable> void m72771b(Throwable th) throws Throwable {
        throw th;
    }
}
