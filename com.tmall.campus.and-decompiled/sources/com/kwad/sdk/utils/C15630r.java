package com.kwad.sdk.utils;

import androidx.annotation.RequiresApi;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.utils.C15320b;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.GZIPOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* JADX INFO: renamed from: com.kwad.sdk.utils.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C15630r {
    @RequiresApi(api = 19)
    /* JADX INFO: renamed from: o */
    public static byte[] m71415o(byte[] bArr) {
        byte[] byteArray = null;
        if (bArr != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream.write(bArr);
                        gZIPOutputStream.flush();
                        gZIPOutputStream.close();
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                        byteArray = byteArrayOutputStream.toByteArray();
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                    } finally {
                    }
                } finally {
                }
            } catch (IOException e) {
                C14994c.printStackTrace(e);
            }
        }
        return byteArray;
    }

    /* JADX INFO: renamed from: a */
    public static void m71413a(File[] fileArr, String str) throws Throwable {
        m71414a(fileArr, str, -1);
    }

    /* JADX INFO: renamed from: a */
    private static void m71414a(File[] fileArr, String str, int i) throws Throwable {
        ZipOutputStream zipOutputStream;
        BufferedInputStream bufferedInputStream = null;
        try {
            zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(str)));
            try {
                try {
                    byte[] bArr = new byte[4096];
                    int i2 = 0;
                    while (i2 < fileArr.length) {
                        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(fileArr[i2]), 4096);
                        try {
                            String absolutePath = fileArr[i2].getAbsolutePath();
                            zipOutputStream.putNextEntry(new ZipEntry(absolutePath.substring(absolutePath.lastIndexOf("/") + 1)));
                            while (true) {
                                int i3 = bufferedInputStream2.read(bArr, 0, 4096);
                                if (i3 == -1) {
                                    break;
                                } else {
                                    zipOutputStream.write(bArr, 0, i3);
                                }
                            }
                            bufferedInputStream2.close();
                            i2++;
                            bufferedInputStream = bufferedInputStream2;
                        } catch (Exception e) {
                            e = e;
                            bufferedInputStream = bufferedInputStream2;
                            C14994c.printStackTrace(e);
                            C15320b.closeQuietly(bufferedInputStream);
                            C15320b.closeQuietly(zipOutputStream);
                        } catch (Throwable th) {
                            th = th;
                            bufferedInputStream = bufferedInputStream2;
                            C15320b.closeQuietly(bufferedInputStream);
                            C15320b.closeQuietly(zipOutputStream);
                            throw th;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
            zipOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            zipOutputStream = null;
        }
        C15320b.closeQuietly(bufferedInputStream);
        C15320b.closeQuietly(zipOutputStream);
    }
}
