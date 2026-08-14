package com.byazt.eyk;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.byazt.eyk.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1577, 16})
public final class C7724vf {

    /* JADX INFO: renamed from: vf */
    public static final char[] f32962vf = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private C7724vf() {
    }

    /* JADX INFO: renamed from: vf */
    private static MessageDigest m33737vf() {
        try {
            return MessageDigest.getInstance("md5");
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33738vf(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equalsIgnoreCase(str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.io.InputStream] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m33734vf(File file) throws Throwable {
        Throwable th;
        ?? r10;
        DigestInputStream digestInputStream;
        try {
            try {
                digestInputStream = new DigestInputStream(new FileInputStream(file), m33737vf());
                try {
                    while (digestInputStream.read(new byte[8192]) != -1) {
                    }
                    byte[] bArrDigest = digestInputStream.getMessageDigest().digest();
                    StringBuilder sb = new StringBuilder();
                    for (byte b : bArrDigest) {
                        sb.append(String.format("%02x", Byte.valueOf(b)));
                    }
                    String string = sb.toString();
                    try {
                        digestInputStream.close();
                    } catch (Exception e) {
                        C8826qa.m41139vf(e);
                    }
                    return string;
                } catch (Exception e2) {
                    e = e2;
                    e.getMessage();
                    if (digestInputStream != null) {
                        try {
                            digestInputStream.close();
                        } catch (Exception e3) {
                            C8826qa.m41139vf(e3);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                r10 = file;
                if (r10 != 0) {
                    try {
                        r10.close();
                    } catch (Exception e4) {
                        C8826qa.m41139vf(e4);
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            digestInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            r10 = 0;
            if (r10 != 0) {
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m33735vf(String str) {
        byte[] bArrDigest;
        MessageDigest messageDigestM33737vf = m33737vf();
        if (messageDigestM33737vf == null || TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes(Charset.forName("UTF-8"));
        synchronized (C7724vf.class) {
            bArrDigest = messageDigestM33737vf.digest(bytes);
        }
        return m33736vf(bArrDigest);
    }

    /* JADX INFO: renamed from: vf */
    public static String m33736vf(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = f32962vf;
            cArr[i] = cArr2[(b & 240) >> 4];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }
}
