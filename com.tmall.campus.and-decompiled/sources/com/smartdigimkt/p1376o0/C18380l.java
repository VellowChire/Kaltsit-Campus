package com.smartdigimkt.p1376o0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.o0.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C18380l extends AbstractC18383o {
    public static final Parcelable.Creator<C18380l> CREATOR = new C18379k();

    /* JADX INFO: renamed from: b */
    public final String f68063b;

    /* JADX INFO: renamed from: c */
    public final String f68064c;

    /* JADX INFO: renamed from: d */
    public final String f68065d;

    /* JADX INFO: renamed from: e */
    public final byte[] f68066e;

    public C18380l(String str, String str2, String str3, byte[] bArr) {
        super(GeobFrame.f52492ID);
        this.f68063b = str;
        this.f68064c = str2;
        this.f68065d = str3;
        this.f68066e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18380l.class != obj.getClass()) {
            return false;
        }
        C18380l c18380l = (C18380l) obj;
        return AbstractC19100t.m78043a(this.f68063b, c18380l.f68063b) && AbstractC19100t.m78043a(this.f68064c, c18380l.f68064c) && AbstractC19100t.m78043a(this.f68065d, c18380l.f68065d) && Arrays.equals(this.f68066e, c18380l.f68066e);
    }

    public final int hashCode() {
        String str = this.f68063b;
        int iHashCode = ((str != null ? str.hashCode() : 0) + 527) * 31;
        String str2 = this.f68064c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f68065d;
        return Arrays.hashCode(this.f68066e) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // com.smartdigimkt.p1376o0.AbstractC18383o
    public final String toString() {
        return this.f68071a + ": mimeType=" + this.f68063b + ", filename=" + this.f68064c + ", description=" + this.f68065d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f68063b);
        parcel.writeString(this.f68064c);
        parcel.writeString(this.f68065d);
        parcel.writeByteArray(this.f68066e);
    }

    public C18380l(Parcel parcel) {
        super(GeobFrame.f52492ID);
        this.f68063b = parcel.readString();
        this.f68064c = parcel.readString();
        this.f68065d = parcel.readString();
        this.f68066e = parcel.createByteArray();
    }
}
