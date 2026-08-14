package com.alibaba.appmonitor.event;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.appmonitor.model.Metric;
import com.alibaba.appmonitor.model.MetricRepo;
import com.alibaba.appmonitor.pool.BalancedPool;
import com.alibaba.appmonitor.pool.ReuseJSONArray;
import com.alibaba.appmonitor.pool.ReuseJSONObject;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.Measure;
import com.alibaba.mtl.appmonitor.model.MeasureValue;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class StatEvent extends Event {
    public Metric metric;
    public Map<DimensionValueSet, Entity> values;

    public synchronized void commit(DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet) {
        Entity entity;
        if (dimensionValueSet == null) {
            try {
                dimensionValueSet = (DimensionValueSet) BalancedPool.getInstance().poll(DimensionValueSet.class, new Object[0]);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.values.containsKey(dimensionValueSet)) {
            entity = this.values.get(dimensionValueSet);
        } else {
            DimensionValueSet dimensionValueSet2 = (DimensionValueSet) BalancedPool.getInstance().poll(DimensionValueSet.class, new Object[0]);
            dimensionValueSet2.addValues(dimensionValueSet);
            Entity entity2 = new Entity();
            this.values.put(dimensionValueSet2, entity2);
            entity = entity2;
        }
        Metric metric = this.metric;
        if (metric != null && metric.valid(dimensionValueSet, measureValueSet)) {
            entity.incrCount();
            entity.commit(measureValueSet);
        } else {
            entity.incrNoise();
            Metric metric2 = this.metric;
            if (metric2 != null && metric2.isCommitDetail()) {
                entity.commit(measureValueSet);
            }
        }
        super.commit(null);
    }

    @Override // com.alibaba.appmonitor.event.Event
    public synchronized JSONObject dumpToJSONObject() {
        JSONObject jSONObjectDumpToJSONObject;
        try {
            jSONObjectDumpToJSONObject = super.dumpToJSONObject();
            Metric metric = this.metric;
            if (metric != null) {
                jSONObjectDumpToJSONObject.put("isCommitDetail", String.valueOf(metric.isCommitDetail()));
            }
            JSONArray jSONArray = (JSONArray) BalancedPool.getInstance().poll(ReuseJSONArray.class, new Object[0]);
            Map<DimensionValueSet, Entity> map = this.values;
            if (map != null) {
                for (Map.Entry<DimensionValueSet, Entity> entry : map.entrySet()) {
                    JSONObject jSONObject = (JSONObject) BalancedPool.getInstance().poll(ReuseJSONObject.class, new Object[0]);
                    DimensionValueSet key = entry.getKey();
                    Entity value = entry.getValue();
                    Integer numValueOf = Integer.valueOf(value.count);
                    Integer numValueOf2 = Integer.valueOf(value.noise);
                    jSONObject.put(MUSMonitor.MODULE_MEASURE_KEY_COUNT, (Object) numValueOf);
                    jSONObject.put("noise", (Object) numValueOf2);
                    jSONObject.put("dimensions", (Object) (key != null ? new HashMap(key.getMap()) : null));
                    jSONObject.put("measures", (Object) value.getValues());
                    jSONArray.add(jSONObject);
                }
            }
            jSONObjectDumpToJSONObject.put(AtomString.ATOM_values, (Object) jSONArray);
        } catch (Throwable th) {
            throw th;
        }
        return jSONObjectDumpToJSONObject;
    }

    @Override // com.alibaba.appmonitor.event.Event, com.alibaba.appmonitor.pool.Reusable
    public synchronized void clean() {
        try {
            super.clean();
            this.metric = null;
            Iterator<DimensionValueSet> it = this.values.keySet().iterator();
            while (it.hasNext()) {
                BalancedPool.getInstance().offer(it.next());
            }
            this.values.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.alibaba.appmonitor.event.Event, com.alibaba.appmonitor.pool.Reusable
    public void fill(Object... objArr) {
        super.fill(objArr);
        if (this.values == null) {
            this.values = new HashMap();
        }
        this.metric = MetricRepo.getRepo().getMetric(this.module, this.monitorPoint);
    }

    public class Entity {
        public int count = 0;
        public int noise = 0;
        public List<MeasureValueSet> measureValueList = new ArrayList();

        public Entity() {
        }

        public void commit(MeasureValueSet measureValueSet) {
            if (measureValueSet != null) {
                if (StatEvent.this.metric != null && StatEvent.this.metric.isCommitDetail()) {
                    this.measureValueList.add(formatMeasureValueSet(measureValueSet));
                    return;
                }
                if (this.measureValueList.isEmpty()) {
                    MeasureValueSet measureValueSet2 = formatMeasureValueSet(measureValueSet);
                    if (StatEvent.this.metric != null && StatEvent.this.metric.getMeasureSet() != null) {
                        measureValueSet2.setBuckets(StatEvent.this.metric.getMeasureSet().getMeasures());
                    }
                    this.measureValueList.add(measureValueSet2);
                    return;
                }
                this.measureValueList.get(0).merge(measureValueSet);
            }
        }

        public final MeasureValueSet formatMeasureValueSet(MeasureValueSet measureValueSet) {
            List<Measure> measures;
            MeasureValueSet measureValueSet2 = (MeasureValueSet) BalancedPool.getInstance().poll(MeasureValueSet.class, new Object[0]);
            if (StatEvent.this.metric != null && StatEvent.this.metric.getMeasureSet() != null && (measures = StatEvent.this.metric.getMeasureSet().getMeasures()) != null) {
                int size = measures.size();
                for (int i = 0; i < size; i++) {
                    Measure measure = measures.get(i);
                    if (measure != null) {
                        MeasureValue measureValue = (MeasureValue) BalancedPool.getInstance().poll(MeasureValue.class, new Object[0]);
                        MeasureValue value = measureValueSet.getValue(measure.getName());
                        if (value.getOffset() != null) {
                            measureValue.setOffset(value.getOffset().doubleValue());
                        }
                        measureValue.setValue(value.getValue());
                        measureValueSet2.setValue(measure.getName(), measureValue);
                    }
                }
            }
            return measureValueSet2;
        }

        public List<Map<String, Map<String, Object>>> getValues() {
            Map<String, MeasureValue> map;
            List<MeasureValueSet> list = this.measureValueList;
            if (list == null || list.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = this.measureValueList.size();
            for (int i = 0; i < size; i++) {
                MeasureValueSet measureValueSet = this.measureValueList.get(i);
                if (measureValueSet != null && (map = measureValueSet.getMap()) != null && !map.isEmpty()) {
                    HashMap map2 = new HashMap();
                    for (Map.Entry<String, MeasureValue> entry : map.entrySet()) {
                        HashMap map3 = new HashMap();
                        String key = entry.getKey();
                        MeasureValue value = entry.getValue();
                        map3.put("value", Double.valueOf(value.getValue()));
                        if (value.getOffset() != null) {
                            map3.put(TypedValues.CycleType.S_WAVE_OFFSET, value.getOffset());
                        }
                        Map<String, Double> buckets = value.getBuckets();
                        if (buckets != null) {
                            map3.put("buckets", buckets);
                        }
                        map2.put(key, map3);
                    }
                    arrayList.add(map2);
                }
            }
            return arrayList;
        }

        public void incrCount() {
            this.count++;
        }

        public void incrNoise() {
            this.noise++;
        }
    }
}
