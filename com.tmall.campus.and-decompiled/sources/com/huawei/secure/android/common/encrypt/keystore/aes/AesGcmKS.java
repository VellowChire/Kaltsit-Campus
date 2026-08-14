package com.huawei.secure.android.common.encrypt.keystore.aes;

import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.C12763b;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: loaded from: classes5.dex */
public class AesGcmKS {

    /* JADX INFO: renamed from: C */
    private static final String f53765C = "AndroidKeyStore";

    /* JADX INFO: renamed from: F */
    private static final int f53766F = 256;
    private static final String TAG = "AesGcmKS";

    /* JADX INFO: renamed from: i */
    private static final String f53767i = "";

    /* JADX INFO: renamed from: l */
    private static final String f53768l = "AES/GCM/NoPadding";

    /* JADX INFO: renamed from: n */
    private static final int f53769n = 12;

    private static boolean isBuildVersionHigherThan22() {
        return true;
    }

    public static String encrypt(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C12763b.m57457f(TAG, "alias or encrypt content is null");
            return "";
        }
        try {
            return HexUtil.byteArray2HexStr(encrypt(str, str2.getBytes("UTF-8")));
        } catch (UnsupportedEncodingException e) {
            C12763b.m57457f(TAG, "encrypt: UnsupportedEncodingException : " + e.getMessage());
            return "";
        }
    }

    public static String decrypt(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C12763b.m57457f(TAG, "alias or encrypt content is null");
            return "";
        }
        try {
            return new String(decrypt(str, HexUtil.hexStr2ByteArray(str2)), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            C12763b.m57457f(TAG, "decrypt: UnsupportedEncodingException : " + e.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    private static synchronized SecretKey m57417e(String str) {
        SecretKey secretKeyGenerateKey;
        secretKeyGenerateKey = null;
        try {
            try {
                try {
                    try {
                        try {
                            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                            keyStore.load(null);
                            Key key = keyStore.getKey(str, null);
                            if (key != null && (key instanceof SecretKey)) {
                                secretKeyGenerateKey = (SecretKey) key;
                            } else {
                                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                                keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
                                secretKeyGenerateKey = keyGenerator.generateKey();
                            }
                        } catch (KeyStoreException e) {
                            C12763b.m57457f(TAG, "KeyStoreException : " + e.getMessage());
                        } catch (Exception e2) {
                            C12763b.m57457f(TAG, "Exception: " + e2.getMessage());
                        }
                    } catch (InvalidAlgorithmParameterException e3) {
                        C12763b.m57457f(TAG, "InvalidAlgorithmParameterException : " + e3.getMessage());
                    } catch (CertificateException e4) {
                        C12763b.m57457f(TAG, "CertificateException : " + e4.getMessage());
                    }
                } catch (IOException e5) {
                    C12763b.m57457f(TAG, "IOException : " + e5.getMessage());
                } catch (NoSuchAlgorithmException e6) {
                    C12763b.m57457f(TAG, "NoSuchAlgorithmException : " + e6.getMessage());
                }
            } catch (NoSuchProviderException e7) {
                C12763b.m57457f(TAG, "NoSuchProviderException : " + e7.getMessage());
            } catch (UnrecoverableKeyException e8) {
                C12763b.m57457f(TAG, "UnrecoverableKeyException : " + e8.getMessage());
            }
        } catch (Throwable th) {
            throw th;
        }
        return secretKeyGenerateKey;
    }

    public static byte[] encrypt(String str, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (TextUtils.isEmpty(str) || bArr == null) {
            C12763b.m57457f(TAG, "alias or encrypt content is null");
            return bArr2;
        }
        if (!isBuildVersionHigherThan22()) {
            C12763b.m57457f(TAG, "sdk version is too low");
            return bArr2;
        }
        try {
            Cipher cipher = Cipher.getInstance(f53768l);
            SecretKey secretKeyM57417e = m57417e(str);
            if (secretKeyM57417e == null) {
                C12763b.m57457f(TAG, "Encrypt secret key is null");
                return bArr2;
            }
            cipher.init(1, secretKeyM57417e);
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            byte[] iv = cipher.getIV();
            if (iv != null && iv.length == 12) {
                byte[] bArrCopyOf = Arrays.copyOf(iv, iv.length + bArrDoFinal.length);
                System.arraycopy(bArrDoFinal, 0, bArrCopyOf, iv.length, bArrDoFinal.length);
                return bArrCopyOf;
            }
            C12763b.m57457f(TAG, "IV is invalid.");
            return bArr2;
        } catch (InvalidKeyException e) {
            C12763b.m57457f(TAG, "InvalidKeyException : " + e.getMessage());
            return bArr2;
        } catch (NoSuchAlgorithmException e2) {
            C12763b.m57457f(TAG, "NoSuchAlgorithmException : " + e2.getMessage());
            return bArr2;
        } catch (BadPaddingException e3) {
            C12763b.m57457f(TAG, "BadPaddingException : " + e3.getMessage());
            return bArr2;
        } catch (IllegalBlockSizeException e4) {
            C12763b.m57457f(TAG, "IllegalBlockSizeException : " + e4.getMessage());
            return bArr2;
        } catch (NoSuchPaddingException e5) {
            C12763b.m57457f(TAG, "NoSuchPaddingException : " + e5.getMessage());
            return bArr2;
        } catch (Exception e6) {
            C12763b.m57457f(TAG, "Exception: " + e6.getMessage());
            return bArr2;
        }
    }

    public static byte[] decrypt(String str, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (TextUtils.isEmpty(str) || bArr == null) {
            C12763b.m57457f(TAG, "alias or encrypt content is null");
            return bArr2;
        }
        if (!isBuildVersionHigherThan22()) {
            C12763b.m57457f(TAG, "sdk version is too low");
            return bArr2;
        }
        if (bArr.length <= 12) {
            C12763b.m57457f(TAG, "Decrypt source data is invalid.");
            return bArr2;
        }
        SecretKey secretKeyM57417e = m57417e(str);
        if (secretKeyM57417e == null) {
            C12763b.m57457f(TAG, "Decrypt secret key is null");
            return bArr2;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
        try {
            Cipher cipher = Cipher.getInstance(f53768l);
            cipher.init(2, secretKeyM57417e, new GCMParameterSpec(128, bArrCopyOf));
            return cipher.doFinal(bArr, 12, bArr.length - 12);
        } catch (InvalidAlgorithmParameterException e) {
            C12763b.m57457f(TAG, "InvalidAlgorithmParameterException : " + e.getMessage());
            return bArr2;
        } catch (InvalidKeyException e2) {
            C12763b.m57457f(TAG, "InvalidKeyException : " + e2.getMessage());
            return bArr2;
        } catch (NoSuchAlgorithmException e3) {
            C12763b.m57457f(TAG, "NoSuchAlgorithmException : " + e3.getMessage());
            return bArr2;
        } catch (BadPaddingException e4) {
            C12763b.m57457f(TAG, "BadPaddingException : " + e4.getMessage());
            return bArr2;
        } catch (IllegalBlockSizeException e5) {
            C12763b.m57457f(TAG, "IllegalBlockSizeException : " + e5.getMessage());
            return bArr2;
        } catch (NoSuchPaddingException e6) {
            C12763b.m57457f(TAG, "NoSuchPaddingException : " + e6.getMessage());
            return bArr2;
        } catch (Exception e7) {
            C12763b.m57457f(TAG, "Exception: " + e7.getMessage());
            return bArr2;
        }
    }
}
