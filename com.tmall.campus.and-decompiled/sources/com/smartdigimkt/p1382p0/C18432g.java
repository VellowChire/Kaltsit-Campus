package com.smartdigimkt.p1382p0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.p0.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C18432g extends AbstractC18428c {
    public static final Parcelable.Creator<C18432g> CREATOR = new C18430e();

    /* JADX INFO: renamed from: a */
    public final long f68148a;

    /* JADX INFO: renamed from: b */
    public final boolean f68149b;

    /* JADX INFO: renamed from: c */
    public final boolean f68150c;

    /* JADX INFO: renamed from: d */
    public final boolean f68151d;

    /* JADX INFO: renamed from: e */
    public final boolean f68152e;

    /* JADX INFO: renamed from: f */
    public final long f68153f;

    /* JADX INFO: renamed from: g */
    public final long f68154g;

    /* JADX INFO: renamed from: h */
    public final List f68155h;

    /* JADX INFO: renamed from: i */
    public final boolean f68156i;

    /* JADX INFO: renamed from: j */
    public final long f68157j;

    /* JADX INFO: renamed from: k */
    public final int f68158k;

    /* JADX INFO: renamed from: l */
    public final int f68159l;

    /* JADX INFO: renamed from: m */
    public final int f68160m;

    public C18432g(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List list, boolean z5, long j4, int i, int i2, int i3) {
        this.f68148a = j;
        this.f68149b = z;
        this.f68150c = z2;
        this.f68151d = z3;
        this.f68152e = z4;
        this.f68153f = j2;
        this.f68154g = j3;
        this.f68155h = Collections.unmodifiableList(list);
        this.f68156i = z5;
        this.f68157j = j4;
        this.f68158k = i;
        this.f68159l = i2;
        this.f68160m = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f68148a);
        parcel.writeByte(this.f68149b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f68150c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f68151d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f68152e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f68153f);
        parcel.writeLong(this.f68154g);
        int size = this.f68155h.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            C18431f c18431f = (C18431f) this.f68155h.get(i2);
            parcel.writeInt(c18431f.f68145a);
            parcel.writeLong(c18431f.f68146b);
            parcel.writeLong(c18431f.f68147c);
        }
        parcel.writeByte(this.f68156i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f68157j);
        parcel.writeInt(this.f68158k);
        parcel.writeInt(this.f68159l);
        parcel.writeInt(this.f68160m);
    }

    public C18432g(Parcel parcel) {
        this.f68148a = parcel.readLong();
        this.f68149b = parcel.readByte() == 1;
        this.f68150c = parcel.readByte() == 1;
        this.f68151d = parcel.readByte() == 1;
        this.f68152e = parcel.readByte() == 1;
        this.f68153f = parcel.readLong();
        this.f68154g = parcel.readLong();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(new C18431f(parcel.readInt(), parcel.readLong(), parcel.readLong()));
        }
        this.f68155h = Collections.unmodifiableList(arrayList);
        this.f68156i = parcel.readByte() == 1;
        this.f68157j = parcel.readLong();
        this.f68158k = parcel.readInt();
        this.f68159l = parcel.readInt();
        this.f68160m = parcel.readInt();
    }
}
