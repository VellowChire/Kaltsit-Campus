package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigNetKeyStatus extends ConfigStatusMessage implements Parcelable {
    public static final Parcelable.Creator<ConfigNetKeyStatus> CREATOR = new Parcelable.Creator<ConfigNetKeyStatus>() { // from class: com.mxchip.sdk.nordicmesh.transport.ConfigNetKeyStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigNetKeyStatus createFromParcel(Parcel parcel) {
            return new ConfigNetKeyStatus((AccessMessage) parcel.readParcelable(AccessMessage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigNetKeyStatus[] newArray(int i) {
            return new ConfigNetKeyStatus[i];
        }
    };
    private static final int OP_CODE = 32836;
    private static final String TAG = "ConfigNetKeyStatus";
    private int mNetKeyIndex;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public final int getOpCode() {
        return OP_CODE;
    }

    public ConfigNetKeyStatus(@NonNull AccessMessage accessMessage) {
        super(accessMessage);
        this.mParameters = accessMessage.getParameters();
        parseStatusParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ConfigStatusMessage
    public final void parseStatusParameters() {
        byte b = this.mParameters[0];
        this.mStatusCode = b;
        this.mStatusCodeName = getStatusCodeName(b);
        this.mNetKeyIndex = decode(this.mParameters.length, 1).get(0).intValue();
        String str = TAG;
        MeshLogger.debug(str, "Status code: " + this.mStatusCode);
        MeshLogger.debug(str, "Status message: " + this.mStatusCodeName);
        MeshLogger.debug(str, "Net key index: " + Integer.toHexString(this.mNetKeyIndex));
    }

    public final int getNetKeyIndex() {
        return this.mNetKeyIndex;
    }

    public final boolean isSuccessful() {
        return this.mStatusCode == 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((AccessMessage) this.mMessage, i);
    }
}
