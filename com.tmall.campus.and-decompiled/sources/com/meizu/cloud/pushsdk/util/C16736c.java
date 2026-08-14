package com.meizu.cloud.pushsdk.util;

import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.p1186c.p1193g.C16608a;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.util.c */
/* JADX INFO: loaded from: classes5.dex */
public class C16736c {

    /* JADX INFO: renamed from: a */
    public static final Charset f62165a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public static String m73360a(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            return new String(m73362a(m73361a(str), m73363b(str2)), f62165a);
        } catch (Exception e) {
            DebugLogger.m72305e("RSAUtils", "decrypt " + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static RSAPublicKey m73361a(String str) {
        StringBuilder sb;
        String str2;
        try {
            return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(m73363b(str)));
        } catch (NoSuchAlgorithmException e) {
            e = e;
            sb = new StringBuilder();
            str2 = "loadPublicKey NoSuchAlgorithmException ";
            sb.append(str2);
            sb.append(e.getMessage());
            DebugLogger.m72305e("RSAUtils", sb.toString());
            return null;
        } catch (InvalidKeySpecException e2) {
            e = e2;
            sb = new StringBuilder();
            str2 = "loadPublicKey InvalidKeySpecException ";
            sb.append(str2);
            sb.append(e.getMessage());
            DebugLogger.m72305e("RSAUtils", sb.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m73362a(PublicKey publicKey, byte[] bArr) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, publicKey);
        return cipher.doFinal(bArr);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m73363b(String str) {
        return C16608a.m72703a(str);
    }
}
