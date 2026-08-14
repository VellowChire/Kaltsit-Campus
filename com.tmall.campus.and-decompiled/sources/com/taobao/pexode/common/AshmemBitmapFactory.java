package com.taobao.pexode.common;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.taobao.pexode.DecodeHelper;
import com.taobao.pexode.decoder.SystemDecoder;
import com.taobao.tcommon.log.FLog;

/* JADX INFO: loaded from: classes6.dex */
public class AshmemBitmapFactory {

    public static class Singleton {
        public static final AshmemBitmapFactory INSTANCE = new AshmemBitmapFactory();
    }

    public static AshmemBitmapFactory instance() {
        return Singleton.INSTANCE;
    }

    public Bitmap newBitmap(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapDecodeByteArray;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = config;
        SystemDecoder.setupAshmemOptions(options, true);
        DecodeHelper decodeHelperInstance = DecodeHelper.instance();
        int i3 = EmptyJpegGenerator.FIXED_JPG_LENGTH;
        byte[] bArrGenerateBytes = EmptyJpegGenerator.generateBytes(i, i2, decodeHelperInstance.offerBytes(i3));
        if (bArrGenerateBytes != null) {
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrGenerateBytes, 0, i3, options);
            DecodeHelper.instance().releaseBytes(bArrGenerateBytes);
        } else {
            bitmapDecodeByteArray = null;
        }
        if (bitmapDecodeByteArray != null) {
            bitmapDecodeByteArray.setHasAlpha(true);
        }
        return bitmapDecodeByteArray;
    }

    public Bitmap newBitmapWithPin(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapNewBitmap = newBitmap(i, i2, config);
        if (bitmapNewBitmap == null) {
            return bitmapNewBitmap;
        }
        try {
            NdkCore.nativePinBitmap(bitmapNewBitmap);
            bitmapNewBitmap.eraseColor(0);
            return bitmapNewBitmap;
        } catch (Throwable th) {
            FLog.m78599e("Pexode", "AshmemBitmapFactory native pin bitmap error=%s", th);
            return null;
        }
    }
}
