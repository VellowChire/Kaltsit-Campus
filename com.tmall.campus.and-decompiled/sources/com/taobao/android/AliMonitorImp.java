package com.taobao.android;

import android.os.RemoteException;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.Transaction;
import com.alibaba.mtl.appmonitor.model.Dimension;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.Measure;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValue;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AliMonitorImp implements AliMonitorInterface {
    private static final AliMonitorImp sInstance = new AliMonitorImp();

    public void init() {
    }

    public void setStatisticsInterval(int event, int statisticsInterval) {
    }

    private AliMonitorImp() {
    }

    public static AliMonitorImp getInstance() {
        return sInstance;
    }

    public void destroy() {
        AppMonitor.destroy();
    }

    public void triggerUpload() {
        AppMonitor.triggerUpload();
    }

    public void setSampling(int sampling) {
        AppMonitor.setSampling(sampling);
    }

    public void enableLog(boolean open) {
        AppMonitor.enableLog(open);
    }

    public void setRequestAuthInfo(boolean isSecurity, String appkey, String secret) {
        AppMonitor.setRequestAuthInfo(isSecurity, appkey, secret);
    }

    public void setChannel(String channel) {
        AppMonitor.setChannel(channel);
    }

    public void turnOnRealTimeDebug(Map params) {
        AppMonitor.turnOnRealTimeDebug(params);
    }

    public void turnOffRealTimeDebug() {
        AppMonitor.turnOffRealTimeDebug();
    }

    public void counter_setStatisticsInterval(int statisticsInterval) {
        AppMonitor.Counter.setStatisticsInterval(statisticsInterval);
    }

    public void counter_setSampling(int sampling) {
        AppMonitor.Counter.setSampling(sampling);
    }

    public boolean counter_checkSampled(String module, String monitorPoint) {
        return AppMonitor.Counter.checkSampled(module, monitorPoint);
    }

    @Override // com.taobao.android.AliMonitorInterface
    public void counter_commit(String module, String monitorPoint, double value) {
        AppMonitor.Counter.commit(module, monitorPoint, value);
    }

    @Override // com.taobao.android.AliMonitorInterface
    public void counter_commit(String module, String monitorPoint, String arg, double value) {
        AppMonitor.Counter.commit(module, monitorPoint, arg, value);
    }

    public void alarm_setStatisticsInterval(int statisticsInterval) {
        AppMonitor.Alarm.setStatisticsInterval(statisticsInterval);
    }

    public void alarm_setSampling(int sampling) {
        AppMonitor.Alarm.setSampling(sampling);
    }

    public boolean alarm_checkSampled(String module, String monitorPoint) {
        return AppMonitor.Alarm.checkSampled(module, monitorPoint);
    }

    @Override // com.taobao.android.AliMonitorInterface
    public void alarm_commitSuccess(String module, String monitorPoint) {
        AppMonitor.Alarm.commitSuccess(module, monitorPoint);
    }

    @Override // com.taobao.android.AliMonitorInterface
    public void alarm_commitSuccess(String module, String monitorPoint, String arg) {
        AppMonitor.Alarm.commitSuccess(module, monitorPoint, arg);
    }

    @Override // com.taobao.android.AliMonitorInterface
    public void alarm_commitFail(String module, String monitorPoint, String errorCode, String errorMsg) {
        AppMonitor.Alarm.commitFail(module, monitorPoint, errorCode, errorMsg);
    }

    @Override // com.taobao.android.AliMonitorInterface
    public void alarm_commitFail(String module, String monitorPoint, String arg, String errorCode, String errorMsg) {
        AppMonitor.Alarm.commitFail(module, monitorPoint, arg, errorCode, errorMsg);
    }

    public void offlinecounter_setStatisticsInterval(int statisticsInterval) {
        AppMonitor.OffLineCounter.setStatisticsInterval(statisticsInterval);
    }

    public void offlinecounter_setSampling(int sampling) {
        AppMonitor.OffLineCounter.setSampling(sampling);
    }

    public boolean offlinecounter_checkSampled(String module, String monitorPoint) {
        return AppMonitor.OffLineCounter.checkSampled(module, monitorPoint);
    }

    public void offlinecounter_commit(String module, String monitorPoint, double value) {
        AppMonitor.OffLineCounter.commit(module, monitorPoint, value);
    }

    public void setStatisticsInterval(int statisticsInterval) {
        AppMonitor.setStatisticsInterval(statisticsInterval);
    }

    @Override // com.taobao.android.AliMonitorInterface
    public void register(String module, String monitorPoint, AliMonitorMeasureSet measures) {
        AppMonitor.register(module, monitorPoint, toMeasureSet(measures));
    }

    @Override // com.taobao.android.AliMonitorInterface
    public void register(String module, String monitorPoint, AliMonitorMeasureSet measures, boolean isCommitDetail) {
        AppMonitor.register(module, monitorPoint, toMeasureSet(measures), isCommitDetail);
    }

    @Override // com.taobao.android.AliMonitorInterface
    public void register(String module, String monitorPoint, AliMonitorMeasureSet measures, AliMonitorDimensionSet dimensions) {
        AppMonitor.register(module, monitorPoint, toMeasureSet(measures), toDimensionSet(dimensions));
    }

    @Override // com.taobao.android.AliMonitorInterface
    public void register(String module, String monitorPoint, AliMonitorMeasureSet measures, AliMonitorDimensionSet dimensions, boolean isCommitDetail) {
        AppMonitor.register(module, monitorPoint, toMeasureSet(measures), toDimensionSet(dimensions), isCommitDetail);
    }

    @Override // com.taobao.android.AliMonitorInterface
    public void stat_begin(String module, String monitorPoint, String measureName) {
        AppMonitor.Stat.begin(module, monitorPoint, measureName);
    }

    @Override // com.taobao.android.AliMonitorInterface
    public void stat_end(String module, String monitorPoint, String measureName) {
        AppMonitor.Stat.end(module, monitorPoint, measureName);
    }

    public void stat_setStatisticsInterval(int statisticsInterval) {
        AppMonitor.Stat.setStatisticsInterval(statisticsInterval);
    }

    public void stat_setSampling(int sampling) {
        AppMonitor.Stat.setSampling(sampling);
    }

    public boolean stat_checkSampled(String module, String monitorPoint) {
        return AppMonitor.Stat.checkSampled(module, monitorPoint);
    }

    @Override // com.taobao.android.AliMonitorInterface
    public void stat_commit(String module, String monitorPoint, double value) {
        AppMonitor.Stat.commit(module, monitorPoint, value);
    }

    @Override // com.taobao.android.AliMonitorInterface
    public void stat_commit(String module, String monitorPoint, AliMonitorDimensionValueSet dimensionValues, double value) {
        AppMonitor.Stat.commit(module, monitorPoint, toDimensionValueSet(dimensionValues), value);
    }

    @Override // com.taobao.android.AliMonitorInterface
    public void stat_commit(String module, String monitorPoint, AliMonitorDimensionValueSet dimensionValues, AliMonitorMeasureValueSet measureValues) {
        AppMonitor.Stat.commit(module, monitorPoint, toDimensionValueSet(dimensionValues), toMeasureValueSet(measureValues));
    }

    @Override // com.taobao.android.AliMonitorInterface
    public void transaction_begin(AliMonitorTransaction transaction, String measureName) {
        try {
            AnalyticsMgr.iAnalytics.transaction_begin(toTransaction(transaction), measureName);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.taobao.android.AliMonitorInterface
    public void transaction_end(AliMonitorTransaction transaction, String measureName) {
        try {
            AnalyticsMgr.iAnalytics.transaction_end(toTransaction(transaction), measureName);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.taobao.android.AliMonitorInterface
    public void updateMeasure(String module, String monitorPoint, String name, double min, double max, double defaultValue) {
        AppMonitor.updateMeasure(module, monitorPoint, name, min, max, defaultValue);
    }

    private static MeasureSet toMeasureSet(AliMonitorMeasureSet aliMonitorMeasureSet) {
        if (aliMonitorMeasureSet == null) {
            return null;
        }
        MeasureSet measureSetCreate = MeasureSet.create();
        Iterator<AliMonitorMeasure> it = aliMonitorMeasureSet.getMeasures().iterator();
        while (it.hasNext()) {
            measureSetCreate.addMeasure(toMeasure(it.next()));
        }
        return measureSetCreate;
    }

    private static Measure toMeasure(AliMonitorMeasure aliMonitorMeasure) {
        if (aliMonitorMeasure == null) {
            return null;
        }
        return new Measure(aliMonitorMeasure.getName(), aliMonitorMeasure.getConstantValue(), aliMonitorMeasure.getBounds());
    }

    private static DimensionSet toDimensionSet(AliMonitorDimensionSet aliMonitorDimensionSet) {
        if (aliMonitorDimensionSet == null) {
            return null;
        }
        DimensionSet dimensionSetCreate = DimensionSet.create();
        Iterator<AliMonitorDimension> it = aliMonitorDimensionSet.getDimensions().iterator();
        while (it.hasNext()) {
            dimensionSetCreate.addDimension(toDimension(it.next()));
        }
        return dimensionSetCreate;
    }

    private static Dimension toDimension(AliMonitorDimension aliMonitorDimension) {
        if (aliMonitorDimension == null) {
            return null;
        }
        return new Dimension(aliMonitorDimension.getName());
    }

    private static DimensionValueSet toDimensionValueSet(AliMonitorDimensionValueSet aliMonitorDimensionValueSet) {
        if (aliMonitorDimensionValueSet == null) {
            return null;
        }
        try {
            return DimensionValueSet.fromStringMap(aliMonitorDimensionValueSet.getMap());
        } finally {
            AliMonitorBalancedPool.getInstance().offer(aliMonitorDimensionValueSet);
        }
    }

    private static MeasureValueSet toMeasureValueSet(AliMonitorMeasureValueSet aliMonitorMeasureValueSet) {
        if (aliMonitorMeasureValueSet == null) {
            return null;
        }
        try {
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            Map<String, AliMonitorMeasureValue> map = aliMonitorMeasureValueSet.getMap();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, AliMonitorMeasureValue> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), toMeasureValue(entry.getValue()));
            }
            measureValueSetCreate.setMap(linkedHashMap);
            AliMonitorBalancedPool.getInstance().offer(aliMonitorMeasureValueSet);
            return measureValueSetCreate;
        } catch (Throwable th) {
            AliMonitorBalancedPool.getInstance().offer(aliMonitorMeasureValueSet);
            throw th;
        }
    }

    private static MeasureValue toMeasureValue(AliMonitorMeasureValue aliMonitorMeasureValue) {
        MeasureValue measureValueCreate;
        if (aliMonitorMeasureValue == null) {
            return null;
        }
        try {
            Double offset = aliMonitorMeasureValue.getOffset();
            if (offset == null) {
                measureValueCreate = MeasureValue.create(aliMonitorMeasureValue.getValue());
            } else {
                measureValueCreate = MeasureValue.create(aliMonitorMeasureValue.getValue(), offset.doubleValue());
            }
            AliMonitorBalancedPool.getInstance().offer(aliMonitorMeasureValue);
            return measureValueCreate;
        } catch (Throwable th) {
            AliMonitorBalancedPool.getInstance().offer(aliMonitorMeasureValue);
            throw th;
        }
    }

    private static Transaction toTransaction(AliMonitorTransaction aliMonitorTransaction) {
        if (aliMonitorTransaction == null) {
            return null;
        }
        return new Transaction(aliMonitorTransaction.eventId, aliMonitorTransaction.module, aliMonitorTransaction.monitorPoint, toDimensionValueSet(aliMonitorTransaction.dimensionValues));
    }
}
