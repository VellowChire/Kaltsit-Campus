package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ConfigProxyStatus extends ConfigStatusMessage implements Parcelable {
    private static final Parcelable.Creator<ConfigProxyStatus> CREATOR = new Parcelable.Creator<ConfigProxyStatus>() { // from class: com.mxchip.sdk.nordicmesh.transport.ConfigProxyStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigProxyStatus createFromParcel(Parcel parcel) {
            return new ConfigProxyStatus((AccessMessage) parcel.readParcelable(AccessMessage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigProxyStatus[] newArray(int i) {
            return new ConfigProxyStatus[i];
        }
    };
    private static final int OP_CODE = 32788;
    private static final String TAG = "ConfigProxyStatus";
    private int mProxyState;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return OP_CODE;
    }

    public ConfigProxyStatus(@NonNull AccessMessage accessMessage) {
        super(accessMessage);
        this.mParameters = accessMessage.getParameters();
        parseStatusParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ConfigStatusMessage
    public final void parseStatusParameters() {
        this.mProxyState = ((AccessMessage) this.mMessage).getAccessPdu()[2];
    }

    public int getProxyState() {
        return this.mProxyState;
    }

    public boolean isProxyFeatureEnabled() {
        return this.mProxyState == 1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((AccessMessage) this.mMessage, i);
    }
}
