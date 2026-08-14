package com.taobao.android.virtual_thread;

import androidx.annotation.Keep;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class CarrierCachedPoolImpl implements CarrierCachedPool {
    private static final CarrierCachedPool INSTANCE = new CarrierCachedPoolImpl();
    private int sCount = 0;
    private final ThreadPoolExecutor services = new ThreadPoolExecutor(10, Integer.MAX_VALUE, 2, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.taobao.android.virtual_thread.CarrierCachedPoolImpl$$ExternalSyntheticLambda0
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return this.f$0.lambda$new$0(runnable);
        }
    });

    private CarrierCachedPoolImpl() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Thread lambda$new$0(Runnable runnable) {
        StringBuilder sb = new StringBuilder();
        sb.append("ca-");
        int i = this.sCount;
        this.sCount = i + 1;
        sb.append(i);
        return new Carrier(runnable, sb.toString());
    }

    public static CarrierCachedPool instance() {
        return INSTANCE;
    }

    @Override // com.taobao.android.virtual_thread.CarrierCachedPool
    public void execute(Runnable runnable) {
        this.services.execute(runnable);
    }

    @Override // com.taobao.android.virtual_thread.CarrierCachedPool
    public Future<?> submit(Runnable runnable) {
        return this.services.submit(runnable);
    }

    @Override // com.taobao.android.virtual_thread.CarrierCachedPool
    public <T> Future<T> submit(Callable<T> callable) {
        return this.services.submit(callable);
    }

    @Override // com.taobao.android.virtual_thread.CarrierCachedPool
    public <T> Future<T> submit(Runnable runnable, T t) {
        return this.services.submit(runnable, t);
    }

    public int getActiveCount() {
        return this.services.getActiveCount();
    }

    public String toString() {
        return this.services.toString();
    }
}
