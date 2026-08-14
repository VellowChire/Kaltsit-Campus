package com.taobao.android;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AliMonitorMeasureValueSet implements AliMonitorIMerge<AliMonitorMeasureValueSet>, AliMonitorReusable, Parcelable {
    public static final Parcelable.Creator<AliMonitorMeasureValueSet> CREATOR = new Parcelable.Creator<AliMonitorMeasureValueSet>() { // from class: com.taobao.android.AliMonitorMeasureValueSet.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AliMonitorMeasureValueSet createFromParcel(Parcel source) {
            return AliMonitorMeasureValueSet.readFromParcel(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AliMonitorMeasureValueSet[] newArray(int size) {
            return new AliMonitorMeasureValueSet[size];
        }
    };
    private Map<String, AliMonitorMeasureValue> map = new LinkedHashMap();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static AliMonitorMeasureValueSet create() {
        return (AliMonitorMeasureValueSet) AliMonitorBalancedPool.getInstance().poll(AliMonitorMeasureValueSet.class, new Object[0]);
    }

    @Deprecated
    public static AliMonitorMeasureValueSet create(int initialCapacity) {
        return (AliMonitorMeasureValueSet) AliMonitorBalancedPool.getInstance().poll(AliMonitorMeasureValueSet.class, new Object[0]);
    }

    @Deprecated
    public AliMonitorMeasureValueSet() {
    }

    public static AliMonitorMeasureValueSet create(Map<String, Double> map) {
        AliMonitorMeasureValueSet aliMonitorMeasureValueSet = (AliMonitorMeasureValueSet) AliMonitorBalancedPool.getInstance().poll(AliMonitorMeasureValueSet.class, new Object[0]);
        if (map != null) {
            for (String str : map.keySet()) {
                Double d = map.get(str);
                if (d != null) {
                    aliMonitorMeasureValueSet.map.put(str, (AliMonitorMeasureValue) AliMonitorBalancedPool.getInstance().poll(AliMonitorMeasureValue.class, d));
                }
            }
        }
        return aliMonitorMeasureValueSet;
    }

    public static AliMonitorMeasureValueSet fromStringMap(Map<String, String> map) {
        AliMonitorMeasureValueSet aliMonitorMeasureValueSet = (AliMonitorMeasureValueSet) AliMonitorBalancedPool.getInstance().poll(AliMonitorMeasureValueSet.class, new Object[0]);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                Double d = toDouble(entry.getValue());
                if (d != null) {
                    aliMonitorMeasureValueSet.map.put(entry.getKey(), (AliMonitorMeasureValue) AliMonitorBalancedPool.getInstance().poll(AliMonitorMeasureValue.class, d));
                }
            }
        }
        return aliMonitorMeasureValueSet;
    }

    private static Double toDouble(String str) {
        try {
            return Double.valueOf(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public AliMonitorMeasureValueSet setValue(String str, double d) {
        this.map.put(str, (AliMonitorMeasureValue) AliMonitorBalancedPool.getInstance().poll(AliMonitorMeasureValue.class, Double.valueOf(d)));
        return this;
    }

    public void setValue(String name, AliMonitorMeasureValue value) {
        this.map.put(name, value);
    }

    public AliMonitorMeasureValue getValue(String name) {
        return this.map.get(name);
    }

    public Map<String, AliMonitorMeasureValue> getMap() {
        return this.map;
    }

    public void setMap(Map<String, AliMonitorMeasureValue> map) {
        this.map = map;
    }

    public boolean containValue(String name) {
        return this.map.containsKey(name);
    }

    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // com.taobao.android.AliMonitorIMerge
    public void merge(AliMonitorMeasureValueSet t) {
        for (String str : this.map.keySet()) {
            this.map.get(str).merge(t.getValue(str));
        }
    }

    @Override // com.taobao.android.AliMonitorReusable
    public void clean() {
        Iterator<AliMonitorMeasureValue> it = this.map.values().iterator();
        while (it.hasNext()) {
            AliMonitorBalancedPool.getInstance().offer(it.next());
        }
        this.map.clear();
    }

    @Override // com.taobao.android.AliMonitorReusable
    public void fill(Object... params) {
        if (this.map == null) {
            this.map = new LinkedHashMap();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeMap(this.map);
    }

    public static AliMonitorMeasureValueSet readFromParcel(Parcel source) {
        try {
            AliMonitorMeasureValueSet aliMonitorMeasureValueSetCreate = create();
            try {
                aliMonitorMeasureValueSetCreate.map = source.readHashMap(AliMonitorDimensionValueSet.class.getClassLoader());
                return aliMonitorMeasureValueSetCreate;
            } catch (Throwable unused) {
                return aliMonitorMeasureValueSetCreate;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public void setBuckets(List<AliMonitorMeasure> buckets) {
        if (buckets == null) {
            return;
        }
        for (String str : this.map.keySet()) {
            this.map.get(str).setBuckets(getMeasure(buckets, str));
        }
    }

    private AliMonitorMeasure getMeasure(List<AliMonitorMeasure> measures, String measureName) {
        for (AliMonitorMeasure aliMonitorMeasure : measures) {
            if (measureName.equalsIgnoreCase(aliMonitorMeasure.getName())) {
                return aliMonitorMeasure;
            }
        }
        return null;
    }
}
