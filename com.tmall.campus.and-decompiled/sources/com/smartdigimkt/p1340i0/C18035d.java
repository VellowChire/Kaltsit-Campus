package com.smartdigimkt.p1340i0;

import android.os.Parcel;
import android.os.Parcelable;
import com.smartdigimkt.p1315e0.AbstractC17745b;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* JADX INFO: renamed from: com.smartdigimkt.i0.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18035d implements Comparator, Parcelable {
    public static final Parcelable.Creator<C18035d> CREATOR = new C18032a();

    /* JADX INFO: renamed from: a */
    public final C18034c[] f66659a;

    /* JADX INFO: renamed from: b */
    public int f66660b;

    /* JADX INFO: renamed from: c */
    public final String f66661c;

    /* JADX INFO: renamed from: d */
    public final int f66662d;

    public C18035d(String str, C18034c... c18034cArr) {
        this.f66661c = str;
        Arrays.sort(c18034cArr, this);
        this.f66659a = c18034cArr;
        this.f66662d = c18034cArr.length;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C18034c c18034c = (C18034c) obj;
        C18034c c18034c2 = (C18034c) obj2;
        UUID uuid = AbstractC17745b.f65653b;
        return uuid.equals(c18034c.f66654b) ? uuid.equals(c18034c2.f66654b) ? 0 : 1 : c18034c.f66654b.compareTo(c18034c2.f66654b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18035d.class != obj.getClass()) {
            return false;
        }
        C18035d c18035d = (C18035d) obj;
        return AbstractC19100t.m78043a(this.f66661c, c18035d.f66661c) && Arrays.equals(this.f66659a, c18035d.f66659a);
    }

    public final int hashCode() {
        if (this.f66660b == 0) {
            String str = this.f66661c;
            this.f66660b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f66659a);
        }
        return this.f66660b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f66661c);
        parcel.writeTypedArray(this.f66659a, 0);
    }

    public C18035d(Parcel parcel) {
        this.f66661c = parcel.readString();
        C18034c[] c18034cArr = (C18034c[]) parcel.createTypedArray(C18034c.CREATOR);
        this.f66659a = c18034cArr;
        this.f66662d = c18034cArr.length;
    }
}
