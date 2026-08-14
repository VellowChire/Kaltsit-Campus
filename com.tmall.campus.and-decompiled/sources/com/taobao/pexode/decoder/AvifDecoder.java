package com.taobao.pexode.decoder;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.taobao.android.remoteso.RemoteSo;
import com.taobao.android.remoteso.api.loader.LoadCallback;
import com.taobao.android.remoteso.api.loader.LoadResult;
import com.taobao.pexode.DecodeHelper;
import com.taobao.pexode.PexodeOptions;
import com.taobao.pexode.PexodeResult;
import com.taobao.pexode.common.DegradeEventListener;
import com.taobao.pexode.common.NdkCore;
import com.taobao.pexode.entity.RewindableStream;
import com.taobao.pexode.exception.NotSupportedException;
import com.taobao.pexode.exception.PexodeException;
import com.taobao.pexode.mimetype.DefaultMimeTypes;
import com.taobao.pexode.mimetype.MimeType;
import com.taobao.tcommon.log.FLog;
import java.io.FileDescriptor;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class AvifDecoder extends FilledBitmapDecoder {
    private static final int MAX_RETRY_TIME = 2;
    private static RemoteSoLoadListener mRemoteSoLoadListener;
    private static boolean sDelayReport;
    private static boolean sIsSoInstalled;
    private static int sRetryTime;

    public interface RemoteSoLoadListener {
    }

    public static /* synthetic */ RemoteSoLoadListener access$200() {
        return null;
    }

    private static native boolean nativeDecodeBytesWithOutAddress(byte[] bArr, int i, int i2, PexodeOptions pexodeOptions, long j);

    private static native boolean nativeDecodeBytesWithOutBuffer(byte[] bArr, int i, int i2, PexodeOptions pexodeOptions, byte[] bArr2);

    private static native boolean nativeDecodeFdWithOutAddress(FileDescriptor fileDescriptor, PexodeOptions pexodeOptions, long j);

    private static native boolean nativeDecodeFdWithOutBuffer(FileDescriptor fileDescriptor, PexodeOptions pexodeOptions, byte[] bArr);

    @Override // com.taobao.pexode.decoder.Decoder
    public boolean acceptInputType(int i, MimeType mimeType, boolean z) {
        return i != 3;
    }

    @Override // com.taobao.pexode.decoder.Decoder
    public boolean canDecodeIncrementally(MimeType mimeType) {
        return false;
    }

    public static /* synthetic */ int access$108() {
        int i = sRetryTime;
        sRetryTime = i + 1;
        return i;
    }

    static {
        DefaultMimeTypes.ALL_EXTENSION_TYPES.add(AvifMimeType.AVIF);
    }

    public AvifDecoder() {
        String libraryName = getLibraryName();
        try {
            loadRemoteSo(libraryName);
        } catch (Throwable th) {
            sIsSoInstalled = false;
            FLog.m78599e("Pexode", "system load lib%s.so error=%s", libraryName, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void loadRemoteSo(final String str) {
        RemoteSo.loader().loadAsync(str, new LoadCallback() { // from class: com.taobao.pexode.decoder.AvifDecoder.1
            @Override // com.taobao.android.remoteso.api.loader.LoadCallback
            public void onLoadFinished(@NonNull LoadResult loadResult) {
                boolean unused = AvifDecoder.sIsSoInstalled = loadResult != null && loadResult.isLoadSuccess();
                FLog.m78599e("Pexode", "load remote lib%s.so status=%b index=%d", str, Boolean.valueOf(AvifDecoder.sIsSoInstalled), Integer.valueOf(AvifDecoder.sRetryTime));
                AvifDecoder.access$200();
                boolean unused2 = AvifDecoder.sDelayReport = true;
                RemoteSoFetchHelper.getInstance().setRemoteSoLoadSuccess(AvifDecoder.sIsSoInstalled);
                if (AvifDecoder.sIsSoInstalled || AvifDecoder.sRetryTime >= 2) {
                    return;
                }
                AvifDecoder.access$108();
                AvifDecoder.loadRemoteSo(str);
            }
        });
    }

    private static String getLibraryName() {
        return "pexavif";
    }

    public void prepare(Context context) {
        if (sIsSoInstalled) {
            return;
        }
        FLog.m78600i("Pexode", "retry load lib%s.so result=%b", getLibraryName(), Boolean.valueOf(sIsSoInstalled));
    }

    @Override // com.taobao.pexode.decoder.Decoder
    public boolean isSupported(MimeType mimeType) {
        return sIsSoInstalled && AvifMimeType.AVIF.isSame(mimeType);
    }

    @Override // com.taobao.pexode.decoder.Decoder
    public MimeType detectMimeType(byte[] bArr) {
        if (!sIsSoInstalled) {
            return null;
        }
        MimeType mimeType = AvifMimeType.AVIF;
        if (mimeType.isMyHeader(bArr)) {
            return mimeType;
        }
        return null;
    }

    @Override // com.taobao.pexode.decoder.Decoder
    public PexodeResult decode(RewindableStream rewindableStream, PexodeOptions pexodeOptions, DegradeEventListener degradeEventListener) throws PexodeException, IOException {
        Bitmap bitmapDecodeNormal;
        if (!pexodeOptions.isSizeAvailable()) {
            if (rewindableStream.getInputType() == 1) {
                nativeDecodeBytesWithOutBuffer(rewindableStream.getBuffer(), rewindableStream.getBufferOffset(), rewindableStream.getBufferLength(), pexodeOptions, rewindableStream.getBuffer());
            } else if (rewindableStream.getInputType() == 2) {
                nativeDecodeFdWithOutBuffer(rewindableStream.getFD(), pexodeOptions, null);
            } else if (rewindableStream.getInputType() == 3) {
                throw new NotSupportedException("Not support stream type when AvifImage decoding!");
            }
        } else if (pexodeOptions.sampleSize != DecodeHelper.getLastSampleSizeInOptions(pexodeOptions)) {
            int i = pexodeOptions.outWidth;
            int i2 = i / pexodeOptions.sampleSize;
            pexodeOptions.outWidth = i2;
            pexodeOptions.outHeight = (pexodeOptions.outHeight * i2) / i;
        }
        DecodeHelper.setLastSampleSizeInOptions(pexodeOptions, pexodeOptions.sampleSize);
        if (pexodeOptions.justDecodeBounds || DecodeHelper.cancelledInOptions(pexodeOptions)) {
            return null;
        }
        if (!pexodeOptions.isSizeAvailable()) {
            FLog.m78599e("Pexode", "AvifDecoder size unavailable before bitmap decoding", new Object[0]);
            return null;
        }
        if (pexodeOptions.enableAshmem && !DecodeHelper.instance().forcedDegrade2NoAshmem) {
            bitmapDecodeNormal = decodeAshmem(rewindableStream, pexodeOptions, degradeEventListener);
        } else if (pexodeOptions.inBitmap != null && !DecodeHelper.instance().forcedDegrade2NoInBitmap) {
            bitmapDecodeNormal = decodeInBitmap(rewindableStream, pexodeOptions, degradeEventListener);
        } else {
            bitmapDecodeNormal = decodeNormal(rewindableStream, pexodeOptions);
        }
        FLog.m78599e("Pexode", "AvifDecoder returnBitmap=%s", bitmapDecodeNormal);
        return PexodeResult.wrap(bitmapDecodeNormal);
    }

    @Override // com.taobao.pexode.decoder.FilledBitmapDecoder
    public Bitmap decodeNormal(RewindableStream rewindableStream, PexodeOptions pexodeOptions) throws PexodeException {
        Bitmap bitmapNewBitmap = FilledBitmapDecoder.newBitmap(pexodeOptions, false);
        if (doNativeDecode(rewindableStream, pexodeOptions, bitmapNewBitmap, false)) {
            return bitmapNewBitmap;
        }
        return null;
    }

    @Override // com.taobao.pexode.decoder.FilledBitmapDecoder
    public Bitmap decodeAshmem(RewindableStream rewindableStream, PexodeOptions pexodeOptions, DegradeEventListener degradeEventListener) throws PexodeException, IOException {
        Bitmap bitmapNewBitmap = FilledBitmapDecoder.newBitmap(pexodeOptions, true);
        if (doNativeDecode(rewindableStream, pexodeOptions, bitmapNewBitmap, true)) {
            return bitmapNewBitmap;
        }
        if (DecodeHelper.cancelledInOptions(pexodeOptions) || !pexodeOptions.allowDegrade2NoAshmem) {
            return null;
        }
        rewindableStream.rewind();
        Bitmap bitmapDecodeNormal = decodeNormal(rewindableStream, pexodeOptions);
        if (DecodeHelper.cancelledInOptions(pexodeOptions)) {
            return bitmapDecodeNormal;
        }
        degradeEventListener.onDegraded2NoAshmem(bitmapDecodeNormal != null);
        return bitmapDecodeNormal;
    }

    private boolean doNativeDecode(RewindableStream rewindableStream, PexodeOptions pexodeOptions, Bitmap bitmap, boolean z) {
        long pixelAddressFromBitmap;
        if (FilledBitmapDecoder.invalidBitmap(bitmap, pexodeOptions, "AvifDecoder decodeIntoBitmap")) {
            return false;
        }
        if (z) {
            pixelAddressFromBitmap = FilledBitmapDecoder.getPixelAddressFromBitmap(bitmap);
        } else {
            long pixelAddressFromBitmap2 = FilledBitmapDecoder.getPixelAddressFromBitmap(bitmap);
            NdkCore.nativeUnpinBitmap(bitmap);
            pixelAddressFromBitmap = pixelAddressFromBitmap2;
        }
        if (rewindableStream.getInputType() == 1) {
            if (pixelAddressFromBitmap != 0) {
                return nativeDecodeBytesWithOutAddress(rewindableStream.getBuffer(), rewindableStream.getBufferOffset(), rewindableStream.getBufferLength(), pexodeOptions, pixelAddressFromBitmap);
            }
        } else if (rewindableStream.getInputType() == 2 && pixelAddressFromBitmap != 0) {
            return nativeDecodeFdWithOutAddress(rewindableStream.getFD(), pexodeOptions, pixelAddressFromBitmap);
        }
        return false;
    }

    @Override // com.taobao.pexode.decoder.FilledBitmapDecoder
    public Bitmap decodeInBitmap(RewindableStream rewindableStream, PexodeOptions pexodeOptions, DegradeEventListener degradeEventListener) throws PexodeException, IOException {
        if (doNativeDecode(rewindableStream, pexodeOptions, pexodeOptions.inBitmap, false)) {
            return pexodeOptions.inBitmap;
        }
        if (DecodeHelper.cancelledInOptions(pexodeOptions) || !pexodeOptions.allowDegrade2NoInBitmap) {
            return null;
        }
        rewindableStream.rewind();
        Bitmap bitmapDecodeNormal = decodeNormal(rewindableStream, pexodeOptions);
        if (DecodeHelper.cancelledInOptions(pexodeOptions)) {
            return bitmapDecodeNormal;
        }
        degradeEventListener.onDegraded2NoInBitmap(bitmapDecodeNormal != null);
        return bitmapDecodeNormal;
    }

    public String toString() {
        return "AvifDecoder@" + Integer.toHexString(hashCode());
    }

    public static void setRemoteSoLoadListener(RemoteSoLoadListener remoteSoLoadListener) {
        if (sDelayReport) {
            throw null;
        }
    }
}
