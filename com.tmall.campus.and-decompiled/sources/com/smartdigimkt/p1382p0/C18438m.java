package com.smartdigimkt.p1382p0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.p0.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C18438m extends AbstractC18428c {
    public static final Parcelable.Creator<C18438m> CREATOR = new C18435j();

    /* JADX INFO: renamed from: a */
    public final List f68174a;

    public C18438m(ArrayList arrayList) {
        this.f68174a = Collections.unmodifiableList(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int size = this.f68174a.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            C18437l c18437l = (C18437l) this.f68174a.get(i2);
            parcel.writeLong(c18437l.f68163a);
            parcel.writeByte(c18437l.f68164b ? (byte) 1 : (byte) 0);
            parcel.writeByte(c18437l.f68165c ? (byte) 1 : (byte) 0);
            parcel.writeByte(c18437l.f68166d ? (byte) 1 : (byte) 0);
            int size2 = c18437l.f68168f.size();
            parcel.writeInt(size2);
            for (int i3 = 0; i3 < size2; i3++) {
                C18436k c18436k = (C18436k) c18437l.f68168f.get(i3);
                parcel.writeInt(c18436k.f68161a);
                parcel.writeLong(c18436k.f68162b);
            }
            parcel.writeLong(c18437l.f68167e);
            parcel.writeByte(c18437l.f68169g ? (byte) 1 : (byte) 0);
            parcel.writeLong(c18437l.f68170h);
            parcel.writeInt(c18437l.f68171i);
            parcel.writeInt(c18437l.f68172j);
            parcel.writeInt(c18437l.f68173k);
        }
    }

    public C18438m(Parcel parcel) {
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(new C18437l(parcel));
        }
        this.f68174a = Collections.unmodifiableList(arrayList);
    }
}
