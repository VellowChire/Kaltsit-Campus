package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: renamed from: com.xiaomi.push.ag */
/* JADX INFO: loaded from: classes8.dex */
public class C24170ag {

    /* JADX INFO: renamed from: a */
    public static final char[] f76051a = "0123456789ABCDEF".toCharArray();

    /* JADX INFO: renamed from: a */
    public static String m84022a(byte[] bArr, int i, int i2) {
        StringBuilder sb = new StringBuilder(i2 * 2);
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = bArr[i + i3];
            char[] cArr = f76051a;
            sb.append(cArr[(b & 255) >> 4]);
            sb.append(cArr[b & 15]);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84023a(Context context) {
        return C24169af.f76050b;
    }
}
