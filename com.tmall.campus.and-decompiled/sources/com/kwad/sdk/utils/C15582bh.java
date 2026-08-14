package com.kwad.sdk.utils;

import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.utils.C15320b;
import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.kwad.sdk.utils.bh */
/* JADX INFO: loaded from: classes5.dex */
public final class C15582bh {
    /* JADX INFO: renamed from: ia */
    public static String m71146ia(String str) {
        try {
            return C15559an.toHexString(MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            C14994c.printStackTrace(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ae */
    public static String m71145ae(File file) throws Throwable {
        FileInputStream fileInputStream;
        MessageDigest messageDigest;
        byte[] bArr;
        FileInputStream fileInputStream2 = null;
        if (file == null) {
            return null;
        }
        try {
            messageDigest = MessageDigest.getInstance("SHA-256");
            fileInputStream = new FileInputStream(file);
            try {
                try {
                    bArr = new byte[4096];
                } catch (Exception e) {
                    e = e;
                    C14994c.printStackTraceOnly(e);
                    C15320b.closeQuietly(fileInputStream);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i != -1) {
                messageDigest.update(bArr, 0, i);
            } else {
                String hexString = C15559an.toHexString(messageDigest.digest());
                C15320b.closeQuietly(fileInputStream);
                return hexString;
            }
            th = th;
            fileInputStream2 = fileInputStream;
            C15320b.closeQuietly(fileInputStream2);
            throw th;
        }
    }
}
