package com.p1574uc.webview.base.cyclone;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class Zip {
    /* JADX INFO: renamed from: a */
    private static void m81554a(String str, String str2) throws IOException {
        ZipFile zipFile = new ZipFile(str);
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                File file = new File(str2 + File.separator + zipEntryNextElement.getName());
                if (zipEntryNextElement.isDirectory()) {
                    file.mkdirs();
                } else {
                    try {
                        new File(file.getParent()).mkdirs();
                    } catch (Throwable unused) {
                    }
                    InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i = inputStream.read(bArr);
                                if (i <= 0) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, i);
                                }
                            }
                            fileOutputStream.close();
                            inputStream.close();
                        } finally {
                        }
                    } finally {
                    }
                }
            }
            zipFile.close();
        } catch (Throwable th) {
            try {
                zipFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static boolean unzip(String str, String str2) {
        try {
            m81554a(str, str2);
            return true;
        } catch (Throwable th) {
            Log.e("ucbs.cyclone", "unzip " + str + " failed", th);
            return false;
        }
    }
}
