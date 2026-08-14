package com.anythink.core.common.p202v.p204b;

import android.os.Handler;
import android.os.HandlerThread;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5202p;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.anythink.core.common.v.b.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5184c {

    /* JADX INFO: renamed from: a */
    private static final String f17595a = "TaskBusinessThreads";

    /* JADX INFO: renamed from: b */
    private final ExecutorService f17596b;

    /* JADX INFO: renamed from: c */
    private final ExecutorService f17597c;

    /* JADX INFO: renamed from: d */
    private final ExecutorService f17598d;

    /* JADX INFO: renamed from: e */
    private volatile ExecutorService f17599e;

    /* JADX INFO: renamed from: f */
    private volatile ExecutorService f17600f;

    /* JADX INFO: renamed from: g */
    private final ExecutorService f17601g;

    /* JADX INFO: renamed from: h */
    private final ConcurrentHashMap<String, Handler> f17602h = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c */
    private static void m14389c() {
    }

    /* JADX INFO: renamed from: d */
    private static void m14390d() {
    }

    public C5184c() {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f17596b = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 30L, timeUnit, new SynchronousQueue(), new ThreadFactoryC5186e());
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        byte b = 0;
        this.f17597c = new ThreadPoolExecutor(iAvailableProcessors + 1, iAvailableProcessors * 2, 60L, timeUnit, new LinkedBlockingQueue(100), new ThreadFactoryC5186e(), new a(this, b));
        this.f17598d = new ThreadPoolExecutor(0, 5, 60L, timeUnit, new LinkedBlockingQueue(), new ThreadFactoryC5186e(), new a(this, b));
        this.f17601g = new ThreadPoolExecutor(0, 1, 30L, timeUnit, new LinkedBlockingQueue(), new ThreadFactoryC5186e(), new a(this, b));
    }

    /* JADX INFO: renamed from: com.anythink.core.common.v.b.c$a */
    public class a implements RejectedExecutionHandler {
        private a() {
        }

        public /* synthetic */ a(C5184c c5184c, byte b) {
            this();
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            C5184c.this.f17596b.execute(runnable);
        }
    }

    /* JADX INFO: renamed from: a */
    public final Handler m14391a(int i) {
        return m14387b(m14388b(i));
    }

    /* JADX INFO: renamed from: a */
    public final void m14393a(AbstractRunnableC5187f abstractRunnableC5187f, int i) {
        String strM14388b = m14388b(i);
        abstractRunnableC5187f.m14418a(strM14388b);
        if (i != 1) {
            if (i != 13) {
                if (i != 3) {
                    if (i == 4) {
                        this.f17598d.execute(abstractRunnableC5187f);
                        return;
                    }
                    if (i != 5) {
                        if (i != 7) {
                            if (i != 8) {
                                if (i != 16) {
                                    if (i == 17) {
                                        this.f17601g.execute(abstractRunnableC5187f);
                                        return;
                                    } else {
                                        this.f17596b.execute(abstractRunnableC5187f);
                                        return;
                                    }
                                }
                                if (this.f17600f == null) {
                                    synchronized (C5184c.class) {
                                        try {
                                            if (this.f17600f == null) {
                                                this.f17600f = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC5186e());
                                            }
                                        } finally {
                                        }
                                    }
                                }
                                this.f17600f.execute(abstractRunnableC5187f);
                                return;
                            }
                        }
                    }
                }
                Handler handlerM14387b = m14387b(strM14388b);
                if (handlerM14387b != null) {
                    handlerM14387b.post(abstractRunnableC5187f);
                    return;
                }
                return;
            }
            this.f17597c.execute(abstractRunnableC5187f);
            return;
        }
        if (this.f17599e == null) {
            synchronized (C5184c.class) {
                try {
                    if (this.f17599e == null) {
                        this.f17599e = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC5186e());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f17599e.execute(abstractRunnableC5187f);
    }

    /* JADX INFO: renamed from: a */
    private Handler m14384a(String str) {
        return m14387b(str);
    }

    /* JADX INFO: renamed from: b */
    private synchronized Handler m14387b(String str) {
        Handler handler;
        Handler handler2 = this.f17602h.get(str);
        if (handler2 != null) {
            return handler2;
        }
        try {
            HandlerThread handlerThread = new HandlerThread(str);
            handlerThread.setPriority(5);
            handlerThread.start();
            Thread.currentThread().getId();
            Thread.currentThread().getName();
            handler = new Handler(handlerThread.getLooper());
            try {
                this.f17602h.put(str, handler);
            } catch (Throwable th) {
                th = th;
                handler2 = handler;
                C5160f.m14180b("create handler thread error", th.getMessage() + ", " + C5202p.m14647a(th.getStackTrace()), C4569s.m8182b().m8338r());
                handler = handler2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return handler;
    }

    /* JADX INFO: renamed from: b */
    public static String m14388b(int i) {
        String strConcat = "def_t_".concat(String.valueOf(i));
        switch (i) {
            case 1:
                strConcat = "s_p";
                break;
            case 2:
                strConcat = "n_p";
                break;
            case 3:
                strConcat = "h_t_l";
                break;
            case 4:
                strConcat = "i_p";
                break;
            case 5:
                strConcat = "s_p_p_t";
                break;
            case 6:
                strConcat = "n_p_n_r";
                break;
            case 7:
                strConcat = "l_p_s_i";
                break;
            case 8:
                strConcat = "h_a_e";
                break;
            case 9:
                strConcat = "h_a_t";
                break;
            case 10:
                strConcat = "n_p_h_r";
                break;
            case 11:
                strConcat = "h_p_s";
                break;
            case 12:
                strConcat = "h_t";
                break;
            case 13:
                strConcat = "l_p_o_s_t";
                break;
            case 14:
                strConcat = "h_a_l";
                break;
            case 15:
                strConcat = "h_s_p";
                break;
            case 16:
                strConcat = "s_p_s_r_f_i";
                break;
            case 17:
                strConcat = "s_p_i";
                break;
            case 18:
                strConcat = "h_a_d_u";
                break;
        }
        return "anythink_".concat(String.valueOf(strConcat));
    }

    /* JADX INFO: renamed from: a */
    public final Executor m14392a() {
        return this.f17597c;
    }

    /* JADX INFO: renamed from: b */
    public final ExecutorService m14394b() {
        return this.f17596b;
    }

    /* JADX INFO: renamed from: a */
    private void m14386a(AbstractRunnableC5187f abstractRunnableC5187f, String str) {
        Handler handlerM14387b = m14387b(str);
        if (handlerM14387b != null) {
            handlerM14387b.post(abstractRunnableC5187f);
        }
    }
}
