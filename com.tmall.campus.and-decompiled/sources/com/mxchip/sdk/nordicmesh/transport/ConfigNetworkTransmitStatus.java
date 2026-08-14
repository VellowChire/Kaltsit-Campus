package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ConfigNetworkTransmitStatus extends ConfigStatusMessage implements Parcelable {
    private static final Parcelable.Creator<ConfigNetworkTransmitStatus> CREATOR = new Parcelable.Creator<ConfigNetworkTransmitStatus>() { // from class: com.mxchip.sdk.nordicmesh.transport.ConfigNetworkTransmitStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigNetworkTransmitStatus createFromParcel(Parcel parcel) {
            return new ConfigNetworkTransmitStatus((AccessMessage) parcel.readParcelable(AccessMessage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigNetworkTransmitStatus[] newArray(int i) {
            return new ConfigNetworkTransmitStatus[i];
        }
    };
    private static final int OP_CODE = 32805;
    private static final String TAG = "ConfigNetworkTransmitStatus";
    private int mNetworkTransmitCount;
    private int mNetworkTransmitIntervalSteps;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return OP_CODE;
    }

    public ConfigNetworkTransmitStatus(@NonNull AccessMessage accessMessage) {
        super(accessMessage);
        this.mParameters = accessMessage.getParameters();
        parseStatusParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ConfigStatusMessage
    public void parseStatusParameters() {
        byte b = ((AccessMessage) this.mMessage).getAccessPdu()[2];
        this.mNetworkTransmitCount = b & 7;
        this.mNetworkTransmitIntervalSteps = (b >> 3) & 31;
    }

    public int getNetworkTransmitCount() {
        return this.mNetworkTransmitCount;
    }

    public int getNetworkTransmitIntervalSteps() {
        return this.mNetworkTransmitIntervalSteps;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((AccessMessage) this.mMessage, i);
    }
}
