package com.volcengine.mobsecBiz.metasec.p1585ml;

import android.content.Context;
import com.volcengine.mobsecBiz.matrix.pgla;
import ms.p1592bz.p1593bd.p1594c.Pgl.C25420p0;
import ms.p1592bz.p1593bd.p1594c.Pgl.C25423q0;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: loaded from: classes8.dex */
public final class PglMSManagerUtils {
    private PglMSManagerUtils() {
    }

    public static synchronized PglMSManager get(String str) {
        C25420p0 c25420p0M86570a;
        c25420p0M86570a = C25423q0.m86570a(str);
        return c25420p0M86570a != null ? new PglMSManager(c25420p0M86570a) : null;
    }

    public static synchronized boolean init(Context context, PglMSConfig pglMSConfig) {
        return C25423q0.m86574vf(context, pglMSConfig.m83697a());
    }

    public static synchronized void initToken(String str) {
        C25423q0.m86573vf(str);
    }

    public static void pause() {
        int i = C25423q0.f78412vf;
        int i2 = pblz.f78404vf;
        pgla.m83695a(67108868, 0, 0L, null, null);
    }

    public static void resume() {
        int i = C25423q0.f78412vf;
        int i2 = pblz.f78404vf;
        pgla.m83695a(67108869, 0, 0L, null, null);
    }

    public static String versionInfo() {
        int i = C25423q0.f78412vf;
        int i2 = pblz.f78404vf;
        return (String) pgla.m83695a(67108867, 0, 0L, null, null);
    }
}
