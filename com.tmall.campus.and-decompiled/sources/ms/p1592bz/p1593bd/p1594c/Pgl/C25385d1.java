package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.os.Build;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblk;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.d1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25385d1 {

    /* JADX INFO: renamed from: a */
    public static String f78315a = null;

    /* JADX INFO: renamed from: t */
    private static volatile C25385d1 f78316t = null;

    /* JADX INFO: renamed from: vf */
    public static volatile boolean f78317vf = true;

    /* JADX INFO: renamed from: dt */
    private pblk f78318dt;

    /* JADX INFO: renamed from: i */
    private String f78319i = null;

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.d1$pgla */
    public class pgla implements pblk.pblb {
        public pgla() {
        }

        @Override // ms.bz.bd.c.Pgl.pblk.pblb
        /* JADX INFO: renamed from: vf */
        public final void mo86481vf(String str) {
            C25385d1.this.f78319i = str;
        }
    }

    private C25385d1(Context context) {
        try {
            this.f78318dt = new pblk(new pgla());
            if (!f78317vf || Build.VERSION.SDK_INT > 32) {
                return;
            }
            this.f78318dt.m86540vf(context);
        } catch (Throwable unused) {
            com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "60714a", new byte[]{40, 39, 71});
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C25385d1 m86478vf(Context context) {
        if (f78316t == null) {
            synchronized (C25385d1.class) {
                try {
                    if (f78316t == null) {
                        f78316t = new C25385d1(context);
                    }
                } finally {
                }
            }
        }
        return f78316t;
    }

    /* JADX INFO: renamed from: vf */
    public final String m86480vf() {
        String str = f78315a;
        return str != null ? str : this.f78319i;
    }
}
