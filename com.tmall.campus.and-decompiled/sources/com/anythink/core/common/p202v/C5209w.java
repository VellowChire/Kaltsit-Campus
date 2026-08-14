package com.anythink.core.common.p202v;

/* JADX INFO: renamed from: com.anythink.core.common.v.w */
/* JADX INFO: loaded from: classes2.dex */
final class C5209w {

    /* JADX INFO: renamed from: a */
    private static final char[] f17828a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: b */
    private static final char[] f17829b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private C5209w() {
    }

    /* JADX INFO: renamed from: b */
    private static char[] m14754b(byte[] bArr) {
        return m14752a(bArr, false);
    }

    /* JADX INFO: renamed from: a */
    private static char[] m14752a(byte[] bArr, boolean z) {
        return m14753a(bArr, z ? f17829b : f17828a);
    }

    /* JADX INFO: renamed from: a */
    private static char[] m14753a(byte[] bArr, char[] cArr) {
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

    /* JADX INFO: renamed from: a */
    public static String m14751a(byte[] bArr) {
        return new String(m14752a(bArr, true));
    }
}
