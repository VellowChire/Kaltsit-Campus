package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigModelSubscriptionStatus extends ConfigStatusMessage implements Parcelable {
    private static final int CONFIG_MODEL_APP_BIND_STATUS_VENDOR_MODEL_PDU_LENGTH = 9;
    private static final int CONFIG_MODEL_PUBLICATION_STATUS_SIG_MODEL_PDU_LENGTH = 7;
    private static final Parcelable.Creator<ConfigModelSubscriptionStatus> CREATOR = new Parcelable.Creator<ConfigModelSubscriptionStatus>() { // from class: com.mxchip.sdk.nordicmesh.transport.ConfigModelSubscriptionStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigModelSubscriptionStatus createFromParcel(Parcel parcel) {
            return new ConfigModelSubscriptionStatus((AccessMessage) parcel.readParcelable(AccessMessage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigModelSubscriptionStatus[] newArray(int i) {
            return new ConfigModelSubscriptionStatus[i];
        }
    };
    private static final int OP_CODE = 32799;
    private static final String TAG = "ConfigModelSubscriptionStatus";
    private int mElementAddress;
    private int mModelIdentifier;
    private int mSubscriptionAddress;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return OP_CODE;
    }

    public ConfigModelSubscriptionStatus(@NonNull AccessMessage accessMessage) {
        super(accessMessage);
        this.mParameters = accessMessage.getParameters();
        parseStatusParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ConfigStatusMessage
    public final void parseStatusParameters() {
        byte b = this.mParameters[0];
        this.mStatusCode = b;
        this.mStatusCodeName = getStatusCodeName(b);
        byte[] bArr = this.mParameters;
        this.mElementAddress = MeshParserUtils.unsignedBytesToInt(bArr[1], bArr[2]);
        byte[] bArr2 = this.mParameters;
        this.mSubscriptionAddress = MeshParserUtils.unsignedBytesToInt(bArr2[3], bArr2[4]);
        byte[] bArr3 = this.mParameters;
        if (bArr3.length == 7) {
            this.mModelIdentifier = MeshParserUtils.unsignedBytesToInt(bArr3[5], bArr3[6]);
        } else {
            this.mModelIdentifier = MeshParserUtils.bytesToInt(new byte[]{bArr3[6], bArr3[5], bArr3[8], bArr3[7]});
        }
        String str = TAG;
        MeshLogger.debug(str, "Status code: " + this.mStatusCode);
        MeshLogger.debug(str, "Status message: " + this.mStatusCodeName);
        MeshLogger.debug(str, "Element Address: " + MeshAddress.formatAddress(this.mElementAddress));
        MeshLogger.debug(str, "Subscription Address: " + MeshAddress.formatAddress(this.mSubscriptionAddress));
        MeshLogger.debug(str, "Model Identifier: " + Integer.toHexString(this.mModelIdentifier));
    }

    public int getElementAddress() {
        return this.mElementAddress;
    }

    public int getSubscriptionAddress() {
        return this.mSubscriptionAddress;
    }

    public final int getModelIdentifier() {
        return this.mModelIdentifier;
    }

    public final boolean isSuccessful() {
        return this.mStatusCode == 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((AccessMessage) this.mMessage, i);
    }
}
