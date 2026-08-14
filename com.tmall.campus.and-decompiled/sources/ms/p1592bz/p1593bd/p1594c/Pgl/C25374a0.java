package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.a0 */
/* JADX INFO: loaded from: classes8.dex */
final class C25374a0 extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        Boolean bool = Boolean.FALSE;
        try {
            Context contextM86554a = pblw.m86553vf().m86554a();
            if (contextM86554a != null) {
                return Boolean.valueOf((contextM86554a.getApplicationInfo() == null || (contextM86554a.getApplicationInfo().flags & 2) == 0) ? false : true);
            }
            return bool;
        } catch (Throwable unused) {
            return bool;
        }
    }
}
