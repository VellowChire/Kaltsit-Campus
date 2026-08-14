package android.taobao.windvane.thread;

import android.taobao.windvane.util.TaoLog;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class WVExecutor {
    public static volatile WVExecutor sInstance;
    public final ExecutorService mExecutorService;

    public WVExecutor() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 5L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new WVThreadFactory("WVExecutor"));
        this.mExecutorService = threadPoolExecutor;
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static WVExecutor getInstance() {
        if (sInstance == null) {
            synchronized (WVExecutor.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new WVExecutor();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public void runOnBackground(Runnable runnable) {
        this.mExecutorService.execute(runnable);
        TaoLog.m19e("WVExecutor", "runOnBackground");
    }
}
