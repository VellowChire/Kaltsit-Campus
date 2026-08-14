package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;

/* JADX INFO: loaded from: classes6.dex */
public final class ConfigRelayStatus extends ConfigStatusMessage implements Parcelable {
    public static final Parcelable.Creator<ConfigRelayStatus> CREATOR = new Parcelable.Creator<ConfigRelayStatus>() { // from class: com.mxchip.sdk.nordicmesh.transport.ConfigRelayStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigRelayStatus createFromParcel(Parcel parcel) {
            return new ConfigRelayStatus((AccessMessage) parcel.readParcelable(AccessMessage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigRelayStatus[] newArray(int i) {
            return new ConfigRelayStatus[i];
        }
    };
    private static final int OP_CODE = 32808;
    private static final String TAG = "ConfigRelayStatus";
    private int mRelay;
    private int mRelayRetransmitCount;
    private int mRelayRetransmitIntervalSteps;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return OP_CODE;
    }

    public ConfigRelayStatus(@NonNull AccessMessage accessMessage) {
        super(accessMessage);
        this.mParameters = accessMessage.getParameters();
        parseStatusParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ConfigStatusMessage
    public final void parseStatusParameters() {
        byte[] accessPdu = ((AccessMessage) this.mMessage).getAccessPdu();
        this.mRelay = accessPdu[2];
        byte b = accessPdu[3];
        this.mRelayRetransmitCount = b & 7;
        this.mRelayRetransmitIntervalSteps = (b >> 3) & 31;
        MeshLogger.debug(TAG, "Relay: " + this.mRelay);
        MeshLogger.debug(TAG, "Retransmit count: " + this.mRelayRetransmitCount);
        MeshLogger.debug(TAG, "Retransmit Interval steps: " + this.mRelayRetransmitIntervalSteps);
    }

    public int getRelay() {
        return this.mRelay;
    }

    public int getRelayRetransmitCount() {
        return this.mRelayRetransmitCount;
    }

    public int getRelayRetransmitIntervalSteps() {
        return this.mRelayRetransmitIntervalSteps;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((AccessMessage) this.mMessage, i);
    }
}
