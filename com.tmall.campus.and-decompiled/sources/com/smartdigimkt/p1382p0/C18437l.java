package com.smartdigimkt.p1382p0;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.p0.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C18437l {

    /* JADX INFO: renamed from: a */
    public final long f68163a;

    /* JADX INFO: renamed from: b */
    public final boolean f68164b;

    /* JADX INFO: renamed from: c */
    public final boolean f68165c;

    /* JADX INFO: renamed from: d */
    public final boolean f68166d;

    /* JADX INFO: renamed from: e */
    public final long f68167e;

    /* JADX INFO: renamed from: f */
    public final List f68168f;

    /* JADX INFO: renamed from: g */
    public final boolean f68169g;

    /* JADX INFO: renamed from: h */
    public final long f68170h;

    /* JADX INFO: renamed from: i */
    public final int f68171i;

    /* JADX INFO: renamed from: j */
    public final int f68172j;

    /* JADX INFO: renamed from: k */
    public final int f68173k;

    public C18437l(long j, boolean z, boolean z2, boolean z3, ArrayList arrayList, long j2, boolean z4, long j3, int i, int i2, int i3) {
        this.f68163a = j;
        this.f68164b = z;
        this.f68165c = z2;
        this.f68166d = z3;
        this.f68168f = Collections.unmodifiableList(arrayList);
        this.f68167e = j2;
        this.f68169g = z4;
        this.f68170h = j3;
        this.f68171i = i;
        this.f68172j = i2;
        this.f68173k = i3;
    }

    public C18437l(Parcel parcel) {
        this.f68163a = parcel.readLong();
        this.f68164b = parcel.readByte() == 1;
        this.f68165c = parcel.readByte() == 1;
        this.f68166d = parcel.readByte() == 1;
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(new C18436k(parcel.readInt(), parcel.readLong()));
        }
        this.f68168f = Collections.unmodifiableList(arrayList);
        this.f68167e = parcel.readLong();
        this.f68169g = parcel.readByte() == 1;
        this.f68170h = parcel.readLong();
        this.f68171i = parcel.readInt();
        this.f68172j = parcel.readInt();
        this.f68173k = parcel.readInt();
    }
}
