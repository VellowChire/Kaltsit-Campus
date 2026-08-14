package com.ubix.ssp.p1504ad.p1509e;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.l */
/* JADX INFO: loaded from: classes7.dex */
public class C23180l {

    /* JADX INFO: renamed from: a */
    protected static LruCache<String, Bitmap> f72186a;

    /* JADX INFO: renamed from: a */
    public static Bitmap m79243a(Context context, String str) {
        return m79244a(context, str, 0, false);
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m79244a(Context context, String str, int i, boolean z) {
        Bitmap bitmapDecodeByteArray;
        m79246a();
        Bitmap bitmap = f72186a.get(str);
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        byte[] bArrM79248b = m79248b(context, str);
        if (bArrM79248b == null || bArrM79248b.length <= 0) {
            bitmapDecodeByteArray = null;
        } else {
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrM79248b, 0, bArrM79248b.length);
            if (i != 0) {
                try {
                    Matrix matrix = new Matrix();
                    matrix.setRotate(i);
                    bitmapDecodeByteArray = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        if (bitmapDecodeByteArray != null && !z) {
            f72186a.put(str, bitmapDecodeByteArray);
        }
        return bitmapDecodeByteArray;
    }

    /* JADX INFO: renamed from: a */
    public static Drawable m79245a(String str) {
        return new BitmapDrawable(m79243a(C23312c.m80008e(), str));
    }

    /* JADX INFO: renamed from: a */
    private static void m79246a() {
        if (f72186a == null) {
            f72186a = AbstractC23206e.m79414b().mo79396a();
        }
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m79247a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                try {
                    try {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                        inputStream.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                byteArrayOutputStream.close();
                inputStream.close();
            }
        }
        byteArrayOutputStream.close();
        inputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m79248b(Context context, String str) {
        try {
            return m79247a(context.getAssets().open(str));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
