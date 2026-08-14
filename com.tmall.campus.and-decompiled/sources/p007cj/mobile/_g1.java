package p007cj.mobile;

import android.graphics.Bitmap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._fr;
import p007cj.mobile._p1;

/* JADX INFO: loaded from: classes.dex */
public final class _g1 {

    /* JADX INFO: renamed from: _a */
    public static final long f1046_a = Runtime.getRuntime().maxMemory();

    /* JADX INFO: renamed from: _b */
    public static final AtomicBoolean f1047_b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _c */
    public static final _p1 f1048_c = new _p1();

    /* JADX INFO: renamed from: _d */
    public static final _p1 f1049_d = new _p1();

    /* JADX INFO: renamed from: _a */
    public static void m697_a() {
        AtomicBoolean atomicBoolean = f1047_b;
        if (atomicBoolean.compareAndSet(false, true)) {
            Runtime runtime = Runtime.getRuntime();
            long jFreeMemory = runtime.freeMemory() + (f1046_a - runtime.totalMemory());
            if (jFreeMemory < 4194304) {
                synchronized (_fr.class) {
                    _fr.m689_a(0L);
                }
            } else if (jFreeMemory < 10485760) {
                synchronized (_fr.class) {
                    _fr.m689_a(Math.max(_fr.f1034_b >> 1, _fr.f1033_a));
                }
            }
            atomicBoolean.set(false);
        }
    }

    /* JADX INFO: renamed from: _b */
    public static void m699_b(_b0 _b0Var) {
        if (_b0Var == null) {
            return;
        }
        synchronized (_fr.class) {
            _fr.C1534_a c1534_a = (_fr.C1534_a) _fr.f1035_c.remove(_b0Var);
            if (c1534_a != null) {
                _fr.f1034_b -= (long) c1534_a.f1037_b;
            }
        }
        _p1 _p1Var = f1048_c;
        synchronized (_p1Var) {
            _p1Var.m1081_a();
            _p1Var.f2330_a.remove(_b0Var);
        }
        _p1 _p1Var2 = f1049_d;
        synchronized (_p1Var2) {
            _p1Var2.m1081_a();
            _p1Var2.f2330_a.remove(_b0Var);
        }
    }

    /* JADX INFO: renamed from: _a */
    public static Bitmap m696_a(_b0 _b0Var) {
        Bitmap bitmap;
        Object obj;
        synchronized (_fr.class) {
            _fr.C1534_a c1534_a = (_fr.C1534_a) _fr.f1035_c.get(_b0Var);
            bitmap = c1534_a != null ? c1534_a.f1036_a : null;
        }
        if (bitmap != null) {
            return bitmap;
        }
        _p1 _p1Var = f1048_c;
        synchronized (_p1Var) {
            _p1Var.m1081_a();
            _p1.C1688_a c1688_a = (_p1.C1688_a) _p1Var.f2330_a.get(_b0Var);
            obj = c1688_a != null ? c1688_a.get() : null;
        }
        return (Bitmap) obj;
    }

    /* JADX INFO: renamed from: _a */
    public static void m698_a(_b0 _b0Var, Bitmap bitmap, boolean z) {
        _p1.C1688_a c1688_a;
        if (z) {
            _p1 _p1Var = f1048_c;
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
            return;
        }
        synchronized (_fr.class) {
            LinkedHashMap linkedHashMap = _fr.f1035_c;
            long j = _bn.f397_c;
            if (bitmap != null && j > 0) {
                LinkedHashMap linkedHashMap2 = _fr.f1035_c;
                if (!linkedHashMap2.containsKey(_b0Var)) {
                    _fr.C1534_a c1534_a = new _fr.C1534_a(bitmap);
                    linkedHashMap2.put(_b0Var, c1534_a);
                    long j2 = _fr.f1034_b + ((long) c1534_a.f1037_b);
                    _fr.f1034_b = j2;
                    if (j2 > j) {
                        _fr.m689_a((j * 9) / 10);
                    }
                }
            }
        }
    }
}
