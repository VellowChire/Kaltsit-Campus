package com.mxchip.sdk.nordicmesh.models;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes6.dex */
public class UnknownModel extends SigModel {
    public static final Parcelable.Creator<UnknownModel> CREATOR = new Parcelable.Creator<UnknownModel>() { // from class: com.mxchip.sdk.nordicmesh.models.UnknownModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UnknownModel createFromParcel(Parcel parcel) {
            return new UnknownModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UnknownModel[] newArray(int i) {
            return new UnknownModel[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private UnknownModel(Parcel parcel) {
        super(parcel);
    }

    public UnknownModel(int i) {
        super(i);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshModel
    public String getModelName() {
        return "Unknown";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.parcelMeshModel(parcel, i);
    }
}
