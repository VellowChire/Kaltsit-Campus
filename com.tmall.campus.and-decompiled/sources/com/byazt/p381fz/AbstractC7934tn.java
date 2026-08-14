package com.byazt.p381fz;

import android.util.Pair;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.byazt.fz.tn */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 735, 86})
public abstract class AbstractC7934tn {
    /* JADX INFO: renamed from: vf */
    public static Pair<ByteBuffer, Long> m35167vf(RandomAccessFile randomAccessFile) throws IOException {
        if (randomAccessFile.length() < 22) {
            return null;
        }
        Pair<ByteBuffer, Long> pairM35168vf = m35168vf(randomAccessFile, 0);
        return pairM35168vf != null ? pairM35168vf : m35168vf(randomAccessFile, 65535);
    }

    /* JADX INFO: renamed from: vf */
    private static Pair<ByteBuffer, Long> m35168vf(RandomAccessFile randomAccessFile, int i) throws IOException {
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
        int iM35164t = m35164t(byteBufferAllocate);
        if (iM35164t == -1) {
            return null;
        }
        byteBufferAllocate.position(iM35164t);
        ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
        byteBufferSlice.order(byteOrder);
        return Pair.create(byteBufferSlice, Long.valueOf(jCapacity + ((long) iM35164t)));
    }

    /* JADX INFO: renamed from: t */
    private static int m35164t(ByteBuffer byteBuffer) {
        m35163dt(byteBuffer);
        int iCapacity = byteBuffer.capacity();
        if (iCapacity < 22) {
            return -1;
        }
        int i = iCapacity - 22;
        int iMin = Math.min(i, 65535);
        for (int i2 = 0; i2 <= iMin; i2++) {
            int i3 = i - i2;
            if (byteBuffer.getInt(i3) == 101010256 && m35165vf(byteBuffer, i3 + 20) == i2) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: vf */
    public static final boolean m35171vf(RandomAccessFile randomAccessFile, long j) throws IOException {
        long j2 = j - 20;
        if (j2 < 0) {
            return false;
        }
        randomAccessFile.seek(j2);
        return randomAccessFile.readInt() == 1347094023;
    }

    /* JADX INFO: renamed from: vf */
    public static long m35166vf(ByteBuffer byteBuffer) {
        m35163dt(byteBuffer);
        return m35162a(byteBuffer, byteBuffer.position() + 16);
    }

    /* JADX INFO: renamed from: vf */
    public static void m35170vf(ByteBuffer byteBuffer, long j) {
        m35163dt(byteBuffer);
        m35169vf(byteBuffer, byteBuffer.position() + 16, j);
    }

    /* JADX INFO: renamed from: a */
    public static long m35161a(ByteBuffer byteBuffer) {
        m35163dt(byteBuffer);
        return m35162a(byteBuffer, byteBuffer.position() + 12);
    }

    /* JADX INFO: renamed from: dt */
    private static void m35163dt(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    /* JADX INFO: renamed from: vf */
    private static int m35165vf(ByteBuffer byteBuffer, int i) {
        return byteBuffer.getShort(i) & 65535;
    }

    /* JADX INFO: renamed from: a */
    private static long m35162a(ByteBuffer byteBuffer, int i) {
        return ((long) byteBuffer.getInt(i)) & 4294967295L;
    }

    /* JADX INFO: renamed from: vf */
    private static void m35169vf(ByteBuffer byteBuffer, int i, long j) {
        if (j < 0 || j > 4294967295L) {
            throw new IllegalArgumentException("uint32 value of out range: ".concat(String.valueOf(j)));
        }
        byteBuffer.putInt(byteBuffer.position() + i, (int) j);
    }
}
