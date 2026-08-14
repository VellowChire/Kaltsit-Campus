package com.anythink.core.common.p202v;

import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4657cb;

/* JADX INFO: renamed from: com.anythink.core.common.v.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5197k {
    /* JADX INFO: renamed from: a */
    public static int m14479a(C4652bx c4652bx, C4652bx c4652bx2) {
        if (c4652bx2 == null) {
            return -1;
        }
        if (c4652bx == null) {
            return 1;
        }
        return m14477a(c4652bx.m9612Y(), C5201o.m14603a(c4652bx), c4652bx2.m9612Y(), C5201o.m14603a(c4652bx2));
    }

    /* JADX INFO: renamed from: b */
    public static int m14481b(C4652bx c4652bx, C4652bx c4652bx2) {
        if (c4652bx2 == null) {
            return -1;
        }
        if (c4652bx == null) {
            return 1;
        }
        return m14477a(c4652bx.m9612Y(), C5201o.m14628c(c4652bx), c4652bx2.m9612Y(), C5201o.m14628c(c4652bx2));
    }

    /* JADX INFO: renamed from: a */
    public static int m14478a(C4605ad c4605ad, C4605ad c4605ad2) {
        if (c4605ad2 == null) {
            return -1;
        }
        return m14477a(c4605ad, c4605ad.getSortPrice(), c4605ad2, c4605ad2.getSortPrice());
    }

    /* JADX INFO: renamed from: a */
    public static int m14480a(C4657cb.a aVar, C4657cb.a aVar2) {
        if (aVar2 == null) {
            return -1;
        }
        if (aVar == null) {
            return 1;
        }
        return m14477a(aVar.f13163j, aVar.f13157d, aVar2.f13163j, aVar2.f13157d);
    }

    /* JADX INFO: renamed from: a */
    private static int m14477a(C4605ad c4605ad, double d, C4605ad c4605ad2, double d2) {
        int iM8881v;
        int iM8878s;
        int iM8881v2;
        int iM8878s2;
        if (c4605ad == null || !c4605ad.m8877r()) {
            iM8881v = 0;
            iM8878s = 0;
        } else {
            iM8878s = c4605ad.m8878s();
            iM8881v = c4605ad.m8881v();
        }
        if (c4605ad2 == null || !c4605ad2.m8877r()) {
            iM8881v2 = 0;
            iM8878s2 = 0;
        } else {
            iM8878s2 = c4605ad2.m8878s();
            iM8881v2 = c4605ad2.m8881v();
        }
        if (iM8878s == 0 || iM8878s2 == 0) {
            if (iM8878s > 0) {
                return -1;
            }
            if (iM8878s2 > 0) {
                return 1;
            }
            if (d > d2) {
                return -1;
            }
            return d == d2 ? 0 : 1;
        }
        if (iM8878s != iM8878s2) {
            return -(iM8878s - iM8878s2);
        }
        if (iM8878s == 3) {
            return iM8881v - iM8881v2;
        }
        if (d > d2) {
            return -1;
        }
        return d == d2 ? 0 : 1;
    }
}
