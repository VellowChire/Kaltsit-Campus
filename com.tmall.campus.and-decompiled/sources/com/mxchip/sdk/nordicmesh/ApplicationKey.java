package com.mxchip.sdk.nordicmesh;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.mxchip.sdk.nordicmesh.utils.SecureUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class ApplicationKey extends MeshKey {
    public static final Parcelable.Creator<ApplicationKey> CREATOR = new Parcelable.Creator<ApplicationKey>() { // from class: com.mxchip.sdk.nordicmesh.ApplicationKey.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ApplicationKey createFromParcel(Parcel parcel) {
            return new ApplicationKey(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ApplicationKey[] newArray(int i) {
            return new ApplicationKey[i];
        }
    };
    private int aid;
    private int boundNetKeyIndex;
    private int oldAid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshKey
    public /* bridge */ /* synthetic */ boolean equals(@Nullable Object obj) {
        return super.equals(obj);
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshKey
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public /* bridge */ /* synthetic */ int getId() {
        return super.getId();
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshKey
    public /* bridge */ /* synthetic */ byte[] getKey() {
        return super.getKey();
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshKey
    public /* bridge */ /* synthetic */ int getKeyIndex() {
        return super.getKeyIndex();
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshKey
    public /* bridge */ /* synthetic */ String getMeshUuid() {
        return super.getMeshUuid();
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshKey
    public /* bridge */ /* synthetic */ String getName() {
        return super.getName();
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshKey
    public /* bridge */ /* synthetic */ byte[] getOldKey() {
        return super.getOldKey();
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshKey
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public /* bridge */ /* synthetic */ void setId(int i) {
        super.setId(i);
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshKey
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public /* bridge */ /* synthetic */ void setKeyIndex(int i) {
        super.setKeyIndex(i);
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshKey
    public /* bridge */ /* synthetic */ void setMeshUuid(String str) {
        super.setMeshUuid(str);
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshKey
    public /* bridge */ /* synthetic */ void setName(@NonNull String str) throws IllegalArgumentException {
        super.setName(str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ApplicationKey(int i, @NonNull byte[] bArr) {
        super(i, bArr);
        this.boundNetKeyIndex = 0;
        this.name = "Application Key " + (i + 1);
        this.aid = SecureUtils.calculateK4(bArr);
    }

    public ApplicationKey(Parcel parcel) {
        this.boundNetKeyIndex = 0;
        this.meshUuid = parcel.readString();
        this.keyIndex = parcel.readInt();
        this.name = parcel.readString();
        this.boundNetKeyIndex = parcel.readInt();
        this.key = parcel.createByteArray();
        this.aid = parcel.readInt();
        this.oldKey = parcel.createByteArray();
        this.oldAid = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.meshUuid);
        parcel.writeInt(this.keyIndex);
        parcel.writeString(this.name);
        parcel.writeInt(this.boundNetKeyIndex);
        parcel.writeByteArray(this.key);
        parcel.writeInt(this.aid);
        parcel.writeByteArray(this.oldKey);
        parcel.writeInt(this.oldAid);
    }

    public int getBoundNetKeyIndex() {
        return this.boundNetKeyIndex;
    }

    public void setBoundNetKeyIndex(int i) {
        this.boundNetKeyIndex = i;
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshKey
    public void setKey(@NonNull byte[] bArr) {
        super.setKey(bArr);
        this.aid = SecureUtils.calculateK4(bArr);
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshKey
    public void setOldKey(byte[] bArr) {
        super.setOldKey(bArr);
        if (bArr != null) {
            this.oldAid = SecureUtils.calculateK4(bArr);
        }
    }

    public int getAid() {
        return this.aid;
    }

    public int getOldAid() {
        return this.oldAid;
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshKey
    @NonNull
    /* JADX INFO: renamed from: clone */
    public ApplicationKey mo87144clone() throws CloneNotSupportedException {
        return (ApplicationKey) super.mo87144clone();
    }
}
