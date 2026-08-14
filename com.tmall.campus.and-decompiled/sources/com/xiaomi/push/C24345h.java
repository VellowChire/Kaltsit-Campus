package com.xiaomi.push;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.xiaomi.push.h */
/* JADX INFO: loaded from: classes8.dex */
public class C24345h {

    /* JADX INFO: renamed from: a */
    public static final byte[] f76877a = {100, 23, 84, 114, 72, 0, 4, 97, 73, 97, 2, 52, 84, 102, 18, 32};

    /* JADX INFO: renamed from: a */
    public static Cipher m85111a(byte[] bArr, int i) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(f76877a);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(i, secretKeySpec, ivParameterSpec);
        return cipher;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m85112a(byte[] bArr, byte[] bArr2) {
        return m85111a(bArr, 2).doFinal(bArr2);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m85113b(byte[] bArr, byte[] bArr2) {
        return m85111a(bArr, 1).doFinal(bArr2);
    }
}
