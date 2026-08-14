package p007cj.mobile;

import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p007cj.mobile._p1;

/* JADX INFO: loaded from: classes.dex */
public final class _fr {

    /* JADX INFO: renamed from: _a */
    public static final long f1033_a = Runtime.getRuntime().maxMemory() / 64;

    /* JADX INFO: renamed from: _b */
    public static long f1034_b = 0;

    /* JADX INFO: renamed from: _c */
    public static final LinkedHashMap f1035_c = new LinkedHashMap(16, 0.75f, true);

    /* JADX INFO: renamed from: cj.mobile._fr$_a */
    public static class C1534_a {

        /* JADX INFO: renamed from: _a */
        public final Bitmap f1036_a;

        /* JADX INFO: renamed from: _b */
        public final int f1037_b;

        public C1534_a(Bitmap bitmap) {
            this.f1036_a = bitmap;
            this.f1037_b = _ov.m1065_a(bitmap);
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m689_a(long j) {
        _p1.C1688_a c1688_a;
        Iterator it = f1035_c.entrySet().iterator();
        while (it.hasNext() && f1034_b > j) {
            Map.Entry entry = (Map.Entry) it.next();
            C1534_a c1534_a = (C1534_a) entry.getValue();
            _p1 _p1Var = _g1.f1048_c;
            _b0 _b0Var = (_b0) entry.getKey();
            Bitmap bitmap = c1534_a.f1036_a;
            synchronized (_p1Var) {
                try {
                    _p1Var.m1081_a();
                    if (bitmap != null && ((c1688_a = (_p1.C1688_a) _p1Var.f2330_a.get(_b0Var)) == null || c1688_a.get() != bitmap)) {
                        _p1Var.f2330_a.put(_b0Var, new _p1.C1688_a(_b0Var, bitmap, _p1Var.f2331_b));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            it.remove();
            f1034_b -= (long) c1534_a.f1037_b;
        }
    }
}
