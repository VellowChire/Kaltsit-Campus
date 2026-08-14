package com.xiaomi.push.service;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.kwad.sdk.collector.AppStatusRules;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24204bn;
import com.xiaomi.push.C24531y;
import com.xiaomi.push.C24532z;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;

/* JADX INFO: renamed from: com.xiaomi.push.service.ao */
/* JADX INFO: loaded from: classes8.dex */
public class C24454ao {

    /* JADX INFO: renamed from: a */
    public static long f77914a;

    /* JADX INFO: renamed from: com.xiaomi.push.service.ao$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f77915a;

        /* JADX INFO: renamed from: a */
        public byte[] f77916a;

        public a(byte[] bArr, int i) {
            this.f77916a = bArr;
            this.f77915a = i;
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.ao$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public long f77917a;

        /* JADX INFO: renamed from: a */
        public Bitmap f77918a;

        public b(Bitmap bitmap, long j) {
            this.f77918a = bitmap;
            this.f77917a = j;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m86053a(Context context, InputStream inputStream) {
        int i;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(inputStream, null, options);
        if (options.outWidth == -1 || options.outHeight == -1) {
            AbstractC24090b.m83710a("decode dimension failed for bitmap.");
            return 1;
        }
        int iRound = Math.round((context.getResources().getDisplayMetrics().densityDpi / 160.0f) * 48.0f);
        int i2 = options.outWidth;
        if (i2 <= iRound || (i = options.outHeight) <= iRound) {
            return 1;
        }
        return Math.min(i2 / iRound, i / iRound);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX INFO: renamed from: a */
    public static Bitmap m86054a(Context context, String str) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStreamOpenInputStream2;
        Uri uri = Uri.parse(str);
        ?? r0 = 0;
        r0 = 0;
        try {
            try {
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            } catch (Throwable th) {
                th = th;
                r0 = context;
            }
            try {
                int iM86053a = m86053a(context, inputStreamOpenInputStream);
                inputStreamOpenInputStream2 = context.getContentResolver().openInputStream(uri);
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = iM86053a;
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options);
                    C24532z.m86369a(inputStreamOpenInputStream2);
                    C24532z.m86369a(inputStreamOpenInputStream);
                    return bitmapDecodeStream;
                } catch (IOException e) {
                    e = e;
                    AbstractC24090b.m83713a(e);
                    C24532z.m86369a(inputStreamOpenInputStream2);
                    C24532z.m86369a(inputStreamOpenInputStream);
                    return null;
                }
            } catch (IOException e2) {
                e = e2;
                inputStreamOpenInputStream2 = null;
            } catch (Throwable th2) {
                th = th2;
                C24532z.m86369a((Closeable) r0);
                C24532z.m86369a(inputStreamOpenInputStream);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            inputStreamOpenInputStream2 = null;
            inputStreamOpenInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpenInputStream = null;
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00a5: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:33:0x00a5 */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00df A[PHI: r1
  0x00df: PHI (r1v5 java.net.HttpURLConnection) = (r1v4 java.net.HttpURLConnection), (r1v6 java.net.HttpURLConnection) binds: [B:50:0x00dd, B:54:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a m86055a(String str, boolean z) throws Throwable {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        Closeable closeable;
        Closeable closeable2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
            }
        } catch (SocketTimeoutException unused) {
            httpURLConnection = null;
            inputStream = null;
        } catch (IOException e) {
            e = e;
            httpURLConnection = null;
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = null;
        }
        try {
            httpURLConnection.setConnectTimeout(8000);
            httpURLConnection.setReadTimeout(20000);
            httpURLConnection.setRequestProperty("User-agent", "Mozilla/5.0 (Linux; U;) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/71.0.3578.141 Mobile Safari/537.36 XiaoMi/MiuiBrowser");
            httpURLConnection.connect();
            int contentLength = httpURLConnection.getContentLength();
            if (z && contentLength > 102400) {
                AbstractC24090b.m83710a("Bitmap size is too big, max size is 102400  contentLen size is " + contentLength + " from url " + str);
                C24532z.m86369a((Closeable) null);
                httpURLConnection.disconnect();
                return null;
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode != 200) {
                AbstractC24090b.m83710a("Invalid Http Response Code " + responseCode + " received");
                C24532z.m86369a((Closeable) null);
                httpURLConnection.disconnect();
                return null;
            }
            inputStream = httpURLConnection.getInputStream();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int i = z ? 102400 : 2048000;
                byte[] bArr = new byte[1024];
                while (i > 0) {
                    int i2 = inputStream.read(bArr, 0, 1024);
                    if (i2 == -1) {
                        break;
                    }
                    i -= i2;
                    byteArrayOutputStream.write(bArr, 0, i2);
                }
                if (i <= 0) {
                    AbstractC24090b.m83710a("length 102400 exhausted.");
                    a aVar = new a(null, AppStatusRules.UploadConfig.DEFAULT_FILE_MAX_SIZE);
                    C24532z.m86369a(inputStream);
                    httpURLConnection.disconnect();
                    return aVar;
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                a aVar2 = new a(byteArray, byteArray.length);
                C24532z.m86369a(inputStream);
                httpURLConnection.disconnect();
                return aVar2;
            } catch (SocketTimeoutException unused2) {
                AbstractC24090b.m83718d("Connect timeout to " + str);
                C24532z.m86369a(inputStream);
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return null;
            } catch (IOException e2) {
                e = e2;
                AbstractC24090b.m83713a(e);
                C24532z.m86369a(inputStream);
                if (httpURLConnection != null) {
                }
                return null;
            }
        } catch (SocketTimeoutException unused3) {
            inputStream = null;
        } catch (IOException e3) {
            e = e3;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            C24532z.m86369a(closeable2);
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m86056a(Context context, String str, boolean z) throws Throwable {
        a aVarM86055a;
        ByteArrayInputStream byteArrayInputStream = null;
        b bVar = new b(null, 0L);
        Bitmap bitmapM86059b = m86059b(context, str);
        try {
            if (bitmapM86059b != null) {
                bVar.f77918a = bitmapM86059b;
                return bVar;
            }
            try {
                aVarM86055a = m86055a(str, z);
            } catch (Exception e) {
                e = e;
            }
            if (aVarM86055a == null) {
                C24532z.m86369a((Closeable) null);
                return bVar;
            }
            bVar.f77917a = aVarM86055a.f77915a;
            byte[] bArr = aVarM86055a.f77916a;
            if (bArr != null) {
                if (z) {
                    ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr);
                    try {
                        int iM86053a = m86053a(context, byteArrayInputStream2);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inSampleSize = iM86053a;
                        bVar.f77918a = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                        byteArrayInputStream = byteArrayInputStream2;
                    } catch (Exception e2) {
                        e = e2;
                        byteArrayInputStream = byteArrayInputStream2;
                        AbstractC24090b.m83713a(e);
                    } catch (Throwable th) {
                        th = th;
                        byteArrayInputStream = byteArrayInputStream2;
                        C24532z.m86369a(byteArrayInputStream);
                        throw th;
                    }
                } else {
                    bVar.f77918a = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                }
            }
            m86058a(context, aVarM86055a.f77916a, str);
            C24532z.m86369a(byteArrayInputStream);
            return bVar;
            AbstractC24090b.m83713a(e);
            C24532z.m86369a(byteArrayInputStream);
            return bVar;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m86057a(Context context) {
        File file = new File(context.getCacheDir().getPath() + File.separator + "mipush_icon");
        if (file.exists()) {
            if (f77914a == 0) {
                f77914a = C24531y.m86367a(file);
            }
            if (f77914a > 15728640) {
                try {
                    File[] fileArrListFiles = file.listFiles();
                    for (int i = 0; i < fileArrListFiles.length; i++) {
                        if (!fileArrListFiles[i].isDirectory() && Math.abs(System.currentTimeMillis() - fileArrListFiles[i].lastModified()) > 1209600) {
                            fileArrListFiles[i].delete();
                        }
                    }
                } catch (Exception e) {
                    AbstractC24090b.m83713a(e);
                }
                f77914a = 0L;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m86058a(Context context, byte[] bArr, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        BufferedOutputStream bufferedOutputStream;
        if (bArr == null) {
            AbstractC24090b.m83710a("cannot save small icon cause bitmap is null");
            return;
        }
        m86057a(context);
        File file = new File(context.getCacheDir().getPath() + File.separator + "mipush_icon");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, C24204bn.m84194a(str));
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            if (!file2.exists()) {
                file2.createNewFile();
            }
            fileOutputStream = new FileOutputStream(file2);
            try {
                try {
                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        try {
            bufferedOutputStream.write(bArr);
            bufferedOutputStream.flush();
            C24532z.m86369a(bufferedOutputStream);
        } catch (Exception e3) {
            e = e3;
            bufferedOutputStream2 = bufferedOutputStream;
            AbstractC24090b.m83713a(e);
            C24532z.m86369a(bufferedOutputStream2);
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream2 = bufferedOutputStream;
            C24532z.m86369a(bufferedOutputStream2);
            C24532z.m86369a(fileOutputStream);
            throw th;
        }
        C24532z.m86369a(fileOutputStream);
        if (f77914a == 0) {
            f77914a = C24531y.m86367a(new File(context.getCacheDir().getPath() + File.separator + "mipush_icon")) + file2.length();
        }
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m86059b(Context context, String str) throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        Bitmap bitmap;
        File file = new File(context.getCacheDir().getPath() + File.separator + "mipush_icon", C24204bn.m84194a(str));
        FileInputStream fileInputStream2 = null;
        Bitmap bitmapDecodeStream = null;
        fileInputStream2 = null;
        if (!file.exists()) {
            return null;
        }
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Exception e) {
                e = e;
                bitmap = null;
            }
        } catch (Throwable th2) {
            FileInputStream fileInputStream3 = fileInputStream2;
            th = th2;
            fileInputStream = fileInputStream3;
        }
        try {
            bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream);
            file.setLastModified(System.currentTimeMillis());
            C24532z.m86369a(fileInputStream);
            return bitmapDecodeStream;
        } catch (Exception e2) {
            e = e2;
            Bitmap bitmap2 = bitmapDecodeStream;
            fileInputStream2 = fileInputStream;
            bitmap = bitmap2;
            AbstractC24090b.m83713a(e);
            C24532z.m86369a(fileInputStream2);
            return bitmap;
        } catch (Throwable th3) {
            th = th3;
            C24532z.m86369a(fileInputStream);
            throw th;
        }
    }
}
