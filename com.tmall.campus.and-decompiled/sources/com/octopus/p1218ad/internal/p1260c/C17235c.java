package com.octopus.p1218ad.internal.p1260c;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.taobao.android.sopatch.common.Constants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: renamed from: com.octopus.ad.internal.c.c */
/* JADX INFO: compiled from: DownloadFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17235c {

    /* JADX INFO: renamed from: com.octopus.ad.internal.c.c$a */
    /* JADX INFO: compiled from: DownloadFactory.java */
    public interface a {
        @UiThread
        /* JADX INFO: renamed from: a */
        void mo75057a();

        @UiThread
        /* JADX INFO: renamed from: a */
        void mo75058a(b bVar);

        @UiThread
        /* JADX INFO: renamed from: a */
        void mo75059a(d dVar);
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.c.c$b */
    /* JADX INFO: compiled from: DownloadFactory.java */
    public interface b {
        @UiThread
        /* JADX INFO: renamed from: a */
        void mo73440a(int i);

        @UiThread
        /* JADX INFO: renamed from: a */
        void mo73441a(long j, long j2);

        @WorkerThread
        /* JADX INFO: renamed from: a */
        boolean mo73442a(File file);

        @UiThread
        /* JADX INFO: renamed from: b */
        void mo73443b(File file);
    }

    /* JADX INFO: renamed from: a */
    public static a m75056a() {
        return new c();
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.c.c$d */
    /* JADX INFO: compiled from: DownloadFactory.java */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public volatile boolean f63715a;

        /* JADX INFO: renamed from: b */
        public volatile boolean f63716b;

        /* JADX INFO: renamed from: c */
        public volatile boolean f63717c;

        /* JADX INFO: renamed from: d */
        private String f63718d;

        /* JADX INFO: renamed from: e */
        private String f63719e;

        /* JADX INFO: renamed from: f */
        private String f63720f;

        /* JADX INFO: renamed from: g */
        private volatile long f63721g;

        /* JADX INFO: renamed from: h */
        private volatile long f63722h;

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ long m75069c(d dVar, long j) {
            long j2 = dVar.f63722h + j;
            dVar.f63722h = j2;
            return j2;
        }

        public d(String str, String str2, String str3) {
            this.f63718d = str;
            this.f63719e = str2;
            this.f63720f = str3;
            m75073a();
        }

        /* JADX INFO: renamed from: a */
        public void m75073a() {
            this.f63721g = 0L;
            this.f63722h = 0L;
            this.f63716b = false;
            this.f63717c = false;
            this.f63715a = false;
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.c.c$c */
    /* JADX INFO: compiled from: DownloadFactory.java */
    public static final class c implements a, Runnable {

        /* JADX INFO: renamed from: a */
        @Nullable
        private HandlerThread f63703a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private b f63704b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private Handler f63705c;

        /* JADX INFO: renamed from: d */
        private Handler f63706d = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: e */
        private d f63707e;

        public c() {
            HandlerThread handlerThread = new HandlerThread(Constants.Stage.DOWNLOAD);
            this.f63703a = handlerThread;
            handlerThread.start();
            this.f63705c = new Handler(this.f63703a.getLooper());
        }

        @Override // com.octopus.p1218ad.internal.p1260c.C17235c.a
        /* JADX INFO: renamed from: a */
        public void mo75058a(b bVar) {
            this.f63704b = bVar;
        }

        @Override // com.octopus.p1218ad.internal.p1260c.C17235c.a
        /* JADX INFO: renamed from: a */
        public void mo75059a(d dVar) {
            if (dVar.f63715a) {
                throw new IllegalArgumentException("Invalid request,it's downloading");
            }
            d dVar2 = this.f63707e;
            if (dVar2 != null && !dVar.equals(dVar2)) {
                this.f63707e.f63716b = true;
            }
            this.f63707e = dVar;
            dVar.m75073a();
            Handler handler = this.f63705c;
            if (handler != null) {
                handler.post(this);
            }
        }

        @Override // com.octopus.p1218ad.internal.p1260c.C17235c.a
        /* JADX INFO: renamed from: a */
        public void mo75057a() {
            HandlerThread handlerThread = this.f63703a;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            this.f63705c = null;
            this.f63703a = null;
            this.f63704b = null;
        }

        @Override // java.lang.Runnable
        @WorkerThread
        public void run() throws Throwable {
            HttpURLConnection httpURLConnection;
            InputStream inputStream;
            byte[] bArr;
            RandomAccessFile randomAccessFile;
            d dVar = this.f63707e;
            dVar.f63715a = true;
            File file = new File(dVar.f63719e);
            if (!file.exists() && !file.mkdirs()) {
                m75061a(3);
                return;
            }
            String str = dVar.f63719e + File.separator + dVar.f63720f;
            File file2 = new File(str);
            RandomAccessFile randomAccessFile2 = null;
            try {
                httpURLConnection = (HttpURLConnection) new URL(dVar.f63718d).openConnection();
                try {
                    if (dVar.f63722h != 0) {
                        httpURLConnection.setRequestProperty("Range", "bytes=" + dVar.f63722h + "-");
                    }
                    httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200 || responseCode == 206) {
                        String headerField = httpURLConnection.getHeaderField("Content-Disposition");
                        String contentType = httpURLConnection.getContentType();
                        long contentLengthLong = httpURLConnection.getContentLengthLong();
                        if (responseCode == 200) {
                            dVar.f63722h = 0L;
                            dVar.f63721g = contentLengthLong;
                        }
                        C17177f.m74449a(Constants.Stage.DOWNLOAD, headerField + contentType);
                        inputStream = httpURLConnection.getInputStream();
                        try {
                            try {
                                bArr = new byte[8192];
                                randomAccessFile = new RandomAccessFile(str, "rw");
                            } catch (Exception e) {
                                e = e;
                            }
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            randomAccessFile.seek(dVar.f63722h);
                            int i = 0;
                            while (true) {
                                int i2 = inputStream.read(bArr);
                                if (i2 != -1) {
                                    i++;
                                    randomAccessFile.write(bArr, 0, i2);
                                    d.m75069c(dVar, i2);
                                    if (i % 64 == 0) {
                                        if (dVar.f63716b) {
                                            dVar.f63715a = false;
                                            m75061a(1);
                                            try {
                                                randomAccessFile.getFD().sync();
                                            } catch (IOException unused) {
                                            }
                                            try {
                                                randomAccessFile.close();
                                            } catch (IOException unused2) {
                                            }
                                            try {
                                                inputStream.close();
                                            } catch (IOException unused3) {
                                            }
                                            httpURLConnection.disconnect();
                                            return;
                                        }
                                        if (dVar.f63717c) {
                                            dVar.f63715a = false;
                                            m75061a(6);
                                            try {
                                                randomAccessFile.getFD().sync();
                                            } catch (IOException unused4) {
                                            }
                                            try {
                                                randomAccessFile.close();
                                            } catch (IOException unused5) {
                                            }
                                            try {
                                                inputStream.close();
                                            } catch (IOException unused6) {
                                            }
                                            httpURLConnection.disconnect();
                                            return;
                                        }
                                        if (i % 16 == 0) {
                                            m75062a(dVar.f63722h, dVar.f63721g);
                                        }
                                    }
                                } else {
                                    randomAccessFile.getFD().sync();
                                    if (m75063a(file2)) {
                                        dVar.f63715a = false;
                                        m75064b(file2);
                                    } else {
                                        dVar.f63715a = false;
                                        m75061a(4);
                                    }
                                    randomAccessFile2 = randomAccessFile;
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            randomAccessFile2 = randomAccessFile;
                            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                            dVar.f63715a = false;
                            m75061a(5);
                            if (randomAccessFile2 != null) {
                                try {
                                    randomAccessFile2.getFD().sync();
                                } catch (IOException unused7) {
                                }
                            }
                            if (randomAccessFile2 != null) {
                                try {
                                    randomAccessFile2.close();
                                } catch (IOException unused8) {
                                }
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException unused9) {
                                }
                            }
                            if (httpURLConnection == null) {
                                return;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            randomAccessFile2 = randomAccessFile;
                            if (randomAccessFile2 != null) {
                                try {
                                    randomAccessFile2.getFD().sync();
                                } catch (IOException unused10) {
                                }
                            }
                            if (randomAccessFile2 != null) {
                                try {
                                    randomAccessFile2.close();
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
                                throw th;
                            }
                            httpURLConnection.disconnect();
                            throw th;
                        }
                    } else {
                        dVar.f63715a = false;
                        m75061a(2);
                        inputStream = null;
                    }
                    if (randomAccessFile2 != null) {
                        try {
                            randomAccessFile2.getFD().sync();
                        } catch (IOException unused13) {
                        }
                    }
                    if (randomAccessFile2 != null) {
                        try {
                            randomAccessFile2.close();
                        } catch (IOException unused14) {
                        }
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused15) {
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    inputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    inputStream = null;
                }
            } catch (Exception e4) {
                e = e4;
                httpURLConnection = null;
                inputStream = null;
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = null;
                inputStream = null;
            }
            httpURLConnection.disconnect();
        }

        /* JADX INFO: renamed from: a */
        private void m75062a(final long j, final long j2) {
            this.f63706d.post(new Runnable() { // from class: com.octopus.ad.internal.c.c.c.1
                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.f63704b != null) {
                        c.this.f63704b.mo73441a(j, j2);
                    }
                }
            });
        }

        /* JADX INFO: renamed from: a */
        private boolean m75063a(File file) {
            b bVar = this.f63704b;
            return bVar != null && bVar.mo73442a(file);
        }

        /* JADX INFO: renamed from: b */
        private void m75064b(final File file) {
            this.f63706d.post(new Runnable() { // from class: com.octopus.ad.internal.c.c.c.2
                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.f63704b != null) {
                        c.this.f63704b.mo73443b(file);
                    }
                }
            });
        }

        /* JADX INFO: renamed from: a */
        private void m75061a(final int i) {
            this.f63706d.post(new Runnable() { // from class: com.octopus.ad.internal.c.c.c.3
                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.f63704b != null) {
                        c.this.f63704b.mo73440a(i);
                    }
                }
            });
        }
    }
}
