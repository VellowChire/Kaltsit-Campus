package com.anythink.core.p102a;

import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.p215e.C5273l;

/* JADX INFO: renamed from: com.anythink.core.a.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4442d {

    /* JADX INFO: renamed from: a */
    private static C4442d f10344a;

    /* JADX INFO: renamed from: b */
    private final String f10345b = "pacing_";

    /* JADX INFO: renamed from: b */
    private static void m7371b() {
    }

    /* JADX INFO: renamed from: c */
    private static void m7372c() {
    }

    /* JADX INFO: renamed from: a */
    public static C4442d m7370a() {
        if (f10344a == null) {
            f10344a = new C4442d();
        }
        return f10344a;
    }

    /* JADX INFO: renamed from: a */
    public static int m7369a(String str, C5273l c5273l) {
        if (c5273l == null) {
            return 3;
        }
        int iM7333a = C4440b.m7315a(C4569s.m8182b().m8317g()).m7333a(str, String.valueOf(c5273l.m15668ao()), c5273l.m15675av());
        if (iM7333a != C4440b.f10309n) {
            return iM7333a;
        }
        if (!C4569s.m8182b().m8348x()) {
            if (c5273l.m15675av() == -1) {
                return C4440b.f10309n;
            }
            long jM14312b = C5173ad.m14312b(C4569s.m8182b().m8317g(), C4570t.b.f11855a, "pacing_".concat(String.valueOf(str)), 0L);
            if (System.currentTimeMillis() - jM14312b < 0) {
                return C4440b.f10309n;
            }
            if (System.currentTimeMillis() - jM14312b < c5273l.m15675av()) {
                return 3;
            }
        }
        return C4440b.f10309n;
    }

    /* JADX INFO: renamed from: a */
    public static int m7368a(String str, C4652bx c4652bx) {
        if (c4652bx == null) {
            return 3;
        }
        int iM7335a = C4440b.m7315a(C4569s.m8182b().m8317g()).m7335a(String.valueOf(c4652bx.m9795n()), c4652bx.m9576G(), String.valueOf(c4652bx.m9726bn()), c4652bx.m9574F());
        if (iM7335a != C4440b.f10309n) {
            return iM7335a;
        }
        if (!C4569s.m8182b().m8348x()) {
            if (c4652bx.m9574F() == -1) {
                return C4440b.f10309n;
            }
            long jM14312b = C5173ad.m14312b(C4569s.m8182b().m8317g(), C4570t.b.f11855a, "pacing_" + str + "_" + c4652bx.m9576G(), 0L);
            if (System.currentTimeMillis() - jM14312b < 0) {
                c4652bx.m9576G();
                return C4440b.f10309n;
            }
            if (System.currentTimeMillis() - jM14312b < c4652bx.m9574F()) {
                return 3;
            }
        }
        return C4440b.f10309n;
    }
}
