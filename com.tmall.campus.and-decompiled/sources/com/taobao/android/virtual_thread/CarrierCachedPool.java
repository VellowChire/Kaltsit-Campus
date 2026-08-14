package com.taobao.android.virtual_thread;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes6.dex */
public interface CarrierCachedPool {
    void execute(Runnable runnable);

    Future<?> submit(Runnable runnable);

    <T> Future<T> submit(Runnable runnable, T t);

    <T> Future<T> submit(Callable<T> callable);
}
