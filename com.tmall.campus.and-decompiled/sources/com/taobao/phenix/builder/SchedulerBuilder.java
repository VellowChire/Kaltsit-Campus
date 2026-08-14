package com.taobao.phenix.builder;

import com.taobao.phenix.chain.DefaultSchedulerSupplier;
import com.taobao.rxm.schedule.Scheduler;
import com.taobao.rxm.schedule.SchedulerSupplier;

/* JADX INFO: loaded from: classes6.dex */
public class SchedulerBuilder {
    public Scheduler mCentralScheduler;
    public boolean mHaveBuilt;
    public SchedulerSupplier mSchedulerSupplier;
    public int mMaxDecodeRunning = 3;
    public int mMaxNetworkRunningAtFast = 5;
    public int mMaxNetworkRunningAtSlow = 2;
    public int mNetworkRunningExpired = -1;
    public int mCoreSize = 3;
    public int mMaxRunning = 6;
    public int mKeepAliveSeconds = 8;
    public int mQueueSize = 5;
    public int mPatienceSize = 1500;
    public boolean mUseNewThreadModel = true;
    public boolean mLimitDecodeMaxRunning = true;

    public SchedulerBuilder limitMaxDecodeRunning(boolean z) {
        this.mLimitDecodeMaxRunning = z;
        return this;
    }

    public synchronized SchedulerSupplier build() {
        if (!this.mHaveBuilt && this.mSchedulerSupplier == null) {
            DefaultSchedulerSupplier defaultSchedulerSupplier = new DefaultSchedulerSupplier(this.mCentralScheduler, this.mCoreSize, this.mMaxRunning, this.mKeepAliveSeconds, this.mQueueSize, this.mPatienceSize, this.mMaxDecodeRunning, this.mMaxNetworkRunningAtFast, this.mMaxNetworkRunningAtSlow, this.mNetworkRunningExpired, this.mUseNewThreadModel, this.mLimitDecodeMaxRunning);
            this.mSchedulerSupplier = defaultSchedulerSupplier;
            this.mHaveBuilt = true;
            return defaultSchedulerSupplier;
        }
        return this.mSchedulerSupplier;
    }
}
