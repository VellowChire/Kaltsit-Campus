package com.mxchip.sdk.nordicmesh.models;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes6.dex */
public class HealthServerModel extends SigModel {
    public static final Parcelable.Creator<HealthServerModel> CREATOR = new Parcelable.Creator<HealthServerModel>() { // from class: com.mxchip.sdk.nordicmesh.models.HealthServerModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HealthServerModel createFromParcel(Parcel parcel) {
            return new HealthServerModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HealthServerModel[] newArray(int i) {
            return new HealthServerModel[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public HealthServerModel(int i) {
        super(i);
    }

    private HealthServerModel(Parcel parcel) {
        super(parcel);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshModel
    public String getModelName() {
        return "Health Server";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.parcelMeshModel(parcel, i);
    }
}
