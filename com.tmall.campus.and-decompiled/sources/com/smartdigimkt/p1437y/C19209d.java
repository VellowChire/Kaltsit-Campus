package com.smartdigimkt.p1437y;

import android.text.TextUtils;
import com.smartdigimkt.p1308d0.C17631d;
import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17988l;
import com.smartdigimkt.p1331g3.C17989m;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1368m4.C18257o;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.y.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C19209d {

    /* JADX INFO: renamed from: d */
    public static volatile C19209d f70798d;

    /* JADX INFO: renamed from: a */
    public ConcurrentHashMap f70799a;

    /* JADX INFO: renamed from: b */
    public List f70800b;

    /* JADX INFO: renamed from: c */
    public final List f70801c = Collections.synchronizedList(new ArrayList(8));

    /* JADX INFO: renamed from: a */
    public static C19209d m78170a() {
        if (f70798d == null) {
            synchronized (C19209d.class) {
                try {
                    if (f70798d == null) {
                        f70798d = new C19209d();
                    }
                } finally {
                }
            }
        }
        return f70798d;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m78173b() {
        try {
            try {
                if (this.f70799a == null && this.f70800b == null) {
                    C17988l c17988lM76987c = C17989m.m76983a(C17980d.m76955a(C19229g.m78213f().m78225d())).m76987c();
                    this.f70799a = c17988lM76987c.f66545b;
                    this.f70800b = c17988lM76987c.f66544a;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (this.f70799a == null) {
                this.f70799a = new ConcurrentHashMap();
            }
            if (this.f70800b == null) {
                this.f70800b = Collections.synchronizedList(new ArrayList());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m78172a(C17631d c17631d, boolean z) {
        if (System.currentTimeMillis() > c17631d.f65394f) {
            this.f70801c.remove(c17631d.f65389a);
            if (z) {
                m78171a(c17631d);
            }
            return;
        }
        if (this.f70801c.contains(c17631d.f65389a)) {
            return;
        }
        this.f70801c.add(c17631d.f65389a);
        if (z) {
            int i = c17631d.f65395g + 1;
            c17631d.f65395g = i;
            if (i >= 5) {
                m78171a(c17631d);
            } else {
                m78174b(c17631d);
            }
        } else {
            int i2 = c17631d.f65395g + 1;
            c17631d.f65395g = i2;
            if (i2 >= 5) {
                this.f70801c.remove(c17631d.f65389a);
                return;
            }
        }
        new C18257o(c17631d).mo76528a(0, (InterfaceC18021b) new C19208c(this, c17631d, z));
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m78174b(C17631d c17631d) {
        try {
            if (TextUtils.isEmpty(c17631d.f65389a) && this.f70799a != null && this.f70800b != null) {
                c17631d.f65393e = System.currentTimeMillis();
                String strM78314b = AbstractC19245i.m78314b(c17631d.f65392d + c17631d.f65393e);
                c17631d.f65389a = strM78314b;
                this.f70799a.put(strM78314b, c17631d);
                this.f70800b.add(c17631d);
            }
            C17989m.m76983a(C17980d.m76955a(C19229g.m78213f().m78225d())).m76986b(c17631d);
            List list = this.f70800b;
            if (list != null && list.size() > 500) {
                C17631d c17631d2 = (C17631d) this.f70800b.get(0);
                this.f70801c.remove(c17631d.f65389a);
                m78171a(c17631d2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m78171a(C17631d c17631d) {
        try {
            c17631d.getClass();
            ConcurrentHashMap concurrentHashMap = this.f70799a;
            if (concurrentHashMap != null) {
                concurrentHashMap.remove(c17631d.f65389a);
            }
            List list = this.f70800b;
            if (list != null) {
                list.remove(c17631d);
            }
            C17989m.m76983a(C17980d.m76955a(C19229g.m78213f().m78225d())).m76984a(c17631d);
        } catch (Throwable th) {
            throw th;
        }
    }
}
