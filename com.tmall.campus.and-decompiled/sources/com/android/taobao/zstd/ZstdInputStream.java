package com.android.taobao.zstd;

import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class ZstdInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: b */
    public final byte[] f10149b;
    public byte[] buf;
    public boolean closed;
    public boolean reachEOF;
    public final byte[] singleByteBuf;
    public ZstdStreamInflater zstdStream;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    public ZstdInputStream(InputStream in, ZstdStreamInflater zst, int size) {
        super(in);
        this.closed = false;
        this.reachEOF = false;
        this.singleByteBuf = new byte[1];
        this.f10149b = new byte[512];
        Zstd.check();
        if (in == null || zst == null) {
            throw null;
        }
        if (size <= 0) {
            throw new IllegalArgumentException("buffer size <= 0");
        }
        this.zstdStream = zst;
        this.buf = new byte[size];
    }

    public ZstdInputStream(InputStream in, ZstdStreamInflater zst) {
        this(in, zst, 16384);
    }

    public ZstdInputStream(InputStream in) {
        this(in, new ZstdStreamInflater());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException, ZstdException {
        ensureOpen();
        if (read(this.singleByteBuf, 0, 1) == -1) {
            return -1;
        }
        return this.singleByteBuf[0] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] b) throws IOException, ZstdException {
        return read(b, 0, b.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] b, int off, int len) throws IndexOutOfBoundsException, IOException, NullPointerException, ZstdException {
        try {
            ensureOpen();
            if (b == null) {
                throw new NullPointerException();
            }
            if (off < 0 || len < 0 || len > b.length - off) {
                throw new IndexOutOfBoundsException();
            }
            if (len == 0) {
                return 0;
            }
            while (true) {
                int iDecompress = this.zstdStream.decompress(b, off, len);
                if (iDecompress != 0) {
                    return iDecompress;
                }
                if (this.zstdStream.frameFinished()) {
                    if (available() > 0) {
                        fill();
                    } else {
                        this.reachEOF = true;
                        return -1;
                    }
                } else if (this.zstdStream.allInputDecompressed()) {
                    fill();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        ensureOpen();
        return ((FilterInputStream) this).in.available() > 0 ? 1 : 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long n) throws IOException {
        if (n < 0) {
            throw new IllegalArgumentException("negative skip length");
        }
        ensureOpen();
        int iMin = (int) Math.min(n, 2147483647L);
        int i = 0;
        while (true) {
            if (i >= iMin) {
                break;
            }
            int length = iMin - i;
            byte[] bArr = this.f10149b;
            if (length > bArr.length) {
                length = bArr.length;
            }
            int i2 = read(bArr, 0, length);
            if (i2 == -1) {
                this.reachEOF = true;
                break;
            }
            i += i2;
        }
        return i;
    }

    public void fill() throws IOException {
        ensureOpen();
        InputStream inputStream = ((FilterInputStream) this).in;
        byte[] bArr = this.buf;
        int i = inputStream.read(bArr, 0, bArr.length);
        if (i == -1) {
            throw new EOFException("Unexpected end of ZSTD input stream");
        }
        this.zstdStream.setInput(this.buf, 0, i);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int readlimit) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        throw new IOException("mark/reset not supported");
    }

    public final void ensureOpen() throws IOException {
        if (this.closed) {
            throw new IOException("Zstd Stream closed");
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        close(true);
    }

    public synchronized void close(boolean closeInputStream) throws IOException, ZstdException {
        try {
            if (!this.closed) {
                this.zstdStream.close();
                if (closeInputStream) {
                    ((FilterInputStream) this).in.close();
                }
                this.closed = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
