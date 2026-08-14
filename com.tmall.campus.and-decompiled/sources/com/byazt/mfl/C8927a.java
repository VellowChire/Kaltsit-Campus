package com.byazt.mfl;

import android.util.Pair;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10897w;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.byazt.mfl.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2439, 63})
public class C8927a {

    /* JADX INFO: renamed from: vf */
    public static String f39611vf = "";

    /* JADX INFO: renamed from: vf */
    public static String[] m41744vf(File file) {
        String str;
        String strM53196vf = "";
        try {
            ByteBuffer byteBufferM41737a = m41737a(file);
            if (m41743vf(byteBufferM41737a)) {
                strM53196vf = C10897w.m53196vf(byteBufferM41737a.array());
                str = "";
            } else {
                str = "without v2 & v3 signature.";
            }
        } catch (Exception unused) {
            str = strM53196vf;
        }
        return new String[]{strM53196vf, f39611vf, str};
    }

    /* JADX INFO: renamed from: a */
    private static ByteBuffer m41737a(File file) throws Exception {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(file, C13009t.f54750k);
        } catch (Throwable th) {
            th = th;
        }
        try {
            Pair<ByteBuffer, Long> pairM41740vf = m41740vf(randomAccessFile);
            ByteBuffer byteBuffer = (ByteBuffer) pairM41740vf.first;
            long jLongValue = ((Long) pairM41740vf.second).longValue();
            if (C8928t.m41754vf(randomAccessFile, jLongValue)) {
                throw new Exception("ZIP64 APK not supported");
            }
            ByteBuffer byteBuffer2 = (ByteBuffer) m41741vf(randomAccessFile, m41739vf(byteBuffer, jLongValue)).first;
            randomAccessFile.close();
            return byteBuffer2;
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                randomAccessFile2.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static Pair<ByteBuffer, Long> m41740vf(RandomAccessFile randomAccessFile) throws Exception {
        Pair<ByteBuffer, Long> pairM41751vf = C8928t.m41751vf(randomAccessFile);
        if (pairM41751vf != null) {
            return pairM41751vf;
        }
        throw new Exception("Not an APK file: ZIP End of Central Directory record not found");
    }

    /* JADX INFO: renamed from: vf */
    private static long m41739vf(ByteBuffer byteBuffer, long j) throws Exception {
        long jM41750vf = C8928t.m41750vf(byteBuffer);
        if (jM41750vf <= j) {
            if (C8928t.m41745a(byteBuffer) + jM41750vf == j) {
                return jM41750vf;
            }
            throw new Exception("ZIP Central Directory is not immediately followed by End of Central Directory");
        }
        throw new Exception("ZIP Central Directory offset out of range: " + jM41750vf + ". ZIP End of Central Directory offset: " + j);
    }

    /* JADX INFO: renamed from: vf */
    public static Pair<ByteBuffer, Long> m41741vf(RandomAccessFile randomAccessFile, long j) throws Exception {
        if (j < 32) {
            throw new Exception("APK too small for APK Signing Block. ZIP Central Directory offset: ".concat(String.valueOf(j)));
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        randomAccessFile.seek(j - ((long) byteBufferAllocate.capacity()));
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        if (byteBufferAllocate.getLong(8) != 2334950737559900225L || byteBufferAllocate.getLong(16) != 3617552046287187010L) {
            throw new Exception("No APK Signing Block before ZIP Central Directory");
        }
        long j2 = byteBufferAllocate.getLong(0);
        if (j2 < byteBufferAllocate.capacity() || j2 > 2147483639) {
            throw new Exception("APK Signing Block size out of range: ".concat(String.valueOf(j2)));
        }
        int i = (int) (8 + j2);
        long j3 = j - ((long) i);
        if (j3 < 0) {
            throw new Exception("APK Signing Block offset out of range: ".concat(String.valueOf(j3)));
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i);
        byteBufferAllocate2.order(byteOrder);
        randomAccessFile.seek(j3);
        randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
        long j4 = byteBufferAllocate2.getLong(0);
        if (j4 != j2) {
            throw new Exception("APK Signing Block sizes in header and footer do not match: " + j4 + " vs " + j2);
        }
        return Pair.create(byteBufferAllocate2, Long.valueOf(j3));
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m41743vf(ByteBuffer byteBuffer) throws Exception {
        m41738a(byteBuffer);
        ByteBuffer byteBufferM41742vf = m41742vf(byteBuffer, 8, byteBuffer.capacity() - 24);
        int i = 0;
        while (byteBufferM41742vf.hasRemaining()) {
            i++;
            if (byteBufferM41742vf.remaining() < 8) {
                throw new Exception("Insufficient data to read size of APK Signing Block entry #".concat(String.valueOf(i)));
            }
            long j = byteBufferM41742vf.getLong();
            if (j < 4 || j > 2147483647L) {
                throw new Exception("APK Signing Block entry #" + i + " size out of range: " + j);
            }
            int i2 = (int) j;
            int iPosition = byteBufferM41742vf.position() + i2;
            if (i2 > byteBufferM41742vf.remaining()) {
                throw new Exception("APK Signing Block entry #" + i + " size out of range: " + i2 + ", available: " + byteBufferM41742vf.remaining());
            }
            int i3 = byteBufferM41742vf.getInt();
            if (i3 == -262969152) {
                f39611vf = "V3";
                return true;
            }
            if (i3 == 1896449818) {
                f39611vf = "V2";
                return true;
            }
            byteBufferM41742vf.position(iPosition);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static void m41738a(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    /* JADX INFO: renamed from: vf */
    private static ByteBuffer m41742vf(ByteBuffer byteBuffer, int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("start: ".concat(String.valueOf(i)));
        }
        if (i2 < i) {
            throw new IllegalArgumentException("end < start: " + i2 + " < " + i);
        }
        int iCapacity = byteBuffer.capacity();
        if (i2 > byteBuffer.capacity()) {
            throw new IllegalArgumentException("end > capacity: " + i2 + " > " + iCapacity);
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        try {
            byteBuffer.position(0);
            byteBuffer.limit(i2);
            byteBuffer.position(i);
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            return byteBufferSlice;
        } finally {
            byteBuffer.position(0);
            byteBuffer.limit(iLimit);
            byteBuffer.position(iPosition);
        }
    }
}
