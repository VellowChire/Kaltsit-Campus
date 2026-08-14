package com.tmall.campus.members;

import android.graphics.Bitmap;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;
import java.util.Hashtable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class QRCodeUtil {
    public static Bitmap genBitmap(@NonNull String str, @NonNull BarcodeFormat barcodeFormat, @IntRange(from = 0) int i, @IntRange(from = 1) int i2, @IntRange(from = 1) int i3) throws Exception {
        MultiFormatWriter multiFormatWriter = new MultiFormatWriter();
        Hashtable hashtable = new Hashtable();
        hashtable.put(EncodeHintType.CHARACTER_SET, SymbolExpUtil.CHARSET_UTF8);
        hashtable.put(EncodeHintType.MARGIN, Integer.valueOf(i));
        BitMatrix bitMatrixEncode = multiFormatWriter.encode(str, barcodeFormat, i2, i3, hashtable);
        int width = bitMatrixEncode.getWidth();
        int height = bitMatrixEncode.getHeight();
        int[] iArr = new int[width * height];
        for (int i4 = 0; i4 < height; i4++) {
            int i5 = i4 * width;
            for (int i6 = 0; i6 < width; i6++) {
                iArr[i5 + i6] = bitMatrixEncode.get(i6, i4) ? -16777216 : -1;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    public static Bitmap genBitmap(@NonNull String str, @NonNull BarcodeFormat barcodeFormat, @IntRange(from = 1) int i, @IntRange(from = 1) int i2) throws Exception {
        return genBitmap(str, barcodeFormat, 0, i, i2);
    }
}
