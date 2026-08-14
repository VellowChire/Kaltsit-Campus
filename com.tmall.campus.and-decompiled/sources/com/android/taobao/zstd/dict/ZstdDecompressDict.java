package com.android.taobao.zstd.dict;

import com.android.taobao.zstd.Zstd;

/* JADX INFO: loaded from: classes2.dex */
public class ZstdDecompressDict {
    public long dictPtr;

    private native long createDecompressDict(byte[] dict, int dict_offset, int dict_size);

    private native int freeDecompressDict(long dictPtr);

    private static native int loadDecompressDict(long ctx, byte[] dict, int dict_offset, int dict_size);

    private static native int refDecompressDict(long ctx, long dict);

    static {
        Zstd.init();
    }

    public ZstdDecompressDict(byte[] dict, int offset, int length) {
        Zstd.check();
        if (dict.length - offset < 0) {
            throw new IllegalArgumentException("Dictionary buffer is to short");
        }
        long jCreateDecompressDict = createDecompressDict(dict, offset, length);
        this.dictPtr = jCreateDecompressDict;
        if (jCreateDecompressDict == 0) {
            throw new IllegalStateException("ZSTD_createCDict failed");
        }
    }

    public void close() {
        long j = this.dictPtr;
        if (j != 0) {
            freeDecompressDict(j);
            this.dictPtr = 0L;
        }
    }

    public static boolean loadDict(long context, byte[] dict) throws IllegalStateException {
        Zstd.check();
        if (context == 0) {
            throw new IllegalStateException("Invalid Compress context or stream");
        }
        return !Zstd.isError(loadDecompressDict(context, dict, 0, dict.length));
    }

    public static boolean setDict(long context, ZstdDecompressDict dict) throws IllegalStateException {
        Zstd.check();
        if (context == 0) {
            throw new IllegalStateException("Invalid Compress context or stream");
        }
        return !Zstd.isError(refDecompressDict(context, dict.dictPtr));
    }
}
