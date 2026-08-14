package com.amap.api.col.p094s;

import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* JADX INFO: renamed from: com.amap.api.col.s.ct */
/* JADX INFO: compiled from: RSAUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4190ct {
    /* JADX INFO: renamed from: a */
    public static byte[] m6264a(byte[] bArr, PublicKey publicKey) {
        try {
            Cipher cipher = Cipher.getInstance(C4174cd.m6167c("CUlNBL0VDQi9QS0NTMVBhZGRpbmc"));
            cipher.init(1, publicKey);
            return cipher.doFinal(bArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static PublicKey m6263a(String str) throws Exception {
        try {
            return KeyFactory.getInstance(C4174cd.m6167c("EUlNB")).generatePublic(new X509EncodedKeySpec(C4186cp.m6249a(str)));
        } catch (NullPointerException unused) {
            throw new Exception("公钥数据为空");
        } catch (NoSuchAlgorithmException unused2) {
            throw new Exception("无此算法");
        } catch (InvalidKeySpecException unused3) {
            throw new Exception("公钥非法");
        }
    }
}
