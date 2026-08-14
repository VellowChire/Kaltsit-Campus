package com.mxchip.sdk.nordicmesh.models;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigurationClientModel extends SigModel {
    public static final Parcelable.Creator<ConfigurationClientModel> CREATOR = new Parcelable.Creator<ConfigurationClientModel>() { // from class: com.mxchip.sdk.nordicmesh.models.ConfigurationClientModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigurationClientModel createFromParcel(Parcel parcel) {
            return new ConfigurationClientModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigurationClientModel[] newArray(int i) {
            return new ConfigurationClientModel[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ConfigurationClientModel(int i) {
        super(i);
    }

    private ConfigurationClientModel(Parcel parcel) {
        super(parcel);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshModel
    public String getModelName() {
        return "Configuration Client";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.parcelMeshModel(parcel, i);
    }
}
