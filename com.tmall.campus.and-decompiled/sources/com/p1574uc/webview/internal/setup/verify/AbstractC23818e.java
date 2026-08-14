package com.p1574uc.webview.internal.setup.verify;

import com.p1574uc.webview.base.p1576io.C23700d;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.verify.e */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
abstract class AbstractC23818e {
    /* JADX INFO: renamed from: a */
    public static int m82288a(ByteBuffer byteBuffer) {
        m82295d(byteBuffer);
        int iCapacity = byteBuffer.capacity();
        if (iCapacity < 22) {
            System.out.println("File size smaller than EOCD min size");
            return -1;
        }
        int i = iCapacity - 22;
        int iMin = Math.min(i, 65535);
        for (int i2 = 0; i2 < iMin; i2++) {
            int i3 = i - i2;
            if (byteBuffer.getInt(i3) == 101010256 && m82291b(byteBuffer, i3 + 20) == i2) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m82290a(ByteBuffer byteBuffer, int i) {
        m82295d(byteBuffer);
        int i2 = i - 20;
        return i2 >= 0 && byteBuffer.getInt(i2) == 117853008;
    }

    /* JADX INFO: renamed from: b */
    public static long m82292b(ByteBuffer byteBuffer) {
        m82295d(byteBuffer);
        return m82294c(byteBuffer, byteBuffer.position() + 16);
    }

    /* JADX INFO: renamed from: c */
    public static long m82293c(ByteBuffer byteBuffer) {
        m82295d(byteBuffer);
        return m82294c(byteBuffer, byteBuffer.position() + 12);
    }

    /* JADX INFO: renamed from: d */
    public static void m82295d(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m82291b(ByteBuffer byteBuffer, int i) {
        return byteBuffer.getShort(i) & 65535;
    }

    /* JADX INFO: renamed from: c */
    private static long m82294c(ByteBuffer byteBuffer, int i) {
        return ((long) byteBuffer.getInt(i)) & 4294967295L;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m82289a(String str) throws Exception {
        int iIndexOf;
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(str)));
        int i = 0;
        while (true) {
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    C23700d.m81636a(zipInputStream);
                    return false;
                }
                int i2 = i + 1;
                if (i > 1024) {
                    throw new IOException("Too many files in zip");
                }
                String name = nextEntry.getName();
                if (name.contains("../")) {
                    throw new IOException("unsecurity zipfile!");
                }
                if (name.contains("META-INF") && name.endsWith(".SF")) {
                    byte[] bArr = new byte[16384];
                    StringBuilder sb = new StringBuilder();
                    int i3 = 0;
                    while (true) {
                        int i4 = zipInputStream.read(bArr, 0, 16384);
                        if (i4 == -1) {
                            if (sb.toString().indexOf("X-Android-APK-Signed") < 0 || (r1.indexOf(Integer.toString(2), r2 + 20) - r2) - 20 < 0 || iIndexOf >= 5) {
                                C23700d.m81636a(zipInputStream);
                                return false;
                            }
                            C23700d.m81636a(zipInputStream);
                            return true;
                        }
                        i3 += i4;
                        if (i3 > 4194304) {
                            throw new IOException("Zip contents is too big.");
                        }
                        sb.append(new String(bArr, 0, i4));
                    }
                } else {
                    i = i2;
                }
            } catch (Throwable th) {
                C23700d.m81636a(zipInputStream);
                throw th;
            }
        }
    }
}
