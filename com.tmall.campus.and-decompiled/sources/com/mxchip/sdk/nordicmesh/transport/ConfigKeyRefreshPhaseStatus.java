package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigKeyRefreshPhaseStatus extends ConfigStatusMessage implements Parcelable {
    public static final Parcelable.Creator<ConfigKeyRefreshPhaseStatus> CREATOR = new Parcelable.Creator<ConfigKeyRefreshPhaseStatus>() { // from class: com.mxchip.sdk.nordicmesh.transport.ConfigKeyRefreshPhaseStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigKeyRefreshPhaseStatus createFromParcel(Parcel parcel) {
            return new ConfigKeyRefreshPhaseStatus((AccessMessage) parcel.readParcelable(AccessMessage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigKeyRefreshPhaseStatus[] newArray(int i) {
            return new ConfigKeyRefreshPhaseStatus[i];
        }
    };
    private static final int OP_CODE = 32791;
    private static final String TAG = "ConfigKeyRefreshPhaseStatus";
    private int mNetKeyIndex;
    private int transition;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public final int getOpCode() {
        return OP_CODE;
    }

    public ConfigKeyRefreshPhaseStatus(@NonNull AccessMessage accessMessage) {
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
        this.transition = this.mParameters[3];
        String str = TAG;
        MeshLogger.debug(str, "Status code: " + this.mStatusCode);
        MeshLogger.debug(str, "Status message: " + this.mStatusCodeName);
        MeshLogger.debug(str, "Net key index: " + Integer.toHexString(this.mNetKeyIndex));
        MeshLogger.debug(str, "Transition: " + this.transition);
    }

    public final int getNetKeyIndex() {
        return this.mNetKeyIndex;
    }

    public final int getTransition() {
        return this.transition;
    }

    public final boolean isSuccessful() {
        return this.mStatusCode == 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((AccessMessage) this.mMessage, i);
    }
}
