package com.byazt.bfn;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.byazt.bfn.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1112, 71})
public final class C7180dt {
    /* JADX INFO: renamed from: vf */
    public static <T> T m29433vf(T t) {
        t.getClass();
        return t;
    }

    /* JADX INFO: renamed from: vf */
    public static void m29435vf(InputStream inputStream, byte[] bArr) throws IOException {
        m29436vf(inputStream, bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: vf */
    public static void m29436vf(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        int iM29432a = m29432a(inputStream, bArr, i, i2);
        if (iM29432a == i2) {
            return;
        }
        throw new EOFException("reached end of stream after reading " + iM29432a + " bytes; " + i2 + " bytes expected");
    }

    /* JADX INFO: renamed from: a */
    public static int m29432a(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        m29433vf(inputStream);
        m29433vf(bArr);
        if (i2 < 0) {
            throw new IndexOutOfBoundsException(String.format("len (%s) cannot be negative", Integer.valueOf(i2)));
        }
        m29434vf(i, i + i2, bArr.length);
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i + i3, i2 - i3);
            if (i4 == -1) {
                break;
            }
            i3 += i4;
        }
        return i3;
    }

    /* JADX INFO: renamed from: vf */
    public static void m29434vf(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append(i2);
            sb.append(i3);
            throw new IndexOutOfBoundsException(sb.toString());
        }
    }
}
