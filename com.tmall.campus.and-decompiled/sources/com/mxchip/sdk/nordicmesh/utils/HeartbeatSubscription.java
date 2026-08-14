package com.mxchip.sdk.nordicmesh.utils;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public class HeartbeatSubscription extends Heartbeat implements Parcelable {
    public static final Parcelable.Creator<HeartbeatSubscription> CREATOR = new Parcelable.Creator<HeartbeatSubscription>() { // from class: com.mxchip.sdk.nordicmesh.utils.HeartbeatSubscription.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HeartbeatSubscription createFromParcel(Parcel parcel) {
            return new HeartbeatSubscription(parcel.readInt(), parcel.readInt(), parcel.readByte(), parcel.readByte(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HeartbeatSubscription[] newArray(int i) {
            return new HeartbeatSubscription[i];
        }
    };
    private int maxHops;
    private int minHops;
    private final int src;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public HeartbeatSubscription(int i, int i2, byte b, byte b2, int i3, int i4) {
        super(i2, b, b2);
        this.src = i;
        this.minHops = i3;
        this.maxHops = i4;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.src);
        parcel.writeInt(this.dst);
        parcel.writeByte(this.periodLog);
        parcel.writeByte(this.countLog);
        parcel.writeInt(this.minHops);
        parcel.writeInt(this.maxHops);
    }

    @NonNull
    public String toString() {
        return "Source address: " + Integer.toHexString(this.src) + "\nDestination address: " + Integer.toHexString(this.dst) + "\nPeriod Log: " + Integer.toHexString(this.periodLog) + "\nCount Log: " + Integer.toHexString(this.countLog) + "\nMin Hops: " + this.minHops + "\n Max Hops: " + this.maxHops;
    }

    public int getSrc() {
        return this.src;
    }

    public int getMinHops() {
        return this.minHops;
    }

    public int getMaxHops() {
        return this.maxHops;
    }

    @Override // com.mxchip.sdk.nordicmesh.utils.Heartbeat
    public boolean isEnabled() {
        return (this.src == 0 || this.dst == 0) ? false : true;
    }

    public String getCountLogDescription() {
        byte b = this.countLog;
        if (b == 0 || b == 1) {
            return String.valueOf((int) b);
        }
        if (b >= 2 && b <= 16) {
            return ((int) Math.pow(2.0d, b - 1)) + " ... " + Math.min(65534, ((int) Math.pow(2.0d, this.countLog)) - 1);
        }
        return "More than 65534";
    }

    public String getPeriodLogDescription() {
        byte b = this.periodLog;
        if (b == 0) {
            return "Disabled";
        }
        if (b == 1) {
            return "1";
        }
        if (b < 2 || b >= 17) {
            if (b == 17) {
                return "65535";
            }
            return "Invalid";
        }
        return Heartbeat.periodToTime((int) Math.pow(2.0d, b - 1)) + " ... " + Heartbeat.periodToTime((int) (Math.pow(2.0d, this.periodLog) - 1.0d));
    }

    public Short getPeriodLog2Period() {
        byte b = this.periodLog;
        if (b == 0) {
            return (short) 0;
        }
        if (b >= 1 && b <= 16) {
            return Short.valueOf((short) Math.pow(2.0d, b - 1));
        }
        if (b == 17) {
            return (short) -1;
        }
        throw new IllegalArgumentException("Period Log out of range");
    }
}
