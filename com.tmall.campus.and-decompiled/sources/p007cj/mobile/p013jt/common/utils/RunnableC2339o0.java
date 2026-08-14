package p007cj.mobile.p013jt.common.utils;

import java.util.HashMap;
import java.util.Map;
import p007cj.mobile.p013jt.common.cryptor.C2145a;
import p007cj.mobile.p013jt.common.net.C2173e;
import p007cj.mobile.p013jt.common.net.C2181m;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2339o0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f3315a;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f3317c;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f3316b = 1;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Map f3318d = null;

    public RunnableC2339o0(int i, String str) {
        this.f3315a = str;
        this.f3317c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        if (!C2310e1.m1476a(this.f3315a)) {
            map.put("reqId", this.f3315a);
        }
        map.put("clientTime", String.valueOf(System.currentTimeMillis() / 1000));
        if (this.f3316b == 0) {
            throw null;
        }
        map.put("type", String.valueOf(7));
        map.put("eventType", String.valueOf(AbstractC2341p0.m1542a(this.f3317c)));
        Map map2 = this.f3318d;
        if (map2 != null && map2.size() > 0) {
            map.put("a", C2145a.m1312b(C2181m.m1359a(this.f3318d)));
        }
        C2173e c2173e = new C2173e(C2181m.m1358a(C2145a.m1311a("Cpq7czzQ6o9dv5qtM6dmJsJcOIB6eRI7ZNDIjVSPkuE") + "/log", map));
        c2173e.m1350b(c2173e.mo1353a(false));
    }
}
