package com.huawei.secure.android.common.encrypt.aes;

import com.huawei.secure.android.common.encrypt.utils.C12763b;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public class CipherUtil {
    private static final String TAG = "CipherUtil";

    /* JADX INFO: renamed from: g */
    private static final String f53735g = "AES/CBC/PKCS5Padding";

    /* JADX INFO: renamed from: h */
    private static final String f53736h = "AES";

    /* JADX INFO: renamed from: i */
    private static final String f53737i = "";

    /* JADX INFO: renamed from: k */
    private static final int f53738k = 16;

    /* JADX INFO: renamed from: l */
    private static final String f53739l = "AES/GCM/NoPadding";

    /* JADX INFO: renamed from: m */
    private static final int f53740m = 16;

    /* JADX INFO: renamed from: n */
    private static final int f53741n = 12;

    public static Cipher getAesGcmEncryptCipher(byte[] bArr) {
        byte[] bArrGenerateSecureRandom = EncryptUtil.generateSecureRandom(12);
        C12763b.m57454c(TAG, "getEncryptCipher: iv is : " + HexUtil.byteArray2HexStr(bArrGenerateSecureRandom));
        return getAesGcmEncryptCipher(bArr, bArrGenerateSecureRandom);
    }

    public static int getAesGcmEncryptContentLen(byte[] bArr, byte[] bArr2) {
        return getAesGcmEncryptContentLen(bArr, bArr2, EncryptUtil.generateSecureRandom(12));
    }

    public static Cipher getAesGcmDecryptCipher(byte[] bArr, Cipher cipher) {
        return getAesGcmDecryptCipher(bArr, cipher.getIV());
    }

    public static Cipher getAesCbcEncryptCipher(byte[] bArr) {
        return getAesCbcEncryptCipher(bArr, EncryptUtil.generateSecureRandom(16));
    }

    public static int getAesCbcEncryptContentLen(byte[] bArr, byte[] bArr2) {
        return getAesCbcEncryptContentLen(bArr, bArr2, EncryptUtil.generateSecureRandom(16));
    }

    public static Cipher getAesCbcDecryptCipher(byte[] bArr, Cipher cipher) {
        return getAesCbcDecryptCipher(bArr, cipher.getIV());
    }

    public static Cipher getAesGcmEncryptCipher(byte[] bArr, byte[] bArr2) {
        return m57408a(bArr, bArr2, 1);
    }

    public static int getAesGcmEncryptContentLen(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return m57407a(getAesGcmEncryptCipher(bArr2, bArr3), bArr);
    }

    public static Cipher getAesGcmDecryptCipher(byte[] bArr, byte[] bArr2) {
        return m57408a(bArr, bArr2, 2);
    }

    public static Cipher getAesCbcEncryptCipher(byte[] bArr, byte[] bArr2) {
        return m57410b(bArr, bArr2, 1);
    }

    public static int getAesCbcEncryptContentLen(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return m57407a(getAesCbcEncryptCipher(bArr2, bArr3), bArr);
    }

    public static Cipher getAesCbcDecryptCipher(byte[] bArr, byte[] bArr2) {
        return m57410b(bArr, bArr2, 2);
    }

    /* JADX INFO: renamed from: a */
    private static Cipher m57408a(byte[] bArr, byte[] bArr2, int i) {
        return m57409a(bArr, bArr2, i, f53739l);
    }

    /* JADX INFO: renamed from: b */
    private static Cipher m57410b(byte[] bArr, byte[] bArr2, int i) {
        return m57409a(bArr, bArr2, i, f53735g);
    }

    /* JADX INFO: renamed from: a */
    private static Cipher m57409a(byte[] bArr, byte[] bArr2, int i, String str) {
        AlgorithmParameterSpec ivParameterSpec;
        if (bArr == null || bArr.length < 16 || bArr2 == null || bArr2.length < 12 || !AesGcm.isBuildVersionHigherThan19()) {
            C12763b.m57457f(TAG, "gcm encrypt param is not right");
            return null;
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            Cipher cipher = Cipher.getInstance(str);
            if (f53739l.equals(str)) {
                ivParameterSpec = AesGcm.getGcmAlgorithmParams(bArr2);
            } else {
                ivParameterSpec = new IvParameterSpec(bArr2);
            }
            cipher.init(i, secretKeySpec, ivParameterSpec);
            return cipher;
        } catch (GeneralSecurityException e) {
            C12763b.m57457f(TAG, "GCM encrypt data error" + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m57407a(Cipher cipher, byte[] bArr) {
        if (cipher == null || bArr == null) {
            return -1;
        }
        return cipher.getOutputSize(bArr.length);
    }

    public static int getContent(Cipher cipher, byte[] bArr, byte[] bArr2) {
        if (cipher == null || bArr == null) {
            C12763b.m57457f(TAG, "getEncryptCOntent: cipher is null or content is null");
            return -1;
        }
        try {
            return cipher.doFinal(bArr, 0, bArr.length, bArr2);
        } catch (BadPaddingException unused) {
            C12763b.m57457f(TAG, "getContent: BadPaddingException");
            return -1;
        } catch (IllegalBlockSizeException unused2) {
            C12763b.m57457f(TAG, "getContent: IllegalBlockSizeException");
            return -1;
        } catch (ShortBufferException unused3) {
            C12763b.m57457f(TAG, "getContent: ShortBufferException");
            return -1;
        }
    }

    public static byte[] getContent(Cipher cipher, byte[] bArr) {
        if (cipher == null || bArr == null) {
            C12763b.m57457f(TAG, "getEncryptCOntent: cipher is null or content is null");
            return new byte[0];
        }
        try {
            return cipher.doFinal(bArr, 0, bArr.length);
        } catch (BadPaddingException unused) {
            C12763b.m57457f(TAG, "getContent: BadPaddingException");
            return new byte[0];
        } catch (IllegalBlockSizeException unused2) {
            C12763b.m57457f(TAG, "getContent: IllegalBlockSizeException");
            return new byte[0];
        }
    }
}
