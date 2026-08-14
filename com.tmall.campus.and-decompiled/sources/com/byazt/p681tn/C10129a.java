package com.byazt.p681tn;

import com.byazt.p260al.C7009a;
import com.byazt.p338dy.InterfaceC7581a;
import com.byazt.p450ix.C8468a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.byazt.tn.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 86, 63})
public class C10129a {
    /* JADX INFO: renamed from: vf */
    public static C10130t m49441vf(InterfaceC7581a interfaceC7581a, C8468a c8468a, int i) throws Exception {
        try {
            C7009a.vf vfVarM26949vf = C7009a.m26949vf(interfaceC7581a, c8468a);
            long jM26952vf = vfVarM26949vf.m26952vf();
            InterfaceC7581a interfaceC7581aM26951a = vfVarM26949vf.m26951a();
            ByteBuffer byteBufferMo32433vf = interfaceC7581aM26951a.mo32433vf(0L, (int) interfaceC7581aM26951a.mo32431vf());
            byteBufferMo32433vf.order(ByteOrder.LITTLE_ENDIAN);
            return new C10130t(m49442vf(byteBufferMo32433vf, i), jM26952vf, c8468a.m38755vf(), c8468a.m38752dt(), c8468a.m38753i());
        } catch (Exception e) {
            throw new Exception(e.getMessage(), e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static ByteBuffer m49442vf(ByteBuffer byteBuffer, int i) throws Exception {
        m49444vf(byteBuffer);
        ByteBuffer byteBufferM49443vf = m49443vf(byteBuffer, 8, byteBuffer.capacity() - 24);
        int i2 = 0;
        while (byteBufferM49443vf.hasRemaining()) {
            i2++;
            if (byteBufferM49443vf.remaining() < 8) {
                throw new Exception("Insufficient data to read size of APK Signing Block entry #".concat(String.valueOf(i2)));
            }
            long j = byteBufferM49443vf.getLong();
            if (j < 4 || j > 2147483647L) {
                throw new Exception("APK Signing Block entry #" + i2 + " size out of range: " + j);
            }
            int i3 = (int) j;
            int iPosition = byteBufferM49443vf.position() + i3;
            if (i3 > byteBufferM49443vf.remaining()) {
                throw new Exception("APK Signing Block entry #" + i2 + " size out of range: " + i3 + ", available: " + byteBufferM49443vf.remaining());
            }
            if (byteBufferM49443vf.getInt() == i) {
                return m49439a(byteBufferM49443vf, i3 - 4);
            }
            byteBufferM49443vf.position(iPosition);
        }
        throw new Exception("No APK Signature Scheme block in APK Signing Block with ID: ".concat(String.valueOf(i)));
    }

    /* JADX INFO: renamed from: vf */
    public static void m49444vf(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    /* JADX INFO: renamed from: vf */
    private static ByteBuffer m49443vf(ByteBuffer byteBuffer, int i, int i2) {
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

    /* JADX INFO: renamed from: a */
    private static ByteBuffer m49439a(ByteBuffer byteBuffer, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("size: ".concat(String.valueOf(i)));
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i2 = i + iPosition;
        if (i2 < iPosition || i2 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i2);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i2);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    /* JADX INFO: renamed from: a */
    public static ByteBuffer m49438a(ByteBuffer byteBuffer) throws Exception {
        if (byteBuffer.remaining() < 4) {
            throw new Exception("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
        }
        int i = byteBuffer.getInt();
        if (i < 0) {
            throw new IllegalArgumentException("Negative length");
        }
        if (i > byteBuffer.remaining()) {
            throw new Exception("Length-prefixed field longer than remaining buffer. Field length: " + i + ", remaining: " + byteBuffer.remaining());
        }
        return m49439a(byteBuffer, i);
    }

    /* JADX INFO: renamed from: t */
    public static byte[] m49440t(ByteBuffer byteBuffer) throws Exception {
        int i = byteBuffer.getInt();
        if (i < 0) {
            throw new Exception("Negative length");
        }
        if (i > byteBuffer.remaining()) {
            throw new Exception("Underflow while reading length-prefixed value. Length: " + i + ", available: " + byteBuffer.remaining());
        }
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return bArr;
    }
}
