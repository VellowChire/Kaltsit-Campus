package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.utils.HeartbeatSubscription;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigHeartbeatSubscriptionStatus extends ConfigStatusMessage implements Parcelable {
    public static final Parcelable.Creator<ConfigHeartbeatSubscriptionStatus> CREATOR = new Parcelable.Creator<ConfigHeartbeatSubscriptionStatus>() { // from class: com.mxchip.sdk.nordicmesh.transport.ConfigHeartbeatSubscriptionStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigHeartbeatSubscriptionStatus createFromParcel(Parcel parcel) {
            return new ConfigHeartbeatSubscriptionStatus((AccessMessage) parcel.readParcelable(AccessMessage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigHeartbeatSubscriptionStatus[] newArray(int i) {
            return new ConfigHeartbeatSubscriptionStatus[i];
        }
    };
    private static final int OP_CODE = 32828;
    private static final String TAG = "ConfigHeartbeatSubscriptionStatus";
    private HeartbeatSubscription heartbeatSubscription;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return OP_CODE;
    }

    public ConfigHeartbeatSubscriptionStatus(@NonNull AccessMessage accessMessage) {
        super(accessMessage);
        this.mParameters = accessMessage.getParameters();
        parseStatusParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ConfigStatusMessage
    public void parseStatusParameters() {
        byte b = this.mParameters[0];
        this.mStatusCode = b;
        this.mStatusCodeName = getStatusCodeName(b);
        byte[] bArr = this.mParameters;
        int iUnsignedBytesToInt = MeshParserUtils.unsignedBytesToInt(bArr[1], bArr[2]);
        byte[] bArr2 = this.mParameters;
        this.heartbeatSubscription = new HeartbeatSubscription(iUnsignedBytesToInt, MeshParserUtils.unsignedBytesToInt(bArr2[3], bArr2[4]), (byte) MeshParserUtils.unsignedByteToInt(this.mParameters[5]), (byte) MeshParserUtils.unsignedByteToInt(this.mParameters[6]), MeshParserUtils.unsignedByteToInt(this.mParameters[7]), MeshParserUtils.unsignedByteToInt(this.mParameters[8]));
        String str = TAG;
        MeshLogger.debug(str, "Status code: " + this.mStatusCode);
        MeshLogger.debug(str, "Status message: " + this.mStatusCodeName);
        MeshLogger.debug(str, "Heartbeat subscription: " + this.heartbeatSubscription.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((AccessMessage) this.mMessage, i);
    }

    public HeartbeatSubscription getHeartbeatSubscription() {
        return this.heartbeatSubscription;
    }

    public final boolean isSuccessful() {
        return this.mStatusCode == 0;
    }
}
