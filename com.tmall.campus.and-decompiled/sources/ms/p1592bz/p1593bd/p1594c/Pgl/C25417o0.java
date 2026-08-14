package ms.p1592bz.p1593bd.p1594c.Pgl;

import com.volcengine.mobsecBiz.matrix.pgla;
import java.util.Locale;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.o0 */
/* JADX INFO: loaded from: classes8.dex */
final class C25417o0 extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        String str2;
        try {
            Locale locale = pblw.m86553vf().m86554a().getResources().getConfiguration().locale;
            str2 = locale.getLanguage() + ((String) pgla.m83695a(16777217, 0, 0L, "f131b6", new byte[]{72})) + locale.getCountry();
        } catch (Throwable unused) {
            str2 = null;
        }
        return C25439v1.m86599vf(str2);
    }
}
