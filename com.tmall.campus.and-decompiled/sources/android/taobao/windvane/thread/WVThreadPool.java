package android.taobao.windvane.thread;

import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class WVThreadPool {
    public static final int CORE_POOL_SIZE;
    public static final int CPU_COUNT;
    public static final int MAX_POOL_SIZE;
    public static String TAG = "WVThreadPool";
    public static WVThreadPool threadManager;
    public ExecutorService executor = null;
    public LinkedHashMap<String, Future> tasks = new LinkedHashMap<>(CORE_POOL_SIZE - 1);

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        CPU_COUNT = iAvailableProcessors;
        CORE_POOL_SIZE = iAvailableProcessors + 1;
        MAX_POOL_SIZE = (iAvailableProcessors * 2) + 1;
    }

    public static WVThreadPool getInstance() {
        if (threadManager == null) {
            synchronized (WVThreadPool.class) {
                try {
                    if (threadManager == null) {
                        threadManager = new WVThreadPool();
                    }
                } finally {
                }
            }
        }
        return threadManager;
    }

    public void execute(Runnable runnable) {
        execute(runnable, null);
    }

    public void execute(Runnable runnable, String str) {
        if (this.executor == null) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(CORE_POOL_SIZE, MAX_POOL_SIZE, 5L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new WVThreadFactory(TAG));
            this.executor = threadPoolExecutor;
            try {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (runnable == null) {
            TaoLog.m25w(TAG, "execute task is null.");
            return;
        }
        refreshTaskMap();
        if (!TextUtils.isEmpty(str)) {
            if (this.tasks.size() != 0 && this.tasks.size() == CORE_POOL_SIZE - 1 && !this.tasks.containsKey(str)) {
                String str2 = (String) this.tasks.keySet().toArray()[0];
                Future futureRemove = this.tasks.remove(str2);
                if (futureRemove != null) {
                    futureRemove.cancel(true);
                }
                this.tasks.put(str, this.executor.submit(runnable));
                TaoLog.m17d(TAG, "remove first task:[" + str2 + "]");
            } else {
                Future futurePut = this.tasks.put(str, this.executor.submit(runnable));
                if (futurePut != null) {
                    futurePut.cancel(true);
                }
                TaoLog.m17d(TAG, "overlap the same name task:[" + str + "]");
            }
        } else {
            this.executor.execute(runnable);
        }
        TaoLog.m17d(TAG, "activeTask count after:" + ((ThreadPoolExecutor) this.executor).getActiveCount());
    }

    public final void refreshTaskMap() {
        if (this.tasks.size() == 0) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(((ThreadPoolExecutor) this.executor).getActiveCount());
        for (Map.Entry<String, Future> entry : this.tasks.entrySet()) {
            if (!entry.getValue().isDone()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.tasks.clear();
        this.tasks.putAll(linkedHashMap);
    }
}
