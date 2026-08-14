package p007cj.mobile.p013jt.common.download;

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.concurrent.ThreadPoolExecutor;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.net.C2173e;
import p007cj.mobile.p013jt.common.net.C2175g;
import p007cj.mobile.p013jt.common.utils.C2358y;

/* JADX INFO: renamed from: cj.mobile.jt.common.download.j */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2159j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final String f3031a;

    /* JADX INFO: renamed from: b */
    public final ThreadPoolExecutor f3032b;

    /* JADX INFO: renamed from: c */
    public final HashMap f3033c;

    /* JADX INFO: renamed from: d */
    public transient long f3034d;

    /* JADX INFO: renamed from: e */
    public final C2153d f3035e;

    public RunnableC2159j(String str, String str2, String str3, String str4) {
        C2153d c2153d = new C2153d();
        this.f3035e = c2153d;
        this.f3031a = str;
        c2153d.f3018a = str;
        c2153d.f3019b = C2152c.m1318b().m1319a();
        if (!TextUtils.isEmpty(str)) {
            c2153d.f3021d = str.substring(str.lastIndexOf("/"));
            c2153d.f3020c = c2153d.f3019b + "/" + System.currentTimeMillis() + ".apk";
        }
        c2153d.f3023f = 0;
        c2153d.f3024g = -1L;
        this.f3032b = C2152c.m1318b().m1320c().m1324a();
        this.f3033c = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public final void m1321a(C2153d c2153d, File file) {
        File file2;
        if (file.exists()) {
            file2 = new File(c2153d.f3019b, c2153d.f3021d);
            file.renameTo(file2);
        } else {
            file2 = null;
        }
        c2153d.f3023f = 5;
        C2358y.f3345a.post(new RunnableC2155f(this, c2153d, file2));
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2153d c2153d = this.f3035e;
        long j = c2153d.f3022e;
        if (j < 0) {
            m1322a(c2153d, "startPosition<0");
            return;
        }
        if (TextUtils.isEmpty(c2153d.f3021d)) {
            return;
        }
        C2173e c2173e = new C2173e(this.f3035e.f3018a);
        c2173e.m1349a("Range", "bytes=" + j + "-");
        C2175g c2175gM1348a = c2173e.m1348a(c2173e.mo1353a(false));
        int i = c2175gM1348a.f3065a;
        if (i == 404 || i >= 500) {
            m1322a(this.f3035e, "network error! http response code is 404 or 5xx!");
            return;
        }
        byte[] bArr = c2175gM1348a.f3066b;
        if (bArr == null) {
            m1322a(this.f3035e, "response body is null");
            return;
        }
        C2153d c2153d2 = this.f3035e;
        if (c2153d2.f3024g == -1) {
            c2153d2.f3024g = bArr.length;
        }
        File file = new File(this.f3035e.f3019b);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = !TextUtils.isEmpty(this.f3035e.f3020c) ? new File(this.f3035e.f3020c) : new File(file, this.f3035e.f3021d);
        C2153d c2153d3 = this.f3035e;
        long j2 = c2153d3.f3024g;
        if (j > j2) {
            m1322a(c2153d3, "file has expired");
            return;
        }
        if (j == j2 && j > 0) {
            if (!file2.exists() || j != file2.length()) {
                m1322a(this.f3035e, "file has expired");
                return;
            }
            m1321a(this.f3035e, file2);
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
            randomAccessFile.seek(j);
            this.f3035e.f3022e = j;
            try {
                m1323a(new ByteArrayInputStream(bArr), randomAccessFile, this.f3035e);
                C2153d c2153d4 = this.f3035e;
                int i2 = c2153d4.f3023f;
                if (i2 == 3) {
                    c2153d4.f3023f = 3;
                    C2358y.f3345a.post(new RunnableC2158i(this, c2153d4));
                } else {
                    if (i2 != 2) {
                        m1322a(c2153d4, "file has expired");
                        return;
                    }
                    long length = file2.length();
                    C2153d c2153d5 = this.f3035e;
                    if (length == c2153d5.f3024g) {
                        m1321a(c2153d5, file2);
                    } else {
                        m1322a(c2153d5, "file has expired");
                    }
                }
            } catch (Exception e) {
                m1322a(this.f3035e, e.toString());
            }
        } catch (Exception e2) {
            m1322a(this.f3035e, e2.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1322a(C2153d c2153d, String str) {
        C2168a.m1338b("postOnError: " + str);
        c2153d.f3023f = 4;
        C2358y.f3345a.post(new RunnableC2156g(this, c2153d, str));
    }

    /* JADX INFO: renamed from: a */
    public final void m1323a(ByteArrayInputStream byteArrayInputStream, RandomAccessFile randomAccessFile, C2153d c2153d) {
        try {
            try {
                try {
                    c2153d.f3023f = 2;
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = byteArrayInputStream.read(bArr);
                        if (i == -1 || c2153d.f3023f != 2) {
                            break;
                        }
                        randomAccessFile.write(bArr, 0, i);
                        c2153d.f3022e += (long) i;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (jElapsedRealtime - this.f3034d >= 300) {
                            this.f3034d = jElapsedRealtime;
                            C2358y.f3345a.post(new RunnableC2154e(this, c2153d));
                        }
                    }
                    byteArrayInputStream.close();
                } catch (Exception e) {
                    e.printStackTrace();
                    byteArrayInputStream.close();
                }
            } catch (IOException unused) {
            }
            try {
                randomAccessFile.close();
            } catch (IOException unused2) {
            }
        } finally {
        }
    }
}
