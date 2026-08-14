package com.byazt.p691tz;

import com.byazt.jce.BlockingQueueC8506vf;
import com.byazt.jce.ThreadFactoryC8502dt;
import com.byazt.p403ha.C8097dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.tz.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 263, 15})
public final class C10184t {

    /* JADX INFO: renamed from: vf */
    public static final C10184t f46036vf = new C10184t();

    /* JADX INFO: renamed from: a */
    public final List<WeakReference<ThreadPoolExecutor>> f46037a = new ArrayList();

    /* JADX INFO: renamed from: dt */
    public vf f46038dt;

    /* JADX INFO: renamed from: t */
    public a f46039t;

    /* JADX INFO: renamed from: com.byazt.tz.t$a */
    public interface a {
    }

    /* JADX INFO: renamed from: com.byazt.tz.t$vf */
    public interface vf {
    }

    /* JADX INFO: renamed from: a */
    private ScheduledExecutorService m49732a() {
        return C10181g.f45999a.m49697l();
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m49742vf(C8097dt c8097dt) {
        if (m49733a(c8097dt)) {
            return;
        }
        this.f46037a.add(new WeakReference<>(c8097dt));
    }

    /* JADX INFO: renamed from: a */
    private boolean m49733a(C8097dt c8097dt) {
        Iterator<WeakReference<ThreadPoolExecutor>> it = this.f46037a.iterator();
        while (it.hasNext()) {
            WeakReference<ThreadPoolExecutor> next = it.next();
            if (next != null) {
                ThreadPoolExecutor threadPoolExecutor = next.get();
                if (threadPoolExecutor == null) {
                    it.remove();
                } else if (threadPoolExecutor == c8097dt) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public String m49739vf(BlockingQueue blockingQueue) {
        if (blockingQueue instanceof BlockingQueueC8506vf) {
            return ((BlockingQueueC8506vf) blockingQueue).m38957vf();
        }
        return blockingQueue.getClass().getName();
    }

    /* JADX INFO: renamed from: vf */
    public ThreadPoolExecutor m49740vf(String str, String str2) {
        List<ThreadPoolExecutor> listM49735vf = m49735vf(str2, false, true);
        m49737vf(listM49735vf, str);
        ThreadPoolExecutor threadPoolExecutor = listM49735vf.size() > 0 ? listM49735vf.get(0) : null;
        m49741vf();
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: vf */
    private synchronized List<ThreadPoolExecutor> m49735vf(String str, boolean z, boolean z2) {
        ArrayList arrayList;
        ThreadPoolExecutor threadPoolExecutor;
        boolean z3;
        try {
            arrayList = new ArrayList();
            for (WeakReference<ThreadPoolExecutor> weakReference : this.f46037a) {
                if (weakReference != null && (threadPoolExecutor = weakReference.get()) != null) {
                    BlockingQueue<Runnable> queue = threadPoolExecutor.getQueue();
                    if (queue instanceof BlockingQueueC8506vf) {
                        z3 = ((BlockingQueueC8506vf) queue).m38955a() instanceof PriorityBlockingQueue;
                    } else {
                        z3 = queue instanceof PriorityBlockingQueue;
                    }
                    if (!threadPoolExecutor.isShutdown() && !threadPoolExecutor.isTerminated() && !threadPoolExecutor.isTerminating() && threadPoolExecutor.getQueue().isEmpty() && (str == null || !z3)) {
                        if (threadPoolExecutor.getActiveCount() < threadPoolExecutor.getPoolSize()) {
                            arrayList.add(threadPoolExecutor);
                            if (z) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            if (z2 && !z) {
                try {
                    Collections.sort(arrayList, new Comparator<ThreadPoolExecutor>() { // from class: com.byazt.tz.t.1
                        @Override // java.util.Comparator
                        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
                        public int compare(ThreadPoolExecutor threadPoolExecutor2, ThreadPoolExecutor threadPoolExecutor3) {
                            int poolSize = threadPoolExecutor2.getPoolSize() - threadPoolExecutor2.getActiveCount();
                            int poolSize2 = threadPoolExecutor3.getPoolSize() - threadPoolExecutor3.getActiveCount();
                            if (poolSize2 > poolSize) {
                                return 1;
                            }
                            return poolSize > poolSize2 ? -1 : 0;
                        }
                    });
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
            }
            arrayList.size();
            this.f46037a.size();
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public void m49741vf() {
        if (C10181g.f45999a.m49711vf()) {
            m49732a().schedule(new Runnable() { // from class: com.byazt.tz.t.2
                @Override // java.lang.Runnable
                public void run() {
                    C10184t.this.m49734t();
                }
            }, 100L, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m49734t() {
        List<ThreadPoolExecutor> listM49735vf = m49735vf(null, false, false);
        if (listM49735vf == null || listM49735vf.size() == 0) {
            return;
        }
        if (this.f46039t != null) {
            C10180dt.m49676vf();
        }
        HashMap map = new HashMap();
        for (ThreadPoolExecutor threadPoolExecutor : listM49735vf) {
            if (threadPoolExecutor != null) {
                ThreadFactory threadFactory = threadPoolExecutor.getThreadFactory();
                if (threadFactory instanceof ThreadFactoryC10187y) {
                    map.put(((ThreadFactoryC10187y) threadFactory).f46052vf + "_" + threadPoolExecutor.hashCode(), Integer.valueOf(threadPoolExecutor.getPoolSize()));
                } else if (threadFactory instanceof ThreadFactoryC8502dt) {
                    map.put(((ThreadFactoryC8502dt) threadFactory).m38938vf() + "_" + threadPoolExecutor.hashCode(), Integer.valueOf(threadPoolExecutor.getPoolSize()));
                } else {
                    map.put(threadFactory.getClass().getName() + "_" + threadPoolExecutor.hashCode(), Integer.valueOf(threadPoolExecutor.getPoolSize()));
                }
                m49738vf(threadPoolExecutor);
            }
        }
        if (this.f46039t != null) {
            C10180dt.m49676vf();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m49738vf(final ThreadPoolExecutor threadPoolExecutor) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        final long keepAliveTime = threadPoolExecutor.getKeepAliveTime(timeUnit);
        final boolean zAllowsCoreThreadTimeOut = threadPoolExecutor.allowsCoreThreadTimeOut();
        threadPoolExecutor.setKeepAliveTime(1L, timeUnit);
        if (zAllowsCoreThreadTimeOut) {
            threadPoolExecutor.allowCoreThreadTimeOut(false);
        }
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        m49732a().schedule(new Runnable() { // from class: com.byazt.tz.t.3
            @Override // java.lang.Runnable
            public void run() {
                ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
                long j = keepAliveTime;
                if (j == 0) {
                    j = 60;
                }
                threadPoolExecutor2.setKeepAliveTime(j, TimeUnit.NANOSECONDS);
                threadPoolExecutor.allowCoreThreadTimeOut(zAllowsCoreThreadTimeOut);
            }
        }, 10L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: vf */
    private void m49737vf(List<ThreadPoolExecutor> list, String str) {
        if (list == null || list.size() == 0 || this.f46038dt == null) {
            return;
        }
        HashMap map = new HashMap();
        for (ThreadPoolExecutor threadPoolExecutor : list) {
            if (threadPoolExecutor != null) {
                ThreadFactory threadFactory = threadPoolExecutor.getThreadFactory();
                if (threadFactory instanceof ThreadFactoryC10187y) {
                    map.put(((ThreadFactoryC10187y) threadFactory).f46052vf + "_" + threadPoolExecutor.hashCode(), Integer.valueOf(threadPoolExecutor.getPoolSize()));
                } else if (threadFactory instanceof ThreadFactoryC8502dt) {
                    map.put(((ThreadFactoryC8502dt) threadFactory).m38938vf() + "_" + threadPoolExecutor.hashCode(), Integer.valueOf(threadPoolExecutor.getPoolSize()));
                } else {
                    map.put(threadFactory.getClass().getName() + "_" + threadPoolExecutor.hashCode(), Integer.valueOf(threadPoolExecutor.getPoolSize()));
                }
            }
        }
        HashMap map2 = new HashMap();
        ThreadGroup threadGroupM49675a = C10180dt.m49675a();
        int iActiveCount = threadGroupM49675a.activeCount();
        Thread[] threadArr = new Thread[iActiveCount + (iActiveCount / 2)];
        int iEnumerate = threadGroupM49675a.enumerate(threadArr);
        for (int i = 0; i < iEnumerate; i++) {
            Thread thread = threadArr[i];
            Thread.State state = thread.getState();
            if (state == Thread.State.BLOCKED || state == Thread.State.WAITING || state == Thread.State.TIMED_WAITING) {
                String strReplaceAll = thread.getName().replaceAll("[0-9]", "");
                Integer num = (Integer) map2.get(strReplaceAll);
                map2.put(strReplaceAll, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m49743vf(String str) {
        List<ThreadPoolExecutor> listM49735vf = m49735vf(null, false, true);
        if (listM49735vf == null || listM49735vf.size() == 0) {
            return;
        }
        m49737vf(listM49735vf, str);
        listM49735vf.size();
        ThreadPoolExecutor threadPoolExecutor = listM49735vf.get(0);
        if (threadPoolExecutor != null) {
            m49738vf(threadPoolExecutor);
        }
        m49741vf();
    }

    private C10184t() {
        m49732a().schedule(new Runnable() { // from class: com.byazt.tz.t.4
            @Override // java.lang.Runnable
            public void run() {
            }
        }, 1L, TimeUnit.MINUTES);
    }
}
