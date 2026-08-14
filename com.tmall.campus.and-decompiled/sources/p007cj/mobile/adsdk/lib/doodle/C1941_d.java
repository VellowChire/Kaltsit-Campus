package p007cj.mobile.adsdk.lib.doodle;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.doodle._d */
/* JADX INFO: loaded from: classes.dex */
public final class C1941_d {

    /* JADX INFO: renamed from: _a */
    public static final _a f2521_a = new _a(Math.min(Math.max(2, Runtime.getRuntime().availableProcessors()), 4));

    /* JADX INFO: renamed from: _b */
    public static final _a f2522_b = new _a(8);

    /* JADX INFO: renamed from: _c */
    public static final _b f2523_c = new _b();

    /* JADX INFO: renamed from: _d */
    public static final _a f2524_d = new _a(1);

    /* JADX INFO: renamed from: _e */
    public static Executor f2525_e = null;

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.doodle._d$_a */
    public static class _a implements Executor {

        /* JADX INFO: renamed from: _c */
        public final int f2528_c;

        /* JADX INFO: renamed from: _a */
        public final LinkedList<Runnable> f2526_a = new LinkedList<>();

        /* JADX INFO: renamed from: _b */
        public final LinkedList<Runnable> f2527_b = new LinkedList<>();

        /* JADX INFO: renamed from: _d */
        public int f2529_d = 0;

        /* JADX INFO: renamed from: _e */
        public final Executor f2530_e = C1941_d.m1182_a();

        public _a(int i) {
            this.f2528_c = i <= 0 ? 1 : i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: _a */
        public /* synthetic */ void m1183_a(Runnable runnable) {
            try {
                runnable.run();
            } finally {
                try {
                } finally {
                }
            }
        }

        /* JADX INFO: renamed from: _a */
        public final synchronized void m1184_a() {
            int i = this.f2529_d - 1;
            this.f2529_d = i;
            if (i < this.f2528_c) {
                Runnable runnablePoll = this.f2526_a.poll();
                if (runnablePoll == null) {
                    runnablePoll = this.f2527_b.poll();
                }
                if (runnablePoll != null) {
                    m1185_b(runnablePoll);
                }
            }
        }

        /* JADX INFO: renamed from: _b */
        public final void m1185_b(final Runnable runnable) {
            this.f2529_d++;
            this.f2530_e.execute(new Runnable() { // from class: cj.mobile.adsdk.lib.doodle._d$_a$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1183_a(runnable);
                }
            });
        }

        @Override // java.util.concurrent.Executor
        public final synchronized void execute(Runnable runnable) {
            if (runnable == null) {
                return;
            }
            try {
                if (this.f2529_d < this.f2528_c) {
                    m1185_b(runnable);
                } else {
                    this.f2526_a.offer(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.doodle._d$_b */
    public static class _b {

        /* JADX INFO: renamed from: _a */
        public static final HashSet f2531_a = new HashSet();

        /* JADX INFO: renamed from: _b */
        public static final HashMap f2532_b = new HashMap();
    }

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.doodle._d$_c */
    public static abstract class _c implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final Runnable f2533_a;

        /* JADX INFO: renamed from: _b */
        public final boolean f2534_b;

        public _c(FutureTask futureTask, boolean z) {
            this.f2533_a = futureTask;
            this.f2534_b = z;
        }
    }

    /* JADX INFO: renamed from: _a */
    public static Executor m1182_a() {
        if (f2525_e == null) {
            f2525_e = Executors.newCachedThreadPool();
        }
        return f2525_e;
    }
}
