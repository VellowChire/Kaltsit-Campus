package com.mxchip.sdk.nordicmesh.provisionerstates;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.mxchip.sdk.nordicmesh.InternalProvisioningCallbacks;
import com.mxchip.sdk.nordicmesh.InternalTransportCallbacks;
import com.mxchip.sdk.nordicmesh.MeshProvisioningStatusCallbacks;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.mxchip.sdk.nordicmesh.utils.SecureUtils;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class ProvisioningDataState extends ProvisioningState {
    public final String TAG = ProvisioningDataState.class.getSimpleName();
    public final InternalTransportCallbacks mInternalTransportCallbacks;
    public final UnprovisionedMeshNode mUnprovisionedMeshNode;
    public final InternalProvisioningCallbacks provisioningCallbacks;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ProvisioningDataState(@NonNull UnprovisionedMeshNode unprovisionedMeshNode, @NonNull InternalProvisioningCallbacks internalProvisioningCallbacks, @NonNull InternalTransportCallbacks internalTransportCallbacks, @NonNull MeshProvisioningStatusCallbacks meshProvisioningStatusCallbacks) {
        this.provisioningCallbacks = internalProvisioningCallbacks;
        this.mUnprovisionedMeshNode = unprovisionedMeshNode;
        this.mInternalTransportCallbacks = internalTransportCallbacks;
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public ProvisioningState.State getState() {
        return ProvisioningState.State.PROVISIONING_DATA;
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public void executeSend() {
        sendProvisioningData();
    }

    public final void sendProvisioningData() {
        this.mInternalTransportCallbacks.sendProvisioningPdu(this.mUnprovisionedMeshNode, createProvisioningDataPDU());
    }

    public final byte[] createProvisioningDataPDU() {
        byte[] bArrGenerateProvisioningSalt = generateProvisioningSalt();
        MeshLogger.debug(this.TAG, "Provisioning salt: " + MeshParserUtils.bytesToHex(bArrGenerateProvisioningSalt, false));
        byte[] sharedECDHSecret = this.mUnprovisionedMeshNode.getSharedECDHSecret();
        byte[] bArrCalculateCMAC = SecureUtils.calculateCMAC(sharedECDHSecret, bArrGenerateProvisioningSalt);
        byte[] bArrCalculateCMAC2 = SecureUtils.calculateCMAC(SecureUtils.PRSK, bArrCalculateCMAC);
        MeshLogger.debug(this.TAG, "Session key: " + MeshParserUtils.bytesToHex(bArrCalculateCMAC2, false));
        byte[] bArrGenerateSessionNonce = generateSessionNonce(sharedECDHSecret, bArrGenerateProvisioningSalt);
        MeshLogger.debug(this.TAG, "Session nonce: " + MeshParserUtils.bytesToHex(bArrGenerateSessionNonce, false));
        byte[] bArrCalculateCMAC3 = SecureUtils.calculateCMAC(SecureUtils.PRDK, bArrCalculateCMAC);
        MeshLogger.debug(this.TAG, "Device key: " + MeshParserUtils.bytesToHex(bArrCalculateCMAC3, false));
        this.mUnprovisionedMeshNode.setDeviceKey(bArrCalculateCMAC3);
        byte[] networkKey = this.mUnprovisionedMeshNode.getNetworkKey();
        MeshLogger.debug(this.TAG, "Network key: " + MeshParserUtils.bytesToHex(networkKey, false));
        byte[] bArrAddKeyIndexPadding = MeshParserUtils.addKeyIndexPadding(Integer.valueOf(this.mUnprovisionedMeshNode.getKeyIndex()));
        MeshLogger.debug(this.TAG, "Key index: " + MeshParserUtils.bytesToHex(bArrAddKeyIndexPadding, false));
        byte[] flags = this.mUnprovisionedMeshNode.getFlags();
        MeshLogger.debug(this.TAG, "Flags: " + MeshParserUtils.bytesToHex(flags, false));
        byte[] ivIndex = this.mUnprovisionedMeshNode.getIvIndex();
        MeshLogger.debug(this.TAG, "IV index: " + MeshParserUtils.bytesToHex(ivIndex, false));
        byte[] bArrAddressIntToBytes = MeshAddress.addressIntToBytes(this.mUnprovisionedMeshNode.getUnicastAddress());
        MeshLogger.debug(this.TAG, "Unicast address: " + MeshParserUtils.bytesToHex(bArrAddressIntToBytes, false));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(networkKey.length + bArrAddKeyIndexPadding.length + flags.length + ivIndex.length + bArrAddressIntToBytes.length);
        byteBufferAllocate.put(networkKey);
        byteBufferAllocate.put(bArrAddKeyIndexPadding);
        byteBufferAllocate.put(flags);
        byteBufferAllocate.put(ivIndex);
        byteBufferAllocate.put(bArrAddressIntToBytes);
        byte[] bArrArray = byteBufferAllocate.array();
        MeshLogger.debug(this.TAG, "Provisioning data: " + MeshParserUtils.bytesToHex(bArrArray, false));
        byte[] bArrEncryptCCM = SecureUtils.encryptCCM(bArrArray, bArrCalculateCMAC2, bArrGenerateSessionNonce, 8);
        if (bArrEncryptCCM == null) {
            throw new IllegalArgumentException("Failed to encrypt provisioning data!");
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArrEncryptCCM.length + 2);
        MeshLogger.debug(this.TAG, "Encrypted provisioning data: " + MeshParserUtils.bytesToHex(bArrEncryptCCM, false));
        byteBufferAllocate2.put((byte) 3);
        byteBufferAllocate2.put((byte) 7);
        byteBufferAllocate2.put(bArrEncryptCCM);
        byte[] bArrArray2 = byteBufferAllocate2.array();
        MeshLogger.debug(this.TAG, "Prov Data: " + MeshParserUtils.bytesToHex(bArrArray2, false));
        return bArrArray2;
    }

    public final byte[] generateProvisioningSalt() {
        byte[] bArrCalculateSalt = SecureUtils.calculateSalt(this.provisioningCallbacks.generateConfirmationInputs(this.mUnprovisionedMeshNode.getProvisionerPublicKeyXY(), this.mUnprovisionedMeshNode.getProvisioneePublicKeyXY()));
        byte[] provisionerRandom = this.mUnprovisionedMeshNode.getProvisionerRandom();
        byte[] provisioneeRandom = this.mUnprovisionedMeshNode.getProvisioneeRandom();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrCalculateSalt.length + provisionerRandom.length + provisioneeRandom.length);
        byteBufferAllocate.put(bArrCalculateSalt);
        byteBufferAllocate.put(provisionerRandom);
        byteBufferAllocate.put(provisioneeRandom);
        return SecureUtils.calculateSalt(byteBufferAllocate.array());
    }

    public final byte[] generateSessionNonce(byte[] bArr, byte[] bArr2) {
        byte[] bArrCalculateK1 = SecureUtils.calculateK1(bArr, bArr2, SecureUtils.PRSN);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrCalculateK1.length - 3);
        byteBufferAllocate.put(bArrCalculateK1, 3, byteBufferAllocate.limit());
        return byteBufferAllocate.array();
    }
}
