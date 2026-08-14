package com.anythink.core.p212d.p214b;

import com.anythink.core.p212d.p213a.C5246a;
import com.anythink.core.p212d.p213a.C5248c;
import com.anythink.core.p212d.p213a.C5249d;
import com.anythink.core.p215e.C5267f;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.d.b.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5251a {

    /* JADX INFO: renamed from: b */
    C5255e f18081b;

    /* JADX INFO: renamed from: c */
    private final String f18082c = C5251a.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    Map<String, C5248c> f18080a = new ConcurrentHashMap();

    public C5251a(C5255e c5255e) {
        this.f18081b = c5255e;
    }

    /* JADX INFO: renamed from: a */
    private C5249d m15017a(String str, int i, C5267f c5267f) {
        C5248c c5248c = this.f18080a.get(str);
        int i2 = c5267f.m15393a() == 1 ? i : -1;
        if (c5248c == null || !c5248c.m15008b(c5267f) || c5248c.m15003a(i2) == null) {
            c5248c = new C5248c();
            c5248c.m15006a(c5267f);
            int iM15395c = c5267f.m15395c();
            long jCurrentTimeMillis = System.currentTimeMillis() - (((long) (c5267f.m15394b() * 86400)) * 1000);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(jCurrentTimeMillis);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            c5248c.m15004a(i2, this.f18081b.m15048a(str, i2, calendar.getTimeInMillis(), iM15395c));
            this.f18080a.put(str, c5248c);
        } else {
            c5248c.m15009c(i);
        }
        return c5248c.m15007b(i2);
    }

    /* JADX INFO: renamed from: a */
    private void m15019a(String str, C5246a c5246a) {
        C5248c c5248c = this.f18080a.get(str);
        if (c5248c != null) {
            c5248c.m15005a(c5246a);
        }
    }

    /* JADX INFO: renamed from: a */
    private List<C5246a> m15018a(String str, int i, C5267f c5267f, int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis() - (((long) (c5267f.m15394b() * 86400)) * 1000);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return this.f18081b.m15048a(str, i, calendar.getTimeInMillis(), i2);
    }
}
