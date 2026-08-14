package com.mxchip.sdk.nordicmesh.utils;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes6.dex */
public class NetworkTransmitSettings implements Parcelable {
    public static final Parcelable.Creator<NetworkTransmitSettings> CREATOR = new Parcelable.Creator<NetworkTransmitSettings>() { // from class: com.mxchip.sdk.nordicmesh.utils.NetworkTransmitSettings.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkTransmitSettings createFromParcel(Parcel parcel) {
            return new NetworkTransmitSettings(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkTransmitSettings[] newArray(int i) {
            return new NetworkTransmitSettings[i];
        }
    };
    public static final int MAX_TRANSMISSIONS = 8;
    public static final int MAX_TRANSMISSION_INTERVAL = 320;
    public static final int MAX_TRANSMISSION_INTERVAL_STEPS = 31;
    public static final int MAX_TRANSMIT_COUNT = 7;
    public static final int MIN_TRANSMISSIONS = 1;
    public static final int MIN_TRANSMISSION_INTERVAL = 10;
    public static final int MIN_TRANSMISSION_INTERVAL_STEPS = 0;
    public static final int MIN_TRANSMIT_COUNT = 0;
    private final int networkIntervalSteps;
    private final int networkTransmitCount;

    public static int getNetworkTransmissionInterval(int i) {
        return (i + 1) * 10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NetworkTransmitSettings(int i, int i2) {
        if (i < 0 || i > 7) {
            throw new IllegalArgumentException("Network Transmit count must be in range 0-7.");
        }
        if (i2 < 0 || i2 > 31) {
            throw new IllegalArgumentException("Network Transmit Interval steps must be in range 0-31.");
        }
        this.networkTransmitCount = i;
        this.networkIntervalSteps = i2;
    }

    public NetworkTransmitSettings(Parcel parcel) {
        this.networkTransmitCount = parcel.readInt();
        this.networkIntervalSteps = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.networkTransmitCount);
        parcel.writeInt(this.networkIntervalSteps);
    }

    public int getNetworkTransmitCount() {
        return this.networkTransmitCount;
    }

    public int getTransmissionCount() {
        return this.networkTransmitCount;
    }

    public int getTransmissions() {
        return this.networkTransmitCount + 1;
    }

    public int getNetworkIntervalSteps() {
        return this.networkIntervalSteps;
    }

    public int getNetworkTransmissionInterval() {
        return (this.networkIntervalSteps + 1) * 10;
    }

    public static int decodeNetworkTransmissionInterval(int i) {
        if (i >= 10 && i <= 320 && i % 10 != 0) {
            throw new IllegalArgumentException("Network Transmission Interval must be 10-320 ms with a step of 10 ms");
        }
        return (i / 10) - 1;
    }

    public static int getTransmissionCount(int i) {
        if (i < 0 || i > 7) {
            throw new IllegalArgumentException("Network Transmissions must be in range 1-8.");
        }
        return i - 1;
    }
}
