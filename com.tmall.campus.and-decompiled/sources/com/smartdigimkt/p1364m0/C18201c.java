package com.smartdigimkt.p1364m0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.m0.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18201c implements Parcelable {
    public static final Parcelable.Creator<C18201c> CREATOR = new C18199a();

    /* JADX INFO: renamed from: a */
    public final InterfaceC18200b[] f67620a;

    public C18201c(InterfaceC18200b... interfaceC18200bArr) {
        this.f67620a = interfaceC18200bArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18201c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f67620a, ((C18201c) obj).f67620a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f67620a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f67620a.length);
        for (InterfaceC18200b interfaceC18200b : this.f67620a) {
            parcel.writeParcelable(interfaceC18200b, 0);
        }
    }

    public C18201c(ArrayList arrayList) {
        InterfaceC18200b[] interfaceC18200bArr = new InterfaceC18200b[arrayList.size()];
        this.f67620a = interfaceC18200bArr;
        arrayList.toArray(interfaceC18200bArr);
    }

    public C18201c(Parcel parcel) {
        this.f67620a = new InterfaceC18200b[parcel.readInt()];
        int i = 0;
        while (true) {
            InterfaceC18200b[] interfaceC18200bArr = this.f67620a;
            if (i >= interfaceC18200bArr.length) {
                return;
            }
            interfaceC18200bArr[i] = (InterfaceC18200b) parcel.readParcelable(InterfaceC18200b.class.getClassLoader());
            i++;
        }
    }
}
