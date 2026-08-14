package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.util.Log;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.h */
/* JADX INFO: loaded from: classes7.dex */
public class C23317h {

    /* JADX INFO: renamed from: a */
    private Process f72848a;

    /* JADX INFO: renamed from: b */
    private BufferedReader f72849b;

    /* JADX INFO: renamed from: c */
    private BufferedReader f72850c;

    /* JADX INFO: renamed from: d */
    private DataOutputStream f72851d;

    /* JADX INFO: renamed from: e */
    private boolean f72852e;

    /* JADX INFO: renamed from: f */
    private boolean f72853f;

    /* JADX INFO: renamed from: g */
    ReadWriteLock f72854g;

    /* JADX INFO: renamed from: h */
    private StringBuffer f72855h;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.h$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f72856a;

        public a(int i) {
            this.f72856a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(this.f72856a);
            } catch (Throwable unused) {
            }
            try {
                C23317h.this.f72848a.exitValue();
            } catch (Throwable unused2) {
                Log.i("auto", "take maxTime,forced to destroy process");
                C23317h.this.f72848a.destroy();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.h$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StringBuilder sb;
            Lock lockWriteLock = C23317h.this.f72854g.writeLock();
            while (true) {
                try {
                    String line = C23317h.this.f72849b.readLine();
                    if (line == null) {
                        try {
                            C23317h.this.f72849b.close();
                            return;
                        } catch (Throwable th) {
                            th = th;
                            sb = new StringBuilder();
                            sb.append("close InputStream exception:");
                            sb.append(th.toString());
                            Log.i("auto", sb.toString());
                            return;
                        }
                    }
                    lockWriteLock.lock();
                    C23317h.this.f72855h.append(line + "\n");
                    lockWriteLock.unlock();
                } catch (Throwable th2) {
                    try {
                        Log.i("auto", "read InputStream exception:" + th2.toString());
                        try {
                            C23317h.this.f72849b.close();
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            sb = new StringBuilder();
                            sb.append("close InputStream exception:");
                            sb.append(th.toString());
                            Log.i("auto", sb.toString());
                            return;
                        }
                    } catch (Throwable th4) {
                        try {
                            C23317h.this.f72849b.close();
                        } catch (Throwable th5) {
                            Log.i("auto", "close InputStream exception:" + th5.toString());
                        }
                        throw th4;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.h$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StringBuilder sb;
            Lock lockWriteLock = C23317h.this.f72854g.writeLock();
            while (true) {
                try {
                    String line = C23317h.this.f72850c.readLine();
                    if (line == null) {
                        try {
                            C23317h.this.f72850c.close();
                            return;
                        } catch (Throwable th) {
                            th = th;
                            sb = new StringBuilder();
                            sb.append("read ErrorStream exception:");
                            sb.append(th.toString());
                            Log.i("auto", sb.toString());
                            return;
                        }
                    }
                    lockWriteLock.lock();
                    C23317h.this.f72855h.append(line + "\n");
                    lockWriteLock.unlock();
                } catch (Throwable th2) {
                    try {
                        Log.i("auto", "read ErrorStream exception:" + th2.toString());
                        try {
                            C23317h.this.f72850c.close();
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            sb = new StringBuilder();
                            sb.append("read ErrorStream exception:");
                            sb.append(th.toString());
                            Log.i("auto", sb.toString());
                            return;
                        }
                    } catch (Throwable th4) {
                        try {
                            C23317h.this.f72850c.close();
                        } catch (Throwable th5) {
                            Log.i("auto", "read ErrorStream exception:" + th5.toString());
                        }
                        throw th4;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.h$d */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Thread f72860a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Thread f72861b;

        public d(Thread thread, Thread thread2) {
            this.f72860a = thread;
            this.f72861b = thread2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f72860a.join();
                this.f72861b.join();
                C23317h.this.f72848a.waitFor();
            } catch (Throwable unused) {
            }
            C23317h.this.f72853f = false;
            Log.i("auto", "run command process end");
        }
    }

    public C23317h() {
        this.f72853f = false;
        this.f72854g = new ReentrantReadWriteLock();
        this.f72855h = new StringBuffer();
        this.f72852e = true;
    }

    public C23317h(boolean z) {
        this.f72853f = false;
        this.f72854g = new ReentrantReadWriteLock();
        this.f72855h = new StringBuffer();
        this.f72852e = z;
    }

    /* JADX INFO: renamed from: a */
    public C23317h m80091a(String str, int i) {
        Log.i("auto", "run command:" + str + ",maxtime:" + i);
        if (str != null && str.length() != 0) {
            try {
                this.f72848a = Runtime.getRuntime().exec("sh");
                this.f72853f = true;
                this.f72849b = new BufferedReader(new InputStreamReader(this.f72848a.getInputStream()));
                this.f72850c = new BufferedReader(new InputStreamReader(this.f72848a.getErrorStream()));
                DataOutputStream dataOutputStream = new DataOutputStream(this.f72848a.getOutputStream());
                this.f72851d = dataOutputStream;
                try {
                    dataOutputStream.write(str.getBytes());
                    this.f72851d.writeBytes("\n");
                    this.f72851d.flush();
                    this.f72851d.writeBytes("exit\n");
                    this.f72851d.flush();
                    this.f72851d.close();
                    if (i > 0) {
                        new Thread(new a(i)).start();
                    }
                    Thread thread = new Thread(new b());
                    thread.start();
                    Thread thread2 = new Thread(new c());
                    thread2.start();
                    Thread thread3 = new Thread(new d(thread, thread2));
                    thread3.start();
                    if (this.f72852e) {
                        thread3.join();
                    }
                } catch (Throwable th) {
                    Log.i("auto", "run command process exception:" + th.toString());
                }
            } catch (Throwable unused) {
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m80092a() {
        Lock lock = this.f72854g.readLock();
        lock.lock();
        try {
            return new String(this.f72855h);
        } finally {
            lock.unlock();
        }
    }
}
