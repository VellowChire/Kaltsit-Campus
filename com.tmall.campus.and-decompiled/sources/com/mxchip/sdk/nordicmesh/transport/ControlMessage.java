package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.mxchip.sdk.nordicmesh.NetworkKey;
import com.mxchip.sdk.nordicmesh.control.TransportControlMessage;

/* JADX INFO: loaded from: classes6.dex */
public final class ControlMessage extends Message {
    public static final Parcelable.Creator<ControlMessage> CREATOR = new Parcelable.Creator<ControlMessage>() { // from class: com.mxchip.sdk.nordicmesh.transport.ControlMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ControlMessage createFromParcel(Parcel parcel) {
            return new ControlMessage(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ControlMessage[] newArray(int i) {
            return new ControlMessage[i];
        }
    };
    protected SparseArray<byte[]> lowerTransportControlPdu;
    private TransportControlMessage transportControlMessage;
    private byte[] transportControlPdu;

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

    public ControlMessage() {
        this.lowerTransportControlPdu = new SparseArray<>();
        this.ctl = 1;
    }

    public ControlMessage(Parcel parcel) {
        super(parcel);
        this.lowerTransportControlPdu = new SparseArray<>();
        this.lowerTransportControlPdu = readSparseArrayToParcelable(parcel);
        this.transportControlPdu = parcel.createByteArray();
        this.transportControlMessage = (TransportControlMessage) parcel.readValue(TransportControlMessage.class.getClassLoader());
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.Message
    public int getCtl() {
        return this.ctl;
    }

    public byte[] getTransportControlPdu() {
        return this.transportControlPdu;
    }

    public void setTransportControlPdu(byte[] bArr) {
        this.transportControlPdu = bArr;
    }

    public SparseArray<byte[]> getLowerTransportControlPdu() {
        return this.lowerTransportControlPdu;
    }

    public void setLowerTransportControlPdu(SparseArray<byte[]> sparseArray) {
        this.lowerTransportControlPdu = sparseArray;
    }

    public TransportControlMessage getTransportControlMessage() {
        return this.transportControlMessage;
    }

    public void setTransportControlMessage(TransportControlMessage transportControlMessage) {
        this.transportControlMessage = transportControlMessage;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        writeSparseArrayToParcelable(parcel, this.lowerTransportControlPdu);
        parcel.writeByteArray(this.transportControlPdu);
        parcel.writeValue(this.transportControlMessage);
    }
}
