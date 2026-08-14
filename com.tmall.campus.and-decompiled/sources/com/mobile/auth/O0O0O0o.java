package com.mobile.auth;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Base64;
import com.ali.user.mobile.rpc.safe.AES;
import java.security.Key;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes5.dex */
public class O0O0O0o {
    private static byte[] O000000o;

    public static String O000000o(Context context, String str) {
        O000000o();
        byte[] bArrO00000Oo = O00000Oo(context);
        if (bArrO00000Oo != null) {
            return O0O00o.O000000o(bArrO00000Oo, str, O000000o);
        }
        O000000o();
        return null;
    }

    public static void O000000o() {
        O0OO0O.O000000o("AES_KEY");
    }

    private static boolean O000000o(Context context) {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", AES.ANDROID_KEYSTORE);
            keyGenerator.init(new KeyGenParameterSpec.Builder("CMCC_SDK_V1", 3).setDigests("SHA-256", "SHA-512").setBlockModes(AES.BLOCK_MODE).setEncryptionPaddings(AES.PADDING).setRandomizedEncryptionRequired(false).setKeySize(256).build());
            Thread.sleep(1000L);
            keyGenerator.generateKey();
            return true;
        } catch (Exception e) {
            O0O0O.O000000o("KeystoreUtil", e.getMessage());
            return false;
        }
    }

    public static boolean O000000o(Context context, boolean z) {
        try {
            KeyStore keyStore = KeyStore.getInstance(AES.ANDROID_KEYSTORE);
            keyStore.load(null);
            if (keyStore.getKey("CMCC_SDK_V1", null) != null) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (z) {
            return O000000o(context);
        }
        return false;
    }

    private static String O00000Oo() {
        return O0OO0O.O00000Oo("AES_KEY", "");
    }

    public static String O00000Oo(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        byte[] bArrO00000Oo = O00000Oo(context);
        if (bArrO00000Oo != null) {
            return O0O00o.O00000Oo(bArrO00000Oo, str, O000000o);
        }
        O000000o();
        return null;
    }

    private static synchronized byte[] O00000Oo(Context context) {
        Cipher cipher;
        String str;
        String str2;
        byte[] bArrDoFinal;
        Cipher cipher2;
        try {
            try {
                KeyStore keyStore = KeyStore.getInstance(AES.ANDROID_KEYSTORE);
                keyStore.load(null);
                if (!O000000o(context, false)) {
                    return null;
                }
                String strO00000Oo = O00000Oo();
                if (TextUtils.isEmpty(strO00000Oo)) {
                    bArrDoFinal = OO0oO.O000000o();
                    O000000o = OO0oO.O000000o();
                    Key key = keyStore.getKey("CMCC_SDK_V1", null);
                    if (key instanceof SecretKey) {
                        O0O0O.O00000Oo("KeystoreUtil", "随机生成aes秘钥");
                        cipher2 = Cipher.getInstance("AES/CBC/PKCS7Padding");
                        cipher2.init(1, key, new IvParameterSpec(O000000o));
                    } else {
                        if (!(key instanceof PrivateKey)) {
                            return null;
                        }
                        PublicKey publicKey = keyStore.getCertificate("CMCC_SDK_V1").getPublicKey();
                        Cipher cipher3 = Cipher.getInstance("RSA/ECB/OAEPWithSHA256AndMGF1Padding");
                        O0O0O.O00000Oo("KeystoreUtil", "生成rsa密");
                        cipher3.init(1, publicKey);
                        cipher2 = cipher3;
                    }
                    String strEncodeToString = Base64.encodeToString(cipher2.doFinal(bArrDoFinal), 0);
                    String strEncodeToString2 = Base64.encodeToString(O000000o, 0);
                    HashMap map = new HashMap();
                    map.put("AES_IV", strEncodeToString2);
                    map.put("AES_KEY", strEncodeToString);
                    O0OO0O.O000000o(map);
                } else {
                    O000000o = Base64.decode(O00000o0(), 0);
                    byte[] bArrDecode = Base64.decode(strO00000Oo, 0);
                    Key key2 = keyStore.getKey("CMCC_SDK_V1", null);
                    if (key2 == null) {
                        return null;
                    }
                    if (key2 instanceof SecretKey) {
                        cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
                        cipher.init(2, key2, new IvParameterSpec(O000000o));
                        str = "KeystoreUtil";
                        str2 = "使用aes";
                    } else {
                        if (!(key2 instanceof PrivateKey)) {
                            return null;
                        }
                        cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA256AndMGF1Padding");
                        cipher.init(2, key2);
                        str = "KeystoreUtil";
                        str2 = "使用rsa";
                    }
                    O0O0O.O00000Oo(str, str2);
                    bArrDoFinal = cipher.doFinal(bArrDecode);
                    StringBuilder sb = new StringBuilder();
                    sb.append("是否解密出秘钥：");
                    sb.append(!TextUtils.isEmpty(Base64.encodeToString(bArrDoFinal, 0)));
                    O0O0O.O00000Oo("KeystoreUtil", sb.toString());
                }
                return bArrDoFinal;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static String O00000o0() {
        return O0OO0O.O00000Oo("AES_IV", "");
    }
}
