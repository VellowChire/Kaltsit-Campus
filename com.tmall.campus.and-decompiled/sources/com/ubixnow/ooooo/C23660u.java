package com.ubixnow.ooooo;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ubixnow.ooooo.u */
/* JADX INFO: compiled from: ThreadManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class C23660u {
    private static final String OooO00o = "DEFAULT_SINGLE_POOL_NAME";
    private static OooO0O0 OooO0O0;
    private static OooO0O0 OooO0OO;
    private static OooO0O0 OooO0Oo;
    private static OooO0O0 OooO0o0;
    private static Map<String, OooO0O0> OooO0o = new HashMap();
    private static final Object OooO0oO = new Object();

    /* JADX INFO: renamed from: com.ubixnow.ooooo.u$OooO0O0 */
    /* JADX INFO: compiled from: ThreadManager.java */
    public static class OooO0O0 {
        private ThreadPoolExecutor OooO00o;
        private final int OooO0O0;
        private final int OooO0OO;
        private final long OooO0Oo;

        /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public synchronized boolean OooO00o(Runnable runnable) {
            boolean z;
            try {
                ThreadPoolExecutor threadPoolExecutor = this.OooO00o;
                if (threadPoolExecutor == null || (threadPoolExecutor.isShutdown() && !this.OooO00o.isTerminating())) {
                    z = false;
                } else if (this.OooO00o.getQueue().remove(runnable)) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
            return z;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public synchronized boolean OooO0O0(Runnable runnable) {
            boolean z;
            try {
                ThreadPoolExecutor threadPoolExecutor = this.OooO00o;
                if (threadPoolExecutor == null || (threadPoolExecutor.isShutdown() && !this.OooO00o.isTerminating())) {
                    z = false;
                } else if (this.OooO00o.getQueue().contains(runnable)) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
            return z;
        }

        public synchronized void OooO0OO(Runnable runnable) {
            if (runnable == null) {
                return;
            }
            try {
                ThreadPoolExecutor threadPoolExecutor = this.OooO00o;
                if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
                    this.OooO00o = new ThreadPoolExecutor(this.OooO0O0, this.OooO0OO, this.OooO0Oo, TimeUnit.SECONDS, new LinkedBlockingQueue(), Executors.defaultThreadFactory(), new ThreadPoolExecutor.AbortPolicy());
                }
                this.OooO00o.execute(runnable);
            } catch (Throwable th) {
                throw th;
            }
        }

        private OooO0O0(int i, int i2, long j) {
            this.OooO0O0 = i;
            this.OooO0OO = i2;
            this.OooO0Oo = j;
        }

        public synchronized void OooO00o() {
            try {
                ThreadPoolExecutor threadPoolExecutor = this.OooO00o;
                if (threadPoolExecutor != null && (!threadPoolExecutor.isShutdown() || this.OooO00o.isTerminating())) {
                    this.OooO00o.shutdown();
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized void OooO0O0() {
            try {
                ThreadPoolExecutor threadPoolExecutor = this.OooO00o;
                if (threadPoolExecutor != null && (!threadPoolExecutor.isShutdown() || this.OooO00o.isTerminating())) {
                    this.OooO00o.shutdownNow();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized OooO0O0 OooO00o() {
        try {
            if (OooO0o0 == null) {
                OooO0o0 = new OooO0O0(0, Integer.MAX_VALUE, 60L);
            }
        } catch (Throwable th) {
            throw th;
        }
        return OooO0o0;
    }

    public static synchronized OooO0O0 OooO0O0() {
        try {
            if (OooO0O0 == null) {
                OooO0O0 = new OooO0O0(3, 5, 5L);
            }
        } catch (Throwable th) {
            throw th;
        }
        return OooO0O0;
    }

    public static synchronized OooO0O0 OooO0OO() {
        try {
            if (OooO0Oo == null) {
                OooO0Oo = new OooO0O0(3, 5, 5L);
            }
        } catch (Throwable th) {
            throw th;
        }
        return OooO0Oo;
    }

    public static synchronized OooO0O0 OooO0Oo() {
        try {
            if (OooO0OO == null) {
                OooO0OO = new OooO0O0(2, 2, 5L);
            }
        } catch (Throwable th) {
            throw th;
        }
        return OooO0OO;
    }

    public static OooO0O0 OooO0o0() {
        return OooO00o(OooO00o);
    }

    public static OooO0O0 OooO00o(String str) {
        OooO0O0 oooO0O0;
        synchronized (OooO0oO) {
            try {
                oooO0O0 = OooO0o.get(str);
                if (oooO0O0 == null) {
                    oooO0O0 = new OooO0O0(1, 1, 1L);
                    OooO0o.put(str, oooO0O0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooO0O0;
    }
}
