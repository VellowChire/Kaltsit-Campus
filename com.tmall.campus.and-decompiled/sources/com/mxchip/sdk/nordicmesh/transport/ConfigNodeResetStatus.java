package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigNodeResetStatus extends ConfigStatusMessage implements Parcelable {
    private static final Parcelable.Creator<ConfigNodeResetStatus> CREATOR = new Parcelable.Creator<ConfigNodeResetStatus>() { // from class: com.mxchip.sdk.nordicmesh.transport.ConfigNodeResetStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigNodeResetStatus createFromParcel(Parcel parcel) {
            return new ConfigNodeResetStatus((AccessMessage) parcel.readParcelable(AccessMessage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigNodeResetStatus[] newArray(int i) {
            return new ConfigNodeResetStatus[i];
        }
    };
    private static final int OP_CODE = 32842;
    private static final String TAG = "ConfigNodeResetStatus";

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return OP_CODE;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ConfigStatusMessage
    public final void parseStatusParameters() {
    }

    public ConfigNodeResetStatus(@NonNull AccessMessage accessMessage) {
        super(accessMessage);
        this.mParameters = accessMessage.getParameters();
        parseStatusParameters();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((AccessMessage) this.mMessage, i);
    }
}
