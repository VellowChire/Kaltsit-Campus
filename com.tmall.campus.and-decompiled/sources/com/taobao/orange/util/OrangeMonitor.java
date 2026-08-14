package com.taobao.orange.util;

import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.Measure;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.android.AliConfigListener;
import com.taobao.orange.GlobalOrange;
import mtopsdk.common.util.SwitchConfigUtil;

/* JADX INFO: loaded from: classes6.dex */
public class OrangeMonitor {
    public static boolean mAppMonitorValid = true;
    public static boolean mPerformanceInfoRecordDone = false;

    public static void commitSuccess(String str, String str2, String str3) {
        if (mAppMonitorValid) {
            AppMonitor.Alarm.commitSuccess(str, str2, str3);
        }
    }

    public static void commitFail(String str, String str2, String str3, String str4, String str5) {
        if (mAppMonitorValid) {
            AppMonitor.Alarm.commitFail(str, str2, str3, str4, str5);
        }
    }

    public static void commitCount(String str, String str2, String str3, double d) {
        if (mAppMonitorValid) {
            AppMonitor.Counter.commit(str, str2, str3, d);
        }
    }

    public static void register(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z) {
        if (mAppMonitorValid) {
            AppMonitor.register(str, str2, measureSet, dimensionSet, z);
        }
    }

    public static void commitStat(String str, String str2, DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet) {
        if (mAppMonitorValid) {
            AppMonitor.Stat.commit(str, str2, dimensionValueSet, measureValueSet);
        }
    }

    public static void init() {
        if (mAppMonitorValid) {
            DimensionSet dimensionSetCreate = DimensionSet.create();
            dimensionSetCreate.addDimension("bootType");
            dimensionSetCreate.addDimension("downgradeType");
            dimensionSetCreate.addDimension("monitorType");
            dimensionSetCreate.addDimension("process");
            dimensionSetCreate.addDimension("processIsolated");
            MeasureSet measureSetCreate = MeasureSet.create();
            measureSetCreate.addMeasure(createMeasureWithRange("requestCount", 10000.0d));
            measureSetCreate.addMeasure(createMeasureWithRange("persistCount", 10000.0d));
            measureSetCreate.addMeasure(createMeasureWithRange("restoreCount", 10000.0d));
            measureSetCreate.addMeasure(createMeasureWithRange("persistTime", 1000000.0d));
            measureSetCreate.addMeasure(createMeasureWithRange("restoreTime", 1000000.0d));
            measureSetCreate.addMeasure(createMeasureWithRange("ioTime", 1000000.0d));
            register("OrangeConfig", "orange_boot_performance", measureSetCreate, dimensionSetCreate, false);
            DimensionSet dimensionSetCreate2 = DimensionSet.create();
            dimensionSetCreate2.addDimension("configName");
            dimensionSetCreate2.addDimension(AliConfigListener.CONFIG_VERSION);
            dimensionSetCreate2.addDimension("changeVersion");
            dimensionSetCreate2.addDimension("enableChangeVersion");
            dimensionSetCreate2.addDimension("process");
            dimensionSetCreate2.addDimension("processIsolated");
            dimensionSetCreate2.addDimension("configKey");
            MeasureSet measureSetCreate2 = MeasureSet.create();
            register("OrangeConfig", "config_update", measureSetCreate2, dimensionSetCreate2, false);
            register("OrangeConfig", "config_use", measureSetCreate2, dimensionSetCreate2, false);
            register("OrangeConfig", "config_use_detail", measureSetCreate2, dimensionSetCreate2, false);
            DimensionSet dimensionSetCreate3 = DimensionSet.create();
            dimensionSetCreate3.addDimension("appIndexVersion");
            dimensionSetCreate3.addDimension("indexBaseVersion");
            dimensionSetCreate3.addDimension("indexDiff");
            dimensionSetCreate3.addDimension(SwitchConfigUtil.ENABLE_RESPONSE_HEADER);
            dimensionSetCreate3.addDimension("process");
            dimensionSetCreate3.addDimension("processIsolated");
            register("OrangeConfig", "diff_index_update", measureSetCreate2, dimensionSetCreate3, false);
            DimensionSet dimensionSetCreate4 = DimensionSet.create();
            dimensionSetCreate4.addDimension("configName");
            dimensionSetCreate4.addDimension("success");
            dimensionSetCreate4.addDimension("lock");
            dimensionSetCreate4.addDimension("process");
            dimensionSetCreate4.addDimension("processIsolated");
            dimensionSetCreate4.addDimension("type");
            MeasureSet measureSetCreate3 = MeasureSet.create();
            measureSetCreate3.addMeasure("cost");
            register("OrangeConfig", "file_stat", measureSetCreate3, dimensionSetCreate4, false);
            DimensionSet dimensionSetCreate5 = DimensionSet.create();
            dimensionSetCreate5.addDimension("configName");
            dimensionSetCreate5.addDimension("process");
            dimensionSetCreate5.addDimension("loadStatus");
            dimensionSetCreate5.addDimension("httpStatus");
            dimensionSetCreate5.addDimension("isbg");
            register("OrangeConfig", "config_load", measureSetCreate2, dimensionSetCreate5, false);
        }
    }

    public static void commitBootPerformanceInfo(OrangeMonitorData orangeMonitorData) {
        if (mAppMonitorValid) {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("bootType", orangeMonitorData.performance.bootType ? "1" : "0");
            dimensionValueSetCreate.setValue("downgradeType", String.valueOf(orangeMonitorData.performance.downgradeType));
            dimensionValueSetCreate.setValue("monitorType", String.valueOf(orangeMonitorData.performance.monitorType));
            dimensionValueSetCreate.setValue("process", AndroidUtil.currentProcess);
            dimensionValueSetCreate.setValue("processIsolated", GlobalOrange.processIsolated ? "1" : "0");
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("requestCount", orangeMonitorData.performance.requestCount);
            measureValueSetCreate.setValue("persistCount", orangeMonitorData.performance.persistCount);
            measureValueSetCreate.setValue("restoreCount", orangeMonitorData.performance.restoreCount);
            measureValueSetCreate.setValue("persistTime", orangeMonitorData.performance.persistTime);
            measureValueSetCreate.setValue("restoreTime", orangeMonitorData.performance.restoreTime);
            measureValueSetCreate.setValue("ioTime", orangeMonitorData.performance.ioTime);
            commitStat("OrangeConfig", "orange_boot_performance", dimensionValueSetCreate, measureValueSetCreate);
            OLog.m78560d("OrangeMonitor", "commit boot stat", orangeMonitorData.performance.toString());
        }
    }

    public static void commitConfigMonitor(String str, String str2, String str3) {
        commitConfigMonitor(str, str2, str3, null);
    }

    public static void commitConfigMonitor(String str, String str2, String str3, String str4) {
        commitConfigMonitor(str, str2, str3, str4, null);
    }

    public static void commitConfigMonitor(String str, String str2, String str3, String str4, String str5) {
        if (mAppMonitorValid) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                OLog.m78562e("OrangeMonitor", "commit error because data empty!", new Object[0]);
                return;
            }
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("configName", str2);
            dimensionValueSetCreate.setValue(AliConfigListener.CONFIG_VERSION, str3);
            if (!TextUtils.isEmpty(str4)) {
                dimensionValueSetCreate.setValue("changeVersion", str4);
            }
            if (!TextUtils.isEmpty(str5)) {
                dimensionValueSetCreate.setValue("configKey", str5);
            }
            dimensionValueSetCreate.setValue("enableChangeVersion", ((Integer) SPUtil.getFromSharePreference(GlobalOrange.context, "enableChangeVersion", 1)).intValue() > 0 ? "1" : "0");
            dimensionValueSetCreate.setValue("process", AndroidUtil.currentProcess);
            dimensionValueSetCreate.setValue("processIsolated", GlobalOrange.processIsolated ? "1" : "0");
            commitStat("OrangeConfig", str, dimensionValueSetCreate, MeasureValueSet.create());
        }
    }

    public static void commitConfigLoadMonitor(String str, String str2, String str3, int i) {
        if (!mAppMonitorValid || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
        dimensionValueSetCreate.setValue("configName", str2);
        dimensionValueSetCreate.setValue("process", AndroidUtil.currentProcess);
        dimensionValueSetCreate.setValue("loadStatus", str3);
        dimensionValueSetCreate.setValue("httpStatus", String.valueOf(i));
        try {
            dimensionValueSetCreate.setValue("isbg", String.valueOf(GlobalAppRuntimeInfo.isAppBackground()));
        } catch (Throwable th) {
            OLog.m78561e("OrangeMonitor", "commitConfigLoadMonitor", th, new Object[0]);
        }
        commitStat("OrangeConfig", str, dimensionValueSetCreate, MeasureValueSet.create());
    }

    public static void commitIndexUpdateMonitor(String str, String str2, String str3) {
        if (mAppMonitorValid) {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("appIndexVersion", str);
            dimensionValueSetCreate.setValue("indexBaseVersion", str2);
            dimensionValueSetCreate.setValue("indexDiff", String.valueOf(GlobalOrange.indexDiff));
            dimensionValueSetCreate.setValue(SwitchConfigUtil.ENABLE_RESPONSE_HEADER, str3);
            dimensionValueSetCreate.setValue("process", AndroidUtil.currentProcess);
            dimensionValueSetCreate.setValue("processIsolated", GlobalOrange.processIsolated ? "1" : "0");
            commitStat("OrangeConfig", "diff_index_update", dimensionValueSetCreate, MeasureValueSet.create());
        }
    }

    public static void commitFileStatMonitor(String str, boolean z, boolean z2, int i, double d) {
        if (mAppMonitorValid) {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("configName", str);
            dimensionValueSetCreate.setValue("success", z ? "1" : "0");
            dimensionValueSetCreate.setValue("lock", z2 ? "1" : "0");
            dimensionValueSetCreate.setValue("process", AndroidUtil.currentProcess);
            dimensionValueSetCreate.setValue("processIsolated", GlobalOrange.processIsolated ? "1" : "0");
            dimensionValueSetCreate.setValue("type", String.valueOf(i));
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("cost", d);
            commitStat("OrangeConfig", "file_stat", dimensionValueSetCreate, measureValueSetCreate);
        }
    }

    public static Measure createMeasureWithRange(String str, double d) {
        Measure measure = new Measure(str);
        measure.setRange(Double.valueOf(0.0d), Double.valueOf(d));
        return measure;
    }
}
