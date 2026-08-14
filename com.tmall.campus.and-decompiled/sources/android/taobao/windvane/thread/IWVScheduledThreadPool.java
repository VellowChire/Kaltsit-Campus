package android.taobao.windvane.thread;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes.dex */
public interface IWVScheduledThreadPool extends IWVThreadPool {
    ScheduledFuture<?> schedule(Runnable runnable, long j);
}
