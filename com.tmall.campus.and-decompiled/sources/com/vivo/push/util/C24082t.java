package com.vivo.push.util;

import android.util.Base64;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: renamed from: com.vivo.push.util.t */
/* JADX INFO: compiled from: RSAUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24082t {

    /* JADX INFO: renamed from: a */
    private static String f75837a = "RSA";

    /* JADX INFO: renamed from: a */
    public static PublicKey m83666a(String str) throws Exception {
        try {
            return KeyFactory.getInstance(f75837a).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 2)));
        } catch (NullPointerException unused) {
            throw new Exception("公钥数据为空");
        } catch (NoSuchAlgorithmException unused2) {
            throw new Exception("无此算法");
        } catch (InvalidKeySpecException unused3) {
            throw new Exception("公钥非法");
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m83667a(byte[] bArr, PublicKey publicKey, byte[] bArr2) throws Exception {
        Signature signature = Signature.getInstance("MD5withRSA");
        signature.initVerify(publicKey);
        signature.update(bArr);
        return signature.verify(bArr2);
    }
}
