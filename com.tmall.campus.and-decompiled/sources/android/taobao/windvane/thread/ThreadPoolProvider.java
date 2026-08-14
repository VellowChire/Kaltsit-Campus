package android.taobao.windvane.thread;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class ThreadPoolProvider {
    public static final IWVThreadPool threadPool = new WVThreadPoolNew(5, "wv-vthread-");
    public static final IWVScheduledThreadPool sUCThreadPool = new WVScheduledThreadPool(5, "u4sdk-pool-");

    @NonNull
    public static IWVThreadPool getThreadPool() {
        return threadPool;
    }

    @NonNull
    public static IWVScheduledThreadPool getUCThreadPool() {
        return sUCThreadPool;
    }
}
