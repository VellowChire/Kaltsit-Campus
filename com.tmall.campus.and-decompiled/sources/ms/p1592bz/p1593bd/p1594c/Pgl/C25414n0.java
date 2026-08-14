package ms.p1592bz.p1593bd.p1594c.Pgl;

import com.volcengine.mobsecBiz.matrix.pgla;
import java.util.TimeZone;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.n0 */
/* JADX INFO: loaded from: classes8.dex */
final class C25414n0 extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        String id;
        int rawOffset;
        TimeZone timeZone;
        try {
            timeZone = TimeZone.getDefault();
            id = timeZone.getID();
        } catch (Throwable unused) {
            id = null;
        }
        try {
            rawOffset = ((timeZone.getRawOffset() / 60) / 60) / 1000;
        } catch (Throwable unused2) {
            rawOffset = 0;
        }
        return id + ((String) pgla.m83695a(16777217, 0, 0L, "62dc3d", new byte[]{107})) + rawOffset;
    }
}
