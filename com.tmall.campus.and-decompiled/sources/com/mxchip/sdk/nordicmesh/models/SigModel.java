package com.mxchip.sdk.nordicmesh.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.mxchip.sdk.nordicmesh.transport.MeshModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SigModel extends MeshModel implements Parcelable {
    public SigModel(int i) {
        super(i);
    }

    public SigModel(Parcel parcel) {
        super(parcel);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshModel
    public int getModelId() {
        return this.mModelId;
    }
}
