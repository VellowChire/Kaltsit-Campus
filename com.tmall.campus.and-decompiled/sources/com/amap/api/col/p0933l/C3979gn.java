package com.amap.api.col.p0933l;

import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* JADX INFO: renamed from: com.amap.api.col.3l.gn */
/* JADX INFO: compiled from: RSAUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3979gn {
    /* JADX INFO: renamed from: a */
    public static byte[] m4731a(byte[] bArr, PublicKey publicKey) {
        try {
            Cipher cipher = Cipher.getInstance(C3957fs.m4543c("CUlNBL0VDQi9QS0NTMVBhZGRpbmc"));
            cipher.init(1, publicKey);
            return cipher.doFinal(bArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static PublicKey m4730a(String str) throws Exception {
        try {
            return KeyFactory.getInstance(C3957fs.m4543c("EUlNB")).generatePublic(new X509EncodedKeySpec(C3975gj.m4716a(str)));
        } catch (NullPointerException unused) {
            throw new Exception("公钥数据为空");
        } catch (NoSuchAlgorithmException unused2) {
            throw new Exception("无此算法");
        } catch (InvalidKeySpecException unused3) {
            throw new Exception("公钥非法");
        }
    }
}
