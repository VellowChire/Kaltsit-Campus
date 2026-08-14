package com.beizi.fusion;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: renamed from: com.beizi.fusion.bl */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6093bl {

    /* JADX INFO: renamed from: a */
    private final long f23266a;

    /* JADX INFO: renamed from: b */
    private final long f23267b;

    /* JADX INFO: renamed from: c */
    private long f23268c;

    /* JADX INFO: renamed from: d */
    private long f23269d;

    /* JADX INFO: renamed from: e */
    private long f23270e;

    /* JADX INFO: renamed from: f */
    private boolean f23271f = false;

    /* JADX INFO: renamed from: g */
    private boolean f23272g = false;

    /* JADX INFO: renamed from: h */
    private boolean f23273h = false;

    /* JADX INFO: renamed from: i */
    private final Handler f23274i = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.beizi.fusion.bl$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            long j;
            synchronized (AbstractC6093bl.this) {
                try {
                    if (AbstractC6093bl.this.f23272g) {
                        return;
                    }
                    if (AbstractC6093bl.this.f23271f) {
                        return;
                    }
                    long jElapsedRealtime = (AbstractC6093bl.this.f23268c + AbstractC6093bl.this.f23270e) - SystemClock.elapsedRealtime();
                    long j2 = 0;
                    if (jElapsedRealtime <= 0) {
                        AbstractC6093bl.this.f23273h = false;
                        AbstractC6093bl.this.f23270e = 0L;
                        AbstractC6093bl.this.mo19591d();
                    } else {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        AbstractC6093bl.this.mo19589a(jElapsedRealtime);
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        if (jElapsedRealtime < AbstractC6093bl.this.f23267b) {
                            j = jElapsedRealtime - jElapsedRealtime3;
                            if (j < 0) {
                            }
                            sendMessageDelayed(obtainMessage(1), j2);
                        } else {
                            j = AbstractC6093bl.this.f23267b - jElapsedRealtime3;
                            while (j < 0) {
                                j += AbstractC6093bl.this.f23267b;
                            }
                        }
                        j2 = j;
                        sendMessageDelayed(obtainMessage(1), j2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public AbstractC6093bl(long j, long j2) {
        this.f23266a = j;
        this.f23267b = j2;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo19589a(long j);

    /* JADX INFO: renamed from: c */
    public abstract void mo19590c();

    /* JADX INFO: renamed from: d */
    public abstract void mo19591d();

    /* JADX INFO: renamed from: f */
    public final synchronized void m20237f() {
        if (this.f23271f) {
            this.f23271f = false;
            this.f23270e = (SystemClock.elapsedRealtime() - this.f23269d) + this.f23270e;
            Handler handler = this.f23274i;
            handler.sendMessage(handler.obtainMessage(1));
        }
    }

    /* JADX INFO: renamed from: g */
    public final synchronized AbstractC6093bl m20238g() {
        this.f23270e = 0L;
        if (this.f23273h) {
            return this;
        }
        this.f23272g = false;
        this.f23273h = true;
        if (this.f23266a <= 0) {
            this.f23273h = false;
            mo19591d();
            return this;
        }
        this.f23268c = SystemClock.elapsedRealtime() + this.f23266a;
        Handler handler = this.f23274i;
        handler.sendMessage(handler.obtainMessage(1));
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m20235b() {
        return this.f23273h;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m20236e() {
        if (this.f23273h) {
            this.f23271f = true;
            this.f23269d = SystemClock.elapsedRealtime();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m20234a() {
        this.f23272g = true;
        this.f23274i.removeMessages(1);
        mo19590c();
    }
}
