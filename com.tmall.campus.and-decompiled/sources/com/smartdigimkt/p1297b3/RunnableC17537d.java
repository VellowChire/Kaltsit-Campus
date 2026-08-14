package com.smartdigimkt.p1297b3;

import com.anythink.core.common.p119f.C4591p;
import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17993q;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1440y2.C19229g;

/* JADX INFO: renamed from: com.smartdigimkt.b3.d */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17537d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17539f f65110a;

    public RunnableC17537d(C17539f c17539f) {
        this.f65110a = c17539f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17539f c17539f = this.f65110a;
        if (c17539f.f65115a == null) {
            c17539f.f65115a = C17993q.m76996a(C17980d.m76955a(C19229g.m78213f().m78225d()));
        }
        C17993q c17993q = this.f65110a.f65115a;
        synchronized (c17993q) {
            try {
                c17993q.m76954b().delete(C4591p.a.f12159a, "out_date_timestamp < ? ", new String[]{String.valueOf(System.currentTimeMillis())});
            } catch (Throwable th) {
                AbstractC19029h.m77935a("Error_SQL_DELETE", th.getMessage(), C19229g.m78213f().m78227g(), "");
            }
        }
    }
}
