package com.p1450ta.utdid2.android.utils;

import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.p1450ta.audid.utils.RC4;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes6.dex */
public class AESUtils {

    /* JADX INFO: renamed from: IV */
    private static final String f71161IV = "IUQSvE6r1TfFPdPEjfklLw==";

    public static String encrypt(String str) {
        byte[] bArrEncrypt;
        try {
            bArrEncrypt = encrypt(getRawKey(), str.getBytes());
        } catch (Exception unused) {
            bArrEncrypt = null;
        }
        if (bArrEncrypt != null) {
            return toHex(bArrEncrypt);
        }
        return null;
    }

    public static String decrypt(String str) {
        try {
            return new String(decrypt(getRawKey(), toByte(str)));
        } catch (Exception unused) {
            return null;
        }
    }

    private static byte[] getRawKey() throws Exception {
        return RC4.rc4(new byte[]{33, 83, -50, -89, -84, -114, 80, 99, 10, InterfaceC5106c.f17082c, 22, -65, -11, 30, 101, -118});
    }

    private static byte[] encrypt(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, new IvParameterSpec(getIvBytes()));
        return cipher.doFinal(bArr2);
    }

    private static byte[] decrypt(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(getIvBytes()));
        return cipher.doFinal(bArr2);
    }

    private static byte[] toByte(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = Integer.valueOf(str.substring(i2, i2 + 2), 16).byteValue();
        }
        return bArr;
    }

    private static String toHex(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b : bArr) {
            appendHex(stringBuffer, b);
        }
        return stringBuffer.toString();
    }

    private static void appendHex(StringBuffer stringBuffer, byte b) {
        stringBuffer.append("0123456789ABCDEF".charAt((b >> 4) & 15));
        stringBuffer.append("0123456789ABCDEF".charAt(b & 15));
    }

    private static byte[] getIvBytes() {
        try {
            byte[] bArrDecode = Base64.decode(f71161IV.getBytes("UTF-8"), 2);
            if (bArrDecode != null) {
                return RC4.rc4(bArrDecode);
            }
        } catch (Exception unused) {
        }
        return new byte[16];
    }
}
