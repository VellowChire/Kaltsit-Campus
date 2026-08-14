package com.taobao.rxm.schedule;

import android.os.Handler;
import java.util.PriorityQueue;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes6.dex */
public class CustomScheduler implements Scheduler, Runnable {
    public ExecutorService mExecutorService;
    public Handler mHandler;
    public final PriorityQueue<ScheduledAction> mPriorityQueue = new PriorityQueue<>(200);

    @Override // com.taobao.rxm.schedule.Scheduler
    public boolean isScheduleMainThread() {
        return false;
    }

    public CustomScheduler(ExecutorService executorService) {
        this.mExecutorService = executorService;
    }

    public CustomScheduler(Handler handler) {
        this.mHandler = handler;
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public synchronized void schedule(ScheduledAction scheduledAction) {
        try {
            this.mPriorityQueue.add(scheduledAction);
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.post(this);
            } else {
                ExecutorService executorService = this.mExecutorService;
                if (executorService != null) {
                    executorService.submit(scheduledAction);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public String getStatus() {
        return "CustomScheduler:\nqueue size:" + getQueueSize();
    }

    public int getQueueSize() {
        return this.mPriorityQueue.size();
    }

    @Override // java.lang.Runnable
    public void run() {
        ScheduledAction scheduledActionPoll;
        synchronized (this) {
            scheduledActionPoll = this.mPriorityQueue.poll();
        }
        if (scheduledActionPoll != null) {
            scheduledActionPoll.run();
            run();
        }
    }
}
