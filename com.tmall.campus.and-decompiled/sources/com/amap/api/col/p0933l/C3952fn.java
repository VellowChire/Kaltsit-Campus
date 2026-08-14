package com.amap.api.col.p0933l;

import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.amap.api.col.3l.fn */
/* JADX INFO: compiled from: MD5.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3952fn {
    /* JADX INFO: renamed from: a */
    public static String m4464a(String str) {
        FileInputStream fileInputStream;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            File file = new File(str);
            if (file.isFile() && file.exists()) {
                byte[] bArr = new byte[2048];
                MessageDigest messageDigest = MessageDigest.getInstance(C3957fs.m4543c("ETUQ1"));
                fileInputStream = new FileInputStream(file);
                while (true) {
                    try {
                        int i = fileInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        messageDigest.update(bArr, 0, i);
                    } catch (Throwable th) {
                        th = th;
                    }
                }
                String strM4549e = C3957fs.m4549e(messageDigest.digest());
                try {
                    fileInputStream.close();
                } catch (IOException e) {
                    C3984gs.m4765a(e, "MD5", "gfm");
                }
                return strM4549e;
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        try {
            C3984gs.m4765a(th, "MD5", "gfm");
            return null;
        } finally {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e2) {
                    C3984gs.m4765a(e2, "MD5", "gfm");
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m4467b(String str) {
        if (str == null) {
            return null;
        }
        return C3957fs.m4549e(m4469d(str));
    }

    /* JADX INFO: renamed from: c */
    public static String m4468c(String str) {
        return C3957fs.m4552f(m4470e(str));
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m4466a(byte[] bArr, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Throwable th) {
            C3984gs.m4765a(th, "MD5", "gmb");
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m4469d(String str) {
        try {
            return m4471f(str);
        } catch (Throwable th) {
            C3984gs.m4765a(th, "MD5", "gmb");
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m4470e(String str) {
        try {
            return m4471f(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m4471f(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        MessageDigest messageDigest = MessageDigest.getInstance(C3957fs.m4543c("ETUQ1"));
        messageDigest.update(C3957fs.m4537a(str));
        return messageDigest.digest();
    }

    /* JADX INFO: renamed from: a */
    public static String m4465a(byte[] bArr) {
        return C3957fs.m4549e(m4466a(bArr, C3957fs.m4543c("ETUQ1")));
    }
}
