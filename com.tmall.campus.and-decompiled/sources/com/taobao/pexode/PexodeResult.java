package com.taobao.pexode;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes6.dex */
public class PexodeResult {
    public Bitmap bitmap;
    public String decoder;

    public static PexodeResult wrap(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        PexodeResult pexodeResult = new PexodeResult();
        pexodeResult.bitmap = bitmap;
        bitmap.prepareToDraw();
        return pexodeResult;
    }

    public String toString() {
        return "PexodeResult(bitmap=" + this.bitmap + ", animated=" + ((Object) null) + ")";
    }
}
