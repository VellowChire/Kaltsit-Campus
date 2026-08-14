package com.anythink.core.common.p115b;

import android.util.Pair;
import com.anythink.core.p215e.C5273l;

/* JADX INFO: renamed from: com.anythink.core.common.b.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4541e {

    /* JADX INFO: renamed from: a */
    public static final String f11120a = "e";

    /* JADX INFO: renamed from: a */
    public static int m7974a(C5273l c5273l, int i) {
        int iM7959a;
        C4539c c4539cM7976a = m7976a(c5273l);
        return (c4539cM7976a == null || (iM7959a = c4539cM7976a.m7959a()) <= 0) ? i : iM7959a;
    }

    /* JADX INFO: renamed from: a */
    public static Pair<Boolean, Long> m7975a(C5273l c5273l, boolean z) {
        long jM7960b;
        C4539c c4539cM8007a = C4542f.m7982a().m8007a(c5273l);
        if (c4539cM8007a != null) {
            jM7960b = c4539cM8007a.m7960b();
            if (jM7960b == -1) {
                z = false;
            }
        } else {
            jM7960b = 0;
        }
        return new Pair<>(Boolean.valueOf(z), Long.valueOf(jM7960b));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m7978b(C5273l c5273l, boolean z) {
        C4539c c4539cM7976a = m7976a(c5273l);
        if (c4539cM7976a == null || c4539cM7976a.m7961c() != 2) {
            return z;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m7979c(C5273l c5273l, boolean z) {
        C4539c c4539cM7976a = m7976a(c5273l);
        if (c4539cM7976a == null || c4539cM7976a.m7966h() != 2) {
            return z;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static int m7973a() {
        C4542f.m7982a();
        if (!C4542f.m7986b()) {
            return 3;
        }
        C4537a c4537aM7990d = C4542f.m7990d();
        int iM7941b = c4537aM7990d != null ? c4537aM7990d.m7941b() : 0;
        if (iM7941b > 0) {
            return iM7941b;
        }
        return 3;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m7977b() {
        C4537a c4537aM7990d;
        if (C4542f.m7982a().m8010e()) {
            return true;
        }
        return C4542f.m7986b() && (c4537aM7990d = C4542f.m7990d()) != null && c4537aM7990d.m7942c() == 2;
    }

    /* JADX INFO: renamed from: a */
    private static C4539c m7976a(C5273l c5273l) {
        C4540d c4540dM8009b;
        C4542f c4542fM7982a = C4542f.m7982a();
        if (C4542f.m7986b() && (c4540dM8009b = c4542fM7982a.m8009b(c5273l)) != null) {
            return c4540dM8009b.m7972b();
        }
        return null;
    }
}
