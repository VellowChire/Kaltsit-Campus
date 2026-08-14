package com.alibaba.analytics.core.store;

import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.TaskExecutor;
import com.alibaba.analytics.utils.UTServerAppStatusTrigger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes2.dex */
public class LogStoreMgr implements UTServerAppStatusTrigger.UTServerAppStatusChangeCallback {
    public static LogStoreMgr mInstance = new LogStoreMgr();
    public static int logCount = 0;
    public static final Object Lock_Object = new Object();
    public static final Object Logs_Lock_Object = new Object();
    public List<Log> mLogs = new CopyOnWriteArrayList();
    public List<ILogChangeListener> mLogChangeListeners = Collections.synchronizedList(new ArrayList());
    public ScheduledFuture mStoreFuture = null;
    public Runnable mStoreTask = new Runnable() { // from class: com.alibaba.analytics.core.store.LogStoreMgr.1
        @Override // java.lang.Runnable
        public void run() {
            LogStoreMgr.this.store();
        }
    };
    public ILogStore mStore = new LogSqliteStore(Variables.getInstance().getContext());

    @Override // com.alibaba.analytics.utils.UTServerAppStatusTrigger.UTServerAppStatusChangeCallback
    public void onForeground() {
    }

    public LogStoreMgr() {
        TaskExecutor.getInstance().submit(new CleanDbTask());
        UTServerAppStatusTrigger.registerCallback(this);
    }

    public static LogStoreMgr getInstance() {
        return mInstance;
    }

    public void add(Log log) {
        int size;
        if (Logger.isDebug()) {
            Logger.m1869i("LogStoreMgr", "Log", log.getContent());
        }
        synchronized (Logs_Lock_Object) {
            this.mLogs.add(log);
            size = this.mLogs.size();
        }
        if (size >= 45 || Variables.getInstance().isRealTimeDebug()) {
            this.mStoreFuture = TaskExecutor.getInstance().schedule(null, this.mStoreTask, 0L);
        } else {
            ScheduledFuture scheduledFuture = this.mStoreFuture;
            if (scheduledFuture == null || scheduledFuture.isDone()) {
                this.mStoreFuture = TaskExecutor.getInstance().schedule(this.mStoreFuture, this.mStoreTask, 5000L);
            }
        }
        synchronized (Lock_Object) {
            try {
                int i = logCount + 1;
                logCount = i;
                if (i > 5000) {
                    logCount = 0;
                    TaskExecutor.getInstance().submit(new CleanLogTask());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addLogAndSave(Log log) {
        add(log);
        store();
    }

    public int delete(List<Log> list) {
        return this.mStore.delete(list);
    }

    public void updateLogPriority(List<Log> list) {
        this.mStore.updateLogPriority(list);
    }

    public List<Log> get(int i) {
        return this.mStore.get(i);
    }

    public void store() {
        ArrayList arrayList;
        try {
            synchronized (Logs_Lock_Object) {
                try {
                    if (this.mLogs.size() > 0) {
                        arrayList = new ArrayList(this.mLogs);
                        this.mLogs.clear();
                    } else {
                        arrayList = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (arrayList == null || arrayList.size() <= 0) {
                return;
            }
            this.mStore.insert(arrayList);
            dispatcherLogChangeEvent(1, arrayList.size());
        } catch (Throwable th2) {
            android.util.Log.w("LogStoreMgr", "", th2);
        }
    }

    public long dbCount() {
        return this.mStore.count();
    }

    public void registerLogChangeListener(ILogChangeListener iLogChangeListener) {
        this.mLogChangeListeners.add(iLogChangeListener);
    }

    public void unRegisterChangeListener(ILogChangeListener iLogChangeListener) {
        this.mLogChangeListeners.remove(iLogChangeListener);
    }

    public final void dispatcherLogChangeEvent(int i, int i2) {
        for (int i3 = 0; i3 < this.mLogChangeListeners.size(); i3++) {
            ILogChangeListener iLogChangeListener = this.mLogChangeListeners.get(i3);
            if (iLogChangeListener != null) {
                if (i == 1) {
                    iLogChangeListener.onInsert(i2, dbCount());
                } else if (i == 2) {
                    iLogChangeListener.onDelete(i2, dbCount());
                }
            }
        }
    }

    public final int clearOldLogByTime() {
        Logger.m1863d();
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -3);
        return this.mStore.clearOldLogByField("time", String.valueOf(calendar.getTimeInMillis()));
    }

    public final int clearOldLogByCount(int i) {
        int iClearOldLogByCount;
        if (i > 9000) {
            iClearOldLogByCount = this.mStore.clearOldLogByCount(i - 8000);
        } else {
            iClearOldLogByCount = 0;
        }
        Logger.m1865d("LogStoreMgr", "clearOldLogByCount", Integer.valueOf(iClearOldLogByCount));
        return i;
    }

    @Override // com.alibaba.analytics.utils.UTServerAppStatusTrigger.UTServerAppStatusChangeCallback
    public void onBackground() {
        Logger.m1865d("LogStoreMgr", "onBackground", Boolean.TRUE);
        this.mStoreFuture = TaskExecutor.getInstance().schedule(null, this.mStoreTask, 0L);
    }

    public class CleanDbTask implements Runnable {
        public CleanDbTask() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Logger.m1863d();
            LogStoreMgr.this.clearOldLogByTime();
            int iCount = LogStoreMgr.this.mStore.count();
            if (iCount > 9000) {
                LogStoreMgr.this.clearOldLogByCount(iCount);
            }
        }
    }

    public class CleanLogTask implements Runnable {
        public CleanLogTask() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Logger.m1865d("LogStoreMgr", "CleanLogTask");
            int iCount = LogStoreMgr.this.mStore.count();
            if (iCount > 9000) {
                LogStoreMgr.this.clearOldLogByCount(iCount);
            }
        }
    }
}
