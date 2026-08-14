package p007cj.mobile.p013jt.common.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import p007cj.mobile.p013jt.common.cryptor.C2149e;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2321i0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final String f3276a;

    /* JADX INFO: renamed from: b */
    public final WeakReference f3277b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2315g0 f3278c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f3279d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C2324j0 f3280e;

    public RunnableC2321i0(C2324j0 c2324j0, String str, WeakReference weakReference, InterfaceC2315g0 interfaceC2315g0) {
        this.f3280e = c2324j0;
        this.f3276a = str;
        this.f3277b = weakReference;
        this.f3278c = interfaceC2315g0;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1503a(InputStream inputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        byte b;
        byte[] bArr;
        if (this.f3280e.f3288a.get(C2149e.m1317a(this.f3276a)) != null) {
            return;
        }
        byte[] byteArray = null;
        byteArray = null;
        byteArray = null;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Exception unused) {
            }
            try {
                bArr = new byte[4096];
            } catch (Exception e) {
                e = e;
                try {
                    e.printStackTrace();
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    if (byteArray == null) {
                    }
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                if (byteArrayOutputStream != null) {
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = byteArrayOutputStream2;
            if (byteArrayOutputStream != null) {
            }
            throw th;
        }
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 == i) {
                break;
            } else {
                byteArrayOutputStream.write(bArr, 0, i);
            }
            if (byteArray == null) {
                return;
            }
            int i2 = C2356x.f3344a;
            if (byteArray.length >= 6 && byteArray[0] == 71 && byteArray[1] == 73 && byteArray[2] == 70 && byteArray[3] == 56 && (((b = byteArray[4]) == 57 || b == 55) && byteArray[5] == 97)) {
                C2324j0 c2324j0 = this.f3280e;
                InterfaceC2315g0 interfaceC2315g0 = this.f3278c;
                c2324j0.getClass();
                C2358y.f3345a.post(new RunnableC2306d0(interfaceC2315g0, byteArray));
                return;
            }
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
            if (bitmapDecodeByteArray == null) {
                throw new IOException("Failed to decode image stream");
            }
            this.f3280e.f3288a.put(C2149e.m1317a(this.f3276a), bitmapDecodeByteArray);
            new Thread(new RunnableC2318h0(this, bitmapDecodeByteArray)).start();
            C2324j0 c2324j02 = this.f3280e;
            InterfaceC2315g0 interfaceC2315g02 = this.f3278c;
            c2324j02.getClass();
            C2358y.f3345a.post(new RunnableC2303c0(bitmapDecodeByteArray, interfaceC2315g02));
            return;
        }
        byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        if (byteArray == null) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1504b() throws Throwable {
        HttpURLConnection httpURLConnection;
        InputStream inputStream = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(this.f3276a).openConnection();
        } catch (Throwable th) {
            th = th;
            httpURLConnection = null;
        }
        try {
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(15000);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                inputStream = httpURLConnection.getInputStream();
                m1503a(inputStream);
            } else {
                C2324j0 c2324j0 = this.f3280e;
                IOException iOException = new IOException("ImageLoader HTTP error: " + responseCode);
                InterfaceC2315g0 interfaceC2315g0 = this.f3278c;
                c2324j0.getClass();
                C2324j0.m1513a(iOException, interfaceC2315g0);
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            httpURLConnection.disconnect();
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
            if (httpURLConnection == null) {
                throw th;
            }
            httpURLConnection.disconnect();
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bitmap bitmapM1502a;
        InterfaceC2315g0 interfaceC2315g0;
        if (C2310e1.m1476a(this.f3276a)) {
            return;
        }
        try {
            bitmapM1502a = m1502a();
        } catch (Exception e) {
            C2324j0 c2324j0 = this.f3280e;
            InterfaceC2315g0 interfaceC2315g02 = this.f3278c;
            c2324j0.getClass();
            C2324j0.m1513a(e, interfaceC2315g02);
        }
        if (bitmapM1502a != null && !bitmapM1502a.isRecycled() && (interfaceC2315g0 = this.f3278c) != null) {
            this.f3280e.getClass();
            C2358y.f3345a.post(new RunnableC2303c0(bitmapM1502a, interfaceC2315g0));
        } else {
            if (!this.f3279d) {
                m1504b();
            }
            this.f3279d = false;
        }
    }

    public RunnableC2321i0(C2324j0 c2324j0, String str, InterfaceC2315g0 interfaceC2315g0) {
        this.f3280e = c2324j0;
        this.f3276a = str;
        this.f3277b = new WeakReference(null);
        this.f3278c = interfaceC2315g0;
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m1502a() {
        Bitmap bitmap;
        String str = this.f3276a;
        this.f3280e.getClass();
        File file = new File(this.f3280e.m1517b(), C2149e.m1317a(str));
        if (file.exists() && file.length() > 0) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            View view = (View) this.f3277b.get();
            if (view != null) {
                int width = view.getWidth();
                int height = view.getHeight();
                int i = 2;
                if (width != 0 && height != 0) {
                    int i2 = options.outWidth;
                    int i3 = options.outHeight;
                    if (i3 > height || i2 > width) {
                        int i4 = i3 / 2;
                        int i5 = i2 / 2;
                        i = 1;
                        while (i4 / i >= height && i5 / i >= width) {
                            i *= 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                options.inSampleSize = i;
            }
            options.inJustDecodeBounds = false;
            options.inMutable = true;
            Iterator it = this.f3280e.f3288a.snapshot().values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    bitmap = null;
                    break;
                }
                bitmap = (Bitmap) it.next();
                if (bitmap.isMutable() && bitmap.getWidth() == options.outWidth && bitmap.getHeight() == options.outHeight && bitmap.getConfig() == options.inPreferredConfig) {
                    break;
                }
            }
            options.inBitmap = bitmap;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            if (bitmapDecodeFile != null) {
                this.f3280e.f3288a.put(C2149e.m1317a(this.f3276a), bitmapDecodeFile);
                return bitmapDecodeFile;
            }
        }
        return null;
    }
}
