package com.anythink.core.p212d.p213a;

import android.text.TextUtils;
import com.anythink.core.p215e.C5267f;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.d.a.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5248c {

    /* JADX INFO: renamed from: a */
    C5267f f18073a;

    /* JADX INFO: renamed from: b */
    List<C5246a> f18074b;

    /* JADX INFO: renamed from: c */
    Map<Integer, List<C5246a>> f18075c = new ConcurrentHashMap(3);

    /* JADX INFO: renamed from: a */
    public final void m15004a(int i, List<C5246a> list) {
        if (i == -1) {
            this.f18074b = list;
        } else {
            this.f18075c.put(Integer.valueOf(i), list);
        }
    }

    /* JADX INFO: renamed from: a */
    public final List<C5246a> m15003a(int i) {
        if (i == -1) {
            return this.f18074b;
        }
        return this.f18075c.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    public final void m15006a(C5267f c5267f) {
        this.f18073a = c5267f;
    }

    /* JADX INFO: renamed from: a */
    private C5267f m15001a() {
        return this.f18073a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m15008b(C5267f c5267f) {
        C5267f c5267f2 = this.f18073a;
        return c5267f2 != null && c5267f2.m15394b() == c5267f.m15394b() && this.f18073a.m15393a() == c5267f.m15393a() && this.f18073a.m15395c() == c5267f.m15395c() && this.f18073a.m15396d() == c5267f.m15396d();
    }

    /* JADX INFO: renamed from: a */
    public final void m15005a(C5246a c5246a) {
        if (this.f18073a == null) {
            return;
        }
        List<C5246a> list = this.f18074b;
        if (list != null) {
            m15002a(list, c5246a);
        }
        List<C5246a> list2 = this.f18075c.get(Integer.valueOf(c5246a.m14965a()));
        if (list2 != null) {
            m15002a(list2, c5246a);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15002a(List<C5246a> list, C5246a c5246a) {
        Iterator<C5246a> it = list.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (TextUtils.equals(it.next().m14970b(), c5246a.m14970b())) {
                    list.set(i, c5246a);
                    break;
                }
                i++;
            } else {
                list.add(0, c5246a);
                break;
            }
        }
        while (list.size() > this.f18073a.m15395c()) {
            list.remove(list.size() - 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C5249d m15007b(int i) {
        List<C5246a> list;
        if (i == -1) {
            list = this.f18074b;
        } else {
            list = this.f18075c.get(Integer.valueOf(i));
        }
        if (list == null || list.size() < this.f18073a.m15396d()) {
            return null;
        }
        double d = 0.0d;
        String strM14976d = "";
        for (C5246a c5246a : list) {
            double dM14980f = c5246a.m14980f();
            if (dM14980f > d) {
                strM14976d = c5246a.m14976d();
                d = dM14980f;
            }
        }
        return new C5249d(d, strM14976d);
    }

    /* JADX INFO: renamed from: c */
    public final void m15009c(int i) {
        List<C5246a> listM15003a = m15003a(i);
        if (this.f18073a == null || listM15003a == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - (((long) (this.f18073a.m15394b() * 86400)) * 1000);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        Iterator<C5246a> it = listM15003a.iterator();
        while (it.hasNext()) {
            if (it.next().m14981g() < timeInMillis) {
                it.remove();
            }
        }
    }
}
