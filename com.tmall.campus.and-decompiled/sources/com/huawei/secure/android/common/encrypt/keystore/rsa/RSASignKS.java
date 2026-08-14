package com.huawei.secure.android.common.encrypt.keystore.rsa;

import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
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
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableEntryException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RSASignKS {

    /* JADX INFO: renamed from: C */
    private static final String f53775C = "AndroidKeyStore";

    /* JADX INFO: renamed from: H */
    private static final int f53776H = 2048;

    /* JADX INFO: renamed from: I */
    private static final int f53777I = 3072;

    /* JADX INFO: renamed from: J */
    private static final String f53778J = "SHA256withRSA/PSS";
    private static final String TAG = "RSASignKS";

    /* JADX INFO: renamed from: i */
    private static final String f53779i = "";

    public static boolean isBuildVersionHigherThan22() {
        return true;
    }

    @Deprecated
    public static String sign(String str, String str2) {
        try {
            return Base64.encodeToString(sign(str, str2.getBytes("UTF-8")), 0);
        } catch (UnsupportedEncodingException e) {
            Log.e(TAG, "sign UnsupportedEncodingException : " + e.getMessage());
            return "";
        }
    }

    @Deprecated
    public static boolean verifySign(String str, String str2, String str3) {
        try {
            return verifySign(str, str2.getBytes("UTF-8"), Base64.decode(str3, 0));
        } catch (UnsupportedEncodingException e) {
            Log.e(TAG, "verifySign UnsupportedEncodingException: " + e.getMessage());
            return false;
        } catch (Exception e2) {
            C12763b.m57457f(TAG, "base64 decode Exception" + e2.getMessage());
            return false;
        }
    }

    public static String signNew(String str, String str2) {
        try {
            return Base64.encodeToString(signNew(str, str2.getBytes("UTF-8")), 0);
        } catch (UnsupportedEncodingException e) {
            Log.e(TAG, "sign UnsupportedEncodingException : " + e.getMessage());
            return "";
        }
    }

    public static boolean verifySignNew(String str, String str2, String str3) {
        try {
            return verifySignNew(str, str2.getBytes("UTF-8"), Base64.decode(str3, 0));
        } catch (UnsupportedEncodingException e) {
            Log.e(TAG, "verifySign UnsupportedEncodingException: " + e.getMessage());
            return false;
        } catch (Exception e2) {
            C12763b.m57457f(TAG, "base64 decode Exception" + e2.getMessage());
            return false;
        }
    }

    @Deprecated
    public static byte[] sign(String str, byte[] bArr) {
        return m57425b(str, bArr, false);
    }

    @Deprecated
    public static boolean verifySign(String str, byte[] bArr, byte[] bArr2) {
        return m57424a(str, bArr, bArr2, false);
    }

    public static byte[] signNew(String str, byte[] bArr) {
        return m57425b(str, bArr, true);
    }

    public static boolean verifySignNew(String str, byte[] bArr, byte[] bArr2) {
        return m57424a(str, bArr, bArr2, true);
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m57425b(String str, byte[] bArr, boolean z) {
        byte[] bArr2 = new byte[0];
        if (TextUtils.isEmpty(str) || bArr == null) {
            C12763b.m57457f(TAG, "alias or content is null");
            return bArr2;
        }
        if (!isBuildVersionHigherThan22()) {
            C12763b.m57457f(TAG, "sdk version is too low");
            return bArr2;
        }
        KeyStore.Entry entryM57426c = m57426c(str, z);
        if (!(entryM57426c instanceof KeyStore.PrivateKeyEntry)) {
            C12763b.m57457f(TAG, "Not an instance of a PrivateKeyEntry");
            return bArr2;
        }
        try {
            Signature signature = Signature.getInstance(f53778J);
            signature.initSign(((KeyStore.PrivateKeyEntry) entryM57426c).getPrivateKey());
            signature.update(bArr);
            return signature.sign();
        } catch (InvalidKeyException e) {
            C12763b.m57457f(TAG, "InvalidKeyException: " + e.getMessage());
            return bArr2;
        } catch (NoSuchAlgorithmException e2) {
            C12763b.m57457f(TAG, "NoSuchAlgorithmException: " + e2.getMessage());
            return bArr2;
        } catch (SignatureException e3) {
            C12763b.m57457f(TAG, "SignatureException: " + e3.getMessage());
            return bArr2;
        } catch (Exception e4) {
            C12763b.m57457f(TAG, "Exception: " + e4.getMessage());
            return bArr2;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m57424a(String str, byte[] bArr, byte[] bArr2, boolean z) {
        if (TextUtils.isEmpty(str) || bArr == null || bArr2 == null) {
            C12763b.m57457f(TAG, "alias or content or sign value is null");
            return false;
        }
        if (!isBuildVersionHigherThan22()) {
            C12763b.m57457f(TAG, "sdk version is too low");
            return false;
        }
        KeyStore.Entry entryM57426c = m57426c(str, z);
        if (!(entryM57426c instanceof KeyStore.PrivateKeyEntry)) {
            C12763b.m57457f(TAG, "Not an instance of a PrivateKeyEntry");
            return false;
        }
        try {
            Signature signature = Signature.getInstance(f53778J);
            signature.initVerify(((KeyStore.PrivateKeyEntry) entryM57426c).getCertificate());
            signature.update(bArr);
            return signature.verify(bArr2);
        } catch (InvalidKeyException e) {
            C12763b.m57457f(TAG, "InvalidKeyException: " + e.getMessage());
            return false;
        } catch (NoSuchAlgorithmException e2) {
            C12763b.m57457f(TAG, "NoSuchAlgorithmException: " + e2.getMessage());
            return false;
        } catch (SignatureException e3) {
            C12763b.m57457f(TAG, "SignatureException: " + e3.getMessage());
            return false;
        } catch (Exception e4) {
            C12763b.m57457f(TAG, "Exception: " + e4.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static synchronized KeyPair m57423a(String str, boolean z) {
        KeyPair keyPairGenerateKeyPair = null;
        if (m57427g(str)) {
            C12763b.m57457f(TAG, "Key pair exits");
            return null;
        }
        try {
            try {
                try {
                    KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                    if (!z) {
                        keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(str, 12).setDigests("SHA-256", "SHA-512").setSignaturePaddings("PSS").setKeySize(2048).build());
                    } else {
                        keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(str, 12).setDigests("SHA-256", "SHA-512").setSignaturePaddings("PSS").setKeySize(f53777I).build());
                    }
                    keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                } catch (NoSuchProviderException e) {
                    C12763b.m57457f(TAG, "NoSuchProviderException: " + e.getMessage());
                }
            } catch (InvalidAlgorithmParameterException e2) {
                C12763b.m57457f(TAG, "InvalidAlgorithmParameterException: " + e2.getMessage());
            }
        } catch (NoSuchAlgorithmException e3) {
            C12763b.m57457f(TAG, "NoSuchAlgorithmException: " + e3.getMessage());
        }
        return keyPairGenerateKeyPair;
    }

    /* JADX INFO: renamed from: c */
    private static KeyStore.Entry m57426c(String str, boolean z) {
        if (!m57427g(str)) {
            m57423a(str, z);
        }
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore.getEntry(str, null);
        } catch (IOException e) {
            C12763b.m57457f(TAG, "IOException: " + e.getMessage());
            return null;
        } catch (KeyStoreException e2) {
            C12763b.m57457f(TAG, "KeyStoreException: " + e2.getMessage());
            return null;
        } catch (NoSuchAlgorithmException e3) {
            C12763b.m57457f(TAG, "NoSuchAlgorithmException: " + e3.getMessage());
            return null;
        } catch (UnrecoverableEntryException e4) {
            C12763b.m57457f(TAG, "UnrecoverableEntryException: " + e4.getMessage());
            return null;
        } catch (CertificateException e5) {
            C12763b.m57457f(TAG, "CertificateException: " + e5.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private static boolean m57427g(String str) {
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
        }
    }
}
