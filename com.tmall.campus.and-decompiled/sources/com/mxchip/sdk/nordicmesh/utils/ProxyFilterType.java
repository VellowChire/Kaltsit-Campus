package com.mxchip.sdk.nordicmesh.utils;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes6.dex */
public class ProxyFilterType implements Parcelable {
    public static final Parcelable.Creator<ProxyFilterType> CREATOR = new Parcelable.Creator<ProxyFilterType>() { // from class: com.mxchip.sdk.nordicmesh.utils.ProxyFilterType.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProxyFilterType createFromParcel(Parcel parcel) {
            return new ProxyFilterType(parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProxyFilterType[] newArray(int i) {
            return new ProxyFilterType[i];
        }
    };
    public static final int EXCLUSION_LIST_FILTER = 1;
    public static final int INCLUSION_LIST_FILTER = 0;
    private final int filterType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ProxyFilterType(int i) {
        this.filterType = i;
    }

    public int getType() {
        return this.filterType;
    }

    public String getFilterTypeName() {
        if (this.filterType == 0) {
            return "Inclusion List";
        }
        return "Exclusion List";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.filterType);
    }
}
