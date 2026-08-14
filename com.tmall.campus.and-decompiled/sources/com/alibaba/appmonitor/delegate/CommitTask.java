package com.alibaba.appmonitor.delegate;

import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.TaskExecutor;
import com.alibaba.appmonitor.event.EventRepo;
import com.alibaba.appmonitor.event.EventType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes2.dex */
public class CommitTask implements Runnable {
    public static boolean init = false;
    public static HashMap<Integer, ScheduledFuture> mFutureMap = new HashMap<>();
    public static Map<Integer, CommitTask> uploadTasks;
    public int eventId;
    public int interval;
    public long startTime = System.currentTimeMillis();

    public static void init() {
        if (init) {
            return;
        }
        Logger.m1865d("CommitTask", "init StatisticsAlarmEvent");
        uploadTasks = new ConcurrentHashMap();
        for (EventType eventType : EventType.values()) {
            if (eventType.isOpen()) {
                int eventId = eventType.getEventId();
                CommitTask commitTask = new CommitTask(eventId, eventType.getForegroundStatisticsInterval() * 1000);
                uploadTasks.put(Integer.valueOf(eventId), commitTask);
                mFutureMap.put(Integer.valueOf(eventId), TaskExecutor.getInstance().schedule(mFutureMap.get(Integer.valueOf(eventId)), commitTask, commitTask.interval));
            }
        }
        init = true;
    }

    public static void destroy() {
        Iterator<Integer> it = mFutureMap.keySet().iterator();
        while (it.hasNext()) {
            ScheduledFuture scheduledFuture = mFutureMap.get(it.next());
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                scheduledFuture.cancel(true);
            }
        }
        init = false;
        uploadTasks = null;
        mFutureMap.clear();
    }

    public static void setStatisticsInterval(int i, int i2) {
        synchronized (uploadTasks) {
            try {
                CommitTask commitTask = uploadTasks.get(Integer.valueOf(i));
                if (commitTask == null) {
                    if (i2 > 0) {
                        CommitTask commitTask2 = new CommitTask(i, i2 * 1000);
                        uploadTasks.put(Integer.valueOf(i), commitTask2);
                        mFutureMap.put(Integer.valueOf(i), TaskExecutor.getInstance().schedule(mFutureMap.get(Integer.valueOf(i)), commitTask2, commitTask2.interval));
                    }
                } else if (i2 > 0) {
                    int i3 = i2 * 1000;
                    if (commitTask.interval != i3) {
                        commitTask.interval = i3;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j = ((long) commitTask.interval) - (jCurrentTimeMillis - commitTask.startTime);
                        if (j < 0) {
                            j = 0;
                        }
                        ScheduledFuture scheduledFuture = mFutureMap.get(Integer.valueOf(i));
                        TaskExecutor.getInstance().schedule(scheduledFuture, commitTask, j);
                        mFutureMap.put(Integer.valueOf(i), scheduledFuture);
                        commitTask.startTime = jCurrentTimeMillis;
                    }
                } else {
                    uploadTasks.remove(Integer.valueOf(i));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public CommitTask(int i, int i2) {
        this.eventId = i;
        this.interval = i2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Logger.m1865d("CommitTask", "check&commit event", Integer.valueOf(this.eventId));
        EventRepo.getRepo().uploadEvent(this.eventId);
        if (uploadTasks.containsValue(this)) {
            this.startTime = System.currentTimeMillis();
            mFutureMap.put(Integer.valueOf(this.eventId), TaskExecutor.getInstance().schedule(mFutureMap.get(Integer.valueOf(this.eventId)), this, this.interval));
        }
    }

    public static void uploadAllEvent() {
        for (EventType eventType : EventType.values()) {
            EventRepo.getRepo().uploadEvent(eventType.getEventId());
        }
    }
}
