package com.alibaba.appmonitor.event;

import com.alibaba.analytics.utils.Logger;
import com.alibaba.appmonitor.model.Metric;
import com.alibaba.appmonitor.model.MetricRepo;
import com.alibaba.appmonitor.pool.BalancedPool;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.Measure;
import com.alibaba.mtl.appmonitor.model.MeasureValue;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class DurationEvent extends Event {
    public static final Long DEFAULT_TIMEOUT = 300000L;
    public DimensionValueSet dimensionValues;
    public Long initTime;
    public MeasureValueSet measureValues;
    public Metric metric;
    public Map<String, MeasureValue> undonePeriod;

    public boolean isExpired() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<Measure> measures = this.metric.getMeasureSet().getMeasures();
        if (measures != null) {
            int size = measures.size();
            for (int i = 0; i < size; i++) {
                Measure measure = measures.get(i);
                if (measure != null) {
                    double dDoubleValue = measure.getMax() != null ? measure.getMax().doubleValue() : DEFAULT_TIMEOUT.longValue();
                    MeasureValue measureValue = this.undonePeriod.get(measure.getName());
                    if (measureValue != null && !measureValue.isFinish() && jCurrentTimeMillis - measureValue.getValue() > dDoubleValue) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void start(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.undonePeriod.isEmpty()) {
            this.initTime = Long.valueOf(jCurrentTimeMillis);
        }
        this.undonePeriod.put(str, (MeasureValue) BalancedPool.getInstance().poll(MeasureValue.class, Double.valueOf(jCurrentTimeMillis), Double.valueOf(jCurrentTimeMillis - this.initTime.longValue())));
        super.commit(null);
    }

    public boolean end(String str) {
        MeasureValue measureValue = this.undonePeriod.get(str);
        if (measureValue != null) {
            double dCurrentTimeMillis = System.currentTimeMillis();
            Logger.m1865d("DurationEvent", "statEvent consumeTime. module:", this.module, " monitorPoint:", this.monitorPoint, " measureName:", str, " time:", Double.valueOf(dCurrentTimeMillis - measureValue.getValue()));
            measureValue.setValue(dCurrentTimeMillis - measureValue.getValue());
            measureValue.setFinish(true);
            this.measureValues.setValue(str, measureValue);
            if (this.metric.getMeasureSet().valid(this.measureValues)) {
                return true;
            }
        }
        super.commit(null);
        return false;
    }

    public void commitDimensionValue(DimensionValueSet dimensionValueSet) {
        DimensionValueSet dimensionValueSet2 = this.dimensionValues;
        if (dimensionValueSet2 == null) {
            this.dimensionValues = dimensionValueSet;
        } else {
            dimensionValueSet2.addValues(dimensionValueSet);
        }
    }

    public MeasureValueSet getMeasureValues() {
        return this.measureValues;
    }

    public DimensionValueSet getDimensionValues() {
        return this.dimensionValues;
    }

    @Override // com.alibaba.appmonitor.event.Event, com.alibaba.appmonitor.pool.Reusable
    public void clean() {
        super.clean();
        this.metric = null;
        this.initTime = null;
        Iterator<MeasureValue> it = this.undonePeriod.values().iterator();
        while (it.hasNext()) {
            BalancedPool.getInstance().offer(it.next());
        }
        this.undonePeriod.clear();
        if (this.measureValues != null) {
            BalancedPool.getInstance().offer(this.measureValues);
            this.measureValues = null;
        }
        if (this.dimensionValues != null) {
            BalancedPool.getInstance().offer(this.dimensionValues);
            this.dimensionValues = null;
        }
    }

    @Override // com.alibaba.appmonitor.event.Event, com.alibaba.appmonitor.pool.Reusable
    public void fill(Object... objArr) {
        super.fill(objArr);
        if (this.undonePeriod == null) {
            this.undonePeriod = new HashMap();
        }
        Metric metric = MetricRepo.getRepo().getMetric(this.module, this.monitorPoint);
        this.metric = metric;
        if (metric.getDimensionSet() != null) {
            this.dimensionValues = (DimensionValueSet) BalancedPool.getInstance().poll(DimensionValueSet.class, new Object[0]);
            this.metric.getDimensionSet().setConstantValue(this.dimensionValues);
        }
        this.measureValues = (MeasureValueSet) BalancedPool.getInstance().poll(MeasureValueSet.class, new Object[0]);
    }
}
