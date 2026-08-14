package com.smartdigimkt.p1382p0;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.smartdigimkt.p0.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18427b extends AbstractC18428c {
    public static final Parcelable.Creator<C18427b> CREATOR = new C18426a();

    /* JADX INFO: renamed from: a */
    public final long f68139a;

    /* JADX INFO: renamed from: b */
    public final long f68140b;

    /* JADX INFO: renamed from: c */
    public final byte[] f68141c;

    public C18427b(long j, byte[] bArr, long j2) {
        this.f68139a = j2;
        this.f68140b = j;
        this.f68141c = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f68139a);
        parcel.writeLong(this.f68140b);
        parcel.writeInt(this.f68141c.length);
        parcel.writeByteArray(this.f68141c);
    }

    public C18427b(Parcel parcel) {
        this.f68139a = parcel.readLong();
        this.f68140b = parcel.readLong();
        byte[] bArr = new byte[parcel.readInt()];
        this.f68141c = bArr;
        parcel.readByteArray(bArr);
    }
}
