package com.smartdigimkt.p1440y2;

import android.content.Context;
import com.smartdigimkt.p1308d0.C17631d;
import com.smartdigimkt.p1417u3.C19033l;
import com.smartdigimkt.p1417u3.C19040s;
import com.smartdigimkt.p1417u3.RunnableC19032k;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1437y.C19209d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.y2.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19227e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f70850a;

    public RunnableC19227e(Context context) {
        this.f70850a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC19247k.m78341g(this.f70850a)) {
            C19040s.m77953a().m77955b();
            C19209d c19209dM78170a = C19209d.m78170a();
            synchronized (c19209dM78170a) {
                try {
                    c19209dM78170a.m78173b();
                    List<C17631d> listSynchronizedList = c19209dM78170a.f70800b != null ? Collections.synchronizedList(new ArrayList(c19209dM78170a.f70800b)) : null;
                    if (listSynchronizedList != null && listSynchronizedList.size() > 0) {
                        for (C17631d c17631d : listSynchronizedList) {
                            c17631d.getClass();
                            c19209dM78170a.m78172a(c17631d, true);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            C19033l c19033lM77944a = C19033l.m77944a();
            if (c19033lM77944a.f70205f != null && C19229g.m78213f().f70870e && AbstractC19247k.m78341g(c19033lM77944a.f70205f)) {
                C19202e.m78157a().m78163a(new RunnableC19032k(c19033lM77944a), 0L, 13);
            }
        }
    }
}
