package com.mxchip.sdk.nordicmesh.provisionerstates;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState;

/* JADX INFO: loaded from: classes6.dex */
public class ProvisioningFailedState extends ProvisioningState {
    public int error;

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public void executeSend() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ProvisioningFailedState() {
    }

    @Override // com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState
    public ProvisioningState.State getState() {
        return ProvisioningState.State.PROVISIONING_FAILED;
    }

    public boolean parseData(@NonNull byte[] bArr) {
        this.error = bArr[2];
        return true;
    }

    public enum ProvisioningFailureCode {
        PROHIBITED(0),
        INVALID_PDU(1),
        INVALID_FORMAT(2),
        UNEXPECTED_PDU(3),
        CONFIRMATION_FAILED(4),
        OUT_OF_RESOURCES(5),
        DECRYPTION_FAILED(6),
        UNEXPECTED_ERROR(7),
        CANNOT_ASSIGN_ADDRESSES(8),
        UNKNOWN_ERROR_CODE(9);

        private final int errorCode;

        ProvisioningFailureCode(int i) {
            this.errorCode = i;
        }

        public static ProvisioningFailureCode fromErrorCode(int i) {
            for (ProvisioningFailureCode provisioningFailureCode : values()) {
                if (provisioningFailureCode.errorCode == i) {
                    return provisioningFailureCode;
                }
            }
            return UNKNOWN_ERROR_CODE;
        }
    }
}
