package ms.p1592bz.p1593bd.p1594c.Pgl;

import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.byazt.p545nl.C9151a;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.io.File;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.a */
/* JADX INFO: loaded from: classes8.dex */
final class C25373a extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        File file = new File(C9151a.m42946vf(pblw.m86553vf().m86554a()), (String) pgla.m83695a(16777217, 0, 0L, "80778f", new byte[]{103, InterfaceC5106c.f17082c, 87, 71, 6, 101, 58}));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }
}
