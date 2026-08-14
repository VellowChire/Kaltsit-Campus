package com.taobao.rxm.schedule;

/* JADX INFO: loaded from: classes6.dex */
public class MasterThrottlingScheduler implements ThrottlingScheduler, ExecutorStateInspector, ScheduledActionListener {
    public int mCurrentRunning;
    public final Scheduler mHostScheduler;
    public int mMaxRunningCount;
    public final CentralSchedulerQueue mScheduleQueue;

    public MasterThrottlingScheduler(Scheduler scheduler, int i, int i2, int i3) {
        this.mHostScheduler = scheduler;
        this.mMaxRunningCount = i;
        this.mScheduleQueue = new CentralSchedulerQueue(this, i2, i3);
    }

    @Override // com.taobao.rxm.schedule.ExecutorStateInspector
    public synchronized boolean isNotFull() {
        return this.mCurrentRunning < this.mMaxRunningCount;
    }

    public final void handleReject(ScheduledAction scheduledAction) {
        scheduledAction.run();
    }

    public final void scheduleInner(ScheduledAction scheduledAction, boolean z) {
        int iMoveIn;
        synchronized (this) {
            try {
                iMoveIn = this.mScheduleQueue.moveIn(scheduledAction, z);
                if (iMoveIn != 3) {
                    this.mCurrentRunning++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iMoveIn == 1) {
            this.mHostScheduler.schedule(scheduledAction);
        } else if (iMoveIn == 2) {
            handleReject(scheduledAction);
        }
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public void schedule(ScheduledAction scheduledAction) {
        scheduledAction.setMasterActionListener(this);
        scheduleInner(scheduledAction, true);
    }

    private void checkRunningCount() {
        ScheduledAction scheduledAction;
        ScheduledAction scheduledAction2 = ScheduledAction.sActionCallerThreadLocal.get();
        while (true) {
            synchronized (this) {
                try {
                    scheduledAction = (this.mCurrentRunning < this.mMaxRunningCount || this.mScheduleQueue.reachPatienceCapacity()) ? (ScheduledAction) this.mScheduleQueue.poll() : null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (scheduledAction == null) {
                return;
            }
            scheduleInner(scheduledAction, false);
            ScheduledAction.sActionCallerThreadLocal.set(scheduledAction2);
        }
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public synchronized String getStatus() {
        return "MasterThrottling[running=" + this.mCurrentRunning + ", max=" + this.mMaxRunningCount + "]," + this.mHostScheduler.getStatus();
    }

    @Override // com.taobao.rxm.schedule.Scheduler
    public synchronized boolean isScheduleMainThread() {
        return this.mHostScheduler.isScheduleMainThread();
    }

    @Override // com.taobao.rxm.schedule.ScheduledActionListener
    public void onActionFinished(ScheduledAction scheduledAction) {
        synchronized (this) {
            this.mCurrentRunning--;
        }
        checkRunningCount();
    }
}
