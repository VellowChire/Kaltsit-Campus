package p007cj.mobile.p015wm.okserver.download;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p007cj.mobile.p015wm.okserver.task.PriorityBlockingQueue;
import p007cj.mobile.p015wm.okserver.task.XExecutor;

/* JADX INFO: loaded from: classes.dex */
public class DownloadThreadPool {
    public static final int KEEP_ALIVE_TIME = 1;
    public static final int MAX_POOL_SIZE = 5;
    public static final TimeUnit UNIT = TimeUnit.HOURS;
    public int corePoolSize = 3;
    public XExecutor executor;

    public void execute(Runnable runnable) {
        if (runnable != null) {
            getExecutor().execute(runnable);
        }
    }

    public XExecutor getExecutor() {
        if (this.executor == null) {
            synchronized (DownloadThreadPool.class) {
                try {
                    if (this.executor == null) {
                        this.executor = new XExecutor(this.corePoolSize, 5, 1L, UNIT, new PriorityBlockingQueue(), Executors.defaultThreadFactory(), new ThreadPoolExecutor.DiscardPolicy());
                    }
                } finally {
                }
            }
        }
        return this.executor;
    }

    public void remove(Runnable runnable) {
        if (runnable != null) {
            getExecutor().remove(runnable);
        }
    }

    public void setCorePoolSize(int i) {
        if (i <= 0) {
            i = 1;
        }
        if (i > 5) {
            i = 5;
        }
        this.corePoolSize = i;
    }
}
