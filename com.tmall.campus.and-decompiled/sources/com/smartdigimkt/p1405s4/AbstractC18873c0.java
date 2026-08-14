package com.smartdigimkt.p1405s4;

import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import com.smartdigimkt.p1412t4.InterfaceC18970a;
import java.io.Closeable;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.smartdigimkt.s4.c0 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18873c0 {
    /* JADX INFO: renamed from: a */
    public static int m77661a() {
        try {
            Log.e("fastkv", "sysconf  int");
            long jSysconf = Os.sysconf(OsConstants._SC_PAGESIZE);
            Log.e("fastkv", "sysconf success pageSize=" + jSysconf);
            if (jSysconf <= 0 || jSysconf > 2147483647L) {
                return 16384;
            }
            return (int) jSysconf;
        } catch (Throwable th) {
            Log.e("fastkv", "sysconf  ignore =" + th.fillInStackTrace());
            return 16384;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m77665b(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                m77665b(file2);
            }
        }
        file.delete();
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m77666c(File file) {
        if (!file.isFile()) {
            return null;
        }
        long length = file.length();
        if ((length >> 32) != 0) {
            throw new IllegalArgumentException("file too large, path:" + file.getPath());
        }
        int i = (int) length;
        byte[] bArr = new byte[i];
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        int i2 = 0;
        while (i2 < i) {
            try {
                int i3 = randomAccessFile.read(bArr, i2, i - i2);
                if (i3 < 0) {
                    break;
                }
                i2 += i3;
            } finally {
                m77662a(randomAccessFile);
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m77667d(File file) {
        if (file.isFile()) {
            return true;
        }
        File parentFile = file.getParentFile();
        return parentFile != null && (parentFile.isDirectory() || parentFile.mkdirs()) && file.createNewFile();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m77664a(File file, byte[] bArr, AtomicBoolean atomicBoolean) throws Throwable {
        File file2;
        int length;
        boolean z = false;
        File file3 = null;
        try {
            try {
                length = bArr.length;
                file2 = new File(file.getParent(), file.getName() + ".tmp");
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            file2 = file3;
        }
        try {
            if (!m77667d(file2)) {
                Exception exc = new Exception("create file failed");
                InterfaceC18970a interfaceC18970a = AbstractC18891s.f68943a;
                if (interfaceC18970a != null) {
                    interfaceC18970a.mo77675b("FastKV", exc);
                }
                if (atomicBoolean != null && atomicBoolean.get()) {
                    m77663a(file2);
                    m77663a(file);
                }
                return false;
            }
            if (atomicBoolean != null && atomicBoolean.get()) {
                if (atomicBoolean.get()) {
                    m77663a(file2);
                    m77663a(file);
                }
                return false;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
            try {
                randomAccessFile.setLength(length);
                randomAccessFile.write(bArr, 0, length);
                if (atomicBoolean != null && atomicBoolean.get()) {
                    randomAccessFile.close();
                    if (atomicBoolean.get()) {
                        m77663a(file2);
                        m77663a(file);
                    }
                    return false;
                }
                randomAccessFile.getFD().sync();
                randomAccessFile.close();
                if (file2.renameTo(file) || ((!file.exists() || file.delete()) && file2.renameTo(file))) {
                    z = true;
                }
                if (atomicBoolean != null && atomicBoolean.get()) {
                    m77663a(file2);
                    m77663a(file);
                }
                return z;
            } catch (Throwable th2) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Exception e2) {
            e = e2;
            file3 = file2;
            Exception exc2 = new Exception("save bytes failed", e);
            InterfaceC18970a interfaceC18970a2 = AbstractC18891s.f68943a;
            if (interfaceC18970a2 != null) {
                interfaceC18970a2.mo77675b("FastKV", exc2);
            }
            if (atomicBoolean != null && atomicBoolean.get()) {
                m77663a(file3);
                m77663a(file);
            }
            return false;
        } catch (Throwable th4) {
            th = th4;
            if (atomicBoolean != null && atomicBoolean.get()) {
                m77663a(file2);
                m77663a(file);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m77662a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m77663a(File file) {
        try {
            if (file.exists()) {
                m77665b(file);
            }
        } catch (Throwable unused) {
        }
    }
}
