package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.util.Base64;
import java.nio.charset.Charset;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23268a {
    /* JADX INFO: renamed from: a */
    public static String m79836a(byte[] bArr) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec("1234567890123456".getBytes(Charset.forName("UTF-8")), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec("1234567890123456".getBytes(Charset.forName("UTF-8"))));
            return new String(cipher.doFinal(bArr));
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m79837b(byte[] bArr) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec("1234567890123456".getBytes(Charset.forName("UTF-8")), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, new IvParameterSpec("1234567890123456".getBytes(Charset.forName("UTF-8"))));
            return new String(Base64.encode(cipher.doFinal(bArr), 10));
        } catch (Exception unused) {
            return "";
        }
    }
}
