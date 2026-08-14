package com.smartdigimkt.p1352k0;

import com.smartdigimkt.p1420v0.AbstractC19100t;

/* JADX INFO: renamed from: com.smartdigimkt.k0.v */
/* JADX INFO: loaded from: classes6.dex */
public final class C18141v {

    /* JADX INFO: renamed from: a */
    public final C18138s f67415a;

    /* JADX INFO: renamed from: b */
    public final int f67416b;

    /* JADX INFO: renamed from: c */
    public final long[] f67417c;

    /* JADX INFO: renamed from: d */
    public final int[] f67418d;

    /* JADX INFO: renamed from: e */
    public final int f67419e;

    /* JADX INFO: renamed from: f */
    public final long[] f67420f;

    /* JADX INFO: renamed from: g */
    public final int[] f67421g;

    /* JADX INFO: renamed from: h */
    public final long f67422h;

    public C18141v(C18138s c18138s, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        if (iArr.length != jArr2.length) {
            throw new IllegalArgumentException();
        }
        if (jArr.length != jArr2.length) {
            throw new IllegalArgumentException();
        }
        if (iArr2.length != jArr2.length) {
            throw new IllegalArgumentException();
        }
        this.f67415a = c18138s;
        this.f67417c = jArr;
        this.f67418d = iArr;
        this.f67419e = i;
        this.f67420f = jArr2;
        this.f67421g = iArr2;
        this.f67422h = j;
        this.f67416b = jArr.length;
    }

    /* JADX INFO: renamed from: a */
    public final int m77234a(long j) {
        for (int iM78037a = AbstractC19100t.m78037a(this.f67420f, j, true, false); iM78037a < this.f67420f.length; iM78037a++) {
            if ((this.f67421g[iM78037a] & 1) != 0) {
                return iM78037a;
            }
        }
        return -1;
    }
}
