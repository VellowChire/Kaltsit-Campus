package com.smartdigimkt.p1297b3;

import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17993q;
import com.smartdigimkt.p1440y2.C19229g;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.b3.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C17539f {

    /* JADX INFO: renamed from: b */
    public static volatile C17539f f65114b;

    /* JADX INFO: renamed from: a */
    public C17993q f65115a;

    public C17539f() {
        if (C19229g.m78213f().m78225d() != null) {
            this.f65115a = C17993q.m76996a(C17980d.m76955a(C19229g.m78213f().m78225d()));
        }
        new ConcurrentHashMap(3);
    }

    /* JADX INFO: renamed from: a */
    public static C17539f m76507a() {
        if (f65114b == null) {
            synchronized (C17539f.class) {
                try {
                    if (f65114b == null) {
                        f65114b = new C17539f();
                    }
                } finally {
                }
            }
        }
        return f65114b;
    }
}
