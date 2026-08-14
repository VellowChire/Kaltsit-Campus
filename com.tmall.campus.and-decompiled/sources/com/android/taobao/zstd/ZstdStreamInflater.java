package com.android.taobao.zstd;

import androidx.annotation.Keep;
import com.android.taobao.zstd.dict.ZstdDecompressDict;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class ZstdStreamInflater {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "ZstdStreamInflater";
    private byte[] buf;
    private boolean frameFinished;
    private int len;
    private int off;
    private int pos;
    private long streamPtr;
    private long totalDecompressed;
    private long totalRaw;

    private native long createDStream();

    private native int decompressStream(long stream, byte[] dst, int dst_off, int dst_size, byte[] src, int src_off, int src_size);

    private native int destroyDStream(long stream);

    private static native void initIDs();

    static {
        Zstd.init();
        initIDs();
    }

    public ZstdStreamInflater() {
        Zstd.check();
        this.buf = new byte[0];
        this.len = 0;
        this.off = 0;
        this.pos = 0;
        this.frameFinished = false;
        this.totalDecompressed = 0L;
        this.totalRaw = 0L;
        this.streamPtr = createDStream();
    }

    public void loadDict(byte[] dict) {
        synchronized (this) {
            ensureOpen();
            ZstdDecompressDict.loadDict(this.streamPtr, dict);
        }
    }

    public void setDict(ZstdDecompressDict dict) {
        synchronized (this) {
            ensureOpen();
            ZstdDecompressDict.setDict(this.streamPtr, dict);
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

    public boolean allInputDecompressed() {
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

    public boolean frameFinished() {
        boolean z;
        synchronized (this) {
            z = this.frameFinished;
        }
        return z;
    }

    public long getTotalRaw() {
        return this.totalRaw;
    }

    public long getTotalDecompressed() {
        return this.totalDecompressed;
    }

    public int decompress(byte[] b) throws IllegalStateException, IllegalArgumentException, ZstdException {
        return decompress(b, 0, b.length);
    }

    public int decompress(byte[] b, int off, int len) throws IllegalStateException, IllegalArgumentException, ZstdException {
        int iDecompressStream;
        if (b == null || off < 0 || len < 0 || off > b.length - len) {
            throw new IllegalArgumentException();
        }
        synchronized (this) {
            ensureOpen();
            iDecompressStream = decompressStream(this.streamPtr, b, off, len, this.buf, this.off, this.len);
            long j = iDecompressStream;
            Zstd.throwExceptionIfError(j);
            this.totalDecompressed += j;
        }
        return iDecompressStream;
    }

    public void close() {
        synchronized (this) {
            try {
                long j = this.streamPtr;
                if (j != 0) {
                    destroyDStream(j);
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
            this.frameFinished = false;
            this.totalDecompressed = 0L;
            this.totalRaw = 0L;
        }
    }

    private void ensureOpen() {
        if (this.streamPtr == 0) {
            throw new IllegalStateException("ZstdStreamInflater has been closed");
        }
    }

    private void resetStream(long stream) {
        Zstd.resetDContext(stream, 1);
    }
}
