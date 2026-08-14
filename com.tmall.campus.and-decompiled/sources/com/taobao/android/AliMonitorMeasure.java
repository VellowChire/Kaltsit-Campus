package com.taobao.android;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AliMonitorMeasure implements Parcelable {
    public static final Parcelable.Creator<AliMonitorMeasure> CREATOR;
    private static final String TAG = "AliMonitorMeasure";
    private static List<Double> nullList;
    private List<Double> bounds;
    protected Double constantValue;
    public String name;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AliMonitorMeasure() {
        this.constantValue = Double.valueOf(0.0d);
    }

    static {
        ArrayList arrayList = new ArrayList(1);
        nullList = arrayList;
        arrayList.add(null);
        CREATOR = new Parcelable.Creator<AliMonitorMeasure>() { // from class: com.taobao.android.AliMonitorMeasure.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AliMonitorMeasure createFromParcel(Parcel source) {
                return AliMonitorMeasure.readFromParcel(source);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AliMonitorMeasure[] newArray(int size) {
                return new AliMonitorMeasure[size];
            }
        };
    }

    public AliMonitorMeasure(String name) {
        this(name, Double.valueOf(0.0d));
    }

    public AliMonitorMeasure(String name, Double constantValue, List<Double> bounds) {
        this.constantValue = Double.valueOf(0.0d);
        if (bounds != null) {
            if (bounds.removeAll(nullList)) {
                Log.w(TAG, "bounds entity must not be null");
            }
            Collections.sort(bounds);
            this.bounds = bounds;
        }
        this.name = name;
        this.constantValue = Double.valueOf(constantValue != null ? constantValue.doubleValue() : 0.0d);
    }

    public AliMonitorMeasure(String name, Double constantValue) {
        this(name, constantValue, null, null);
    }

    public AliMonitorMeasure(String name, Double constantValue, Double min, Double max) {
        this(name, constantValue, null);
        if (min == null && max == null) {
            return;
        }
        setRange(min, max);
    }

    public void setRange(Double min, Double max) {
        if (min == null || max == null) {
            Log.w(TAG, "min or max must not be null");
            return;
        }
        ArrayList arrayList = new ArrayList(2);
        this.bounds = arrayList;
        arrayList.add(min);
        this.bounds.add(max);
    }

    public Double getMin() {
        List<Double> list = this.bounds;
        if (list == null || list.size() < 1) {
            return null;
        }
        return this.bounds.get(0);
    }

    public Double getMax() {
        List<Double> list = this.bounds;
        if (list == null || list.size() < 2) {
            return null;
        }
        return this.bounds.get(r0.size() - 1);
    }

    public List<Double> getBounds() {
        return this.bounds;
    }

    public String getName() {
        return this.name;
    }

    public Double getConstantValue() {
        return this.constantValue;
    }

    public void setConstantValue(Double constantValue) {
        this.constantValue = constantValue;
    }

    public boolean valid(AliMonitorMeasureValue measureValue) {
        double value = measureValue.getValue();
        return (getMin() == null || value >= getMin().doubleValue()) && (getMax() == null || value < getMax().doubleValue());
    }

    public int hashCode() {
        String str = this.name;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AliMonitorMeasure aliMonitorMeasure = (AliMonitorMeasure) obj;
        String str = this.name;
        if (str == null) {
            if (aliMonitorMeasure.name != null) {
                return false;
            }
        } else if (!str.equals(aliMonitorMeasure.name)) {
            return false;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        try {
            dest.writeList(this.bounds);
            dest.writeString(this.name);
            dest.writeInt(this.constantValue == null ? 0 : 1);
            Double d = this.constantValue;
            if (d != null) {
                dest.writeDouble(d.doubleValue());
            }
        } catch (Throwable th) {
            Log.e(TAG, "writeToParcel", th);
        }
    }

    public static AliMonitorMeasure readFromParcel(Parcel source) {
        try {
            return new AliMonitorMeasure(source.readString(), !(source.readInt() == 0) ? Double.valueOf(source.readDouble()) : null, source.readArrayList(AliMonitorMeasure.class.getClassLoader()));
        } catch (Throwable th) {
            th.printStackTrace();
            Log.e(TAG, "readFromParcel", th);
            return null;
        }
    }
}
