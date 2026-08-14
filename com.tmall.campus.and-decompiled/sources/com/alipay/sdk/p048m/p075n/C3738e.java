package com.alipay.sdk.p048m.p075n;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.alipay.sdk.m.n.e */
/* JADX INFO: loaded from: classes2.dex */
public class C3738e {

    /* JADX INFO: renamed from: a */
    public static String f5366a = "DESede/CBC/PKCS5Padding";

    /* JADX INFO: renamed from: a */
    public static byte[] m2745a(String str, byte[] bArr, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher cipher = Cipher.getInstance(f5366a);
            cipher.init(2, secretKeySpec, new IvParameterSpec(C3736c.m2741a(cipher, str2)));
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m2747b(String str, byte[] bArr, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher cipher = Cipher.getInstance(f5366a);
            cipher.init(1, secretKeySpec, new IvParameterSpec(C3736c.m2741a(cipher, str2)));
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m2744a(String str, String str2, String str3) {
        try {
            return new String(m2745a(str, C3734a.m2736a(str2), str3));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m2746b(String str, String str2, String str3) {
        try {
            return C3734a.m2734a(m2747b(str, str2.getBytes(), str3));
        } catch (Exception unused) {
            return null;
        }
    }
}
