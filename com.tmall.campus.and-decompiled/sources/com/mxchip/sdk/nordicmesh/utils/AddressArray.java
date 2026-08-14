package com.mxchip.sdk.nordicmesh.utils;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class AddressArray implements Parcelable {
    public static final Parcelable.Creator<AddressArray> CREATOR = new Parcelable.Creator<AddressArray>() { // from class: com.mxchip.sdk.nordicmesh.utils.AddressArray.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AddressArray createFromParcel(Parcel parcel) {
            return new AddressArray(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AddressArray[] newArray(int i) {
            return new AddressArray[i];
        }
    };
    final byte[] address;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AddressArray(byte b, byte b2) {
        this.address = new byte[]{b, b2};
    }

    public AddressArray(Parcel parcel) {
        byte[] bArr = new byte[2];
        this.address = bArr;
        byte[] bArrCreateByteArray = parcel.createByteArray();
        if (bArrCreateByteArray != null) {
            bArr[0] = bArrCreateByteArray[0];
            bArr[1] = bArrCreateByteArray[1];
        }
    }

    public byte[] getAddress() {
        return this.address;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.address);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.address, ((AddressArray) obj).address);
    }

    public int hashCode() {
        return Arrays.hashCode(this.address);
    }
}
