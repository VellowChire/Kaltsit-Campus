package com.huawei.secure.android.common.encrypt.hash;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.C12763b;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public abstract class PBKDF2 {

    /* JADX INFO: renamed from: A */
    private static final int f53749A = 1000;
    private static final String TAG = "PBKDF2";

    /* JADX INFO: renamed from: i */
    private static final String f53750i = "";

    /* JADX INFO: renamed from: u */
    private static final String f53751u = "PBKDF2WithHmacSHA1";

    /* JADX INFO: renamed from: v */
    private static final String f53752v = "PBKDF2WithHmacSHA256";

    /* JADX INFO: renamed from: w */
    private static final int f53753w = 8;

    /* JADX INFO: renamed from: x */
    private static final int f53754x = 16;

    /* JADX INFO: renamed from: y */
    private static final int f53755y = 32;

    /* JADX INFO: renamed from: z */
    private static final int f53756z = 10000;

    @Deprecated
    public static String pbkdf2Encrypt(String str) {
        return pbkdf2Encrypt(str, 10000);
    }

    @Deprecated
    public static String pbkdf2Encrypt(String str, int i) {
        return pbkdf2Encrypt(str, EncryptUtil.generateSecureRandom(8), i, 32);
    }

    @Deprecated
    public static String pbkdf2Encrypt(String str, byte[] bArr, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            C12763b.m57457f(TAG, "pwd is null.");
            return "";
        }
        if (i < 1000) {
            C12763b.m57457f(TAG, "iterations times is not enough.");
            return "";
        }
        if (bArr == null || bArr.length < 8) {
            C12763b.m57457f(TAG, "salt parameter is null or length is not enough");
            return "";
        }
        if (i2 < 32) {
            C12763b.m57457f(TAG, "cipherLen length is not enough");
            return "";
        }
        return HexUtil.byteArray2HexStr(bArr) + HexUtil.byteArray2HexStr(pbkdf2(str.toCharArray(), bArr, i, i2 * 8));
    }

    @Deprecated
    public static boolean validatePassword(String str, String str2) {
        return validatePassword(str, str2, 10000);
    }

    @Deprecated
    public static boolean validatePassword(String str, String str2, int i) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str2.length() < 16) {
            return false;
        }
        return m57414b(pbkdf2(str.toCharArray(), HexUtil.hexStr2ByteArray(str2.substring(0, 16)), i, 256), HexUtil.hexStr2ByteArray(str2.substring(16)));
    }

    public static byte[] pbkdf2(char[] cArr, byte[] bArr, int i, int i2) {
        return m57413a(cArr, bArr, i, i2, false);
    }

    public static byte[] pbkdf2SHA256(char[] cArr, byte[] bArr, int i, int i2) {
        return m57413a(cArr, bArr, i, i2, true);
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m57413a(char[] cArr, byte[] bArr, int i, int i2, boolean z) {
        SecretKeyFactory secretKeyFactory;
        try {
            PBEKeySpec pBEKeySpec = new PBEKeySpec(cArr, bArr, i, i2);
            if (z) {
                secretKeyFactory = SecretKeyFactory.getInstance(f53752v);
            } else {
                secretKeyFactory = SecretKeyFactory.getInstance(f53751u);
            }
            return secretKeyFactory.generateSecret(pBEKeySpec).getEncoded();
        } catch (NoSuchAlgorithmException e) {
            e = e;
            C12763b.m57457f(TAG, "pbkdf exception : " + e.getMessage());
            return new byte[0];
        } catch (InvalidKeySpecException e2) {
            e = e2;
            C12763b.m57457f(TAG, "pbkdf exception : " + e.getMessage());
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m57414b(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return false;
        }
        int length = bArr.length ^ bArr2.length;
        for (int i = 0; i < bArr.length && i < bArr2.length; i++) {
            length |= bArr[i] ^ bArr2[i];
        }
        return length == 0;
    }

    public static String pbkdf2EncryptNew(String str) {
        return pbkdf2EncryptNew(str, 10000);
    }

    public static String pbkdf2EncryptNew(String str, int i) {
        return pbkdf2EncryptNew(str, EncryptUtil.generateSecureRandom(16), i, 32);
    }

    public static String pbkdf2EncryptNew(String str, byte[] bArr, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            C12763b.m57457f(TAG, "pwd is null.");
            return "";
        }
        if (i < 1000) {
            C12763b.m57457f(TAG, "iterations times is not enough.");
            return "";
        }
        if (bArr == null || bArr.length < 16) {
            C12763b.m57457f(TAG, "salt parameter is null or length is not enough");
            return "";
        }
        if (i2 < 32) {
            C12763b.m57457f(TAG, "cipherLen length is not enough");
            return "";
        }
        C12763b.m57455d(TAG, "sha 256");
        return HexUtil.byteArray2HexStr(bArr) + HexUtil.byteArray2HexStr(pbkdf2SHA256(str.toCharArray(), bArr, i, i2 * 8));
    }

    public static boolean validatePasswordNew(String str, String str2) {
        return validatePasswordNew(str, str2, 10000);
    }

    public static boolean validatePasswordNew(String str, String str2, int i) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str2.length() < 32) {
            return false;
        }
        return m57414b(pbkdf2SHA256(str.toCharArray(), HexUtil.hexStr2ByteArray(str2.substring(0, 32)), i, 256), HexUtil.hexStr2ByteArray(str2.substring(32)));
    }
}
