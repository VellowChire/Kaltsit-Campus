package com.byazt.p600qa;

import com.byazt.p675tg.InterfaceC10114vf;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.byazt.qa.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 50, 15})
public class C9555t {

    /* JADX INFO: renamed from: vf */
    public static final char[] f42886vf = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: vf */
    public static String m45820vf(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        return m45821vf(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: vf */
    public static String m45821vf(byte[] bArr, int i, int i2) {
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
            char[] cArr2 = f42886vf;
            cArr[i4] = cArr2[(b & 255) >> 4];
            i4 += 2;
            cArr[i6] = cArr2[b & 15];
        }
        return new String(cArr, 0, i3);
    }

    /* JADX INFO: renamed from: a */
    public static String m45819a(byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(bArr);
                    return m45820vf(messageDigest.digest());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
