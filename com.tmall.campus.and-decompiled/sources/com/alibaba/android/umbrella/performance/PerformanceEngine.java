package com.alibaba.android.umbrella.performance;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.alibaba.android.umbrella.trace.UmbrellaSimple;
import com.alibaba.android.umbrella.trace.UmbrellaTracker;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.tao.log.TLog;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class PerformanceEngine {
    public static void commitPerformancePage(PerformanceEntity performanceEntity) {
    }

    public static void commitPerformancePage(ProcessEntity processEntity) {
        if (processEntity == null || TextUtils.isEmpty(processEntity.bizName) || UmbrellaSimple.isForceClosePerformancePage()) {
            return;
        }
        TLog.loge("PerformanceEngine", processEntity.toJsonString());
        AppMonitor.Alarm.commitSuccess("Page_Umbrella_Performance_Govern", "Monitor_Page_Load_Service", processEntity.toJsonString());
    }

    public static void commitPerformancePoint(PerformanceEntity performanceEntity) {
        if (UmbrellaSimple.isForceClosePerformancePoint()) {
            return;
        }
        AppMonitor.Alarm.commitSuccess("Page_Umbrella_Performance_Govern", UmbrellaTracker.PURCHASE_POINT_PRE + performanceEntity.bizName + UmbrellaTracker.PURCHASE_POINT_POST, performanceEntity.toJsonString());
    }
}
