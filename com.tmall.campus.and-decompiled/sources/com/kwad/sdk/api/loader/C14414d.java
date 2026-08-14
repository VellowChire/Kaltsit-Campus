package com.kwad.sdk.api.loader;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.d */
/* JADX INFO: loaded from: classes5.dex */
final class C14414d {
    /* JADX INFO: renamed from: a */
    public static boolean m66455a(Context context, ClassLoader classLoader, String str, String str2) throws Exception {
        String strM66483w = C14420j.m66483w(context, str2);
        m66458h(new File(strM66483w));
        String strM66485y = C14420j.m66485y(context, str2);
        String strM66486z = C14420j.m66486z(context, str2);
        String strM66475A = C14420j.m66475A(context, str2);
        try {
            m66453L(str, strM66485y);
            m66454M(str, strM66475A);
            return C14423m.m66514b(context, classLoader, strM66485y, strM66486z, strM66475A).m66516HF() != null;
        } catch (Exception e) {
            m66458h(new File(strM66485y));
            m66458h(new File(strM66486z));
            m66458h(new File(strM66475A));
            m66458h(new File(strM66483w));
            throw e;
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m66456c(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m66457d(InputStream inputStream, OutputStream outputStream) {
        try {
            m66456c(inputStream, outputStream);
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception unused) {
                }
            }
            try {
                outputStream.close();
            } catch (Exception unused2) {
            }
        } finally {
        }
    }

    /* JADX INFO: renamed from: L */
    private static void m66453L(String str, String str2) {
        File file = new File(str2);
        if (file.exists()) {
            C14420j.m66481j(file);
        }
        m66457d(new FileInputStream(str), new FileOutputStream(file, false));
    }

    /* JADX INFO: renamed from: h */
    private static void m66458h(File file) {
        if (file.isFile()) {
            file.delete();
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            m66458h(file2);
        }
    }

    /* JADX INFO: renamed from: M */
    private static void m66454M(String str, String str2) throws Throwable {
        String str3 = C14411ac.is64Bit() ? "lib/arm64-v8a/" : "lib/armeabi-v7a/";
        ZipFile zipFile = null;
        try {
            ZipFile zipFile2 = new ZipFile(str);
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    if (!zipEntryNextElement.isDirectory()) {
                        String name = zipEntryNextElement.getName();
                        if (!TextUtils.isEmpty(name) && !name.contains("../") && name.endsWith(".so") && name.startsWith(str3)) {
                            m66457d(zipFile2.getInputStream(zipEntryNextElement), new FileOutputStream(new File(str2, name.substring(str3.length()))));
                        }
                    }
                }
                try {
                    zipFile2.close();
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                th = th;
                zipFile = zipFile2;
                if (zipFile != null) {
                    try {
                        zipFile.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
