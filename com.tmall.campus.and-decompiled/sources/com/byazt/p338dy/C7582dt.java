package com.byazt.p338dy;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: renamed from: com.byazt.dy.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1560, 71})
public class C7582dt implements InterfaceC7581a {

    /* JADX INFO: renamed from: a */
    public final long f32233a;

    /* JADX INFO: renamed from: t */
    public final long f32234t;

    /* JADX INFO: renamed from: vf */
    public final FileChannel f32235vf;

    public C7582dt(FileChannel fileChannel, long j, long j2) {
        if (j < 0) {
            throw new IndexOutOfBoundsException("offset: ".concat(String.valueOf(j2)));
        }
        if (j2 < 0) {
            throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(j2)));
        }
        this.f32235vf = fileChannel;
        this.f32233a = j;
        this.f32234t = j2;
    }

    @Override // com.byazt.p338dy.InterfaceC7581a
    /* JADX INFO: renamed from: vf */
    public long mo32431vf() {
        long j = this.f32234t;
        if (j != -1) {
            return j;
        }
        try {
            return this.f32235vf.size();
        } catch (IOException unused) {
            return 0L;
        }
    }

    @Override // com.byazt.p338dy.InterfaceC7581a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C7582dt mo32432vf(long j, long j2) {
        long jMo32431vf = mo32431vf();
        m32434vf(j, j2, jMo32431vf);
        return (j == 0 && j2 == jMo32431vf) ? this : new C7582dt(this.f32235vf, this.f32233a + j, j2);
    }

    /* JADX INFO: renamed from: vf */
    public void m32436vf(long j, int i, ByteBuffer byteBuffer) throws IOException {
        int i2;
        m32434vf(j, i, mo32431vf());
        if (i == 0) {
            return;
        }
        if (i > byteBuffer.remaining()) {
            throw new BufferOverflowException();
        }
        long j2 = this.f32233a + j;
        int iLimit = byteBuffer.limit();
        try {
            byteBuffer.limit(byteBuffer.position() + i);
            while (i > 0) {
                synchronized (this.f32235vf) {
                    this.f32235vf.position(j2);
                    i2 = this.f32235vf.read(byteBuffer);
                }
                j2 += (long) i2;
                i -= i2;
            }
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    @Override // com.byazt.p338dy.InterfaceC7581a
    /* JADX INFO: renamed from: vf */
    public ByteBuffer mo32433vf(long j, int i) throws IOException {
        if (i < 0) {
            throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(i)));
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        m32436vf(j, i, byteBufferAllocate);
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    /* JADX INFO: renamed from: vf */
    private static void m32434vf(long j, long j2, long j3) {
        if (j < 0) {
            throw new IndexOutOfBoundsException("offset: ".concat(String.valueOf(j)));
        }
        if (j2 < 0) {
            throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(j2)));
        }
        if (j > j3) {
            throw new IndexOutOfBoundsException("offset (" + j + ") > source size (" + j3 + ")");
        }
        long j4 = j + j2;
        if (j4 < j) {
            throw new IndexOutOfBoundsException("offset (" + j + ") + size (" + j2 + ") overflow");
        }
        if (j4 <= j3) {
            return;
        }
        throw new IndexOutOfBoundsException("offset (" + j + ") + size (" + j2 + ") > source size (" + j3 + ")");
    }
}
