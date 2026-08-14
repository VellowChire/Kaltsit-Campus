package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigAppKeyStatus extends ConfigStatusMessage implements Parcelable {
    public static final Parcelable.Creator<ConfigAppKeyStatus> CREATOR = new Parcelable.Creator<ConfigAppKeyStatus>() { // from class: com.mxchip.sdk.nordicmesh.transport.ConfigAppKeyStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigAppKeyStatus createFromParcel(Parcel parcel) {
            return new ConfigAppKeyStatus((AccessMessage) parcel.readParcelable(AccessMessage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigAppKeyStatus[] newArray(int i) {
            return new ConfigAppKeyStatus[i];
        }
    };
    private static final int OP_CODE = 32771;
    private static final String TAG = "ConfigAppKeyStatus";
    private int mAppKeyIndex;
    private int mNetKeyIndex;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public final int getOpCode() {
        return OP_CODE;
    }

    public ConfigAppKeyStatus(@NonNull AccessMessage accessMessage) {
        super(accessMessage);
        this.mParameters = accessMessage.getParameters();
        parseStatusParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ConfigStatusMessage
    public final void parseStatusParameters() {
        byte b = this.mParameters[0];
        this.mStatusCode = b;
        this.mStatusCodeName = getStatusCodeName(b);
        ArrayList<Integer> arrayListDecode = decode(this.mParameters.length, 1);
        this.mNetKeyIndex = arrayListDecode.get(0).intValue();
        this.mAppKeyIndex = arrayListDecode.get(1).intValue();
        MeshLogger.debug(TAG, "Status code: " + this.mStatusCode);
        MeshLogger.debug(TAG, "Status message: " + this.mStatusCodeName);
        MeshLogger.debug(TAG, "Net key index: " + Integer.toHexString(this.mNetKeyIndex));
        MeshLogger.debug(TAG, "App key index: " + Integer.toHexString(this.mAppKeyIndex));
    }

    public final int getNetKeyIndex() {
        return this.mNetKeyIndex;
    }

    public final int getAppKeyIndex() {
        return this.mAppKeyIndex;
    }

    public final boolean isSuccessful() {
        return this.mStatusCode == 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((AccessMessage) this.mMessage, i);
    }
}
