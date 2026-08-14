package com.byazt.p551nt;

import com.byazt.p675tg.InterfaceC10114vf;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.byazt.nt.c */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, 527})
public class C9222c {

    /* JADX INFO: renamed from: a */
    public static final MessageDigest f41018a = m43483vf();

    /* JADX INFO: renamed from: vf */
    public static final Charset f41020vf = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: t */
    public static final char[] f41019t = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private C9222c() {
    }

    /* JADX INFO: renamed from: vf */
    private static MessageDigest m43483vf() {
        try {
            return MessageDigest.getInstance("md5");
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m43481vf(String str) {
        byte[] bArrDigest;
        MessageDigest messageDigest = f41018a;
        if (str == null) {
            return "";
        }
        byte[] bytes = str.getBytes(f41020vf);
        synchronized (C9222c.class) {
            bArrDigest = messageDigest.digest(bytes);
        }
        return m43482vf(bArrDigest);
    }

    /* JADX INFO: renamed from: vf */
    public static String m43482vf(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = f41019t;
            cArr[i] = cArr2[(b & 240) >> 4];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }
}
