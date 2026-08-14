package com.taobao.android;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes6.dex */
public class AliMonitorDimension implements Parcelable {
    public static final Parcelable.Creator<AliMonitorDimension> CREATOR = new Parcelable.Creator<AliMonitorDimension>() { // from class: com.taobao.android.AliMonitorDimension.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AliMonitorDimension createFromParcel(Parcel source) {
            return AliMonitorDimension.readFromParcel(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AliMonitorDimension[] newArray(int size) {
            return new AliMonitorDimension[size];
        }
    };
    static final String DEFAULT_NULL_VALUE = "null";
    protected String constantValue;
    protected String name;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AliMonitorDimension() {
        this.constantValue = "null";
    }

    public AliMonitorDimension(String name) {
        this(name, null);
    }

    public AliMonitorDimension(String name, String constantValue) {
        this.constantValue = "null";
        this.name = name;
        this.constantValue = constantValue == null ? "null" : constantValue;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getConstantValue() {
        return this.constantValue;
    }

    public void setConstantValue(String constantValue) {
        this.constantValue = constantValue;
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
        AliMonitorDimension aliMonitorDimension = (AliMonitorDimension) obj;
        String str = this.name;
        if (str == null) {
            if (aliMonitorDimension.name != null) {
                return false;
            }
        } else if (!str.equals(aliMonitorDimension.name)) {
            return false;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.constantValue);
        dest.writeString(this.name);
    }

    public static AliMonitorDimension readFromParcel(Parcel source) {
        try {
            return new AliMonitorDimension(source.readString(), source.readString());
        } catch (Throwable unused) {
            return null;
        }
    }
}
