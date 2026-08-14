package com.mxchip.sdk.nordicmesh.provisionerstates;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mxchip.sdk.nordicmesh.InternalProvisioningCallbacks;
import com.mxchip.sdk.nordicmesh.InternalTransportCallbacks;
import com.mxchip.sdk.nordicmesh.MeshProvisioningStatusCallbacks;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState;
import com.mxchip.sdk.nordicmesh.utils.AuthenticationOOBMethods;
import com.mxchip.sdk.nordicmesh.utils.InputOOBAction;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.mxchip.sdk.nordicmesh.utils.OutputOOBAction;
import com.mxchip.sdk.nordicmesh.utils.SecureUtils;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class ProvisioningConfirmationState extends ProvisioningState {
    public static final byte[] NO_OOB_AUTH = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    public final String TAG = ProvisioningConfirmationState.class.getSimpleName();
    public String authentication;
    public final InternalTransportCallbacks mInternalTransportCallbacks;
    public final UnprovisionedMeshNode mNode;
    public final MeshProvisioningStatusCallbacks mStatusCallbacks;
    public String provisionerRandomConfirmationValue;
    public final InternalProvisioningCallbacks provisioningCallbacks;
    public String provisioningConfirmationValue;

    public ProvisioningConfirmationState(@NonNull UnprovisionedMeshNode unprovisionedMeshNode, @NonNull InternalProvisioningCallbacks internalProvisioningCallbacks, @NonNull InternalTransportCallbacks internalTransportCallbacks, @NonNull MeshProvisioningStatusCallbacks meshProvisioningStatusCallbacks) {
        this.provisioningCallbacks = internalProvisioningCallbacks;
        this.mNode = unprovisionedMeshNode;
        this.mInternalTransportCallbacks = internalTransportCallbacks;
        this.mStatusCallbacks = meshProvisioningStatusCallbacks;
    }

    public void setProvisioningAuthentication(@Nullable String str) {
        this.authentication = str;
    }

    public String getProvisioningConfirmationValue() {
        return this.provisioningConfirmationValue;
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public ProvisioningState.State getState() {
        return ProvisioningState.State.PROVISIONING_CONFIRMATION;
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public void executeSend() {
        byte[] bArrCreateProvisioningConfirmation = createProvisioningConfirmation();
        this.mStatusCallbacks.onProvisioningStateChanged(this.mNode, ProvisioningState.States.PROVISIONING_CONFIRMATION_SENT, bArrCreateProvisioningConfirmation);
        this.mInternalTransportCallbacks.sendProvisioningPdu(this.mNode, bArrCreateProvisioningConfirmation);
    }

    public boolean parseData(@NonNull byte[] bArr) {
        UnprovisionedMeshNode unprovisionedMeshNode = this.mNode;
        if (unprovisionedMeshNode.authMethodUsed != AuthenticationOOBMethods.NO_OOB_AUTHENTICATION) {
            this.mStatusCallbacks.onProvisioningStateChanged(unprovisionedMeshNode, ProvisioningState.States.PROVISIONING_CONFIRMATION_RECEIVED, bArr);
        }
        parseProvisioneeConfirmation(bArr);
        return true;
    }

    public byte[] generateConfirmationKey() {
        byte[] bArrGenerateConfirmationInputs = this.provisioningCallbacks.generateConfirmationInputs(this.mNode.getProvisionerPublicKeyXY(), this.mNode.getProvisioneePublicKeyXY());
        MeshLogger.debug(this.TAG, "Confirmation inputs: " + MeshParserUtils.bytesToHex(bArrGenerateConfirmationInputs, false));
        byte[] bArrCalculateSalt = SecureUtils.calculateSalt(bArrGenerateConfirmationInputs);
        MeshLogger.debug(this.TAG, "Confirmation salt: " + MeshParserUtils.bytesToHex(bArrCalculateSalt, false));
        byte[] bArrCalculateK1 = SecureUtils.calculateK1(this.mNode.getSharedECDHSecret(), bArrCalculateSalt, SecureUtils.PRCK);
        MeshLogger.debug(this.TAG, "Confirmation key: " + MeshParserUtils.bytesToHex(bArrCalculateK1, false));
        return bArrCalculateK1;
    }

    public final byte[] createProvisioningConfirmation() {
        byte[] bArrGenerateRandomNumber;
        byte[] byteArray;
        if (this.mNode.getAuthMethodUsed() == AuthenticationOOBMethods.STATIC_OOB_AUTHENTICATION) {
            String str = this.provisionerRandomConfirmationValue;
            if (str == null || TextUtils.isEmpty(str)) {
                MeshLogger.error(this.TAG, "Provisioner random value is null,execute generateRandomNumber()");
                bArrGenerateRandomNumber = SecureUtils.generateRandomNumber();
            } else {
                bArrGenerateRandomNumber = MeshParserUtils.toByteArray(this.provisionerRandomConfirmationValue);
            }
        } else {
            bArrGenerateRandomNumber = SecureUtils.generateRandomNumber();
        }
        this.mNode.setProvisionerRandom(bArrGenerateRandomNumber);
        MeshLogger.debug(this.TAG, "Provisioner random: " + MeshParserUtils.bytesToHex(bArrGenerateRandomNumber, false));
        if (TextUtils.isEmpty(this.provisioningConfirmationValue)) {
            byte[] bArrGenerateConfirmationKey = generateConfirmationKey();
            byte[] bArrGenerateAuthenticationValue = generateAuthenticationValue();
            this.mNode.setAuthenticationValue(bArrGenerateAuthenticationValue);
            MeshLogger.debug(this.TAG, "Authentication value: " + MeshParserUtils.bytesToHex(bArrGenerateAuthenticationValue, false));
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrGenerateRandomNumber.length + 16);
            byteBufferAllocate.put(bArrGenerateRandomNumber);
            byteBufferAllocate.put(bArrGenerateAuthenticationValue);
            byteArray = SecureUtils.calculateCMAC(byteBufferAllocate.array(), bArrGenerateConfirmationKey);
        } else {
            byteArray = MeshParserUtils.toByteArray(this.provisioningConfirmationValue);
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(byteArray.length + 2);
        byteBufferAllocate2.put(new byte[]{3, 5});
        byteBufferAllocate2.put(byteArray);
        return byteBufferAllocate2.array();
    }

    /* JADX INFO: renamed from: com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningConfirmationState$1 */
    public static /* synthetic */ class C169821 {

        /* JADX INFO: renamed from: $SwitchMap$com$mxchip$sdk$nordicmesh$utils$AuthenticationOOBMethods */
        public static final /* synthetic */ int[] f62201x4ffc8f51;

        static {
            int[] iArr = new int[AuthenticationOOBMethods.values().length];
            f62201x4ffc8f51 = iArr;
            try {
                iArr[AuthenticationOOBMethods.NO_OOB_AUTHENTICATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62201x4ffc8f51[AuthenticationOOBMethods.STATIC_OOB_AUTHENTICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62201x4ffc8f51[AuthenticationOOBMethods.OUTPUT_OOB_AUTHENTICATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62201x4ffc8f51[AuthenticationOOBMethods.INPUT_OOB_AUTHENTICATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public final byte[] generateAuthenticationValue() {
        int i = C169821.f62201x4ffc8f51[this.mNode.authMethodUsed.ordinal()];
        if (i == 1) {
            return NO_OOB_AUTH;
        }
        if (i == 2) {
            return MeshParserUtils.toByteArray(this.authentication);
        }
        if (i == 3) {
            return OutputOOBAction.generateOutputOOBAuthenticationValue(OutputOOBAction.fromValue(this.mNode.getAuthActionUsed()), this.authentication);
        }
        if (i != 4) {
            return null;
        }
        return InputOOBAction.generateInputOOBAuthenticationValue(InputOOBAction.fromValue(this.mNode.getAuthActionUsed()), this.mNode.getInputAuthentication());
    }

    public final void parseProvisioneeConfirmation(byte[] bArr) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length - 2);
        byteBufferAllocate.put(bArr, 2, byteBufferAllocate.limit());
        this.mNode.setProvisioneeConfirmation(byteBufferAllocate.array());
    }
}
