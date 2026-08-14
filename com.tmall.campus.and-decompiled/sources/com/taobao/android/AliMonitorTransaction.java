package com.taobao.android;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class AliMonitorTransaction implements Parcelable {
    public static Parcelable.Creator<AliMonitorTransaction> CREATOR = new Parcelable.Creator<AliMonitorTransaction>() { // from class: com.taobao.android.AliMonitorTransaction.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AliMonitorTransaction createFromParcel(Parcel source) {
            return AliMonitorTransaction.readFromParcel(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AliMonitorTransaction[] newArray(int size) {
            return new AliMonitorTransaction[size];
        }
    };
    public AliMonitorDimensionValueSet dimensionValues;
    public Integer eventId;
    private Object lock;
    public String module;
    public String monitorPoint;
    public String transactionId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AliMonitorTransaction(Integer eventId, String module, String monitorPoint, AliMonitorDimensionValueSet dimensionValues) {
        this.eventId = eventId;
        this.module = module;
        this.monitorPoint = monitorPoint;
        this.transactionId = UUID.randomUUID().toString();
        this.dimensionValues = dimensionValues;
        this.lock = new Object();
    }

    public AliMonitorTransaction() {
    }

    public void begin(String measureName) {
        if (AliMonitorServiceFetcher.getMonitorService() == null) {
            return;
        }
        AliMonitorServiceFetcher.getMonitorService().transaction_begin(this, measureName);
    }

    public void end(String measureName) {
        if (AliMonitorServiceFetcher.getMonitorService() == null) {
            return;
        }
        AliMonitorServiceFetcher.getMonitorService().transaction_end(this, measureName);
    }

    public void addDimensionValues(AliMonitorDimensionValueSet dimensionValues) {
        synchronized (this.lock) {
            try {
                AliMonitorDimensionValueSet aliMonitorDimensionValueSet = this.dimensionValues;
                if (aliMonitorDimensionValueSet == null) {
                    this.dimensionValues = dimensionValues;
                } else {
                    aliMonitorDimensionValueSet.addValues(dimensionValues);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addDimensionValues(String dimensionName, String dimensionValue) {
        synchronized (this.lock) {
            try {
                if (this.dimensionValues == null) {
                    this.dimensionValues = (AliMonitorDimensionValueSet) AliMonitorBalancedPool.getInstance().poll(AliMonitorDimensionValueSet.class, new Object[0]);
                }
                this.dimensionValues.setValue(dimensionName, dimensionValue);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.dimensionValues, flags);
        dest.writeInt(this.eventId.intValue());
        dest.writeString(this.module);
        dest.writeString(this.monitorPoint);
        dest.writeString(this.transactionId);
    }

    public static AliMonitorTransaction readFromParcel(Parcel source) {
        AliMonitorTransaction aliMonitorTransaction = new AliMonitorTransaction();
        try {
            aliMonitorTransaction.dimensionValues = (AliMonitorDimensionValueSet) source.readParcelable(AliMonitorTransaction.class.getClassLoader());
            aliMonitorTransaction.eventId = Integer.valueOf(source.readInt());
            aliMonitorTransaction.module = source.readString();
            aliMonitorTransaction.monitorPoint = source.readString();
            aliMonitorTransaction.transactionId = source.readString();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return aliMonitorTransaction;
    }
}
