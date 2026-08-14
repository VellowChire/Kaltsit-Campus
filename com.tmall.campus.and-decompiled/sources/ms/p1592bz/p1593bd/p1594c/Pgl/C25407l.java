package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.telephony.TelephonyManager;
import com.volcengine.mobsecBiz.matrix.pgla;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.l */
/* JADX INFO: loaded from: classes8.dex */
final class C25407l extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        Boolean bool = Boolean.FALSE;
        TelephonyManager telephonyManager = (TelephonyManager) pblw.m86553vf().m86554a().getApplicationContext().getSystemService((String) pgla.m83695a(16777217, 0, 0L, "86bdca", new byte[]{57, 60, 30, 30, 89}));
        return (telephonyManager == null || telephonyManager.getSimState() != 5) ? bool : Boolean.TRUE;
    }
}
