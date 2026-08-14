package com.smartdigimkt.p1300c;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.smartdigimkt.c.j */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17572j {

    /* JADX INFO: renamed from: a */
    public static final String f65204a = AbstractC17571i.m76523a(new StringBuilder("sdm"), File.separator, "pl");

    /* JADX INFO: renamed from: a */
    public static File m76524a(Context context, String str) {
        File file;
        try {
            try {
                file = new File(context.getFilesDir(), f65204a);
                if (!file.exists()) {
                    file.mkdirs();
                }
            } catch (Throwable th) {
                th.printStackTrace();
                file = null;
            }
            if (file != null) {
                File file2 = new File(file.getAbsolutePath(), str);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                return file2;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m76526a(Context context, String str, File file) {
        File[] fileArrListFiles;
        try {
            File fileM76524a = m76524a(context, str);
            if (fileM76524a == null || !fileM76524a.isDirectory() || (fileArrListFiles = fileM76524a.listFiles()) == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (!file2.getName().equals(file.getName())) {
                    file2.delete();
                    file2.getName();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m76525a(String str) {
        int i;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[1024];
            while (true) {
                int i2 = fileInputStream.read(bArr);
                if (i2 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i2);
            }
            fileInputStream.close();
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b)));
            }
            return sb.toString();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
