package com.smartdigimkt.p1315e0;

import android.util.Pair;

/* JADX INFO: renamed from: com.smartdigimkt.e0.n0 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17770n0 {

    /* JADX INFO: renamed from: a */
    public static final C17764k0 f65748a = new C17764k0();

    /* JADX INFO: renamed from: a */
    public abstract int mo76702a();

    /* JADX INFO: renamed from: a */
    public abstract int mo76703a(Object obj);

    /* JADX INFO: renamed from: a */
    public abstract C17766l0 mo76704a(int i, C17766l0 c17766l0, boolean z);

    /* JADX INFO: renamed from: a */
    public final C17768m0 m76712a(int i, C17768m0 c17768m0) {
        return mo76705a(i, c17768m0, 0L);
    }

    /* JADX INFO: renamed from: a */
    public abstract C17768m0 mo76705a(int i, C17768m0 c17768m0, long j);

    /* JADX INFO: renamed from: b */
    public abstract int mo76706b();

    /* JADX INFO: renamed from: c */
    public final boolean m76713c() {
        return mo76706b() == 0;
    }

    /* JADX INFO: renamed from: a */
    public final Pair m76711a(C17768m0 c17768m0, C17766l0 c17766l0, int i, long j, long j2) {
        int iMo76706b = mo76706b();
        if (i < 0 || i >= iMo76706b) {
            throw new IndexOutOfBoundsException();
        }
        mo76705a(i, c17768m0, j2);
        if (j == -9223372036854775807L) {
            j = c17768m0.f65741e;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = c17768m0.f65739c;
        long j3 = c17768m0.f65743g + j;
        long j4 = mo76704a(i2, c17766l0, false).f65731c;
        while (j4 != -9223372036854775807L && j3 >= j4 && i2 < c17768m0.f65740d) {
            j3 -= j4;
            i2++;
            j4 = mo76704a(i2, c17766l0, false).f65731c;
        }
        return Pair.create(Integer.valueOf(i2), Long.valueOf(j3));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m76710a(int i, C17766l0 c17766l0, C17768m0 c17768m0, int i2, boolean z) {
        int i3 = mo76704a(i, c17766l0, false).f65730b;
        if (mo76705a(i3, c17768m0, 0L).f65740d != i) {
            return i + 1;
        }
        if (i2 == 0) {
            if (i3 == (m76713c() ? -1 : mo76706b() - 1)) {
                i3 = -1;
            }
        } else if (i2 != 1) {
            if (i2 == 2) {
                if (i3 == (m76713c() ? -1 : mo76706b() - 1)) {
                    i3 = m76713c() ? -1 : 0;
                } else {
                    i3++;
                }
            } else {
                throw new IllegalStateException();
            }
        }
        if (i3 == -1) {
            return -1;
        }
        return mo76705a(i3, c17768m0, 0L).f65739c;
    }
}
