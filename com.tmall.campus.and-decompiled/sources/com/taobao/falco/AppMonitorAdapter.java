package com.taobao.falco;

import anet.channel.util.ALog;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AppMonitorAdapter {
    public static volatile boolean sAppMonitorInitialized;
    public static volatile List<Runnable> sCachedTasks;

    public static void register(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet) {
        register(str, str2, measureSet, dimensionSet, false);
    }

    public static void register(final String str, final String str2, final MeasureSet measureSet, final DimensionSet dimensionSet, final boolean z) {
        postTask(new Runnable() { // from class: com.taobao.falco.AppMonitorAdapter.1
            @Override // java.lang.Runnable
            public void run() {
                AppMonitor.register(str, str2, measureSet, dimensionSet, z);
            }
        });
    }

    public static void commitStat(final String str, final String str2, final DimensionValueSet dimensionValueSet, final MeasureValueSet measureValueSet) {
        postTask(new Runnable() { // from class: com.taobao.falco.AppMonitorAdapter.2
            @Override // java.lang.Runnable
            public void run() {
                AppMonitor.Stat.commit(str, str2, dimensionValueSet, measureValueSet);
            }
        });
    }

    public static boolean checkAppMonitorInitialized() {
        if (sAppMonitorInitialized) {
            return true;
        }
        try {
            sAppMonitorInitialized = AnalyticsMgr.checkInit();
            ALog.m356e("falco.AppMonitorAdapter", "[checkAppMonitorInitialized]", null, "status", Boolean.valueOf(sAppMonitorInitialized));
        } catch (Throwable th) {
            sAppMonitorInitialized = true;
            ALog.m355e("falco.AppMonitorAdapter", "[checkAppMonitorInitialized] error:", null, th, new Object[0]);
        }
        return sAppMonitorInitialized;
    }

    public static void reportCacheIfNeed() {
        if (sCachedTasks == null || sCachedTasks.isEmpty()) {
            return;
        }
        List<Runnable> list = sCachedTasks;
        sCachedTasks = null;
        Iterator<Runnable> it = list.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        ALog.m356e("falco.AppMonitorAdapter", "cached task count: " + list.size(), null, new Object[0]);
    }

    public static void postTask(final Runnable runnable) {
        ThreadPoolExecutorFactory.submitFalcoScreenShotTask(new Runnable() { // from class: com.taobao.falco.AppMonitorAdapter.3
            @Override // java.lang.Runnable
            public void run() {
                if (AppMonitorAdapter.checkAppMonitorInitialized()) {
                    AppMonitorAdapter.reportCacheIfNeed();
                    runnable.run();
                    return;
                }
                if (AppMonitorAdapter.sCachedTasks == null) {
                    List unused = AppMonitorAdapter.sCachedTasks = new LinkedList();
                }
                if (AppMonitorAdapter.sCachedTasks.size() < 150) {
                    AppMonitorAdapter.sCachedTasks.add(runnable);
                } else {
                    ALog.m356e("falco.AppMonitorAdapter", "Exceeding the maximum value of the cache queue: 150", null, new Object[0]);
                }
            }
        });
    }
}
