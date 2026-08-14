package com.mxchip.sdk.nordicmesh.utils;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes6.dex */
public class RelaySettings implements Parcelable {
    public static final Parcelable.Creator<RelaySettings> CREATOR = new Parcelable.Creator<RelaySettings>() { // from class: com.mxchip.sdk.nordicmesh.utils.RelaySettings.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RelaySettings createFromParcel(Parcel parcel) {
            return new RelaySettings(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RelaySettings[] newArray(int i) {
            return new RelaySettings[i];
        }
    };
    public static final int RELAY_FEATURE_DISABLED = 0;
    public static final int RELAY_FEATURE_ENABLED = 1;
    public static final int RELAY_FEATURE_NOT_SUPPORTED = 2;
    private final int relayIntervalSteps;
    private final int relayTransmitCount;

    public static boolean isRelaySupported(int i) {
        return i == 0 || i == 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RelaySettings(int i, int i2) {
        this.relayTransmitCount = i;
        this.relayIntervalSteps = i2;
    }

    public RelaySettings(Parcel parcel) {
        this.relayTransmitCount = parcel.readInt();
        this.relayIntervalSteps = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.relayTransmitCount);
        parcel.writeInt(this.relayIntervalSteps);
    }

    public int getRelayTransmitCount() {
        return this.relayTransmitCount;
    }

    public int getTotalTransmissionsCount() {
        return this.relayTransmitCount + 1;
    }

    public int getRelayIntervalSteps() {
        return this.relayIntervalSteps;
    }

    public int getRetransmissionIntervals() {
        return (this.relayIntervalSteps + 1) * 10;
    }

    public static int decodeRelayRetransmitInterval(int i) {
        if (i >= 10 && i <= 320 && i % 10 != 0) {
            throw new IllegalArgumentException("Relay Retransmit Interval must be in range of 10-320 ms.");
        }
        return (i / 10) - 1;
    }
}
