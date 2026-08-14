package com.mxchip.sdk.nordicmesh;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class NodeKey implements Parcelable {
    public static final Parcelable.Creator<NodeKey> CREATOR = new Parcelable.Creator<NodeKey>() { // from class: com.mxchip.sdk.nordicmesh.NodeKey.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NodeKey createFromParcel(Parcel parcel) {
            return new NodeKey(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NodeKey[] newArray(int i) {
            return new NodeKey[i];
        }
    };
    private final int index;
    private boolean updated;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public NodeKey(int i) {
        this(i, false);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public NodeKey(int i, boolean z) {
        this.index = i;
        this.updated = z;
    }

    private NodeKey(Parcel parcel) {
        this.index = parcel.readInt();
        this.updated = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.index);
        parcel.writeByte(this.updated ? (byte) 1 : (byte) 0);
    }

    public int getIndex() {
        return this.index;
    }

    public boolean isUpdated() {
        return this.updated;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setUpdated(boolean z) {
        this.updated = z;
    }
}
