package com.amap.api.col.p094s;

import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.amap.api.col.s.cu */
/* JADX INFO: compiled from: SecurityUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4191cu {

    /* JADX INFO: renamed from: a */
    public static byte[] f8644a;

    /* JADX INFO: renamed from: b */
    public static String[] f8645b = {"kp6SsA", "cHE4dQ", "JKekrA", "XBxOHQ", "CSnpKw", "VwcThw", "wkp6Sg", "1cHE4Q"};

    /* JADX INFO: renamed from: c */
    public static int[] f8646c = null;

    /* JADX INFO: renamed from: a */
    public static int m6265a(int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 = (i3 >> 1) | Integer.MIN_VALUE;
        }
        return (i << i2) | ((i & i3) >>> (32 - i2));
    }

    /* JADX INFO: renamed from: b */
    public static int m6271b(int i) {
        int i2 = 1;
        for (int i3 = 0; i3 < 15; i3++) {
            i2 = (i2 << 2) | 1;
        }
        return ((i & i2) << 1) | (((i2 << 1) & i) >>> 1);
    }

    /* JADX INFO: renamed from: b */
    public static int[] m6273b() {
        int[] iArr = f8646c;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[8];
        int i = 0;
        while (true) {
            String[] strArr = f8645b;
            if (i >= strArr.length) {
                return iArr2;
            }
            byte[] bArrM6072b = C4166bw.m6072b(strArr[i]);
            iArr2[i] = ((bArrM6072b[0] & 255) << 24) | (bArrM6072b[3] & 255) | ((bArrM6072b[2] & 255) << 8) | ((bArrM6072b[1] & 255) << 16);
            i++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m6268a(String str) {
        return C4169bz.m6091a(str);
    }

    /* JADX INFO: renamed from: a */
    public static String m6266a() {
        SecureRandom secureRandom = new SecureRandom();
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(C4174cd.m6167c("EQUVT"));
            keyGenerator.init(128, secureRandom);
            return C4186cp.m6247a(keyGenerator.generateKey().getEncoded());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m6272b(String str) {
        try {
            return C4186cp.m6247a(m6270a(str.getBytes("UTF-8")));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m6270a(byte[] bArr) {
        try {
            if (f8644a == null) {
                f8644a = C4174cd.m6167c("YAAAAAAAAAAAAAAAAAAAAAA").getBytes();
            }
            IvParameterSpec ivParameterSpec = new IvParameterSpec(f8644a);
            SecretKeySpec secretKeySpec = new SecretKeySpec(m6269a(m6273b()).getBytes("UTF-8"), C4174cd.m6167c("EQUVT"));
            Cipher cipher = Cipher.getInstance(C4174cd.m6167c("CQUVTL0NCQy9QS0NTNVBhZGRpbmc"));
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m6269a(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        if (iArr != null) {
            for (int i = 0; i < iArr.length; i++) {
                sb.append(m6267a(m6265a(m6271b(iArr[i]), i)));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m6267a(int i) {
        char[] cArr = new char[4];
        for (int i2 = 0; i2 < 4; i2++) {
            char c = (char) ((i >>> (i2 * 8)) & 255);
            cArr[3 - i2] = c;
            String str = TextNode.PADDING_TEXT;
            for (int i3 = 0; i3 < 32; i3++) {
                str = str + (((Integer.MIN_VALUE >>> i3) & c) >>> (31 - i3));
            }
        }
        return new String(cArr);
    }
}
