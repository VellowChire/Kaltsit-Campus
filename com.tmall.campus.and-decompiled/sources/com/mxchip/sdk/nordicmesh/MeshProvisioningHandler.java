package com.mxchip.sdk.nordicmesh;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningCapabilitiesState;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningCompleteState;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningConfirmationState;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningDataState;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningFailedState;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningInputCompleteState;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningInviteState;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningPublicKeyState;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningRandomConfirmationState;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningStartState;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState;
import com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedMeshNode;
import com.mxchip.sdk.nordicmesh.transport.ProvisionedMeshNode;
import com.mxchip.sdk.nordicmesh.utils.AuthenticationOOBMethods;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.mxchip.sdk.nordicmesh.utils.StaticOOBType;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class MeshProvisioningHandler implements InternalProvisioningCallbacks {
    public byte attentionTimer = 5;
    public byte[] confirmationInputs;
    public boolean isProvisioneePublicKeyReceived;
    public boolean isProvisioningPublicKeySent;
    public final InternalTransportCallbacks mInternalTransportCallbacks;
    public MeshProvisioningStatusCallbacks mStatusCallbacks;
    public UnprovisionedMeshNode mUnprovisionedMeshNode;
    public String provisioningRandomConfirmationValue;
    public ProvisioningState provisioningState;

    public MeshProvisioningHandler(InternalTransportCallbacks internalTransportCallbacks) {
        this.mInternalTransportCallbacks = internalTransportCallbacks;
    }

    public void setProvisioningCallbacks(MeshProvisioningStatusCallbacks meshProvisioningStatusCallbacks) {
        this.mStatusCallbacks = meshProvisioningStatusCallbacks;
    }

    public void parseProvisioningNotifications(byte[] bArr) {
        MeshLogger.info("MeshProvisioningHandler", "parseProvisioning " + this.provisioningState.getState().name());
        UnprovisionedMeshNode unprovisionedMeshNode = this.mUnprovisionedMeshNode;
        try {
            switch (C169691.f62199x74b7a87b[this.provisioningState.getState().ordinal()]) {
                case 2:
                    if (!validateMessage(bArr) || !parseProvisioningCapabilitiesMessage(unprovisionedMeshNode, bArr)) {
                        parseProvisioningState(unprovisionedMeshNode, bArr);
                    }
                    break;
                case 4:
                    if (validateMessage(bArr)) {
                        parseProvisioneePublicKeyXY(unprovisionedMeshNode, bArr);
                    } else {
                        parseProvisioningState(unprovisionedMeshNode, bArr);
                    }
                    break;
                case 5:
                    if (validateMessage(bArr)) {
                        if (parseProvisioningInputCompleteState(bArr)) {
                            sendProvisioningConfirmation(null);
                        }
                    } else {
                        parseProvisioningState(unprovisionedMeshNode, bArr);
                    }
                    break;
                case 6:
                    if (validateMessage(bArr)) {
                        if (parseProvisioneeConfirmation(bArr)) {
                            sendRandomConfirmationPDU(unprovisionedMeshNode);
                        }
                    } else {
                        parseProvisioningState(unprovisionedMeshNode, bArr);
                    }
                    break;
                case 7:
                    if (validateMessage(bArr)) {
                        if (parseProvisioneeRandom(bArr)) {
                            sendProvisioningData();
                        }
                    } else {
                        parseProvisioningState(unprovisionedMeshNode, bArr);
                    }
                    break;
                case 8:
                case 9:
                case 10:
                    parseProvisioningState(unprovisionedMeshNode, bArr);
                    break;
            }
        } catch (Exception e) {
            MeshLogger.error("MeshProvisioningHandler", "Exception in " + this.provisioningState.getState().name() + " : " + e.getMessage());
            parseProvisioningState(unprovisionedMeshNode, bArr);
        }
    }

    public void handleProvisioningWriteCallbacks() {
        UnprovisionedMeshNode unprovisionedMeshNode = this.mUnprovisionedMeshNode;
        int i = C169691.f62199x74b7a87b[this.provisioningState.getState().ordinal()];
        if (i == 1) {
            this.provisioningState = new ProvisioningCapabilitiesState(unprovisionedMeshNode, this.mStatusCallbacks);
        } else if (i == 3 || i == 4) {
            sendProvisionerPublicKey(unprovisionedMeshNode);
        }
    }

    public final void parseProvisioningState(UnprovisionedMeshNode unprovisionedMeshNode, byte[] bArr) {
        this.isProvisioningPublicKeySent = false;
        this.isProvisioneePublicKeyReceived = false;
        if (bArr[1] == ProvisioningState.State.PROVISIONING_COMPLETE.getState()) {
            this.provisioningState = new ProvisioningCompleteState(unprovisionedMeshNode);
            this.mStatusCallbacks.onProvisioningCompleted(new ProvisionedMeshNode(unprovisionedMeshNode), ProvisioningState.States.PROVISIONING_COMPLETE, bArr);
        } else {
            ProvisioningFailedState provisioningFailedState = new ProvisioningFailedState();
            this.provisioningState = provisioningFailedState;
            if (provisioningFailedState.parseData(bArr)) {
                this.mStatusCallbacks.onProvisioningFailed(unprovisionedMeshNode.getDeviceUuid().toString(), ProvisioningState.States.PROVISIONING_FAILED, bArr);
            }
        }
    }

    public final boolean validateProvisioningDataInput(NetworkKey networkKey, Integer num, Integer num2) {
        if (networkKey == null) {
            throw new IllegalArgumentException("Network key cannot be null or empty!");
        }
        if (networkKey.getKey() == null || networkKey.getKey().length != 16) {
            throw new IllegalArgumentException("Network key length must be 16 octets!");
        }
        if (num == null) {
            throw new IllegalArgumentException("Flags cannot be null!");
        }
        if (num2 != null) {
            return true;
        }
        throw new IllegalArgumentException("IV Index cannot be null!");
    }

    public void identify(@NonNull UUID uuid, @NonNull NetworkKey networkKey, int i, int i2, int i3, int i4) {
        this.confirmationInputs = null;
        this.attentionTimer = (byte) i4;
        if (validateProvisioningDataInput(networkKey, Integer.valueOf(i), Integer.valueOf(i2))) {
            byte[] bArrArray = ByteBuffer.allocate(1).put((byte) i).array();
            byte[] bArrArray2 = MeshParserUtils.validateIvIndexInput(Integer.valueOf(i2)) ? ByteBuffer.allocate(4).putInt(i2).array() : null;
            UnprovisionedMeshNode unprovisionedMeshNode = new UnprovisionedMeshNode(uuid);
            unprovisionedMeshNode.setNetworkKey(networkKey.getTxNetworkKey());
            unprovisionedMeshNode.setKeyIndex(networkKey.getKeyIndex());
            unprovisionedMeshNode.setFlags(bArrArray);
            unprovisionedMeshNode.setIvIndex(bArrArray2);
            unprovisionedMeshNode.setTtl(i3);
            this.mUnprovisionedMeshNode = unprovisionedMeshNode;
        }
        sendProvisioningInvite();
    }

    public void startProvisioning(int i, @NonNull AuthenticationOOBMethods authenticationOOBMethods) {
        this.mUnprovisionedMeshNode.setUnicastAddress(i);
        sendProvisioningStart(authenticationOOBMethods);
    }

    public final void sendProvisioningInvite() {
        this.isProvisioningPublicKeySent = false;
        this.isProvisioneePublicKeyReceived = false;
        ProvisioningInviteState provisioningInviteState = new ProvisioningInviteState(this.mUnprovisionedMeshNode, this.attentionTimer, this.mInternalTransportCallbacks, this.mStatusCallbacks);
        this.provisioningState = provisioningInviteState;
        provisioningInviteState.executeSend();
    }

    public final boolean parseProvisioningCapabilitiesMessage(UnprovisionedMeshNode unprovisionedMeshNode, byte[] bArr) {
        ProvisioningCapabilitiesState provisioningCapabilitiesState = new ProvisioningCapabilitiesState(unprovisionedMeshNode, this.mStatusCallbacks);
        this.provisioningState = provisioningCapabilitiesState;
        return provisioningCapabilitiesState.parseData(bArr);
    }

    public final void sendProvisioningStart(@NonNull AuthenticationOOBMethods authenticationOOBMethods) {
        ProvisioningState provisioningState = this.provisioningState;
        if (provisioningState instanceof ProvisioningCapabilitiesState) {
            ProvisioningStartState provisioningStartState = new ProvisioningStartState(this.mUnprovisionedMeshNode, ((ProvisioningCapabilitiesState) provisioningState).getCapabilities(), this.mInternalTransportCallbacks, this.mStatusCallbacks);
            if (authenticationOOBMethods == AuthenticationOOBMethods.STATIC_OOB_AUTHENTICATION) {
                provisioningStartState.setUseStaticOOB(StaticOOBType.STATIC_OOB_AVAILABLE);
            }
            this.provisioningState = provisioningStartState;
            provisioningStartState.executeSend();
        }
    }

    public final void sendProvisionerPublicKey(UnprovisionedMeshNode unprovisionedMeshNode) {
        if (this.isProvisioningPublicKeySent) {
            return;
        }
        ProvisioningState provisioningState = this.provisioningState;
        if (provisioningState instanceof ProvisioningPublicKeyState) {
            this.isProvisioningPublicKeySent = true;
            provisioningState.executeSend();
            return;
        }
        ProvisioningPublicKeyState provisioningPublicKeyState = new ProvisioningPublicKeyState(unprovisionedMeshNode, this.mInternalTransportCallbacks, this.mStatusCallbacks);
        this.provisioningState = provisioningPublicKeyState;
        this.isProvisioningPublicKeySent = true;
        provisioningPublicKeyState.executeSend();
        if (!unprovisionedMeshNode.getProvisioningCapabilities().isPublicKeyOobSupported() || unprovisionedMeshNode.getProvisioneePublicKeyXY() == null) {
            return;
        }
        boolean data = provisioningPublicKeyState.parseData(unprovisionedMeshNode.getProvisioneePublicKeyXY());
        this.isProvisioneePublicKeyReceived = data;
        if (this.isProvisioningPublicKeySent && data) {
            handleConfirmationState(unprovisionedMeshNode, null);
        }
    }

    public final void parseProvisioneePublicKeyXY(UnprovisionedMeshNode unprovisionedMeshNode, byte[] bArr) {
        ProvisioningState provisioningState = this.provisioningState;
        if (provisioningState instanceof ProvisioningPublicKeyState) {
            ProvisioningPublicKeyState provisioningPublicKeyState = (ProvisioningPublicKeyState) provisioningState;
            if (bArr.length != 66) {
                throw new IllegalArgumentException("Invalid Provisionee Public Key PDU, length of the Provisionee public key must be 66 bytes, but was " + bArr.length);
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length - 2);
            byteBufferAllocate.put(bArr, 2, byteBufferAllocate.limit());
            boolean data = provisioningPublicKeyState.parseData(byteBufferAllocate.array());
            this.isProvisioneePublicKeyReceived = data;
            if (this.isProvisioningPublicKeySent && data) {
                handleConfirmationState(unprovisionedMeshNode, bArr);
            }
        }
    }

    /* JADX INFO: renamed from: com.mxchip.sdk.nordicmesh.MeshProvisioningHandler$1 */
    public static /* synthetic */ class C169691 {

        /* JADX INFO: renamed from: $SwitchMap$com$mxchip$sdk$nordicmesh$provisionerstates$ProvisioningState$State */
        public static final /* synthetic */ int[] f62199x74b7a87b;

        /* JADX INFO: renamed from: $SwitchMap$com$mxchip$sdk$nordicmesh$utils$AuthenticationOOBMethods */
        public static final /* synthetic */ int[] f62200x4ffc8f51;

        static {
            int[] iArr = new int[AuthenticationOOBMethods.values().length];
            f62200x4ffc8f51 = iArr;
            try {
                iArr[AuthenticationOOBMethods.STATIC_OOB_AUTHENTICATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62200x4ffc8f51[AuthenticationOOBMethods.OUTPUT_OOB_AUTHENTICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62200x4ffc8f51[AuthenticationOOBMethods.INPUT_OOB_AUTHENTICATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[ProvisioningState.State.values().length];
            f62199x74b7a87b = iArr2;
            try {
                iArr2[ProvisioningState.State.PROVISIONING_INVITE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f62199x74b7a87b[ProvisioningState.State.PROVISIONING_CAPABILITIES.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f62199x74b7a87b[ProvisioningState.State.PROVISIONING_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f62199x74b7a87b[ProvisioningState.State.PROVISIONING_PUBLIC_KEY.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f62199x74b7a87b[ProvisioningState.State.PROVISIONING_INPUT_COMPLETE.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f62199x74b7a87b[ProvisioningState.State.PROVISIONING_CONFIRMATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f62199x74b7a87b[ProvisioningState.State.PROVISIONING_RANDOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f62199x74b7a87b[ProvisioningState.State.PROVISIONING_DATA.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f62199x74b7a87b[ProvisioningState.State.PROVISIONING_COMPLETE.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f62199x74b7a87b[ProvisioningState.State.PROVISIONING_FAILED.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public final void handleConfirmationState(UnprovisionedMeshNode unprovisionedMeshNode, byte[] bArr) {
        int i = C169691.f62200x4ffc8f51[unprovisionedMeshNode.getAuthMethodUsed().ordinal()];
        if (i == 1) {
            MeshLogger.info("MeshProvisioningHandler", "authMethod: STATIC_OOB");
            this.provisioningState = new ProvisioningConfirmationState(unprovisionedMeshNode, this, this.mInternalTransportCallbacks, this.mStatusCallbacks);
            this.mStatusCallbacks.onProvisioningStateChanged(this.mUnprovisionedMeshNode, ProvisioningState.States.PROVISIONING_AUTHENTICATION_STATIC_OOB_WAITING, bArr);
        } else if (i == 2) {
            this.provisioningState = new ProvisioningConfirmationState(unprovisionedMeshNode, this, this.mInternalTransportCallbacks, this.mStatusCallbacks);
            this.mStatusCallbacks.onProvisioningStateChanged(this.mUnprovisionedMeshNode, ProvisioningState.States.PROVISIONING_AUTHENTICATION_OUTPUT_OOB_WAITING, bArr);
        } else if (i == 3) {
            this.provisioningState = new ProvisioningInputCompleteState(unprovisionedMeshNode, this.mInternalTransportCallbacks, this.mStatusCallbacks);
            this.mStatusCallbacks.onProvisioningStateChanged(this.mUnprovisionedMeshNode, ProvisioningState.States.PROVISIONING_AUTHENTICATION_INPUT_OOB_WAITING, bArr);
        } else {
            MeshLogger.info("MeshProvisioningHandler", "authMethod: NO_OOB");
            this.provisioningState = new ProvisioningConfirmationState(unprovisionedMeshNode, this, this.mInternalTransportCallbacks, this.mStatusCallbacks);
            sendProvisioningConfirmation("");
        }
    }

    public void sendProvisioningConfirmation(@Nullable String str) {
        ProvisioningState provisioningState = this.provisioningState;
        if (provisioningState instanceof ProvisioningInputCompleteState) {
            ProvisioningConfirmationState provisioningConfirmationState = new ProvisioningConfirmationState(this.mUnprovisionedMeshNode, this, this.mInternalTransportCallbacks, this.mStatusCallbacks);
            this.provisioningState = provisioningConfirmationState;
            provisioningConfirmationState.executeSend();
        } else if (provisioningState instanceof ProvisioningConfirmationState) {
            ProvisioningConfirmationState provisioningConfirmationState2 = (ProvisioningConfirmationState) provisioningState;
            provisioningConfirmationState2.setProvisioningAuthentication(str);
            provisioningConfirmationState2.executeSend();
        }
    }

    public String generateConfirmationKey() {
        ProvisioningState provisioningState = this.provisioningState;
        if (provisioningState instanceof ProvisioningConfirmationState) {
            return MeshParserUtils.bytesToHex(((ProvisioningConfirmationState) provisioningState).generateConfirmationKey(), false);
        }
        MeshLogger.error("MeshProvisioningHandler", "generateConfirmationKey, provisioningState cannot be cast to ProvisioningConfirmationState");
        return "";
    }

    public final boolean parseProvisioningInputCompleteState(@NonNull byte[] bArr) {
        ProvisioningState provisioningState = this.provisioningState;
        if (provisioningState instanceof ProvisioningInputCompleteState) {
            return ((ProvisioningInputCompleteState) provisioningState).parseData(bArr);
        }
        return false;
    }

    public final boolean parseProvisioneeConfirmation(byte[] bArr) {
        ProvisioningState provisioningState = this.provisioningState;
        if (provisioningState instanceof ProvisioningConfirmationState) {
            return ((ProvisioningConfirmationState) provisioningState).parseData(bArr);
        }
        return false;
    }

    public final void sendRandomConfirmationPDU(UnprovisionedMeshNode unprovisionedMeshNode) {
        ProvisioningRandomConfirmationState provisioningRandomConfirmationState = new ProvisioningRandomConfirmationState(unprovisionedMeshNode, this, this.mInternalTransportCallbacks, this.mStatusCallbacks);
        ProvisioningState provisioningState = this.provisioningState;
        if ((provisioningState instanceof ProvisioningConfirmationState) && !TextUtils.isEmpty(((ProvisioningConfirmationState) provisioningState).getProvisioningConfirmationValue()) && !TextUtils.isEmpty(this.provisioningRandomConfirmationValue)) {
            provisioningRandomConfirmationState.setProvisionerRandomConfirmationValue(this.provisioningRandomConfirmationValue);
        }
        this.provisioningState = provisioningRandomConfirmationState;
        provisioningRandomConfirmationState.executeSend();
    }

    public final boolean parseProvisioneeRandom(byte[] bArr) {
        ProvisioningState provisioningState = this.provisioningState;
        if (provisioningState instanceof ProvisioningRandomConfirmationState) {
            return ((ProvisioningRandomConfirmationState) provisioningState).parseData(bArr);
        }
        return false;
    }

    public void sendProvisioningData() {
        ProvisioningDataState provisioningDataState = new ProvisioningDataState(this.mUnprovisionedMeshNode, this, this.mInternalTransportCallbacks, this.mStatusCallbacks);
        this.provisioningState = provisioningDataState;
        provisioningDataState.executeSend();
    }

    public final boolean validateMessage(byte[] bArr) {
        boolean z = bArr[1] == this.provisioningState.getState().ordinal();
        MeshLogger.info("MeshProvisioningHandler", "validateMessage " + z);
        return z;
    }

    @Override // com.mxchip.sdk.nordicmesh.InternalProvisioningCallbacks
    public final byte[] generateConfirmationInputs(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = this.confirmationInputs;
        if (bArr3 != null) {
            return bArr3;
        }
        int length = this.mUnprovisionedMeshNode.getProvisioningInvitePdu().length - 2;
        byte[] bArrArray = ByteBuffer.allocate(length).put(this.mUnprovisionedMeshNode.getProvisioningInvitePdu(), 2, length).array();
        int length2 = this.mUnprovisionedMeshNode.getProvisioningCapabilitiesPdu().length - 2;
        byte[] bArrArray2 = ByteBuffer.allocate(length2).put(this.mUnprovisionedMeshNode.getProvisioningCapabilitiesPdu(), 2, length2).array();
        int length3 = this.mUnprovisionedMeshNode.getProvisioningStartPdu().length - 2;
        byte[] bArrArray3 = ByteBuffer.allocate(length3).put(this.mUnprovisionedMeshNode.getProvisioningStartPdu(), 2, length3).array();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrArray.length + bArrArray2.length + bArrArray3.length + bArr.length + bArr2.length);
        byteBufferAllocate.put(bArrArray);
        byteBufferAllocate.put(bArrArray2);
        byteBufferAllocate.put(bArrArray3);
        byteBufferAllocate.put(bArr);
        byteBufferAllocate.put(bArr2);
        byte[] bArrArray4 = byteBufferAllocate.array();
        this.confirmationInputs = bArrArray4;
        return bArrArray4;
    }
}
