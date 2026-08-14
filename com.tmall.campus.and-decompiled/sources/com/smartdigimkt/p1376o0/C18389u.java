package com.smartdigimkt.p1376o0;

import android.os.Parcel;
import android.os.Parcelable;
import com.smartdigimkt.p1420v0.AbstractC19100t;

/* JADX INFO: renamed from: com.smartdigimkt.o0.u */
/* JADX INFO: loaded from: classes6.dex */
public final class C18389u extends AbstractC18383o {
    public static final Parcelable.Creator<C18389u> CREATOR = new C18388t();

    /* JADX INFO: renamed from: b */
    public final String f68077b;

    /* JADX INFO: renamed from: c */
    public final String f68078c;

    public C18389u(String str, String str2, String str3) {
        super(str);
        this.f68077b = str2;
        this.f68078c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18389u.class != obj.getClass()) {
            return false;
        }
        C18389u c18389u = (C18389u) obj;
        return this.f68071a.equals(c18389u.f68071a) && AbstractC19100t.m78043a(this.f68077b, c18389u.f68077b) && AbstractC19100t.m78043a(this.f68078c, c18389u.f68078c);
    }

    public final int hashCode() {
        int iHashCode = (this.f68071a.hashCode() + 527) * 31;
        String str = this.f68077b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f68078c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.smartdigimkt.p1376o0.AbstractC18383o
    public final String toString() {
        return this.f68071a + ": value=" + this.f68078c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f68071a);
        parcel.writeString(this.f68077b);
        parcel.writeString(this.f68078c);
    }

    public C18389u(Parcel parcel) {
        super(parcel.readString());
        this.f68077b = parcel.readString();
        this.f68078c = parcel.readString();
    }
}
