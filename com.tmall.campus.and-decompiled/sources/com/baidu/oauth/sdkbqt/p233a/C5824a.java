package com.baidu.oauth.sdkbqt.p233a;

import com.kuaishou.weapon.p887p0.C12923b;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5824a {

    /* JADX INFO: renamed from: d */
    public String f21908d;

    /* JADX INFO: renamed from: e */
    public String f21909e;

    /* JADX INFO: renamed from: f */
    public String f21910f;

    public C5824a() {
        this("AES", C12923b.f54237a, "UTF-8");
    }

    public C5824a(String str, String str2, String str3) {
        this.f21910f = str;
        this.f21909e = str2;
        this.f21908d = str3;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m18702a(String str, String str2, String str3) throws Exception {
        if (str == null || str.length() == 0) {
            throw new Exception("Empty string");
        }
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(str3.getBytes(this.f21908d));
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), this.f21910f);
            Cipher cipher = Cipher.getInstance(this.f21909e);
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return cipher.doFinal(m18701a(str).getBytes());
        } catch (NoSuchAlgorithmException e) {
            C5832d.m18732d("oauth_", e.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18701a(String str) {
        int length = 16 - (str.getBytes().length % 16);
        for (int i = 0; i < length; i++) {
            str = str + ' ';
        }
        return str;
    }
}
