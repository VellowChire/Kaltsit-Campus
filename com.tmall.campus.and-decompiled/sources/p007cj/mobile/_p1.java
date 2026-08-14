package p007cj.mobile;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class _p1 {

    /* JADX INFO: renamed from: _a */
    public final HashMap f2330_a = new HashMap();

    /* JADX INFO: renamed from: _b */
    public final ReferenceQueue<Object> f2331_b = new ReferenceQueue<>();

    /* JADX INFO: renamed from: cj.mobile._p1$_a */
    public static class C1688_a extends WeakReference<Object> {

        /* JADX INFO: renamed from: _a */
        public final _b0 f2332_a;

        public C1688_a(_b0 _b0Var, Object obj, ReferenceQueue<Object> referenceQueue) {
            super(obj, referenceQueue);
            this.f2332_a = _b0Var;
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m1081_a() {
        C1688_a c1688_a = (C1688_a) this.f2331_b.poll();
        while (c1688_a != null) {
            C1688_a c1688_a2 = (C1688_a) this.f2330_a.get(c1688_a.f2332_a);
            if (c1688_a2 != null && c1688_a2.get() == null) {
                this.f2330_a.remove(c1688_a.f2332_a);
            }
            c1688_a = (C1688_a) this.f2331_b.poll();
        }
    }
}
