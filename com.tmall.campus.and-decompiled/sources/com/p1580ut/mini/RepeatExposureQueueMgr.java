package com.p1580ut.mini;

import android.text.TextUtils;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.TaskExecutor;
import com.p1580ut.mini.UTPageHitHelper;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes8.dex */
class RepeatExposureQueueMgr implements Runnable {
    private static final String TAG = "RepeatExposureQueueMgr";
    private static final Map<String, String> EMPTY_MAP = new HashMap();
    private static RepeatExposureQueueMgr mRepeatExposureQueueMgr = new RepeatExposureQueueMgr();
    private boolean isRunning = false;
    private BlockingQueue<Map<String, String>> mQueueCache = new LinkedBlockingQueue();
    private HashSet<Integer> mExposureSet = new HashSet<>();
    private boolean isOpenLog = false;
    private Map<String, String> mSortMap = new TreeMap(new Comparator<String>() { // from class: com.ut.mini.RepeatExposureQueueMgr.1
        @Override // java.util.Comparator
        public int compare(String str, String str2) {
            return str.compareTo(str2);
        }
    });

    public static RepeatExposureQueueMgr getInstance() {
        return mRepeatExposureQueueMgr;
    }

    public synchronized void start() {
        if (!this.isRunning) {
            this.isRunning = true;
            TaskExecutor.getInstance().submit(getInstance());
            UTPageHitHelper.addPageChangerListener(new RepeatExposurePageChangerMonitor());
        }
    }

    public synchronized void stop() {
        if (this.isRunning) {
            this.isRunning = false;
            try {
                this.mQueueCache.clear();
                this.mExposureSet.clear();
            } catch (Exception unused) {
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int mapHashCode;
        int size = 0;
        while (true) {
            if (!this.isRunning && size <= 0) {
                return;
            }
            try {
                if (this.isOpenLog) {
                    Logger.m1865d(TAG, "------");
                    Logger.m1865d(TAG, "take mQueueCache size", Integer.valueOf(this.mQueueCache.size()));
                    Logger.m1865d(TAG, "mExposureSet size", Integer.valueOf(this.mExposureSet.size()));
                }
                Map<String, String> mapTake = this.mQueueCache.take();
                if (this.isOpenLog) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    mapHashCode = getMapHashCode(mapTake);
                    Logger.m1865d(TAG, "getMapHashCode cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                } else {
                    mapHashCode = getMapHashCode(mapTake);
                }
                if (mapHashCode == 0) {
                    Logger.m1865d(TAG, "clear ExposureSet");
                    this.mExposureSet.clear();
                } else if (this.mExposureSet.contains(Integer.valueOf(mapHashCode))) {
                    Logger.m1865d(TAG, "repeat Exposure");
                } else {
                    this.mExposureSet.add(Integer.valueOf(mapHashCode));
                    Logger.m1865d(TAG, "send Exposure");
                    UTAnalytics.getInstance().transferLog(mapTake);
                }
                size = this.mQueueCache.size();
                if (this.isOpenLog) {
                    Logger.m1865d(TAG, "isRunning", Boolean.valueOf(this.isRunning), "mQueueCache size", Integer.valueOf(size));
                }
            } catch (Throwable th) {
                Logger.m1865d("", th);
            }
        }
    }

    public void putExposureEvent(Map<String, String> map) {
        if (!this.isRunning || map == null || map.isEmpty()) {
            return;
        }
        this.mQueueCache.add(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void putClearEvent() {
        if (this.isRunning) {
            this.mQueueCache.add(EMPTY_MAP);
        }
    }

    private synchronized int getMapHashCode(Map<String, String> map) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    this.mSortMap.putAll(map);
                    StringBuilder sb = new StringBuilder();
                    for (Map.Entry<String, String> entry : this.mSortMap.entrySet()) {
                        String key = entry.getKey();
                        if (!TextUtils.isEmpty(key)) {
                            sb.append(key);
                        }
                        String value = entry.getValue();
                        if (!TextUtils.isEmpty(value)) {
                            sb.append(value);
                        }
                    }
                    this.mSortMap.clear();
                    return sb.toString().hashCode();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return 0;
    }

    public static class RepeatExposurePageChangerMonitor implements UTPageHitHelper.PageChangeListener {
        @Override // com.ut.mini.UTPageHitHelper.PageChangeListener
        public void onPageAppear(Object obj) {
            RepeatExposureQueueMgr.getInstance().putClearEvent();
        }

        @Override // com.ut.mini.UTPageHitHelper.PageChangeListener
        public void onPageDisAppear(Object obj) {
            RepeatExposureQueueMgr.getInstance().putClearEvent();
        }
    }
}
