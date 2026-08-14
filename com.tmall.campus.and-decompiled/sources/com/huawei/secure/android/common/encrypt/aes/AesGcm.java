package com.huawei.secure.android.common.encrypt.aes;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.C12763b;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public final class AesGcm {
    private static final String TAG = "AesGcm";

    /* JADX INFO: renamed from: f */
    private static final String f53728f = "security:";

    /* JADX INFO: renamed from: h */
    private static final String f53729h = "AES";

    /* JADX INFO: renamed from: i */
    private static final String f53730i = "";

    /* JADX INFO: renamed from: l */
    private static final String f53731l = "AES/GCM/NoPadding";

    /* JADX INFO: renamed from: m */
    private static final int f53732m = 16;

    /* JADX INFO: renamed from: n */
    private static final int f53733n = 12;

    /* JADX INFO: renamed from: o */
    private static final int f53734o = 2;

    public static boolean isBuildVersionHigherThan19() {
        return true;
    }

    private AesGcm() {
    }

    public static String encrypt(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !isBuildVersionHigherThan19()) {
            return "";
        }
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
        if (bArrHexStr2ByteArray.length < 16) {
            C12763b.m57457f(TAG, "key length is not right");
            return "";
        }
        return encrypt(str, bArrHexStr2ByteArray);
    }

    public static String decrypt(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !isBuildVersionHigherThan19()) {
            return "";
        }
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
        if (bArrHexStr2ByteArray.length < 16) {
            C12763b.m57457f(TAG, "key length is not right");
            return "";
        }
        return decrypt(str, bArrHexStr2ByteArray);
    }

    public static String encrypt(String str, byte[] bArr) {
        byte[] bArrGenerateSecureRandom;
        byte[] bArrM57401a;
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length < 16 || !isBuildVersionHigherThan19() || (bArrM57401a = m57401a(str, bArr, (bArrGenerateSecureRandom = EncryptUtil.generateSecureRandom(12)))) == null || bArrM57401a.length == 0) {
            return "";
        }
        return HexUtil.byteArray2HexStr(bArrGenerateSecureRandom) + HexUtil.byteArray2HexStr(bArrM57401a);
    }

    public static String decrypt(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16 && isBuildVersionHigherThan19()) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
                Cipher cipher = Cipher.getInstance(f53731l);
                String strM57400a = m57400a(str);
                String strM57404b = m57404b(str);
                if (!TextUtils.isEmpty(strM57400a) && !TextUtils.isEmpty(strM57404b)) {
                    cipher.init(2, secretKeySpec, getGcmAlgorithmParams(HexUtil.hexStr2ByteArray(strM57400a)));
                    return new String(cipher.doFinal(HexUtil.hexStr2ByteArray(strM57404b)), "UTF-8");
                }
                C12763b.m57457f(TAG, "ivParameter or encrypedWord is null");
                return "";
            } catch (UnsupportedEncodingException e) {
                e = e;
                C12763b.m57457f(TAG, "GCM decrypt data exception: " + e.getMessage());
                return "";
            } catch (GeneralSecurityException e2) {
                e = e2;
                C12763b.m57457f(TAG, "GCM decrypt data exception: " + e.getMessage());
                return "";
            }
        }
        return "";
    }

    public static String encrypt(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || !isBuildVersionHigherThan19()) {
            C12763b.m57457f(TAG, "gcm encrypt parameter is not right");
            return "";
        }
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
        byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str3);
        if (bArrHexStr2ByteArray.length < 16 || str3.length() < 12) {
            C12763b.m57457f(TAG, "key length or iv length is not right");
            return "";
        }
        return encrypt(str, bArrHexStr2ByteArray, bArrHexStr2ByteArray2);
    }

    public static String decrypt(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || !isBuildVersionHigherThan19()) {
            C12763b.m57457f(TAG, "gcm decrypt param is not right");
            return "";
        }
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
        byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str3);
        if (bArrHexStr2ByteArray.length < 16 || bArrHexStr2ByteArray2.length < 12) {
            C12763b.m57457f(TAG, "key length or iv length is not right");
            return "";
        }
        return decrypt(str, bArrHexStr2ByteArray, bArrHexStr2ByteArray2);
    }

    public static String encrypt(String str, byte[] bArr, byte[] bArr2) {
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length < 16 || bArr2 == null || bArr2.length < 12 || !isBuildVersionHigherThan19()) {
            C12763b.m57457f(TAG, "gcm encrypt param is not right");
            return "";
        }
        return HexUtil.byteArray2HexStr(m57401a(str, bArr, bArr2));
    }

    public static String decrypt(String str, byte[] bArr, byte[] bArr2) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16 && bArr2 != null && bArr2.length >= 12 && isBuildVersionHigherThan19()) {
            try {
                return new String(decrypt(HexUtil.hexStr2ByteArray(str), bArr, bArr2), "UTF-8");
            } catch (UnsupportedEncodingException e) {
                C12763b.m57457f(TAG, "GCM decrypt data exception: " + e.getMessage());
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m57401a(String str, byte[] bArr, byte[] bArr2) {
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length < 16 || bArr2 == null || bArr2.length < 12 || !isBuildVersionHigherThan19()) {
            C12763b.m57457f(TAG, "gcm encrypt param is not right");
            return new byte[0];
        }
        try {
            return encrypt(str.getBytes("UTF-8"), bArr, bArr2);
        } catch (UnsupportedEncodingException e) {
            C12763b.m57457f(TAG, "GCM encrypt data error" + e.getMessage());
            return new byte[0];
        }
    }

    public static byte[] encrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length < 16 || bArr3 == null || bArr3.length < 12 || !isBuildVersionHigherThan19()) {
            C12763b.m57457f(TAG, "gcm encrypt param is not right");
            return new byte[0];
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            Cipher cipher = Cipher.getInstance(f53731l);
            cipher.init(1, secretKeySpec, getGcmAlgorithmParams(bArr3));
            return cipher.doFinal(bArr);
        } catch (GeneralSecurityException e) {
            C12763b.m57457f(TAG, "GCM encrypt data error" + e.getMessage());
            return new byte[0];
        }
    }

    public static byte[] decrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length < 16 || !isBuildVersionHigherThan19()) {
            return new byte[0];
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            Cipher cipher = Cipher.getInstance(f53731l);
            cipher.init(2, secretKeySpec, getGcmAlgorithmParams(bArr3));
            return cipher.doFinal(bArr);
        } catch (GeneralSecurityException e) {
            C12763b.m57457f(TAG, "GCM decrypt data exception: " + e.getMessage());
            return new byte[0];
        }
    }

    public static byte[] encrypt(byte[] bArr, byte[] bArr2) {
        byte[] bArrGenerateSecureRandom = EncryptUtil.generateSecureRandom(12);
        return m57403a(bArrGenerateSecureRandom, encrypt(bArr, bArr2, bArrGenerateSecureRandom));
    }

    public static byte[] decrypt(byte[] bArr, byte[] bArr2) {
        return decrypt(m57405b(bArr), bArr2, m57402a(bArr));
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m57403a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m57402a(byte[] bArr) {
        byte[] bArr2 = new byte[12];
        System.arraycopy(bArr, 0, bArr2, 0, 12);
        return bArr2;
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m57405b(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length - 12];
        System.arraycopy(bArr, 12, bArr2, 0, bArr.length - 12);
        return bArr2;
    }

    /* JADX INFO: renamed from: a */
    private static String m57400a(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 24) {
            C12763b.m57457f(TAG, "IV is invalid.");
            return "";
        }
        return str.substring(0, 24);
    }

    /* JADX INFO: renamed from: b */
    private static String m57404b(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 24) {
            return "";
        }
        return str.substring(24);
    }

    public static String decryptWithCryptHead(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16) {
            String strM57397c = AesCbc.m57397c(str);
            if ("".equals(strM57397c)) {
                return "";
            }
            int iIndexOf = strM57397c.indexOf(58);
            if (iIndexOf >= 0) {
                return decrypt(HexUtil.byteArray2HexStr(HexUtil.hexStr2ByteArray(strM57397c.substring(iIndexOf + 1))), bArr, HexUtil.hexStr2ByteArray(strM57397c.substring(0, iIndexOf)));
            }
            C12763b.m57457f(TAG, " gcm cipherText data missing colon");
        }
        return "";
    }

    public static String decryptWithCryptHead(byte[] bArr, byte[] bArr2) {
        try {
            return new String(decryptWithCryptHeadReturnByte(bArr, bArr2), "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            C12763b.m57457f(TAG, "UnsupportedEncodingException");
            return "";
        }
    }

    public static byte[] decryptWithCryptHeadReturnByte(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null || bArr2.length < 16) {
            return new byte[0];
        }
        byte[] bArrM57398c = AesCbc.m57398c(bArr);
        if (bArrM57398c.length == 0) {
            return new byte[0];
        }
        int iM57406d = m57406d(bArrM57398c);
        if (iM57406d >= 0) {
            byte[] bArrCopyOf = Arrays.copyOf(bArrM57398c, iM57406d);
            int length = (bArrM57398c.length - bArrCopyOf.length) - 1;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArrM57398c, iM57406d + 1, bArr3, 0, length);
            return decrypt(bArr3, bArr2, bArrCopyOf);
        }
        C12763b.m57457f(TAG, " gcm cipherText data missing colon");
        return new byte[0];
    }

    /* JADX INFO: renamed from: d */
    private static int m57406d(byte[] bArr) {
        return bArr[12] == 58 ? 12 : -1;
    }

    public static AlgorithmParameterSpec getGcmAlgorithmParams(byte[] bArr) {
        return new GCMParameterSpec(128, bArr);
    }
}
