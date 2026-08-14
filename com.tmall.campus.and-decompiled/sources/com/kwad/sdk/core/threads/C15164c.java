package com.kwad.sdk.core.threads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.core.threads.p1126a.C15160a;
import com.kwad.sdk.core.threads.p1126a.C15161b;
import com.kwad.sdk.core.threads.p1126a.InterfaceC15162c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15621i;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.threads.c */
/* JADX INFO: loaded from: classes5.dex */
public class C15164c {
    public static final String TAG = "c";
    private static int aYI;
    private static int aYJ;
    private static int aYK;
    private static final ConcurrentHashMap<ThreadPoolExecutor, Long> aYL = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<ThreadPoolExecutor, String> aYM = new ConcurrentHashMap<>();
    private static long interval;
    private static long startTime;

    /* JADX INFO: renamed from: Oq */
    public static /* synthetic */ int m69243Oq() {
        int i = aYI;
        aYI = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: a */
    public static void m69248a(ThreadPoolExecutor threadPoolExecutor, String str) {
        aYL.put(threadPoolExecutor, Long.valueOf(threadPoolExecutor.getCompletedTaskCount()));
        aYM.put(threadPoolExecutor, str);
    }

    /* JADX INFO: renamed from: dC */
    public static void m69251dC(final String str) {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.threads.c.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C15165d c15165dM69253fr;
                int i;
                if (TextUtils.isEmpty(str) || (c15165dM69253fr = C15164c.m69253fr(str)) == null || (i = c15165dM69253fr.aYJ) == 0) {
                    return;
                }
                int unused = C15164c.aYJ = i;
                if (Math.random() * ((double) C15164c.aYJ) >= 1.0d) {
                    return;
                }
                C15164c.m69247a(c15165dM69253fr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m69247a(C15165d c15165d) {
        C15161b.aYQ = true;
        C15160a.aYQ = true;
        interval = c15165d.interval;
        aYK = c15165d.aYP;
        HandlerThread handlerThread = new HandlerThread("pollingHT");
        handlerThread.start();
        final Handler handler = new Handler(handlerThread.getLooper());
        startTime = SystemClock.elapsedRealtime();
        handler.post(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.threads.c.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ExecutorService executorServiceM69235fq;
                for (String str : GlobalThreadPools.m69228Ok()) {
                    if (str != null && !C15164c.aYM.containsValue(str) && (executorServiceM69235fq = GlobalThreadPools.m69235fq(str)) != null && (executorServiceM69235fq instanceof ThreadPoolExecutor) && !C15164c.aYL.containsKey(executorServiceM69235fq)) {
                        C15164c.m69248a((ThreadPoolExecutor) executorServiceM69235fq, str);
                    }
                }
                int poolSize = 0;
                for (ThreadPoolExecutor threadPoolExecutor : C15164c.aYM.keySet()) {
                    String str2 = (String) C15164c.aYM.get(threadPoolExecutor);
                    poolSize += threadPoolExecutor.getPoolSize();
                    C15163b c15163bM69249b = C15164c.m69249b(threadPoolExecutor, str2);
                    if (c15163bM69249b != null) {
                        C14471c.m66823s(c15163bM69249b);
                    }
                }
                C15163b c15163b = new C15163b();
                c15163b.aYy = "total";
                c15163b.aYB = poolSize;
                C14471c.m66823s(c15163b);
                C15164c.m69243Oq();
                if (C15164c.aYI < C15164c.aYK) {
                    handler.postDelayed(this, C15164c.interval);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static C15163b m69249b(ThreadPoolExecutor threadPoolExecutor, String str) {
        if (threadPoolExecutor == 0) {
            return null;
        }
        C15163b c15163b = new C15163b();
        c15163b.aYy = str;
        c15163b.aYz = threadPoolExecutor.getCorePoolSize();
        c15163b.aYA = threadPoolExecutor.getMaximumPoolSize();
        c15163b.aYB = threadPoolExecutor.getPoolSize();
        c15163b.aYC = threadPoolExecutor.getActiveCount();
        c15163b.aYF = threadPoolExecutor.getQueue() == null ? 0 : threadPoolExecutor.getQueue().size();
        ConcurrentHashMap<ThreadPoolExecutor, Long> concurrentHashMap = aYL;
        long jLongValue = (!concurrentHashMap.containsKey(threadPoolExecutor) || concurrentHashMap.get(threadPoolExecutor) == null) ? 0L : concurrentHashMap.get(threadPoolExecutor).longValue();
        long completedTaskCount = threadPoolExecutor.getCompletedTaskCount();
        c15163b.aYE = completedTaskCount - jLongValue;
        concurrentHashMap.put(threadPoolExecutor, Long.valueOf(completedTaskCount));
        if (threadPoolExecutor instanceof InterfaceC15162c) {
            c15163b.aYD = ((InterfaceC15162c) threadPoolExecutor).mo69240Ou();
        } else {
            c15163b.aYD = 0L;
        }
        c15163b.aYG = SystemClock.elapsedRealtime() - startTime;
        c15163b.interval = interval;
        c15163b.aYH = aYJ;
        return c15163b;
    }

    /* JADX INFO: renamed from: fr */
    public static C15165d m69253fr(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            C15165d c15165d = new C15165d();
            c15165d.parseJson(jSONObject);
            return c15165d;
        } catch (Exception unused) {
            return null;
        }
    }
}
