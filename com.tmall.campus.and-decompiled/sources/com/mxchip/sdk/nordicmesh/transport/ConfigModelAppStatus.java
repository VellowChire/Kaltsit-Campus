package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigModelAppStatus extends ConfigStatusMessage implements Parcelable {
    private static final int CONFIG_MODEL_APP_BIND_STATUS_SIG_MODEL = 7;
    private static final int CONFIG_MODEL_APP_BIND_STATUS_VENDOR_MODEL = 9;
    private static final Parcelable.Creator<ConfigModelAppStatus> CREATOR = new Parcelable.Creator<ConfigModelAppStatus>() { // from class: com.mxchip.sdk.nordicmesh.transport.ConfigModelAppStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigModelAppStatus createFromParcel(Parcel parcel) {
            return new ConfigModelAppStatus((AccessMessage) parcel.readParcelable(AccessMessage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigModelAppStatus[] newArray(int i) {
            return new ConfigModelAppStatus[i];
        }
    };
    private static final int OP_CODE = 32830;
    private static final String TAG = "ConfigModelAppStatus";
    private int mAppKeyIndex;
    private int mElementAddress;
    private int mModelIdentifier;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return OP_CODE;
    }

    public ConfigModelAppStatus(@NonNull AccessMessage accessMessage) {
        super(accessMessage);
        this.mParameters = accessMessage.getParameters();
        parseStatusParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ConfigStatusMessage
    public final void parseStatusParameters() {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(((AccessMessage) this.mMessage).getParameters()).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.position(0);
        byte b = byteBufferOrder.get();
        this.mStatusCode = b;
        this.mStatusCodeName = getStatusCodeName(b);
        byte[] bArr = this.mParameters;
        this.mElementAddress = MeshParserUtils.unsignedBytesToInt(bArr[1], bArr[2]);
        byte[] bArr2 = this.mParameters;
        byte[] bArr3 = {(byte) (bArr2[4] & 15), bArr2[3]};
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr3);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        this.mAppKeyIndex = byteBufferWrap.order(byteOrder).getShort();
        byte[] bArr4 = this.mParameters;
        if (bArr4.length == 7) {
            this.mModelIdentifier = MeshParserUtils.unsignedBytesToInt(bArr4[5], bArr4[6]);
        } else {
            this.mModelIdentifier = ByteBuffer.wrap(new byte[]{bArr4[6], bArr4[5], bArr4[8], bArr4[7]}).order(byteOrder).getInt();
        }
        String str = TAG;
        MeshLogger.debug(str, "Status code: " + this.mStatusCode);
        MeshLogger.debug(str, "Status message: " + this.mStatusCodeName);
        MeshLogger.debug(str, "Element address: " + MeshAddress.formatAddress(this.mElementAddress));
        MeshLogger.debug(str, "App key index: " + MeshParserUtils.bytesToHex(bArr3, false));
        MeshLogger.debug(str, "Model identifier: " + Integer.toHexString(this.mModelIdentifier));
    }

    public int getElementAddress() {
        return this.mElementAddress;
    }

    public final int getAppKeyIndex() {
        return this.mAppKeyIndex;
    }

    public final int getModelIdentifier() {
        return this.mModelIdentifier;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((AccessMessage) this.mMessage, i);
    }

    public boolean isSuccessful() {
        return this.mStatusCode == 0;
    }
}
