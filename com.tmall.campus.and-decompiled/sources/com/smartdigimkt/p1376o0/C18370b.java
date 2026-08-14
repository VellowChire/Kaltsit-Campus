package com.smartdigimkt.p1376o0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.o0.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18370b extends AbstractC18383o {
    public static final Parcelable.Creator<C18370b> CREATOR = new C18369a();

    /* JADX INFO: renamed from: b */
    public final String f68044b;

    /* JADX INFO: renamed from: c */
    public final String f68045c;

    /* JADX INFO: renamed from: d */
    public final int f68046d;

    /* JADX INFO: renamed from: e */
    public final byte[] f68047e;

    public C18370b(String str, String str2, int i, byte[] bArr) {
        super(ApicFrame.f52488ID);
        this.f68044b = str;
        this.f68045c = str2;
        this.f68046d = i;
        this.f68047e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18370b.class != obj.getClass()) {
            return false;
        }
        C18370b c18370b = (C18370b) obj;
        return this.f68046d == c18370b.f68046d && AbstractC19100t.m78043a(this.f68044b, c18370b.f68044b) && AbstractC19100t.m78043a(this.f68045c, c18370b.f68045c) && Arrays.equals(this.f68047e, c18370b.f68047e);
    }

    public final int hashCode() {
        int i = (this.f68046d + 527) * 31;
        String str = this.f68044b;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f68045c;
        return Arrays.hashCode(this.f68047e) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // com.smartdigimkt.p1376o0.AbstractC18383o
    public final String toString() {
        return this.f68071a + ": mimeType=" + this.f68044b + ", description=" + this.f68045c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f68044b);
        parcel.writeString(this.f68045c);
        parcel.writeInt(this.f68046d);
        parcel.writeByteArray(this.f68047e);
    }

    public C18370b(Parcel parcel) {
        super(ApicFrame.f52488ID);
        this.f68044b = parcel.readString();
        this.f68045c = parcel.readString();
        this.f68046d = parcel.readInt();
        this.f68047e = parcel.createByteArray();
    }
}
