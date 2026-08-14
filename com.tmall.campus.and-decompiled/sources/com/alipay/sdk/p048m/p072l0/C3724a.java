package com.alipay.sdk.p048m.p072l0;

import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.alipay.sdk.m.l0.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3724a {
    /* JADX INFO: renamed from: a */
    public static String m2647a(String str) {
        byte[] bArrM2652a;
        try {
            bArrM2652a = m2652a(m2650a(), str.getBytes());
        } catch (Exception unused) {
            bArrM2652a = null;
        }
        if (bArrM2652a != null) {
            return m2648a(bArrM2652a);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static String m2653b(String str) {
        try {
            return new String(m2655b(m2650a(), m2651a(str)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m2655b(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(m2654b()));
        return cipher.doFinal(bArr2);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m2650a() throws Exception {
        return C3728e.m2670a(new byte[]{33, 83, -50, -89, -84, -114, 80, 99, 10, InterfaceC5106c.f17082c, 22, -65, -11, 30, 101, -118});
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m2654b() {
        try {
            byte[] bArrM2656a = C3725b.m2656a("IUQSvE6r1TfFPdPEjfklLw==".getBytes("UTF-8"), 2);
            if (bArrM2656a != null) {
                return C3728e.m2670a(bArrM2656a);
            }
        } catch (Exception unused) {
        }
        return new byte[16];
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m2652a(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, new IvParameterSpec(m2654b()));
        return cipher.doFinal(bArr2);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m2651a(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = Integer.valueOf(str.substring(i2, i2 + 2), 16).byteValue();
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public static String m2648a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b : bArr) {
            m2649a(stringBuffer, b);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m2649a(StringBuffer stringBuffer, byte b) {
        stringBuffer.append("0123456789ABCDEF".charAt((b >> 4) & 15));
        stringBuffer.append("0123456789ABCDEF".charAt(b & 15));
    }
}
