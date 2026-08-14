package com.mxchip.sdk.nordicmesh.provisionerstates;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.utils.AlgorithmType;
import com.mxchip.sdk.nordicmesh.utils.AuthenticationOOBMethods;
import com.mxchip.sdk.nordicmesh.utils.InputOOBAction;
import com.mxchip.sdk.nordicmesh.utils.OutputOOBAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class ProvisioningCapabilities implements Parcelable {
    public static final Parcelable.Creator<ProvisioningCapabilities> CREATOR = new Parcelable.Creator<ProvisioningCapabilities>() { // from class: com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningCapabilities.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProvisioningCapabilities createFromParcel(Parcel parcel) {
            return new ProvisioningCapabilities(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProvisioningCapabilities[] newArray(int i) {
            return new ProvisioningCapabilities[i];
        }
    };
    private static final int PUBLIC_KEY_INFORMATION_AVAILABLE = 1;
    private static final int STATIC_OOB_INFO_AVAILABLE = 1;
    private static final String TAG = "ProvisioningCapabilities";
    private final List<AuthenticationOOBMethods> availableOOBTypes;
    private byte inputOOBSize;
    private byte numberOfElements;
    private byte outputOOBSize;
    private final boolean publicKeyInformationAvailable;
    private short rawAlgorithm;
    private short rawInputOOBAction;
    private short rawOutputOOBAction;
    private byte rawPublicKeyType;
    private byte rawStaticOOBType;
    private final boolean staticOOBInformationAvailable;
    private final List<AlgorithmType> supportedAlgorithmTypes;
    private final List<InputOOBAction> supportedInputOOBActions;
    private AuthenticationOOBMethods supportedOOBMethods;
    private final List<OutputOOBAction> supportedOutputOOBActions;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ProvisioningCapabilities(@NonNull byte[] bArr) {
        ArrayList<OutputOOBAction> outputActionsFromBitMask;
        ArrayList<InputOOBAction> inputActionsFromBitMask;
        this.availableOOBTypes = new ArrayList();
        byte b = bArr[2];
        if (b == 0) {
            throw new IllegalArgumentException("Number of elements cannot be zero");
        }
        this.numberOfElements = b;
        String str = TAG;
        MeshLogger.debug(str, "Number of elements: " + ((int) b));
        short s = (short) (((bArr[3] & 255) << 8) | (bArr[4] & 255));
        this.rawAlgorithm = s;
        this.supportedAlgorithmTypes = AlgorithmType.getAlgorithmTypeFromBitMask(s);
        byte b2 = bArr[5];
        this.rawPublicKeyType = b2;
        boolean z = b2 == 1;
        this.publicKeyInformationAvailable = z;
        MeshLogger.debug(str, "Public key information available: " + z);
        byte b3 = bArr[6];
        this.rawStaticOOBType = b3;
        boolean z2 = b3 == 1;
        this.staticOOBInformationAvailable = z2;
        MeshLogger.debug(str, "Static OOB information available: : " + z2);
        byte b4 = bArr[7];
        this.outputOOBSize = b4;
        MeshLogger.debug(str, "Output OOB size: " + ((int) b4));
        short s2 = (short) (((bArr[8] & 255) << 8) | (bArr[9] & 255));
        this.rawOutputOOBAction = s2;
        if (b4 == 0) {
            outputActionsFromBitMask = new ArrayList<>();
        } else {
            outputActionsFromBitMask = OutputOOBAction.parseOutputActionsFromBitMask(s2);
        }
        this.supportedOutputOOBActions = outputActionsFromBitMask;
        byte b5 = bArr[10];
        this.inputOOBSize = b5;
        MeshLogger.debug(str, "Input OOB size: " + ((int) b5));
        short s3 = (short) ((bArr[12] & 255) | ((bArr[11] & 255) << 8));
        this.rawInputOOBAction = s3;
        if (b5 == 0) {
            inputActionsFromBitMask = new ArrayList<>();
        } else {
            inputActionsFromBitMask = InputOOBAction.parseInputActionsFromBitMask(s3);
        }
        this.supportedInputOOBActions = inputActionsFromBitMask;
        generateAvailableOOBTypes();
    }

    private void generateAvailableOOBTypes() {
        this.availableOOBTypes.clear();
        this.availableOOBTypes.add(AuthenticationOOBMethods.NO_OOB_AUTHENTICATION);
        if (isStaticOOBInformationAvailable()) {
            this.availableOOBTypes.add(AuthenticationOOBMethods.STATIC_OOB_AUTHENTICATION);
        }
        if (!this.supportedOutputOOBActions.isEmpty()) {
            this.availableOOBTypes.add(AuthenticationOOBMethods.OUTPUT_OOB_AUTHENTICATION);
        }
        if (this.supportedInputOOBActions.isEmpty()) {
            return;
        }
        this.availableOOBTypes.add(AuthenticationOOBMethods.INPUT_OOB_AUTHENTICATION);
    }

    private ProvisioningCapabilities(Parcel parcel) {
        this.availableOOBTypes = new ArrayList();
        this.numberOfElements = parcel.readByte();
        short s = (short) parcel.readInt();
        this.rawAlgorithm = s;
        this.supportedAlgorithmTypes = AlgorithmType.getAlgorithmTypeFromBitMask(s);
        this.rawPublicKeyType = parcel.readByte();
        this.publicKeyInformationAvailable = parcel.readByte() != 0;
        this.rawStaticOOBType = parcel.readByte();
        this.staticOOBInformationAvailable = parcel.readByte() != 0;
        this.outputOOBSize = parcel.readByte();
        this.rawOutputOOBAction = (short) parcel.readInt();
        this.supportedOutputOOBActions = new ArrayList(OutputOOBAction.parseOutputActionsFromBitMask(this.rawOutputOOBAction));
        this.inputOOBSize = parcel.readByte();
        this.rawInputOOBAction = (short) parcel.readInt();
        this.supportedInputOOBActions = new ArrayList(InputOOBAction.parseInputActionsFromBitMask(this.rawInputOOBAction));
        generateAvailableOOBTypes();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.numberOfElements);
        parcel.writeInt(this.rawAlgorithm);
        parcel.writeByte(this.rawPublicKeyType);
        parcel.writeByte(this.publicKeyInformationAvailable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.rawStaticOOBType);
        parcel.writeByte(this.staticOOBInformationAvailable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.outputOOBSize);
        parcel.writeInt(this.rawOutputOOBAction);
        parcel.writeByte(this.inputOOBSize);
        parcel.writeInt(this.rawInputOOBAction);
    }

    public byte getNumberOfElements() {
        return this.numberOfElements;
    }

    public void setNumberOfElements(byte b) {
        this.numberOfElements = b;
    }

    public short getRawAlgorithm() {
        return this.rawAlgorithm;
    }

    public void setRawAlgorithm(short s) {
        this.rawAlgorithm = s;
    }

    public List<AlgorithmType> getSupportedAlgorithmTypes() {
        return Collections.unmodifiableList(this.supportedAlgorithmTypes);
    }

    public boolean isPublicKeyOobSupported() {
        return this.rawPublicKeyType == 1;
    }

    public byte getRawPublicKeyType() {
        return this.rawPublicKeyType;
    }

    public void setRawPublicKeyType(byte b) {
        this.rawPublicKeyType = b;
    }

    public boolean isPublicKeyInformationAvailable() {
        return this.publicKeyInformationAvailable;
    }

    public byte getRawStaticOOBType() {
        return this.rawStaticOOBType;
    }

    public void setRawStaticOOBType(byte b) {
        this.rawStaticOOBType = b;
    }

    public boolean isStaticOOBInformationAvailable() {
        return this.staticOOBInformationAvailable;
    }

    public byte getOutputOOBSize() {
        return this.outputOOBSize;
    }

    public void setOutputOOBSize(byte b) {
        this.outputOOBSize = b;
    }

    public short getRawOutputOOBAction() {
        return this.rawOutputOOBAction;
    }

    public void setRawOutputOOBAction(short s) {
        this.rawOutputOOBAction = s;
    }

    public List<OutputOOBAction> getSupportedOutputOOBActions() {
        return Collections.unmodifiableList(this.supportedOutputOOBActions);
    }

    public byte getInputOOBSize() {
        return this.inputOOBSize;
    }

    public void setInputOOBSize(byte b) {
        this.inputOOBSize = b;
    }

    public short getRawInputOOBAction() {
        return this.rawInputOOBAction;
    }

    public void setRawInputOOBAction(short s) {
        this.rawInputOOBAction = s;
    }

    public List<InputOOBAction> getSupportedInputOOBActions() {
        return Collections.unmodifiableList(this.supportedInputOOBActions);
    }

    public List<AuthenticationOOBMethods> getAvailableOOBTypes() {
        return Collections.unmodifiableList(this.availableOOBTypes);
    }
}
