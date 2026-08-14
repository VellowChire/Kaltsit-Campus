package com.byazt.p597py;

import android.util.Pair;
import com.byazt.p338dy.InterfaceC7581a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.byazt.py.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2276, 16})
public abstract class AbstractC9539vf {
    /* JADX INFO: renamed from: vf */
    public static long m45730vf(ByteBuffer byteBuffer) {
        m45726dt(byteBuffer);
        return m45725a(byteBuffer, byteBuffer.position() + 16);
    }

    /* JADX INFO: renamed from: a */
    public static long m45724a(ByteBuffer byteBuffer) {
        m45726dt(byteBuffer);
        return m45725a(byteBuffer, byteBuffer.position() + 12);
    }

    /* JADX INFO: renamed from: t */
    public static int m45728t(ByteBuffer byteBuffer) {
        m45726dt(byteBuffer);
        return m45729vf(byteBuffer, byteBuffer.position() + 10);
    }

    /* JADX INFO: renamed from: vf */
    public static Pair<ByteBuffer, Long> m45731vf(InterfaceC7581a interfaceC7581a) throws IOException {
        if (interfaceC7581a.mo32431vf() < 22) {
            return null;
        }
        Pair<ByteBuffer, Long> pairM45732vf = m45732vf(interfaceC7581a, 0);
        return pairM45732vf != null ? pairM45732vf : m45732vf(interfaceC7581a, 65535);
    }

    /* JADX INFO: renamed from: vf */
    private static Pair<ByteBuffer, Long> m45732vf(InterfaceC7581a interfaceC7581a, int i) throws IOException {
        if (i < 0 || i > 65535) {
            throw new IllegalArgumentException("maxCommentSize: ".concat(String.valueOf(i)));
        }
        long jMo32431vf = interfaceC7581a.mo32431vf();
        if (jMo32431vf < 22) {
            return null;
        }
        int iMin = ((int) Math.min(i, jMo32431vf - 22)) + 22;
        long j = jMo32431vf - ((long) iMin);
        ByteBuffer byteBufferMo32433vf = interfaceC7581a.mo32433vf(j, iMin);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferMo32433vf.order(byteOrder);
        int iM45727i = m45727i(byteBufferMo32433vf);
        if (iM45727i == -1) {
            return null;
        }
        byteBufferMo32433vf.position(iM45727i);
        ByteBuffer byteBufferSlice = byteBufferMo32433vf.slice();
        byteBufferSlice.order(byteOrder);
        return new Pair<>(byteBufferSlice, Long.valueOf(j + ((long) iM45727i)));
    }

    /* JADX INFO: renamed from: i */
    private static int m45727i(ByteBuffer byteBuffer) {
        m45726dt(byteBuffer);
        int iCapacity = byteBuffer.capacity();
        if (iCapacity < 22) {
            return -1;
        }
        int i = iCapacity - 22;
        int iMin = Math.min(i, 65535);
        for (int i2 = 0; i2 <= iMin; i2++) {
            int i3 = i - i2;
            if (byteBuffer.getInt(i3) == 101010256 && m45729vf(byteBuffer, i3 + 20) == i2) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: dt */
    public static void m45726dt(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m45729vf(ByteBuffer byteBuffer, int i) {
        return byteBuffer.getShort(i) & 65535;
    }

    /* JADX INFO: renamed from: a */
    public static long m45725a(ByteBuffer byteBuffer, int i) {
        return ((long) byteBuffer.getInt(i)) & 4294967295L;
    }
}
