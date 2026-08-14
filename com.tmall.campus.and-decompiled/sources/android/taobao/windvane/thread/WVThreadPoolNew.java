package android.taobao.windvane.thread;

import androidx.annotation.NonNull;
import com.taobao.android.virtual_thread.face.ThreadNameFactory;
import com.taobao.android.virtual_thread.face.VExecutors;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class WVThreadPoolNew implements IWVThreadPool {
    public static final AtomicInteger THREAD_COUNT = new AtomicInteger(0);
    public final ExecutorService executor;

    public WVThreadPoolNew(int i, final String str) {
        this.executor = VExecutors.newFixedThreadPool(i, new ThreadNameFactory() { // from class: android.taobao.windvane.thread.WVThreadPoolNew.1
            @Override // com.taobao.android.virtual_thread.face.ThreadNameFactory
            @NonNull
            public String newThreadName() {
                return str + WVThreadPoolNew.THREAD_COUNT.getAndIncrement();
            }
        });
    }

    @Override // android.taobao.windvane.thread.IWVThreadPool
    public Future<?> submit(Runnable runnable) {
        return this.executor.submit(runnable);
    }

    @Override // android.taobao.windvane.thread.IWVThreadPool
    public void execute(Runnable runnable) {
        this.executor.execute(runnable);
    }
}
