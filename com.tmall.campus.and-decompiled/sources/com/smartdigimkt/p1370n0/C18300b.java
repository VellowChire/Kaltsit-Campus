package com.smartdigimkt.p1370n0;

import android.os.Parcel;
import android.os.Parcelable;
import com.smartdigimkt.p1364m0.InterfaceC18200b;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.n0.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18300b implements InterfaceC18200b {
    public static final Parcelable.Creator<C18300b> CREATOR = new C18299a();

    /* JADX INFO: renamed from: a */
    public final String f67872a;

    /* JADX INFO: renamed from: b */
    public final String f67873b;

    /* JADX INFO: renamed from: c */
    public final long f67874c;

    /* JADX INFO: renamed from: d */
    public final long f67875d;

    /* JADX INFO: renamed from: e */
    public final long f67876e;

    /* JADX INFO: renamed from: f */
    public final byte[] f67877f;

    /* JADX INFO: renamed from: g */
    public int f67878g;

    public C18300b(String str, String str2, long j, long j2, byte[] bArr, long j3) {
        this.f67872a = str;
        this.f67873b = str2;
        this.f67874c = j;
        this.f67876e = j2;
        this.f67877f = bArr;
        this.f67875d = j3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18300b.class != obj.getClass()) {
            return false;
        }
        C18300b c18300b = (C18300b) obj;
        return this.f67875d == c18300b.f67875d && this.f67874c == c18300b.f67874c && this.f67876e == c18300b.f67876e && AbstractC19100t.m78043a(this.f67872a, c18300b.f67872a) && AbstractC19100t.m78043a(this.f67873b, c18300b.f67873b) && Arrays.equals(this.f67877f, c18300b.f67877f);
    }

    public final int hashCode() {
        if (this.f67878g == 0) {
            String str = this.f67872a;
            int iHashCode = ((str != null ? str.hashCode() : 0) + 527) * 31;
            String str2 = this.f67873b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j = this.f67875d;
            int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.f67874c;
            int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.f67876e;
            this.f67878g = Arrays.hashCode(this.f67877f) + ((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31);
        }
        return this.f67878g;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.f67872a + ", id=" + this.f67876e + ", value=" + this.f67873b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f67872a);
        parcel.writeString(this.f67873b);
        parcel.writeLong(this.f67875d);
        parcel.writeLong(this.f67874c);
        parcel.writeLong(this.f67876e);
        parcel.writeByteArray(this.f67877f);
    }

    public C18300b(Parcel parcel) {
        this.f67872a = parcel.readString();
        this.f67873b = parcel.readString();
        this.f67875d = parcel.readLong();
        this.f67874c = parcel.readLong();
        this.f67876e = parcel.readLong();
        this.f67877f = parcel.createByteArray();
    }
}
