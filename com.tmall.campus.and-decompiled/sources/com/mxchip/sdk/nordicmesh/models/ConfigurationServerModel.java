package com.mxchip.sdk.nordicmesh.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.mxchip.sdk.nordicmesh.utils.HeartbeatPublication;
import com.mxchip.sdk.nordicmesh.utils.HeartbeatSubscription;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigurationServerModel extends SigModel {
    public static final Parcelable.Creator<ConfigurationServerModel> CREATOR = new Parcelable.Creator<ConfigurationServerModel>() { // from class: com.mxchip.sdk.nordicmesh.models.ConfigurationServerModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigurationServerModel createFromParcel(Parcel parcel) {
            return new ConfigurationServerModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigurationServerModel[] newArray(int i) {
            return new ConfigurationServerModel[i];
        }
    };
    private HeartbeatPublication heartbeatPublication;
    private HeartbeatSubscription heartbeatSubscription;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ConfigurationServerModel(int i) {
        super(i);
        this.heartbeatPublication = null;
        this.heartbeatSubscription = null;
    }

    private ConfigurationServerModel(Parcel parcel) {
        super(parcel);
        this.heartbeatPublication = null;
        this.heartbeatSubscription = null;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshModel
    public String getModelName() {
        return "Configuration Server";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.parcelMeshModel(parcel, i);
    }

    @Nullable
    public HeartbeatPublication getHeartbeatPublication() {
        return this.heartbeatPublication;
    }

    public void setHeartbeatPublication(HeartbeatPublication heartbeatPublication) {
        this.heartbeatPublication = heartbeatPublication;
    }

    public HeartbeatSubscription getHeartbeatSubscription() {
        return this.heartbeatSubscription;
    }

    public void setHeartbeatSubscription(HeartbeatSubscription heartbeatSubscription) {
        this.heartbeatSubscription = heartbeatSubscription;
    }
}
