package com.meishu.sdk.core.download;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16101m1;
import java.io.File;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p007cj.mobile.p015wm.okserver.download.DownloadTask;

/* JADX INFO: renamed from: com.meishu.sdk.core.download.d */
/* JADX INFO: compiled from: DownloadTask.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15965d extends RunnableC16036l {

    /* JADX INFO: renamed from: g */
    public static final Handler f59844g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public C15963b f59845a;

    /* JADX INFO: renamed from: b */
    public String f59846b;

    /* JADX INFO: renamed from: c */
    public ThreadPoolExecutor f59847c;

    /* JADX INFO: renamed from: d */
    public final OkHttpClient f59848d = new OkHttpClient.Builder().build();

    /* JADX INFO: renamed from: e */
    public Map<Object, InterfaceC15969h> f59849e;

    /* JADX INFO: renamed from: f */
    public transient long f59850f;

    /* JADX INFO: renamed from: com.meishu.sdk.core.download.d$a */
    /* JADX INFO: compiled from: DownloadTask.java */
    public class a extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15963b f59851a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ File f59852b;

        public a(C15963b c15963b, File file) {
            this.f59851a = c15963b;
            this.f59852b = file;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            for (InterfaceC15969h interfaceC15969h : C15965d.this.f59849e.values()) {
                interfaceC15969h.mo71702a(this.f59851a);
                interfaceC15969h.mo71704a(this.f59852b, this.f59851a);
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.download.d$b */
    /* JADX INFO: compiled from: DownloadTask.java */
    public class b extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15963b f59854a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f59855b;

        public b(C15963b c15963b, String str) {
            this.f59854a = c15963b;
            this.f59855b = str;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            for (InterfaceC15969h interfaceC15969h : C15965d.this.f59849e.values()) {
                interfaceC15969h.mo71702a(this.f59854a);
                interfaceC15969h.mo71703a(this.f59854a, this.f59855b);
            }
        }
    }

    public C15965d(String str, String str2, String str3, String str4) {
        this.f59846b = str;
        C15963b c15963b = new C15963b();
        this.f59845a = c15963b;
        c15963b.f59834a = str;
        this.f59845a.getClass();
        this.f59845a.f59835b = C15962a.m71692b().m71693a();
        if (!TextUtils.isEmpty(str)) {
            this.f59845a.f59837d = str.substring(str.lastIndexOf("/")).replace("/", "");
            this.f59845a.f59836c = this.f59845a.f59835b + "/" + System.currentTimeMillis() + ".apk";
        }
        C15963b c15963b2 = this.f59845a;
        c15963b2.f59840g = 0;
        c15963b2.f59838e = -1L;
        this.f59847c = C15962a.m71692b().m71696c().m71701a();
        this.f59849e = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public void m71697a() {
        C15963b c15963b = this.f59845a;
        int i = c15963b.f59840g;
        if (i == 0 || i == 3 || i == 4) {
            c15963b.f59840g = 0;
            f59844g.post(new C15966e(this, c15963b));
            this.f59847c.execute(this);
        } else if (i == 5) {
            if (c15963b.f59836c == null) {
                m71699a(c15963b, "filePath is null");
                return;
            }
            C15963b c15963b2 = this.f59845a;
            File file = new File(c15963b2.f59835b, c15963b2.f59837d);
            if (file.exists()) {
                long length = file.length();
                C15963b c15963b3 = this.f59845a;
                if (length == c15963b3.f59838e) {
                    m71698a(c15963b3, file);
                    return;
                }
            }
            m71699a(this.f59845a, "filepath may be invalid or damaged");
        }
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void notifyRunnableCatch(Throwable th) {
        m71699a(this.f59845a, "download runnable error");
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        C15963b c15963b = this.f59845a;
        long j = c15963b.f59839f;
        if (j < 0) {
            m71699a(c15963b, "startPosition<0");
            return;
        }
        if (TextUtils.isEmpty(c15963b.f59837d)) {
            return;
        }
        try {
            Response responseExecute = this.f59848d.newCall(new Request.Builder().addHeader("Range", "bytes=" + j + "-").url(this.f59845a.f59834a).get().build()).execute();
            int iCode = responseExecute.code();
            if (iCode == 404 || iCode >= 500) {
                m71699a(this.f59845a, "network error! http response code is 404 or 5xx!");
                return;
            }
            ResponseBody responseBodyBody = responseExecute.body();
            if (responseBodyBody == null) {
                m71699a(this.f59845a, "response body is null");
                return;
            }
            C15963b c15963b2 = this.f59845a;
            if (c15963b2.f59838e == -1) {
                c15963b2.f59838e = responseBodyBody.contentLength();
            }
            File file = new File(this.f59845a.f59835b);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = !TextUtils.isEmpty(this.f59845a.f59836c) ? new File(this.f59845a.f59836c) : new File(file, this.f59845a.f59837d);
            C15963b c15963b3 = this.f59845a;
            long j2 = c15963b3.f59838e;
            if (j > j2) {
                m71699a(c15963b3, "file has expired");
                return;
            }
            if (j == j2 && j > 0) {
                if (!file2.exists() || j != file2.length()) {
                    m71699a(this.f59845a, "file has expired");
                    return;
                }
                m71698a(this.f59845a, file2);
            }
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                randomAccessFile.seek(j);
                this.f59845a.f59839f = j;
                try {
                    m71700a(responseBodyBody.byteStream(), randomAccessFile, this.f59845a);
                    C15963b c15963b4 = this.f59845a;
                    int i = c15963b4.f59840g;
                    if (i == 3) {
                        c15963b4.f59840g = 3;
                        f59844g.post(new C15967f(this, c15963b4));
                    } else {
                        if (i != 2) {
                            m71699a(c15963b4, "file has expired");
                            return;
                        }
                        long length = file2.length();
                        C15963b c15963b5 = this.f59845a;
                        if (length == c15963b5.f59838e) {
                            m71698a(c15963b5, file2);
                        } else {
                            m71699a(c15963b5, "file has expired");
                        }
                    }
                } catch (Exception e) {
                    m71699a(this.f59845a, e.toString());
                }
            } catch (Exception e2) {
                m71699a(this.f59845a, e2.toString());
            }
        } catch (Throwable th) {
            th.printStackTrace();
            m71699a(this.f59845a, th.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m71698a(C15963b c15963b, File file) {
        File file2;
        if (file.exists()) {
            String str = c15963b.f59837d;
            try {
                str = C16101m1.m71934a(MessageDigest.getInstance("MD5").digest(c15963b.f59834a.getBytes())).toLowerCase() + ".apk";
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
            file2 = new File(c15963b.f59835b, str);
            file.renameTo(file2);
        } else {
            file2 = null;
        }
        c15963b.f59840g = 5;
        f59844g.post(new a(c15963b, file2));
    }

    /* JADX INFO: renamed from: a */
    public final void m71699a(C15963b c15963b, String str) {
        Log.e(DownloadTask.TAG, "postOnError: " + str);
        c15963b.f59840g = 4;
        f59844g.post(new b(c15963b, str));
    }

    /* JADX INFO: renamed from: a */
    public final void m71700a(InputStream inputStream, RandomAccessFile randomAccessFile, C15963b c15963b) {
        byte[] bArr;
        if (inputStream != null) {
            try {
                c15963b.f59840g = 2;
                bArr = new byte[8192];
            } catch (Exception unused) {
            } catch (Throwable th) {
                try {
                    inputStream.close();
                    randomAccessFile.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1 && c15963b.f59840g == 2) {
                    randomAccessFile.write(bArr, 0, i);
                    long j = i;
                    c15963b.f59839f += j;
                    c15963b.f59841h += j;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (jElapsedRealtime - this.f59850f >= 300) {
                        this.f59850f = jElapsedRealtime;
                        f59844g.post(new C15964c(this, c15963b));
                    }
                }
                try {
                    inputStream.close();
                    randomAccessFile.close();
                    return;
                } catch (Exception unused3) {
                    return;
                }
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception unused4) {
                return;
            }
        }
        randomAccessFile.close();
    }
}
