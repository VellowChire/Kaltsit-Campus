package com.taobao.rxm.schedule;

import android.os.Handler;
import android.os.Looper;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes6.dex */
public class UiThreadScheduler implements Scheduler, Runnable {
    public long mCostTime;
    public int mCurrRecursiveDepth;
    public boolean mExecutionInProgress;
    public final PriorityQueue<ScheduledAction> mPriorityQueue = new PriorityQueue<>(200);
    public final Handler mHandler = new Handler(Looper.getMainLooper());

    @Override // com.taobao.rxm.schedule.Scheduler
    public boolean isScheduleMainThread() {
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        ScheduledAction scheduledActionPoll;
        int i = this.mCurrRecursiveDepth + 1;
        this.mCurrRecursiveDepth = i;
        if (i > 10 || this.mCostTime > 8) {
            this.mCurrRecursiveDepth = 0;
            this.mCostTime = 0L;
            synchronized (this) {
                try {
                    if (this.mPriorityQueue.size() > 0) {
                        this.mHandler.post(this);
                    } else {
                        this.mExecutionInProgress = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        synchronized (this) {
            scheduledActionPoll = this.mPriorityQueue.poll();
        }
        if (scheduledActionPoll != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            scheduledActionPoll.run();
            this.mCostTime += System.currentTimeMillis() - jCurrentTimeMillis;
            run();
            return;
        }
        synchronized (this) {
            this.mExecutionInProgress = false;
        }
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public synchronized void schedule(ScheduledAction scheduledAction) {
        this.mPriorityQueue.add(scheduledAction);
        if (!this.mExecutionInProgress && !this.mPriorityQueue.isEmpty()) {
            this.mExecutionInProgress = true;
            this.mHandler.post(this);
        }
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public String getStatus() {
        return "ui thread scheduler status:\nqueue size:" + getQueueSize() + "\nexecuting:" + this.mExecutionInProgress;
    }

    public int getQueueSize() {
        return this.mPriorityQueue.size();
    }
}
