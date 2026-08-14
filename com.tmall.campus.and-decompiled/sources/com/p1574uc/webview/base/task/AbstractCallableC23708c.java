package com.p1574uc.webview.base.task;

import android.os.SystemClock;
import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.timing.TraceEvent;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.uc.webview.base.task.c */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractCallableC23708c implements Callable<c> {

    /* JADX INFO: renamed from: c */
    private final c f74131c = new c();

    /* JADX INFO: renamed from: a */
    public b f74129a = null;

    /* JADX INFO: renamed from: d */
    private a f74132d = null;

    /* JADX INFO: renamed from: b */
    public boolean f74130b = true;

    /* JADX INFO: renamed from: e */
    private AtomicBoolean f74133e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.uc.webview.base.task.c$b */
    /* JADX INFO: compiled from: U4Source */
    public static class b {
        /* JADX INFO: renamed from: a */
        public void mo81676a() {
        }

        /* JADX INFO: renamed from: a */
        public void mo81677a(UCKnownException uCKnownException) {
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.base.task.c$c */
    /* JADX INFO: compiled from: U4Source */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public long f74136a = System.currentTimeMillis();

        /* JADX INFO: renamed from: b */
        public long f74137b = 0;

        /* JADX INFO: renamed from: c */
        public long f74138c = 0;

        /* JADX INFO: renamed from: d */
        public long f74139d = 0;

        /* JADX INFO: renamed from: e */
        public long f74140e = 0;

        /* JADX INFO: renamed from: f */
        public UCKnownException f74141f = null;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo81672d();

    /* JADX INFO: renamed from: e */
    public abstract String mo81673e();

    /* JADX INFO: renamed from: f */
    public int mo81674f() {
        return -1;
    }

    /* JADX INFO: renamed from: com.uc.webview.base.task.c$a */
    /* JADX INFO: compiled from: U4Source */
    public static final class a extends FutureTask<c> {
        public a(AbstractCallableC23708c abstractCallableC23708c) {
            super(abstractCallableC23708c);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81665a(String str, Runnable runnable) {
        m81667a(str, runnable, null, 0L);
    }

    /* JADX INFO: renamed from: a */
    public static void m81666a(String str, Runnable runnable, b bVar) {
        m81667a(str, runnable, bVar, 0L);
    }

    /* JADX INFO: renamed from: a */
    public static void m81667a(final String str, final Runnable runnable, b bVar, long j) {
        AbstractCallableC23708c abstractCallableC23708c = new AbstractCallableC23708c() { // from class: com.uc.webview.base.task.c.1
            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c, java.util.concurrent.Callable
            public final /* synthetic */ c call() throws Exception {
                return super.call();
            }

            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
            /* JADX INFO: renamed from: d */
            public final void mo81672d() {
                runnable.run();
            }

            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
            /* JADX INFO: renamed from: e */
            public final String mo81673e() {
                return str;
            }
        };
        if (bVar != null) {
            abstractCallableC23708c.f74129a = bVar;
        }
        if (j > 0) {
            abstractCallableC23708c.f74130b = true;
            abstractCallableC23708c.m81669a(j);
        } else {
            abstractCallableC23708c.f74130b = true;
            abstractCallableC23708c.mo81668a();
        }
    }

    /* JADX INFO: renamed from: a */
    public AbstractCallableC23708c mo81668a() {
        return m81669a(0L);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractCallableC23708c m81669a(long j) {
        if (this.f74130b) {
            this.f74132d = C23709d.m81679a(this, j);
        } else {
            try {
                call();
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            c cVar = this.f74131c;
            if (cVar.f74141f == null && th != null) {
                cVar.f74141f = new UCKnownException(th);
            }
            UCKnownException uCKnownException = this.f74131c.f74141f;
            if (uCKnownException != null) {
                throw uCKnownException;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m81670b() throws UCKnownException {
        UCKnownException uCKnownException;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = this.f74133e.get();
        try {
            a aVar = this.f74132d;
            if (aVar != null) {
                aVar.get();
            }
            if (!z) {
                Log.m81515d(mo81673e(), "waitForFinished cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            uCKnownException = null;
        } catch (UCKnownException e) {
            uCKnownException = e;
        } catch (Throwable th) {
            try {
                UCKnownException uCKnownException2 = new UCKnownException(th);
                if (!z) {
                    Log.m81515d(mo81673e(), "waitForFinished cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
                uCKnownException = uCKnownException2;
            } finally {
                if (!z) {
                    Log.m81515d(mo81673e(), "waitForFinished cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
            }
        }
        c cVar = this.f74131c;
        if (cVar.f74141f == null) {
            cVar.f74141f = uCKnownException;
        } else {
            Log.m81522w(mo81673e(), "waitForFinished failed", uCKnownException);
        }
        UCKnownException uCKnownException3 = this.f74131c.f74141f;
        if (uCKnownException3 != null) {
            throw uCKnownException3;
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m81671c() {
        return mo81673e();
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final c call() throws Exception {
        TraceEvent traceEventScoped;
        this.f74131c.f74137b = System.currentTimeMillis();
        this.f74131c.f74138c = SystemClock.currentThreadTimeMillis();
        Log.m81519i(mo81673e(), "onStart");
        try {
            if (mo81674f() != -1) {
                traceEventScoped = TraceEvent.scoped(mo81674f());
            } else {
                traceEventScoped = TraceEvent.scoped(mo81673e());
            }
            try {
                mo81672d();
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                }
            } catch (Throwable th) {
                if (traceEventScoped != null) {
                    try {
                        traceEventScoped.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (UCKnownException e) {
            this.f74131c.f74141f = e;
        } catch (Throwable th3) {
            this.f74131c.f74141f = new UCKnownException(th3);
        }
        c cVar = this.f74131c;
        boolean z = cVar.f74141f == null;
        cVar.f74139d = System.currentTimeMillis();
        this.f74131c.f74140e = SystemClock.currentThreadTimeMillis();
        this.f74133e.set(true);
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "onSuccess" : "onFailed");
        sb.append(" wait:");
        c cVar2 = this.f74131c;
        sb.append(cVar2.f74137b - cVar2.f74136a);
        sb.append(", run:");
        c cVar3 = this.f74131c;
        sb.append(cVar3.f74139d - cVar3.f74137b);
        sb.append("/");
        c cVar4 = this.f74131c;
        sb.append(cVar4.f74140e - cVar4.f74138c);
        String string = sb.toString();
        if (!z) {
            if (ErrorCode.isUnknownError(this.f74131c.f74141f.errCode())) {
                Log.m81522w(mo81673e(), string, this.f74131c.f74141f);
            } else {
                Log.m81521w(mo81673e(), string + ", error:" + this.f74131c.f74141f.errMsg());
            }
        } else {
            Log.m81519i(mo81673e(), string);
        }
        b bVar = this.f74129a;
        if (bVar != null) {
            if (z) {
                bVar.mo81676a();
            } else {
                bVar.mo81677a(this.f74131c.f74141f);
            }
        }
        return this.f74131c;
    }
}
