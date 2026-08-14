package com.android.taobao.zstd;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class ZstdOutputStream extends FilterOutputStream {
    public byte[] buf;
    public boolean closed;
    public final boolean syncFlush;
    public boolean usesDefaultDeflater;
    public ZstdStreamDeflater zstdStream;

    public ZstdOutputStream(OutputStream out, ZstdStreamDeflater zst, int size, boolean syncFlush) {
        super(out);
        this.closed = false;
        this.usesDefaultDeflater = false;
        Zstd.check();
        if (out == null || zst == null) {
            throw null;
        }
        if (size <= 0) {
            throw new IllegalArgumentException("buffer size <= 0");
        }
        this.zstdStream = zst;
        this.buf = new byte[size];
        this.syncFlush = syncFlush;
    }

    public ZstdOutputStream(OutputStream out, ZstdStreamDeflater zst, boolean syncFlush) {
        this(out, zst, 16384, syncFlush);
    }

    public ZstdOutputStream(OutputStream out, ZstdStreamDeflater zst) {
        this(out, zst, 16384, false);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int b) throws IOException, ZstdException {
        write(new byte[]{(byte) (b & 255)}, 0, 1);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] b) throws IOException, ZstdException {
        write(b, 0, b.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] b, int off, int len) throws IndexOutOfBoundsException, IOException, ZstdException {
        int i = off + len;
        if ((off | len | i | (b.length - i)) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (len == 0) {
            return;
        }
        if (this.zstdStream.allInputCompressed()) {
            this.zstdStream.setInput(b, off, len);
            while (!this.zstdStream.allInputCompressed()) {
                compress();
            }
        }
    }

    public void compress() throws IOException, ZstdException {
        ZstdStreamDeflater zstdStreamDeflater = this.zstdStream;
        byte[] bArr = this.buf;
        int iCompress = zstdStreamDeflater.compress(bArr, 0, bArr.length);
        if (iCompress > 0) {
            ((FilterOutputStream) this).out.write(this.buf, 0, iCompress);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public synchronized void flush() throws IOException, ZstdException {
        try {
            if (this.syncFlush) {
                do {
                    ZstdStreamDeflater zstdStreamDeflater = this.zstdStream;
                    byte[] bArr = this.buf;
                    int iFlush = zstdStreamDeflater.flush(bArr, 0, bArr.length);
                    if (iFlush > 0) {
                        ((FilterOutputStream) this).out.write(this.buf, 0, iFlush);
                    }
                } while (this.zstdStream.remainCompressedData());
            }
            ((FilterOutputStream) this).out.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void finish() throws IOException, ZstdException {
        do {
            try {
                ZstdStreamDeflater zstdStreamDeflater = this.zstdStream;
                byte[] bArr = this.buf;
                int iFinish = zstdStreamDeflater.finish(bArr, 0, bArr.length);
                if (iFinish > 0) {
                    ((FilterOutputStream) this).out.write(this.buf, 0, iFinish);
                }
            } catch (Throwable th) {
                throw th;
            }
        } while (this.zstdStream.remainCompressedData());
        this.zstdStream.reset();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException, ZstdException {
        close(true);
    }

    public synchronized void close(boolean closeOutStream) throws IOException, ZstdException {
        try {
            if (!this.closed) {
                finish();
                if (this.usesDefaultDeflater) {
                    this.zstdStream.close();
                }
                if (closeOutStream) {
                    ((FilterOutputStream) this).out.close();
                }
                this.closed = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
