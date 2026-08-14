package p007cj.mobile;

import android.util.Pair;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _lq {

    /* JADX INFO: renamed from: _a */
    public static final ConcurrentHashMap f1810_a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: _b */
    public static final C1641_b f1811_b = new C1641_b(TimeUnit.SECONDS, new ArrayBlockingQueue(30), new ThreadFactoryC1640_a(), new ThreadPoolExecutor.DiscardOldestPolicy());

    /* JADX INFO: renamed from: cj.mobile._lq$_a */
    public class ThreadFactoryC1640_a implements ThreadFactory {

        /* JADX INFO: renamed from: _a */
        public final AtomicInteger f1812_a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            StringBuilder sbM779_a = _ib.m779_a("ClassRegular-");
            sbM779_a.append(this.f1812_a.getAndIncrement());
            Thread thread = new Thread(runnable, sbM779_a.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: renamed from: cj.mobile._lq$_b */
    public class C1641_b extends ThreadPoolExecutor {
        public C1641_b(TimeUnit timeUnit, ArrayBlockingQueue arrayBlockingQueue, ThreadFactoryC1640_a threadFactoryC1640_a, ThreadPoolExecutor.DiscardOldestPolicy discardOldestPolicy) {
            super(4, 8, 30L, timeUnit, arrayBlockingQueue, threadFactoryC1640_a, discardOldestPolicy);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public final void beforeExecute(Thread thread, Runnable runnable) {
            super.beforeExecute(thread, runnable);
            allowCoreThreadTimeOut(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2  */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair m898_a(HashMap map, String str, C1687_p c1687_p, int i) {
        String strGroup;
        Matcher matcher;
        Pattern patternCompile;
        String strM1220_c;
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            List<String> list = (List) entry.getValue();
            if (list != null) {
                for (String str3 : list) {
                    if (str == null || str.isEmpty() || str3 == null || str3.isEmpty()) {
                        strGroup = "";
                    } else {
                        try {
                            String strM1220_c2 = C1973_a.m1220_c(str);
                            ConcurrentHashMap concurrentHashMap = f1810_a;
                            Pattern pattern = (Pattern) concurrentHashMap.get(strM1220_c2);
                            if (pattern == null) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                try {
                                    strM1220_c = C1973_a.m1220_c(str);
                                } catch (Exception e) {
                                    e = e;
                                    patternCompile = null;
                                }
                                if (concurrentHashMap.containsKey(strM1220_c)) {
                                    pattern = null;
                                    Logger.m1205e("miss Pattern, cost parse rule time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                                } else {
                                    patternCompile = Pattern.compile(str);
                                    if (patternCompile != null) {
                                        try {
                                            concurrentHashMap.put(strM1220_c, patternCompile);
                                        } catch (Exception e2) {
                                            e = e2;
                                            e.printStackTrace();
                                        }
                                    }
                                    pattern = patternCompile;
                                    Logger.m1205e("miss Pattern, cost parse rule time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                                }
                            }
                            if (pattern != null && (matcher = pattern.matcher(str3)) != null && matcher.find()) {
                                strGroup = matcher.group(1);
                            }
                        } catch (Exception e3) {
                            e3.printStackTrace();
                            Logger.m1205e(e3.getMessage());
                        }
                    }
                    if (strGroup != null && strGroup.length() > 0) {
                        if (2 == i) {
                            c1687_p.f2327_q = str2;
                            c1687_p.f2328_r = strGroup;
                        } else if (1 == i) {
                            c1687_p.f2329_s = strGroup;
                        }
                        return new Pair(str2, list);
                    }
                }
            }
        }
        return null;
    }
}
