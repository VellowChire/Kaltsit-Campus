package com.alibaba.analytics.core.logbuilder;

import android.text.TextUtils;
import com.alibaba.analytics.core.config.SystemConfigMgr;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.utils.Logger;
import com.anythink.core.api.ErrorCode;
import com.taobao.android.weex_framework.MUSAppMonitor;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class SessionTimeAndIndexMgr {
    public static SessionTimeAndIndexMgr instance = new SessionTimeAndIndexMgr();
    public long mSessionTime;
    public String mSessionTimeString;
    public String mStartTime = "";
    public final AtomicInteger mOldLogIndex = new AtomicInteger(0);
    public final AtomicInteger mAllLogIndex = new AtomicInteger(0);
    public final Set<String> mNotInAllLogIndexEventIdSet = new HashSet();
    public final Set<String> mEventIdSet = new HashSet();
    public final HashMap<String, AtomicInteger> mEventIdIndexMap = new HashMap<>();
    public final AtomicInteger mOtherLogIndex = new AtomicInteger(0);

    public static SessionTimeAndIndexMgr getInstance() {
        return instance;
    }

    public SessionTimeAndIndexMgr() {
        init();
    }

    public synchronized long getSessionTimestamp() {
        return this.mSessionTime;
    }

    public synchronized void sessionTimeout() {
        Logger.m1865d("SessionTimeAndIndexMgr", "changeSession");
        init();
    }

    public synchronized void putLogMap(String str, Map<String, String> map) {
        int iIncrementAndGet;
        int iIncrementAndGet2;
        long j;
        if (map == null) {
            try {
                map = new HashMap<>();
            } catch (Throwable th) {
                throw th;
            }
        }
        if ("1".equals(SystemConfigMgr.getInstance().get("ut_old_index"))) {
            map.put(LogField.RESERVE3.toString(), String.format("%s%06d", this.mStartTime, Integer.valueOf(this.mOldLogIndex.incrementAndGet())));
            map.put(LogField.START_SESSION_TIMESTAMP.toString(), this.mSessionTimeString);
            return;
        }
        if (!this.mNotInAllLogIndexEventIdSet.contains(str)) {
            iIncrementAndGet = this.mAllLogIndex.incrementAndGet();
        } else {
            iIncrementAndGet = this.mAllLogIndex.get();
        }
        long j2 = iIncrementAndGet;
        if (this.mEventIdSet.contains(str)) {
            AtomicInteger atomicInteger = this.mEventIdIndexMap.get(str);
            if (atomicInteger != null) {
                iIncrementAndGet2 = atomicInteger.incrementAndGet();
            } else {
                j = 0;
                map.put(LogField.RESERVE3.toString(), String.format("%s%06d,%s%06d", this.mStartTime, Long.valueOf(j2), this.mStartTime, Long.valueOf(j)));
                map.put(LogField.START_SESSION_TIMESTAMP.toString(), this.mSessionTimeString);
            }
        } else {
            iIncrementAndGet2 = this.mOtherLogIndex.incrementAndGet();
        }
        j = iIncrementAndGet2;
        map.put(LogField.RESERVE3.toString(), String.format("%s%06d,%s%06d", this.mStartTime, Long.valueOf(j2), this.mStartTime, Long.valueOf(j)));
        map.put(LogField.START_SESSION_TIMESTAMP.toString(), this.mSessionTimeString);
    }

    public final synchronized void init() {
        try {
            this.mSessionTime = System.currentTimeMillis();
            String str = "" + this.mSessionTime;
            this.mSessionTimeString = str;
            if (!TextUtils.isEmpty(str)) {
                if (this.mSessionTimeString.length() >= 2) {
                    String str2 = this.mSessionTimeString;
                    this.mStartTime = str2.substring(str2.length() - 2);
                } else {
                    this.mStartTime = this.mSessionTimeString;
                }
            }
            this.mOldLogIndex.set(0);
            this.mAllLogIndex.set(0);
            this.mNotInAllLogIndexEventIdSet.clear();
            this.mNotInAllLogIndexEventIdSet.add("65501");
            this.mNotInAllLogIndexEventIdSet.add("65502");
            this.mNotInAllLogIndexEventIdSet.add("65503");
            this.mNotInAllLogIndexEventIdSet.add("19998");
            this.mNotInAllLogIndexEventIdSet.add("19997");
            this.mEventIdSet.clear();
            this.mEventIdSet.add(MUSAppMonitor.AvailErrorCode.NATIVE_ERROR);
            this.mEventIdSet.add("1023");
            this.mEventIdSet.add("2001");
            this.mEventIdSet.add("2101");
            this.mEventIdSet.add("2201");
            this.mEventIdSet.add("2202");
            this.mEventIdSet.add("65501");
            this.mEventIdSet.add("65502");
            this.mEventIdSet.add("65503");
            this.mEventIdSet.add("19998");
            this.mEventIdSet.add("19997");
            this.mEventIdSet.add(ErrorCode.adapterInnerError);
            this.mEventIdIndexMap.clear();
            this.mEventIdIndexMap.put(MUSAppMonitor.AvailErrorCode.NATIVE_ERROR, new AtomicInteger(0));
            this.mEventIdIndexMap.put("1023", new AtomicInteger(0));
            this.mEventIdIndexMap.put("2001", new AtomicInteger(0));
            this.mEventIdIndexMap.put("2101", new AtomicInteger(0));
            this.mEventIdIndexMap.put("2201", new AtomicInteger(0));
            this.mEventIdIndexMap.put("2202", new AtomicInteger(0));
            this.mEventIdIndexMap.put("65501", new AtomicInteger(0));
            this.mEventIdIndexMap.put("65502", new AtomicInteger(0));
            this.mEventIdIndexMap.put("65503", new AtomicInteger(0));
            this.mEventIdIndexMap.put("19998", new AtomicInteger(0));
            this.mEventIdIndexMap.put("19997", new AtomicInteger(0));
            this.mEventIdIndexMap.put(ErrorCode.adapterInnerError, new AtomicInteger(0));
            this.mOtherLogIndex.set(0);
        } catch (Throwable th) {
            throw th;
        }
    }
}
