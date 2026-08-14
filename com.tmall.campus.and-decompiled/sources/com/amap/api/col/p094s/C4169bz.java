package com.amap.api.col.p094s;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.amap.api.col.s.bz */
/* JADX INFO: compiled from: MD5.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4169bz {
    /* JADX INFO: renamed from: a */
    public static String m6091a(String str) {
        if (str == null) {
            return null;
        }
        return C4174cd.m6174e(m6095c(str));
    }

    /* JADX INFO: renamed from: b */
    public static String m6094b(String str) {
        return C4174cd.m6175f(m6096d(str));
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m6093a(byte[] bArr, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Throwable th) {
            C4194cx.m6297a(th, "MD5", "gmb");
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m6095c(String str) {
        try {
            return m6097e(str);
        } catch (Throwable th) {
            C4194cx.m6297a(th, "MD5", "gmb");
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m6096d(String str) {
        try {
            return m6097e(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m6097e(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        MessageDigest messageDigest = MessageDigest.getInstance(C4174cd.m6167c("ETUQ1"));
        messageDigest.update(C4174cd.m6162a(str));
        return messageDigest.digest();
    }

    /* JADX INFO: renamed from: a */
    public static String m6092a(byte[] bArr) {
        return C4174cd.m6174e(m6093a(bArr, C4174cd.m6167c("ETUQ1")));
    }
}
