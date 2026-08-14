package com.mxchip.sdk.nordicmesh.provisionerstates;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.mxchip.sdk.nordicmesh.utils.AuthenticationOOBMethods;
import com.mxchip.sdk.nordicmesh.utils.SecureUtils;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class UnprovisionedMeshNode extends UnprovisionedBaseMeshNode {
    public static final Parcelable.Creator<UnprovisionedMeshNode> CREATOR = new Parcelable.Creator<UnprovisionedMeshNode>() { // from class: com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedMeshNode.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UnprovisionedMeshNode createFromParcel(Parcel parcel) {
            return new UnprovisionedMeshNode(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UnprovisionedMeshNode[] newArray(int i) {
            return new UnprovisionedMeshNode[i];
        }
    };

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ byte[] getFlags() {
        return super.getFlags();
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ int getKeyIndex() {
        return super.getKeyIndex();
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ String getNodeName() {
        return super.getNodeName();
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ int getUnicastAddress() {
        return super.getUnicastAddress();
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ void setFlags(byte[] bArr) {
        super.setFlags(bArr);
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ void setIvIndex(byte[] bArr) {
        super.setIvIndex(bArr);
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ void setKeyIndex(int i) {
        super.setKeyIndex(i);
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ void setUnicastAddress(int i) {
        super.setUnicastAddress(i);
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ short getAuthActionUsed() {
        return super.getAuthActionUsed();
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ AuthenticationOOBMethods getAuthMethodUsed() {
        return super.getAuthMethodUsed();
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ byte[] getDeviceKey() {
        return super.getDeviceKey();
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ UUID getDeviceUuid() {
        return super.getDeviceUuid();
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    @Nullable
    public /* bridge */ /* synthetic */ byte[] getInputAuthentication() {
        return super.getInputAuthentication();
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ int getNumberOfElements() {
        return super.getNumberOfElements();
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ ProvisioningCapabilities getProvisioningCapabilities() {
        return super.getProvisioningCapabilities();
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ byte[] getProvisioningCapabilitiesPdu() {
        return super.getProvisioningCapabilitiesPdu();
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ byte[] getProvisioningInvitePdu() {
        return super.getProvisioningInvitePdu();
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ byte[] getProvisioningStartPdu() {
        return super.getProvisioningStartPdu();
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ long getTimeStamp() {
        return super.getTimeStamp();
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ int getTtl() {
        return super.getTtl();
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ boolean isProvisioned() {
        return super.isProvisioned();
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ boolean isSecure() {
        return super.isSecure();
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedBaseMeshNode
    public /* bridge */ /* synthetic */ void setTtl(int i) {
        super.setTtl(i);
    }

    public UnprovisionedMeshNode(UUID uuid) {
        super(uuid);
    }

    public UnprovisionedMeshNode(Parcel parcel) {
        super((UUID) parcel.readSerializable());
        this.isProvisioned = parcel.readByte() != 0;
        this.isConfigured = parcel.readByte() != 0;
        this.nodeName = parcel.readString();
        this.provisionerPublicKeyXY = parcel.createByteArray();
        this.provisioneePublicKeyXY = parcel.createByteArray();
        this.sharedECDHSecret = parcel.createByteArray();
        this.provisionerRandom = parcel.createByteArray();
        this.provisioneeConfirmation = parcel.createByteArray();
        this.authenticationValue = parcel.createByteArray();
        this.provisioneeRandom = parcel.createByteArray();
        this.networkKey = parcel.createByteArray();
        this.identityKey = parcel.createByteArray();
        this.keyIndex = parcel.readInt();
        this.mFlags = parcel.createByteArray();
        this.ivIndex = parcel.createByteArray();
        this.unicastAddress = parcel.readInt();
        this.deviceKey = parcel.createByteArray();
        this.ttl = parcel.readInt();
        this.provisioningInvitePdu = parcel.createByteArray();
        this.provisioningCapabilitiesPdu = parcel.createByteArray();
        ProvisioningCapabilities provisioningCapabilities = (ProvisioningCapabilities) parcel.readParcelable(ProvisioningCapabilities.class.getClassLoader());
        this.provisioningCapabilities = provisioningCapabilities;
        if (provisioningCapabilities != null) {
            this.numberOfElements = provisioningCapabilities.getNumberOfElements();
        }
        this.provisioningStartPdu = parcel.createByteArray();
        this.authMethodUsed = AuthenticationOOBMethods.fromValue(parcel.readInt());
        this.authActionUsed = (short) parcel.readInt();
        this.authenticationValue = parcel.createByteArray();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.deviceUuid);
        parcel.writeByte(this.isProvisioned ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isConfigured ? (byte) 1 : (byte) 0);
        parcel.writeString(this.nodeName);
        parcel.writeByteArray(this.provisionerPublicKeyXY);
        parcel.writeByteArray(this.provisioneePublicKeyXY);
        parcel.writeByteArray(this.sharedECDHSecret);
        parcel.writeByteArray(this.provisionerRandom);
        parcel.writeByteArray(this.provisioneeConfirmation);
        parcel.writeByteArray(this.authenticationValue);
        parcel.writeByteArray(this.provisioneeRandom);
        parcel.writeByteArray(this.networkKey);
        parcel.writeByteArray(this.identityKey);
        parcel.writeInt(this.keyIndex);
        parcel.writeByteArray(this.mFlags);
        parcel.writeByteArray(this.ivIndex);
        parcel.writeInt(this.unicastAddress);
        parcel.writeByteArray(this.deviceKey);
        parcel.writeInt(this.ttl);
        parcel.writeByteArray(this.provisioningInvitePdu);
        parcel.writeByteArray(this.provisioningCapabilitiesPdu);
        parcel.writeParcelable(this.provisioningCapabilities, i);
        parcel.writeByteArray(this.provisioningStartPdu);
        parcel.writeInt(this.authMethodUsed.ordinal());
        parcel.writeInt(this.authActionUsed);
        parcel.writeByteArray(this.authenticationValue);
        parcel.writeByteArray(this.inputAuthentication);
    }

    public byte[] getSharedECDHSecret() {
        return this.sharedECDHSecret;
    }

    public void setSharedECDHSecret(byte[] bArr) {
        this.sharedECDHSecret = bArr;
    }

    public byte[] getProvisionerPublicKeyXY() {
        return this.provisionerPublicKeyXY;
    }

    public void setProvisionerPublicKeyXY(byte[] bArr) {
        this.provisionerPublicKeyXY = bArr;
    }

    public byte[] getProvisioneePublicKeyXY() {
        return this.provisioneePublicKeyXY;
    }

    public void setProvisioneePublicKeyXY(byte[] bArr) {
        this.provisioneePublicKeyXY = bArr;
    }

    public byte[] getProvisionerRandom() {
        return this.provisionerRandom;
    }

    public void setProvisionerRandom(byte[] bArr) {
        this.provisionerRandom = bArr;
    }

    public byte[] getProvisioneeConfirmation() {
        return this.provisioneeConfirmation;
    }

    public void setProvisioneeConfirmation(byte[] bArr) {
        this.provisioneeConfirmation = bArr;
    }

    public byte[] getAuthenticationValue() {
        return this.authenticationValue;
    }

    public void setAuthenticationValue(byte[] bArr) {
        this.authenticationValue = bArr;
    }

    public byte[] getProvisioneeRandom() {
        return this.provisioneeRandom;
    }

    public void setProvisioneeRandom(byte[] bArr) {
        this.provisioneeRandom = bArr;
    }

    public byte[] getNetworkKey() {
        return this.networkKey;
    }

    public void setNetworkKey(byte[] bArr) {
        this.networkKey = bArr;
    }

    public void setDeviceKey(byte[] bArr) {
        this.deviceKey = bArr;
    }

    public void setProvisionedTime(long j) {
        this.mTimeStampInMillis = j;
    }

    public void setProvisioningCapabilities(ProvisioningCapabilities provisioningCapabilities) {
        this.numberOfElements = provisioningCapabilities.getNumberOfElements();
        this.provisioningCapabilities = provisioningCapabilities;
    }

    public void setAsProvisioned() {
        this.isProvisioned = true;
        this.identityKey = SecureUtils.calculateIdentityKey(this.networkKey);
    }
}
