package com.smartdigimkt.p1376o0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.smartdigimkt.p1420v0.AbstractC19100t;

/* JADX INFO: renamed from: com.smartdigimkt.o0.q */
/* JADX INFO: loaded from: classes6.dex */
public final class C18385q extends AbstractC18383o {
    public static final Parcelable.Creator<C18385q> CREATOR = new C18384p();

    /* JADX INFO: renamed from: b */
    public final String f68072b;

    /* JADX INFO: renamed from: c */
    public final String f68073c;

    /* JADX INFO: renamed from: d */
    public final String f68074d;

    public C18385q(String str, String str2, String str3) {
        super(InternalFrame.f52494ID);
        this.f68072b = str;
        this.f68073c = str2;
        this.f68074d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18385q.class != obj.getClass()) {
            return false;
        }
        C18385q c18385q = (C18385q) obj;
        return AbstractC19100t.m78043a(this.f68073c, c18385q.f68073c) && AbstractC19100t.m78043a(this.f68072b, c18385q.f68072b) && AbstractC19100t.m78043a(this.f68074d, c18385q.f68074d);
    }

    public final int hashCode() {
        String str = this.f68072b;
        int iHashCode = ((str != null ? str.hashCode() : 0) + 527) * 31;
        String str2 = this.f68073c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f68074d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.smartdigimkt.p1376o0.AbstractC18383o
    public final String toString() {
        return this.f68071a + ": domain=" + this.f68072b + ", description=" + this.f68073c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f68071a);
        parcel.writeString(this.f68072b);
        parcel.writeString(this.f68074d);
    }

    public C18385q(Parcel parcel) {
        super(InternalFrame.f52494ID);
        String string = parcel.readString();
        string.getClass();
        this.f68072b = string;
        String string2 = parcel.readString();
        string2.getClass();
        this.f68073c = string2;
        String string3 = parcel.readString();
        string3.getClass();
        this.f68074d = string3;
    }
}
