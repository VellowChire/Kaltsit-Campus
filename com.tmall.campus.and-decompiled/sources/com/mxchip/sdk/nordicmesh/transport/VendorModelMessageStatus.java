package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class VendorModelMessageStatus extends ApplicationStatusMessage implements Parcelable {
    public static final Parcelable.Creator<VendorModelMessageStatus> CREATOR = new Parcelable.Creator<VendorModelMessageStatus>() { // from class: com.mxchip.sdk.nordicmesh.transport.VendorModelMessageStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VendorModelMessageStatus createFromParcel(Parcel parcel) {
            return new VendorModelMessageStatus((AccessMessage) parcel.readParcelable(AccessMessage.class.getClassLoader()), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VendorModelMessageStatus[] newArray(int i) {
            return new VendorModelMessageStatus[i];
        }
    };
    private static final String TAG = "VendorModelMessageStatus";
    private final int mModelIdentifier;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VendorModelMessageStatus(@NonNull AccessMessage accessMessage, int i) {
        super(accessMessage);
        this.mParameters = accessMessage.getParameters();
        this.mModelIdentifier = i;
        parseStatusParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ApplicationStatusMessage
    public void parseStatusParameters() {
        MeshLogger.debug(TAG, "Received Vendor model status: " + MeshParserUtils.bytesToHex(this.mParameters, false));
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return this.mMessage.getOpCode();
    }

    public int getCompanyIdentifier() {
        return this.mMessage.getCompanyIdentifier();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((AccessMessage) this.mMessage, i);
        parcel.writeInt(this.mModelIdentifier);
    }

    public final byte[] getAccessPayload() {
        return ((AccessMessage) this.mMessage).getAccessPdu();
    }

    public int getModelIdentifier() {
        return this.mModelIdentifier;
    }
}
