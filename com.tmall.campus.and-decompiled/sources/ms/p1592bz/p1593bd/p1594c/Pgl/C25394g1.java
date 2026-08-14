package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.os.Process;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.g1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25394g1 {
    /* JADX INFO: renamed from: vf */
    public static boolean m86485vf(String... strArr) {
        try {
            Context contextM86554a = pblw.m86553vf().m86554a();
            for (String str : strArr) {
                if (contextM86554a.checkPermission(str, Process.myPid(), Process.myUid()) != 0) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
