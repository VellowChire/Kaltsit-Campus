package com.byazt.mfl;

import android.util.Pair;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.byazt.mfl.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2439, 15})
public class C8928t {
    /* JADX INFO: renamed from: vf */
    public static Pair<ByteBuffer, Long> m41751vf(RandomAccessFile randomAccessFile) throws IOException {
        if (randomAccessFile.length() < 22) {
            return null;
        }
        Pair<ByteBuffer, Long> pairM41752vf = m41752vf(randomAccessFile, 0);
        return pairM41752vf != null ? pairM41752vf : m41752vf(randomAccessFile, 65535);
    }

    /* JADX INFO: renamed from: vf */
    private static Pair<ByteBuffer, Long> m41752vf(RandomAccessFile randomAccessFile, int i) throws IOException {
        if (i < 0 || i > 65535) {
            throw new IllegalArgumentException("maxCommentSize: ".concat(String.valueOf(i)));
        }
        long length = randomAccessFile.length();
        if (length < 22) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((int) Math.min(i, length - 22)) + 22);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        long jCapacity = length - ((long) byteBufferAllocate.capacity());
        randomAccessFile.seek(jCapacity);
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        int iM41748t = m41748t(byteBufferAllocate);
        if (iM41748t == -1) {
            return null;
        }
        byteBufferAllocate.position(iM41748t);
        ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
        byteBufferSlice.order(byteOrder);
        return Pair.create(byteBufferSlice, Long.valueOf(jCapacity + ((long) iM41748t)));
    }

    /* JADX INFO: renamed from: t */
    private static int m41748t(ByteBuffer byteBuffer) {
        m41747dt(byteBuffer);
        int iCapacity = byteBuffer.capacity();
        if (iCapacity < 22) {
            return -1;
        }
        int i = iCapacity - 22;
        int iMin = Math.min(i, 65535);
        for (int i2 = 0; i2 <= iMin; i2++) {
            int i3 = i - i2;
            if (byteBuffer.getInt(i3) == 101010256 && m41749vf(byteBuffer, i3 + 20) == i2) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: vf */
    public static final boolean m41754vf(RandomAccessFile randomAccessFile, long j) throws IOException {
        long j2 = j - 20;
        if (j2 < 0) {
            return false;
        }
        randomAccessFile.seek(j2);
        return randomAccessFile.readInt() == 1347094023;
    }

    /* JADX INFO: renamed from: vf */
    public static long m41750vf(ByteBuffer byteBuffer) {
        m41747dt(byteBuffer);
        return m41746a(byteBuffer, byteBuffer.position() + 16);
    }

    /* JADX INFO: renamed from: a */
    public static long m41745a(ByteBuffer byteBuffer) {
        m41747dt(byteBuffer);
        return m41746a(byteBuffer, byteBuffer.position() + 12);
    }

    /* JADX INFO: renamed from: dt */
    private static void m41747dt(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    /* JADX INFO: renamed from: vf */
    private static int m41749vf(ByteBuffer byteBuffer, int i) {
        return byteBuffer.getShort(i) & 65535;
    }

    /* JADX INFO: renamed from: a */
    private static long m41746a(ByteBuffer byteBuffer, int i) {
        return ((long) byteBuffer.getInt(i)) & 4294967295L;
    }

    /* JADX INFO: renamed from: vf */
    public static void m41753vf(ZipFile zipFile) {
        if (zipFile == null) {
            return;
        }
        try {
            zipFile.close();
        } catch (Throwable unused) {
        }
    }
}
