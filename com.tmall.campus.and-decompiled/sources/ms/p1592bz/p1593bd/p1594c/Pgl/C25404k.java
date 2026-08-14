package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.content.pm.Signature;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.k */
/* JADX INFO: loaded from: classes8.dex */
final class C25404k extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        Context contextM86554a = pblw.m86553vf().m86554a();
        Signature[] signatureArr = contextM86554a.getPackageManager().getPackageInfo(contextM86554a.getPackageName(), 64).signatures;
        if (signatureArr == null || signatureArr.length <= 0) {
            return null;
        }
        return signatureArr[0].toByteArray();
    }
}
