package com.meizu.cloud.pushsdk.p1186c.p1194h;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.NetworkOnMainThreadException;
import android.widget.ImageView;
import com.meizu.cloud.pushsdk.p1186c.p1187a.C16584b;
import com.meizu.cloud.pushsdk.p1186c.p1187a.C16585c;
import com.meizu.cloud.pushsdk.p1186c.p1188b.C16588a;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16599k;
import com.meizu.cloud.pushsdk.p1186c.p1193g.C16614g;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.h.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16624b {
    /* JADX INFO: renamed from: a */
    public static int m72773a(int i, int i2, int i3, int i4) {
        double dMin = Math.min(((double) i) / ((double) i3), ((double) i2) / ((double) i4));
        float f = 1.0f;
        while (true) {
            float f2 = 2.0f * f;
            if (f2 > dMin) {
                return (int) f;
            }
            f = f2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m72774a(int i, int i2, int i3, int i4, ImageView.ScaleType scaleType) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (scaleType == ImageView.ScaleType.FIT_XY) {
            return i == 0 ? i3 : i;
        }
        if (i == 0) {
            return (int) (((double) i3) * (((double) i2) / ((double) i4)));
        }
        if (i2 == 0) {
            return i;
        }
        double d = ((double) i4) / ((double) i3);
        if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            double d2 = i2;
            return ((double) i) * d < d2 ? (int) (d2 / d) : i;
        }
        double d3 = i2;
        return ((double) i) * d > d3 ? (int) (d3 / d) : i;
    }

    /* JADX INFO: renamed from: a */
    public static C16585c<Bitmap> m72775a(C16599k c16599k, int i, int i2, Bitmap.Config config, ImageView.ScaleType scaleType) {
        Bitmap bitmapCreateScaledBitmap;
        byte[] bArrMo72734i = new byte[0];
        try {
            bArrMo72734i = C16614g.m72750a(c16599k.m72667b().mo72582a()).mo72734i();
        } catch (IOException e) {
            e.printStackTrace();
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (i == 0 && i2 == 0) {
            options.inPreferredConfig = config;
            bitmapCreateScaledBitmap = BitmapFactory.decodeByteArray(bArrMo72734i, 0, bArrMo72734i.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArrMo72734i, 0, bArrMo72734i.length, options);
            int i3 = options.outWidth;
            int i4 = options.outHeight;
            int iM72774a = m72774a(i, i2, i3, i4, scaleType);
            int iM72774a2 = m72774a(i2, i, i4, i3, scaleType);
            options.inJustDecodeBounds = false;
            options.inSampleSize = m72773a(i3, i4, iM72774a, iM72774a2);
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrMo72734i, 0, bArrMo72734i.length, options);
            if (m72781a(bitmapDecodeByteArray, iM72774a, iM72774a2)) {
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, iM72774a, iM72774a2, true);
                bitmapDecodeByteArray.recycle();
            } else {
                bitmapCreateScaledBitmap = bitmapDecodeByteArray;
            }
        }
        return bitmapCreateScaledBitmap == null ? C16585c.m72541a(m72782b(new C16588a(c16599k))) : C16585c.m72542a(bitmapCreateScaledBitmap);
    }

    /* JADX INFO: renamed from: a */
    public static C16588a m72776a(C16588a c16588a) {
        c16588a.m72549a("connectionError");
        c16588a.m72548a(0);
        c16588a.m72551b(c16588a.getMessage());
        return c16588a;
    }

    /* JADX INFO: renamed from: a */
    public static C16588a m72777a(C16588a c16588a, C16584b c16584b, int i) {
        C16588a c16588aM72462a = c16584b.m72462a(c16588a);
        c16588aM72462a.m72548a(i);
        c16588aM72462a.m72549a("responseFromServerError");
        return c16588aM72462a;
    }

    /* JADX INFO: renamed from: a */
    public static C16588a m72778a(Exception exc) {
        C16588a c16588a = new C16588a(exc);
        c16588a.m72549a(exc instanceof NetworkOnMainThreadException ? "networkOnMainThreadError" : "connectionError");
        c16588a.m72548a(0);
        return c16588a;
    }

    /* JADX INFO: renamed from: a */
    public static String m72779a(String str) {
        String contentTypeFor = URLConnection.getFileNameMap().getContentTypeFor(str);
        return contentTypeFor == null ? "application/octet-stream" : contentTypeFor;
    }

    /* JADX INFO: renamed from: a */
    public static void m72780a(C16599k c16599k, String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        byte[] bArr = new byte[2048];
        InputStream inputStream = null;
        try {
            InputStream inputStreamM72682b = c16599k.m72667b().m72682b();
            try {
                File file = new File(str);
                if (!file.exists()) {
                    file.mkdirs();
                }
                fileOutputStream = new FileOutputStream(new File(file, str2));
                while (true) {
                    try {
                        int i = inputStreamM72682b.read(bArr);
                        if (i == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i);
                        }
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStreamM72682b;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                        if (fileOutputStream == null) {
                            throw th;
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            throw th;
                        }
                    }
                }
                fileOutputStream.flush();
                try {
                    inputStreamM72682b.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m72781a(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return false;
        }
        return bitmap.getWidth() > i || bitmap.getHeight() > i2;
    }

    /* JADX INFO: renamed from: b */
    public static C16588a m72782b(C16588a c16588a) {
        c16588a.m72548a(0);
        c16588a.m72549a("parseError");
        c16588a.m72551b(c16588a.getMessage());
        return c16588a;
    }
}
