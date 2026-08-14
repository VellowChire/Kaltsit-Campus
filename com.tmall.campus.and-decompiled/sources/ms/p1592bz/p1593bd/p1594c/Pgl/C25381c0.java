package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.net.ConnectivityManager;
import com.volcengine.mobsecBiz.matrix.pgla;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.c0 */
/* JADX INFO: loaded from: classes8.dex */
final class C25381c0 extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) pblw.m86553vf().m86554a().getSystemService((String) pgla.m83695a(16777217, 0, 0L, "d8d57a", new byte[]{118, 53, 25, 79, 13, 117, 115, 16, 35, 108, 97, 35}));
            return (String) (connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork()).hasTransport(4) ? pgla.m83695a(16777217, 0, 0L, "325376", new byte[]{115}) : pgla.m83695a(16777217, 0, 0L, "bf5e48", new byte[]{35}));
        } catch (Throwable unused) {
            return (String) pgla.m83695a(16777217, 0, 0L, "703b36", new byte[]{118});
        }
    }
}
