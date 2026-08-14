package com.smartdigimkt.p1376o0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.o0.s */
/* JADX INFO: loaded from: classes6.dex */
public final class C18387s extends AbstractC18383o {
    public static final Parcelable.Creator<C18387s> CREATOR = new C18386r();

    /* JADX INFO: renamed from: b */
    public final String f68075b;

    /* JADX INFO: renamed from: c */
    public final byte[] f68076c;

    public C18387s(String str, byte[] bArr) {
        super(PrivFrame.f52496ID);
        this.f68075b = str;
        this.f68076c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18387s.class != obj.getClass()) {
            return false;
        }
        C18387s c18387s = (C18387s) obj;
        return AbstractC19100t.m78043a(this.f68075b, c18387s.f68075b) && Arrays.equals(this.f68076c, c18387s.f68076c);
    }

    public final int hashCode() {
        String str = this.f68075b;
        return Arrays.hashCode(this.f68076c) + (((str != null ? str.hashCode() : 0) + 527) * 31);
    }

    @Override // com.smartdigimkt.p1376o0.AbstractC18383o
    public final String toString() {
        return this.f68071a + ": owner=" + this.f68075b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f68075b);
        parcel.writeByteArray(this.f68076c);
    }

    public C18387s(Parcel parcel) {
        super(PrivFrame.f52496ID);
        this.f68075b = parcel.readString();
        this.f68076c = parcel.createByteArray();
    }
}
