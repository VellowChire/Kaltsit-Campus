package com.vivo.push.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.vivo.push.cache.ClientConfigManagerImpl;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.p1583c.C24029r;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.vivo.push.util.k */
/* JADX INFO: compiled from: ImageDownTask.java */
/* JADX INFO: loaded from: classes8.dex */
public final class AsyncTaskC24073k extends AsyncTask<String, Void, List<Bitmap>> {

    /* JADX INFO: renamed from: a */
    private Context f75825a;

    /* JADX INFO: renamed from: b */
    private InsideNotificationItem f75826b;

    /* JADX INFO: renamed from: c */
    private long f75827c;

    /* JADX INFO: renamed from: d */
    private boolean f75828d;

    /* JADX INFO: renamed from: e */
    private int f75829e = 0;

    /* JADX INFO: renamed from: f */
    private C24029r.a f75830f;

    @Override // android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(List<Bitmap> list) {
        List<Bitmap> list2 = list;
        super.onPostExecute(list2);
        C24077o.m83643c("ImageDownTask", "onPostExecute");
        if (this.f75826b != null) {
            C24085w.m83669b().m83594a("com.vivo.push.notify_key", this.f75827c);
            NotifyAdapterUtil.pushNotification(this.f75825a, list2, this.f75826b, this.f75827c, this.f75829e, this.f75830f);
        }
    }

    public AsyncTaskC24073k(Context context, InsideNotificationItem insideNotificationItem, long j, boolean z, C24029r.a aVar) {
        this.f75825a = context;
        this.f75826b = insideNotificationItem;
        this.f75827c = j;
        this.f75828d = z;
        this.f75830f = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091 A[EXC_TOP_SPLITTER, PHI: r5
  0x0091: PHI (r5v5 java.io.InputStream) = (r5v4 java.io.InputStream), (r5v6 java.io.InputStream) binds: [B:26:0x008f, B:31:0x009b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<Bitmap> doInBackground(String... strArr) throws Throwable {
        InputStream inputStream;
        Bitmap bitmapDecodeStream;
        this.f75829e = ClientConfigManagerImpl.getInstance(this.f75825a).getNotifyStyle();
        InputStream inputStream2 = null;
        if (!this.f75828d) {
            C24077o.m83645d("ImageDownTask", "bitmap is not display by forbid net");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 2; i++) {
            String str = strArr[i];
            C24077o.m83645d("ImageDownTask", "imgUrl=" + str + " i=" + i);
            if (!TextUtils.isEmpty(str)) {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    httpURLConnection.setConnectTimeout(30000);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.connect();
                    int responseCode = httpURLConnection.getResponseCode();
                    C24077o.m83643c("ImageDownTask", "code=".concat(String.valueOf(responseCode)));
                    if (responseCode == 200) {
                        inputStream = httpURLConnection.getInputStream();
                        try {
                            try {
                                bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
                            } catch (Throwable th) {
                                th = th;
                                inputStream2 = inputStream;
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (Exception unused) {
                                    }
                                }
                                throw th;
                            }
                        } catch (MalformedURLException unused2) {
                            C24077o.m83632a("ImageDownTask", "MalformedURLException");
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Exception unused3) {
                                }
                            }
                            bitmapDecodeStream = null;
                        } catch (IOException unused4) {
                            C24077o.m83632a("ImageDownTask", "IOException");
                            if (inputStream != null) {
                            }
                            bitmapDecodeStream = null;
                        }
                    } else {
                        inputStream = null;
                        bitmapDecodeStream = null;
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Exception unused5) {
                        }
                    }
                } catch (MalformedURLException unused6) {
                    inputStream = null;
                } catch (IOException unused7) {
                    inputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                }
                arrayList.add(bitmapDecodeStream);
            } else if (i == 0) {
                arrayList.add(null);
            }
        }
        return arrayList;
    }
}
