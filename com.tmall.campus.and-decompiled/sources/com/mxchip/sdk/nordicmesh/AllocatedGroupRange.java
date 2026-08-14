package com.mxchip.sdk.nordicmesh;

import android.os.Parcel;
import android.os.Parcelable;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;

/* JADX INFO: loaded from: classes6.dex */
public class AllocatedGroupRange extends AddressRange {
    public static final Parcelable.Creator<AllocatedGroupRange> CREATOR = new Parcelable.Creator<AllocatedGroupRange>() { // from class: com.mxchip.sdk.nordicmesh.AllocatedGroupRange.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AllocatedGroupRange createFromParcel(Parcel parcel) {
            return new AllocatedGroupRange(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AllocatedGroupRange[] newArray(int i) {
            return new AllocatedGroupRange[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.Range
    public final int getLowerBound() {
        return 49152;
    }

    @Override // com.mxchip.sdk.nordicmesh.Range
    public final int getUpperBound() {
        return 65279;
    }

    public AllocatedGroupRange(int i, int i2) {
        this.lowerBound = 49152;
        this.upperBound = 65279;
        if (!MeshAddress.isValidGroupAddress(i)) {
            throw new IllegalArgumentException("Low address must range from 0xC000 to 0xFEFF");
        }
        if (!MeshAddress.isValidGroupAddress(i2)) {
            throw new IllegalArgumentException("High address must range from 0xC000 to 0xFEFF");
        }
        this.lowAddress = i;
        this.highAddress = i2;
    }

    public AllocatedGroupRange() {
    }

    public AllocatedGroupRange(Parcel parcel) {
        this.lowerBound = parcel.readInt();
        this.upperBound = parcel.readInt();
        this.highAddress = parcel.readInt();
        this.lowAddress = parcel.readInt();
    }

    @Override // com.mxchip.sdk.nordicmesh.AddressRange
    public int getLowAddress() {
        return this.lowAddress;
    }

    public void setLowAddress(int i) {
        this.lowAddress = i;
    }

    @Override // com.mxchip.sdk.nordicmesh.AddressRange
    public int getHighAddress() {
        return this.highAddress;
    }

    public void setHighAddress(int i) {
        this.highAddress = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.lowerBound);
        parcel.writeInt(this.upperBound);
        parcel.writeInt(this.highAddress);
        parcel.writeInt(this.lowAddress);
    }
}
