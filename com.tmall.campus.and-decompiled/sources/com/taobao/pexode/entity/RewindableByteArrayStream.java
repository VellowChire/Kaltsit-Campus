package com.taobao.pexode.entity;

import java.io.FileDescriptor;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class RewindableByteArrayStream extends RewindableStream {
    public byte[] buf;
    public int count;
    public final int mInitialOffset;
    public int mark;
    public int pos;

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public FileDescriptor getFD() {
        return null;
    }

    public RewindableByteArrayStream(byte[] bArr, int i, int i2) {
        super(1);
        this.buf = bArr;
        this.pos = i;
        this.mark = i;
        int i3 = i2 + i;
        this.count = i3 > bArr.length ? bArr.length : i3;
        this.mInitialOffset = i;
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public void rewind() {
        this.pos = this.mInitialOffset;
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public byte[] getBuffer() {
        return this.buf;
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public int getBufferOffset() {
        return this.mInitialOffset;
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public int getBufferLength() {
        return this.count;
    }

    @Override // java.io.InputStream
    public synchronized int available() {
        return this.count - this.pos;
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i) {
        this.mark = this.pos;
    }

    @Override // java.io.InputStream
    public synchronized int read() {
        int i;
        int i2 = this.pos;
        if (i2 < this.count) {
            byte[] bArr = this.buf;
            this.pos = i2 + 1;
            i = bArr[i2] & 255;
        } else {
            i = -1;
        }
        return i;
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        int i3 = this.pos;
        int i4 = this.count;
        if (i3 >= i4) {
            return -1;
        }
        if (i2 == 0) {
            return 0;
        }
        if (i4 - i3 < i2) {
            i2 = i4 - i3;
        }
        System.arraycopy(this.buf, i3, bArr, i, i2);
        this.pos += i2;
        return i2;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.pos = this.mark;
    }

    @Override // java.io.InputStream
    public synchronized long skip(long j) {
        if (j <= 0) {
            return 0L;
        }
        int i = this.pos;
        int i2 = this.count;
        if (i2 - i >= j) {
            i2 = (int) (((long) i) + j);
        }
        this.pos = i2;
        return i2 - i;
    }
}
