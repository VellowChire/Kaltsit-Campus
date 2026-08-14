package com.smartdigimkt.p1376o0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.o0.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18372d extends AbstractC18383o {
    public static final Parcelable.Creator<C18372d> CREATOR = new C18371c();

    /* JADX INFO: renamed from: b */
    public final byte[] f68048b;

    public C18372d(String str, byte[] bArr) {
        super(str);
        this.f68048b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18372d.class != obj.getClass()) {
            return false;
        }
        C18372d c18372d = (C18372d) obj;
        return this.f68071a.equals(c18372d.f68071a) && Arrays.equals(this.f68048b, c18372d.f68048b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f68048b) + ((this.f68071a.hashCode() + 527) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f68071a);
        parcel.writeByteArray(this.f68048b);
    }

    public C18372d(Parcel parcel) {
        super(parcel.readString());
        this.f68048b = parcel.createByteArray();
    }
}
