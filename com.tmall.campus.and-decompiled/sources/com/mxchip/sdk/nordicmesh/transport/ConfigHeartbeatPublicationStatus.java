package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.Features;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.utils.DeviceFeatureUtils;
import com.mxchip.sdk.nordicmesh.utils.HeartbeatPublication;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigHeartbeatPublicationStatus extends ConfigStatusMessage implements Parcelable {
    public static final Parcelable.Creator<ConfigHeartbeatPublicationStatus> CREATOR = new Parcelable.Creator<ConfigHeartbeatPublicationStatus>() { // from class: com.mxchip.sdk.nordicmesh.transport.ConfigHeartbeatPublicationStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigHeartbeatPublicationStatus createFromParcel(Parcel parcel) {
            return new ConfigHeartbeatPublicationStatus((AccessMessage) parcel.readParcelable(AccessMessage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigHeartbeatPublicationStatus[] newArray(int i) {
            return new ConfigHeartbeatPublicationStatus[i];
        }
    };
    private static final int OP_CODE = 6;
    private static final String TAG = "ConfigHeartbeatPublicationStatus";
    private HeartbeatPublication heartbeatPublication;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return 6;
    }

    public ConfigHeartbeatPublicationStatus(@NonNull AccessMessage accessMessage) {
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
        int iUnsignedByteToInt = MeshParserUtils.unsignedByteToInt(this.mParameters[3]);
        int iUnsignedByteToInt2 = MeshParserUtils.unsignedByteToInt(this.mParameters[4]);
        int iUnsignedByteToInt3 = MeshParserUtils.unsignedByteToInt(this.mParameters[5]);
        byte[] bArr2 = this.mParameters;
        int iUnsignedBytesToInt2 = MeshParserUtils.unsignedBytesToInt(bArr2[6], bArr2[7]);
        Features features = new Features(DeviceFeatureUtils.getFriendFeature(iUnsignedBytesToInt2), DeviceFeatureUtils.getLowPowerFeature(iUnsignedBytesToInt2), DeviceFeatureUtils.getProxyFeature(iUnsignedBytesToInt2), DeviceFeatureUtils.getRelayFeature(iUnsignedBytesToInt2));
        byte[] bArr3 = this.mParameters;
        this.heartbeatPublication = new HeartbeatPublication(iUnsignedBytesToInt, (byte) iUnsignedByteToInt, (byte) iUnsignedByteToInt2, iUnsignedByteToInt3, features, MeshParserUtils.unsignedBytesToInt(bArr3[8], bArr3[9]));
        String str = TAG;
        MeshLogger.debug(str, "Status code: " + this.mStatusCode);
        MeshLogger.debug(str, "Status message: " + this.mStatusCodeName);
        MeshLogger.debug(str, "Heartbeat publication: " + this.heartbeatPublication.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((AccessMessage) this.mMessage, i);
    }

    public final boolean isSuccessful() {
        return this.mStatusCode == 0;
    }

    public HeartbeatPublication getHeartbeatPublication() {
        return this.heartbeatPublication;
    }
}
