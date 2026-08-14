package com.taobao.android.virtual_thread.rxjava.schedulers;

import com.taobao.android.virtual_thread.VirtualThreadFactory;
import io.reactivex.Scheduler;

/* JADX INFO: loaded from: classes6.dex */
public final class NewVirtualThreadScheduler extends Scheduler {
    private static final NewVirtualThreadScheduler INSTANCE = new NewVirtualThreadScheduler();
    private static final String THREAD_NAME_PREFIX = "RxNewThreadScheduler";
    private static final String KEY_NEWTHREAD_PRIORITY = "rx2.newthread-priority";
    private static final VirtualThreadFactory THREAD_FACTORY = new RxVirtualThreadFactory(THREAD_NAME_PREFIX, Math.max(1, Math.min(10, Integer.getInteger(KEY_NEWTHREAD_PRIORITY, 5).intValue())));

    public static NewVirtualThreadScheduler instance() {
        return INSTANCE;
    }

    private NewVirtualThreadScheduler() {
    }

    public Scheduler.Worker createWorker() {
        return new NewThreadWorker(THREAD_FACTORY);
    }
}
