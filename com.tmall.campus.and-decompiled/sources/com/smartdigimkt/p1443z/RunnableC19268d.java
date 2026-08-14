package com.smartdigimkt.p1443z;

import android.graphics.BitmapFactory;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1417u3.C19023b;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: renamed from: com.smartdigimkt.z.d */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19268d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19281q f71051a;

    public RunnableC19268d(C19281q c19281q) {
        this.f71051a = c19281q;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        IOException e;
        AbstractC18074c abstractC18074c;
        InputStream inputStream;
        BitmapFactory.Options options;
        String str = this.f71051a.f71079f.f66774f;
        C19023b c19023bM77905a = C19023b.m77905a();
        C18016a c18016a = this.f71051a.f71081h;
        c19023bM77905a.getClass();
        String str2 = c18016a.f66593f + "_ " + c18016a.f66592e;
        C19023b.m77905a().m77906a(str2).f66996d = System.currentTimeMillis();
        C19281q c19281q = this.f71051a;
        c19281q.getClass();
        InputStream inputStream2 = null;
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            uRLConnectionOpenConnection.setConnectTimeout(2000);
            uRLConnectionOpenConnection.setReadTimeout(5000);
            inputStream = uRLConnectionOpenConnection.getInputStream();
            try {
                options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(inputStream, null, options);
                i3 = options.outWidth;
            } catch (Throwable th) {
                th = th;
                inputStream2 = inputStream;
                i = 0;
                try {
                    th.getMessage();
                    th.printStackTrace();
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e2) {
                            i2 = 0;
                            i3 = i;
                            e = e2;
                            e.printStackTrace();
                        }
                    }
                    i3 = i;
                    i2 = 0;
                    if (i3 < 0) {
                    }
                    if (i2 >= 0) {
                    }
                    abstractC18074c = c19281q.f71079f;
                    synchronized (abstractC18074c) {
                    }
                } catch (Throwable th2) {
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            i2 = options.outHeight;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e4) {
                    e = e4;
                    e.printStackTrace();
                }
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream2 = inputStream;
            i = i3;
            th.getMessage();
            th.printStackTrace();
            if (inputStream2 != null) {
            }
            i3 = i;
            i2 = 0;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        int i4 = i2 >= 0 ? i2 : 0;
        abstractC18074c = c19281q.f71079f;
        synchronized (abstractC18074c) {
            abstractC18074c.f66747I = i3;
        }
        c19281q.f71079f.m77074a(i4);
        C19023b.m77905a().m77906a(str2).f66997e = System.currentTimeMillis();
        this.f71051a.f71079f.m77079c();
        this.f71051a.f71079f.m77076b();
        C19023b.m77905a().m77906a(str2);
        this.f71051a.m78377a(3);
    }
}
