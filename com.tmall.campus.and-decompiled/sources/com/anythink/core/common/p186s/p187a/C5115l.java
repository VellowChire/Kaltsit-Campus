package com.anythink.core.common.p186s.p187a;

import android.annotation.SuppressLint;
import com.anythink.core.common.p186s.p187a.p188a.InterfaceC5104c;
import java.io.Closeable;
import java.io.File;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.SecureRandom;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.anythink.core.common.s.a.l */
/* JADX INFO: loaded from: classes2.dex */
final class C5115l {

    /* JADX INFO: renamed from: a */
    static final int f17160a = 32;

    /* JADX INFO: renamed from: b */
    private static final int f17161b = 16384;

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.l$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        static final SecureRandom f17162a = new SecureRandom();

        /* JADX INFO: renamed from: b */
        static final char[] f17163b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m13806a() {
        byte[] bArr = new byte[16];
        a.f17162a.nextBytes(bArr);
        char[] cArr = new char[32];
        for (int i = 0; i < 16; i++) {
            byte b = bArr[i];
            int i2 = i << 1;
            char[] cArr2 = a.f17163b;
            cArr[i2] = cArr2[(b >> 4) & 15];
            cArr[i2 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    @SuppressLint({"DiscouragedPrivateApi"})
    /* JADX INFO: renamed from: b */
    public static int m13814b() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            Method declaredMethod = cls.getDeclaredMethod("pageSize", new Class[0]);
            declaredMethod.setAccessible(true);
            return ((Integer) declaredMethod.invoke(declaredField.get(null), new Object[0])).intValue();
        } catch (Throwable unused) {
            return 16384;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m13811a(File file) {
        if (file.isFile()) {
            return true;
        }
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            return (parentFile.isDirectory() || parentFile.mkdirs()) && file.createNewFile();
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m13816b(File file) {
        if (!file.isFile()) {
            return null;
        }
        long length = file.length();
        if ((length >> 32) != 0) {
            throw new IllegalArgumentException("file too large, path:" + file.getPath());
        }
        int i = (int) length;
        byte[] bArr = new byte[i];
        m13809a(file, bArr, i);
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public static void m13809a(File file, byte[] bArr, int i) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        int i2 = 0;
        while (i2 < i) {
            try {
                int i3 = randomAccessFile.read(bArr, i2, i - i2);
                if (i3 < 0) {
                    break;
                } else {
                    i2 += i3;
                }
            } finally {
                m13807a(randomAccessFile);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m13813a(File file, byte[] bArr, AtomicBoolean atomicBoolean) throws Throwable {
        int length;
        File file2;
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
        }
        try {
        } catch (Exception e2) {
            e = e2;
            file3 = file2;
        } catch (Throwable th2) {
            th = th2;
            file3 = file2;
            if (atomicBoolean != null && atomicBoolean.get()) {
                m13817c(file3);
                m13817c(file);
            }
            throw th;
        }
        if (!m13811a(file2)) {
            m13810a(new Exception("create file failed"));
            if (atomicBoolean != null && atomicBoolean.get()) {
                m13817c(file2);
                m13817c(file);
            }
            return false;
        }
        if (atomicBoolean != null && atomicBoolean.get()) {
            if (atomicBoolean.get()) {
                m13817c(file2);
                m13817c(file);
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
                    m13817c(file2);
                    m13817c(file);
                }
                return false;
            }
            randomAccessFile.getFD().sync();
            randomAccessFile.close();
            boolean zM13812a = m13812a(file2, file);
            if (atomicBoolean != null && atomicBoolean.get()) {
                m13817c(file2);
                m13817c(file);
            }
            return zM13812a;
        } finally {
        }
        e = e2;
        file3 = file2;
        m13810a(new Exception("save bytes failed", e));
        if (atomicBoolean != null && atomicBoolean.get()) {
            m13817c(file3);
            m13817c(file);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m13812a(File file, File file2) {
        if (file.renameTo(file2)) {
            return true;
        }
        return (!file2.exists() || file2.delete()) && file.renameTo(file2);
    }

    /* JADX INFO: renamed from: a */
    public static void m13807a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m13817c(File file) {
        try {
            if (file.exists()) {
                m13818d(file);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m13818d(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                m13818d(file2);
            }
        }
        file.delete();
    }

    /* JADX INFO: renamed from: a */
    public static void m13808a(File file, String str) throws Throwable {
        File[] fileArrListFiles;
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            try {
                File file3 = new File(str, file2.getName());
                if (file2.exists() && !file3.exists() && !file2.renameTo(file3)) {
                    m13813a(file3, m13816b(file2), (AtomicBoolean) null);
                    m13817c(file2);
                }
            } catch (Exception e) {
                m13810a(e);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m13815b(File file, File file2) throws Throwable {
        if (!file.exists() || file2.exists() || file.renameTo(file2)) {
            return;
        }
        m13813a(file2, m13816b(file), (AtomicBoolean) null);
        m13817c(file);
    }

    /* JADX INFO: renamed from: a */
    private static int m13805a(int[] iArr, int i) {
        int length = iArr.length - 1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (i2 + length) >>> 1;
            int i4 = iArr[i3];
            if (i4 < i) {
                i2 = i3 + 1;
            } else {
                if (i4 <= i) {
                    return i3;
                }
                length = i3 - 1;
            }
        }
        return length;
    }

    /* JADX INFO: renamed from: a */
    private static void m13810a(Exception exc) {
        InterfaceC5104c interfaceC5104c = C5111h.f17120a;
        if (interfaceC5104c != null) {
            interfaceC5104c.mo13699b("FastKV", exc);
        }
    }
}
