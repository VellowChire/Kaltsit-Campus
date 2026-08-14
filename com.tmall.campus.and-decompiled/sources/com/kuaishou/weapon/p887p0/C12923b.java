package com.kuaishou.weapon.p887p0;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C12923b {

    /* JADX INFO: renamed from: a */
    public static final String f54237a = "AES/CBC/NoPadding";

    /* JADX INFO: renamed from: b */
    public static final int f54238b = 16;

    /* JADX INFO: renamed from: c */
    public static final String f54239c = "a3NyaXNrY3RsYnVzaW5zc3Z4cHprd3NwYWlvcXBrc3M=";

    /* JADX INFO: renamed from: d */
    private static final String f54240d = "AES/CBC/PKCS5Padding";

    /* JADX INFO: renamed from: e */
    private static final String f54241e = "AES";

    /* JADX INFO: renamed from: f */
    private static final String f54242f = "AES/CBC/PKCS7Padding";

    /* JADX INFO: renamed from: a */
    public static byte[] m58183a(String str, String str2, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance(f54240d);
        cipher.init(1, secretKeySpec, new IvParameterSpec(str2.getBytes()));
        return cipher.doFinal(bArr);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m58185b(String str, String str2, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance(f54240d);
        cipher.init(2, secretKeySpec, new IvParameterSpec(str.getBytes()));
        return cipher.doFinal(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m58184a(byte[] bArr, byte[] bArr2, boolean z) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            Cipher cipher = Cipher.getInstance(f54240d);
            byte[] bArr3 = new byte[16];
            for (int i = 0; i < 16; i++) {
                bArr3[i] = 0;
            }
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
            if (z) {
                byte[] bArr4 = new byte[bArr2.length - 16];
                System.arraycopy(bArr2, 0, bArr4, 0, bArr2.length - 16);
                bArr2 = bArr4;
            }
            return cipher.doFinal(bArr2);
        } catch (Throwable th) {
            System.out.println(th.getMessage());
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:60|3|(4:5|(2:8|6)|67|9)(2:10|(1:12))|13|(12:58|14|56|15|54|16|(1:18)|68|19|20|50|21)|(5:22|(1:24)(1:69)|48|28|40)|25|65|26|61|27|48|28|40) */
    /* JADX WARN: Can't wrap try/catch for region: R(28:0|2|60|3|(4:5|(2:8|6)|67|9)(2:10|(1:12))|13|58|14|56|15|54|16|(1:18)|68|19|20|50|21|(5:22|(1:24)(1:69)|48|28|40)|25|65|26|61|27|48|28|40|(1:(0))) */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m58186c(String str, String str2, byte[] bArr) {
        CipherInputStream cipherInputStream;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        byte[] bArr2;
        try {
            String str3 = new String(bArr);
            if (str3.length() < 16) {
                int length = str3.length();
                StringBuilder sb = new StringBuilder(str3);
                for (int i = 0; i < 16 - length; i++) {
                    sb.append("0");
                }
                str3 = sb.toString();
            } else if (str3.length() > 16) {
                str3 = str3.substring(0, 16);
            }
            FileOutputStream fileOutputStream2 = null;
            try {
                fileInputStream = new FileInputStream(str);
                try {
                    fileOutputStream = new FileOutputStream(str2);
                    try {
                        SecretKeySpec secretKeySpec = new SecretKeySpec(str3.getBytes(), "AES");
                        Cipher cipher = Cipher.getInstance(f54240d);
                        byte[] bArr3 = new byte[16];
                        for (int i2 = 0; i2 < 16; i2++) {
                            bArr3[i2] = 0;
                        }
                        cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
                        cipherInputStream = new CipherInputStream(fileInputStream, cipher);
                        try {
                            bArr2 = new byte[1024];
                        } catch (Throwable unused) {
                            fileOutputStream2 = fileOutputStream;
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (IOException unused2) {
                                }
                            }
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException unused3) {
                                }
                            }
                            if (cipherInputStream != null) {
                            }
                            return 0;
                        }
                    } catch (Throwable unused4) {
                        cipherInputStream = null;
                    }
                } catch (Throwable unused5) {
                    cipherInputStream = null;
                }
            } catch (Throwable unused6) {
                cipherInputStream = null;
                fileInputStream = null;
            }
            while (true) {
                int i3 = cipherInputStream.read(bArr2);
                if (i3 == -1) {
                    break;
                }
                fileOutputStream.write(bArr2, 0, i3);
                cipherInputStream.close();
                return 0;
            }
            cipherInputStream.close();
            fileOutputStream.close();
            fileInputStream.close();
            cipherInputStream.close();
            return 0;
        } catch (Throwable unused7) {
            return -1;
        }
    }
}
