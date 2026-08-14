package com.huawei.secure.android.common.encrypt.keystore.rsa;

import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Base64;
import com.huawei.secure.android.common.encrypt.utils.C12763b;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RSAEncryptKS {

    /* JADX INFO: renamed from: C */
    private static final String f53770C = "AndroidKeyStore";

    /* JADX INFO: renamed from: G */
    private static final String f53771G = "RSA/ECB/OAEPWithSHA-256AndMGF1Padding";

    /* JADX INFO: renamed from: H */
    private static final int f53772H = 2048;

    /* JADX INFO: renamed from: I */
    private static final int f53773I = 3072;
    private static final String TAG = "RSAEncryptKS";

    /* JADX INFO: renamed from: i */
    private static final String f53774i = "";

    private static boolean isBuildVersionHigherThan22() {
        return true;
    }

    @Deprecated
    public static String encrypt(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            try {
                return Base64.encodeToString(encrypt(str, str2.getBytes("UTF-8")), 0);
            } catch (UnsupportedEncodingException e) {
                C12763b.m57457f(TAG, "UnsupportedEncodingException: " + e.getMessage());
                return "";
            }
        }
        return "";
    }

    @Deprecated
    public static String decrpyt(String str, String str2) {
        try {
            return new String(decrpyt(str, Base64.decode(str2, 0)), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            C12763b.m57457f(TAG, "UnsupportedEncodingException: " + e.getMessage());
            return "";
        } catch (Exception e2) {
            C12763b.m57457f(TAG, "Exception: " + e2.getMessage());
            return "";
        }
    }

    @Deprecated
    public static byte[] encrypt(String str, byte[] bArr) {
        return m57419a(str, bArr, false);
    }

    @Deprecated
    public static byte[] decrpyt(String str, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (TextUtils.isEmpty(str) || bArr == null) {
            C12763b.m57457f(TAG, "alias or encrypted content is null");
            return bArr2;
        }
        if (!isBuildVersionHigherThan22()) {
            C12763b.m57457f(TAG, "sdk version is too low");
            return bArr2;
        }
        PrivateKey privateKey = getPrivateKey(str);
        if (privateKey == null) {
            C12763b.m57457f(TAG, "Private key is null");
            return bArr2;
        }
        try {
            Cipher cipher = Cipher.getInstance(f53771G);
            cipher.init(2, privateKey, new OAEPParameterSpec("SHA-256", "MGF1", new MGF1ParameterSpec("SHA-1"), PSource.PSpecified.DEFAULT));
            return cipher.doFinal(bArr);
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

    public static String encryptNew(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            try {
                return Base64.encodeToString(encryptNew(str, str2.getBytes("UTF-8")), 0);
            } catch (UnsupportedEncodingException e) {
                C12763b.m57457f(TAG, "UnsupportedEncodingException: " + e.getMessage());
                return "";
            }
        }
        return "";
    }

    public static String decrpytNew(String str, String str2) {
        try {
            return new String(decrpytNew(str, Base64.decode(str2, 0)), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            C12763b.m57457f(TAG, "UnsupportedEncodingException: " + e.getMessage());
            return "";
        } catch (Exception e2) {
            C12763b.m57457f(TAG, "Exception: " + e2.getMessage());
            return "";
        }
    }

    public static byte[] encryptNew(String str, byte[] bArr) {
        return m57419a(str, bArr, true);
    }

    public static byte[] decrpytNew(String str, byte[] bArr) {
        return decrpyt(str, bArr);
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m57419a(String str, byte[] bArr, boolean z) {
        byte[] bArr2 = new byte[0];
        if (TextUtils.isEmpty(str) || bArr == null) {
            C12763b.m57457f(TAG, "alias or content is null");
            return bArr2;
        }
        if (!isBuildVersionHigherThan22()) {
            C12763b.m57457f(TAG, "sdk version is too low");
            return bArr2;
        }
        PublicKey publicKeyM57420b = m57420b(str, z);
        if (publicKeyM57420b == null) {
            C12763b.m57457f(TAG, "Public key is null");
            return bArr2;
        }
        try {
            Cipher cipher = Cipher.getInstance(f53771G);
            cipher.init(1, publicKeyM57420b, new OAEPParameterSpec("SHA-256", "MGF1", new MGF1ParameterSpec("SHA-1"), PSource.PSpecified.DEFAULT));
            return cipher.doFinal(bArr);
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

    /* JADX INFO: renamed from: a */
    private static synchronized KeyPair m57418a(String str, boolean z) {
        KeyPair keyPairGenerateKeyPair = null;
        if (m57422g(str)) {
            C12763b.m57457f(TAG, "Key pair exits");
            return null;
        }
        C12763b.m57455d(TAG, "generate key pair.");
        try {
            try {
                try {
                    KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                    if (!z) {
                        keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(str, 2).setDigests("SHA-256", "SHA-512").setEncryptionPaddings("OAEPPadding").setKeySize(2048).build());
                    } else {
                        keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(str, 2).setDigests("SHA-256", "SHA-512").setEncryptionPaddings("OAEPPadding").setKeySize(f53773I).build());
                    }
                    keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                } catch (Exception e) {
                    C12763b.m57457f(TAG, "Exception: " + e.getMessage());
                }
            } catch (InvalidAlgorithmParameterException e2) {
                C12763b.m57457f(TAG, "InvalidAlgorithmParameterException: " + e2.getMessage());
            }
        } catch (NoSuchAlgorithmException e3) {
            C12763b.m57457f(TAG, "NoSuchAlgorithmException: " + e3.getMessage());
        } catch (NoSuchProviderException e4) {
            C12763b.m57457f(TAG, "NoSuchProviderException: " + e4.getMessage());
        }
        return keyPairGenerateKeyPair;
    }

    /* JADX INFO: renamed from: b */
    private static PublicKey m57420b(String str, boolean z) {
        if (!m57422g(str)) {
            m57418a(str, z);
        }
        Certificate certificateM57421f = m57421f(str);
        if (certificateM57421f != null) {
            return certificateM57421f.getPublicKey();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private static Certificate m57421f(String str) {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore.getCertificate(str);
        } catch (IOException e) {
            C12763b.m57457f(TAG, "IOException: " + e.getMessage());
            return null;
        } catch (KeyStoreException e2) {
            C12763b.m57457f(TAG, "KeyStoreException: " + e2.getMessage());
            return null;
        } catch (NoSuchAlgorithmException e3) {
            C12763b.m57457f(TAG, "NoSuchAlgorithmException: " + e3.getMessage());
            return null;
        } catch (CertificateException e4) {
            C12763b.m57457f(TAG, "CertificateException: " + e4.getMessage());
            return null;
        } catch (Exception e5) {
            C12763b.m57457f(TAG, "Exception: " + e5.getMessage());
            return null;
        }
    }

    private static PrivateKey getPrivateKey(String str) {
        if (!m57422g(str)) {
            return null;
        }
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return (PrivateKey) keyStore.getKey(str, null);
        } catch (IOException e) {
            C12763b.m57457f(TAG, "IOException: " + e.getMessage());
            return null;
        } catch (KeyStoreException e2) {
            C12763b.m57457f(TAG, "KeyStoreException: " + e2.getMessage());
            return null;
        } catch (NoSuchAlgorithmException e3) {
            C12763b.m57457f(TAG, "NoSuchAlgorithmException: " + e3.getMessage());
            return null;
        } catch (UnrecoverableKeyException e4) {
            C12763b.m57457f(TAG, "UnrecoverableKeyException: " + e4.getMessage());
            return null;
        } catch (CertificateException e5) {
            C12763b.m57457f(TAG, "CertificateException: " + e5.getMessage());
            return null;
        } catch (Exception e6) {
            C12763b.m57457f(TAG, "Exception: " + e6.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private static boolean m57422g(String str) {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore.getKey(str, null) != null;
        } catch (IOException e) {
            C12763b.m57457f(TAG, "IOException: " + e.getMessage());
            return false;
        } catch (KeyStoreException e2) {
            C12763b.m57457f(TAG, "KeyStoreException: " + e2.getMessage());
            return false;
        } catch (NoSuchAlgorithmException e3) {
            C12763b.m57457f(TAG, "NoSuchAlgorithmException: " + e3.getMessage());
            return false;
        } catch (UnrecoverableKeyException e4) {
            C12763b.m57457f(TAG, "UnrecoverableKeyException: " + e4.getMessage());
            return false;
        } catch (CertificateException e5) {
            C12763b.m57457f(TAG, "CertificateException: " + e5.getMessage());
            return false;
        } catch (Exception e6) {
            C12763b.m57457f(TAG, "Exception: " + e6.getMessage());
            return false;
        }
    }
}
