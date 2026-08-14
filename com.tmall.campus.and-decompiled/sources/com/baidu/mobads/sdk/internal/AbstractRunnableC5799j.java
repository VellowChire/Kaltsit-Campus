package com.baidu.mobads.sdk.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.j */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRunnableC5799j<T> implements Runnable {

    /* JADX INFO: renamed from: b */
    private static final String f21639b = "BaseTask";

    /* JADX INFO: renamed from: c */
    private static final int f21640c = 1;

    /* JADX INFO: renamed from: d */
    private static final int f21641d = 2;

    /* JADX INFO: renamed from: e */
    private static final int f21642e = 3;

    /* JADX INFO: renamed from: j */
    private static b f21643j;

    /* JADX INFO: renamed from: a */
    protected Future<T> f21644a;

    /* JADX INFO: renamed from: f */
    private String f21645f;

    /* JADX INFO: renamed from: g */
    private long f21646g;

    /* JADX INFO: renamed from: h */
    private long f21647h;

    /* JADX INFO: renamed from: i */
    private long f21648i;

    /* JADX INFO: renamed from: a */
    public void m18567a(T t) {
    }

    /* JADX INFO: renamed from: a */
    public void m18568a(Throwable th) {
    }

    /* JADX INFO: renamed from: i */
    public abstract T mo17993i();

    /* JADX INFO: renamed from: j */
    public void m18578j() {
    }

    public AbstractRunnableC5799j() {
        this.f21645f = "default";
    }

    public AbstractRunnableC5799j(String str) {
        this.f21645f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        m18577h();
    }

    /* JADX INFO: renamed from: a */
    public String m18565a() {
        return this.f21645f;
    }

    /* JADX INFO: renamed from: a */
    public void m18569a(Future future) {
        this.f21644a = future;
    }

    /* JADX INFO: renamed from: a */
    public void m18566a(long j) {
        this.f21646g = j;
    }

    /* JADX INFO: renamed from: a */
    public void m18570a(boolean z) {
        Future<T> future = this.f21644a;
        if (future != null) {
            future.cancel(z);
            m18564k().obtainMessage(3, new a(this, null)).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18571b() {
        m18570a(false);
    }

    /* JADX INFO: renamed from: c */
    public boolean m18572c() {
        Future<T> future = this.f21644a;
        if (future != null) {
            return future.isCancelled();
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public boolean m18573d() {
        Future<T> future = this.f21644a;
        if (future != null) {
            return future.isDone();
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public long m18574e() {
        return this.f21647h - this.f21646g;
    }

    /* JADX INFO: renamed from: f */
    public long m18575f() {
        return this.f21648i - this.f21646g;
    }

    /* JADX INFO: renamed from: g */
    public long m18576g() {
        return this.f21648i - this.f21647h;
    }

    /* JADX INFO: renamed from: h */
    public AbstractRunnableC5799j m18577h() {
        try {
            this.f21647h = System.currentTimeMillis();
            m18564k().obtainMessage(1, new a(this, mo17993i())).sendToTarget();
        } finally {
            try {
            } finally {
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: k */
    private static Handler m18564k() {
        b bVar;
        synchronized (AbstractRunnableC5799j.class) {
            try {
                if (f21643j == null) {
                    f21643j = new b(Looper.getMainLooper());
                }
                bVar = f21643j;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.j$b */
    public static class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            a aVar = (a) message.obj;
            int i = message.what;
            if (i == 1) {
                aVar.f21649a.m18567a(aVar.f21650b);
            } else if (i == 2) {
                aVar.f21649a.m18568a((Throwable) aVar.f21650b);
            } else {
                if (i != 3) {
                    return;
                }
                aVar.f21649a.m18578j();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.j$a */
    public static class a<T> {

        /* JADX INFO: renamed from: a */
        final AbstractRunnableC5799j f21649a;

        /* JADX INFO: renamed from: b */
        final T f21650b;

        public a(AbstractRunnableC5799j abstractRunnableC5799j, T t) {
            this.f21649a = abstractRunnableC5799j;
            this.f21650b = t;
        }
    }
}
