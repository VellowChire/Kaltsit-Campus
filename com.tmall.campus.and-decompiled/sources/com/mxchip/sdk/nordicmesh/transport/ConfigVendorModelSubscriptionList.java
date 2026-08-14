package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigVendorModelSubscriptionList extends ConfigStatusMessage implements Parcelable {
    private static final Parcelable.Creator<ConfigVendorModelSubscriptionList> CREATOR = new Parcelable.Creator<ConfigVendorModelSubscriptionList>() { // from class: com.mxchip.sdk.nordicmesh.transport.ConfigVendorModelSubscriptionList.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigVendorModelSubscriptionList createFromParcel(Parcel parcel) {
            return new ConfigVendorModelSubscriptionList((AccessMessage) parcel.readParcelable(AccessMessage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigVendorModelSubscriptionList[] newArray(int i) {
            return new ConfigVendorModelSubscriptionList[i];
        }
    };
    private static final int OP_CODE = 32812;
    private static final String TAG = "ConfigVendorModelSubscriptionList";
    private int mElementAddress;
    private int mModelIdentifier;
    private final List<Integer> mSubscriptionAddresses;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return OP_CODE;
    }

    public ConfigVendorModelSubscriptionList(@NonNull AccessMessage accessMessage) {
        super(accessMessage);
        this.mSubscriptionAddresses = new ArrayList();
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
        this.mModelIdentifier = MeshParserUtils.bytesToInt(new byte[]{bArr2[4], bArr2[3], bArr2[6], bArr2[5]});
        MeshLogger.debug(TAG, "Status code: " + this.mStatusCode);
        MeshLogger.debug(TAG, "Status message: " + this.mStatusCodeName);
        MeshLogger.debug(TAG, "Element Address: " + MeshAddress.formatAddress(this.mElementAddress));
        MeshLogger.debug(TAG, "Model Identifier: " + Integer.toHexString(this.mModelIdentifier));
        int i = 7;
        while (true) {
            byte[] bArr3 = this.mParameters;
            if (i >= bArr3.length) {
                return;
            }
            int iUnsignedBytesToInt = MeshParserUtils.unsignedBytesToInt(bArr3[i], bArr3[i + 1]);
            this.mSubscriptionAddresses.add(Integer.valueOf(iUnsignedBytesToInt));
            MeshLogger.debug(TAG, "Subscription Address: " + MeshAddress.formatAddress(iUnsignedBytesToInt));
            i += 2;
        }
    }

    public int getElementAddress() {
        return this.mElementAddress;
    }

    public List<Integer> getSubscriptionAddresses() {
        return this.mSubscriptionAddresses;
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
