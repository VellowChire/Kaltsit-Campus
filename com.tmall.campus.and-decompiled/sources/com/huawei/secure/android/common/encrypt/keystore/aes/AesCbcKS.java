package com.huawei.secure.android.common.encrypt.keystore.aes;

import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import com.ali.user.mobile.rpc.safe.AES;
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
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes5.dex */
public class AesCbcKS {

    /* JADX INFO: renamed from: C */
    private static final String f53760C = "AndroidKeyStore";

    /* JADX INFO: renamed from: D */
    private static final int f53761D = 16;

    /* JADX INFO: renamed from: E */
    private static final int f53762E = 256;
    private static final String TAG = "AesCbcKS";

    /* JADX INFO: renamed from: g */
    private static final String f53763g = "AES/CBC/PKCS7Padding";

    /* JADX INFO: renamed from: i */
    private static final String f53764i = "";

    private static boolean isBuildVersionHigherThan22() {
        return true;
    }

    public static String encrypt(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            C12763b.m57457f(TAG, "encrypt: content is null");
            return "";
        }
        try {
            return HexUtil.byteArray2HexStr(encrypt(str, str2.getBytes("UTF-8")));
        } catch (UnsupportedEncodingException unused) {
            C12763b.m57457f(TAG, "encrypt: UnsupportedEncodingException");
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
        } catch (UnsupportedEncodingException unused) {
            C12763b.m57457f(TAG, "encrypt: UnsupportedEncodingException");
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    private static synchronized SecretKey m57416e(String str) {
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
                                keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes(AES.BLOCK_MODE).setEncryptionPaddings(AES.PADDING).setKeySize(256).build());
                                secretKeyGenerateKey = keyGenerator.generateKey();
                            }
                        } catch (KeyStoreException e) {
                            C12763b.m57457f(TAG, "KeyStoreException: " + e.getMessage());
                        } catch (Exception e2) {
                            C12763b.m57457f(TAG, "Exception: " + e2.getMessage());
                        }
                    } catch (InvalidAlgorithmParameterException e3) {
                        C12763b.m57457f(TAG, "InvalidAlgorithmParameterException: " + e3.getMessage());
                    } catch (CertificateException e4) {
                        C12763b.m57457f(TAG, "CertificateException: " + e4.getMessage());
                    }
                } catch (IOException e5) {
                    C12763b.m57457f(TAG, "IOException: " + e5.getMessage());
                } catch (NoSuchAlgorithmException e6) {
                    C12763b.m57457f(TAG, "NoSuchAlgorithmException: " + e6.getMessage());
                }
            } catch (NoSuchProviderException e7) {
                C12763b.m57457f(TAG, "NoSuchProviderException: " + e7.getMessage());
            } catch (UnrecoverableKeyException e8) {
                C12763b.m57457f(TAG, "UnrecoverableKeyException: " + e8.getMessage());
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
            Cipher cipher = Cipher.getInstance(f53763g);
            SecretKey secretKeyM57416e = m57416e(str);
            if (secretKeyM57416e == null) {
                C12763b.m57457f(TAG, "encrypt secret key is null");
                return bArr2;
            }
            cipher.init(1, secretKeyM57416e);
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            byte[] iv = cipher.getIV();
            if (iv != null && iv.length == 16) {
                byte[] bArrCopyOf = Arrays.copyOf(iv, iv.length + bArrDoFinal.length);
                System.arraycopy(bArrDoFinal, 0, bArrCopyOf, iv.length, bArrDoFinal.length);
                return bArrCopyOf;
            }
            C12763b.m57457f(TAG, "IV is invalid.");
            return bArr2;
        } catch (InvalidKeyException e) {
            C12763b.m57457f(TAG, "InvalidKeyException: " + e.getMessage());
            return bArr2;
        } catch (NoSuchAlgorithmException e2) {
            C12763b.m57457f(TAG, "NoSuchAlgorithmException: " + e2.getMessage());
            return bArr2;
        } catch (BadPaddingException e3) {
            C12763b.m57457f(TAG, "BadPaddingException: " + e3.getMessage());
            return bArr2;
        } catch (IllegalBlockSizeException e4) {
            C12763b.m57457f(TAG, "IllegalBlockSizeException: " + e4.getMessage());
            return bArr2;
        } catch (NoSuchPaddingException e5) {
            C12763b.m57457f(TAG, "NoSuchPaddingException: " + e5.getMessage());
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
        if (bArr.length <= 16) {
            C12763b.m57457f(TAG, "Decrypt source data is invalid.");
            return bArr2;
        }
        SecretKey secretKeyM57416e = m57416e(str);
        if (secretKeyM57416e == null) {
            C12763b.m57457f(TAG, "decrypt secret key is null");
            return bArr2;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 16);
        try {
            Cipher cipher = Cipher.getInstance(f53763g);
            cipher.init(2, secretKeyM57416e, new IvParameterSpec(bArrCopyOf));
            return cipher.doFinal(bArr, 16, bArr.length - 16);
        } catch (InvalidAlgorithmParameterException e) {
            C12763b.m57457f(TAG, "InvalidAlgorithmParameterException: " + e.getMessage());
            return bArr2;
        } catch (InvalidKeyException e2) {
            C12763b.m57457f(TAG, "InvalidKeyException: " + e2.getMessage());
            return bArr2;
        } catch (NoSuchAlgorithmException e3) {
            C12763b.m57457f(TAG, "NoSuchAlgorithmException: " + e3.getMessage());
            return bArr2;
        } catch (BadPaddingException e4) {
            C12763b.m57457f(TAG, "BadPaddingException: " + e4.getMessage());
            return bArr2;
        } catch (IllegalBlockSizeException e5) {
            C12763b.m57457f(TAG, "IllegalBlockSizeException: " + e5.getMessage());
            return bArr2;
        } catch (NoSuchPaddingException e6) {
            C12763b.m57457f(TAG, "NoSuchPaddingException: " + e6.getMessage());
            return bArr2;
        } catch (Exception e7) {
            C12763b.m57457f(TAG, "Exception: " + e7.getMessage());
            return bArr2;
        }
    }
}
