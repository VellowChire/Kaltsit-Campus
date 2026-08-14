package com.smartdigimkt.p1382p0;

import android.os.Parcel;
import android.os.Parcelable;
import com.smartdigimkt.p1420v0.C19092l;

/* JADX INFO: renamed from: com.smartdigimkt.p0.o */
/* JADX INFO: loaded from: classes6.dex */
public final class C18440o extends AbstractC18428c {
    public static final Parcelable.Creator<C18440o> CREATOR = new C18439n();

    /* JADX INFO: renamed from: a */
    public final long f68175a;

    /* JADX INFO: renamed from: b */
    public final long f68176b;

    public C18440o(int i, long j, long j2) {
        this.f68175a = j;
        this.f68176b = j2;
    }

    /* JADX INFO: renamed from: a */
    public static long m77409a(C19092l c19092l, long j) {
        long jM78016e = c19092l.m78016e();
        if ((128 & jM78016e) != 0) {
            return 8589934591L & ((((jM78016e & 1) << 32) | c19092l.m78017f()) + j);
        }
        return -9223372036854775807L;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f68175a);
        parcel.writeLong(this.f68176b);
    }

    public C18440o(long j, long j2) {
        this.f68175a = j;
        this.f68176b = j2;
    }
}
