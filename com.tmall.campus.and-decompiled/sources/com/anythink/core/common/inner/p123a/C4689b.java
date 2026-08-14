package com.anythink.core.common.inner.p123a;

import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p202v.C5200n;
import com.anythink.core.common.res.C5094d;

/* JADX INFO: renamed from: com.anythink.core.common.inner.a.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4689b {

    /* JADX INFO: renamed from: a */
    public static final String f13809a = "b";

    /* JADX INFO: renamed from: b */
    private static volatile C4689b f13810b;

    private C4689b() {
    }

    /* JADX INFO: renamed from: a */
    public static C4689b m10858a() {
        if (f13810b == null) {
            synchronized (C4689b.class) {
                try {
                    if (f13810b == null) {
                        f13810b = new C4689b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f13810b;
    }

    /* JADX INFO: renamed from: a */
    public static String m10859a(String str) {
        return C5094d.m13569a(C4569s.m8182b().m8317g()).m13583b(2, C5200n.m14597a(str));
    }
}
