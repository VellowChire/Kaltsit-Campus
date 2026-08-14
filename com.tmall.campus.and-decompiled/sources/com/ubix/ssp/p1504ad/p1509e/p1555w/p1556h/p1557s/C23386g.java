package com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1557s;

import java.io.File;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.s.g */
/* JADX INFO: loaded from: classes7.dex */
public class C23386g extends AbstractC23384e {

    /* JADX INFO: renamed from: b */
    private final long f73256b;

    public C23386g(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("Max size must be positive number!");
        }
        this.f73256b = j;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1557s.AbstractC23384e
    /* JADX INFO: renamed from: a */
    public boolean mo80499a(File file, long j, int i) {
        return j <= this.f73256b;
    }
}
