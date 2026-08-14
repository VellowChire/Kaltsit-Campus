package com.mxchip.sdk.nordicmesh;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ImmutableSparseIntArray implements Parcelable {
    public static final Parcelable.Creator<ImmutableSparseIntArray> CREATOR = new Parcelable.Creator<ImmutableSparseIntArray>() { // from class: com.mxchip.sdk.nordicmesh.ImmutableSparseIntArray.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImmutableSparseIntArray createFromParcel(Parcel parcel) {
            return new ImmutableSparseIntArray(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImmutableSparseIntArray[] newArray(int i) {
            return new ImmutableSparseIntArray[i];
        }
    };
    private static final String TAG = "ImmutableSparseIntArray";
    private SparseIntArray array;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ImmutableSparseIntArray(@NonNull SparseIntArray sparseIntArray) {
        this.array = sparseIntArray;
    }

    public ImmutableSparseIntArray(Parcel parcel) {
        this.array = new SparseIntArray();
        int i = parcel.readInt();
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        parcel.readIntArray(iArr);
        parcel.readIntArray(iArr2);
        for (int i2 = 0; i2 < i; i2++) {
            this.array.put(iArr[i2], iArr2[i2]);
        }
    }

    public SparseIntArray getArray() {
        return this.array;
    }

    public int size() {
        return this.array.size();
    }

    public int get(int i) {
        return this.array.get(i);
    }

    public int get(int i, int i2) {
        return this.array.get(i, i2);
    }

    public int keyAt(int i) {
        return this.array.keyAt(i);
    }

    public int valueAt(int i) {
        return this.array.valueAt(i);
    }

    public int indexOfValue(int i) {
        return this.array.indexOfValue(i);
    }

    public void put(int i, int i2) {
        this.array.put(i, i2);
    }

    public void delete(int i) {
        this.array.delete(i);
    }

    public void clear() {
        this.array.clear();
    }

    public String toString() {
        return this.array.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int[] iArr = new int[size()];
        int[] iArr2 = new int[size()];
        for (int i2 = 0; i2 < size(); i2++) {
            iArr[i2] = keyAt(i2);
            iArr2[i2] = valueAt(i2);
        }
        parcel.writeInt(size());
        parcel.writeIntArray(iArr);
        parcel.writeIntArray(iArr2);
    }
}
