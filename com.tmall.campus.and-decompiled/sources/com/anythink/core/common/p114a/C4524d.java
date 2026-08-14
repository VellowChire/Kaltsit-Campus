package com.anythink.core.common.p114a;

import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p119f.C4580e;
import com.anythink.core.common.p119f.C4583h;
import com.anythink.core.common.p119f.C4584i;
import com.anythink.core.common.p121h.C4676r;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.a.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4524d {

    /* JADX INFO: renamed from: b */
    private static volatile C4524d f11016b;

    /* JADX INFO: renamed from: a */
    final String f11017a = C4524d.class.getName();

    /* JADX INFO: renamed from: c */
    private C4584i f11018c;

    /* JADX INFO: renamed from: d */
    private C4583h f11019d;

    private C4524d() {
        if (C4569s.m8182b().m8317g() != null) {
            this.f11018c = C4584i.m8543a(C4580e.m8507a(C4569s.m8182b().m8317g()));
            this.f11019d = C4583h.m8537a(C4580e.m8507a(C4569s.m8182b().m8317g()));
        }
    }

    /* JADX INFO: renamed from: a */
    private static C4524d m7833a() {
        if (f11016b == null) {
            synchronized (C4524d.class) {
                try {
                    if (f11016b == null) {
                        f11016b = new C4524d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11016b;
    }

    /* JADX INFO: renamed from: a */
    private void m7836a(final C4676r c4676r) {
        C4569s.m8182b();
        C4569s.m8195c(new Runnable() { // from class: com.anythink.core.common.a.d.1
            @Override // java.lang.Runnable
            public final void run() {
                C4532l c4532l = new C4532l();
                c4532l.f11060a = c4676r.m9272Q();
                c4532l.f11061b = c4676r.m9273R();
                c4532l.f11063c = c4676r.m9274S();
                c4532l.f11064d = 0;
                C4524d.this.f11018c.m8545a(c4532l);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private void m7840b(final C4676r c4676r) {
        C4569s.m8182b();
        C4569s.m8195c(new Runnable() { // from class: com.anythink.core.common.a.d.2
            @Override // java.lang.Runnable
            public final void run() {
                C4532l c4532l = new C4532l();
                c4532l.f11060a = c4676r.m9272Q();
                c4532l.f11061b = c4676r.m9273R();
                c4532l.f11063c = c4676r.m9274S();
                c4532l.f11064d = 1;
                C4524d.this.f11018c.m8548b(c4532l);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private void m7839b() {
        C4569s.m8182b();
        C4569s.m8195c(new Runnable() { // from class: com.anythink.core.common.a.d.3
            @Override // java.lang.Runnable
            public final void run() {
                C4524d.this.f11018c.m8547a();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private List<C4530j> m7835a(int i) {
        return this.f11018c.m8546a(i);
    }

    /* JADX INFO: renamed from: c */
    private void m7841c(final C4676r c4676r) {
        if (c4676r.m9276T() == 1) {
            if (c4676r.m10529v() == 1 || c4676r.m10529v() == 4) {
                C4569s.m8182b();
                C4569s.m8195c(new Runnable() { // from class: com.anythink.core.common.a.d.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4531k c4531k = new C4531k();
                        c4531k.f11060a = c4676r.m9272Q();
                        c4531k.f11061b = c4676r.m9273R();
                        c4531k.f11062c = c4676r.m10525t();
                        C4524d.this.f11019d.m8540a(c4531k);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private List<C4530j> m7838b(int i) {
        return this.f11019d.m8541a(i);
    }
}
