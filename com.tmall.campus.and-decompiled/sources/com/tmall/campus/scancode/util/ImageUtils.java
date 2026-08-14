package com.tmall.campus.scancode.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class ImageUtils {
    public static Bitmap uri2Bitmap(Context context, Uri uri) {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
            inputStreamOpenInputStream.close();
            return bitmapDecodeStream;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
