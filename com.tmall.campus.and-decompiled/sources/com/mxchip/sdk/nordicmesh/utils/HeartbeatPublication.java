package com.mxchip.sdk.nordicmesh.utils;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.Features;

/* JADX INFO: loaded from: classes6.dex */
public class HeartbeatPublication extends Heartbeat implements Parcelable {
    public static final Parcelable.Creator<HeartbeatPublication> CREATOR = new Parcelable.Creator<HeartbeatPublication>() { // from class: com.mxchip.sdk.nordicmesh.utils.HeartbeatPublication.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HeartbeatPublication createFromParcel(Parcel parcel) {
            return new HeartbeatPublication(parcel.readInt(), parcel.readByte(), parcel.readByte(), parcel.readInt(), (Features) parcel.readParcelable(Features.class.getClassLoader()), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HeartbeatPublication[] newArray(int i) {
            return new HeartbeatPublication[i];
        }
    };
    private final Features features;
    private final int netKeyIndex;
    private final int ttl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public HeartbeatPublication(int i, byte b, byte b2, int i2, Features features, int i3) {
        super(i, b2, b);
        this.ttl = i2;
        this.features = features;
        this.netKeyIndex = i3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.dst);
        parcel.writeByte(this.countLog);
        parcel.writeByte(this.periodLog);
        parcel.writeInt(this.ttl);
        parcel.writeParcelable(this.features, i);
        parcel.writeInt(this.netKeyIndex);
    }

    @NonNull
    public String toString() {
        if (("Destination address: " + Integer.toHexString(this.dst) + "\nCount Log: " + Integer.toHexString(this.countLog) + "\nPeriod Log: " + Integer.toHexString(this.periodLog) + "\nTTL: " + this.ttl + "\nFeatures: " + this.features) == null) {
            return "null";
        }
        return this.features.toString() + "\nNet key index: " + Integer.toHexString(this.netKeyIndex);
    }

    public int getPeriod() {
        return Heartbeat.calculateHeartbeatPeriod(this.periodLog);
    }

    public int getTtl() {
        return this.ttl;
    }

    public Features getFeatures() {
        return this.features;
    }

    public int getNetKeyIndex() {
        return this.netKeyIndex;
    }

    @Override // com.mxchip.sdk.nordicmesh.utils.Heartbeat
    public boolean isEnabled() {
        return this.dst != 0;
    }

    public String getPeriodLogDescription() {
        byte b = this.periodLog;
        if (b == 0) {
            return "Disabled";
        }
        if (b >= 1 || b <= 17) {
            return ((int) Math.pow(2.0d, this.periodLog - 1)) + " s";
        }
        return "Prohibited";
    }

    public Short getPeriodLog2Period(int i) {
        if (i == 0) {
            return (short) 0;
        }
        if (i >= 1 && i <= 16) {
            return Short.valueOf((short) Math.pow(2.0d, i - 1));
        }
        return (short) -1;
    }

    public String getCountLogDescription() {
        byte b = this.countLog;
        if (b == 0) {
            return "Disabled";
        }
        if (b == 255) {
            return "Indefinite";
        }
        if (b == 1 || b == 2) {
            return String.valueOf((int) b);
        }
        if (b == 17) {
            return "0x8001 ... 0xFFFE";
        }
        if (b >= 3 && b <= 16) {
            return (((int) Math.pow(2.0d, b - 2)) + 1) + " ... " + ((int) Math.pow(2.0d, this.countLog - 1));
        }
        return "Invalid";
    }
}
