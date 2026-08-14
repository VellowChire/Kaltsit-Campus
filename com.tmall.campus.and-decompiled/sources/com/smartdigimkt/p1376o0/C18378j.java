package com.smartdigimkt.p1376o0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.smartdigimkt.p1420v0.AbstractC19100t;

/* JADX INFO: renamed from: com.smartdigimkt.o0.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C18378j extends AbstractC18383o {
    public static final Parcelable.Creator<C18378j> CREATOR = new C18377i();

    /* JADX INFO: renamed from: b */
    public final String f68060b;

    /* JADX INFO: renamed from: c */
    public final String f68061c;

    /* JADX INFO: renamed from: d */
    public final String f68062d;

    public C18378j(String str, String str2, String str3) {
        super(CommentFrame.f52491ID);
        this.f68060b = str;
        this.f68061c = str2;
        this.f68062d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18378j.class != obj.getClass()) {
            return false;
        }
        C18378j c18378j = (C18378j) obj;
        return AbstractC19100t.m78043a(this.f68061c, c18378j.f68061c) && AbstractC19100t.m78043a(this.f68060b, c18378j.f68060b) && AbstractC19100t.m78043a(this.f68062d, c18378j.f68062d);
    }

    public final int hashCode() {
        String str = this.f68060b;
        int iHashCode = ((str != null ? str.hashCode() : 0) + 527) * 31;
        String str2 = this.f68061c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f68062d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.smartdigimkt.p1376o0.AbstractC18383o
    public final String toString() {
        return this.f68071a + ": language=" + this.f68060b + ", description=" + this.f68061c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f68071a);
        parcel.writeString(this.f68060b);
        parcel.writeString(this.f68062d);
    }

    public C18378j(Parcel parcel) {
        super(CommentFrame.f52491ID);
        this.f68060b = parcel.readString();
        this.f68061c = parcel.readString();
        this.f68062d = parcel.readString();
    }
}
