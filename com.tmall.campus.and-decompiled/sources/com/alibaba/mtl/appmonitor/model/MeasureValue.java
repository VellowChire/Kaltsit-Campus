package com.alibaba.mtl.appmonitor.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.appmonitor.pool.BalancedPool;
import com.alibaba.appmonitor.pool.Reusable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class MeasureValue implements Reusable, Parcelable {
    public static final Parcelable.Creator<MeasureValue> CREATOR = new Parcelable.Creator<MeasureValue>() { // from class: com.alibaba.mtl.appmonitor.model.MeasureValue.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MeasureValue createFromParcel(Parcel parcel) {
            return MeasureValue.readFromParcel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MeasureValue[] newArray(int i) {
            return new MeasureValue[i];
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
    public MeasureValue() {
    }

    @Deprecated
    public MeasureValue(double d) {
        this.value = d;
    }

    @Deprecated
    public MeasureValue(double d, double d2) {
        this.offset = Double.valueOf(d2);
        this.value = d;
        this.finish = false;
    }

    public static MeasureValue create() {
        return (MeasureValue) BalancedPool.getInstance().poll(MeasureValue.class, new Object[0]);
    }

    public static MeasureValue create(double d) {
        return (MeasureValue) BalancedPool.getInstance().poll(MeasureValue.class, Double.valueOf(d));
    }

    public static MeasureValue create(double d, double d2) {
        return (MeasureValue) BalancedPool.getInstance().poll(MeasureValue.class, Double.valueOf(d), Double.valueOf(d2));
    }

    public Double getOffset() {
        return this.offset;
    }

    public boolean isFinish() {
        return this.finish;
    }

    public void setFinish(boolean z) {
        this.finish = z;
    }

    public void setOffset(double d) {
        this.offset = Double.valueOf(d);
    }

    public double getValue() {
        return this.value;
    }

    public void setValue(double d) {
        this.value = d;
    }

    public synchronized void merge(MeasureValue measureValue) {
        if (measureValue == null) {
            return;
        }
        try {
            this.value += measureValue.getValue();
            if (measureValue.getOffset() != null) {
                if (this.offset == null) {
                    this.offset = Double.valueOf(0.0d);
                }
                this.offset = Double.valueOf(this.offset.doubleValue() + measureValue.getOffset().doubleValue());
            }
            Bucket bucket = getBucket(measureValue.getValue());
            if (bucket != null) {
                bucket.increase();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.alibaba.appmonitor.pool.Reusable
    public synchronized void clean() {
        this.value = 0.0d;
        this.offset = null;
        this.finish = false;
        this.buckets = null;
    }

    @Override // com.alibaba.appmonitor.pool.Reusable
    public synchronized void fill(Object... objArr) {
        if (objArr == null) {
            return;
        }
        try {
            if (objArr.length > 0) {
                this.value = ((Double) objArr[0]).doubleValue();
            }
            if (objArr.length > 1) {
                this.offset = (Double) objArr[1];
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

    public static MeasureValue readFromParcel(Parcel parcel) {
        MeasureValue measureValueCreate = null;
        try {
            boolean z = parcel.readInt() != 0;
            Double dValueOf = Double.valueOf(parcel.readDouble());
            double d = parcel.readDouble();
            measureValueCreate = create();
            measureValueCreate.finish = z;
            measureValueCreate.offset = dValueOf;
            measureValueCreate.value = d;
            return measureValueCreate;
        } catch (Throwable th) {
            th.printStackTrace();
            return measureValueCreate;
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

    public synchronized void setBuckets(Measure measure) {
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
        public long count = 0;
        public Double max;
        public Double min;

        public Bucket(Double d, Double d2) {
            this.min = d;
            this.max = d2;
        }

        /* JADX INFO: renamed from: in */
        public boolean m1949in(Double d) {
            if (d == null) {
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
            return d.doubleValue() >= dValueOf.doubleValue() && d.doubleValue() < dValueOf2.doubleValue();
        }

        public void increase() {
            this.count++;
        }
    }

    private Bucket getBucket(double d) {
        if (this.buckets == null) {
            return null;
        }
        for (int i = 0; i < this.buckets.size(); i++) {
            if (this.buckets.get(i).m1949in(Double.valueOf(d))) {
                return this.buckets.get(i);
            }
        }
        return null;
    }
}
