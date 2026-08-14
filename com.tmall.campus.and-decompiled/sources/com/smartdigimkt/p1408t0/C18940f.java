package com.smartdigimkt.p1408t0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.t0.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18940f implements Parcelable {
    public static final Parcelable.Creator<C18940f> CREATOR = new C18939e();

    /* JADX INFO: renamed from: a */
    public final int f69982a;

    /* JADX INFO: renamed from: b */
    public final int[] f69983b;

    /* JADX INFO: renamed from: c */
    public final int f69984c;

    public C18940f(Parcel parcel) {
        this.f69982a = parcel.readInt();
        int i = parcel.readByte();
        this.f69984c = i;
        int[] iArr = new int[i];
        this.f69983b = iArr;
        parcel.readIntArray(iArr);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18940f.class != obj.getClass()) {
            return false;
        }
        C18940f c18940f = (C18940f) obj;
        return this.f69982a == c18940f.f69982a && Arrays.equals(this.f69983b, c18940f.f69983b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f69983b) + (this.f69982a * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f69982a);
        parcel.writeInt(this.f69983b.length);
        parcel.writeIntArray(this.f69983b);
    }
}
