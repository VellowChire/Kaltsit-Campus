package com.smartdigimkt.p1418u4;

import com.smartdigimkt.p1399r4.C18807d;
import com.smartdigimkt.p1405s4.AbstractC18891s;
import com.smartdigimkt.p1435x3.C19199b;
import com.smartdigimkt.p1435x3.C19202e;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.smartdigimkt.u4.d */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19044d {

    /* JADX INFO: renamed from: a */
    public static volatile boolean f70233a = false;

    /* JADX INFO: renamed from: a */
    public static C19042b m77957a(C18807d c18807d) {
        if (!f70233a) {
            f70233a = true;
            C19199b c19199b = C19202e.m78157a().f70787a;
            ExecutorService executorServiceM78155c = c19199b != null ? c19199b.m78155c() : null;
            if (executorServiceM78155c != null) {
                AbstractC18891s.f68944b = executorServiceM78155c;
            }
            AbstractC18891s.f68943a = new C19043c();
        }
        return new C19042b(c18807d);
    }
}
