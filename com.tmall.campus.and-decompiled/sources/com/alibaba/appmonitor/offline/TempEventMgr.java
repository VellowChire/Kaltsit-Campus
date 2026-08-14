package com.alibaba.appmonitor.offline;

import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.SystemConfigMgr;
import com.alibaba.analytics.core.p032db.DBMgr;
import com.alibaba.analytics.core.p032db.Entity;
import com.alibaba.analytics.core.selfmonitor.CrashDispatcher;
import com.alibaba.analytics.core.selfmonitor.CrashListener;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.TaskExecutor;
import com.alibaba.analytics.utils.UTServerAppStatusTrigger;
import com.alibaba.appmonitor.event.EventRepo;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.appmonitor.model.Metric;
import com.byazt.p549nr.BaseConstants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes2.dex */
public class TempEventMgr implements UTServerAppStatusTrigger.UTServerAppStatusChangeCallback, CrashListener, SystemConfigMgr.IKVChangeListener {
    public static TempEventMgr instance = new TempEventMgr();
    public List<TempEvent> mAlarmEventLists = Collections.synchronizedList(new ArrayList());
    public List<TempEvent> mCounterEventLists = Collections.synchronizedList(new ArrayList());
    public List<TempEvent> mStatEventLists = Collections.synchronizedList(new ArrayList());
    public List<Metric> mMetricLists = Collections.synchronizedList(new ArrayList());
    public long mCurrentDuration = -2;
    public ScheduledFuture mStoreFuture = null;
    public ScheduledFuture mCommitFuture = null;
    public Runnable storeTask = new Runnable() { // from class: com.alibaba.appmonitor.offline.TempEventMgr.1
        @Override // java.lang.Runnable
        public void run() {
            TempEventMgr.this.store();
        }
    };
    public Runnable commitTask = new Runnable() { // from class: com.alibaba.appmonitor.offline.TempEventMgr.2
        @Override // java.lang.Runnable
        public void run() {
            TempEventMgr.this.commitEventsToComputer();
        }
    };

    @Override // com.alibaba.analytics.utils.UTServerAppStatusTrigger.UTServerAppStatusChangeCallback
    public void onForeground() {
    }

    public TempEventMgr() {
        UTServerAppStatusTrigger.registerCallback(this);
        CrashDispatcher.getInstance().addCrashListener(this);
        SystemConfigMgr.getInstance().register("offline_duration", this);
        TaskExecutor.getInstance().submit(new CleanTableTask());
        startCommitTask();
    }

    public static TempEventMgr getInstance() {
        return instance;
    }

    public void add(EventType eventType, TempEvent tempEvent) {
        if (EventType.ALARM == eventType) {
            this.mAlarmEventLists.add(tempEvent);
        } else if (EventType.COUNTER == eventType) {
            this.mCounterEventLists.add(tempEvent);
        } else if (EventType.STAT == eventType) {
            this.mStatEventLists.add(tempEvent);
        }
        if (this.mAlarmEventLists.size() >= 100 || this.mCounterEventLists.size() >= 100 || this.mStatEventLists.size() >= 100) {
            this.mStoreFuture = TaskExecutor.getInstance().schedule(null, this.storeTask, 0L);
            return;
        }
        ScheduledFuture scheduledFuture = this.mStoreFuture;
        if (scheduledFuture == null || (scheduledFuture != null && scheduledFuture.isDone())) {
            this.mStoreFuture = TaskExecutor.getInstance().schedule(this.mStoreFuture, this.storeTask, 30000L);
        }
    }

    public void add(Metric metric) {
        if (metric != null) {
            this.mMetricLists.add(metric);
        }
        if (this.mMetricLists.size() >= 100) {
            this.mStoreFuture = TaskExecutor.getInstance().schedule(null, this.storeTask, 0L);
        } else {
            this.mStoreFuture = TaskExecutor.getInstance().schedule(this.mStoreFuture, this.storeTask, 30000L);
        }
    }

    public Metric getMetric(String str, String str2) {
        List<? extends Entity> listFind = Variables.getInstance().getDbMgr().find(Metric.class, "module=\"" + str + "\" and monitor_point=\"" + str2 + "\"", null, 1);
        if (listFind == null || listFind.size() <= 0) {
            return null;
        }
        return (Metric) listFind.get(0);
    }

    public void store() {
        Logger.m1863d();
        clearAndStore(this.mAlarmEventLists);
        clearAndStore(this.mCounterEventLists);
        clearAndStore(this.mStatEventLists);
        clearAndSyncMetric(this.mMetricLists);
    }

    public final void clearAndStore(List<?> list) {
        ArrayList arrayList;
        if (list != null && list.size() > 0) {
            synchronized (list) {
                arrayList = new ArrayList(list);
                list.clear();
            }
            Variables.getInstance().getDbMgr().insert(arrayList);
        }
    }

    public final void clearAndSyncMetric(List<Metric> list) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        synchronized (list) {
            for (int i = 0; i < list.size(); i++) {
                try {
                    Metric metric = list.get(i);
                    Metric metric2 = getMetric(metric.getModule(), metric.getMonitorPoint());
                    if (metric2 != null) {
                        metric._id = metric2._id;
                        arrayList.add(metric);
                    } else {
                        arrayList2.add(metric);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            list.clear();
        }
        if (arrayList.size() > 0) {
            Variables.getInstance().getDbMgr().update(arrayList);
        }
        if (arrayList2.size() > 0) {
            Variables.getInstance().getDbMgr().insert(arrayList2);
        }
    }

    public List<? extends TempEvent> getExpireEvents(EventType eventType, int i) {
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - (getDuration() / 1000);
        return Variables.getInstance().getDbMgr().find(getCls(eventType), "commit_time<" + jCurrentTimeMillis, "access,sub_access,module,monitor_point", i);
    }

    public final Class<? extends Entity> getCls(EventType eventType) {
        if (EventType.ALARM == eventType) {
            return TempAlarm.class;
        }
        if (EventType.COUNTER == eventType) {
            return TempCounter.class;
        }
        if (EventType.STAT == eventType) {
            return TempStat.class;
        }
        return TempEvent.class;
    }

    @Override // com.alibaba.analytics.utils.UTServerAppStatusTrigger.UTServerAppStatusChangeCallback
    public void onBackground() {
        Logger.m1865d("TempEventMgr", "onBackground", Boolean.TRUE);
        this.mStoreFuture = TaskExecutor.getInstance().schedule(null, this.storeTask, 0L);
    }

    public final void commitEventsToComputer() {
        int i;
        Logger.m1863d();
        EventType[] eventTypeArrValues = EventType.values();
        int length = eventTypeArrValues.length;
        int i2 = 0;
        while (i2 < length) {
            EventType eventType = eventTypeArrValues[i2];
            while (true) {
                List<? extends TempEvent> expireEvents = getExpireEvents(eventType, 500);
                Logger.m1865d((String) null, "type", eventType, "events.size()", Integer.valueOf(expireEvents.size()));
                if (expireEvents.size() == 0) {
                    break;
                }
                int i3 = 0;
                while (i3 < expireEvents.size()) {
                    int i4 = C33853.$SwitchMap$com$alibaba$appmonitor$event$EventType[eventType.ordinal()];
                    if (i4 == 1) {
                        i = i2;
                        TempAlarm tempAlarm = (TempAlarm) expireEvents.get(i3);
                        if (tempAlarm.isSuccessEvent()) {
                            EventRepo.getRepo().alarmEventSuccessIncr(eventType.getEventId(), tempAlarm.module, tempAlarm.monitorPoint, tempAlarm.arg, Long.valueOf(tempAlarm.commitTime), tempAlarm.access, tempAlarm.accessSubType);
                        } else {
                            EventRepo.getRepo().alarmEventFailIncr(eventType.getEventId(), tempAlarm.module, tempAlarm.monitorPoint, tempAlarm.arg, tempAlarm.errCode, tempAlarm.errMsg, Long.valueOf(tempAlarm.commitTime), tempAlarm.access, tempAlarm.accessSubType);
                        }
                    } else if (i4 != 2) {
                        if (i4 == 3) {
                            TempStat tempStat = (TempStat) expireEvents.get(i3);
                            EventRepo.getRepo().commitStatEvent(eventType.getEventId(), tempStat.module, tempStat.monitorPoint, tempStat.getMeasureVauleSet(), tempStat.getDimensionValue());
                        }
                        i = i2;
                    } else {
                        TempCounter tempCounter = (TempCounter) expireEvents.get(i3);
                        i = i2;
                        EventRepo.getRepo().countEventCommit(eventType.getEventId(), tempCounter.module, tempCounter.monitorPoint, tempCounter.arg, tempCounter.value, Long.valueOf(tempCounter.commitTime), tempCounter.access, tempCounter.accessSubType);
                    }
                    i3++;
                    i2 = i;
                }
                delete(expireEvents);
            }
            i2++;
        }
    }

    /* JADX INFO: renamed from: com.alibaba.appmonitor.offline.TempEventMgr$3 */
    public static /* synthetic */ class C33853 {
        public static final /* synthetic */ int[] $SwitchMap$com$alibaba$appmonitor$event$EventType;

        static {
            int[] iArr = new int[EventType.values().length];
            $SwitchMap$com$alibaba$appmonitor$event$EventType = iArr;
            try {
                iArr[EventType.ALARM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$alibaba$appmonitor$event$EventType[EventType.COUNTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$alibaba$appmonitor$event$EventType[EventType.STAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public final void delete(List<? extends TempEvent> list) {
        Variables.getInstance().getDbMgr().delete(list);
    }

    @Override // com.alibaba.analytics.core.selfmonitor.CrashListener
    public void onCrash(Thread thread, Throwable th) {
        Logger.m1863d();
        store();
    }

    @Override // com.alibaba.analytics.core.config.SystemConfigMgr.IKVChangeListener
    public void onChange(String str, String str2) {
        if ("offline_duration".equalsIgnoreCase(str)) {
            startCommitTask();
        }
    }

    public final void startCommitTask() {
        long duration = getDuration();
        if (this.mCurrentDuration != duration) {
            this.mCurrentDuration = duration;
            this.mCommitFuture = TaskExecutor.getInstance().scheduleAtFixedRate(this.mCommitFuture, this.commitTask, this.mCurrentDuration);
        }
    }

    public final long getDuration() {
        int i = SystemConfigMgr.getInstance().getInt("offline_duration");
        return i <= 0 ? 21600000 : i <= 3600 ? BaseConstants.Time.HOUR : i * 1000;
    }

    public class CleanTableTask implements Runnable {
        public CleanTableTask() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TempEventMgr.this.clearTempAlarmTable();
            TempEventMgr.this.clearTempCounterTable();
            TempEventMgr.this.clearTempStatTable();
        }
    }

    public final void clearTempCounterTable() {
        clearEvent(TempCounter.class);
    }

    public final void clearTempAlarmTable() {
        clearEvent(TempAlarm.class);
    }

    public final void clearTempStatTable() {
        clearEvent(TempStat.class);
    }

    public final void clearEvent(Class<? extends Entity> cls) {
        clearExpiredEvent(cls);
        if (Variables.getInstance().getDbMgr().count(cls) > 50000) {
            clearEventByCount(cls, 10000);
        }
    }

    public final long clearEventByCount(Class<? extends Entity> cls, int i) {
        String tablename = Variables.getInstance().getDbMgr().getTablename(cls);
        DBMgr dbMgr = Variables.getInstance().getDbMgr();
        return dbMgr.delete(cls, " _id in ( select _id from " + tablename + "  ORDER BY  _id ASC LIMIT " + i + " )", null);
    }

    public final int clearExpiredEvent(Class<? extends Entity> cls) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -7);
        long timeInMillis = calendar.getTimeInMillis() / 1000;
        return Variables.getInstance().getDbMgr().delete(cls, "commit_time< " + timeInMillis, null);
    }
}
