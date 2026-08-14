package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.NetworkKey;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class AccessMessage extends Message {
    public static final Parcelable.Creator<AccessMessage> CREATOR = new Parcelable.Creator<AccessMessage>() { // from class: com.mxchip.sdk.nordicmesh.transport.AccessMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AccessMessage createFromParcel(Parcel parcel) {
            return new AccessMessage(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AccessMessage[] newArray(int i) {
            return new AccessMessage[i];
        }
    };
    private byte[] accessPdu;
    private boolean isRequiredSegmented;
    private UUID label;
    private SparseArray<byte[]> lowerTransportAccessPdu;
    private byte[] transportPdu;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.Message
    public /* bridge */ /* synthetic */ NetworkKey getNetworkKey() {
        return super.getNetworkKey();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.Message
    public /* bridge */ /* synthetic */ void setNetworkKey(NetworkKey networkKey) {
        super.setNetworkKey(networkKey);
    }

    public AccessMessage() {
        this.lowerTransportAccessPdu = new SparseArray<>();
        this.ctl = 0;
    }

    public AccessMessage(Parcel parcel) {
        super(parcel);
        this.lowerTransportAccessPdu = new SparseArray<>();
        ParcelUuid parcelUuid = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
        if (parcelUuid != null) {
            this.label = parcelUuid.getUuid();
        }
        this.lowerTransportAccessPdu = readSparseArrayToParcelable(parcel);
        this.accessPdu = parcel.createByteArray();
        this.transportPdu = parcel.createByteArray();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(new ParcelUuid(this.label), i);
        writeSparseArrayToParcelable(parcel, this.lowerTransportAccessPdu);
        parcel.writeByteArray(this.accessPdu);
        parcel.writeByteArray(this.transportPdu);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.Message
    public int getCtl() {
        return this.ctl;
    }

    public UUID getLabel() {
        return this.label;
    }

    public void setLabel(@NonNull UUID uuid) {
        this.label = uuid;
    }

    public final byte[] getAccessPdu() {
        return this.accessPdu;
    }

    public final void setAccessPdu(byte[] bArr) {
        this.accessPdu = bArr;
    }

    public final byte[] getUpperTransportPdu() {
        return this.transportPdu;
    }

    public final void setUpperTransportPdu(byte[] bArr) {
        this.transportPdu = bArr;
    }

    public final SparseArray<byte[]> getLowerTransportAccessPdu() {
        return this.lowerTransportAccessPdu;
    }

    public final void setLowerTransportAccessPdu(SparseArray<byte[]> sparseArray) {
        this.lowerTransportAccessPdu = sparseArray;
    }

    public boolean isRequiredSegmented() {
        return this.isRequiredSegmented;
    }

    public void setRequiredSegmented(boolean z) {
        this.isRequiredSegmented = z;
    }
}
