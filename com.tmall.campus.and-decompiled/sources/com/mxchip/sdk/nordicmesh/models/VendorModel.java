package com.mxchip.sdk.nordicmesh.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.transport.MeshModel;
import com.mxchip.sdk.nordicmesh.utils.CompanyIdentifiers;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes6.dex */
public class VendorModel extends MeshModel {
    public static final Parcelable.Creator<VendorModel> CREATOR = new Parcelable.Creator<VendorModel>() { // from class: com.mxchip.sdk.nordicmesh.models.VendorModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VendorModel createFromParcel(Parcel parcel) {
            return new VendorModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VendorModel[] newArray(int i) {
            return new VendorModel[i];
        }
    };
    private static final String TAG = "VendorModel";
    private final short companyIdentifier;
    private final String companyName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VendorModel(int i) {
        super(i);
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.putInt(i);
        short s = byteBufferOrder.getShort(0);
        this.companyIdentifier = s;
        String companyName = CompanyIdentifiers.getCompanyName(s);
        this.companyName = companyName;
        MeshLogger.debug(TAG, "Company name: " + companyName);
    }

    private VendorModel(Parcel parcel) {
        super(parcel);
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.putInt(this.mModelId);
        short s = byteBufferOrder.getShort(0);
        this.companyIdentifier = s;
        this.companyName = CompanyIdentifiers.getCompanyName(s);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshModel
    public int getModelId() {
        return this.mModelId;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshModel
    public String getModelName() {
        return "Vendor Model";
    }

    public int getCompanyIdentifier() {
        return this.companyIdentifier;
    }

    public String getCompanyName() {
        return this.companyName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.parcelMeshModel(parcel, i);
    }
}
