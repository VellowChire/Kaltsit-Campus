package com.smartdigimkt.p1340i0;

import android.os.Parcel;
import android.os.Parcelable;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: renamed from: com.smartdigimkt.i0.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18034c implements Parcelable {
    public static final Parcelable.Creator<C18034c> CREATOR = new C18033b();

    /* JADX INFO: renamed from: a */
    public int f66653a;

    /* JADX INFO: renamed from: b */
    public final UUID f66654b;

    /* JADX INFO: renamed from: c */
    public final String f66655c;

    /* JADX INFO: renamed from: d */
    public final String f66656d;

    /* JADX INFO: renamed from: e */
    public final byte[] f66657e;

    /* JADX INFO: renamed from: f */
    public final boolean f66658f;

    public C18034c(UUID uuid, byte[] bArr) {
        this.f66654b = uuid;
        this.f66655c = null;
        this.f66656d = "video/mp4";
        this.f66657e = bArr;
        this.f66658f = false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C18034c)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C18034c c18034c = (C18034c) obj;
        return AbstractC19100t.m78043a(this.f66655c, c18034c.f66655c) && AbstractC19100t.m78043a(this.f66656d, c18034c.f66656d) && AbstractC19100t.m78043a(this.f66654b, c18034c.f66654b) && Arrays.equals(this.f66657e, c18034c.f66657e);
    }

    public final int hashCode() {
        if (this.f66653a == 0) {
            int iHashCode = this.f66654b.hashCode() * 31;
            String str = this.f66655c;
            this.f66653a = Arrays.hashCode(this.f66657e) + ((this.f66656d.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
        }
        return this.f66653a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f66654b.getMostSignificantBits());
        parcel.writeLong(this.f66654b.getLeastSignificantBits());
        parcel.writeString(this.f66655c);
        parcel.writeString(this.f66656d);
        parcel.writeByteArray(this.f66657e);
        parcel.writeByte(this.f66658f ? (byte) 1 : (byte) 0);
    }

    public C18034c(Parcel parcel) {
        this.f66654b = new UUID(parcel.readLong(), parcel.readLong());
        this.f66655c = parcel.readString();
        this.f66656d = parcel.readString();
        this.f66657e = parcel.createByteArray();
        this.f66658f = parcel.readByte() != 0;
    }
}
