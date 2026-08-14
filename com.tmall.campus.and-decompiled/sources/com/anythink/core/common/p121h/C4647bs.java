package com.anythink.core.common.p121h;

import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.p109c.p113d.C4515c;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.h.bs */
/* JADX INFO: loaded from: classes2.dex */
public final class C4647bs {

    /* JADX INFO: renamed from: a */
    private String f12875a;

    /* JADX INFO: renamed from: b */
    private List<C4655c> f12876b;

    public C4647bs(String str, List<C4655c> list) {
        this.f12875a = str;
        this.f12876b = list;
    }

    /* JADX INFO: renamed from: a */
    public final String m9481a() {
        return this.f12875a;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized int m9484b() {
        List<C4655c> list = this.f12876b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m9483a(C4655c c4655c) {
        List<C4655c> list = this.f12876b;
        if (list != null) {
            list.remove(c4655c);
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized C4655c m9485c() {
        List<C4655c> list = this.f12876b;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.f12876b.get(0);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m9486d() {
        try {
            List<C4655c> list = this.f12876b;
            C4655c c4655c = (list == null || list.size() <= 0) ? null : this.f12876b.get(0);
            if (c4655c != null) {
                return c4655c.m9853a();
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m9482a(int i) {
        List<C4655c> list = this.f12876b;
        if (list != null) {
            Iterator<C4655c> it = list.iterator();
            while (it.hasNext()) {
                it.next().m9859e().getUnitGroupInfo().f13098m = i;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private synchronized double m9480h() {
        try {
            List<C4655c> list = this.f12876b;
            C4655c c4655c = (list == null || list.size() <= 0) ? null : this.f12876b.get(0);
            if (c4655c != null) {
                return C5201o.m14603a(c4655c.m9859e().getUnitGroupInfo());
            }
            return 0.0d;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized C4652bx m9487e() {
        try {
            List<C4655c> list = this.f12876b;
            C4655c c4655c = (list == null || list.size() <= 0) ? null : this.f12876b.get(0);
            if (c4655c != null) {
                return c4655c.m9859e().getUnitGroupInfo();
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final synchronized long m9488f() {
        try {
            List<C4655c> list = this.f12876b;
            C4655c c4655c = (list == null || list.size() <= 0) ? null : this.f12876b.get(0);
            if (c4655c != null) {
                return c4655c.m9854b();
            }
            return 0L;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m9489g() {
        List<C4655c> list = this.f12876b;
        if (list == null) {
            return;
        }
        for (C4655c c4655c : list) {
            if (c4655c != null) {
                C4515c.m7695a(c4655c, true, 26);
                c4655c.m9867m();
            }
        }
    }
}
