package com.beizi.fusion;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import com.taobao.android.sopatch.common.Constants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: renamed from: com.beizi.fusion.i7 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6275i7 {

    /* JADX INFO: renamed from: com.beizi.fusion.i7$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo22072a(b bVar);

        /* JADX INFO: renamed from: a */
        void mo22073a(d dVar);

        void destroy();
    }

    /* JADX INFO: renamed from: com.beizi.fusion.i7$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo18923a(int i);

        /* JADX INFO: renamed from: a */
        void mo18924a(long j, long j2);

        /* JADX INFO: renamed from: a */
        void mo18925a(File file);

        /* JADX INFO: renamed from: b */
        boolean mo18926b(File file);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.i7$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class c implements a, Runnable {

        /* JADX INFO: renamed from: a */
        private HandlerThread f24548a;

        /* JADX INFO: renamed from: b */
        private b f24549b;

        /* JADX INFO: renamed from: c */
        private Handler f24550c;

        /* JADX INFO: renamed from: d */
        private Handler f24551d = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: e */
        private d f24552e;

        /* JADX INFO: renamed from: com.beizi.fusion.i7$c$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ long f24553a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ long f24554b;

            public a(long j, long j2) {
                this.f24553a = j;
                this.f24554b = j2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.this.f24549b != null) {
                    c.this.f24549b.mo18924a(this.f24553a, this.f24554b);
                }
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.i7$c$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ File f24556a;

            public b(File file) {
                this.f24556a = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.this.f24549b != null) {
                    c.this.f24549b.mo18925a(this.f24556a);
                }
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.i7$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class RunnableC25933c implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f24558a;

            public RunnableC25933c(int i) {
                this.f24558a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.this.f24549b != null) {
                    c.this.f24549b.mo18923a(this.f24558a);
                }
            }
        }

        public c() {
            HandlerThread handlerThread = new HandlerThread(Constants.Stage.DOWNLOAD);
            this.f24548a = handlerThread;
            handlerThread.start();
            this.f24550c = new Handler(this.f24548a.getLooper());
        }

        /* JADX INFO: renamed from: b */
        private void m22078b(File file) {
            this.f24551d.post(new b(file));
        }

        @Override // com.beizi.fusion.AbstractC6275i7.a
        public void destroy() {
            HandlerThread handlerThread = this.f24548a;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            this.f24550c = null;
            this.f24548a = null;
        }

        /* JADX WARN: Removed duplicated region for block: B:119:0x01b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:125:0x01ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:132:0x01a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:160:? A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:96:0x01b5  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws Throwable {
            RandomAccessFile randomAccessFile;
            InputStream inputStream;
            HttpURLConnection httpURLConnection;
            RandomAccessFile randomAccessFile2;
            byte[] bArr;
            d dVar = this.f24552e;
            dVar.f24565f = true;
            File file = new File(dVar.f24561b);
            if (!file.exists() && !file.mkdirs()) {
                m22075a(3);
                return;
            }
            String str = dVar.f24561b + File.separator + dVar.f24562c;
            File file2 = new File(str);
            HttpURLConnection httpURLConnection2 = null;
            RandomAccessFile randomAccessFile3 = null;
            randomAccessFile = null;
            randomAccessFile = null;
            randomAccessFile = null;
            RandomAccessFile randomAccessFile4 = null;
            try {
                httpURLConnection = (HttpURLConnection) new URL(dVar.f24560a).openConnection();
            } catch (IOException e) {
                e = e;
                httpURLConnection = null;
                inputStream = null;
            } catch (Throwable th) {
                th = th;
                randomAccessFile = null;
                inputStream = null;
                randomAccessFile2 = randomAccessFile;
                httpURLConnection = httpURLConnection2;
                if (randomAccessFile2 != null) {
                }
                if (randomAccessFile2 != null) {
                }
                if (inputStream != null) {
                }
                if (httpURLConnection != null) {
                }
            }
            try {
                if (dVar.f24564e != 0) {
                    httpURLConnection.setRequestProperty("Range", "bytes=" + dVar.f24564e + "-");
                }
                httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode == 200 || responseCode == 206) {
                    String headerField = httpURLConnection.getHeaderField("Content-Disposition");
                    String contentType = httpURLConnection.getContentType();
                    long contentLengthLong = httpURLConnection.getContentLengthLong();
                    if (responseCode == 200) {
                        dVar.f24564e = 0L;
                        dVar.f24563d = contentLengthLong;
                    }
                    Log.d(Constants.Stage.DOWNLOAD, headerField + contentType);
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        try {
                            bArr = new byte[8192];
                            randomAccessFile2 = new RandomAccessFile(str, "rw");
                        } catch (IOException e2) {
                            e = e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        randomAccessFile = randomAccessFile4;
                        httpURLConnection2 = httpURLConnection;
                        randomAccessFile2 = randomAccessFile;
                        httpURLConnection = httpURLConnection2;
                        if (randomAccessFile2 != null) {
                            try {
                                randomAccessFile2.getFD().sync();
                            } catch (IOException unused) {
                            }
                        }
                        if (randomAccessFile2 != null) {
                            try {
                                randomAccessFile2.close();
                            } catch (IOException unused2) {
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (httpURLConnection != null) {
                            throw th;
                        }
                        httpURLConnection.disconnect();
                        throw th;
                    }
                    try {
                        randomAccessFile2.seek(dVar.f24564e);
                        int i = 0;
                        while (true) {
                            int i2 = inputStream.read(bArr);
                            if (i2 != -1) {
                                i++;
                                randomAccessFile2.write(bArr, 0, i2);
                                d.m22081b(dVar, i2);
                                if (i % 64 == 0) {
                                    if (dVar.f24566g) {
                                        dVar.f24565f = false;
                                        m22075a(1);
                                        try {
                                            randomAccessFile2.getFD().sync();
                                        } catch (IOException unused4) {
                                        }
                                        try {
                                            randomAccessFile2.close();
                                        } catch (IOException unused5) {
                                        }
                                        try {
                                            inputStream.close();
                                        } catch (IOException unused6) {
                                        }
                                        httpURLConnection.disconnect();
                                        return;
                                    }
                                    if (dVar.f24567h) {
                                        dVar.f24565f = false;
                                        m22075a(6);
                                        try {
                                            randomAccessFile2.getFD().sync();
                                        } catch (IOException unused7) {
                                        }
                                        try {
                                            randomAccessFile2.close();
                                        } catch (IOException unused8) {
                                        }
                                        try {
                                            inputStream.close();
                                        } catch (IOException unused9) {
                                        }
                                        httpURLConnection.disconnect();
                                        return;
                                    }
                                    if (i % 16 == 0) {
                                        m22076a(dVar.f24564e, dVar.f24563d);
                                    }
                                }
                            } else {
                                randomAccessFile2.getFD().sync();
                                if (m22077a(file2)) {
                                    dVar.f24565f = false;
                                    m22078b(file2);
                                } else {
                                    dVar.f24565f = false;
                                    m22075a(4);
                                }
                                randomAccessFile3 = randomAccessFile2;
                            }
                        }
                    } catch (IOException e3) {
                        e = e3;
                        randomAccessFile4 = randomAccessFile2;
                        e.printStackTrace();
                        dVar.f24565f = false;
                        m22075a(5);
                        if (randomAccessFile4 != null) {
                            try {
                                randomAccessFile4.getFD().sync();
                            } catch (IOException unused10) {
                            }
                        }
                        if (randomAccessFile4 != null) {
                            try {
                                randomAccessFile4.close();
                            } catch (IOException unused11) {
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused12) {
                            }
                        }
                        if (httpURLConnection == null) {
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (randomAccessFile2 != null) {
                        }
                        if (randomAccessFile2 != null) {
                        }
                        if (inputStream != null) {
                        }
                        if (httpURLConnection != null) {
                        }
                    }
                } else {
                    dVar.f24565f = false;
                    m22075a(2);
                    inputStream = null;
                }
                if (randomAccessFile3 != null) {
                    try {
                        randomAccessFile3.getFD().sync();
                    } catch (IOException unused13) {
                    }
                }
                if (randomAccessFile3 != null) {
                    try {
                        randomAccessFile3.close();
                    } catch (IOException unused14) {
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused15) {
                    }
                }
            } catch (IOException e4) {
                e = e4;
                inputStream = null;
            } catch (Throwable th4) {
                th = th4;
                randomAccessFile = null;
                inputStream = null;
                httpURLConnection2 = httpURLConnection;
                randomAccessFile2 = randomAccessFile;
                httpURLConnection = httpURLConnection2;
                if (randomAccessFile2 != null) {
                }
                if (randomAccessFile2 != null) {
                }
                if (inputStream != null) {
                }
                if (httpURLConnection != null) {
                }
            }
            httpURLConnection.disconnect();
        }

        @Override // com.beizi.fusion.AbstractC6275i7.a
        /* JADX INFO: renamed from: a */
        public void mo22072a(b bVar) {
            this.f24549b = bVar;
        }

        @Override // com.beizi.fusion.AbstractC6275i7.a
        /* JADX INFO: renamed from: a */
        public void mo22073a(d dVar) {
            if (!dVar.f24565f) {
                d dVar2 = this.f24552e;
                if (dVar2 != null && !dVar.equals(dVar2)) {
                    this.f24552e.f24566g = true;
                }
                this.f24552e = dVar;
                dVar.m22087a();
                Handler handler = this.f24550c;
                if (handler != null) {
                    handler.post(this);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("Invalid request,it's downloading");
        }

        /* JADX INFO: renamed from: a */
        private void m22076a(long j, long j2) {
            this.f24551d.post(new a(j, j2));
        }

        /* JADX INFO: renamed from: a */
        private boolean m22077a(File file) {
            b bVar = this.f24549b;
            return bVar != null && bVar.mo18926b(file);
        }

        /* JADX INFO: renamed from: a */
        private void m22075a(int i) {
            this.f24551d.post(new RunnableC25933c(i));
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.i7$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class d {

        /* JADX INFO: renamed from: a */
        private String f24560a;

        /* JADX INFO: renamed from: b */
        private String f24561b;

        /* JADX INFO: renamed from: c */
        private String f24562c;

        /* JADX INFO: renamed from: d */
        private volatile long f24563d;

        /* JADX INFO: renamed from: e */
        private volatile long f24564e;

        /* JADX INFO: renamed from: f */
        public volatile boolean f24565f;

        /* JADX INFO: renamed from: g */
        public volatile boolean f24566g;

        /* JADX INFO: renamed from: h */
        public volatile boolean f24567h;

        public d(String str, String str2, String str3) {
            this.f24560a = str;
            this.f24561b = str2;
            this.f24562c = str3;
            m22087a();
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ long m22081b(d dVar, long j) {
            long j2 = dVar.f24564e + j;
            dVar.f24564e = j2;
            return j2;
        }

        /* JADX INFO: renamed from: a */
        public void m22087a() {
            this.f24563d = 0L;
            this.f24564e = 0L;
            this.f24566g = false;
            this.f24567h = false;
            this.f24565f = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static a m22071a() {
        return new c();
    }
}
