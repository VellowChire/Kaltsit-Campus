package com.mxchip.sdk.nordicmesh;

import android.os.Parcel;
import android.os.Parcelable;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;

/* JADX INFO: loaded from: classes6.dex */
public class AllocatedUnicastRange extends AddressRange {
    public static final Parcelable.Creator<AllocatedUnicastRange> CREATOR = new Parcelable.Creator<AllocatedUnicastRange>() { // from class: com.mxchip.sdk.nordicmesh.AllocatedUnicastRange.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AllocatedUnicastRange createFromParcel(Parcel parcel) {
            return new AllocatedUnicastRange(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AllocatedUnicastRange[] newArray(int i) {
            return new AllocatedUnicastRange[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AllocatedUnicastRange(int i, int i2) {
        this.lowerBound = 1;
        this.upperBound = 32767;
        if (!MeshAddress.isValidUnicastAddress(i)) {
            throw new IllegalArgumentException("Low address must range from 0x0001 to 0x7FFF");
        }
        if (!MeshAddress.isValidUnicastAddress(i2)) {
            throw new IllegalArgumentException("High address must range from 0x0001 to 0x7FFF");
        }
        this.lowAddress = i;
        this.highAddress = i2;
    }

    public AllocatedUnicastRange() {
    }

    @Override // com.mxchip.sdk.nordicmesh.Range
    public final int getLowerBound() {
        return this.lowAddress;
    }

    @Override // com.mxchip.sdk.nordicmesh.Range
    public final int getUpperBound() {
        return this.upperBound;
    }

    public AllocatedUnicastRange(Parcel parcel) {
        this.lowerBound = parcel.readInt();
        this.upperBound = parcel.readInt();
        this.lowAddress = parcel.readInt();
        this.highAddress = parcel.readInt();
    }

    @Override // com.mxchip.sdk.nordicmesh.AddressRange
    public int getLowAddress() {
        return this.lowAddress;
    }

    public void setLowAddress(int i) {
        if (!MeshAddress.isValidUnicastAddress(i)) {
            throw new IllegalArgumentException("Low address must range from 0x0000 to 0x7FFF");
        }
        this.lowAddress = i;
    }

    @Override // com.mxchip.sdk.nordicmesh.AddressRange
    public int getHighAddress() {
        return this.highAddress;
    }

    public void setHighAddress(int i) {
        if (!MeshAddress.isValidUnicastAddress(this.lowAddress)) {
            throw new IllegalArgumentException("High address must range from 0x0000 to 0x7FFF");
        }
        this.highAddress = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.lowerBound);
        parcel.writeInt(this.upperBound);
        parcel.writeInt(this.lowAddress);
        parcel.writeInt(this.highAddress);
    }
}
