package anet.channel.appmonitor;

import android.text.TextUtils;
import anet.channel.statist.AlarmObject;
import anet.channel.statist.CountObject;
import anet.channel.statist.Dimension;
import anet.channel.statist.Measure;
import anet.channel.statist.Monitor;
import anet.channel.statist.StatObject;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.StringUtils;
import anetwork.channel.config.NetworkConfigCenter;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class DefaultAppMonitor implements IAppMonitor {
    public static boolean mAppMonitorValid = false;
    public static Map<Class<?>, List<Field>> dimensionFieldsCache = new ConcurrentHashMap();
    public static Map<Class<?>, List<Field>> measureFieldsCache = new ConcurrentHashMap();
    public static Map<Field, String> field2Name = new ConcurrentHashMap();
    public static Random random = new Random();
    public static volatile boolean isAppMonitorInit = false;
    public static volatile boolean isFlush = false;
    public static List<StatObject> statWaitingList = new CopyOnWriteArrayList();
    public static List<AlarmObject> alarmWaitinglist = new CopyOnWriteArrayList();
    public static List<CountObject> countWaitingList = new CopyOnWriteArrayList();
    public static Set<Class<?>> registeredStatClassSet = Collections.newSetFromMap(new ConcurrentHashMap());

    @Override // anet.channel.appmonitor.IAppMonitor
    @Deprecated
    public void register(Class<?> cls) {
    }

    public DefaultAppMonitor() {
        try {
            mAppMonitorValid = true;
        } catch (Exception unused) {
            mAppMonitorValid = false;
        }
    }

    public final boolean checkAppMonitorInit() {
        if (isAppMonitorInit) {
            return true;
        }
        try {
            isAppMonitorInit = AnalyticsMgr.checkInit();
            ALog.m356e("awcn.DefaultAppMonitor", "[checkAppMonitorInit]", null, "status", Boolean.valueOf(isAppMonitorInit));
        } catch (Throwable unused) {
            isAppMonitorInit = true;
        }
        return isAppMonitorInit;
    }

    @Override // anet.channel.appmonitor.IAppMonitor
    public void commitStat(StatObject statObject) {
        if (!mAppMonitorValid || statObject == null) {
            return;
        }
        if (!checkAppMonitorInit()) {
            statWaitingList.add(statObject);
            return;
        }
        flushWaitingMonitor();
        Class<?> cls = statObject.getClass();
        Monitor monitor = (Monitor) cls.getAnnotation(Monitor.class);
        if (monitor == null) {
            return;
        }
        if (!registeredStatClassSet.contains(cls)) {
            registerStatClass(cls);
        }
        if (statObject.beforeCommit()) {
            if (monitor.monitorPoint().equals("network")) {
                int requestStatisticSampleRate = NetworkConfigCenter.getRequestStatisticSampleRate();
                if (requestStatisticSampleRate > 10000 || requestStatisticSampleRate < 0) {
                    requestStatisticSampleRate = 10000;
                }
                if (requestStatisticSampleRate != 10000 && random.nextInt(10000) >= requestStatisticSampleRate) {
                    return;
                }
            }
            try {
                DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
                List<Field> list = dimensionFieldsCache.get(cls);
                HashMap map = ALog.isPrintLog(1) ? new HashMap() : null;
                if (list != null) {
                    for (Field field : list) {
                        Object obj = field.get(statObject);
                        dimensionValueSetCreate.setValue(field2Name.get(field), obj == null ? "" : obj.toString());
                    }
                    for (Field field2 : measureFieldsCache.get(cls)) {
                        double d = field2.getDouble(statObject);
                        Double dValueOf = Double.valueOf(d);
                        measureValueSetCreate.setValue(field2Name.get(field2), d);
                        if (map != null) {
                            map.put(field2Name.get(field2), dValueOf);
                        }
                    }
                }
                AppMonitor.Stat.commit(monitor.module(), monitor.monitorPoint(), dimensionValueSetCreate, measureValueSetCreate);
                if (ALog.isPrintLog(1)) {
                    ALog.m354d("awcn.DefaultAppMonitor", "commit stat: " + monitor.monitorPoint(), null, "\nDimensions", dimensionValueSetCreate.getMap().toString(), "\nMeasures", map.toString());
                }
            } catch (Throwable th) {
                ALog.m355e("awcn.DefaultAppMonitor", "commit monitor point failed", null, th, new Object[0]);
            }
        }
    }

    @Override // anet.channel.appmonitor.IAppMonitor
    public void commitAlarm(AlarmObject alarmObject) {
        if (!mAppMonitorValid || alarmObject == null || TextUtils.isEmpty(alarmObject.module) || TextUtils.isEmpty(alarmObject.modulePoint)) {
            return;
        }
        if (!checkAppMonitorInit()) {
            alarmWaitinglist.add(alarmObject);
            return;
        }
        flushWaitingMonitor();
        if (ALog.isPrintLog(1)) {
            ALog.m354d("awcn.DefaultAppMonitor", "commit alarm: " + alarmObject, null, new Object[0]);
        }
        if (!alarmObject.isSuccess) {
            AppMonitor.Alarm.commitFail(alarmObject.module, alarmObject.modulePoint, StringUtils.stringNull2Empty(alarmObject.arg), StringUtils.stringNull2Empty(alarmObject.errorCode), StringUtils.stringNull2Empty(alarmObject.errorMsg));
        } else {
            AppMonitor.Alarm.commitSuccess(alarmObject.module, alarmObject.modulePoint, StringUtils.stringNull2Empty(alarmObject.arg));
        }
    }

    @Override // anet.channel.appmonitor.IAppMonitor
    public void commitCount(CountObject countObject) {
        if (!mAppMonitorValid || countObject == null || TextUtils.isEmpty(countObject.module) || TextUtils.isEmpty(countObject.modulePoint)) {
            return;
        }
        if (!checkAppMonitorInit()) {
            countWaitingList.add(countObject);
            return;
        }
        flushWaitingMonitor();
        if (ALog.isPrintLog(2)) {
            ALog.m357i("awcn.DefaultAppMonitor", "commit count: " + countObject, null, new Object[0]);
        }
        AppMonitor.Counter.commit(countObject.module, countObject.modulePoint, StringUtils.stringNull2Empty(countObject.arg), countObject.value);
    }

    public synchronized void registerStatClass(Class<?> cls) {
        if (cls != null) {
            try {
                if (mAppMonitorValid) {
                    try {
                        if (registeredStatClassSet.contains(cls)) {
                            return;
                        }
                        Monitor monitor = (Monitor) cls.getAnnotation(Monitor.class);
                        if (monitor == null) {
                            return;
                        }
                        Field[] fields = cls.getFields();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        DimensionSet dimensionSetCreate = DimensionSet.create();
                        MeasureSet measureSetCreate = MeasureSet.create();
                        for (Field field : fields) {
                            Dimension dimension = (Dimension) field.getAnnotation(Dimension.class);
                            if (dimension != null) {
                                field.setAccessible(true);
                                arrayList.add(field);
                                String name = dimension.name().equals("") ? field.getName() : dimension.name();
                                field2Name.put(field, name);
                                dimensionSetCreate.addDimension(name);
                            } else {
                                Measure measure = (Measure) field.getAnnotation(Measure.class);
                                if (measure != null) {
                                    field.setAccessible(true);
                                    arrayList2.add(field);
                                    String name2 = measure.name().equals("") ? field.getName() : measure.name();
                                    field2Name.put(field, name2);
                                    if (measure.max() != Double.MAX_VALUE) {
                                        measureSetCreate.addMeasure(new com.alibaba.mtl.appmonitor.model.Measure(name2, Double.valueOf(measure.constantValue()), Double.valueOf(measure.min()), Double.valueOf(measure.max())));
                                    } else {
                                        measureSetCreate.addMeasure(name2);
                                    }
                                }
                            }
                        }
                        dimensionFieldsCache.put(cls, arrayList);
                        measureFieldsCache.put(cls, arrayList2);
                        com.alibaba.mtl.appmonitor.AppMonitor.register(monitor.module(), monitor.monitorPoint(), measureSetCreate, dimensionSetCreate);
                        registeredStatClassSet.add(cls);
                    } catch (Exception e) {
                        ALog.m355e("awcn.DefaultAppMonitor", "register fail", null, e, new Object[0]);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void flushWaitingMonitor() {
        if (isFlush) {
            return;
        }
        ThreadPoolExecutorFactory.submitRequestMonitorTask(new Runnable() { // from class: anet.channel.appmonitor.DefaultAppMonitor.1
            @Override // java.lang.Runnable
            public void run() {
                boolean unused = DefaultAppMonitor.isFlush = true;
                ALog.m356e("awcn.DefaultAppMonitor", "[flushWaitingMonitor]", null, new Object[0]);
                Iterator it = DefaultAppMonitor.statWaitingList.iterator();
                while (it.hasNext()) {
                    DefaultAppMonitor.this.commitStat((StatObject) it.next());
                }
                Iterator it2 = DefaultAppMonitor.alarmWaitinglist.iterator();
                while (it2.hasNext()) {
                    DefaultAppMonitor.this.commitAlarm((AlarmObject) it2.next());
                }
                Iterator it3 = DefaultAppMonitor.countWaitingList.iterator();
                while (it3.hasNext()) {
                    DefaultAppMonitor.this.commitCount((CountObject) it3.next());
                }
            }
        });
    }
}
