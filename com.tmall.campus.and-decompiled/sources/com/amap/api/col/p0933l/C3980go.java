package com.amap.api.col.p0933l;

import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.amap.api.col.3l.go */
/* JADX INFO: compiled from: SecurityUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3980go {

    /* JADX INFO: renamed from: a */
    public static byte[] f7070a;

    /* JADX INFO: renamed from: b */
    public static String[] f7071b = {"kp6SsA", "cHE4dQ", "JKekrA", "XBxOHQ", "CSnpKw", "VwcThw", "wkp6Sg", "1cHE4Q"};

    /* JADX INFO: renamed from: c */
    public static int[] f7072c = null;

    /* JADX INFO: renamed from: a */
    public static int m4732a(int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 = (i3 >> 1) | Integer.MIN_VALUE;
        }
        return (i << i2) | ((i & i3) >>> (32 - i2));
    }

    /* JADX INFO: renamed from: b */
    public static int m4738b(int i) {
        int i2 = 1;
        for (int i3 = 0; i3 < 15; i3++) {
            i2 = (i2 << 2) | 1;
        }
        return ((i & i2) << 1) | (((i2 << 1) & i) >>> 1);
    }

    /* JADX INFO: renamed from: b */
    public static int[] m4740b() {
        int[] iArr = f7072c;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[8];
        int i = 0;
        while (true) {
            String[] strArr = f7071b;
            if (i >= strArr.length) {
                return iArr2;
            }
            byte[] bArrM4447b = C3949fk.m4447b(strArr[i]);
            iArr2[i] = ((bArrM4447b[0] & 255) << 24) | (bArrM4447b[3] & 255) | ((bArrM4447b[2] & 255) << 8) | ((bArrM4447b[1] & 255) << 16);
            i++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m4735a(String str) {
        return C3952fn.m4467b(str);
    }

    /* JADX INFO: renamed from: a */
    public static String m4733a() {
        SecureRandom secureRandom = new SecureRandom();
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(C3957fs.m4543c("EQUVT"));
            keyGenerator.init(128, secureRandom);
            return C3975gj.m4714a(keyGenerator.generateKey().getEncoded());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m4739b(String str) {
        try {
            return C3975gj.m4714a(m4737a(str.getBytes("UTF-8")));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m4737a(byte[] bArr) {
        try {
            if (f7070a == null) {
                f7070a = C3957fs.m4543c("YAAAAAAAAAAAAAAAAAAAAAA").getBytes();
            }
            IvParameterSpec ivParameterSpec = new IvParameterSpec(f7070a);
            SecretKeySpec secretKeySpec = new SecretKeySpec(m4736a(m4740b()).getBytes("UTF-8"), C3957fs.m4543c("EQUVT"));
            Cipher cipher = Cipher.getInstance(C3957fs.m4543c("CQUVTL0NCQy9QS0NTNVBhZGRpbmc"));
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m4736a(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        if (iArr != null) {
            for (int i = 0; i < iArr.length; i++) {
                sb.append(m4734a(m4732a(m4738b(iArr[i]), i)));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m4734a(int i) {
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
