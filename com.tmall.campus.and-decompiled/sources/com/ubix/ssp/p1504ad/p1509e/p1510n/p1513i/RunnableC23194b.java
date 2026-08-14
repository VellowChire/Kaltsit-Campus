package com.ubix.ssp.p1504ad.p1509e.p1510n.p1513i;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1511g.C23188a;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1511g.C23189b;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1512h.C23191a;
import com.ubix.ssp.p1504ad.p1509e.p1525s.C23236c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23319j;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23321l;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z.C23353a;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p007cj.mobile.p015wm.okserver.download.DownloadTask;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.n.i.b */
/* JADX INFO: loaded from: classes7.dex */
public class RunnableC23194b implements Runnable {

    /* JADX INFO: renamed from: a */
    private Context f72249a;

    /* JADX INFO: renamed from: b */
    private C23188a f72250b;

    /* JADX INFO: renamed from: c */
    private C23189b f72251c;

    /* JADX INFO: renamed from: d */
    private C23191a f72252d;

    /* JADX INFO: renamed from: e */
    private boolean f72253e;

    /* JADX INFO: renamed from: f */
    private boolean f72254f;

    public RunnableC23194b(Context context, C23188a c23188a, C23191a c23191a) {
        this(context, c23188a, c23191a, true);
    }

    public RunnableC23194b(Context context, C23188a c23188a, C23191a c23191a, boolean z) {
        long jM79320g;
        long jM79307a;
        this.f72249a = context;
        this.f72250b = c23188a;
        this.f72252d = c23191a;
        this.f72251c = c23188a.m79301b();
        this.f72254f = z;
        C23329t.m80217b(DownloadTask.TAG, "构造函数 -> 初始化 mFileInfo=" + this.f72251c);
        C23189b c23189bM79332b = c23191a.m79332b(c23188a.m79304e() + "");
        long j = 0;
        if (c23189bM79332b != null) {
            jM79307a = c23189bM79332b.m79307a();
            jM79320g = c23189bM79332b.m79320g();
            if (jM79307a == 0) {
                if (c23188a.m79298a().exists()) {
                    j = jM79307a;
                    c23188a.m79298a().delete();
                    jM79307a = j;
                }
            } else if (!c23188a.m79298a().exists()) {
                Log.i(DownloadTask.TAG, "数据库记录表明我们下载过该文件, 但是现在该文件不存在,所以从头开始");
                c23191a.m79331a(c23188a.m79304e() + "");
                jM79307a = 0;
            }
            j = jM79320g;
        } else {
            if (c23188a.m79298a().exists()) {
                jM79320g = 0;
                c23188a.m79298a().delete();
                jM79307a = j;
                j = jM79320g;
            }
            jM79307a = 0;
        }
        this.f72251c.m79312b(j);
        this.f72251c.m79308a(jM79307a);
        C23329t.m80217b(DownloadTask.TAG, "构造函数() -> 初始化完毕  mFileInfo=" + this.f72251c);
    }

    /* JADX INFO: renamed from: a */
    private String m79334a(String str) {
        try {
            Matcher matcher = Pattern.compile("filename=\"(.*?)\"").matcher(str);
            return matcher.find() ? matcher.group(1) : "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x033a A[Catch: Exception -> 0x02b9, TRY_LEAVE, TryCatch #10 {Exception -> 0x02b9, blocks: (B:96:0x0330, B:98:0x0335, B:100:0x033a, B:73:0x02ae), top: B:123:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x034a A[Catch: Exception -> 0x0346, TryCatch #12 {Exception -> 0x0346, blocks: (B:105:0x0342, B:109:0x034a, B:111:0x034f), top: B:124:0x0342 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x034f A[Catch: Exception -> 0x0346, TRY_LEAVE, TryCatch #12 {Exception -> 0x0346, blocks: (B:105:0x0342, B:109:0x034a, B:111:0x034f), top: B:124:0x0342 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0342 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0292 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x020e A[Catch: all -> 0x01df, Exception -> 0x01e6, TRY_LEAVE, TryCatch #14 {Exception -> 0x01e6, blocks: (B:33:0x01b7, B:36:0x01ce, B:38:0x01d8, B:39:0x01db, B:49:0x0200, B:50:0x0203, B:51:0x0207, B:53:0x020e, B:46:0x01f0, B:48:0x01fc), top: B:128:0x01b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0330 A[Catch: Exception -> 0x02b9, TRY_ENTER, TryCatch #10 {Exception -> 0x02b9, blocks: (B:96:0x0330, B:98:0x0335, B:100:0x033a, B:73:0x02ae), top: B:123:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0335 A[Catch: Exception -> 0x02b9, TryCatch #10 {Exception -> 0x02b9, blocks: (B:96:0x0330, B:98:0x0335, B:100:0x033a, B:73:0x02ae), top: B:123:0x0070 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m79335a() throws Throwable {
        HttpURLConnection httpURLConnectionM79626a;
        String str;
        String str2;
        String str3;
        Throwable th;
        RandomAccessFile randomAccessFile;
        InputStream inputStream;
        Throwable th2;
        URL url;
        long contentLength;
        InputStream inputStream2;
        HttpURLConnection httpURLConnection;
        byte[] bArr;
        String headerField;
        String strM79316d;
        int i;
        String str4 = "";
        String str5 = "ACTION_FAIL";
        String str6 = "error";
        this.f72251c.m79311b(43);
        C23329t.m80217b(DownloadTask.TAG, "准备开始下载" + m79338b().m79304e() + " ; " + m79338b().m79303d());
        Intent intent = new Intent();
        intent.setAction("ACTION_PREPARE");
        intent.putExtra("service_intent_unique_id", m79338b().m79304e());
        intent.putExtra("service_intent_notify_id", m79338b().m79303d());
        m79337a(intent);
        try {
            try {
                httpURLConnectionM79626a = C23236c.m79626a(this.f72250b.m79305f());
            } catch (Exception e) {
                C23329t.m80221d(DownloadTask.TAG, "关闭文件过程中 发生异常");
                e.printStackTrace();
                return;
            }
        } catch (Exception e2) {
            e = e2;
            str = "";
            str2 = "ACTION_FAIL";
            str3 = "error";
            httpURLConnectionM79626a = null;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnectionM79626a = null;
        }
        try {
            url = httpURLConnectionM79626a.getURL();
            contentLength = httpURLConnectionM79626a.getContentLength();
            httpURLConnectionM79626a.disconnect();
        } catch (Exception e3) {
            e = e3;
            str = "";
            str2 = "ACTION_FAIL";
            str3 = "error";
            randomAccessFile = null;
            inputStream = null;
        } catch (Throwable th4) {
            th = th4;
            th = th;
            randomAccessFile = null;
            inputStream = null;
            if (randomAccessFile != null) {
            }
            if (inputStream != null) {
            }
            if (httpURLConnectionM79626a == null) {
            }
        }
        if (contentLength <= 0) {
            if (this.f72250b.m79298a().exists()) {
                this.f72250b.m79298a().delete();
            }
            C23329t.m80217b(DownloadTask.TAG, "文件大小 = " + contentLength + "\t, 终止下载过程");
            this.f72251c.m79311b(47);
            intent.putExtra("error", C23353a.m80318f(5, "资源下载错误"));
            intent.setAction("ACTION_FAIL");
            this.f72252d.m79331a(this.f72250b.m79304e() + "");
            m79337a(intent);
            try {
                httpURLConnectionM79626a.disconnect();
                return;
            } catch (Exception e4) {
                C23329t.m80221d(DownloadTask.TAG, "关闭文件过程中 发生异常");
                e4.printStackTrace();
                return;
            }
        }
        C23329t.m80217b(DownloadTask.TAG, "文件大小 = " + contentLength);
        this.f72251c.m79312b(contentLength);
        if (C23319j.m80096a(C23319j.m80105c(this.f72249a).getPath()) < contentLength) {
            C23329t.m80216b("磁盘空间不足，available=" + C23319j.m80096a(C23319j.m80105c(this.f72249a).getPath()) + ";need=" + contentLength);
            this.f72251c.m79311b(47);
            intent.setAction("ACTION_FAIL");
            intent.putExtra("error", C23353a.m80318f(8, "本地空间不足"));
            m79337a(intent);
            try {
                httpURLConnectionM79626a.disconnect();
                return;
            } catch (Exception e5) {
                C23329t.m80221d(DownloadTask.TAG, "关闭文件过程中 发生异常");
                e5.printStackTrace();
                return;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.f72250b.m79298a(), "rwd");
        try {
            httpURLConnection = (HttpURLConnection) url.openConnection();
            try {
                httpURLConnection.setRequestProperty("Range", "bytes=" + this.f72251c.m79307a() + "-");
                inputStream2 = httpURLConnection.getInputStream();
                try {
                    try {
                        bArr = new byte[8192];
                        randomAccessFile2.seek(this.f72251c.m79307a());
                        headerField = httpURLConnection.getHeaderField("content-disposition");
                    } catch (Exception e6) {
                        e = e6;
                        str = str4;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    httpURLConnectionM79626a = httpURLConnection;
                    inputStream = inputStream2;
                    randomAccessFile = randomAccessFile2;
                    th = th2;
                    if (randomAccessFile != null) {
                    }
                    if (inputStream != null) {
                    }
                    if (httpURLConnectionM79626a == null) {
                    }
                }
            } catch (Exception e7) {
                e = e7;
                str = "";
                str2 = "ACTION_FAIL";
                str3 = "error";
                httpURLConnectionM79626a = httpURLConnection;
                inputStream2 = null;
            } catch (Throwable th6) {
                th2 = th6;
                randomAccessFile = randomAccessFile2;
                httpURLConnectionM79626a = httpURLConnection;
                inputStream = null;
                th = th2;
                if (randomAccessFile != null) {
                }
                if (inputStream != null) {
                }
                if (httpURLConnectionM79626a == null) {
                }
            }
        } catch (Exception e8) {
            e = e8;
            str = "";
            str2 = "ACTION_FAIL";
            str3 = "error";
        } catch (Throwable th7) {
            th2 = th7;
            randomAccessFile = randomAccessFile2;
        }
        if (headerField != null) {
            strM79316d = m79334a(headerField);
            if (!TextUtils.isEmpty(strM79316d)) {
                intent.setAction("ACTION_NEW_NAME");
                intent.putExtra("filename", strM79316d);
                m79337a(intent);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            while (true) {
                i = inputStream2.read(bArr);
                try {
                    if (i != -1) {
                        str = str4;
                        str2 = str5;
                        str3 = str6;
                        this.f72251c.m79311b(46);
                        intent.setAction("ACTION_COMPLETE");
                        this.f72252d.m79330a(this.f72251c);
                        m79337a(intent);
                        randomAccessFile2.close();
                        inputStream2.close();
                        httpURLConnection.disconnect();
                        return;
                    }
                    str = str4;
                    if (this.f72253e) {
                        C23329t.m80217b(DownloadTask.TAG, "下载过程 设置了 暂停");
                        this.f72251c.m79311b(45);
                        this.f72253e = false;
                        this.f72252d.m79330a(this.f72251c);
                        intent.setAction("ACTION_PAUSE");
                        m79337a(intent);
                        httpURLConnection.disconnect();
                        randomAccessFile2.close();
                        inputStream2.close();
                        try {
                            randomAccessFile2.close();
                            inputStream2.close();
                            httpURLConnection.disconnect();
                            return;
                        } catch (Exception e9) {
                            C23329t.m80221d(DownloadTask.TAG, "关闭文件过程中 发生异常");
                            e9.printStackTrace();
                            return;
                        }
                    }
                    try {
                        randomAccessFile2.write(bArr, 0, i);
                        C23189b c23189b = this.f72251c;
                        str2 = str5;
                        str3 = str6;
                        try {
                            c23189b.m79308a(((long) i) + c23189b.m79307a());
                            this.f72251c.m79311b(44);
                            intent.setAction("ACTION_LOADING");
                            if (SystemClock.uptimeMillis() - jUptimeMillis >= 1000) {
                                jUptimeMillis = SystemClock.uptimeMillis();
                                this.f72252d.m79330a(this.f72251c);
                                m79337a(intent);
                            }
                            str4 = str;
                            str5 = str2;
                            str6 = str3;
                        } catch (Exception e10) {
                            e = e10;
                        }
                    } catch (Exception e11) {
                        e = e11;
                    }
                    e = e11;
                    str2 = str5;
                    str3 = str6;
                    httpURLConnectionM79626a = httpURLConnection;
                    inputStream = inputStream2;
                    randomAccessFile = randomAccessFile2;
                    e.printStackTrace();
                    this.f72251c.m79311b(47);
                    intent.putExtra(str3, C23353a.m80318f(5, "资源下载错误"));
                    intent.setAction(str2);
                    this.f72252d.m79331a(this.f72250b.m79304e() + str);
                    m79337a(intent);
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (httpURLConnectionM79626a != null) {
                        httpURLConnectionM79626a.disconnect();
                        return;
                    }
                    return;
                    e.printStackTrace();
                    this.f72251c.m79311b(47);
                    intent.putExtra(str3, C23353a.m80318f(5, "资源下载错误"));
                    intent.setAction(str2);
                    this.f72252d.m79331a(this.f72250b.m79304e() + str);
                    m79337a(intent);
                    if (randomAccessFile != null) {
                    }
                    if (inputStream != null) {
                    }
                    if (httpURLConnectionM79626a != null) {
                    }
                } catch (Throwable th8) {
                    th2 = th8;
                    th = th2;
                    if (randomAccessFile != null) {
                    }
                    if (inputStream != null) {
                    }
                    if (httpURLConnectionM79626a == null) {
                    }
                }
                e = e10;
                httpURLConnectionM79626a = httpURLConnection;
                inputStream = inputStream2;
                randomAccessFile = randomAccessFile2;
            }
        } else {
            strM79316d = this.f72251c.m79316d();
            if (!TextUtils.isEmpty(strM79316d)) {
                intent.setAction("ACTION_NEW_NAME");
                intent.putExtra("filename", strM79316d);
                m79337a(intent);
            }
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            while (true) {
                i = inputStream2.read(bArr);
                if (i != -1) {
                }
                e = e10;
                httpURLConnectionM79626a = httpURLConnection;
                inputStream = inputStream2;
                randomAccessFile = randomAccessFile2;
                e.printStackTrace();
                this.f72251c.m79311b(47);
                intent.putExtra(str3, C23353a.m80318f(5, "资源下载错误"));
                intent.setAction(str2);
                this.f72252d.m79331a(this.f72250b.m79304e() + str);
                m79337a(intent);
                if (randomAccessFile != null) {
                }
                if (inputStream != null) {
                }
                if (httpURLConnectionM79626a != null) {
                }
                str4 = str;
                str5 = str2;
                str6 = str3;
            }
        }
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Exception e12) {
                C23329t.m80221d(DownloadTask.TAG, "关闭文件过程中 发生异常");
                e12.printStackTrace();
                throw th;
            }
        }
        if (inputStream != null) {
            inputStream.close();
        }
        if (httpURLConnectionM79626a == null) {
            throw th;
        }
        httpURLConnectionM79626a.disconnect();
        throw th;
    }

    /* JADX INFO: renamed from: a */
    public void m79336a(int i) {
        this.f72251c.m79311b(i);
    }

    /* JADX INFO: renamed from: a */
    public void m79337a(Intent intent) {
        C23321l.m80121a(this.f72249a.getApplicationContext()).m80126b(intent);
    }

    /* JADX INFO: renamed from: b */
    public C23188a m79338b() {
        return this.f72250b;
    }

    /* JADX INFO: renamed from: c */
    public C23189b m79339c() {
        return this.f72251c;
    }

    /* JADX INFO: renamed from: d */
    public int m79340d() {
        C23189b c23189b = this.f72251c;
        if (c23189b != null) {
            return c23189b.m79310b();
        }
        return 47;
    }

    /* JADX INFO: renamed from: e */
    public boolean m79341e() {
        return this.f72254f;
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m79342f() {
        this.f72253e = true;
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m79343g() {
        this.f72253e = false;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        m79335a();
    }
}
