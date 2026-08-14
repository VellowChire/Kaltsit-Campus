package com.alibaba.appmonitor.delegate;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.DisableUtDebugConfigListener;
import com.alibaba.analytics.core.network.NetworkUtil;
import com.alibaba.analytics.core.selfmonitor.exception.AppMonitorException;
import com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.alibaba.appmonitor.event.EventRepo;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.appmonitor.model.Metric;
import com.alibaba.appmonitor.model.MetricRepo;
import com.alibaba.appmonitor.offline.TempAlarm;
import com.alibaba.appmonitor.offline.TempCounter;
import com.alibaba.appmonitor.offline.TempEventMgr;
import com.alibaba.appmonitor.offline.TempStat;
import com.alibaba.appmonitor.pool.BalancedPool;
import com.alibaba.appmonitor.sample.AMSamplingMgr;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.Measure;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.p1580ut.mini.core.sign.IUTRequestAuthentication;
import com.p1580ut.mini.core.sign.UTBaseRequestAuthentication;
import com.p1580ut.mini.core.sign.UTSecurityThridRequestAuthentication;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class AppMonitorDelegate {
    public static Application application = null;
    public static Map<String, String> mGlobalArgsMap = new ConcurrentHashMap();
    public static boolean mIsDebug = false;
    public static volatile boolean sdkInit = false;

    public static boolean isDebug() {
        if (DisableUtDebugConfigListener.isDisable()) {
            return false;
        }
        return mIsDebug;
    }

    public static synchronized void init(Application application2) {
        Logger.m1865d("AppMonitorDelegate", "start init");
        try {
            if (!sdkInit) {
                application = application2;
                CleanTask.init();
                CommitTask.init();
                BackgroundTrigger.getInstance();
                sdkInit = true;
            }
        } catch (Throwable unused) {
            destroy();
        }
    }

    public static synchronized void destroy() {
        try {
            Logger.m1865d("AppMonitorDelegate", "start destory");
            if (sdkInit) {
                CommitTask.uploadAllEvent();
                CommitTask.destroy();
                CleanTask.destroy();
                Application application2 = application;
                if (application2 != null) {
                    NetworkUtil.unRegister(application2.getApplicationContext());
                }
                sdkInit = false;
            }
        } catch (Throwable th) {
            ExceptionEventBuilder.log(ExceptionEventBuilder.ExceptionType.AP, th);
        }
    }

    public static synchronized void triggerUpload() {
        try {
            Logger.m1865d("AppMonitorDelegate", "triggerUpload");
            if (sdkInit && Variables.isNotDisAM()) {
                CommitTask.uploadAllEvent();
            }
        } finally {
        }
    }

    public static void setStatisticsInterval(int i) {
        for (EventType eventType : EventType.values()) {
            eventType.setStatisticsInterval(i);
            setStatisticsInterval(eventType, i);
        }
    }

    public static void setSampling(int i) {
        Logger.m1865d("AppMonitorDelegate", "[setSampling]");
        for (EventType eventType : EventType.values()) {
            eventType.setDefaultSampling(i);
            AMSamplingMgr.getInstance().setEventTypeSampling(eventType, i);
        }
    }

    public static void enableLog(boolean z) {
        Logger.m1865d("AppMonitorDelegate", "[enableLog]");
        Logger.setDebug(z);
    }

    public static void register(String str, String str2, MeasureSet measureSet) {
        register(str, str2, measureSet, (DimensionSet) null);
    }

    public static void register(String str, String str2, MeasureSet measureSet, boolean z) {
        register(str, str2, measureSet, null, z);
    }

    public static void register(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet) {
        register(str, str2, measureSet, dimensionSet, false);
    }

    public static void register(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z) {
        try {
            if (sdkInit) {
                if (!StringUtils.isBlank(str) && !StringUtils.isBlank(str2)) {
                    Metric metric = new Metric(str, str2, measureSet, dimensionSet, z);
                    MetricRepo.getRepo().add(metric);
                    TempEventMgr.getInstance().add(metric);
                    return;
                }
                Logger.m1865d("AppMonitorDelegate", "register stat event. module: ", str, " monitorPoint: ", str2);
                if (isDebug()) {
                    throw new AppMonitorException("register error. module and monitorPoint can't be null");
                }
            }
        } catch (Throwable th) {
            ExceptionEventBuilder.log(ExceptionEventBuilder.ExceptionType.AP, th);
        }
    }

    public static void updateMeasure(String str, String str2, String str3, double d, double d2, double d3) {
        Metric metric;
        Logger.m1865d("AppMonitorDelegate", "[updateMeasure]");
        try {
            if (!sdkInit || StringUtils.isBlank(str) || StringUtils.isBlank(str2) || (metric = MetricRepo.getRepo().getMetric(str, str2)) == null || metric.getMeasureSet() == null) {
                return;
            }
            metric.getMeasureSet().upateMeasure(new Measure(str3, Double.valueOf(d3), Double.valueOf(d), Double.valueOf(d2)));
        } catch (Exception unused) {
        }
    }

    public static class Alarm {
        public static void setStatisticsInterval(int i) {
            EventType eventType = EventType.ALARM;
            eventType.setStatisticsInterval(i);
            AppMonitorDelegate.setStatisticsInterval(eventType, i);
        }

        public static void setSampling(int i) {
            AMSamplingMgr.getInstance().setEventTypeSampling(EventType.ALARM, i);
        }

        @Deprecated
        public static boolean checkSampled(String str, String str2) {
            return AMSamplingMgr.getInstance().checkAlarmSampled(str, str2, Boolean.TRUE, null);
        }

        public static void commitSuccess(String str, String str2) {
            commitSuccess(str, str2, null);
        }

        public static void commitSuccess(String str, String str2, String str3) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    if (AppMonitorDelegate.sdkInit && Variables.isNotDisAM()) {
                        EventType eventType = EventType.ALARM;
                        if (eventType.isOpen()) {
                            if (!AppMonitorDelegate.isDebug()) {
                                if (AMSamplingMgr.getInstance().checkAlarmSampled(str, str2, Boolean.TRUE, null)) {
                                }
                            }
                            Logger.m1865d("commitSuccess", "module", str, "monitorPoint", str2, "arg", str3);
                            if (AMSamplingMgr.getInstance().isOffline(eventType, str, str2)) {
                                Context context = Variables.getInstance().getContext();
                                TempEventMgr.getInstance().add(eventType, new TempAlarm(str, str2, str3, null, null, true, NetworkUtil.getAccess(context), NetworkUtil.getAccsssSubType(context)));
                                return;
                            } else {
                                EventRepo.getRepo().alarmEventSuccessIncr(eventType.getEventId(), str, str2, str3);
                                return;
                            }
                        }
                    }
                    Logger.m1871sd("log discard !", "module", str, "monitorPoint", str2, "arg", str3);
                    return;
                }
                Logger.m1873w("AppMonitorDelegate", "module & monitorPoint must not null");
            } catch (Throwable th) {
                ExceptionEventBuilder.log(ExceptionEventBuilder.ExceptionType.AP, th);
            }
        }

        public static void commitFail(String str, String str2, String str3, String str4) {
            commitFail(str, str2, null, str3, str4);
        }

        public static void commitFail(String str, String str2, String str3, String str4, String str5) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    HashMap map = new HashMap();
                    map.put("_status", "0");
                    if (AppMonitorDelegate.sdkInit && Variables.isNotDisAM()) {
                        EventType eventType = EventType.ALARM;
                        if (eventType.isOpen()) {
                            if (!AppMonitorDelegate.isDebug()) {
                                if (AMSamplingMgr.getInstance().checkAlarmSampled(str, str2, Boolean.FALSE, map)) {
                                }
                            }
                            Logger.m1865d("commitFail ", "module", str, "monitorPoint", str2, "errorCode:", str4, "errorMsg:", str5);
                            if (AMSamplingMgr.getInstance().isOffline(eventType, str, str2)) {
                                Context context = Variables.getInstance().getContext();
                                TempEventMgr.getInstance().add(eventType, new TempAlarm(str, str2, str3, str4, str5, false, NetworkUtil.getAccess(context), NetworkUtil.getAccsssSubType(context)));
                                return;
                            } else {
                                EventRepo.getRepo().alarmEventFailIncr(eventType.getEventId(), str, str2, str3, str4, str5);
                                return;
                            }
                        }
                    }
                    Logger.m1871sd("log discard !", "module", str, "monitorPoint", str2, "errorCode:", str4, "errorMsg:", str5);
                    return;
                }
                Logger.m1873w("AppMonitorDelegate", "module & monitorPoint must not null");
            } catch (Throwable th) {
                ExceptionEventBuilder.log(ExceptionEventBuilder.ExceptionType.AP, th);
            }
        }
    }

    public static class Counter {
        public static void setStatisticsInterval(int i) {
            EventType eventType = EventType.COUNTER;
            eventType.setStatisticsInterval(i);
            AppMonitorDelegate.setStatisticsInterval(eventType, i);
        }

        public static void setSampling(int i) {
            AMSamplingMgr.getInstance().setEventTypeSampling(EventType.COUNTER, i);
        }

        @Deprecated
        public static boolean checkSampled(String str, String str2) {
            return AMSamplingMgr.getInstance().checkSampled(EventType.COUNTER, str, str2);
        }

        public static void commit(String str, String str2, double d) {
            commit(str, str2, null, d);
        }

        public static void commit(String str, String str2, String str3, double d) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    if (AppMonitorDelegate.sdkInit && Variables.isNotDisAM()) {
                        EventType eventType = EventType.COUNTER;
                        if (eventType.isOpen()) {
                            if (!AppMonitorDelegate.isDebug()) {
                                if (AMSamplingMgr.getInstance().checkSampled(eventType, str, str2)) {
                                }
                            }
                            Logger.m1865d("commitCount", "module", str, "monitorPoint", str2, "args", str3, "value", Double.valueOf(d));
                            if (AMSamplingMgr.getInstance().isOffline(eventType, str, str2)) {
                                Context context = Variables.getInstance().getContext();
                                TempEventMgr.getInstance().add(eventType, new TempCounter(str, str2, str3, d, NetworkUtil.getAccess(context), NetworkUtil.getAccsssSubType(context)));
                                return;
                            } else {
                                EventRepo.getRepo().countEventCommit(eventType.getEventId(), str, str2, str3, d);
                                return;
                            }
                        }
                    }
                    Logger.m1871sd("log discard !", "module", str, "monitorPoint", str2, "args", str3, "value", Double.valueOf(d));
                    return;
                }
                Logger.m1873w("AppMonitorDelegate", "module & monitorPoint must not null");
            } catch (Throwable th) {
                ExceptionEventBuilder.log(ExceptionEventBuilder.ExceptionType.AP, th);
            }
        }
    }

    public static class OffLineCounter {
        public static void setStatisticsInterval(int i) {
            EventType eventType = EventType.COUNTER;
            eventType.setStatisticsInterval(i);
            AppMonitorDelegate.setStatisticsInterval(eventType, i);
        }

        public static void setSampling(int i) {
            AMSamplingMgr.getInstance().setEventTypeSampling(EventType.COUNTER, i);
        }

        @Deprecated
        public static boolean checkSampled(String str, String str2) {
            return AMSamplingMgr.getInstance().checkSampled(EventType.COUNTER, str, str2);
        }

        public static void commit(String str, String str2, double d) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    if (AppMonitorDelegate.sdkInit && Variables.isNotDisAM()) {
                        EventType eventType = EventType.COUNTER;
                        if (eventType.isOpen()) {
                            if (!AppMonitorDelegate.isDebug()) {
                                if (AMSamplingMgr.getInstance().checkSampled(eventType, str, str2)) {
                                }
                            }
                            Logger.m1865d("commitOffLineCount", "module", str, "monitorPoint", str2, "value", Double.valueOf(d));
                            EventRepo.getRepo().countEventCommit(eventType.getEventId(), str, str2, null, d);
                            return;
                        }
                    }
                    Logger.m1871sd("log discard !", "module", str, "monitorPoint", str2);
                    return;
                }
                Logger.m1873w("AppMonitorDelegate", "module & monitorPoint must not null");
            } catch (Throwable th) {
                ExceptionEventBuilder.log(ExceptionEventBuilder.ExceptionType.AP, th);
            }
        }
    }

    public static class Stat {
        public static void setStatisticsInterval(int i) {
            EventType eventType = EventType.STAT;
            eventType.setStatisticsInterval(i);
            AppMonitorDelegate.setStatisticsInterval(eventType, i);
        }

        public static void setSampling(int i) {
            AMSamplingMgr.getInstance().setEventTypeSampling(EventType.STAT, i);
        }

        @Deprecated
        public static boolean checkSampled(String str, String str2) {
            return AMSamplingMgr.getInstance().checkSampled(EventType.STAT, str, str2);
        }

        public static void begin(String str, String str2, String str3) {
            try {
                if (AppMonitorDelegate.sdkInit && Variables.isNotDisAM()) {
                    EventType eventType = EventType.STAT;
                    if (eventType.isOpen()) {
                        if (!AppMonitorDelegate.isDebug()) {
                            if (AMSamplingMgr.getInstance().checkSampled(eventType, str, str2)) {
                            }
                        }
                        Logger.m1865d("AppMonitorDelegate", "statEvent begin. module: ", str, " monitorPoint: ", str2, " measureName: ", str3);
                        EventRepo.getRepo().beginStatEvent(Integer.valueOf(eventType.getEventId()), str, str2, str3);
                        return;
                    }
                }
                Logger.m1871sd("log discard !", "module", str, "monitorPoint", str2);
            } catch (Throwable th) {
                ExceptionEventBuilder.log(ExceptionEventBuilder.ExceptionType.AP, th);
            }
        }

        public static void end(String str, String str2, String str3) {
            try {
                if (AppMonitorDelegate.sdkInit && Variables.isNotDisAM()) {
                    EventType eventType = EventType.STAT;
                    if (eventType.isOpen()) {
                        if (!AppMonitorDelegate.isDebug()) {
                            if (AMSamplingMgr.getInstance().checkSampled(eventType, str, str2)) {
                            }
                        }
                        Logger.m1865d("statEvent end. module: ", str, " monitorPoint: ", str2, " measureName: ", str3);
                        EventRepo.getRepo().endStatEvent(str, str2, str3);
                        return;
                    }
                }
                Logger.m1871sd("log discard !", " module ", str, "monitorPoint", str2, " measureName", str3);
            } catch (Throwable th) {
                ExceptionEventBuilder.log(ExceptionEventBuilder.ExceptionType.AP, th);
            }
        }

        public static void commit(String str, String str2, double d) {
            commit(str, str2, (DimensionValueSet) null, d);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
        
            if (com.alibaba.appmonitor.sample.AMSamplingMgr.getInstance().checkSampled(r0, r8, r9, r10 != null ? r10.getMap() : null) != false) goto L18;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static void commit(String str, String str2, DimensionValueSet dimensionValueSet, double d) {
            try {
                if (AppMonitorDelegate.sdkInit && Variables.isNotDisAM()) {
                    EventType eventType = EventType.STAT;
                    if (eventType.isOpen()) {
                        if (!AppMonitorDelegate.isDebug()) {
                        }
                        Logger.m1865d("AppMonitorDelegate", "statEvent commit. module: ", str, " monitorPoint: ", str2);
                        Metric metric = MetricRepo.getRepo().getMetric(str, str2);
                        if (metric != null) {
                            List<Measure> measures = metric.getMeasureSet().getMeasures();
                            if (measures.size() == 1) {
                                commit(str, str2, dimensionValueSet, ((MeasureValueSet) BalancedPool.getInstance().poll(MeasureValueSet.class, new Object[0])).setValue(measures.get(0).getName(), d));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                Logger.m1871sd("log discard !", "module", str, "monitorPoint", str2);
            } catch (Throwable th) {
                ExceptionEventBuilder.log(ExceptionEventBuilder.ExceptionType.AP, th);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
        
            if (com.alibaba.appmonitor.sample.AMSamplingMgr.getInstance().checkSampled(r0, r11, r12, r13 != null ? r13.getMap() : null) != false) goto L19;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static void commit(String str, String str2, DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet) {
            try {
                if (AppMonitorDelegate.sdkInit && Variables.isNotDisAM()) {
                    EventType eventType = EventType.STAT;
                    if (eventType.isOpen()) {
                        if (!AppMonitorDelegate.isDebug()) {
                        }
                        Logger.m1865d("statEvent commit", "module", str, "monitorPoint", str2);
                        if (AMSamplingMgr.getInstance().isOffline(eventType, str, str2)) {
                            Context context = Variables.getInstance().getContext();
                            TempEventMgr.getInstance().add(eventType, new TempStat(str, str2, dimensionValueSet, measureValueSet, NetworkUtil.getAccess(context), NetworkUtil.getAccsssSubType(context)));
                            return;
                        } else {
                            EventRepo.getRepo().commitStatEvent(eventType.getEventId(), str, str2, measureValueSet, dimensionValueSet);
                            return;
                        }
                    }
                }
                Logger.m1871sd("log discard !", "module", str, "monitorPoint", str2);
            } catch (Throwable th) {
                ExceptionEventBuilder.log(ExceptionEventBuilder.ExceptionType.AP, th);
            }
        }
    }

    public static void setStatisticsInterval(EventType eventType, int i) {
        try {
            if (sdkInit && eventType != null) {
                CommitTask.setStatisticsInterval(eventType.getEventId(), i);
                if (i > 0) {
                    eventType.setOpen(true);
                } else {
                    eventType.setOpen(false);
                }
            }
        } catch (Throwable th) {
            ExceptionEventBuilder.log(ExceptionEventBuilder.ExceptionType.AP, th);
        }
    }

    public static void setRequestAuthInfo(boolean z, boolean z2, String str, String str2) {
        IUTRequestAuthentication uTBaseRequestAuthentication;
        if (z) {
            uTBaseRequestAuthentication = new UTSecurityThridRequestAuthentication(str, str2);
        } else {
            uTBaseRequestAuthentication = new UTBaseRequestAuthentication(str, str2, z2);
        }
        Variables.getInstance().setRequestAuthenticationInstance(uTBaseRequestAuthentication);
    }

    public static void setGlobalProperty(String str, String str2) {
        if (StringUtils.isEmpty(str) || str2 == null) {
            return;
        }
        mGlobalArgsMap.put(str, str2);
    }

    public static void removeGlobalProperty(String str) {
        mGlobalArgsMap.remove(str);
    }

    public static Map<String, String> getGlobalArgsMap() {
        return mGlobalArgsMap;
    }
}
