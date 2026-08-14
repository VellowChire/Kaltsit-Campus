package com.mxchip.sdk.nordicmesh.models;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes6.dex */
public class HealthClientModel extends SigModel {
    public static final Parcelable.Creator<HealthClientModel> CREATOR = new Parcelable.Creator<HealthClientModel>() { // from class: com.mxchip.sdk.nordicmesh.models.HealthClientModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HealthClientModel createFromParcel(Parcel parcel) {
            return new HealthClientModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HealthClientModel[] newArray(int i) {
            return new HealthClientModel[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public HealthClientModel(int i) {
        super(i);
    }

    private HealthClientModel(Parcel parcel) {
        super(parcel);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshModel
    public String getModelName() {
        return "Health Client";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.parcelMeshModel(parcel, i);
    }
}
