package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.content.SharedPreferences;
import com.byazt.p545nl.C9151a;
import com.volcengine.mobsecBiz.matrix.pgla;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.r */
/* JADX INFO: loaded from: classes8.dex */
final class C25425r extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        Context contextM86554a = pblw.m86553vf().m86554a();
        String[] strArrSplit = str.split((String) pgla.m83695a(16777217, 0, 0L, "a1f8c7", new byte[]{76, 47}));
        String str2 = strArrSplit[0];
        String str3 = strArrSplit[1];
        SharedPreferences.Editor editorEdit = C9151a.m42942a(contextM86554a, str2, 0).edit();
        editorEdit.putString(str3, (String) obj);
        editorEdit.commit();
        return null;
    }
}
