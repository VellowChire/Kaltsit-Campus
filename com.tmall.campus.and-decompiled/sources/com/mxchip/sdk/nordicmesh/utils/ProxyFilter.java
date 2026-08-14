package com.mxchip.sdk.nordicmesh.utils;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ProxyFilter implements Parcelable {
    public static final Parcelable.Creator<ProxyFilter> CREATOR = new Parcelable.Creator<ProxyFilter>() { // from class: com.mxchip.sdk.nordicmesh.utils.ProxyFilter.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProxyFilter createFromParcel(Parcel parcel) {
            return new ProxyFilter(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProxyFilter[] newArray(int i) {
            return new ProxyFilter[i];
        }
    };
    private final List<AddressArray> addresses;
    private final ProxyFilterType filterType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ProxyFilter(ProxyFilterType proxyFilterType) {
        this.addresses = new ArrayList();
        this.filterType = proxyFilterType;
    }

    private ProxyFilter(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        this.addresses = arrayList;
        this.filterType = (ProxyFilterType) parcel.readParcelable(ProxyFilterType.class.getClassLoader());
        parcel.readList(arrayList, AddressArray.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.filterType, i);
        parcel.writeList(this.addresses);
    }

    public ProxyFilterType getFilterType() {
        return this.filterType;
    }

    public List<AddressArray> getAddresses() {
        return Collections.unmodifiableList(this.addresses);
    }

    public void addAddress(AddressArray addressArray) {
        if (contains(addressArray)) {
            return;
        }
        this.addresses.add(addressArray);
    }

    private boolean contains(@NonNull AddressArray addressArray) {
        Iterator<AddressArray> it = this.addresses.iterator();
        while (it.hasNext()) {
            if (Arrays.equals(addressArray.getAddress(), it.next().getAddress())) {
                return true;
            }
        }
        return false;
    }

    public final boolean contains(@NonNull byte[] bArr) {
        if (MeshAddress.isValidUnicastAddress(bArr) || MeshAddress.isValidSubscriptionAddress(bArr)) {
            AddressArray addressArray = new AddressArray(bArr[0], bArr[1]);
            Iterator<AddressArray> it = this.addresses.iterator();
            while (it.hasNext()) {
                if (Arrays.equals(addressArray.getAddress(), it.next().getAddress())) {
                    return true;
                }
            }
        }
        return false;
    }

    public void removeAddress(AddressArray addressArray) {
        this.addresses.remove(addressArray);
    }
}
