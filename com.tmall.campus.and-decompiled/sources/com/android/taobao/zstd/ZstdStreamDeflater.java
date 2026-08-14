package com.android.taobao.zstd;

import androidx.annotation.Keep;
import com.android.taobao.zstd.dict.ZstdCompressDict;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class ZstdStreamDeflater {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "ZstdStreamDeflater";
    private byte[] buf;
    private int len;
    private int level;
    private int off;
    private int pos;
    private int remain;
    private long streamPtr;
    private long totalCompressed;
    private long totalRaw;

    public static native long compressBufferBound(long src_size);

    private native int compressStream(long stream, byte[] dst, int dst_off, int dst_size, byte[] src, int src_off, int src_size);

    private native long createStream();

    private native int destroyStream(long stream);

    private native int flushEndStream(long stream, byte[] dst, int dst_off, int dst_size, boolean flush);

    private static native void initIDs();

    static {
        Zstd.init();
        initIDs();
    }

    public ZstdStreamDeflater() {
        this(3);
    }

    public ZstdStreamDeflater(int level) {
        Zstd.check();
        this.buf = new byte[0];
        this.len = 0;
        this.off = 0;
        this.pos = 0;
        this.remain = 0;
        this.totalCompressed = 0L;
        this.totalRaw = 0L;
        this.level = 3;
        this.streamPtr = createStream();
        setLevel(level);
    }

    public void setLevel(int level) {
        synchronized (this) {
            try {
                if (this.level != level) {
                    this.level = level;
                    ensureOpen();
                    Zstd.setCompressLevel(this.streamPtr, level);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setChecksum(boolean enable) {
        synchronized (this) {
            ensureOpen();
            Zstd.setChecksum(this.streamPtr, enable);
        }
    }

    public void loadDict(byte[] dict) {
        synchronized (this) {
            ensureOpen();
            ZstdCompressDict.loadDict(this.streamPtr, dict);
        }
    }

    public void setDict(ZstdCompressDict dict) {
        synchronized (this) {
            ensureOpen();
            ZstdCompressDict.setDict(this.streamPtr, dict);
        }
    }

    public void setInput(byte[] b, int off, int len) {
        if (b == null || off < 0 || len < 0 || off > b.length - len) {
            throw new IllegalArgumentException();
        }
        synchronized (this) {
            this.buf = b;
            this.off = off;
            this.len = len;
            this.pos = 0;
            this.totalRaw += (long) len;
        }
    }

    public void setInput(byte[] b) {
        setInput(b, 0, b.length);
    }

    public boolean allInputCompressed() {
        boolean z;
        synchronized (this) {
            try {
                int i = this.len;
                z = i == 0 || this.pos == i;
            } finally {
            }
        }
        return z;
    }

    public boolean remainCompressedData() {
        boolean z;
        synchronized (this) {
            z = this.remain > 0;
        }
        return z;
    }

    public long getTotalRaw() {
        return this.totalRaw;
    }

    public long getTotalCompressed() {
        return this.totalCompressed;
    }

    public int compress(byte[] b) throws IllegalStateException, IllegalArgumentException, ZstdException {
        return compress(b, 0, b.length);
    }

    public int compress(byte[] b, int off, int len) throws IllegalStateException, IllegalArgumentException, ZstdException {
        int iCompressStream;
        if (b == null || off < 0 || len < 0 || off > b.length - len) {
            throw new IllegalArgumentException();
        }
        synchronized (this) {
            ensureOpen();
            iCompressStream = compressStream(this.streamPtr, b, off, len, this.buf, this.off, this.len);
            long j = iCompressStream;
            Zstd.throwExceptionIfError(j);
            this.totalCompressed += j;
        }
        return iCompressStream;
    }

    public int flush(byte[] b, int off, int len) throws IllegalStateException, IllegalArgumentException, ZstdException {
        return flushEnd(b, off, len, true);
    }

    public int flush(byte[] b) throws IllegalStateException, IllegalArgumentException, ZstdException {
        return flush(b, 0, b.length);
    }

    public int finish(byte[] b, int off, int len) throws IllegalStateException, IllegalArgumentException, ZstdException {
        return flushEnd(b, off, len, false);
    }

    public int finish(byte[] b) throws IllegalStateException, IllegalArgumentException, ZstdException {
        return finish(b, 0, b.length);
    }

    public void close() {
        synchronized (this) {
            try {
                long j = this.streamPtr;
                if (j != 0) {
                    destroyStream(j);
                    this.streamPtr = 0L;
                    this.buf = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void finalize() throws Throwable {
        close();
    }

    public void reset() {
        synchronized (this) {
            ensureOpen();
            resetStream(this.streamPtr);
            this.len = 0;
            this.off = 0;
            this.pos = 0;
            this.remain = 0;
            this.totalCompressed = 0L;
            this.totalRaw = 0L;
        }
    }

    private void ensureOpen() {
        if (this.streamPtr == 0) {
            throw new IllegalStateException("ZstdStreamDeflater has been closed");
        }
    }

    private int flushEnd(byte[] b, int off, int len, boolean onlyFlush) throws IllegalStateException, IllegalArgumentException, ZstdException {
        int iFlushEndStream;
        if (b == null || off < 0 || len < 0 || off > b.length - len) {
            throw new IllegalArgumentException();
        }
        synchronized (this) {
            ensureOpen();
            iFlushEndStream = flushEndStream(this.streamPtr, b, off, len, onlyFlush);
            long j = iFlushEndStream;
            Zstd.throwExceptionIfError(j);
            this.totalCompressed += j;
        }
        return iFlushEndStream;
    }

    private void resetStream(long stream) {
        Zstd.resetCContext(stream, 1);
    }
}
