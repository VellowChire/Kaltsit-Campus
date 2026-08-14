package com.huawei.appgallery.serviceverifykit.p844b;

/* JADX INFO: renamed from: com.huawei.appgallery.serviceverifykit.b.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C12460b {

    /* JADX INFO: renamed from: a */
    private static final char[] f52838a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: b */
    private static final char[] f52839b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    public static char[] m56145a(byte[] bArr, boolean z) {
        return m56146a(bArr, z ? f52839b : f52838a);
    }

    /* JADX INFO: renamed from: a */
    private static char[] m56146a(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[bArr.length << 1];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            cArr2[i] = cArr[(b & 240) >>> 4];
            i += 2;
            cArr2[i2] = cArr[b & 15];
        }
        return cArr2;
    }

    /* JADX INFO: renamed from: b */
    public static String m56147b(byte[] bArr, boolean z) {
        return new String(m56145a(bArr, z));
    }
}
