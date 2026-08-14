package com.taobao.pexode.decoder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import com.taobao.pexode.DecodeHelper;
import com.taobao.pexode.Pexode;
import com.taobao.pexode.PexodeOptions;
import com.taobao.pexode.PexodeResult;
import com.taobao.pexode.common.DegradeEventListener;
import com.taobao.pexode.common.NdkCore;
import com.taobao.pexode.entity.RewindableStream;
import com.taobao.pexode.exception.PexodeException;
import com.taobao.pexode.mimetype.DefaultMimeTypes;
import com.taobao.pexode.mimetype.MimeType;
import com.taobao.tcommon.log.FLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public class SystemDecoder implements Decoder {
    public static final boolean sIsAvifSupported;
    public static final boolean sIsHeifSupported;
    public static final boolean sIsWebPASupported;
    public static final boolean sIsWebPSupported;
    public Context mContext;

    @Override // com.taobao.pexode.decoder.Decoder
    public boolean canDecodeIncrementally(MimeType mimeType) {
        return false;
    }

    static {
        int i = Build.VERSION.SDK_INT;
        sIsWebPSupported = true;
        sIsWebPASupported = true;
        sIsHeifSupported = i == 28;
        sIsAvifSupported = i >= 31;
    }

    @Override // com.taobao.pexode.decoder.Decoder
    public boolean isSupported(MimeType mimeType) {
        return mimeType != null && ((sIsWebPSupported && mimeType.isSame(DefaultMimeTypes.WEBP)) || mimeType.isSame(DefaultMimeTypes.JPEG) || mimeType.isSame(DefaultMimeTypes.PNG) || mimeType.isSame(DefaultMimeTypes.PNG_A) || ((sIsWebPASupported && mimeType.isSame(DefaultMimeTypes.WEBP_A)) || mimeType.isSame(DefaultMimeTypes.BMP) || ((Pexode.useAndroidPDecode && sIsHeifSupported && mimeType.isSame(DefaultMimeTypes.HEIF)) || (Pexode.useAndroidSDecode && sIsAvifSupported && mimeType.isSame(DefaultMimeTypes.AVIF)))));
    }

    @Override // com.taobao.pexode.decoder.Decoder
    public boolean acceptInputType(int i, MimeType mimeType, boolean z) {
        if (Pexode.useWebpConvert && Build.VERSION.SDK_INT == 28 && (DefaultMimeTypes.WEBP_A.isSame(mimeType) || DefaultMimeTypes.WEBP.isSame(mimeType))) {
            return i == 1;
        }
        if (i == 3) {
            if (z) {
                return false;
            }
            if (DefaultMimeTypes.WEBP.isSame(mimeType) && !sIsWebPASupported) {
                return false;
            }
        }
        return true;
    }

    @Override // com.taobao.pexode.decoder.Decoder
    public MimeType detectMimeType(byte[] bArr) {
        if (sIsWebPSupported) {
            MimeType mimeType = DefaultMimeTypes.WEBP;
            if (mimeType.isMyHeader(bArr)) {
                return mimeType;
            }
        }
        MimeType mimeType2 = DefaultMimeTypes.JPEG;
        if (mimeType2.isMyHeader(bArr)) {
            return mimeType2;
        }
        MimeType mimeType3 = DefaultMimeTypes.PNG;
        if (mimeType3.isMyHeader(bArr)) {
            return mimeType3;
        }
        MimeType mimeType4 = DefaultMimeTypes.PNG_A;
        if (mimeType4.isMyHeader(bArr)) {
            return mimeType4;
        }
        if (sIsWebPASupported) {
            MimeType mimeType5 = DefaultMimeTypes.WEBP_A;
            if (mimeType5.isMyHeader(bArr)) {
                return mimeType5;
            }
        }
        MimeType mimeType6 = DefaultMimeTypes.BMP;
        if (mimeType6.isMyHeader(bArr)) {
            return mimeType6;
        }
        if (Pexode.useAndroidPDecode && sIsHeifSupported) {
            MimeType mimeType7 = DefaultMimeTypes.HEIF;
            if (mimeType7.isMyHeader(bArr)) {
                return mimeType7;
            }
        }
        if (!Pexode.useAndroidSDecode || !sIsAvifSupported) {
            return null;
        }
        MimeType mimeType8 = DefaultMimeTypes.AVIF;
        if (mimeType8.isMyHeader(bArr)) {
            return mimeType8;
        }
        return null;
    }

    public static void checkInputSafety(RewindableStream rewindableStream, PexodeOptions pexodeOptions) throws PexodeException {
        rewindableStream.getInputType();
        if (rewindableStream.getInputType() == 3) {
            if (pexodeOptions.enableAshmem) {
                FLog.m78601w("Pexode", "cannot use ashmem when system decoding with input stream(justBounds=%b), disabled already!", Boolean.valueOf(pexodeOptions.justDecodeBounds));
                pexodeOptions.enableAshmem = false;
            }
            if (!DefaultMimeTypes.WEBP.isSame(pexodeOptions.outMimeType) || sIsWebPASupported) {
                return;
            }
            FLog.m78599e("Pexode", "maybe error black image when system decoding webp with input stream(justBounds=%b)!", Boolean.valueOf(pexodeOptions.justDecodeBounds));
        }
    }

    public static void setupAshmemOptions(BitmapFactory.Options options, boolean z) {
        options.inMutable = true;
        if (options.inJustDecodeBounds) {
            return;
        }
        options.inPurgeable = z;
        options.inInputShareable = z;
    }

    public static BitmapFactory.Options newSystemOptions(PexodeOptions pexodeOptions) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = pexodeOptions.justDecodeBounds;
        if (!DecodeHelper.instance().forcedDegrade2NoInBitmap) {
            options.inBitmap = pexodeOptions.inBitmap;
        }
        if (pexodeOptions.isSizeAvailable()) {
            options.outWidth = pexodeOptions.outWidth;
            options.outHeight = pexodeOptions.outHeight;
        }
        MimeType mimeType = pexodeOptions.outMimeType;
        if (mimeType != null) {
            options.outMimeType = mimeType.toString();
        }
        options.inSampleSize = pexodeOptions.sampleSize;
        options.inDither = true;
        options.inPreferredConfig = PexodeOptions.CONFIG;
        setupAshmemOptions(options, !DecodeHelper.instance().forcedDegrade2NoAshmem && pexodeOptions.enableAshmem);
        DecodeHelper.setUponSysOptions(pexodeOptions, options);
        return options;
    }

    public static void updateFromSysOptions(PexodeOptions pexodeOptions, BitmapFactory.Options options) {
        pexodeOptions.outWidth = options.outWidth;
        pexodeOptions.outHeight = options.outHeight;
        DecodeHelper.setUponSysOptions(pexodeOptions, null);
    }

    public static String getRandomString(int i) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(random.nextInt(52)));
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130 A[Catch: Exception -> 0x0111, TryCatch #4 {Exception -> 0x0111, blocks: (B:56:0x00fc, B:59:0x0104, B:61:0x0108, B:63:0x010c, B:67:0x0114, B:72:0x0141, B:69:0x011e, B:70:0x0125, B:71:0x0130), top: B:104:0x00fc }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0158 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0173  */
    @Override // com.taobao.pexode.decoder.Decoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PexodeResult decode(RewindableStream rewindableStream, PexodeOptions pexodeOptions, DegradeEventListener degradeEventListener) throws PexodeException, IOException {
        Bitmap bitmapDecodeStream;
        boolean z;
        boolean z2;
        int inputType;
        Bitmap bitmapDecodeByteArray;
        PexodeResult pexodeResultWrap;
        checkInputSafety(rewindableStream, pexodeOptions);
        BitmapFactory.Options optionsNewSystemOptions = newSystemOptions(pexodeOptions);
        boolean z3 = optionsNewSystemOptions.inPurgeable && optionsNewSystemOptions.inInputShareable;
        boolean z4 = optionsNewSystemOptions.inBitmap != null;
        if (Pexode.useWebpConvert && Build.VERSION.SDK_INT == 28 && (DefaultMimeTypes.WEBP_A.isSame(pexodeOptions.outMimeType) || DefaultMimeTypes.WEBP.isSame(pexodeOptions.outMimeType))) {
            if (rewindableStream.getInputType() == 1 && this.mContext != null) {
                optionsNewSystemOptions.outMimeType = null;
                optionsNewSystemOptions.inBitmap = null;
                try {
                    String str = this.mContext.getCacheDir().toString() + "/Phenix/";
                    File file = new File(str);
                    if (!file.exists() && !file.mkdirs()) {
                        FLog.m78599e("Pexode", "mkdir Failed", new Object[0]);
                        z2 = false;
                        z = false;
                        bitmapDecodeStream = null;
                    } else {
                        String str2 = str + String.valueOf(System.currentTimeMillis()) + getRandomString(2);
                        if (!WebPConvert.sIsSoInstalled || WebPConvert.nativeProcess(rewindableStream.getBuffer(), str2) == -1) {
                            FLog.m78599e("Pexode", "WebP Convert Failed", new Object[0]);
                            z2 = false;
                            bitmapDecodeStream = null;
                        } else {
                            File file2 = new File(str2);
                            FileInputStream fileInputStream = new FileInputStream(file2);
                            bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream, pexodeOptions.outPadding, optionsNewSystemOptions);
                            try {
                                fileInputStream.close();
                                if (!file2.delete()) {
                                    FLog.m78599e("Pexode", "Delete File Failed", new Object[0]);
                                }
                                z2 = true;
                            } catch (Throwable unused) {
                                z4 = false;
                                FLog.m78599e("Pexode", "WebP Convert Exception", new Object[0]);
                                z = z4;
                                z2 = false;
                            }
                        }
                        z = false;
                    }
                } catch (Throwable unused2) {
                    z4 = false;
                    bitmapDecodeStream = null;
                    FLog.m78599e("Pexode", "WebP Convert Exception", new Object[0]);
                    z = z4;
                    z2 = false;
                    if (!z2) {
                    }
                    if (bitmapDecodeStream != null) {
                    }
                    pexodeResultWrap = PexodeResult.wrap(bitmapDecodeStream);
                    if (!DecodeHelper.resultEnd(pexodeResultWrap, pexodeOptions)) {
                    }
                    return pexodeResultWrap;
                }
                if (!z2 || (bitmapDecodeStream == null && !optionsNewSystemOptions.inJustDecodeBounds)) {
                    try {
                        inputType = rewindableStream.getInputType();
                        if (inputType != 1) {
                            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(rewindableStream.getBuffer(), rewindableStream.getBufferOffset(), rewindableStream.getBufferLength(), optionsNewSystemOptions);
                        } else if (inputType == 2) {
                            bitmapDecodeByteArray = BitmapFactory.decodeFileDescriptor(rewindableStream.getFD(), pexodeOptions.outPadding, optionsNewSystemOptions);
                        } else if (pexodeOptions.resourceValue != null) {
                            Context context = this.mContext;
                            bitmapDecodeByteArray = BitmapFactory.decodeResourceStream(context != null ? context.getResources() : null, pexodeOptions.resourceValue, rewindableStream, pexodeOptions.outPadding, optionsNewSystemOptions);
                        } else {
                            bitmapDecodeByteArray = BitmapFactory.decodeStream(rewindableStream, pexodeOptions.outPadding, optionsNewSystemOptions);
                        }
                        bitmapDecodeStream = bitmapDecodeByteArray;
                        updateFromSysOptions(pexodeOptions, optionsNewSystemOptions);
                    } catch (Exception e) {
                        FLog.m78599e("Pexode", "SystemDecoder type=%d, error=%s", Integer.valueOf(rewindableStream.getInputType()), e);
                    }
                }
                if (bitmapDecodeStream != null && z3) {
                    try {
                        NdkCore.nativePinBitmap(bitmapDecodeStream);
                    } catch (Throwable th) {
                        FLog.m78599e("Pexode", "NdkCore nativePinBitmap error=%s", th);
                        bitmapDecodeStream = null;
                    }
                }
                pexodeResultWrap = PexodeResult.wrap(bitmapDecodeStream);
                if (!DecodeHelper.resultEnd(pexodeResultWrap, pexodeOptions)) {
                    if (z3 && pexodeOptions.allowDegrade2NoAshmem) {
                        rewindableStream.rewind();
                        pexodeOptions.enableAshmem = false;
                        pexodeResultWrap = decode(rewindableStream, pexodeOptions, degradeEventListener);
                        if (!DecodeHelper.cancelledInOptions(pexodeOptions)) {
                            degradeEventListener.onDegraded2NoAshmem(DecodeHelper.resultOK(pexodeResultWrap, pexodeOptions));
                        }
                    } else if (z && pexodeOptions.allowDegrade2NoInBitmap) {
                        rewindableStream.rewind();
                        pexodeOptions.inBitmap = null;
                        pexodeResultWrap = decode(rewindableStream, pexodeOptions, degradeEventListener);
                        if (!DecodeHelper.cancelledInOptions(pexodeOptions)) {
                            degradeEventListener.onDegraded2NoInBitmap(DecodeHelper.resultOK(pexodeResultWrap, pexodeOptions));
                        }
                    }
                }
                return pexodeResultWrap;
            }
        }
        z = z4;
        bitmapDecodeStream = null;
        z2 = false;
        if (!z2) {
            inputType = rewindableStream.getInputType();
            if (inputType != 1) {
            }
            bitmapDecodeStream = bitmapDecodeByteArray;
            updateFromSysOptions(pexodeOptions, optionsNewSystemOptions);
        }
        if (bitmapDecodeStream != null) {
            NdkCore.nativePinBitmap(bitmapDecodeStream);
        }
        pexodeResultWrap = PexodeResult.wrap(bitmapDecodeStream);
        if (!DecodeHelper.resultEnd(pexodeResultWrap, pexodeOptions)) {
        }
        return pexodeResultWrap;
    }

    public String toString() {
        return "SystemDecoder@" + Integer.toHexString(hashCode());
    }
}
