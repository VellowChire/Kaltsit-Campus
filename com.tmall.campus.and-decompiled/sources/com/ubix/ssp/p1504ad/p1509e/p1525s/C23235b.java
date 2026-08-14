package com.ubix.ssp.p1504ad.p1509e.p1525s;

import android.content.Context;
import com.ubix.ssp.p1504ad.p1509e.p1525s.AbstractC23234a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23244d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.s.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23235b {

    /* JADX INFO: renamed from: a */
    private static C23235b f72537a = null;

    /* JADX INFO: renamed from: b */
    public static final String f72538b = "b";

    private C23235b(Context context) {
    }

    /* JADX INFO: renamed from: a */
    public static C23235b m79621a(Context context) {
        if (f72537a == null) {
            synchronized (C23235b.class) {
                try {
                    if (f72537a == null) {
                        f72537a = new C23235b(context);
                    }
                } finally {
                }
            }
        }
        return f72537a;
    }

    /* JADX INFO: renamed from: a */
    public void m79622a(String str, AbstractC23234a.g gVar) {
        C23240g.m79644b().m79647a(C23239f.m79635a(str), gVar);
        if (C23329t.m80214a()) {
            C23329t.m80223e(f72538b, "appId:" + str + "loadInitUrl: " + C23239f.m79635a(str));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m79623a(String str, C23244d c23244d, AbstractC23234a.f fVar) {
        C23240g.m79644b().m79648a(C23239f.m79637c(), str, c23244d, fVar);
        if (C23329t.m80214a()) {
            C23329t.m80223e(f72538b, "slot id:" + str + "   loadAdUrl: " + C23239f.m79637c());
        }
    }
}
