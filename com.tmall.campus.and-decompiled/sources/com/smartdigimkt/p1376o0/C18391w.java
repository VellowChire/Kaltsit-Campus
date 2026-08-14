package com.smartdigimkt.p1376o0;

import android.os.Parcel;
import android.os.Parcelable;
import com.smartdigimkt.p1420v0.AbstractC19100t;

/* JADX INFO: renamed from: com.smartdigimkt.o0.w */
/* JADX INFO: loaded from: classes6.dex */
public final class C18391w extends AbstractC18383o {
    public static final Parcelable.Creator<C18391w> CREATOR = new C18390v();

    /* JADX INFO: renamed from: b */
    public final String f68079b;

    /* JADX INFO: renamed from: c */
    public final String f68080c;

    public C18391w(String str, String str2, String str3) {
        super(str);
        this.f68079b = str2;
        this.f68080c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18391w.class != obj.getClass()) {
            return false;
        }
        C18391w c18391w = (C18391w) obj;
        return this.f68071a.equals(c18391w.f68071a) && AbstractC19100t.m78043a(this.f68079b, c18391w.f68079b) && AbstractC19100t.m78043a(this.f68080c, c18391w.f68080c);
    }

    public final int hashCode() {
        int iHashCode = (this.f68071a.hashCode() + 527) * 31;
        String str = this.f68079b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f68080c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.smartdigimkt.p1376o0.AbstractC18383o
    public final String toString() {
        return this.f68071a + ": url=" + this.f68080c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f68071a);
        parcel.writeString(this.f68079b);
        parcel.writeString(this.f68080c);
    }

    public C18391w(Parcel parcel) {
        super(parcel.readString());
        this.f68079b = parcel.readString();
        this.f68080c = parcel.readString();
    }
}
