package com.kwad.sdk.api.loader;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.security.DigestInputStream;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.y */
/* JADX INFO: loaded from: classes5.dex */
final class C14435y {
    private static final char[] HEX_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v8 */
    public static String getFileMD5(File file) throws Throwable {
        Throwable th;
        ?? r7;
        Exception e;
        DigestInputStream digestInputStream;
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                digestInputStream = new DigestInputStream(new FileInputStream(file), messageDigest);
                try {
                    byte[] bArr = new byte[1024];
                    for (int i = digestInputStream.read(bArr); i != -1; i = digestInputStream.read(bArr)) {
                    }
                    byte[] bArrDigest = messageDigest.digest();
                    StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
                    for (byte b : bArrDigest) {
                        int i2 = b & 255;
                        if (i2 < 16) {
                            sb.append("0");
                        }
                        sb.append(Integer.toHexString(i2));
                    }
                    String string = sb.toString();
                    m66562b(digestInputStream);
                    return string;
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    m66562b(digestInputStream);
                    return "";
                }
            } catch (Throwable th2) {
                th = th2;
                r7 = file;
                m66562b(r7);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            digestInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            r7 = 0;
            m66562b(r7);
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m66562b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }
}
