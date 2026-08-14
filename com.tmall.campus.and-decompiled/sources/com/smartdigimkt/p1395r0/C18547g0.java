package com.smartdigimkt.p1395r0;

import com.smartdigimkt.p1315e0.AbstractC17770n0;
import com.smartdigimkt.p1315e0.C17766l0;
import com.smartdigimkt.p1315e0.C17768m0;
import com.smartdigimkt.p1401s0.C18837b;

/* JADX INFO: renamed from: com.smartdigimkt.r0.g0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18547g0 extends AbstractC17770n0 {

    /* JADX INFO: renamed from: e */
    public static final Object f68434e = new Object();

    /* JADX INFO: renamed from: b */
    public final long f68435b;

    /* JADX INFO: renamed from: c */
    public final long f68436c;

    /* JADX INFO: renamed from: d */
    public final Object f68437d;

    public C18547g0(long j, boolean z, Object obj) {
        this.f68435b = j;
        this.f68436c = j;
        this.f68437d = obj;
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17770n0
    /* JADX INFO: renamed from: a */
    public final int mo76702a() {
        return 1;
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17770n0
    /* JADX INFO: renamed from: a */
    public final C17768m0 mo76705a(int i, C17768m0 c17768m0, long j) {
        if (i < 0 || i >= 1) {
            throw new IndexOutOfBoundsException();
        }
        long j2 = this.f68436c;
        c17768m0.f65737a = null;
        c17768m0.f65738b = false;
        c17768m0.f65741e = 0L;
        c17768m0.f65742f = j2;
        c17768m0.f65739c = 0;
        c17768m0.f65740d = 0;
        c17768m0.f65743g = 0L;
        return c17768m0;
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17770n0
    /* JADX INFO: renamed from: b */
    public final int mo76706b() {
        return 1;
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17770n0
    /* JADX INFO: renamed from: a */
    public final C17766l0 mo76704a(int i, C17766l0 c17766l0, boolean z) {
        if (i >= 0 && i < 1) {
            Object obj = z ? f68434e : null;
            long j = this.f68435b;
            c17766l0.getClass();
            C18837b c18837b = C18837b.f68822d;
            c17766l0.f65729a = obj;
            c17766l0.f65730b = 0;
            c17766l0.f65731c = j;
            c17766l0.f65732d = 0L;
            c17766l0.f65733e = c18837b;
            return c17766l0;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17770n0
    /* JADX INFO: renamed from: a */
    public final int mo76703a(Object obj) {
        return f68434e.equals(obj) ? 0 : -1;
    }
}
