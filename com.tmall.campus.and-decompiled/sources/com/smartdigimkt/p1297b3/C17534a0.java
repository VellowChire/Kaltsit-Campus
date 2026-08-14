package com.smartdigimkt.p1297b3;

import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17993q;
import com.smartdigimkt.p1331g3.C17994r;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.b3.a0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17534a0 {

    /* JADX INFO: renamed from: g */
    public static volatile C17534a0 f65097g;

    /* JADX INFO: renamed from: b */
    public final C17994r f65099b;

    /* JADX INFO: renamed from: c */
    public final HashMap f65100c;

    /* JADX INFO: renamed from: e */
    public long f65102e;

    /* JADX INFO: renamed from: a */
    public final String f65098a = C17534a0.class.getSimpleName();

    /* JADX INFO: renamed from: d */
    public volatile boolean f65101d = false;

    /* JADX INFO: renamed from: f */
    public long f65103f = 0;

    public C17534a0() {
        this.f65102e = 209715200L;
        C17980d c17980dM76955a = C17980d.m76955a(C19229g.m78213f().m78225d());
        if (C17994r.f66556b == null) {
            synchronized (C17993q.class) {
                try {
                    if (C17994r.f66556b == null) {
                        C17994r.f66556b = new C17994r(c17980dM76955a);
                    }
                } finally {
                }
            }
        }
        this.f65099b = C17994r.f66556b;
        this.f65100c = new HashMap();
        C18479n.m77464a().getClass();
        this.f65102e = C18479n.m77463a(4);
    }

    /* JADX INFO: renamed from: a */
    public static C17534a0 m76505a() {
        if (f65097g == null) {
            synchronized (C17534a0.class) {
                try {
                    if (f65097g == null) {
                        f65097g = new C17534a0();
                    }
                } finally {
                }
            }
        }
        return f65097g;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m76506a(String str) {
        if (this.f65100c.containsKey(str) && this.f65100c.get(str) != null) {
            return ((Integer) this.f65100c.get(str)).intValue();
        }
        C17556w c17556wM76998a = this.f65099b.m76998a(str);
        if (c17556wM76998a == null || c17556wM76998a.f65154c <= 0) {
            return 0;
        }
        File file = new File(c17556wM76998a.f65153b);
        if (file.exists() && file.length() >= c17556wM76998a.f65156e) {
            this.f65100c.put(str, Integer.valueOf(c17556wM76998a.f65154c));
            this.f65099b.m77001c(str);
            return c17556wM76998a.f65154c;
        }
        C19202e.m78157a().m78163a(new RunnableC17558y(this, c17556wM76998a), 0L, 2);
        return 0;
    }
}
