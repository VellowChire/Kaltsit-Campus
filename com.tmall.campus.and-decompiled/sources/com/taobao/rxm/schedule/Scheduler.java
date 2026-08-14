package com.taobao.rxm.schedule;

/* JADX INFO: loaded from: classes6.dex */
public interface Scheduler {
    String getStatus();

    boolean isScheduleMainThread();

    void schedule(ScheduledAction scheduledAction);
}
