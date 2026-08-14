package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.content.Intent;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.s */
/* JADX INFO: loaded from: classes8.dex */
final class C25428s extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        Context contextM86554a = pblw.m86553vf().m86554a();
        String[] strArr = (String[]) obj;
        if (contextM86554a == null || str == null || strArr == null || strArr.length % 2 != 0) {
            return null;
        }
        Intent intent = new Intent(str);
        intent.setPackage(contextM86554a.getPackageName());
        for (int i = 0; i < strArr.length; i += 2) {
            intent.putExtra(strArr[i], strArr[i + 1]);
        }
        contextM86554a.sendBroadcast(intent);
        return null;
    }
}
