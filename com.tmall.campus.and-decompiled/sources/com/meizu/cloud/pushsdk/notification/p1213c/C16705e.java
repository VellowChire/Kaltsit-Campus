package com.meizu.cloud.pushsdk.notification.p1213c;

import android.os.SystemClock;
import com.meizu.cloud.pushinternal.DebugLogger;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.notification.c.e */
/* JADX INFO: loaded from: classes5.dex */
public class C16705e {

    /* JADX INFO: renamed from: a */
    public final File f62099a;

    /* JADX INFO: renamed from: b */
    public final File f62100b;

    /* JADX INFO: renamed from: c */
    public final String f62101c;

    public C16705e(String str, String str2) {
        File file = new File(str);
        this.f62099a = file;
        File file2 = new File(str2);
        this.f62100b = file2;
        this.f62101c = file2.getAbsolutePath();
        DebugLogger.m72307i("ZipExtractTask", "Extract mInput file = " + file.toString());
        DebugLogger.m72307i("ZipExtractTask", "Extract mOutput file = " + file2.toString());
    }

    /* JADX INFO: renamed from: a */
    public final int m73169a(InputStream inputStream, OutputStream outputStream) {
        StringBuilder sb;
        byte[] bArr = new byte[8192];
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 8192);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream, 8192);
        int i = 0;
        while (true) {
            try {
                try {
                    int i2 = bufferedInputStream.read(bArr, 0, 8192);
                    if (i2 == -1) {
                        break;
                    }
                    bufferedOutputStream.write(bArr, 0, i2);
                    i += i2;
                } finally {
                }
            } catch (IOException e) {
                DebugLogger.m72305e("ZipExtractTask", "Extracted IOException:" + e.toString());
                try {
                    bufferedOutputStream.close();
                } catch (IOException e2) {
                    DebugLogger.m72305e("ZipExtractTask", "out.close() IOException e=" + e2.toString());
                }
                try {
                    bufferedInputStream.close();
                } catch (IOException e3) {
                    e = e3;
                    sb = new StringBuilder();
                    sb.append("in.close() IOException e=");
                    sb.append(e.toString());
                    DebugLogger.m72305e("ZipExtractTask", sb.toString());
                }
            }
        }
        bufferedOutputStream.flush();
        try {
            bufferedOutputStream.close();
        } catch (IOException e4) {
            DebugLogger.m72305e("ZipExtractTask", "out.close() IOException e=" + e4.toString());
        }
        try {
            bufferedInputStream.close();
        } catch (IOException e5) {
            e = e5;
            sb = new StringBuilder();
            sb.append("in.close() IOException e=");
            sb.append(e.toString());
            DebugLogger.m72305e("ZipExtractTask", sb.toString());
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    public boolean m73170a() {
        return m73172c() > 0;
    }

    /* JADX INFO: renamed from: b */
    public final void m73171b() {
        StringBuilder sb;
        String str;
        File file = this.f62099a;
        if (file == null || !file.exists()) {
            return;
        }
        if (this.f62099a.delete()) {
            sb = new StringBuilder();
            str = "Delete file:";
        } else {
            sb = new StringBuilder();
            str = "Can't delete file:";
        }
        sb.append(str);
        sb.append(this.f62099a.toString());
        sb.append(" after extracted.");
        DebugLogger.m72307i("ZipExtractTask", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x01e5  */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m73172c() throws Throwable {
        String str;
        Throwable th;
        IOException iOException;
        StringBuilder sb;
        ZipFile zipFile;
        String str2;
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        long jM73169a = 0;
        boolean z = false;
        ZipFile zipFile2 = null;
        String str3 = null;
        ZipFile zipFile3 = null;
        ZipFile zipFile4 = null;
        ZipFile zipFile5 = null;
        try {
            try {
                zipFile = new ZipFile(this.f62099a);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (ZipException e) {
            e = e;
            str = null;
        } catch (IOException e2) {
            e = e2;
            str = null;
        } catch (Exception e3) {
            e = e3;
            str = null;
        }
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (!zipEntryNextElement.isDirectory()) {
                    String name = zipEntryNextElement.getName();
                    if (name != null && name.contains("../")) {
                        throw new Exception("Unsafe zip file");
                    }
                    if (str3 == null && name != null) {
                        str3 = name.split("/")[0];
                        DebugLogger.m72307i("ZipExtractTask", "Extract temp directory=" + this.f62100b + "/" + str3);
                    }
                    if (name != null) {
                        File file = new File(this.f62100b, name);
                        if (!file.getParentFile().exists()) {
                            if (file.getParentFile().mkdirs()) {
                                str2 = "Make Destination directory=" + file.getParentFile().getAbsolutePath();
                            } else {
                                str2 = "Can't make destination directory=" + file.getParentFile().getAbsolutePath();
                            }
                            DebugLogger.m72307i("ZipExtractTask", str2);
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        jM73169a += (long) m73169a(zipFile.getInputStream(zipEntryNextElement), fileOutputStream);
                        fileOutputStream.close();
                    }
                }
            }
            String str4 = this.f62100b + "/" + str3;
            if (!this.f62101c.equals(str4)) {
                C16701a.m73139a(str4, this.f62101c);
                z = true;
            }
            try {
                zipFile.close();
            } catch (IOException e4) {
                DebugLogger.m72305e("ZipExtractTask", "Extracted IOException:" + e4.toString());
            }
        } catch (ZipException e5) {
            e = e5;
            str = null;
            zipFile4 = zipFile;
            DebugLogger.m72305e("ZipExtractTask", "ZipException :" + e.toString());
            if (zipFile4 != null) {
                try {
                    zipFile4.close();
                } catch (IOException e6) {
                    iOException = e6;
                    sb = new StringBuilder();
                    sb.append("Extracted IOException:");
                    sb.append(iOException.toString());
                    DebugLogger.m72305e("ZipExtractTask", sb.toString());
                    str3 = str;
                    DebugLogger.m72307i("ZipExtractTask", "Extract file " + this.f62099a + ", UseTime =" + (SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis));
                    if (z) {
                    }
                    m73171b();
                    return jM73169a;
                }
            }
            str3 = str;
        } catch (IOException e7) {
            e = e7;
            str = null;
            zipFile5 = zipFile;
            DebugLogger.m72305e("ZipExtractTask", "Extracted IOException:" + e.toString());
            if (zipFile5 != null) {
                try {
                    zipFile5.close();
                } catch (IOException e8) {
                    iOException = e8;
                    sb = new StringBuilder();
                    sb.append("Extracted IOException:");
                    sb.append(iOException.toString());
                    DebugLogger.m72305e("ZipExtractTask", sb.toString());
                    str3 = str;
                    DebugLogger.m72307i("ZipExtractTask", "Extract file " + this.f62099a + ", UseTime =" + (SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis));
                    if (z) {
                    }
                    m73171b();
                    return jM73169a;
                }
            }
            str3 = str;
        } catch (Exception e9) {
            e = e9;
            str = null;
            zipFile2 = zipFile;
            DebugLogger.m72305e("ZipExtractTask", "Extracted Exception " + e.toString());
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                } catch (IOException e10) {
                    iOException = e10;
                    sb = new StringBuilder();
                    sb.append("Extracted IOException:");
                    sb.append(iOException.toString());
                    DebugLogger.m72305e("ZipExtractTask", sb.toString());
                    str3 = str;
                    DebugLogger.m72307i("ZipExtractTask", "Extract file " + this.f62099a + ", UseTime =" + (SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis));
                    if (z) {
                    }
                    m73171b();
                    return jM73169a;
                }
            }
            str3 = str;
        } catch (Throwable th3) {
            th = th3;
            zipFile3 = zipFile;
            if (zipFile3 == null) {
                throw th;
            }
            try {
                zipFile3.close();
                throw th;
            } catch (IOException e11) {
                DebugLogger.m72305e("ZipExtractTask", "Extracted IOException:" + e11.toString());
                throw th;
            }
        }
        DebugLogger.m72307i("ZipExtractTask", "Extract file " + this.f62099a + ", UseTime =" + (SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis));
        if (z) {
            C16701a.m73141b(this.f62100b + "/" + str3);
        }
        m73171b();
        return jM73169a;
    }
}
