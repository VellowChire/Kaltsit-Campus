package com.ubixnow.ooooo;

import android.util.Log;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: ExeCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public class oO0O0OoO {
    private Process OooO00o;
    private BufferedReader OooO0O0;
    private BufferedReader OooO0OO;
    private DataOutputStream OooO0Oo;
    private boolean OooO0o;
    private boolean OooO0o0;
    public ReadWriteLock OooO0oO;
    private StringBuffer OooO0oo;

    /* JADX INFO: compiled from: ExeCommand.java */
    public class OooO00o implements Runnable {
        public final /* synthetic */ int OooO00o;

        public OooO00o(int i) {
            this.OooO00o = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(this.OooO00o);
            } catch (Throwable unused) {
            }
            try {
                oO0O0OoO.this.OooO00o.exitValue();
            } catch (Throwable unused2) {
                Log.i("auto", "take maxTime,forced to destroy process");
                oO0O0OoO.this.OooO00o.destroy();
            }
        }
    }

    /* JADX INFO: compiled from: ExeCommand.java */
    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Lock lockWriteLock = oO0O0OoO.this.OooO0oO.writeLock();
            while (true) {
                try {
                    String line = oO0O0OoO.this.OooO0O0.readLine();
                    if (line == null) {
                        try {
                            oO0O0OoO.this.OooO0O0.close();
                            return;
                        } catch (Throwable th) {
                            Log.i("auto", "close InputStream exception:" + th.toString());
                            return;
                        }
                    }
                    lockWriteLock.lock();
                    oO0O0OoO.this.OooO0oo.append(line + "\n");
                    lockWriteLock.unlock();
                } catch (Throwable th2) {
                    try {
                        Log.i("auto", "read InputStream exception:" + th2.toString());
                        try {
                            oO0O0OoO.this.OooO0O0.close();
                            return;
                        } catch (Throwable th3) {
                            Log.i("auto", "close InputStream exception:" + th3.toString());
                            return;
                        }
                    } catch (Throwable th4) {
                        try {
                            oO0O0OoO.this.OooO0O0.close();
                        } catch (Throwable th5) {
                            Log.i("auto", "close InputStream exception:" + th5.toString());
                        }
                        throw th4;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: ExeCommand.java */
    public class OooO0OO implements Runnable {
        public OooO0OO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Lock lockWriteLock = oO0O0OoO.this.OooO0oO.writeLock();
            while (true) {
                try {
                    String line = oO0O0OoO.this.OooO0OO.readLine();
                    if (line == null) {
                        try {
                            oO0O0OoO.this.OooO0OO.close();
                            return;
                        } catch (Throwable th) {
                            Log.i("auto", "read ErrorStream exception:" + th.toString());
                            return;
                        }
                    }
                    lockWriteLock.lock();
                    oO0O0OoO.this.OooO0oo.append(line + "\n");
                    lockWriteLock.unlock();
                } catch (Throwable th2) {
                    try {
                        Log.i("auto", "read ErrorStream exception:" + th2.toString());
                        try {
                            oO0O0OoO.this.OooO0OO.close();
                            return;
                        } catch (Throwable th3) {
                            Log.i("auto", "read ErrorStream exception:" + th3.toString());
                            return;
                        }
                    } catch (Throwable th4) {
                        try {
                            oO0O0OoO.this.OooO0OO.close();
                        } catch (Throwable th5) {
                            Log.i("auto", "read ErrorStream exception:" + th5.toString());
                        }
                        throw th4;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: ExeCommand.java */
    public class OooO0o implements Runnable {
        public final /* synthetic */ Thread OooO00o;
        public final /* synthetic */ Thread OooO0O0;

        public OooO0o(Thread thread, Thread thread2) {
            this.OooO00o = thread;
            this.OooO0O0 = thread2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.OooO00o.join();
                this.OooO0O0.join();
                oO0O0OoO.this.OooO00o.waitFor();
                oO0O0OoO.this.OooO0o = false;
                Log.i("auto", "run command process end");
            } catch (Throwable unused) {
                oO0O0OoO.this.OooO0o = false;
                Log.i("auto", "run command process end");
            }
        }
    }

    public oO0O0OoO(boolean z) {
        this.OooO0o = false;
        this.OooO0oO = new ReentrantReadWriteLock();
        this.OooO0oo = new StringBuffer();
        this.OooO0o0 = z;
    }

    public boolean OooO0O0() {
        return this.OooO0o;
    }

    public String OooO00o() {
        Lock lock = this.OooO0oO.readLock();
        lock.lock();
        try {
            return new String(this.OooO0oo);
        } finally {
            lock.unlock();
        }
    }

    public oO0O0OoO OooO00o(String str, int i) {
        Log.i("auto", "run command:" + str + ",maxtime:" + i);
        if (str != null && str.length() != 0) {
            try {
                this.OooO00o = Runtime.getRuntime().exec("sh");
                this.OooO0o = true;
                this.OooO0O0 = new BufferedReader(new InputStreamReader(this.OooO00o.getInputStream()));
                this.OooO0OO = new BufferedReader(new InputStreamReader(this.OooO00o.getErrorStream()));
                DataOutputStream dataOutputStream = new DataOutputStream(this.OooO00o.getOutputStream());
                this.OooO0Oo = dataOutputStream;
                try {
                    dataOutputStream.write(str.getBytes());
                    this.OooO0Oo.writeBytes("\n");
                    this.OooO0Oo.flush();
                    this.OooO0Oo.writeBytes("exit\n");
                    this.OooO0Oo.flush();
                    this.OooO0Oo.close();
                    if (i > 0) {
                        new Thread(new OooO00o(i)).start();
                    }
                    Thread thread = new Thread(new OooO0O0());
                    thread.start();
                    Thread thread2 = new Thread(new OooO0OO());
                    thread2.start();
                    Thread thread3 = new Thread(new OooO0o(thread, thread2));
                    thread3.start();
                    if (this.OooO0o0) {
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

    public oO0O0OoO() {
        this.OooO0o = false;
        this.OooO0oO = new ReentrantReadWriteLock();
        this.OooO0oo = new StringBuffer();
        this.OooO0o0 = true;
    }
}
