package com.mxchip.sdk.nordicmesh.provisionerstates;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.mxchip.sdk.nordicmesh.InternalProvisioningCallbacks;
import com.mxchip.sdk.nordicmesh.InternalTransportCallbacks;
import com.mxchip.sdk.nordicmesh.MeshProvisioningStatusCallbacks;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.mxchip.sdk.nordicmesh.utils.SecureUtils;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class ProvisioningRandomConfirmationState extends ProvisioningState {
    public final String TAG = ProvisioningRandomConfirmationState.class.getSimpleName();
    public final InternalTransportCallbacks mInternalTransportCallbacks;
    public final MeshProvisioningStatusCallbacks mStatusCallbacks;
    public final UnprovisionedMeshNode node;
    public String provisionerRandomConfirmationValue;
    public final InternalProvisioningCallbacks provisioningCallbacks;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ProvisioningRandomConfirmationState(@NonNull UnprovisionedMeshNode unprovisionedMeshNode, @NonNull InternalProvisioningCallbacks internalProvisioningCallbacks, @NonNull InternalTransportCallbacks internalTransportCallbacks, @NonNull MeshProvisioningStatusCallbacks meshProvisioningStatusCallbacks) {
        this.node = unprovisionedMeshNode;
        this.provisioningCallbacks = internalProvisioningCallbacks;
        this.mInternalTransportCallbacks = internalTransportCallbacks;
        this.mStatusCallbacks = meshProvisioningStatusCallbacks;
    }

    public void setProvisionerRandomConfirmationValue(String str) {
        this.provisionerRandomConfirmationValue = str;
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public ProvisioningState.State getState() {
        return ProvisioningState.State.PROVISIONING_RANDOM;
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public void executeSend() {
        byte[] bArrCreateProvisionerRandomPDU = createProvisionerRandomPDU();
        this.mStatusCallbacks.onProvisioningStateChanged(this.node, ProvisioningState.States.PROVISIONING_CONFIRMATION_SENT, bArrCreateProvisionerRandomPDU);
        this.mInternalTransportCallbacks.sendProvisioningPdu(this.node, bArrCreateProvisionerRandomPDU);
    }

    public boolean parseData(@NonNull byte[] bArr) {
        parseProvisioneeRandom(bArr);
        if (TextUtils.isEmpty(this.provisionerRandomConfirmationValue)) {
            return provisioneeMatches();
        }
        this.mStatusCallbacks.onProvisioningStateChanged(this.node, ProvisioningState.States.PROVISIONING_RANDOM_RECEIVED, bArr);
        return false;
    }

    public final byte[] createProvisionerRandomPDU() {
        byte[] provisionerRandom = this.node.getProvisionerRandom();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(provisionerRandom.length + 2);
        byteBufferAllocate.put(new byte[]{3, 6});
        byteBufferAllocate.put(provisionerRandom);
        byte[] bArrArray = byteBufferAllocate.array();
        MeshLogger.debug(this.TAG, "Provisioner random PDU: " + MeshParserUtils.bytesToHex(bArrArray, false));
        return bArrArray;
    }

    public final boolean provisioneeMatches() {
        byte[] provisioneeRandom = this.node.getProvisioneeRandom();
        byte[] bArrGenerateConfirmationInputs = this.provisioningCallbacks.generateConfirmationInputs(this.node.getProvisionerPublicKeyXY(), this.node.getProvisioneePublicKeyXY());
        MeshLogger.debug(this.TAG, "Confirmation inputs: " + MeshParserUtils.bytesToHex(bArrGenerateConfirmationInputs, false));
        byte[] bArrCalculateSalt = SecureUtils.calculateSalt(bArrGenerateConfirmationInputs);
        MeshLogger.debug(this.TAG, "Confirmation salt: " + MeshParserUtils.bytesToHex(bArrCalculateSalt, false));
        byte[] bArrCalculateK1 = SecureUtils.calculateK1(this.node.getSharedECDHSecret(), bArrCalculateSalt, SecureUtils.PRCK);
        MeshLogger.debug(this.TAG, "Confirmation key: " + MeshParserUtils.bytesToHex(bArrCalculateK1, false));
        byte[] authenticationValue = this.node.getAuthenticationValue();
        MeshLogger.debug(this.TAG, "Authentication value: " + MeshParserUtils.bytesToHex(authenticationValue, false));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(provisioneeRandom.length + authenticationValue.length);
        byteBufferAllocate.put(provisioneeRandom);
        byteBufferAllocate.put(authenticationValue);
        return Arrays.equals(SecureUtils.calculateCMAC(byteBufferAllocate.array(), bArrCalculateK1), this.node.getProvisioneeConfirmation());
    }

    public final void parseProvisioneeRandom(byte[] bArr) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length - 2);
        byteBufferAllocate.put(bArr, 2, byteBufferAllocate.limit());
        this.node.setProvisioneeRandom(byteBufferAllocate.array());
    }
}
