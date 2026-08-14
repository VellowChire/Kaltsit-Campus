package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.utils.CompositionDataParser;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigSigModelAppList extends ConfigStatusMessage implements Parcelable {
    public static final Parcelable.Creator<ConfigSigModelAppList> CREATOR = new Parcelable.Creator<ConfigSigModelAppList>() { // from class: com.mxchip.sdk.nordicmesh.transport.ConfigSigModelAppList.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigSigModelAppList createFromParcel(Parcel parcel) {
            return new ConfigSigModelAppList((AccessMessage) parcel.readParcelable(AccessMessage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigSigModelAppList[] newArray(int i) {
            return new ConfigSigModelAppList[i];
        }
    };
    private static final int OP_CODE = 32844;
    private static final String TAG = "ConfigSigModelAppList";
    private int mElementAddress;
    private final List<Integer> mKeyIndexes;
    private int mModelIdentifier;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public final int getOpCode() {
        return OP_CODE;
    }

    public ConfigSigModelAppList(@NonNull AccessMessage accessMessage) {
        super(accessMessage);
        this.mKeyIndexes = new ArrayList();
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
        this.mModelIdentifier = MeshParserUtils.unsignedBytesToInt(bArr2[3], bArr2[4]);
        MeshLogger.debug(TAG, "Status code: " + this.mStatusCode);
        MeshLogger.debug(TAG, "Status message: " + this.mStatusCodeName);
        MeshLogger.debug(TAG, "Element address: " + MeshAddress.formatAddress(this.mElementAddress));
        MeshLogger.debug(TAG, "Model identifier: " + CompositionDataParser.formatModelIdentifier(this.mModelIdentifier, false));
        this.mKeyIndexes.addAll(decode(this.mParameters.length, 5));
        Iterator<Integer> it = this.mKeyIndexes.iterator();
        while (it.hasNext()) {
            MeshLogger.debug(TAG, "AppKey Index: " + Integer.toHexString(it.next().intValue()));
        }
    }

    public final boolean isSuccessful() {
        return this.mStatusCode == 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((AccessMessage) this.mMessage, i);
    }

    public int getElementAddress() {
        return this.mElementAddress;
    }

    public int getModelIdentifier() {
        return this.mModelIdentifier;
    }

    public List<Integer> getKeyIndexes() {
        return this.mKeyIndexes;
    }
}
