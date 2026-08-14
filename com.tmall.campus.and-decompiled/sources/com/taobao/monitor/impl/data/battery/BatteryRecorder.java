package com.taobao.monitor.impl.data.battery;

import android.content.Intent;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.data.traffic.TrafficTracker;
import com.taobao.monitor.impl.util.BatteryCanaryUtil;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.performance.cpu.LinuxTaskTracker;
import com.taobao.monitor.performance.cpu.TaskStat;

/* JADX INFO: loaded from: classes6.dex */
public class BatteryRecorder {
    public long mLastChangeStatsUpTime;
    public boolean mNeedUpload;
    public TaskStat mProcStat;
    public final LinuxTaskTracker mProcessCpuTracker = new LinuxTaskTracker(Global.instance().context().getPackageName());
    public long mStartTime = GlobalStats.processStartTime;
    public String mType;
    public long[] traffic;

    public BatteryRecorder(boolean z, String str) {
        this.mNeedUpload = z;
        this.mType = str;
    }

    public void onStart() {
        long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
        this.mLastChangeStatsUpTime = jCurrentTimeMillis;
        this.mStartTime = jCurrentTimeMillis;
        this.mProcStat = this.mProcessCpuTracker.m78559of();
        this.traffic = TrafficTracker.getFlowBean();
    }

    public void onNote(String str) {
        long[] jArr;
        long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
        TaskStat taskStatM78559of = this.mProcessCpuTracker.m78559of();
        Intent batteryIntentImmediately = BatteryCanaryUtil.getBatteryIntentImmediately(Global.instance().context());
        long[] flowBean = TrafficTracker.getFlowBean();
        if (taskStatM78559of != null) {
            BatteryDumper type = BatteryDumper.Builder().setFlag(str).setType(this.mType);
            long j = this.mLastChangeStatsUpTime;
            if (j == 0) {
                j = GlobalStats.processStartTime;
            }
            BatteryDumper batteryTemp = type.setDuration(jCurrentTimeMillis - j).setProcStat(LinuxTaskTracker.diff(this.mProcStat, taskStatM78559of)).setBatteryTemp(batteryIntentImmediately == null ? -1.0f : batteryIntentImmediately.getIntExtra("temperature", -1) / 10.0f);
            if (checkTraffic(this.traffic, flowBean)) {
                long j2 = flowBean[0];
                long[] jArr2 = this.traffic;
                jArr = new long[]{j2 - jArr2[0], flowBean[1] - jArr2[1]};
            } else {
                jArr = flowBean;
            }
            batteryTemp.setTraffic(jArr).dump();
        }
        this.mLastChangeStatsUpTime = jCurrentTimeMillis;
        this.mProcStat = taskStatM78559of;
        this.traffic = flowBean;
    }

    public final boolean checkTraffic(long[] jArr, long[] jArr2) {
        return jArr != null && jArr.length == 2 && jArr[0] > 0 && jArr[1] > 0 && jArr2 != null && jArr2.length == 2 && jArr2[0] > 0 && jArr2[1] > 0;
    }

    public long lastNoteTime() {
        long j = this.mLastChangeStatsUpTime;
        return j == 0 ? this.mStartTime : j;
    }
}
