package com.smartdigimkt.p1315e0;

import com.smartdigimkt.p1401s0.C18837b;

/* JADX INFO: renamed from: com.smartdigimkt.e0.l0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17766l0 {

    /* JADX INFO: renamed from: a */
    public Object f65729a;

    /* JADX INFO: renamed from: b */
    public int f65730b;

    /* JADX INFO: renamed from: c */
    public long f65731c;

    /* JADX INFO: renamed from: d */
    public long f65732d;

    /* JADX INFO: renamed from: e */
    public C18837b f65733e;

    /* JADX INFO: renamed from: a */
    public final int m76707a(long j) {
        C18837b c18837b = this.f65733e;
        int i = 0;
        while (true) {
            long[] jArr = c18837b.f68824b;
            if (i >= jArr.length) {
                break;
            }
            long j2 = jArr[i];
            if (j2 == Long.MIN_VALUE) {
                break;
            }
            if (j < j2) {
                c18837b.f68825c[i].getClass();
                break;
            }
            i++;
        }
        if (i < c18837b.f68824b.length) {
            return i;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public final int m76708b(long j) {
        C18837b c18837b = this.f65733e;
        int length = c18837b.f68824b.length - 1;
        while (length >= 0) {
            long j2 = c18837b.f68824b[length];
            if (j2 != Long.MIN_VALUE && j2 <= j) {
                break;
            }
            length--;
        }
        if (length < 0) {
            return -1;
        }
        c18837b.f68825c[length].getClass();
        return length;
    }
}
