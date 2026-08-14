package android.taobao.windvane.thread;

import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public interface IWVThreadPool {
    void execute(Runnable runnable);

    Future<?> submit(Runnable runnable);
}
