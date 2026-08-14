package com.taobao.android;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class AliMonitorMeasureValue implements AliMonitorIMerge<AliMonitorMeasureValue>, AliMonitorReusable, Parcelable {
    public static final Parcelable.Creator<AliMonitorMeasureValue> CREATOR = new Parcelable.Creator<AliMonitorMeasureValue>() { // from class: com.taobao.android.AliMonitorMeasureValue.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AliMonitorMeasureValue createFromParcel(Parcel source) {
            return AliMonitorMeasureValue.readFromParcel(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AliMonitorMeasureValue[] newArray(int size) {
            return new AliMonitorMeasureValue[size];
        }
    };
    private List<Bucket> buckets;
    private boolean finish;
    private Double offset;
    private double value;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Deprecated
    public AliMonitorMeasureValue() {
    }

    @Deprecated
    public AliMonitorMeasureValue(double value) {
        this.value = value;
    }

    @Deprecated
    public AliMonitorMeasureValue(double value, double offset) {
        this.offset = Double.valueOf(offset);
        this.value = value;
        this.finish = false;
    }

    public static AliMonitorMeasureValue create() {
        return (AliMonitorMeasureValue) AliMonitorBalancedPool.getInstance().poll(AliMonitorMeasureValue.class, new Object[0]);
    }

    public static AliMonitorMeasureValue create(double value) {
        return (AliMonitorMeasureValue) AliMonitorBalancedPool.getInstance().poll(AliMonitorMeasureValue.class, Double.valueOf(value));
    }

    public static AliMonitorMeasureValue create(double value, double offset) {
        return (AliMonitorMeasureValue) AliMonitorBalancedPool.getInstance().poll(AliMonitorMeasureValue.class, Double.valueOf(value), Double.valueOf(offset));
    }

    public Double getOffset() {
        return this.offset;
    }

    public boolean isFinish() {
        return this.finish;
    }

    public void setFinish(boolean finish) {
        this.finish = finish;
    }

    public void setOffset(double offset) {
        this.offset = Double.valueOf(offset);
    }

    public double getValue() {
        return this.value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    @Override // com.taobao.android.AliMonitorIMerge
    public synchronized void merge(AliMonitorMeasureValue t) {
        if (t == null) {
            return;
        }
        try {
            this.value += t.getValue();
            if (t.getOffset() != null) {
                if (this.offset == null) {
                    this.offset = Double.valueOf(0.0d);
                }
                this.offset = Double.valueOf(this.offset.doubleValue() + t.getOffset().doubleValue());
            }
            Bucket bucket = getBucket(t.getValue());
            if (bucket != null) {
                bucket.increase();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.taobao.android.AliMonitorReusable
    public synchronized void clean() {
        this.value = 0.0d;
        this.offset = null;
        this.finish = false;
        this.buckets = null;
    }

    @Override // com.taobao.android.AliMonitorReusable
    public synchronized void fill(Object... params) {
        if (params == null) {
            return;
        }
        try {
            if (params.length > 0) {
                this.value = ((Double) params[0]).doubleValue();
            }
            if (params.length > 1) {
                this.offset = (Double) params[1];
                this.finish = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        try {
            parcel.writeInt(this.finish ? 1 : 0);
            Double d = this.offset;
            parcel.writeDouble(d == null ? 0.0d : d.doubleValue());
            parcel.writeDouble(this.value);
        } catch (Throwable unused) {
        }
    }

    public static AliMonitorMeasureValue readFromParcel(Parcel source) {
        AliMonitorMeasureValue aliMonitorMeasureValueCreate = null;
        try {
            boolean z = source.readInt() != 0;
            Double dValueOf = Double.valueOf(source.readDouble());
            double d = source.readDouble();
            aliMonitorMeasureValueCreate = create();
            aliMonitorMeasureValueCreate.finish = z;
            aliMonitorMeasureValueCreate.offset = dValueOf;
            aliMonitorMeasureValueCreate.value = d;
            return aliMonitorMeasureValueCreate;
        } catch (Throwable th) {
            th.printStackTrace();
            return aliMonitorMeasureValueCreate;
        }
    }

    public synchronized Map<String, Double> getBuckets() {
        try {
            if (this.buckets == null) {
                return null;
            }
            HashMap map = new HashMap();
            for (Bucket bucket : this.buckets) {
                if (bucket.count > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(bucket.min == null ? "-∞" : bucket.min);
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                    sb.append(bucket.max == null ? "∞" : bucket.max);
                    map.put(sb.toString(), Long.valueOf(bucket.count));
                }
            }
            return map;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void setBuckets(AliMonitorMeasure measure) {
        try {
            List<Double> bounds = measure.getBounds();
            if (bounds != null && bounds.size() >= 2) {
                if (this.buckets != null) {
                    return;
                }
                this.buckets = new ArrayList();
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    if (i2 >= bounds.size()) {
                        break;
                    }
                    this.buckets.add(new Bucket(bounds.get(i), bounds.get(i2)));
                    i = i2;
                }
                Bucket bucket = getBucket(this.value);
                if (bucket != null) {
                    bucket.increase();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public class Bucket {
        private long count = 0;
        private Double max;
        private Double min;

        public Bucket(Double min, Double max) {
            this.min = min;
            this.max = max;
        }

        /* JADX INFO: renamed from: in */
        public boolean m78461in(Double value) {
            if (value == null) {
                return false;
            }
            Double dValueOf = this.min;
            Double dValueOf2 = this.max;
            if (dValueOf == null) {
                dValueOf = Double.valueOf(Double.MIN_VALUE);
            }
            if (dValueOf2 == null) {
                dValueOf2 = Double.valueOf(Double.MAX_VALUE);
            }
            return value.doubleValue() >= dValueOf.doubleValue() && value.doubleValue() < dValueOf2.doubleValue();
        }

        public void increase() {
            this.count++;
        }
    }

    private Bucket getBucket(double value) {
        if (this.buckets == null) {
            return null;
        }
        for (int i = 0; i < this.buckets.size(); i++) {
            if (this.buckets.get(i).m78461in(Double.valueOf(value))) {
                return this.buckets.get(i);
            }
        }
        return null;
    }
}
