package com.taobao.android.virtual_thread.adapter.task;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.arch.core.executor.TaskExecutor;
import com.taobao.android.virtual_thread.VirtualExecutors;
import com.taobao.android.virtual_thread.VirtualThread;
import com.taobao.android.virtual_thread.adapter.strategy.VirtualThreadStrategy;
import com.taobao.android.virtual_thread.adapter.task.RoomTask;
import com.taobao.android.virtual_thread.adapter.utils.Switcher;
import com.taobao.android.virtual_thread.logger.Logger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes6.dex */
public class RoomTask implements Task {
    private static final String TAG = "RoomTask";
    private final VirtualThreadStrategy strategy;
    private final Switcher switcher;

    public RoomTask(Switcher switcher, VirtualThreadStrategy virtualThreadStrategy) {
        this.switcher = switcher;
        this.strategy = virtualThreadStrategy;
    }

    @Override // com.taobao.android.virtual_thread.adapter.task.Task
    @SuppressLint({"RestrictedApi"})
    public void execute() {
        if (this.switcher.value("useRoomVirtualThread", this.strategy.virtualThreadDefaultValue())) {
            ArchTaskExecutor.getInstance().setDelegate(new DefaultTaskExecutor());
            Logger.m78509e(TAG, "succ");
        } else {
            Logger.m78509e(TAG, "failed");
        }
    }

    @SuppressLint({"RestrictedApi"})
    public static class DefaultTaskExecutor extends TaskExecutor {

        @Nullable
        private volatile Handler mMainHandler;
        private final Object mLock = new Object();
        private final ExecutorService mDiskIO = VirtualExecutors.newFixedVirtualThreadPool(2, new ThreadFactory() { // from class: com.taobao.android.virtual_thread.adapter.task.RoomTask$DefaultTaskExecutor$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return RoomTask.DefaultTaskExecutor.lambda$new$0(runnable);
            }
        });

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Thread lambda$new$0(Runnable runnable) {
            return new VirtualThread(runnable, "room");
        }

        @Override // androidx.arch.core.executor.TaskExecutor
        public void executeOnDiskIO(Runnable runnable) {
            this.mDiskIO.execute(runnable);
        }

        @Override // androidx.arch.core.executor.TaskExecutor
        public void postToMainThread(Runnable runnable) {
            if (this.mMainHandler == null) {
                synchronized (this.mLock) {
                    try {
                        if (this.mMainHandler == null) {
                            this.mMainHandler = new Handler(Looper.getMainLooper());
                        }
                    } finally {
                    }
                }
            }
            this.mMainHandler.post(runnable);
        }

        @Override // androidx.arch.core.executor.TaskExecutor
        public boolean isMainThread() {
            return Looper.getMainLooper().getThread() == Thread.currentThread();
        }
    }
}
