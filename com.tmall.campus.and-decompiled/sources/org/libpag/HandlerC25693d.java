package org.libpag;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: renamed from: org.libpag.d */
/* JADX INFO: loaded from: classes8.dex */
class HandlerC25693d extends Handler {

    /* JADX INFO: renamed from: org.libpag.d$a */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        private final b f78619a;

        /* JADX INFO: renamed from: b */
        private boolean f78620b;

        /* JADX INFO: renamed from: c */
        private boolean f78621c = false;

        public a(b bVar) {
            this.f78619a = bVar;
        }

        /* JADX INFO: renamed from: a */
        public boolean m86762a(Handler handler, long j) {
            if (!handler.post(this)) {
                return false;
            }
            synchronized (this) {
                if (j > 0) {
                    long jUptimeMillis = SystemClock.uptimeMillis() + j;
                    while (!this.f78620b) {
                        long jUptimeMillis2 = jUptimeMillis - SystemClock.uptimeMillis();
                        if (jUptimeMillis2 <= 0) {
                            this.f78621c = true;
                            return false;
                        }
                        try {
                            wait(jUptimeMillis2);
                        } catch (InterruptedException unused) {
                        }
                    }
                } else {
                    while (!this.f78620b) {
                        try {
                            wait();
                        } catch (InterruptedException unused2) {
                        }
                    }
                }
                return true;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f78619a.run();
                synchronized (this) {
                    this.f78620b = true;
                    notifyAll();
                    this.f78619a.mo86710a(this.f78621c);
                }
            } catch (Throwable th) {
                synchronized (this) {
                    this.f78620b = true;
                    notifyAll();
                    this.f78619a.mo86710a(this.f78621c);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: org.libpag.d$b */
    public interface b extends Runnable {
        /* JADX INFO: renamed from: a */
        void mo86710a(boolean z);
    }

    public HandlerC25693d(Looper looper) {
        super(looper);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m86761a(b bVar, long j) {
        if (bVar == null) {
            throw new IllegalArgumentException("runnable must not be null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("timeout must be non-negative");
        }
        if (Looper.myLooper() != getLooper()) {
            return new a(bVar).m86762a(this, j);
        }
        bVar.run();
        return true;
    }
}
