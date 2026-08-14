package com.taobao.rxm.schedule;

import android.os.Handler;
import android.os.Looper;
import com.taobao.rxm.common.RxModel4Phenix;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes6.dex */
public class UiThreadSchedulerFront implements Scheduler, Runnable {
    public static final long INIT_POST_TIME = System.currentTimeMillis();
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
        int recursiveDepth = limitMainThreadRecursiveDepth() ? RxModel4Phenix.getRecursiveDepth() : 10;
        int i = this.mCurrRecursiveDepth + 1;
        this.mCurrRecursiveDepth = i;
        if (i > recursiveDepth || this.mCostTime > 8) {
            this.mCurrRecursiveDepth = 0;
            this.mCostTime = 0L;
            synchronized (this) {
                try {
                    if (this.mPriorityQueue.size() > 0) {
                        if (isUsePostAtFront()) {
                            this.mHandler.postAtFrontOfQueue(this);
                        } else {
                            this.mHandler.post(this);
                        }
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
        if (RxModel4Phenix.useNormalPostUI()) {
            useNormalPostUI(scheduledAction);
            return;
        }
        this.mPriorityQueue.add(scheduledAction);
        if (!this.mExecutionInProgress && !this.mPriorityQueue.isEmpty()) {
            this.mExecutionInProgress = true;
            if (isUsePostAtFront()) {
                this.mHandler.postAtFrontOfQueue(this);
            } else {
                this.mHandler.post(this);
            }
        }
    }

    public final void useNormalPostUI(ScheduledAction scheduledAction) {
        if (isUsePostAtFront()) {
            this.mHandler.postAtFrontOfQueue(scheduledAction);
        } else {
            this.mHandler.post(scheduledAction);
        }
        if (this.mPriorityQueue.isEmpty() || this.mExecutionInProgress) {
            return;
        }
        if (isUsePostAtFront()) {
            this.mHandler.postAtFrontOfQueue(this);
        } else {
            this.mHandler.post(this);
        }
    }

    public final boolean isUsePostAtFront() {
        if (RxModel4Phenix.isDisableCountdown()) {
            return RxModel4Phenix.isUsePostAtFront();
        }
        return RxModel4Phenix.isUsePostAtFront() && System.currentTimeMillis() - INIT_POST_TIME < 4000;
    }

    public final boolean limitMainThreadRecursiveDepth() {
        return RxModel4Phenix.limitThreadRecursiveDepth();
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public String getStatus() {
        return "ui thread scheduler status:\nqueue size:" + getQueueSize() + "\nexecuting:" + this.mExecutionInProgress;
    }

    public int getQueueSize() {
        return this.mPriorityQueue.size();
    }
}
