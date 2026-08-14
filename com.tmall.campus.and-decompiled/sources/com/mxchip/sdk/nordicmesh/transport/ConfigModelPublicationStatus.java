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
public class ConfigModelPublicationStatus extends ConfigStatusMessage implements Parcelable {
    private static final int CONFIG_MODEL_APP_BIND_STATUS_VENDOR_MODEL_PDU_LENGTH = 14;
    private static final int CONFIG_MODEL_PUBLICATION_STATUS_SIG_MODEL_PDU_LENGTH = 12;
    private static final Parcelable.Creator<ConfigModelPublicationStatus> CREATOR = new Parcelable.Creator<ConfigModelPublicationStatus>() { // from class: com.mxchip.sdk.nordicmesh.transport.ConfigModelPublicationStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigModelPublicationStatus createFromParcel(Parcel parcel) {
            return new ConfigModelPublicationStatus((AccessMessage) parcel.readParcelable(AccessMessage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigModelPublicationStatus[] newArray(int i) {
            return new ConfigModelPublicationStatus[i];
        }
    };
    private static final int OP_CODE = 32793;
    private static final String TAG = "ConfigModelPublicationStatus";
    private boolean credentialFlag;
    private int mAppKeyIndex;
    private int mElementAddress;
    private int mModelIdentifier;
    private int publicationResolution;
    private int publicationSteps;
    private int publishAddress;
    private int publishRetransmitCount;
    private int publishRetransmitIntervalSteps;
    private int publishTtl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return OP_CODE;
    }

    public ConfigModelPublicationStatus(@NonNull AccessMessage accessMessage) {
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
        this.publishAddress = MeshParserUtils.unsignedBytesToInt(bArr2[3], bArr2[4]);
        byte[] bArr3 = this.mParameters;
        byte[] bArr4 = {(byte) (bArr3[6] & 15), bArr3[5]};
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr4);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        this.mAppKeyIndex = byteBufferWrap.order(byteOrder).getShort();
        byte[] bArr5 = this.mParameters;
        this.credentialFlag = ((bArr5[6] & 240) >> 4) == 1;
        this.publishTtl = MeshParserUtils.unsignedByteToInt(bArr5[7]);
        int iUnsignedByteToInt = MeshParserUtils.unsignedByteToInt(this.mParameters[8]);
        this.publicationSteps = iUnsignedByteToInt & 63;
        this.publicationResolution = iUnsignedByteToInt >> 6;
        int iUnsignedByteToInt2 = MeshParserUtils.unsignedByteToInt(this.mParameters[9]);
        this.publishRetransmitCount = 7 & iUnsignedByteToInt2;
        this.publishRetransmitIntervalSteps = iUnsignedByteToInt2 >> 3;
        byte[] bArr6 = this.mParameters;
        if (bArr6.length == 12) {
            this.mModelIdentifier = MeshParserUtils.unsignedBytesToInt(bArr6[10], bArr6[11]);
        } else {
            this.mModelIdentifier = ByteBuffer.wrap(new byte[]{bArr6[11], bArr6[10], bArr6[13], bArr6[12]}).order(byteOrder).getInt();
        }
        String str = TAG;
        MeshLogger.debug(str, "Status code: " + this.mStatusCode);
        MeshLogger.debug(str, "Status message: " + this.mStatusCodeName);
        MeshLogger.debug(str, "Element address: " + MeshAddress.formatAddress(this.mElementAddress));
        MeshLogger.debug(str, "Publish Address: " + MeshAddress.formatAddress(this.publishAddress));
        MeshLogger.debug(str, "App key index: " + MeshParserUtils.bytesToHex(bArr4, false));
        MeshLogger.debug(str, "Credential Flag: " + this.credentialFlag);
        MeshLogger.debug(str, "Publish TTL: " + this.publishTtl);
        MeshLogger.debug(str, "Publish Period where steps: " + this.publicationSteps + " and resolution: " + this.publicationResolution);
        StringBuilder sb = new StringBuilder();
        sb.append("Publish Retransmit Count: ");
        sb.append(this.publishRetransmitCount);
        MeshLogger.debug(str, sb.toString());
        MeshLogger.debug(str, "Publish Retransmit Interval Steps: " + this.publishRetransmitIntervalSteps);
        MeshLogger.debug(str, "Model Identifier: " + Integer.toHexString(this.mModelIdentifier));
        MeshLogger.debug(str, "Publication status: " + MeshParserUtils.bytesToHex(this.mParameters, false));
    }

    public int getElementAddress() {
        return this.mElementAddress;
    }

    public final int getAppKeyIndex() {
        return this.mAppKeyIndex;
    }

    public boolean isSuccessful() {
        return this.mStatusCode == 0;
    }

    public int getPublishAddress() {
        return this.publishAddress;
    }

    public boolean getCredentialFlag() {
        return this.credentialFlag;
    }

    public int getPublishTtl() {
        return this.publishTtl;
    }

    public int getPublicationSteps() {
        return this.publicationSteps;
    }

    public int getPublicationResolution() {
        return this.publicationResolution;
    }

    public int getPublishRetransmitCount() {
        return this.publishRetransmitCount;
    }

    public int getPublishRetransmitIntervalSteps() {
        return this.publishRetransmitIntervalSteps;
    }

    public int getModelIdentifier() {
        return this.mModelIdentifier;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((AccessMessage) this.mMessage, i);
    }
}
