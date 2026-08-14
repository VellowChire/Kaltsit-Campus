package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.v */
/* JADX INFO: loaded from: classes8.dex */
final class C25437v extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        Context contextM86554a = pblw.m86553vf().m86554a();
        ApplicationInfo applicationInfo = contextM86554a.getPackageManager().getApplicationInfo(contextM86554a.getPackageName(), 0);
        String str2 = applicationInfo.sourceDir;
        return str2 == null ? applicationInfo.publicSourceDir : str2;
    }
}
