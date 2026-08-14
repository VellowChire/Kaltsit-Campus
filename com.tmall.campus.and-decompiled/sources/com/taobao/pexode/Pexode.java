package com.taobao.pexode;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.taobao.pexode.common.DegradeEventListener;
import com.taobao.pexode.common.NdkCore;
import com.taobao.pexode.decoder.Decoder;
import com.taobao.pexode.decoder.SystemDecoder;
import com.taobao.pexode.entity.RewindableFileInputStream;
import com.taobao.pexode.entity.RewindableInputStream;
import com.taobao.pexode.entity.RewindableStream;
import com.taobao.pexode.exception.DegradeNotAllowedException;
import com.taobao.pexode.exception.IncrementalDecodeException;
import com.taobao.pexode.exception.NotSupportedException;
import com.taobao.pexode.exception.PexodeException;
import com.taobao.pexode.mimetype.DefaultMimeTypes;
import com.taobao.pexode.mimetype.MimeType;
import com.taobao.tcommon.log.FLog;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class Pexode {
    public static boolean useAndroidPDecode = false;
    public static boolean useAndroidSDecode = false;
    public static boolean useWebpConvert = false;
    public boolean forcedDegrade2System;
    public final List<Decoder> installedDecoders;
    public final Decoder systemDecoder;

    public interface ForcedDegradationListener {
    }

    public static boolean isInBitmapSupported() {
        return true;
    }

    public static class Singleton {
        public static final Pexode INSTANCE = new Pexode();
    }

    public Pexode() {
        SystemDecoder systemDecoder = new SystemDecoder();
        this.systemDecoder = systemDecoder;
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.installedDecoders = copyOnWriteArrayList;
        copyOnWriteArrayList.add(systemDecoder);
    }

    public static void forceDegrade2System(boolean z) {
        synchronized (Singleton.INSTANCE) {
            try {
                if (z == Singleton.INSTANCE.forcedDegrade2System) {
                    return;
                }
                FLog.m78601w("Pexode", "force degrading to system decoder, result=%b", Boolean.valueOf(z));
                Singleton.INSTANCE.installedDecoders.remove(Singleton.INSTANCE.systemDecoder);
                if (z) {
                    Singleton.INSTANCE.installedDecoders.add(0, Singleton.INSTANCE.systemDecoder);
                } else {
                    Singleton.INSTANCE.installedDecoders.add(Singleton.INSTANCE.systemDecoder);
                }
                Singleton.INSTANCE.forcedDegrade2System = z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ForcedDegradationListener getForcedDegradationListener() {
        Singleton.INSTANCE.getClass();
        return null;
    }

    public static boolean isForcedDegrade2System() {
        return Singleton.INSTANCE.forcedDegrade2System;
    }

    public static Decoder resolveDecoderWithHeader(RewindableStream rewindableStream, PexodeOptions pexodeOptions, int i) throws IOException {
        byte[] bArrOfferBytes = DecodeHelper.instance().offerBytes(i);
        pexodeOptions.tempHeaderBuffer = bArrOfferBytes;
        int i2 = 0;
        try {
            i2 = rewindableStream.read(bArrOfferBytes, 0, i);
        } catch (IOException unused) {
        }
        rewindableStream.rewind();
        if (i2 > 0) {
            int imageType = getImageType(null, pexodeOptions.tempHeaderBuffer);
            for (Decoder decoder : Singleton.INSTANCE.installedDecoders) {
                MimeType mimeTypeDetectMimeType = decoder.detectMimeType(pexodeOptions.tempHeaderBuffer);
                pexodeOptions.outMimeType = mimeTypeDetectMimeType;
                if (mimeTypeDetectMimeType != null) {
                    if (imageType != -1) {
                        pexodeOptions.forceSkipCache = true;
                    }
                    return decoder;
                }
            }
        }
        return Singleton.INSTANCE.systemDecoder;
    }

    public static Decoder resolveDecoderWithMimeType(PexodeOptions pexodeOptions) {
        MimeType mimeType;
        if (pexodeOptions != null && (mimeType = pexodeOptions.outMimeType) != null) {
            int imageType = getImageType(mimeType, null);
            for (Decoder decoder : Singleton.INSTANCE.installedDecoders) {
                if (decoder.isSupported(pexodeOptions.outMimeType)) {
                    if (imageType != -1) {
                        pexodeOptions.forceSkipCache = true;
                    }
                    return decoder;
                }
            }
        }
        return Singleton.INSTANCE.systemDecoder;
    }

    public static boolean isAshmemSupported() {
        NdkCore.isSoInstalled();
        return false;
    }

    public static void checkOptions(PexodeOptions pexodeOptions) {
        if (pexodeOptions.enableAshmem && !isAshmemSupported()) {
            FLog.m78601w("Pexode", "cannot use ashmem in the runtime, disabled ashmem already!", new Object[0]);
            pexodeOptions.enableAshmem = false;
        }
        if (pexodeOptions.inBitmap == null || isInBitmapSupported()) {
            return;
        }
        FLog.m78601w("Pexode", "cannot reuse bitmap in the runtime, disabled inBitmap already!", new Object[0]);
        pexodeOptions.inBitmap = null;
    }

    public static int preferInputType(RewindableStream rewindableStream, PexodeOptions pexodeOptions, boolean z) {
        int inputType = rewindableStream.getInputType();
        if (inputType == 1) {
            return inputType;
        }
        Decoder decoderResolveDecoderWithMimeType = resolveDecoderWithMimeType(pexodeOptions);
        return decoderResolveDecoderWithMimeType.acceptInputType(inputType, pexodeOptions.outMimeType, z) ? inputType : (inputType == 2 && decoderResolveDecoderWithMimeType.acceptInputType(3, pexodeOptions.outMimeType, z)) ? 3 : 1;
    }

    public static boolean canSystemSupport(MimeType mimeType) {
        return Singleton.INSTANCE.systemDecoder.isSupported(mimeType);
    }

    public static PexodeResult decode(@NonNull InputStream inputStream, @NonNull PexodeOptions pexodeOptions) throws PexodeException, IOException {
        RewindableStream rewindableInputStream;
        RewindableStream rewindableStream;
        if (inputStream instanceof RewindableStream) {
            rewindableStream = (RewindableStream) inputStream;
        } else {
            if (inputStream instanceof FileInputStream) {
                rewindableInputStream = new RewindableFileInputStream((FileInputStream) inputStream, 1048576);
            } else {
                rewindableInputStream = new RewindableInputStream(inputStream, 1048576);
            }
            rewindableStream = rewindableInputStream;
        }
        return doDecode(rewindableStream, pexodeOptions, DecodeHelper.instance());
    }

    public static PexodeResult doDecode(RewindableStream rewindableStream, PexodeOptions pexodeOptions, DegradeEventListener degradeEventListener) throws PexodeException, IOException {
        Decoder decoderResolveDecoderWithMimeType;
        Bitmap bitmap;
        checkOptions(pexodeOptions);
        if (pexodeOptions.outMimeType == null) {
            decoderResolveDecoderWithMimeType = resolveDecoderWithHeader(rewindableStream, pexodeOptions, rewindableStream.getBufferLength());
        } else {
            decoderResolveDecoderWithMimeType = resolveDecoderWithMimeType(pexodeOptions);
        }
        MimeType mimeType = pexodeOptions.outMimeType;
        pexodeOptions.outAlpha = mimeType != null && mimeType.hasAlpha();
        boolean z = pexodeOptions.enableAshmem;
        Bitmap bitmap2 = pexodeOptions.inBitmap;
        if (pexodeOptions.incrementalDecode && !decoderResolveDecoderWithMimeType.canDecodeIncrementally(mimeType)) {
            throw new IncrementalDecodeException("incremental decoding not supported for type[" + mimeType + "] in " + decoderResolveDecoderWithMimeType);
        }
        PexodeResult pexodeResultDecode = decoderResolveDecoderWithMimeType.decode(rewindableStream, pexodeOptions, degradeEventListener);
        if (pexodeResultDecode != null && (bitmap = pexodeResultDecode.bitmap) != null) {
            bitmap.getConfig();
        }
        Object[] objArr = new Object[8];
        objArr[0] = decoderResolveDecoderWithMimeType;
        objArr[1] = Integer.valueOf(rewindableStream.getInputType());
        objArr[2] = Boolean.valueOf(pexodeOptions.justDecodeBounds);
        objArr[3] = Boolean.valueOf(pexodeOptions.isSizeAvailable());
        objArr[4] = Boolean.valueOf(pexodeOptions.enableAshmem);
        objArr[5] = Boolean.valueOf(pexodeOptions.inBitmap != null);
        objArr[6] = Boolean.valueOf(pexodeOptions.incrementalDecode);
        objArr[7] = pexodeResultDecode;
        FLog.m78597d("Pexode", "decoder=%s, type=%d, justBounds=%b, sizeAvailable=%b, ashmem=%b, inBitmap=%b, increment=%b, result=%s", objArr);
        if (DecodeHelper.resultEnd(pexodeResultDecode, pexodeOptions) || decoderResolveDecoderWithMimeType == Singleton.INSTANCE.systemDecoder) {
            if (pexodeResultDecode != null) {
                pexodeResultDecode.decoder = decoderResolveDecoderWithMimeType.toString();
            }
            return pexodeResultDecode;
        }
        Decoder decoder = Singleton.INSTANCE.systemDecoder;
        if (mimeType != null && decoder.isSupported(mimeType) && (!pexodeOptions.incrementalDecode || decoder.canDecodeIncrementally(mimeType))) {
            if (pexodeOptions.allowDegrade2System) {
                rewindableStream.rewind();
                pexodeOptions.enableAshmem = z;
                pexodeOptions.inBitmap = bitmap2;
                PexodeResult pexodeResultDecode2 = decoder.decode(rewindableStream, pexodeOptions, degradeEventListener);
                if (!pexodeOptions.cancelled) {
                    degradeEventListener.onDegraded2System(DecodeHelper.resultOK(pexodeResultDecode2, pexodeOptions));
                }
                if (pexodeResultDecode2 != null) {
                    pexodeResultDecode2.decoder = decoder.toString();
                }
                return pexodeResultDecode2;
            }
            throw new DegradeNotAllowedException("unfortunately, system supported type[" + mimeType + "] but not allow degrading to system");
        }
        if (pexodeOptions.incrementalDecode) {
            throw new IncrementalDecodeException("incremental decoding not supported for type[" + mimeType + "] when degraded to system");
        }
        throw new NotSupportedException("type[" + mimeType + "] not supported when degraded to system");
    }

    public static int getImageType(MimeType mimeType, byte[] bArr) {
        MimeType mimeType2 = DefaultMimeTypes.APNG;
        if (mimeType2.isSame(mimeType) || mimeType2.isMyHeader(bArr)) {
            return 1;
        }
        MimeType mimeType3 = DefaultMimeTypes.GIF;
        return (mimeType3.isSame(mimeType) || mimeType3.isMyHeader(bArr)) ? 0 : -1;
    }
}
