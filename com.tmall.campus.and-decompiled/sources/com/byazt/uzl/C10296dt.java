package com.byazt.uzl;

import com.byazt.p675tg.InterfaceC10114vf;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.byazt.uzl.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 870, 71})
public class C10296dt {

    /* JADX INFO: renamed from: vf */
    public static final char[] f46828vf = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: vf */
    public static String m50353vf(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        return m50354vf(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: vf */
    public static String m50354vf(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        if (i < 0 || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = i2 * 2;
        char[] cArr = new char[i3];
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            byte b = bArr[i5 + i];
            int i6 = i4 + 1;
            char[] cArr2 = f46828vf;
            cArr[i4] = cArr2[(b & 255) >> 4];
            i4 += 2;
            cArr[i6] = cArr2[b & 15];
        }
        return new String(cArr, 0, i3);
    }

    /* JADX INFO: renamed from: vf */
    public static String m50352vf(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(str.getBytes("UTF-8"));
                    return m50353vf(messageDigest.digest());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
