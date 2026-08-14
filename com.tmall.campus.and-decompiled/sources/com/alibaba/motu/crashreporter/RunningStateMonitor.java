package com.alibaba.motu.crashreporter;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.alibaba.motu.crashreporter.CrashReporter;
import com.alibaba.motu.tbrest.utils.AppUtils;
import com.alibaba.motu.tbrest.utils.StringUtils;
import com.kuaishou.weapon.p887p0.C12930bg;
import java.io.File;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class RunningStateMonitor implements Runnable {
    public Context mContext;
    public CrashReporter.DefaultStartupStateAnalyzeCallback mDefaultStartupStateAnalyzeCallback;
    public RunningState mLastRunningState;
    public File mMonitorFile;
    public RunningState mRunningState;
    public StorageManager mStorageManager;

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        File processTombstoneFile = this.mStorageManager.getProcessTombstoneFile("STARTUP_MONITOR");
        this.mMonitorFile = processTombstoneFile;
        if (processTombstoneFile.exists()) {
            try {
                String lineAndDel = AppUtils.readLineAndDel(this.mMonitorFile);
                if (StringUtils.isNotBlank(lineAndDel)) {
                    RunningState runningState = new RunningState();
                    try {
                        runningState.deserialize(lineAndDel);
                        this.mLastRunningState = runningState;
                    } catch (Exception e) {
                        LogUtil.m1941e("lastRunningState deserialize", e);
                    }
                }
            } catch (Exception unused) {
            }
        }
        RunningState runningState2 = this.mLastRunningState;
        if (runningState2 != null) {
            RunningState runningState3 = this.mRunningState;
            long j = runningState3.mElapsedRealtime;
            long j2 = runningState2.mElapsedRealtime;
            boolean z = j < j2;
            runningState3.mTotalStartCount += runningState2.mTotalStartCount;
            if (!z) {
                runningState3.mContinuousStartCount += runningState2.mContinuousStartCount;
                if (j / 60000 == j2 / 60000) {
                    runningState3.mContinuousStartCount1Minute += runningState2.mContinuousStartCount1Minute;
                    runningState3.mContinuousStartCount5Minute += runningState2.mContinuousStartCount5Minute;
                    runningState3.mContinuousStartCount1Hour += runningState2.mContinuousStartCount1Hour;
                    runningState3.mContinuousStartCount24Hour += runningState2.mContinuousStartCount24Hour;
                } else if (j / 300000 == j2 / 300000) {
                    runningState3.mContinuousStartCount5Minute += runningState2.mContinuousStartCount5Minute;
                    runningState3.mContinuousStartCount1Hour += runningState2.mContinuousStartCount1Hour;
                    runningState3.mContinuousStartCount24Hour += runningState2.mContinuousStartCount24Hour;
                } else if (j / C12930bg.f54279s == j2 / C12930bg.f54279s) {
                    runningState3.mContinuousStartCount1Hour += runningState2.mContinuousStartCount1Hour;
                    runningState3.mContinuousStartCount24Hour += runningState2.mContinuousStartCount24Hour;
                } else if (j / 86400000 == j2 / 86400000) {
                    runningState3.mContinuousStartCount24Hour += runningState2.mContinuousStartCount24Hour;
                }
            }
        }
        flushRunningState();
        analyzeStartupState();
    }

    public RunningStateMonitor(Context context, String str, String str2, String str3, String str4, long j, StorageManager storageManager, CrashReporter.DefaultStartupStateAnalyzeCallback defaultStartupStateAnalyzeCallback) {
        this.mContext = context;
        this.mStorageManager = storageManager;
        this.mRunningState = new RunningState(context, str, str2, str3, str4, j);
        this.mDefaultStartupStateAnalyzeCallback = defaultStartupStateAnalyzeCallback;
    }

    public final void analyzeStartupState() {
        RunningState runningState = this.mRunningState;
        int i = (runningState.mContinuousStartCount1Minute >= 3 || runningState.mContinuousStartCount5Minute >= 10) ? 16 : 0;
        RunningState runningState2 = this.mLastRunningState;
        if (runningState2 != null && runningState.mElapsedRealtime - runningState2.mElapsedRealtime < 30000) {
            i |= 1;
        }
        CrashReporter.DefaultStartupStateAnalyzeCallback defaultStartupStateAnalyzeCallback = this.mDefaultStartupStateAnalyzeCallback;
        if (defaultStartupStateAnalyzeCallback != null) {
            defaultStartupStateAnalyzeCallback.onComplete(i);
        }
    }

    public final synchronized void flushRunningState() {
        AppUtils.writeFile(this.mMonitorFile, this.mRunningState.serialize());
    }

    public class RunningState {
        public String mAppId;
        public String mAppKey;
        public String mAppVersion;
        public int mContinuousStartCount;
        public int mContinuousStartCount1Hour;
        public int mContinuousStartCount1Minute;
        public int mContinuousStartCount24Hour;
        public int mContinuousStartCount5Minute;
        public long mElapsedRealtime;
        public int mPid;
        public String mProcessName;
        public long mStartupTime;
        public long mTimestamp;
        public int mTotalStartCount;
        public long mUptimeMillis;

        public RunningState() {
        }

        public RunningState(Context context, String str, String str2, String str3, String str4, long j) {
            this.mAppId = str;
            this.mAppKey = str2;
            this.mAppVersion = str3;
            this.mStartupTime = j;
            this.mUptimeMillis = SystemClock.uptimeMillis();
            this.mElapsedRealtime = SystemClock.elapsedRealtime();
            this.mTimestamp = System.currentTimeMillis();
            this.mPid = Process.myPid();
            this.mProcessName = str4;
            this.mTotalStartCount = 1;
            this.mContinuousStartCount = 1;
            this.mContinuousStartCount24Hour = 1;
            this.mContinuousStartCount1Hour = 1;
            this.mContinuousStartCount1Minute = 1;
            this.mContinuousStartCount5Minute = 1;
        }

        public String serialize() {
            return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", this.mAppId, this.mAppKey, this.mAppVersion, Long.valueOf(this.mStartupTime), Long.valueOf(this.mUptimeMillis), Long.valueOf(this.mElapsedRealtime), Long.valueOf(this.mTimestamp), Integer.valueOf(this.mPid), this.mProcessName, Integer.valueOf(this.mTotalStartCount), Integer.valueOf(this.mContinuousStartCount), Integer.valueOf(this.mContinuousStartCount24Hour), Integer.valueOf(this.mContinuousStartCount1Hour), Integer.valueOf(this.mContinuousStartCount1Minute), Integer.valueOf(this.mContinuousStartCount5Minute));
        }

        public void deserialize(String str) {
            String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA);
            this.mAppId = strArrSplit[0];
            this.mAppKey = strArrSplit[1];
            this.mAppVersion = strArrSplit[2];
            this.mStartupTime = Long.parseLong(strArrSplit[3]);
            this.mUptimeMillis = Long.parseLong(strArrSplit[4]);
            this.mElapsedRealtime = Long.parseLong(strArrSplit[5]);
            this.mTimestamp = Long.parseLong(strArrSplit[6]);
            this.mPid = Integer.parseInt(strArrSplit[7]);
            this.mProcessName = strArrSplit[8];
            this.mTotalStartCount = Integer.parseInt(strArrSplit[9]);
            this.mContinuousStartCount = Integer.parseInt(strArrSplit[10]);
            this.mContinuousStartCount24Hour = Integer.parseInt(strArrSplit[11]);
            this.mContinuousStartCount1Hour = Integer.parseInt(strArrSplit[12]);
            this.mContinuousStartCount1Minute = Integer.parseInt(strArrSplit[13]);
            this.mContinuousStartCount5Minute = Integer.parseInt(strArrSplit[14]);
        }
    }
}
