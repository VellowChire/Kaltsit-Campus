package com.kwad.sdk.core.threads;

import android.util.Log;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.threads.p1126a.C15160a;
import com.kwad.sdk.core.threads.p1126a.C15161b;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class GlobalThreadPools {
    private static String TAG;
    private static final int aYr;
    private static final int aYs;
    private static final int aYt;
    private static Map<String, WeakReference<ExecutorService>> aYu;
    private static Map<String, Integer> aYv;
    private static boolean aYw;

    public enum ParamType {
        CORE,
        MAX,
        KEEP_ALIVE
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.threads.GlobalThreadPools$a */
    public interface InterfaceC15147a {
        @NonNull
        /* JADX INFO: renamed from: Oo */
        ExecutorService mo69237Oo();
    }

    /* JADX INFO: renamed from: NS */
    public static void m69210NS() {
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        aYr = iAvailableProcessors;
        if (iAvailableProcessors <= 0) {
            iAvailableProcessors = 9;
        }
        aYs = iAvailableProcessors;
        aYt = iAvailableProcessors;
        TAG = "GlobalThreadPools";
        aYu = new ConcurrentHashMap();
        aYv = new ConcurrentHashMap();
        aYw = true;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.threads.GlobalThreadPools$4 */
    public static /* synthetic */ class C151464 {
        static final /* synthetic */ int[] aYx;

        static {
            int[] iArr = new int[ParamType.values().length];
            aYx = iArr;
            try {
                iArr[ParamType.CORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                aYx[ParamType.MAX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                aYx[ParamType.KEEP_ALIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static int m69232a(String str, ParamType paramType, int i) {
        String str2;
        int i2 = C151464.aYx[paramType.ordinal()];
        if (i2 == 1) {
            str2 = str + "_core";
        } else if (i2 == 2) {
            str2 = str + "_max";
        } else {
            if (i2 != 3) {
                return i;
            }
            str2 = str + "_keep_alive";
        }
        try {
            if (aYv.containsKey(str2) && aYv.get(str2) != null) {
                return aYv.get(str2).intValue();
            }
        } catch (Exception unused) {
        }
        return i;
    }

    /* JADX INFO: renamed from: r */
    public static void m69236r(String str, int i) {
        aYv.put(str, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: NT */
    public static boolean m69211NT() {
        return aYw;
    }

    /* JADX INFO: renamed from: NU */
    public static void m69212NU() {
        for (String str : aYu.keySet()) {
            if (aYu.get(str).get() instanceof ThreadPoolExecutor) {
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) aYu.get(str).get();
                int corePoolSize = threadPoolExecutor.getCorePoolSize();
                int maximumPoolSize = threadPoolExecutor.getMaximumPoolSize();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                int keepAliveTime = (int) threadPoolExecutor.getKeepAliveTime(timeUnit);
                int iM69232a = m69232a(str, ParamType.CORE, corePoolSize);
                int iM69232a2 = m69232a(str, ParamType.MAX, maximumPoolSize);
                try {
                    threadPoolExecutor.setKeepAliveTime(m69232a(str, ParamType.KEEP_ALIVE, keepAliveTime), timeUnit);
                } catch (IllegalArgumentException e) {
                    e.printStackTrace();
                }
                if (corePoolSize != iM69232a || maximumPoolSize != iM69232a2) {
                    if (corePoolSize <= iM69232a2) {
                        threadPoolExecutor.setMaximumPoolSize(iM69232a2);
                        threadPoolExecutor.setCorePoolSize(iM69232a);
                    } else if (iM69232a <= maximumPoolSize) {
                        threadPoolExecutor.setCorePoolSize(iM69232a);
                        threadPoolExecutor.setMaximumPoolSize(iM69232a2);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: NV */
    public static ExecutorService m69213NV() {
        if (m69211NT()) {
            return m69226Oi();
        }
        return m69233a("lruDiskCache", new C15154h((byte) 0));
    }

    /* JADX INFO: renamed from: NW */
    public static ExecutorService m69214NW() {
        return new C15156j((byte) 0).mo69237Oo();
    }

    /* JADX INFO: renamed from: NX */
    public static ExecutorService m69215NX() {
        return m69233a("backSingle", new C15157k((byte) 0));
    }

    /* JADX INFO: renamed from: NY */
    public static synchronized ExecutorService m69216NY() {
        C14994c.m68247d(TAG, "forKsImageLoaderTask");
        return m69233a("ksImageLoaderTask", new C15153g((byte) 0));
    }

    /* JADX INFO: renamed from: NZ */
    public static synchronized ExecutorService m69217NZ() {
        C14994c.m68247d(TAG, "forKsImageLoaderCachedImages");
        return m69233a("ksImageLoaderTask", new C15153g((byte) 0));
    }

    /* JADX INFO: renamed from: Oa */
    public static ExecutorService m69218Oa() {
        C14994c.m68247d(TAG, "forKsImageLoaderTaskDistributor");
        return m69233a("imageLoaderDistributor", new C15151e((byte) 0));
    }

    /* JADX INFO: renamed from: Ob */
    public static synchronized ExecutorService m69219Ob() {
        C14994c.m68247d(TAG, "forBaseBatchReporter");
        if (m69211NT()) {
            return m69226Oi();
        }
        return m69233a("report", new C15155i((byte) 0));
    }

    /* JADX INFO: renamed from: Oc */
    public static synchronized ExecutorService m69220Oc() {
        C14994c.m68247d(TAG, "forAdReportManager");
        if (m69211NT()) {
            return m69226Oi();
        }
        return m69233a("report", new C15155i((byte) 0));
    }

    /* JADX INFO: renamed from: Od */
    public static ExecutorService m69221Od() {
        C14994c.m68247d(TAG, "forBaseNetwork");
        if (m69211NT()) {
            return m69226Oi();
        }
        return m69233a("httpIO", new C15148b((byte) 0));
    }

    /* JADX INFO: renamed from: Oe */
    public static ExecutorService m69222Oe() {
        C14994c.m68247d(TAG, "forCoreNetwork");
        if (m69211NT()) {
            return m69223Of();
        }
        return m69221Od();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Of */
    private static ExecutorService m69223Of() {
        C14994c.m68247d(TAG, "getCoreExecutor");
        ExecutorService executorServiceM69233a = m69233a("httpIOForCoreV1", new C15149c(0 == true ? 1 : 0));
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorServiceM69233a;
        int poolSize = threadPoolExecutor.getPoolSize();
        int iM69232a = m69232a("httpIOForCoreV1", ParamType.CORE, 5);
        int iM69232a2 = m69232a("httpIOForCoreExtraV1", ParamType.MAX, 3);
        ExecutorService executorServiceM69233a2 = m69233a("httpIOForCoreExtraV1", new C15150d(0 == true ? 1 : 0));
        ThreadPoolExecutor threadPoolExecutor2 = (ThreadPoolExecutor) executorServiceM69233a2;
        int poolSize2 = threadPoolExecutor2.getPoolSize();
        int activeCount = threadPoolExecutor.getActiveCount();
        int activeCount2 = threadPoolExecutor2.getActiveCount();
        C14994c.m68247d(TAG, "getCoreExecutor currentPoolSize:" + poolSize + " configSize:" + iM69232a);
        C14994c.m68247d(TAG, "getCoreExecutor extraPoolSize:" + poolSize2 + " extraConfigSize:" + iM69232a2);
        int size = threadPoolExecutor.getQueue() == null ? 0 : threadPoolExecutor.getQueue().size();
        int size2 = threadPoolExecutor2.getQueue() != null ? threadPoolExecutor2.getQueue().size() : 0;
        C14994c.m68249e(TAG, "getCoreExecutor queueSize:" + size + " extraQueueSize:" + size2);
        if (poolSize < iM69232a) {
            C14994c.m68247d(TAG, "getCoreExecutor currentPoolSize < configSize");
            return executorServiceM69233a;
        }
        if (activeCount < iM69232a) {
            C14994c.m68249e(TAG, "activeCount < configSize");
            return executorServiceM69233a;
        }
        if (activeCount2 == iM69232a2) {
            C14994c.m68249e(TAG, "extraActiveCount == extraConfigSize");
            return executorServiceM69233a;
        }
        C14994c.m68249e(TAG, "use extra");
        return executorServiceM69233a2;
    }

    /* JADX INFO: renamed from: Og */
    public static ExecutorService m69224Og() {
        C14994c.m68247d(TAG, "forHttpCacheServer");
        if (m69211NT()) {
            return m69226Oi();
        }
        return m69233a("videoCache", new C15158l((byte) 0));
    }

    /* JADX INFO: renamed from: Oh */
    public static ExecutorService m69225Oh() {
        C14994c.m68247d(TAG, "forAppStatusHelper");
        if (m69211NT()) {
            return m69226Oi();
        }
        return new C15161b(m69232a("lruDiskCache", ParamType.CORE, 1), m69232a("lruDiskCache", ParamType.MAX, 1), m69232a("lruDiskCache", ParamType.KEEP_ALIVE, 0), TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.kwad.sdk.core.threads.GlobalThreadPools.1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, "ksad-ashelper");
                thread.setPriority(3);
                return thread;
            }
        });
    }

    /* JADX INFO: renamed from: Oi */
    public static ExecutorService m69226Oi() {
        C14994c.m68247d(TAG, "forAsync");
        return m69233a(AtomString.ATOM_async, new InterfaceC15147a() { // from class: com.kwad.sdk.core.threads.GlobalThreadPools.2
            @Override // com.kwad.sdk.core.threads.GlobalThreadPools.InterfaceC15147a
            @NonNull
            /* JADX INFO: renamed from: Oo */
            public final ExecutorService mo69237Oo() {
                ThreadFactoryC15152f threadFactoryC15152f = new ThreadFactoryC15152f(5, AtomString.ATOM_async);
                int i = GlobalThreadPools.m69211NT() ? 5 : 3;
                return new C15161b(GlobalThreadPools.m69232a(AtomString.ATOM_async, ParamType.CORE, i), GlobalThreadPools.m69232a(AtomString.ATOM_async, ParamType.MAX, i), GlobalThreadPools.m69232a(AtomString.ATOM_async, ParamType.KEEP_ALIVE, 60), TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactoryC15152f);
            }
        });
    }

    /* JADX INFO: renamed from: Oj */
    public static ScheduledExecutorService m69227Oj() {
        C14994c.m68247d(TAG, "forAsyncSchedule");
        ExecutorService executorServiceM69233a = m69233a("async-schedule", new InterfaceC15147a() { // from class: com.kwad.sdk.core.threads.GlobalThreadPools.3
            @Override // com.kwad.sdk.core.threads.GlobalThreadPools.InterfaceC15147a
            @NonNull
            /* JADX INFO: renamed from: Oo */
            public final ExecutorService mo69237Oo() {
                return new C15160a(1, new ThreadFactoryC15152f(5, "async-schedule"));
            }
        });
        if (executorServiceM69233a instanceof ScheduledExecutorService) {
            return (ScheduledExecutorService) executorServiceM69233a;
        }
        return new C15160a(1, new ThreadFactoryC15152f(5, "async-schedule"));
    }

    /* JADX INFO: renamed from: Ok */
    public static Set<String> m69228Ok() {
        return aYu.keySet();
    }

    /* JADX INFO: renamed from: fq */
    public static ExecutorService m69235fq(String str) {
        if (!aYu.containsKey(str) || aYu.get(str) == null) {
            return null;
        }
        return aYu.get(str).get();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private static ExecutorService m69233a(String str, @NonNull InterfaceC15147a interfaceC15147a) {
        WeakReference<ExecutorService> weakReference = aYu.get(str);
        if (weakReference == null || weakReference.get() == null) {
            ExecutorService executorServiceMo69237Oo = interfaceC15147a.mo69237Oo();
            aYu.put(str, new WeakReference<>(executorServiceMo69237Oo));
            return executorServiceMo69237Oo;
        }
        return weakReference.get();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.threads.GlobalThreadPools$j */
    public static class C15156j implements InterfaceC15147a {
        private C15156j() {
        }

        public /* synthetic */ C15156j(byte b) {
            this();
        }

        @Override // com.kwad.sdk.core.threads.GlobalThreadPools.InterfaceC15147a
        @NonNull
        /* JADX INFO: renamed from: Oo */
        public final ExecutorService mo69237Oo() {
            return new C15161b(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC15152f(5, "sdk_core"));
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.threads.GlobalThreadPools$k */
    public static class C15157k implements InterfaceC15147a {
        private C15157k() {
        }

        public /* synthetic */ C15157k(byte b) {
            this();
        }

        @Override // com.kwad.sdk.core.threads.GlobalThreadPools.InterfaceC15147a
        @NonNull
        /* JADX INFO: renamed from: Oo */
        public final ExecutorService mo69237Oo() {
            return new C15161b(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC15152f(5, "backSingle"));
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.threads.GlobalThreadPools$h */
    public static class C15154h implements InterfaceC15147a {
        private C15154h() {
        }

        public /* synthetic */ C15154h(byte b) {
            this();
        }

        @Override // com.kwad.sdk.core.threads.GlobalThreadPools.InterfaceC15147a
        @NonNull
        /* JADX INFO: renamed from: Oo */
        public final ExecutorService mo69237Oo() {
            return new C15161b(GlobalThreadPools.m69232a("lruDiskCache", ParamType.CORE, 0), GlobalThreadPools.m69232a("lruDiskCache", ParamType.MAX, 1), GlobalThreadPools.m69232a("lruDiskCache", ParamType.KEEP_ALIVE, 60), TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC15152f(5, "lruDiskCache"));
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.threads.GlobalThreadPools$i */
    public static class C15155i implements InterfaceC15147a {
        private C15155i() {
        }

        public /* synthetic */ C15155i(byte b) {
            this();
        }

        @Override // com.kwad.sdk.core.threads.GlobalThreadPools.InterfaceC15147a
        @NonNull
        /* JADX INFO: renamed from: Oo */
        public final ExecutorService mo69237Oo() {
            return new C15161b(GlobalThreadPools.m69232a("report", ParamType.CORE, 1), GlobalThreadPools.m69232a("report", ParamType.MAX, 1), GlobalThreadPools.m69232a("report", ParamType.KEEP_ALIVE, 0), TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC15152f(3, "report-"));
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.threads.GlobalThreadPools$l */
    public static class C15158l implements InterfaceC15147a {
        private C15158l() {
        }

        public /* synthetic */ C15158l(byte b) {
            this();
        }

        @Override // com.kwad.sdk.core.threads.GlobalThreadPools.InterfaceC15147a
        @NonNull
        /* JADX INFO: renamed from: Oo */
        public final ExecutorService mo69237Oo() {
            return new C15161b(GlobalThreadPools.m69232a("videoCache", ParamType.CORE, 3), GlobalThreadPools.m69232a("videoCache", ParamType.MAX, 3), GlobalThreadPools.m69232a("videoCache", ParamType.KEEP_ALIVE, 60), TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC15152f(5, "videoCache"));
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.threads.GlobalThreadPools$b */
    public static class C15148b implements InterfaceC15147a {
        private C15148b() {
        }

        public /* synthetic */ C15148b(byte b) {
            this();
        }

        @Override // com.kwad.sdk.core.threads.GlobalThreadPools.InterfaceC15147a
        @NonNull
        /* JADX INFO: renamed from: Oo */
        public final ExecutorService mo69237Oo() {
            return new C15161b(GlobalThreadPools.m69232a("httpIO", ParamType.CORE, GlobalThreadPools.aYs), GlobalThreadPools.m69232a("httpIO", ParamType.MAX, GlobalThreadPools.aYt), GlobalThreadPools.m69232a("httpIO", ParamType.KEEP_ALIVE, 60), TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC15152f(5, "diskAndHttp"));
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.threads.GlobalThreadPools$c */
    public static class C15149c implements InterfaceC15147a {
        private C15149c() {
        }

        public /* synthetic */ C15149c(byte b) {
            this();
        }

        @Override // com.kwad.sdk.core.threads.GlobalThreadPools.InterfaceC15147a
        @NonNull
        /* JADX INFO: renamed from: Oo */
        public final ExecutorService mo69237Oo() {
            int i = 5;
            ThreadFactoryC15152f threadFactoryC15152f = new ThreadFactoryC15152f(5, "ForCore");
            try {
                int iM69232a = GlobalThreadPools.m69232a("httpIOForCoreV1", ParamType.CORE, 5);
                int iM69232a2 = GlobalThreadPools.m69232a("httpIOForCoreV1", ParamType.MAX, 5);
                if (iM69232a < 0) {
                    iM69232a = 5;
                }
                if (iM69232a2 < 0) {
                    iM69232a2 = 5;
                }
                if (iM69232a2 < iM69232a) {
                    iM69232a2 = 5;
                } else {
                    i = iM69232a;
                }
                C14994c.m68247d(GlobalThreadPools.TAG, "HttpIOCreatorForCore create, coreSize:" + i + ", maxSize:" + iM69232a2);
                int i2 = 60;
                int iM69232a3 = GlobalThreadPools.m69232a("httpIOForCoreV1", ParamType.KEEP_ALIVE, 60);
                if (iM69232a3 >= 0) {
                    i2 = iM69232a3;
                }
                return new C15161b(i, iM69232a2, GlobalThreadPools.m69232a("httpIOForCoreV1", r1, i2), TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactoryC15152f);
            } catch (Exception e) {
                C14994c.m68249e(GlobalThreadPools.TAG, Log.getStackTraceString(e));
                return new C15161b(5, 5, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactoryC15152f);
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.threads.GlobalThreadPools$d */
    public static class C15150d implements InterfaceC15147a {
        private C15150d() {
        }

        public /* synthetic */ C15150d(byte b) {
            this();
        }

        @Override // com.kwad.sdk.core.threads.GlobalThreadPools.InterfaceC15147a
        @NonNull
        /* JADX INFO: renamed from: Oo */
        public final ExecutorService mo69237Oo() {
            return new C15161b(GlobalThreadPools.m69232a("httpIOForCoreExtraV1", ParamType.CORE, 0), GlobalThreadPools.m69232a("httpIOForCoreExtraV1", ParamType.MAX, 3), GlobalThreadPools.m69232a("httpIOForCoreExtraV1", ParamType.KEEP_ALIVE, 60), TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC15152f(5, "ForCoreExtra"), new ThreadPoolExecutor.DiscardPolicy());
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.threads.GlobalThreadPools$g */
    public static class C15153g implements InterfaceC15147a {
        private C15153g() {
        }

        public /* synthetic */ C15153g(byte b) {
            this();
        }

        @Override // com.kwad.sdk.core.threads.GlobalThreadPools.InterfaceC15147a
        @NonNull
        /* JADX INFO: renamed from: Oo */
        public final ExecutorService mo69237Oo() {
            return new C15161b(GlobalThreadPools.m69232a("ksImageLoaderTask", ParamType.CORE, 3), GlobalThreadPools.m69232a("ksImageLoaderTask", ParamType.MAX, 3), GlobalThreadPools.m69232a("ksImageLoaderTask", ParamType.KEEP_ALIVE, 60), TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC15152f(5, "uil-pool-"));
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.threads.GlobalThreadPools$e */
    public static class C15151e implements InterfaceC15147a {
        private C15151e() {
        }

        public /* synthetic */ C15151e(byte b) {
            this();
        }

        @Override // com.kwad.sdk.core.threads.GlobalThreadPools.InterfaceC15147a
        @NonNull
        /* JADX INFO: renamed from: Oo */
        public final ExecutorService mo69237Oo() {
            return new C15161b(GlobalThreadPools.m69232a("imageLoaderDistributor", ParamType.CORE, 0), GlobalThreadPools.m69232a("imageLoaderDistributor", ParamType.MAX, 10), GlobalThreadPools.m69232a("imageLoaderDistributor", ParamType.KEEP_ALIVE, 60), TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC15152f(5, "uil-pool-d-"), new ThreadPoolExecutor.DiscardPolicy());
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.threads.GlobalThreadPools$f */
    public static class ThreadFactoryC15152f implements ThreadFactory {
        private static final AtomicInteger poolNumber = new AtomicInteger(1);
        private final String namePrefix;
        private final int threadPriority;
        private final AtomicInteger threadNumber = new AtomicInteger(1);
        private final ThreadGroup group = Thread.currentThread().getThreadGroup();

        public ThreadFactoryC15152f(int i, String str) {
            this.threadPriority = i;
            this.namePrefix = "ksad-" + str + poolNumber.getAndIncrement() + "-thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.group, runnable, this.namePrefix + this.threadNumber.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            thread.setPriority(this.threadPriority);
            return thread;
        }
    }
}
