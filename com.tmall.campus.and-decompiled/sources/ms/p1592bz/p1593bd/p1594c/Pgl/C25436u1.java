package ms.p1592bz.p1593bd.p1594c.Pgl;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.u1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25436u1 {

    /* JADX INFO: renamed from: vf */
    private static volatile C25436u1 f78434vf;

    /* JADX INFO: renamed from: a */
    private Throwable f78435a = null;

    private C25436u1() {
    }

    /* JADX INFO: renamed from: vf */
    public static C25436u1 m86597vf() {
        if (f78434vf == null) {
            synchronized (C25436u1.class) {
                try {
                    if (f78434vf == null) {
                        f78434vf = new C25436u1();
                    }
                } finally {
                }
            }
        }
        return f78434vf;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized Throwable m86598a() {
        return this.f78435a;
    }
}
