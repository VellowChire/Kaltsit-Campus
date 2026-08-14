package com.huawei.secure.android.common.encrypt.rsa;

import android.text.TextUtils;
import android.util.Base64;
import com.huawei.secure.android.common.encrypt.keystore.rsa.RSASignKS;
import com.huawei.secure.android.common.encrypt.utils.C12763b;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RSASign {
    private static final String CHARSET = "UTF-8";

    /* JADX INFO: renamed from: L */
    private static final String f53784L = "SHA256WithRSA/PSS";
    private static final String TAG = "RSASign";

    /* JADX INFO: renamed from: i */
    private static final String f53785i = "";

    /* JADX INFO: renamed from: s */
    private static final String f53786s = "SHA256WithRSA";

    @Deprecated
    public static String sign(String str, String str2) {
        return m57428a(str, str2, false);
    }

    public static String newSign(String str, String str2) {
        if (!RSASignKS.isBuildVersionHigherThan22()) {
            C12763b.m57457f(TAG, "sdk version is too low");
            return "";
        }
        return m57428a(str, str2, true);
    }

    /* JADX INFO: renamed from: a */
    private static String m57428a(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C12763b.m57457f(TAG, "sign content or key is null");
            return "";
        }
        PrivateKey privateKey = EncryptUtil.getPrivateKey(str2);
        if (z) {
            return newSign(str, privateKey);
        }
        return sign(str, privateKey);
    }

    @Deprecated
    public static String sign(String str, PrivateKey privateKey) {
        return m57429a(str, privateKey, false);
    }

    public static String newSign(String str, PrivateKey privateKey) {
        if (!RSASignKS.isBuildVersionHigherThan22()) {
            C12763b.m57457f(TAG, "sdk version is too low");
            return "";
        }
        return m57429a(str, privateKey, true);
    }

    /* JADX INFO: renamed from: a */
    private static String m57429a(String str, PrivateKey privateKey, boolean z) {
        try {
            return Base64.encodeToString(sign(str.getBytes("UTF-8"), privateKey, z), 0);
        } catch (UnsupportedEncodingException e) {
            C12763b.m57457f(TAG, "sign UnsupportedEncodingException: " + e.getMessage());
            return "";
        }
    }

    public static byte[] sign(byte[] bArr, PrivateKey privateKey, boolean z) {
        Signature signature;
        byte[] bArr2 = new byte[0];
        if (bArr == null || privateKey == null || !RSAEncrypt.isPrivateKeyLengthRight((RSAPrivateKey) privateKey)) {
            C12763b.m57457f(TAG, "content or privateKey is null , or length is too short");
            return bArr2;
        }
        try {
            if (z) {
                signature = Signature.getInstance(f53784L);
                signature.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
            } else {
                signature = Signature.getInstance(f53786s);
            }
            signature.initSign(privateKey);
            signature.update(bArr);
            return signature.sign();
        } catch (InvalidAlgorithmParameterException e) {
            C12763b.m57457f(TAG, "sign InvalidAlgorithmParameterException: " + e.getMessage());
            return bArr2;
        } catch (InvalidKeyException e2) {
            C12763b.m57457f(TAG, "sign InvalidKeyException: " + e2.getMessage());
            return bArr2;
        } catch (NoSuchAlgorithmException e3) {
            C12763b.m57457f(TAG, "sign NoSuchAlgorithmException: " + e3.getMessage());
            return bArr2;
        } catch (SignatureException e4) {
            C12763b.m57457f(TAG, "sign SignatureException: " + e4.getMessage());
            return bArr2;
        } catch (Exception e5) {
            C12763b.m57457f(TAG, "sign Exception: " + e5.getMessage());
            return bArr2;
        }
    }

    @Deprecated
    public static boolean verifySign(String str, String str2, String str3) {
        return m57430a(str, str2, str3, false);
    }

    public static boolean newVerifySign(String str, String str2, String str3) {
        if (!RSASignKS.isBuildVersionHigherThan22()) {
            C12763b.m57457f(TAG, "sdk version is too low");
            return false;
        }
        return m57430a(str, str2, str3, true);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m57430a(String str, String str2, String str3, boolean z) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str2)) {
            C12763b.m57457f(TAG, "content or public key or sign value is null");
            return false;
        }
        RSAPublicKey publicKey = EncryptUtil.getPublicKey(str3);
        if (z) {
            return newVerifySign(str, str2, publicKey);
        }
        return verifySign(str, str2, publicKey);
    }

    @Deprecated
    public static boolean verifySign(String str, String str2, PublicKey publicKey) {
        return m57431a(str, str2, publicKey, false);
    }

    public static boolean newVerifySign(String str, String str2, PublicKey publicKey) {
        if (!RSASignKS.isBuildVersionHigherThan22()) {
            C12763b.m57457f(TAG, "sdk version is too low");
            return false;
        }
        return m57431a(str, str2, publicKey, true);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m57431a(String str, String str2, PublicKey publicKey, boolean z) {
        try {
            return verifySign(str.getBytes("UTF-8"), Base64.decode(str2, 0), publicKey, z);
        } catch (UnsupportedEncodingException e) {
            C12763b.m57457f(TAG, "verifySign UnsupportedEncodingException: " + e.getMessage());
            return false;
        } catch (Exception e2) {
            C12763b.m57457f(TAG, "base64 decode Exception : " + e2.getMessage());
            return false;
        }
    }

    public static boolean verifySign(byte[] bArr, byte[] bArr2, PublicKey publicKey, boolean z) {
        Signature signature;
        if (bArr == null || publicKey == null || bArr2 == null || !RSAEncrypt.isPublicKeyLengthRight((RSAPublicKey) publicKey)) {
            C12763b.m57457f(TAG, "content or publicKey is null , or length is too short");
            return false;
        }
        try {
            if (z) {
                signature = Signature.getInstance(f53784L);
                signature.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
            } else {
                signature = Signature.getInstance(f53786s);
            }
            signature.initVerify(publicKey);
            signature.update(bArr);
            return signature.verify(bArr2);
        } catch (GeneralSecurityException e) {
            C12763b.m57457f(TAG, "check sign exception: " + e.getMessage());
            return false;
        } catch (Exception e2) {
            C12763b.m57457f(TAG, "exception : " + e2.getMessage());
            return false;
        }
    }
}
