package com.mxchip.sdk.nordicmesh;

import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
abstract class MeshKey implements Parcelable, Cloneable {

    /* JADX INFO: renamed from: id */
    protected int f62198id;
    protected byte[] key;
    protected int keyIndex;
    protected String meshUuid;
    protected String name;
    protected byte[] oldKey;

    public MeshKey() {
    }

    public MeshKey(int i, @NonNull byte[] bArr) {
        this.keyIndex = i;
        if (bArr.length != 16) {
            throw new IllegalArgumentException("Application key must be 16-bytes");
        }
        this.key = bArr;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int getId() {
        return this.f62198id;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setId(int i) {
        this.f62198id = i;
    }

    public String getMeshUuid() {
        return this.meshUuid;
    }

    public void setMeshUuid(String str) {
        this.meshUuid = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(@NonNull String str) throws IllegalArgumentException {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Name cannot be empty!");
        }
        this.name = str;
    }

    public byte[] getKey() {
        return this.key;
    }

    public void setKey(@NonNull byte[] bArr) {
        if (valid(bArr)) {
            this.key = bArr;
        }
    }

    public int getKeyIndex() {
        return this.keyIndex;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setKeyIndex(int i) {
        this.keyIndex = i;
    }

    public byte[] getOldKey() {
        return this.oldKey;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setOldKey(byte[] bArr) {
        this.oldKey = bArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ApplicationKey) {
            ApplicationKey applicationKey = (ApplicationKey) obj;
            return Arrays.equals(this.key, applicationKey.key) && this.keyIndex == applicationKey.keyIndex;
        }
        if (!(obj instanceof NetworkKey)) {
            return false;
        }
        NetworkKey networkKey = (NetworkKey) obj;
        return Arrays.equals(this.key, networkKey.key) && this.keyIndex == networkKey.keyIndex;
    }

    @Override // 
    @NonNull
    /* JADX INFO: renamed from: clone */
    public MeshKey mo87144clone() throws CloneNotSupportedException {
        return (MeshKey) super.clone();
    }

    public boolean valid(@NonNull byte[] bArr) {
        if (bArr.length == 16) {
            return true;
        }
        throw new IllegalArgumentException("Key must be of length 16!");
    }

    public boolean distributeKey(@NonNull byte[] bArr) {
        if (!Arrays.equals(this.key, this.oldKey)) {
            setOldKey(this.key);
        }
        setKey(bArr);
        return true;
    }
}
