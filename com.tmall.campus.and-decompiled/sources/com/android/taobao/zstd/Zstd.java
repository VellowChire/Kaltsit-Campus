package com.android.taobao.zstd;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class Zstd {
    public static final /* synthetic */ int $r8$clinit = 0;

    public static native long compressBound(long srcSize);

    public static native long compressByteArray(byte[] dst, int dstOffset, int dstSize, byte[] src, int srcOffset, int srcSize, int level);

    public static native long compressCtx(long context, byte[] dst, int dstOffset, int dstSize, byte[] src, int srcOffset, int srcSize);

    public static native long createCCtx();

    public static native long createDCtx();

    public static native long decompressByteArray(byte[] dst, int dstOffset, int dstSize, byte[] src, int srcOffset, int srcSize);

    public static native long decompressCtx(long context, byte[] dst, int dstOffset, int dstSize, byte[] src, int srcOffset, int srcSize);

    public static native long decompresseBound(byte[] src, long srcSize);

    public static native int destroyCCtx(long context);

    public static native int destroyDCtx(long context);

    public static native String getErrorMessage(long code);

    public static native boolean isError(long code);

    private static native int resetCContextNative(long ctx, int directive);

    private static native int resetDContextNative(long ctx, int directive);

    private static native int setChecksumNative(long ctx, boolean enable);

    private static native int setCompressionLevelNative(long ctx, int level);

    static {
        init();
    }

    public static synchronized void init() {
        ZstdLoader.load();
    }

    public static void check() {
        if (!ZstdLoader.isRemoteLoaded.get()) {
            throw new IllegalStateException("libzstd.so is not available");
        }
    }

    public static boolean setCompressLevel(long context, int level) throws IllegalStateException {
        if (context == 0) {
            throw new IllegalStateException("Invalid Compress context or stream");
        }
        return !isError(setCompressionLevelNative(context, level));
    }

    public static boolean setChecksum(long context, boolean enable) throws IllegalStateException {
        if (context == 0) {
            throw new IllegalStateException("Invalid Compress context or stream");
        }
        return !isError(setChecksumNative(context, enable));
    }

    public static boolean resetCContext(long context, int directive) throws IllegalStateException {
        if (context == 0) {
            throw new IllegalStateException("Invalid Compress context or stream");
        }
        return !isError(resetCContextNative(context, directive));
    }

    public static boolean resetDContext(long context, int directive) throws IllegalStateException {
        if (context == 0) {
            throw new IllegalStateException("Invalid Decompress context or stream");
        }
        return !isError(resetDContextNative(context, directive));
    }

    public static void throwExceptionIfError(long code) throws ZstdException {
        if (isError(code)) {
            throw new ZstdException(code);
        }
    }

    public static byte[] compress(byte[] src, int level) throws IllegalStateException, IllegalArgumentException, ZstdException {
        check();
        if (src == null || src.length == 0) {
            throw new IllegalArgumentException("compress src is null");
        }
        long jCompressBound = compressBound(src.length);
        if (jCompressBound > 2147483647L) {
            throw new ZstdException("Max compress size is greater than MAX_INT");
        }
        int i = (int) jCompressBound;
        byte[] bArr = new byte[i];
        long jCompressByteArray = compressByteArray(bArr, 0, i, src, 0, src.length, level);
        if (isError(jCompressByteArray)) {
            throw new ZstdException(jCompressByteArray);
        }
        return Arrays.copyOfRange(bArr, 0, (int) jCompressByteArray);
    }

    public static byte[] decompress(byte[] src) throws IllegalStateException, IllegalArgumentException, ZstdException {
        check();
        if (src == null || src.length == 0) {
            throw new IllegalArgumentException("decompress src is null");
        }
        long jDecompresseBound = decompresseBound(src, src.length);
        if (jDecompresseBound > 0) {
            if (jDecompresseBound > 2147483647L) {
                throw new ZstdException("Max decompress size is greater than MAX_INT");
            }
            return decompress(src, (int) jDecompresseBound);
        }
        throw new ZstdException("Failed to get decompress bound. error:" + jDecompresseBound);
    }

    public static byte[] decompress(byte[] src, int originalSize) throws IllegalStateException, IllegalArgumentException, ZstdException {
        check();
        if (src == null || src.length == 0) {
            throw new IllegalArgumentException("decompress src is null");
        }
        byte[] bArr = new byte[originalSize];
        long jDecompressByteArray = decompressByteArray(bArr, 0, originalSize, src, 0, src.length);
        if (isError(jDecompressByteArray)) {
            throw new ZstdException(jDecompressByteArray);
        }
        return jDecompressByteArray != ((long) originalSize) ? Arrays.copyOfRange(bArr, 0, (int) jDecompressByteArray) : bArr;
    }
}
