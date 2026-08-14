package p007cj.mobile.p013jt.core.download;

import android.app.NotificationManager;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.byazt.p645s.DownloadInfo;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.util.Constants;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.net.C2173e;
import p007cj.mobile.p013jt.common.track.C2282a;
import p007cj.mobile.p013jt.common.track.C2283b;
import p007cj.mobile.p013jt.common.track.event.C2295i;
import p007cj.mobile.p013jt.common.utils.C2313f1;
import p007cj.mobile.p013jt.common.utils.C2345r0;

/* JADX INFO: renamed from: cj.mobile.jt.core.download.b */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC2419b extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2424g f3554a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC2419b(C2424g c2424g, Looper looper) {
        super(looper);
        this.f3554a = c2424g;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x02ea A[Catch: all -> 0x02f2, IOException -> 0x02f7, TryCatch #1 {IOException -> 0x02f7, blocks: (B:108:0x02e4, B:110:0x02ea, B:115:0x02f9, B:117:0x02ff, B:118:0x0306), top: B:250:0x02e4, outer: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02ff A[Catch: all -> 0x02f2, IOException -> 0x02f7, TryCatch #1 {IOException -> 0x02f7, blocks: (B:108:0x02e4, B:110:0x02ea, B:115:0x02f9, B:117:0x02ff, B:118:0x0306), top: B:250:0x02e4, outer: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0311 A[Catch: all -> 0x033e, Exception -> 0x0345, TRY_ENTER, TryCatch #32 {Exception -> 0x0345, all -> 0x033e, blocks: (B:43:0x01f0, B:122:0x0311, B:124:0x031e, B:132:0x034e, B:134:0x035a), top: B:297:0x01f0 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03c8 A[Catch: all -> 0x03d0, IOException -> 0x03d3, TryCatch #25 {IOException -> 0x03d3, blocks: (B:156:0x03c2, B:158:0x03c8, B:163:0x03d5, B:165:0x03db, B:166:0x03e2), top: B:274:0x03c2, outer: #32 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03db A[Catch: all -> 0x03d0, IOException -> 0x03d3, TryCatch #25 {IOException -> 0x03d3, blocks: (B:156:0x03c2, B:158:0x03c8, B:163:0x03d5, B:165:0x03db, B:166:0x03e2), top: B:274:0x03c2, outer: #32 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03fe A[Catch: all -> 0x03f1, TryCatch #14 {all -> 0x03f1, blocks: (B:171:0x03ed, B:176:0x03f6, B:177:0x03f9, B:181:0x0402, B:183:0x0408, B:184:0x040b, B:186:0x0411, B:188:0x043b, B:190:0x0459, B:189:0x0443, B:191:0x045d, B:180:0x03fe), top: B:254:0x03ed }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0408 A[Catch: all -> 0x03f1, TryCatch #14 {all -> 0x03f1, blocks: (B:171:0x03ed, B:176:0x03f6, B:177:0x03f9, B:181:0x0402, B:183:0x0408, B:184:0x040b, B:186:0x0411, B:188:0x043b, B:190:0x0459, B:189:0x0443, B:191:0x045d, B:180:0x03fe), top: B:254:0x03ed }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0411 A[Catch: all -> 0x03f1, TryCatch #14 {all -> 0x03f1, blocks: (B:171:0x03ed, B:176:0x03f6, B:177:0x03f9, B:181:0x0402, B:183:0x0408, B:184:0x040b, B:186:0x0411, B:188:0x043b, B:190:0x0459, B:189:0x0443, B:191:0x045d, B:180:0x03fe), top: B:254:0x03ed }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x045d A[Catch: all -> 0x03f1, TRY_LEAVE, TryCatch #14 {all -> 0x03f1, blocks: (B:171:0x03ed, B:176:0x03f6, B:177:0x03f9, B:181:0x0402, B:183:0x0408, B:184:0x040b, B:186:0x0411, B:188:0x043b, B:190:0x0459, B:189:0x0443, B:191:0x045d, B:180:0x03fe), top: B:254:0x03ed }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0489 A[Catch: all -> 0x03d0, IOException -> 0x0491, TryCatch #26 {IOException -> 0x0491, blocks: (B:196:0x0483, B:198:0x0489, B:201:0x0493, B:203:0x0499, B:204:0x04a0), top: B:276:0x0483, outer: #32 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0499 A[Catch: all -> 0x03d0, IOException -> 0x0491, TryCatch #26 {IOException -> 0x0491, blocks: (B:196:0x0483, B:198:0x0489, B:201:0x0493, B:203:0x0499, B:204:0x04a0), top: B:276:0x0483, outer: #32 }] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04ad A[Catch: Exception -> 0x04b2, TryCatch #10 {Exception -> 0x04b2, blocks: (B:208:0x04a8, B:212:0x04b1, B:211:0x04ad), top: B:258:0x04a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x02e4 A[EDGE_INSN: B:250:0x02e4->B:108:0x02e4 BREAK  A[LOOP:2: B:105:0x02dd->B:316:0x02dd], EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleMessage(Message message) throws Throwable {
        boolean z;
        File file;
        boolean z2;
        NotificationManager notificationManager;
        HttpURLConnection httpURLConnectionMo1353a;
        HttpURLConnection httpURLConnection;
        Throwable th;
        RandomAccessFile randomAccessFile;
        NotificationManager notificationManager2;
        int responseCode;
        int i;
        long j;
        RandomAccessFile randomAccessFile2;
        long j2;
        InputStream inputStream;
        byte[] bArr;
        int i2;
        int i3;
        byte[] bArr2;
        InputStream inputStream2;
        String headerField;
        int i4 = message.what;
        if (i4 == 100) {
            C2168a.m1342d("Init start.");
            synchronized (this.f3554a.f3561d) {
                C2424g.m1630d();
                try {
                    IntentFilter intentFilter = new IntentFilter("com.jutui.ads.INSTALL_APK_START");
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    this.f3554a.f3564g.registerReceiver(new C2421d(), intentFilter);
                } catch (Exception e) {
                    C2168a.m1341c("DownloadWorker", "Failed registerReceiver InstallReceiver");
                    e.printStackTrace();
                }
                try {
                    IntentFilter intentFilter2 = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                    intentFilter2.addDataScheme("package");
                    this.f3554a.f3564g.registerReceiver(new C2422e(), intentFilter2);
                } catch (Exception e2) {
                    C2168a.m1341c("DownloadWorker", "Failed registerReceiver InstallSuccessReceiver");
                    e2.printStackTrace();
                }
                this.f3554a.f3561d.clear();
                this.f3554a.f3562e.clear();
                this.f3554a.f3559b = null;
            }
            C2168a.m1342d("Init ok. " + this.f3554a.f3561d.size());
        } else if (i4 == 101) {
            C2168a.m1342d("Start work.");
            C2424g c2424g = this.f3554a;
            FileChannel channel = null;
            RandomAccessFile randomAccessFile3 = null;
            long length = 0;
            long j3 = 0;
            while (true) {
                C2418a c2418aM1635c = c2424g.m1635c();
                c2424g.f3559b = c2418aM1635c;
                if (c2418aM1635c == null) {
                    C2168a.m1342d("Queue is empty.");
                    C2168a.m1342d("Queue clear.");
                    break;
                }
                File file2 = new File(c2424g.f3559b.f3543c);
                File file3 = new File(c2424g.f3559b.f3542b);
                boolean z3 = true;
                if (file3.exists()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C2168a.m1342d("Set modify time " + file3.getName() + SymbolExpUtil.SYMBOL_COLON + jCurrentTimeMillis);
                    file3.setLastModified(jCurrentTimeMillis);
                    C2418a c2418a = c2424g.f3559b;
                    if (c2418a.f3551k) {
                        C2168a.m1336a(DownloadInfo.TAG, "Report dn_start reported abandon(reported)");
                    } else {
                        c2418a.f3551k = true;
                        C2283b.m1456a(c2418a.f3545e, new C2282a(c2418a.f3549i));
                        C2168a.m1336a(DownloadInfo.TAG, "onDownloaded: 下载开始");
                    }
                    C2418a c2418a2 = c2424g.f3559b;
                    if (c2418a2.f3552l) {
                        C2168a.m1336a(DownloadInfo.TAG, "Report dn_succ reported abandon(reported)");
                    } else {
                        c2418a2.f3552l = true;
                        C2283b.m1456a(c2418a2.f3546f, new C2295i(c2418a2.f3549i));
                        C2168a.m1336a(DownloadInfo.TAG, "onDownloaded: 下载完成");
                    }
                    c2424g.m1634b();
                } else {
                    c2424g.m1633a(true);
                    while (true) {
                        try {
                            z2 = z3;
                            file = file3;
                            try {
                                c2424g.m1631a(c2424g.f3563f, "", -1, -1, 1, null, true);
                            } catch (Throwable unused) {
                                z = z2;
                            }
                        } catch (Throwable unused2) {
                            z = z3;
                            file = file3;
                        }
                        if (!C2345r0.m1546c()) {
                            break;
                        }
                        z = z2;
                        try {
                            C2168a.m1342d("Wait network connection: " + c2424g.f3559b.f3541a);
                            Thread.sleep(10000L);
                        } catch (Throwable unused3) {
                        }
                        z3 = z;
                        file3 = file;
                    }
                    C2173e c2173e = new C2173e(c2424g.f3559b.f3541a);
                    c2173e.m1349a(RequestParamsUtils.USER_AGENT_KEY, C2313f1.m1489f(c2424g.f3564g));
                    C2418a c2418a3 = c2424g.f3559b;
                    if (c2418a3.f3551k) {
                        C2168a.m1336a(DownloadInfo.TAG, "Report dn_start reported abandon(reported)");
                    } else {
                        c2418a3.f3551k = z2;
                        C2283b.m1456a(c2418a3.f3545e, new C2282a(c2418a3.f3549i));
                        C2168a.m1336a(DownloadInfo.TAG, "onDownloaded: 下载开始");
                    }
                    if (file2.exists()) {
                        long length2 = file2.length();
                        C2168a.m1342d("Start download: " + c2424g.f3559b.f3541a + "; tempFile: " + file2.getName() + "; range: " + length2);
                        StringBuilder sb = new StringBuilder("bytes=");
                        sb.append(length2);
                        sb.append("-");
                        c2173e.m1349a("range", sb.toString());
                    } else {
                        C2168a.m1342d("Start download: " + c2424g.f3559b.f3541a + "; tempFile: " + file2.getName());
                        try {
                            if (!file2.createNewFile()) {
                                C2168a.m1341c("DownloadWorker", "Failed in download(Failed in create file). url: " + c2424g.f3559b.f3541a + "; file: " + file2.getAbsolutePath());
                                c2424g.m1632a();
                            }
                        } catch (IOException e3) {
                            C2168a.m1341c("DownloadWorker", "Failed in download(Exception in create file). url: " + c2424g.f3559b.f3541a + "; file: " + file2.getAbsolutePath());
                            e3.printStackTrace();
                            c2424g.m1632a();
                        }
                    }
                    int i5 = 0;
                    try {
                        c2424g.m1633a(false);
                        c2424g.m1631a(c2424g.f3563f, "", -1, -1, 1, null, true);
                        httpURLConnectionMo1353a = c2173e.mo1353a(false);
                        try {
                            responseCode = httpURLConnectionMo1353a.getResponseCode();
                            i = 200;
                        } catch (Exception e4) {
                            e = e4;
                            httpURLConnection = httpURLConnectionMo1353a;
                        } catch (Throwable th2) {
                            th = th2;
                            httpURLConnection = httpURLConnectionMo1353a;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    if (responseCode == 200) {
                        try {
                            randomAccessFile2 = new RandomAccessFile(file2, "rw");
                            try {
                                channel = randomAccessFile2.getChannel();
                                j = 0;
                            } catch (Exception e5) {
                                e = e5;
                                j = 0;
                            } catch (Throwable th4) {
                                th = th4;
                                j = 0;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            j = 0;
                            httpURLConnection = httpURLConnectionMo1353a;
                            randomAccessFile = randomAccessFile3;
                            try {
                                e.printStackTrace();
                                try {
                                    if (httpURLConnection.getInputStream() != null) {
                                        httpURLConnection.getInputStream().close();
                                    }
                                    if (httpURLConnection.getErrorStream() != null) {
                                        httpURLConnection.getErrorStream().close();
                                    }
                                    httpURLConnection.disconnect();
                                } catch (IOException e7) {
                                    e7.printStackTrace();
                                }
                                randomAccessFile3 = randomAccessFile;
                                if (channel != null) {
                                }
                                if (randomAccessFile3 != null) {
                                }
                                notificationManager2 = c2424g.f3560c;
                                if (notificationManager2 == null) {
                                }
                                if (file.exists()) {
                                }
                                if (file2.renameTo(file)) {
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                try {
                                    try {
                                        if (httpURLConnection.getInputStream() != null) {
                                            httpURLConnection.getInputStream().close();
                                        }
                                        if (httpURLConnection.getErrorStream() != null) {
                                            httpURLConnection.getErrorStream().close();
                                        }
                                        httpURLConnection.disconnect();
                                    } catch (IOException e8) {
                                        e8.printStackTrace();
                                    }
                                    throw th;
                                } catch (Throwable th6) {
                                    th = th6;
                                    randomAccessFile3 = randomAccessFile;
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            j = 0;
                            httpURLConnection = httpURLConnectionMo1353a;
                            th = th;
                            randomAccessFile = randomAccessFile3;
                            if (httpURLConnection.getInputStream() != null) {
                            }
                            if (httpURLConnection.getErrorStream() != null) {
                            }
                            httpURLConnection.disconnect();
                            throw th;
                        }
                        try {
                            channel.position(0L);
                            try {
                                j2 = Long.parseLong(httpURLConnectionMo1353a.getHeaderField(Constants.Protocol.CONTENT_LENGTH));
                                length = 0;
                                randomAccessFile3 = randomAccessFile2;
                                j3 = j2;
                            } catch (NumberFormatException unused4) {
                                randomAccessFile3 = randomAccessFile2;
                                length = 0;
                                j3 = -1;
                            }
                            try {
                                inputStream = httpURLConnectionMo1353a.getInputStream();
                                bArr = new byte[16384];
                                int i6 = 0;
                                int i7 = 0;
                                long j4 = j;
                                while (true) {
                                    i2 = inputStream.read(bArr);
                                    if (i2 != -1) {
                                        try {
                                            break;
                                        } catch (IOException e9) {
                                            e9.printStackTrace();
                                        }
                                    } else {
                                        channel.write(ByteBuffer.wrap(bArr, i5, i2));
                                        int i8 = i7 + i2;
                                        int i9 = i6 + 1;
                                        if (i9 >= i) {
                                            C2168a.m1336a("DownloadWorker", "Download: " + (i8 / 1024) + "KBs");
                                            i3 = i5;
                                        } else {
                                            i3 = i9;
                                        }
                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                        if (j4 + 1000 <= jCurrentTimeMillis2) {
                                            httpURLConnection = httpURLConnectionMo1353a;
                                            try {
                                                bArr2 = bArr;
                                                inputStream2 = inputStream;
                                            } catch (Exception e10) {
                                                e = e10;
                                                randomAccessFile = randomAccessFile3;
                                                e.printStackTrace();
                                                if (httpURLConnection.getInputStream() != null) {
                                                }
                                                if (httpURLConnection.getErrorStream() != null) {
                                                }
                                                httpURLConnection.disconnect();
                                                randomAccessFile3 = randomAccessFile;
                                                if (channel != null) {
                                                }
                                                if (randomAccessFile3 != null) {
                                                }
                                                notificationManager2 = c2424g.f3560c;
                                                if (notificationManager2 == null) {
                                                }
                                                if (file.exists()) {
                                                }
                                                if (file2.renameTo(file)) {
                                                }
                                            } catch (Throwable th8) {
                                                th = th8;
                                                th = th;
                                                randomAccessFile = randomAccessFile3;
                                                if (httpURLConnection.getInputStream() != null) {
                                                }
                                                if (httpURLConnection.getErrorStream() != null) {
                                                }
                                                httpURLConnection.disconnect();
                                                throw th;
                                            }
                                            try {
                                                c2424g.m1631a(c2424g.f3563f, "", (int) ((length + ((long) i8)) / 1024), (int) (j3 / 1024), 1, null, true);
                                                inputStream = inputStream2;
                                                i = 200;
                                                i6 = i3;
                                                j = 0;
                                                j4 = jCurrentTimeMillis2;
                                                httpURLConnectionMo1353a = httpURLConnection;
                                                bArr = bArr2;
                                                i7 = i8;
                                                i5 = 0;
                                            } catch (Exception e11) {
                                                e = e11;
                                                randomAccessFile = randomAccessFile3;
                                                e.printStackTrace();
                                                if (httpURLConnection.getInputStream() != null) {
                                                }
                                                if (httpURLConnection.getErrorStream() != null) {
                                                }
                                                httpURLConnection.disconnect();
                                                randomAccessFile3 = randomAccessFile;
                                                if (channel != null) {
                                                }
                                                if (randomAccessFile3 != null) {
                                                }
                                                notificationManager2 = c2424g.f3560c;
                                                if (notificationManager2 == null) {
                                                }
                                                if (file.exists()) {
                                                }
                                                if (file2.renameTo(file)) {
                                                }
                                            } catch (Throwable th9) {
                                                th = th9;
                                                th = th;
                                                randomAccessFile = randomAccessFile3;
                                                if (httpURLConnection.getInputStream() != null) {
                                                }
                                                if (httpURLConnection.getErrorStream() != null) {
                                                }
                                                httpURLConnection.disconnect();
                                                throw th;
                                            }
                                        } else {
                                            i6 = i3;
                                            j = 0;
                                            i7 = i8;
                                            i5 = 0;
                                        }
                                    }
                                    try {
                                        notificationManager = c2424g.f3560c;
                                        if (notificationManager != null) {
                                            notificationManager.cancel(1);
                                        }
                                        throw th;
                                    } catch (Exception e12) {
                                        C2168a.m1341c("DownloadWorker", "Failed in download(Exception). url: " + c2424g.f3559b.f3541a);
                                        e12.printStackTrace();
                                        c2424g.m1632a();
                                        NotificationManager notificationManager3 = c2424g.f3560c;
                                        if (notificationManager3 != null) {
                                            notificationManager3.cancel(1);
                                        }
                                    }
                                }
                                if (httpURLConnectionMo1353a.getInputStream() != null) {
                                    httpURLConnectionMo1353a.getInputStream().close();
                                }
                                if (httpURLConnectionMo1353a.getErrorStream() != null) {
                                    httpURLConnectionMo1353a.getErrorStream().close();
                                }
                                httpURLConnectionMo1353a.disconnect();
                            } catch (Exception e13) {
                                e = e13;
                                httpURLConnection = httpURLConnectionMo1353a;
                                randomAccessFile = randomAccessFile3;
                                e.printStackTrace();
                                if (httpURLConnection.getInputStream() != null) {
                                }
                                if (httpURLConnection.getErrorStream() != null) {
                                }
                                httpURLConnection.disconnect();
                                randomAccessFile3 = randomAccessFile;
                                if (channel != null) {
                                }
                                if (randomAccessFile3 != null) {
                                }
                                notificationManager2 = c2424g.f3560c;
                                if (notificationManager2 == null) {
                                }
                                if (file.exists()) {
                                }
                                if (file2.renameTo(file)) {
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                httpURLConnection = httpURLConnectionMo1353a;
                                th = th;
                                randomAccessFile = randomAccessFile3;
                                if (httpURLConnection.getInputStream() != null) {
                                }
                                if (httpURLConnection.getErrorStream() != null) {
                                }
                                httpURLConnection.disconnect();
                                throw th;
                            }
                        } catch (Exception e14) {
                            e = e14;
                            length = 0;
                            randomAccessFile = randomAccessFile2;
                            httpURLConnection = httpURLConnectionMo1353a;
                            e.printStackTrace();
                            if (httpURLConnection.getInputStream() != null) {
                            }
                            if (httpURLConnection.getErrorStream() != null) {
                            }
                            httpURLConnection.disconnect();
                            randomAccessFile3 = randomAccessFile;
                        } catch (Throwable th11) {
                            th = th11;
                            length = 0;
                            th = th;
                            randomAccessFile = randomAccessFile2;
                            httpURLConnection = httpURLConnectionMo1353a;
                            if (httpURLConnection.getInputStream() != null) {
                            }
                            if (httpURLConnection.getErrorStream() != null) {
                            }
                            httpURLConnection.disconnect();
                            throw th;
                        }
                        if (channel != null) {
                            try {
                                try {
                                    channel.close();
                                } catch (IOException unused5) {
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                notificationManager = c2424g.f3560c;
                                if (notificationManager != null) {
                                }
                                throw th;
                            }
                        }
                        if (randomAccessFile3 != null) {
                            try {
                                randomAccessFile3.close();
                            } catch (IOException unused6) {
                            }
                        }
                        notificationManager2 = c2424g.f3560c;
                        if (notificationManager2 == null) {
                            notificationManager2.cancel(1);
                        }
                        if (file.exists()) {
                            file.delete();
                        }
                        if (file2.renameTo(file)) {
                            C2168a.m1341c("DownloadWorker", "Failed in download(Rename). url: " + c2424g.f3559b.f3541a);
                            c2424g.m1632a();
                        } else {
                            C2168a.m1342d("Download OK. " + c2424g.f3559b.f3541a + " to " + c2424g.f3559b.f3542b);
                            C2418a c2418a4 = c2424g.f3559b;
                            if (c2418a4.f3552l) {
                                C2168a.m1336a(DownloadInfo.TAG, "Report dn_succ reported abandon(reported)");
                            } else {
                                c2418a4.f3552l = true;
                                C2283b.m1456a(c2418a4.f3546f, new C2295i(c2418a4.f3549i));
                                C2168a.m1336a(DownloadInfo.TAG, "onDownloaded: 下载完成");
                            }
                            c2424g.m1634b();
                        }
                    } else {
                        j = 0;
                        if (responseCode == 206) {
                            randomAccessFile = new RandomAccessFile(file2, "rw");
                            try {
                                channel = randomAccessFile.getChannel();
                                length = file2.length();
                                channel.position(responseCode == 200 ? 0L : length);
                                headerField = httpURLConnectionMo1353a.getHeaderField("content-range");
                            } catch (Exception e15) {
                                e = e15;
                                randomAccessFile2 = randomAccessFile;
                                randomAccessFile = randomAccessFile2;
                                httpURLConnection = httpURLConnectionMo1353a;
                                e.printStackTrace();
                                if (httpURLConnection.getInputStream() != null) {
                                }
                                if (httpURLConnection.getErrorStream() != null) {
                                }
                                httpURLConnection.disconnect();
                                randomAccessFile3 = randomAccessFile;
                                if (channel != null) {
                                }
                                if (randomAccessFile3 != null) {
                                }
                                notificationManager2 = c2424g.f3560c;
                                if (notificationManager2 == null) {
                                }
                                if (file.exists()) {
                                }
                                if (file2.renameTo(file)) {
                                }
                            } catch (Throwable th13) {
                                th = th13;
                                randomAccessFile2 = randomAccessFile;
                                th = th;
                                randomAccessFile = randomAccessFile2;
                                httpURLConnection = httpURLConnectionMo1353a;
                                if (httpURLConnection.getInputStream() != null) {
                                }
                                if (httpURLConnection.getErrorStream() != null) {
                                }
                                httpURLConnection.disconnect();
                                throw th;
                            }
                            if (headerField != null) {
                                try {
                                    try {
                                        j2 = Long.parseLong(headerField.substring(headerField.lastIndexOf(47) + 1).trim());
                                        randomAccessFile2 = randomAccessFile;
                                        randomAccessFile3 = randomAccessFile2;
                                        j3 = j2;
                                    } catch (NumberFormatException unused7) {
                                        randomAccessFile3 = randomAccessFile;
                                        j3 = -1;
                                    }
                                    inputStream = httpURLConnectionMo1353a.getInputStream();
                                    bArr = new byte[16384];
                                    int i62 = 0;
                                    int i72 = 0;
                                    long j42 = j;
                                    while (true) {
                                        i2 = inputStream.read(bArr);
                                        if (i2 != -1) {
                                        }
                                        notificationManager = c2424g.f3560c;
                                        if (notificationManager != null) {
                                        }
                                        throw th;
                                    }
                                    if (httpURLConnectionMo1353a.getInputStream() != null) {
                                    }
                                    if (httpURLConnectionMo1353a.getErrorStream() != null) {
                                    }
                                    httpURLConnectionMo1353a.disconnect();
                                } catch (Exception e16) {
                                    e = e16;
                                    httpURLConnection = httpURLConnectionMo1353a;
                                    e.printStackTrace();
                                    if (httpURLConnection.getInputStream() != null) {
                                    }
                                    if (httpURLConnection.getErrorStream() != null) {
                                    }
                                    httpURLConnection.disconnect();
                                    randomAccessFile3 = randomAccessFile;
                                } catch (Throwable th14) {
                                    th = th14;
                                    httpURLConnection = httpURLConnectionMo1353a;
                                    if (httpURLConnection.getInputStream() != null) {
                                    }
                                    if (httpURLConnection.getErrorStream() != null) {
                                    }
                                    httpURLConnection.disconnect();
                                    throw th;
                                }
                                if (channel != null) {
                                }
                                if (randomAccessFile3 != null) {
                                }
                                notificationManager2 = c2424g.f3560c;
                                if (notificationManager2 == null) {
                                }
                                if (file.exists()) {
                                }
                                if (file2.renameTo(file)) {
                                }
                            }
                            randomAccessFile3 = randomAccessFile;
                            j3 = -1;
                            inputStream = httpURLConnectionMo1353a.getInputStream();
                            bArr = new byte[16384];
                            int i622 = 0;
                            int i722 = 0;
                            long j422 = j;
                            while (true) {
                                i2 = inputStream.read(bArr);
                                if (i2 != -1) {
                                }
                                notificationManager = c2424g.f3560c;
                                if (notificationManager != null) {
                                }
                                throw th;
                            }
                            if (httpURLConnectionMo1353a.getInputStream() != null) {
                            }
                            if (httpURLConnectionMo1353a.getErrorStream() != null) {
                            }
                            httpURLConnectionMo1353a.disconnect();
                            if (channel != null) {
                            }
                            if (randomAccessFile3 != null) {
                            }
                            notificationManager2 = c2424g.f3560c;
                            if (notificationManager2 == null) {
                            }
                            if (file.exists()) {
                            }
                            if (file2.renameTo(file)) {
                            }
                        } else {
                            C2168a.m1341c("DownloadWorker", "Failed in download(Response code). url: " + c2424g.f3559b.f3541a + "; code: " + responseCode);
                            c2424g.m1632a();
                            try {
                                NotificationManager notificationManager4 = c2424g.f3560c;
                                if (notificationManager4 != null) {
                                    notificationManager4.cancel(1);
                                }
                                inputStream = httpURLConnectionMo1353a.getInputStream();
                                bArr = new byte[16384];
                                int i6222 = 0;
                                int i7222 = 0;
                                long j4222 = j;
                                while (true) {
                                    i2 = inputStream.read(bArr);
                                    if (i2 != -1) {
                                    }
                                    notificationManager = c2424g.f3560c;
                                    if (notificationManager != null) {
                                    }
                                    throw th;
                                }
                                if (httpURLConnectionMo1353a.getInputStream() != null) {
                                }
                                if (httpURLConnectionMo1353a.getErrorStream() != null) {
                                }
                                httpURLConnectionMo1353a.disconnect();
                            } catch (Exception e17) {
                                e = e17;
                                httpURLConnection = httpURLConnectionMo1353a;
                                randomAccessFile = randomAccessFile3;
                                e.printStackTrace();
                                if (httpURLConnection.getInputStream() != null) {
                                }
                                if (httpURLConnection.getErrorStream() != null) {
                                }
                                httpURLConnection.disconnect();
                                randomAccessFile3 = randomAccessFile;
                                if (channel != null) {
                                }
                                if (randomAccessFile3 != null) {
                                }
                                notificationManager2 = c2424g.f3560c;
                                if (notificationManager2 == null) {
                                }
                                if (file.exists()) {
                                }
                                if (file2.renameTo(file)) {
                                }
                            } catch (Throwable th15) {
                                th = th15;
                                httpURLConnection = httpURLConnectionMo1353a;
                                th = th;
                                randomAccessFile = randomAccessFile3;
                                if (httpURLConnection.getInputStream() != null) {
                                }
                                if (httpURLConnection.getErrorStream() != null) {
                                }
                                httpURLConnection.disconnect();
                                throw th;
                            }
                            if (channel != null) {
                            }
                            if (randomAccessFile3 != null) {
                            }
                            notificationManager2 = c2424g.f3560c;
                            if (notificationManager2 == null) {
                            }
                            if (file.exists()) {
                            }
                            if (file2.renameTo(file)) {
                            }
                        }
                    }
                }
            }
        }
        super.handleMessage(message);
    }
}
