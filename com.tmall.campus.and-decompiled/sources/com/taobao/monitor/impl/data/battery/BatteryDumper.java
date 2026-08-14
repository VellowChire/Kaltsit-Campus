package com.taobao.monitor.impl.data.battery;

import android.os.Process;
import com.taobao.monitor.impl.util.Printer;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.performance.cpu.TaskStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Formatter;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class BatteryDumper {
    public float mBatteryTemp;
    public long mDuration;
    public String mFlag;
    public TaskStat mProcStat;
    public List<TaskStat> mThreadStatList;
    public long[] mTraffic;
    public String mType;

    public static BatteryDumper Builder() {
        return new BatteryDumper();
    }

    public BatteryDumper setFlag(String str) {
        this.mFlag = str;
        return this;
    }

    public BatteryDumper setType(String str) {
        this.mType = str;
        return this;
    }

    public BatteryDumper setDuration(long j) {
        this.mDuration = j;
        return this;
    }

    public BatteryDumper setProcStat(TaskStat taskStat) {
        this.mProcStat = taskStat;
        return this;
    }

    public BatteryDumper setBatteryTemp(float f) {
        this.mBatteryTemp = f;
        return this;
    }

    public BatteryDumper setTraffic(long[] jArr) {
        this.mTraffic = jArr;
        return this;
    }

    public void dump() {
        DataLoggerUtils.log("BatteryDumper", buildDumpContent(false));
    }

    public final String buildDumpContent(boolean z) {
        Printer printer = new Printer();
        printer.enter();
        long jMax = Math.max(1L, this.mDuration / 1000);
        printer.writeTitle("BatteryDumper").append("| ").append("pid=").append(Integer.valueOf(Process.myPid())).tab().append("flag=").append(this.mFlag).tab().append("type=").append(this.mType).enter().append("| ").append("BatteryTemp=").append(Float.valueOf(this.mBatteryTemp)).tab().append("during(seconds)=").append(Long.valueOf(jMax)).tab().append("diff(jiffies)=").append(Long.valueOf(this.mProcStat.diffJiffy)).tab().append("avg(jiffies/seconds)=").append(new Formatter().format("%.2f", Double.valueOf((this.mProcStat.diffJiffy * 1.0d) / jMax))).enter();
        List<TaskStat> arrayList = this.mThreadStatList;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        Collections.sort(arrayList);
        printer.createSection("thread").writeLine("desc", "(status)name(tid)\tavg/total").writeLine("inc_thread_num", String.valueOf(countIncThread(arrayList))).writeLine("cur_thread_num", String.valueOf(arrayList.size()));
        for (TaskStat taskStat : z ? arrayList : arrayList.subList(0, Math.min(arrayList.size(), 10))) {
            printer.writeLineHeader().append("(").append(taskStat.newAddFlag ? "+" : "~").append("/").append(taskStat.stat).append(")").append(taskStat.name).append("(").append(Long.valueOf(taskStat.f71295id)).append(")").tab().append(Long.valueOf(taskStat.diffJiffy / jMax)).append("/").append(Long.valueOf(taskStat.diffJiffy)).append(" jiffies").enter();
        }
        if (!z && arrayList.size() > 10) {
            printer.append("|\t\t......\n");
        }
        long[] jArr = this.mTraffic;
        if (jArr != null && jArr.length == 2) {
            printer.createSection("network").writeLineHeader().append("uid=").append(Integer.valueOf(Process.myUid())).enter().writeLineHeader().append("Rx(received)=").append(new Formatter().format("%.2f", Double.valueOf(this.mTraffic[0] / 1048576.0d))).append("M").enter().writeLineHeader().append("Tx(transmitted)=").append(new Formatter().format("%.2f", Double.valueOf(this.mTraffic[1] / 1048576.0d))).append("M").enter();
        }
        printer.writeEnding();
        return printer.toString();
    }

    public final int countIncThread(List<TaskStat> list) {
        int i = 0;
        if (list == null) {
            return 0;
        }
        for (TaskStat taskStat : list) {
            if (taskStat != null && taskStat.newAddFlag) {
                i++;
            }
        }
        return i;
    }
}
