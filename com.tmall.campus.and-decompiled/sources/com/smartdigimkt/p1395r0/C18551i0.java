package com.smartdigimkt.p1395r0;

import android.os.Parcel;
import android.os.Parcelable;
import com.smartdigimkt.p1315e0.C17775s;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.r0.i0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18551i0 implements Parcelable {
    public static final Parcelable.Creator<C18551i0> CREATOR = new C18549h0();

    /* JADX INFO: renamed from: a */
    public final int f68478a;

    /* JADX INFO: renamed from: b */
    public final C17775s[] f68479b;

    /* JADX INFO: renamed from: c */
    public int f68480c;

    public C18551i0(C17775s... c17775sArr) {
        if (c17775sArr.length <= 0) {
            throw new IllegalStateException();
        }
        this.f68479b = c17775sArr;
        this.f68478a = c17775sArr.length;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18551i0.class != obj.getClass()) {
            return false;
        }
        C18551i0 c18551i0 = (C18551i0) obj;
        return this.f68478a == c18551i0.f68478a && Arrays.equals(this.f68479b, c18551i0.f68479b);
    }

    public final int hashCode() {
        if (this.f68480c == 0) {
            this.f68480c = Arrays.hashCode(this.f68479b) + 527;
        }
        return this.f68480c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f68478a);
        for (int i2 = 0; i2 < this.f68478a; i2++) {
            parcel.writeParcelable(this.f68479b[i2], 0);
        }
    }

    public C18551i0(Parcel parcel) {
        int i = parcel.readInt();
        this.f68478a = i;
        this.f68479b = new C17775s[i];
        for (int i2 = 0; i2 < this.f68478a; i2++) {
            this.f68479b[i2] = (C17775s) parcel.readParcelable(C17775s.class.getClassLoader());
        }
    }
}
