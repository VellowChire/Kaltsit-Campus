package com.vivo.push;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.vivo.push.util.C24077o;

/* JADX INFO: renamed from: com.vivo.push.q */
/* JADX INFO: compiled from: Worker.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC24059q {

    /* JADX INFO: renamed from: a */
    protected Context f75779a;

    /* JADX INFO: renamed from: b */
    protected Handler f75780b;

    /* JADX INFO: renamed from: c */
    private final Object f75781c = new Object();

    /* JADX INFO: renamed from: b */
    public abstract void mo83572b(Message message);

    public AbstractC24059q() {
        HandlerThread handlerThread = new HandlerThread(getClass().getSimpleName(), 1);
        handlerThread.start();
        this.f75780b = new a(handlerThread.getLooper());
    }

    /* JADX INFO: renamed from: a */
    public final void m83570a(Context context) {
        this.f75779a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m83571a(Message message) {
        synchronized (this.f75781c) {
            try {
                Handler handler = this.f75780b;
                if (handler == null) {
                    String str = "Dead worker dropping a message: " + message.what;
                    C24077o.m83646e(getClass().getSimpleName(), str + " (Thread " + Thread.currentThread().getId() + ")");
                } else {
                    handler.sendMessage(message);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.vivo.push.q$a */
    /* JADX INFO: compiled from: Worker.java */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            AbstractC24059q.this.mo83572b(message);
        }
    }
}
