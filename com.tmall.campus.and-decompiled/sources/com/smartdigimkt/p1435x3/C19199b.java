package com.smartdigimkt.p1435x3;

import android.os.Handler;
import android.os.HandlerThread;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.smartdigimkt.x3.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C19199b {

    /* JADX INFO: renamed from: a */
    public volatile ThreadPoolExecutor f70774a;

    /* JADX INFO: renamed from: b */
    public volatile ThreadPoolExecutor f70775b;

    /* JADX INFO: renamed from: c */
    public volatile ThreadPoolExecutor f70776c;

    /* JADX INFO: renamed from: d */
    public volatile ThreadPoolExecutor f70777d;

    /* JADX INFO: renamed from: e */
    public volatile ThreadPoolExecutor f70778e;

    /* JADX INFO: renamed from: f */
    public volatile ThreadPoolExecutor f70779f;

    /* JADX INFO: renamed from: g */
    public final ConcurrentHashMap f70780g = new ConcurrentHashMap();

    /* JADX INFO: renamed from: h */
    public volatile ScheduledThreadPoolExecutor f70781h;

    /* JADX INFO: renamed from: i */
    public volatile ThreadPoolExecutor f70782i;

    /* JADX INFO: renamed from: a */
    public final void m78153a(AbstractRunnableC19204g abstractRunnableC19204g, int i) {
        String strM78150a = m78150a(i);
        abstractRunnableC19204g.f70789a = strM78150a;
        if (i != 1) {
            if (i != 13) {
                if (i != 3) {
                    if (i == 4) {
                        ((ThreadPoolExecutor) m78152a()).execute(abstractRunnableC19204g);
                        return;
                    }
                    if (i != 5) {
                        if (i != 7) {
                            if (i != 8) {
                                if (i != 16) {
                                    if (i != 17) {
                                        ((ThreadPoolExecutor) m78156d()).execute(abstractRunnableC19204g);
                                        return;
                                    } else {
                                        ((ThreadPoolExecutor) m78154b()).execute(abstractRunnableC19204g);
                                        return;
                                    }
                                }
                                if (this.f70778e == null) {
                                    synchronized (C19199b.class) {
                                        try {
                                            if (this.f70778e == null) {
                                                this.f70778e = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC19203f());
                                            }
                                        } finally {
                                        }
                                    }
                                }
                                this.f70778e.execute(abstractRunnableC19204g);
                                return;
                            }
                        }
                    }
                }
                Handler handlerM78151a = m78151a(strM78150a);
                if (handlerM78151a != null) {
                    handlerM78151a.post(abstractRunnableC19204g);
                    return;
                }
                return;
            }
            ((ThreadPoolExecutor) m78155c()).execute(abstractRunnableC19204g);
            return;
        }
        if (this.f70777d == null) {
            synchronized (C19199b.class) {
                try {
                    if (this.f70777d == null) {
                        this.f70777d = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC19203f());
                    }
                } finally {
                }
            }
        }
        this.f70777d.execute(abstractRunnableC19204g);
    }

    /* JADX INFO: renamed from: b */
    public final ExecutorService m78154b() {
        if (this.f70779f == null) {
            synchronized (C19199b.class) {
                try {
                    if (this.f70779f == null) {
                        this.f70779f = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC19203f(), new RejectedExecutionHandlerC19198a(this));
                    }
                } finally {
                }
            }
        }
        return this.f70779f;
    }

    /* JADX INFO: renamed from: c */
    public final ExecutorService m78155c() {
        if (this.f70775b == null) {
            synchronized (C19199b.class) {
                try {
                    if (this.f70775b == null) {
                        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                        this.f70775b = new ThreadPoolExecutor(iAvailableProcessors + 1, iAvailableProcessors * 2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(100), new ThreadFactoryC19203f(), new RejectedExecutionHandlerC19198a(this));
                    }
                } finally {
                }
            }
        }
        return this.f70775b;
    }

    /* JADX INFO: renamed from: d */
    public final ExecutorService m78156d() {
        if (this.f70774a == null) {
            synchronized (C19199b.class) {
                try {
                    if (this.f70774a == null) {
                        this.f70774a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC19203f());
                    }
                } finally {
                }
            }
        }
        return this.f70774a;
    }

    /* JADX INFO: renamed from: a */
    public final Handler m78151a(String str) {
        Handler handler;
        Handler handler2;
        C19229g.m78213f().getClass();
        synchronized (this) {
            handler = (Handler) this.f70780g.get(str);
            if (handler == null) {
                try {
                    HandlerThread handlerThread = new HandlerThread(str);
                    handlerThread.setPriority(1);
                    handlerThread.start();
                    Thread.currentThread().getId();
                    Thread.currentThread().getName();
                    handler2 = new Handler(handlerThread.getLooper());
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    this.f70780g.put(str, handler2);
                    handler = handler2;
                } catch (Throwable th2) {
                    th = th2;
                    handler = handler2;
                    th.getMessage();
                    AbstractC19029h.m77935a("create handler thread error", th.getMessage() + ", " + AbstractC19247k.m78327a(th.getStackTrace()), C19229g.m78213f().m78227g(), "");
                }
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: a */
    public static String m78150a(int i) {
        String str;
        String str2 = "def_t_" + i;
        switch (i) {
            case 1:
                str = "s_p";
                break;
            case 2:
                str = "n_p";
                break;
            case 3:
                str = "h_t_l";
                break;
            case 4:
                str = "i_p";
                break;
            case 5:
                str = "s_p_p_t";
                break;
            case 6:
                str = "n_p_n_r";
                break;
            case 7:
                str = "l_p_s_i";
                break;
            case 8:
                str = "h_a_e";
                break;
            case 9:
                str = "h_a_t";
                break;
            case 10:
                str = "n_p_h_r";
                break;
            case 11:
                str = "h_p_s";
                break;
            case 12:
                str = "h_t";
                break;
            case 13:
                str = "l_p_o_s_t";
                break;
            case 14:
                str = "h_a_l";
                break;
            case 15:
                str = "h_s_p";
                break;
            case 16:
                str = "s_p_s_r_f_i";
                break;
            case 17:
                str = "s_p_i";
                break;
            case 18:
                str = "h_a_d_u";
                break;
            default:
                return "sdm_" + str2;
        }
        str2 = str;
        return "sdm_" + str2;
    }

    /* JADX INFO: renamed from: a */
    public final ExecutorService m78152a() {
        if (this.f70776c == null) {
            synchronized (C19199b.class) {
                try {
                    if (this.f70776c == null) {
                        this.f70776c = new ThreadPoolExecutor(5, 5, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC19203f(), new RejectedExecutionHandlerC19198a(this));
                    }
                } finally {
                }
            }
        }
        return this.f70776c;
    }
}
