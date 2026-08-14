package com.taobao.android;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AliMonitorDimensionValueSet implements AliMonitorReusable, Parcelable {
    public static final Parcelable.Creator<AliMonitorDimensionValueSet> CREATOR = new Parcelable.Creator<AliMonitorDimensionValueSet>() { // from class: com.taobao.android.AliMonitorDimensionValueSet.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AliMonitorDimensionValueSet createFromParcel(Parcel source) {
            return AliMonitorDimensionValueSet.readFromParcel(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AliMonitorDimensionValueSet[] newArray(int size) {
            return new AliMonitorDimensionValueSet[size];
        }
    };
    protected Map<String, String> map;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static AliMonitorDimensionValueSet create() {
        return (AliMonitorDimensionValueSet) AliMonitorBalancedPool.getInstance().poll(AliMonitorDimensionValueSet.class, new Object[0]);
    }

    @Deprecated
    public static AliMonitorDimensionValueSet create(int initialCapacity) {
        return (AliMonitorDimensionValueSet) AliMonitorBalancedPool.getInstance().poll(AliMonitorDimensionValueSet.class, new Object[0]);
    }

    @Deprecated
    public AliMonitorDimensionValueSet() {
        if (this.map == null) {
            this.map = new LinkedHashMap();
        }
    }

    public static AliMonitorDimensionValueSet fromStringMap(Map<String, String> values) {
        AliMonitorDimensionValueSet aliMonitorDimensionValueSet = (AliMonitorDimensionValueSet) AliMonitorBalancedPool.getInstance().poll(AliMonitorDimensionValueSet.class, new Object[0]);
        for (Map.Entry<String, String> entry : values.entrySet()) {
            aliMonitorDimensionValueSet.map.put(entry.getKey(), entry.getValue() != null ? entry.getValue() : "null");
        }
        return aliMonitorDimensionValueSet;
    }

    public AliMonitorDimensionValueSet setValue(String name, String value) {
        Map<String, String> map = this.map;
        if (value == null) {
            value = "null";
        }
        map.put(name, value);
        return this;
    }

    public AliMonitorDimensionValueSet addValues(AliMonitorDimensionValueSet dimensionValues) {
        Map<String, String> map;
        if (dimensionValues != null && (map = dimensionValues.getMap()) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.map.put(entry.getKey(), entry.getValue() != null ? entry.getValue() : "null");
            }
        }
        return this;
    }

    public boolean containValue(String name) {
        return this.map.containsKey(name);
    }

    public String getValue(String name) {
        return this.map.get(name);
    }

    public Map<String, String> getMap() {
        return this.map;
    }

    public void setMap(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.map.put(entry.getKey(), entry.getValue() != null ? entry.getValue() : "null");
        }
    }

    public int hashCode() {
        Map<String, String> map = this.map;
        return 31 + (map == null ? 0 : map.hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AliMonitorDimensionValueSet aliMonitorDimensionValueSet = (AliMonitorDimensionValueSet) obj;
        Map<String, String> map = this.map;
        if (map == null) {
            if (aliMonitorDimensionValueSet.map != null) {
                return false;
            }
        } else if (!map.equals(aliMonitorDimensionValueSet.map)) {
            return false;
        }
        return true;
    }

    @Override // com.taobao.android.AliMonitorReusable
    public void clean() {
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

    public static AliMonitorDimensionValueSet readFromParcel(Parcel source) {
        AliMonitorDimensionValueSet aliMonitorDimensionValueSetCreate;
        try {
            aliMonitorDimensionValueSetCreate = create();
            try {
                aliMonitorDimensionValueSetCreate.map = source.readHashMap(AliMonitorDimensionValueSet.class.getClassLoader());
            } catch (Throwable th) {
                th = th;
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            th = th2;
            aliMonitorDimensionValueSetCreate = null;
        }
        return aliMonitorDimensionValueSetCreate;
    }
}
