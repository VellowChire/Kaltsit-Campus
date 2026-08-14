package com.huawei.agconnect.config.p841a;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.huawei.agconnect.config.a.g */
/* JADX INFO: loaded from: classes4.dex */
public class C12440g {
    /* JADX INFO: renamed from: a */
    public static SecretKey m56084a(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws InvalidKeySpecException, NoSuchAlgorithmException {
        if (bArr.length != 16 || bArr2.length != 16 || bArr3.length != 16) {
            throw new IllegalArgumentException("invalid data for generating the key.");
        }
        return new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(C12438e.m56080a(m56087a(bArr, bArr2, bArr3)).toCharArray(), bArr4, 5000, 128)).getEncoded(), "AES");
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m56085a(byte[] bArr, int i) {
        if (bArr == null) {
            throw new NullPointerException("bytes must not be null.");
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            if (i < 0) {
                bArr[i2] = (byte) (bArr[i2] << (-i));
            } else {
                bArr[i2] = (byte) (bArr[i2] >> i);
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m56086a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            throw new NullPointerException("left or right must not be null.");
        }
        if (bArr.length != bArr2.length) {
            throw new IllegalArgumentException("left and right must be the same length.");
        }
        byte[] bArr3 = new byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr3[i] = (byte) (bArr[i] ^ bArr2[i]);
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m56087a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return m56086a(m56085a(m56086a(m56085a(bArr, -4), bArr2), 6), bArr3);
    }
}
