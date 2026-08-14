package com.mxchip.sdk.nordicmesh.provisionerstates;

import androidx.annotation.RestrictTo;
import com.mxchip.sdk.nordicmesh.InternalTransportCallbacks;
import com.mxchip.sdk.nordicmesh.MeshProvisioningStatusCallbacks;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState;
import com.mxchip.sdk.nordicmesh.utils.AlgorithmType;
import com.mxchip.sdk.nordicmesh.utils.AuthenticationOOBMethods;
import com.mxchip.sdk.nordicmesh.utils.InputOOBAction;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.mxchip.sdk.nordicmesh.utils.OutputOOBAction;
import com.mxchip.sdk.nordicmesh.utils.StaticOOBType;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ProvisioningStartState extends ProvisioningState {
    public final String TAG = ProvisioningStartState.class.getSimpleName();
    public List<AlgorithmType> algorithmTypes;
    public short inputActionType;
    public int inputOOBSize;
    public final InternalTransportCallbacks mInternalTransportCallbacks;
    public final MeshProvisioningStatusCallbacks mMeshProvisioningStatusCallbacks;
    public final UnprovisionedMeshNode node;
    public short outputActionType;
    public int outputOOBSize;
    public int publicKeyType;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ProvisioningStartState(UnprovisionedMeshNode unprovisionedMeshNode, ProvisioningCapabilities provisioningCapabilities, InternalTransportCallbacks internalTransportCallbacks, MeshProvisioningStatusCallbacks meshProvisioningStatusCallbacks) {
        this.node = unprovisionedMeshNode;
        this.mInternalTransportCallbacks = internalTransportCallbacks;
        this.mMeshProvisioningStatusCallbacks = meshProvisioningStatusCallbacks;
        setProvisioningCapabilities(provisioningCapabilities);
    }

    public void setUseStaticOOB(StaticOOBType staticOOBType) {
        this.node.setAuthMethodUsed(AuthenticationOOBMethods.STATIC_OOB_AUTHENTICATION);
        this.node.setAuthActionUsed(staticOOBType.getStaticOobType());
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public ProvisioningState.State getState() {
        return ProvisioningState.State.PROVISIONING_START;
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public void executeSend() {
        byte[] bArrCreateProvisioningStartPDU = createProvisioningStartPDU();
        this.node.setProvisioningStartPdu(bArrCreateProvisioningStartPDU);
        this.mMeshProvisioningStatusCallbacks.onProvisioningStateChanged(this.node, ProvisioningState.States.PROVISIONING_START, bArrCreateProvisioningStartPDU);
        this.mInternalTransportCallbacks.sendProvisioningPdu(this.node, bArrCreateProvisioningStartPDU);
    }

    public final byte[] createProvisioningStartPDU() {
        byte[] bArr = new byte[7];
        bArr[0] = 3;
        bArr[1] = 2;
        bArr[2] = AlgorithmType.getSupportedAlgorithmValue(this.algorithmTypes);
        bArr[3] = (byte) (this.node.getProvisioneePublicKeyXY() == null ? 0 : this.publicKeyType);
        bArr[4] = (byte) this.node.getAuthMethodUsed().ordinal();
        int i = C169831.f62202x4ffc8f51[this.node.getAuthMethodUsed().ordinal()];
        if (i == 1 || i == 2) {
            bArr[5] = 0;
            bArr[6] = 0;
        } else if (i == 3) {
            bArr[5] = (byte) OutputOOBAction.getOutputOOBActionValue(this.outputActionType);
            bArr[6] = (byte) this.outputOOBSize;
        } else if (i == 4) {
            bArr[5] = (byte) InputOOBAction.getInputOOBActionValue(this.inputActionType);
            int i2 = this.inputOOBSize;
            bArr[6] = (byte) i2;
            this.node.setInputAuthentication(InputOOBAction.getInputOOOBAuthenticationValue(this.inputActionType, (byte) i2));
        }
        MeshLogger.debug(this.TAG, "Provisioning start PDU: " + MeshParserUtils.bytesToHex(bArr, true));
        return bArr;
    }

    /* JADX INFO: renamed from: com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningStartState$1 */
    public static /* synthetic */ class C169831 {

        /* JADX INFO: renamed from: $SwitchMap$com$mxchip$sdk$nordicmesh$utils$AuthenticationOOBMethods */
        public static final /* synthetic */ int[] f62202x4ffc8f51;

        static {
            int[] iArr = new int[AuthenticationOOBMethods.values().length];
            f62202x4ffc8f51 = iArr;
            try {
                iArr[AuthenticationOOBMethods.NO_OOB_AUTHENTICATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62202x4ffc8f51[AuthenticationOOBMethods.STATIC_OOB_AUTHENTICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62202x4ffc8f51[AuthenticationOOBMethods.OUTPUT_OOB_AUTHENTICATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62202x4ffc8f51[AuthenticationOOBMethods.INPUT_OOB_AUTHENTICATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public final void setProvisioningCapabilities(ProvisioningCapabilities provisioningCapabilities) {
        this.algorithmTypes = provisioningCapabilities.getSupportedAlgorithmTypes();
        this.outputOOBSize = provisioningCapabilities.getOutputOOBSize();
        this.inputOOBSize = provisioningCapabilities.getInputOOBSize();
        this.publicKeyType = provisioningCapabilities.getRawPublicKeyType();
    }
}
