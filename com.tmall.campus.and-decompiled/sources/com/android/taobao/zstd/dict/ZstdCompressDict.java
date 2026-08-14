package com.android.taobao.zstd.dict;

import com.android.taobao.zstd.Zstd;

/* JADX INFO: loaded from: classes2.dex */
public class ZstdCompressDict {
    public long dictPtr;

    private native long createCompressDict(byte[] dict, int dict_offset, int dict_size, int level);

    private native int freeCompressDict(long dictPtr);

    private static native int loadCompressDict(long ctx, byte[] dict, int dict_offset, int dict_size);

    private static native int refCompressDict(long ctx, long dict);

    static {
        Zstd.init();
    }

    public static boolean loadDict(long context, byte[] dict) throws IllegalStateException {
        Zstd.check();
        if (context == 0) {
            throw new IllegalStateException("Invalid Compress context or stream");
        }
        return !Zstd.isError(loadCompressDict(context, dict, 0, dict.length));
    }

    public static boolean setDict(long context, ZstdCompressDict dict) throws IllegalStateException {
        Zstd.check();
        if (context == 0) {
            throw new IllegalStateException("Invalid Compress context or stream");
        }
        return !Zstd.isError(refCompressDict(context, dict.dictPtr));
    }
}
