package com.smartdigimkt.p1330g2;

import com.smartdigimkt.p1396r1.C18594c5;

/* JADX INFO: renamed from: com.smartdigimkt.g2.p */
/* JADX INFO: loaded from: classes6.dex */
public final class C17966p implements Comparable {

    /* JADX INFO: renamed from: a */
    public final int f66493a;

    /* JADX INFO: renamed from: b */
    public final C18594c5 f66494b;

    public C17966p(int i, C18594c5 c18594c5) {
        this.f66493a = i;
        this.f66494b = c18594c5;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        if (obj instanceof C17966p) {
            return this.f66493a - ((C17966p) obj).f66493a;
        }
        return 0;
    }
}
