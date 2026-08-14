package com.huawei.secure.android.common.encrypt.aes;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.C12763b;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public final class AesCbc {
    private static final String TAG = "AesCbc";

    /* JADX INFO: renamed from: f */
    private static final String f53722f = "security:";

    /* JADX INFO: renamed from: g */
    private static final String f53723g = "AES/CBC/PKCS5Padding";

    /* JADX INFO: renamed from: h */
    private static final String f53724h = "AES";

    /* JADX INFO: renamed from: i */
    private static final String f53725i = "";

    /* JADX INFO: renamed from: j */
    private static final int f53726j = 16;

    /* JADX INFO: renamed from: k */
    private static final int f53727k = 16;

    private AesCbc() {
    }

    public static String encrypt(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C12763b.m57457f(TAG, "cbc encrypt param is not right");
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
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C12763b.m57457f(TAG, "content or key is null");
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
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length < 16) {
            C12763b.m57457f(TAG, "cbc encrypt param is not right");
            return "";
        }
        byte[] bArrGenerateSecureRandom = EncryptUtil.generateSecureRandom(16);
        byte[] bArrM57392a = m57392a(str, bArr, bArrGenerateSecureRandom);
        return (bArrM57392a == null || bArrM57392a.length == 0) ? "" : m57391a(HexUtil.byteArray2HexStr(bArrGenerateSecureRandom), HexUtil.byteArray2HexStr(bArrM57392a));
    }

    public static String decrypt(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16) {
            String strM57390a = m57390a(str);
            String strM57395b = m57395b(str);
            if (TextUtils.isEmpty(strM57390a) || TextUtils.isEmpty(strM57395b)) {
                C12763b.m57457f(TAG, "ivParameter or encrypedWord is null");
            } else {
                return decrypt(strM57395b, bArr, HexUtil.hexStr2ByteArray(strM57390a));
            }
        }
        return "";
    }

    public static String encrypt(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            C12763b.m57457f(TAG, "cbc encrypt param is not right");
            return "";
        }
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
        byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str3);
        if (bArrHexStr2ByteArray.length < 16 || bArrHexStr2ByteArray2.length < 16) {
            C12763b.m57457f(TAG, "key length or ivParameter length is not right");
            return "";
        }
        return encrypt(str, bArrHexStr2ByteArray, bArrHexStr2ByteArray2);
    }

    public static String decrypt(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            C12763b.m57457f(TAG, "cbc decrypt param is not right");
            return "";
        }
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
        byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str3);
        if (bArrHexStr2ByteArray.length < 16 || bArrHexStr2ByteArray2.length < 16) {
            C12763b.m57457f(TAG, "key length or ivParameter is not right");
            return "";
        }
        return decrypt(str, bArrHexStr2ByteArray, bArrHexStr2ByteArray2);
    }

    public static String encrypt(String str, byte[] bArr, byte[] bArr2) {
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length < 16 || bArr2 == null || bArr2.length < 16) {
            C12763b.m57457f(TAG, "cbc encrypt param is not right");
            return "";
        }
        return HexUtil.byteArray2HexStr(m57392a(str, bArr, bArr2));
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m57392a(String str, byte[] bArr, byte[] bArr2) {
        if (TextUtils.isEmpty(str)) {
            C12763b.m57457f(TAG, "cbc encrypt param is not right");
            return new byte[0];
        }
        try {
            return encrypt(str.getBytes("UTF-8"), bArr, bArr2);
        } catch (UnsupportedEncodingException e) {
            C12763b.m57457f(TAG, " cbc encrypt data error" + e.getMessage());
            return new byte[0];
        }
    }

    public static String decrypt(String str, byte[] bArr, byte[] bArr2) {
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length < 16 || bArr2 == null || bArr2.length < 16) {
            C12763b.m57457f(TAG, "cbc decrypt param is not right");
            return "";
        }
        try {
            return new String(decrypt(HexUtil.hexStr2ByteArray(str), bArr, bArr2), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            C12763b.m57457f(TAG, " cbc decrypt data error" + e.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m57391a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                return str2.substring(0, 6) + str.substring(0, 6) + str2.substring(6, 10) + str.substring(6, 16) + str2.substring(10, 16) + str.substring(16) + str2.substring(16);
            } catch (Exception e) {
                C12763b.m57457f(TAG, "mix exception: " + e.getMessage());
            }
        }
        return "";
    }

    public static byte[] encrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length < 16 || bArr3 == null || bArr3.length < 16) {
            C12763b.m57457f(TAG, "cbc encrypt param is not right");
            return new byte[0];
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        try {
            Cipher cipher = Cipher.getInstance(f53723g);
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArr3));
            return cipher.doFinal(bArr);
        } catch (InvalidAlgorithmParameterException e) {
            C12763b.m57457f(TAG, "InvalidAlgorithmParameterException: " + e.getMessage());
            return new byte[0];
        } catch (InvalidKeyException e2) {
            C12763b.m57457f(TAG, "InvalidKeyException: " + e2.getMessage());
            return new byte[0];
        } catch (NoSuchAlgorithmException e3) {
            C12763b.m57457f(TAG, "NoSuchAlgorithmException: " + e3.getMessage());
            return new byte[0];
        } catch (BadPaddingException e4) {
            C12763b.m57457f(TAG, "BadPaddingException: " + e4.getMessage());
            return new byte[0];
        } catch (IllegalBlockSizeException e5) {
            C12763b.m57457f(TAG, "IllegalBlockSizeException: " + e5.getMessage());
            return new byte[0];
        } catch (NoSuchPaddingException e6) {
            C12763b.m57457f(TAG, "NoSuchPaddingException: " + e6.getMessage());
            return new byte[0];
        }
    }

    public static byte[] decrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length < 16 || bArr3 == null || bArr3.length < 16) {
            C12763b.m57457f(TAG, "cbc decrypt param is not right");
            return new byte[0];
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        try {
            Cipher cipher = Cipher.getInstance(f53723g);
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
            return cipher.doFinal(bArr);
        } catch (InvalidAlgorithmParameterException e) {
            C12763b.m57457f(TAG, "InvalidAlgorithmParameterException: " + e.getMessage());
            return new byte[0];
        } catch (InvalidKeyException e2) {
            C12763b.m57457f(TAG, "InvalidKeyException: " + e2.getMessage());
            return new byte[0];
        } catch (NoSuchAlgorithmException e3) {
            C12763b.m57457f(TAG, "NoSuchAlgorithmException: " + e3.getMessage());
            return new byte[0];
        } catch (BadPaddingException e4) {
            C12763b.m57457f(TAG, "BadPaddingException: " + e4.getMessage());
            return new byte[0];
        } catch (IllegalBlockSizeException e5) {
            C12763b.m57457f(TAG, "IllegalBlockSizeException: " + e5.getMessage());
            return new byte[0];
        } catch (NoSuchPaddingException e6) {
            C12763b.m57457f(TAG, "NoSuchPaddingException: " + e6.getMessage());
            return new byte[0];
        }
    }

    public static byte[] encrypt(byte[] bArr, byte[] bArr2) {
        byte[] bArrGenerateSecureRandom = EncryptUtil.generateSecureRandom(16);
        return m57394a(bArrGenerateSecureRandom, encrypt(bArr, bArr2, bArrGenerateSecureRandom));
    }

    public static byte[] decrypt(byte[] bArr, byte[] bArr2) {
        return decrypt(m57396b(bArr), bArr2, m57393a(bArr));
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m57394a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m57393a(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 0, bArr2, 0, 16);
        return bArr2;
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m57396b(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length - 16];
        System.arraycopy(bArr, 16, bArr2, 0, bArr.length - 16);
        return bArr2;
    }

    /* JADX INFO: renamed from: a */
    private static String m57390a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return str.substring(6, 12) + str.substring(16, 26) + str.substring(32, 48);
        } catch (Exception e) {
            C12763b.m57457f(TAG, "getIv exception : " + e.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m57395b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return str.substring(0, 6) + str.substring(12, 16) + str.substring(26, 32) + str.substring(48);
        } catch (Exception e) {
            C12763b.m57457f(TAG, "get encryptword exception : " + e.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m57397c(String str) {
        return (TextUtils.isEmpty(str) || str.indexOf(f53722f) == -1) ? "" : str.substring(9);
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m57398c(byte[] bArr) {
        String str;
        try {
            str = new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            C12763b.m57457f(TAG, "stripCryptHead: exception : " + e.getMessage());
            str = "";
        }
        if (!str.startsWith(f53722f)) {
            return new byte[0];
        }
        if (bArr.length > 9) {
            int length = bArr.length - 9;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 9, bArr2, 0, length);
            return bArr2;
        }
        return new byte[0];
    }

    public static String decryptWithCryptHead(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16) {
            String strM57397c = m57397c(str);
            if ("".equals(strM57397c)) {
                return "";
            }
            int iIndexOf = strM57397c.indexOf(58);
            if (iIndexOf >= 0) {
                return decrypt(HexUtil.byteArray2HexStr(HexUtil.hexStr2ByteArray(strM57397c.substring(iIndexOf + 1))), bArr, HexUtil.hexStr2ByteArray(strM57397c.substring(0, iIndexOf)));
            }
            C12763b.m57457f(TAG, " cbc cipherText data missing colon");
        }
        return "";
    }

    public static String decryptWithCryptHead(byte[] bArr, byte[] bArr2) {
        try {
            return new String(decryptWithCryptHeadReturnByte(bArr, bArr2), "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            C12763b.m57457f(TAG, "decryptWithCryptHead UnsupportedEncodingException ");
            return "";
        }
    }

    public static byte[] decryptWithCryptHeadReturnByte(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null || bArr2.length < 16) {
            return new byte[0];
        }
        byte[] bArrM57398c = m57398c(bArr);
        if (bArrM57398c.length == 0) {
            return new byte[0];
        }
        int iM57399d = m57399d(bArrM57398c);
        if (iM57399d >= 0) {
            byte[] bArrCopyOf = Arrays.copyOf(bArrM57398c, iM57399d);
            int length = (bArrM57398c.length - bArrCopyOf.length) - 1;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArrM57398c, iM57399d + 1, bArr3, 0, length);
            return decrypt(bArr3, bArr2, bArrCopyOf);
        }
        C12763b.m57457f(TAG, " cbc cipherText data missing colon");
        return new byte[0];
    }

    /* JADX INFO: renamed from: d */
    private static int m57399d(byte[] bArr) {
        return bArr[16] == 58 ? 16 : -1;
    }
}
