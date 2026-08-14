package com.mxchip.sdk.nordicmesh;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.mxchip.sdk.nordicmesh.utils.SecureUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class NetworkKey extends MeshKey {
    public static final Parcelable.Creator<NetworkKey> CREATOR = new Parcelable.Creator<NetworkKey>() { // from class: com.mxchip.sdk.nordicmesh.NetworkKey.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkKey createFromParcel(Parcel parcel) {
            return new NetworkKey(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkKey[] newArray(int i) {
            return new NetworkKey[i];
        }
    };
    public static final int KEY_DISTRIBUTION = 1;
    public static final int NORMAL_OPERATION = 0;
    public static final int REVOKE_OLD_KEYS = 3;
    public static final int USE_NEW_KEYS = 2;
    public static final int USING_NEW_KEYS = 2;
    private SecureUtils.K2Output derivatives;
    private byte[] identityKey;
    private boolean minSecurity;
    private SecureUtils.K2Output oldDerivatives;
    private byte[] oldIdentityKey;
    private int phase;
    private long timestamp;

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
    public NetworkKey(int i, @NonNull byte[] bArr) {
        super(i, bArr);
        this.phase = 0;
        this.name = "Network Key " + (i + 1);
        this.identityKey = SecureUtils.calculateIdentityKey(bArr);
        this.derivatives = SecureUtils.calculateK2(bArr, SecureUtils.K2_MASTER_INPUT);
        this.timestamp = System.currentTimeMillis();
    }

    public NetworkKey(Parcel parcel) {
        this.phase = 0;
        this.meshUuid = parcel.readString();
        this.keyIndex = parcel.readInt();
        this.name = parcel.readString();
        this.key = parcel.createByteArray();
        this.phase = parcel.readInt();
        this.minSecurity = parcel.readByte() != 0;
        this.oldKey = parcel.createByteArray();
        this.identityKey = parcel.createByteArray();
        this.oldIdentityKey = parcel.createByteArray();
        this.derivatives = (SecureUtils.K2Output) parcel.readParcelable(SecureUtils.K2Output.class.getClassLoader());
        this.oldDerivatives = (SecureUtils.K2Output) parcel.readParcelable(SecureUtils.K2Output.class.getClassLoader());
        this.timestamp = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.meshUuid);
        parcel.writeInt(this.keyIndex);
        parcel.writeString(this.name);
        parcel.writeByteArray(this.key);
        parcel.writeInt(this.phase);
        parcel.writeByte(this.minSecurity ? (byte) 1 : (byte) 0);
        parcel.writeByteArray(this.oldKey);
        parcel.writeByteArray(this.identityKey);
        parcel.writeByteArray(this.oldIdentityKey);
        parcel.writeParcelable(this.derivatives, i);
        parcel.writeParcelable(this.oldDerivatives, i);
        parcel.writeLong(this.timestamp);
    }

    public int getPhase() {
        return this.phase;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setPhase(int i) {
        this.phase = i;
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshKey
    public void setKey(@NonNull byte[] bArr) {
        super.setKey(bArr);
        this.identityKey = SecureUtils.calculateIdentityKey(bArr);
        this.derivatives = SecureUtils.calculateK2(bArr, SecureUtils.K2_MASTER_INPUT);
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshKey
    public void setOldKey(byte[] bArr) {
        super.setOldKey(bArr);
        this.oldIdentityKey = SecureUtils.calculateIdentityKey(bArr);
        this.oldDerivatives = SecureUtils.calculateK2(bArr, SecureUtils.K2_MASTER_INPUT);
    }

    public byte[] getTxNetworkKey() {
        if (this.phase == 1) {
            return this.oldKey;
        }
        return this.key;
    }

    public SecureUtils.K2Output getTxDerivatives() {
        if (this.phase == 1) {
            return this.oldDerivatives;
        }
        return this.derivatives;
    }

    public boolean isMinSecurity() {
        return this.minSecurity;
    }

    public void setMinSecurity(boolean z) {
        this.minSecurity = z;
    }

    public void markAsInsecure() {
        this.minSecurity = false;
        this.timestamp = System.currentTimeMillis();
    }

    public byte[] getIdentityKey() {
        return this.identityKey;
    }

    public byte[] getOldIdentityKey() {
        return this.oldIdentityKey;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getPhaseDescription() {
        int i = this.phase;
        if (i == 1) {
            return "Key Distribution";
        }
        if (i != 2) {
            return "Normal Operation";
        }
        return "Using New Keys";
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshKey
    @NonNull
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public NetworkKey mo87144clone() throws CloneNotSupportedException {
        return (NetworkKey) super.mo87144clone();
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshKey
    public boolean distributeKey(@NonNull byte[] bArr) throws IllegalArgumentException {
        if (!valid(bArr)) {
            return false;
        }
        int i = this.phase;
        if (i == 0 || i == 1) {
            this.phase = 1;
            this.timestamp = System.currentTimeMillis();
            return super.distributeKey(bArr);
        }
        throw new IllegalArgumentException("A NetworkKey can only be updated once during a Key Refresh Procedure.");
    }

    public boolean switchToNewKey() {
        if (this.phase != 1) {
            return false;
        }
        setPhase(2);
        this.timestamp = System.currentTimeMillis();
        return true;
    }

    public boolean revokeOldKey() {
        int i = this.phase;
        if (i != 1 && i != 2) {
            return false;
        }
        this.phase = 0;
        this.timestamp = System.currentTimeMillis();
        return true;
    }

    public byte[] getNetworkId() {
        return SecureUtils.calculateK3(this.key);
    }

    @Nullable
    public byte[] getOldNetworkId() {
        return SecureUtils.calculateK3(this.oldKey);
    }

    public SecureUtils.K2Output getDerivatives() {
        return this.derivatives;
    }

    @Nullable
    public SecureUtils.K2Output getOldDerivatives() {
        return this.oldDerivatives;
    }
}
