package com.taobao.phenix.chain;

import com.taobao.rxm.schedule.BranchThrottlingScheduler;
import com.taobao.rxm.schedule.CentralWorkScheduler;
import com.taobao.rxm.schedule.MasterThrottlingScheduler;
import com.taobao.rxm.schedule.PairingThrottlingScheduler;
import com.taobao.rxm.schedule.Scheduler;
import com.taobao.rxm.schedule.SchedulerSupplier;
import com.taobao.rxm.schedule.ThrottlingScheduler;
import com.taobao.rxm.schedule.UiThreadScheduler;
import com.taobao.rxm.schedule.UiThreadSchedulerFront;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultSchedulerSupplier implements SchedulerSupplier {
    public static boolean mUsePostFrontUIScheduler = true;
    public final Scheduler mCentralScheduler;
    public Scheduler mDecodeScheduler;
    public final int mMaxNetworkRunningAtFast;
    public final int mMaxNetworkRunningAtSlow;
    public ThrottlingScheduler mNetworkScheduler;
    public Scheduler mUiThreadScheduler;

    public DefaultSchedulerSupplier(Scheduler scheduler, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this(scheduler, i, i2, i3, i4, i5, i6, i7, i8, -1);
    }

    public DefaultSchedulerSupplier(Scheduler scheduler, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this(scheduler, i, i2, i3, i4, i5, i6, i7, i8, i9, false);
    }

    public DefaultSchedulerSupplier(Scheduler scheduler, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z) {
        this(scheduler, i, i2, i3, i4, i5, i6, i7, i8, i9, z, true);
    }

    public DefaultSchedulerSupplier(Scheduler scheduler, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, boolean z2) {
        if (scheduler == null || z) {
            this.mCentralScheduler = new CentralWorkScheduler("Phenix-Scheduler", i, i2, i3, i4, i5);
        } else {
            this.mCentralScheduler = new MasterThrottlingScheduler(scheduler, i2, i4, i5);
        }
        this.mMaxNetworkRunningAtFast = i7;
        this.mMaxNetworkRunningAtSlow = i8;
        if (i9 > 0) {
            this.mNetworkScheduler = new PairingThrottlingScheduler(this.mCentralScheduler, i7, i9, z);
        } else {
            this.mNetworkScheduler = new BranchThrottlingScheduler(this.mCentralScheduler, i7);
        }
        if (z && !z2) {
            this.mDecodeScheduler = this.mCentralScheduler;
        } else {
            this.mDecodeScheduler = new BranchThrottlingScheduler(this.mCentralScheduler, i6);
        }
    }

    @Override // com.taobao.rxm.schedule.SchedulerSupplier
    public Scheduler forDecode() {
        return this.mDecodeScheduler;
    }

    @Override // com.taobao.rxm.schedule.SchedulerSupplier
    public Scheduler forCpuBound() {
        return this.mCentralScheduler;
    }

    @Override // com.taobao.rxm.schedule.SchedulerSupplier
    public Scheduler forUiThread() {
        if (this.mUiThreadScheduler == null) {
            this.mUiThreadScheduler = mUsePostFrontUIScheduler ? new UiThreadSchedulerFront() : new UiThreadScheduler();
        }
        return this.mUiThreadScheduler;
    }
}
