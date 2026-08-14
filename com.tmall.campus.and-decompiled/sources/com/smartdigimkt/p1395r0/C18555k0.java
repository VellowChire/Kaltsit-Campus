package com.smartdigimkt.p1395r0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.r0.k0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18555k0 implements Parcelable {

    /* JADX INFO: renamed from: a */
    public final int f68496a;

    /* JADX INFO: renamed from: b */
    public final C18551i0[] f68497b;

    /* JADX INFO: renamed from: c */
    public int f68498c;

    /* JADX INFO: renamed from: d */
    public static final C18555k0 f68495d = new C18555k0(new C18551i0[0]);
    public static final Parcelable.Creator<C18555k0> CREATOR = new C18553j0();

    public C18555k0(C18551i0... c18551i0Arr) {
        this.f68497b = c18551i0Arr;
        this.f68496a = c18551i0Arr.length;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18555k0.class != obj.getClass()) {
            return false;
        }
        C18555k0 c18555k0 = (C18555k0) obj;
        return this.f68496a == c18555k0.f68496a && Arrays.equals(this.f68497b, c18555k0.f68497b);
    }

    public final int hashCode() {
        if (this.f68498c == 0) {
            this.f68498c = Arrays.hashCode(this.f68497b);
        }
        return this.f68498c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f68496a);
        for (int i2 = 0; i2 < this.f68496a; i2++) {
            parcel.writeParcelable(this.f68497b[i2], 0);
        }
    }

    public C18555k0(Parcel parcel) {
        int i = parcel.readInt();
        this.f68496a = i;
        this.f68497b = new C18551i0[i];
        for (int i2 = 0; i2 < this.f68496a; i2++) {
            this.f68497b[i2] = (C18551i0) parcel.readParcelable(C18551i0.class.getClassLoader());
        }
    }
}
