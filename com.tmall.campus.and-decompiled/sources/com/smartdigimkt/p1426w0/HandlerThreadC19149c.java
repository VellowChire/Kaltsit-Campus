package com.smartdigimkt.p1426w0;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.smartdigimkt.p1420v0.RunnableC19086f;

/* JADX INFO: renamed from: com.smartdigimkt.w0.c */
/* JADX INFO: loaded from: classes6.dex */
public final class HandlerThreadC19149c extends HandlerThread implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public RunnableC19086f f70505a;

    /* JADX INFO: renamed from: b */
    public Handler f70506b;

    /* JADX INFO: renamed from: c */
    public Error f70507c;

    /* JADX INFO: renamed from: d */
    public RuntimeException f70508d;

    /* JADX INFO: renamed from: e */
    public C19150d f70509e;

    public HandlerThreadC19149c() {
        super("dummySurface");
    }

    /* JADX INFO: renamed from: a */
    public final C19150d m78086a(int i) {
        boolean z;
        start();
        Handler handler = new Handler(getLooper(), this);
        this.f70506b = handler;
        this.f70505a = new RunnableC19086f(handler);
        synchronized (this) {
            z = false;
            this.f70506b.obtainMessage(1, i, 0).sendToTarget();
            while (this.f70509e == null && this.f70508d == null && this.f70507c == null) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = this.f70508d;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = this.f70507c;
        if (error != null) {
            throw error;
        }
        C19150d c19150d = this.f70509e;
        c19150d.getClass();
        return c19150d;
    }

    /* JADX INFO: renamed from: b */
    public final void m78087b(int i) {
        this.f70505a.getClass();
        this.f70505a.m77999a(i);
        this.f70509e = new C19150d(this, this.f70505a.m78000b());
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        try {
            if (i != 1) {
                if (i != 2) {
                    return true;
                }
                try {
                    this.f70505a.getClass();
                    this.f70505a.m78001c();
                } finally {
                    try {
                    } finally {
                    }
                }
                return true;
            }
            try {
                m78087b(message.arg1);
                synchronized (this) {
                    notify();
                }
            } catch (Error e) {
                Log.e("DummySurface", "Failed to initialize dummy surface", e);
                this.f70507c = e;
                synchronized (this) {
                    notify();
                }
            } catch (RuntimeException e2) {
                Log.e("DummySurface", "Failed to initialize dummy surface", e2);
                this.f70508d = e2;
                synchronized (this) {
                    notify();
                }
            }
            return true;
        } catch (Throwable th) {
            synchronized (this) {
                notify();
                throw th;
            }
        }
    }
}
