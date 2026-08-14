package com.anythink.core.common;

import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p202v.C5197k;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p109c.AbstractC4512d;
import com.anythink.core.p215e.C5273l;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C4600h {

    /* JADX INFO: renamed from: a */
    private final String f12324a = C4600h.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private String f12325b;

    /* JADX INFO: renamed from: c */
    private d f12326c;

    /* JADX INFO: renamed from: d */
    private b f12327d;

    /* JADX INFO: renamed from: e */
    private boolean f12328e;

    /* JADX INFO: renamed from: f */
    private boolean f12329f;

    /* JADX INFO: renamed from: g */
    private long f12330g;

    /* JADX INFO: renamed from: h */
    private long f12331h;

    /* JADX INFO: renamed from: i */
    private long f12332i;

    /* JADX INFO: renamed from: j */
    private boolean f12333j;

    /* JADX INFO: renamed from: k */
    private final C4595g f12334k;

    /* JADX INFO: renamed from: l */
    private boolean f12335l;

    /* JADX INFO: renamed from: com.anythink.core.common.h$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo7618a(AbstractC4512d abstractC4512d, int i);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.h$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo8469a(C4595g c4595g);
    }

    public C4600h(String str, C4595g c4595g) {
        this.f12325b = str;
        this.f12334k = c4595g;
    }

    /* JADX INFO: renamed from: a */
    public final void m8806a(C5273l c5273l, boolean z) {
        if (c5273l == null) {
            this.f12329f = false;
            return;
        }
        this.f12335l = z;
        this.f12329f = c5273l.m15680b() == 1;
        this.f12330g = c5273l.m15721e();
        this.f12331h = c5273l.m15722f();
        this.f12332i = c5273l.m15720d();
        if (this.f12329f) {
            return;
        }
        this.f12330g = 0L;
        this.f12331h = 0L;
        this.f12332i = 0L;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m8798a(List<C4652bx> list, C4652bx c4652bx) {
        return list == null || list.isEmpty() || C5197k.m14479a(c4652bx, list.get(0)) == -1;
    }

    /* JADX INFO: renamed from: a */
    public final void m8803a() {
        this.f12328e = true;
        new c();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.h$c */
    public class c {
        public c() {
            if (!C4600h.this.f12329f) {
                C4600h.this.m8807b();
            } else {
                C5185d.m14395a().m14406a(new Runnable() { // from class: com.anythink.core.common.h.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4600h.this.m8807b();
                    }
                }, C4600h.this.f12332i);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m8807b() {
        try {
            d dVar = this.f12326c;
            if (dVar != null && !this.f12333j) {
                dVar.mo8469a(this.f12334k);
            }
            this.f12333j = true;
            this.f12328e = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m8795a(AbstractC4512d abstractC4512d, int i) {
        if (abstractC4512d != null) {
            new a(abstractC4512d, i);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.h$a */
    public class a {

        /* JADX INFO: renamed from: b */
        private boolean f12337b;

        /* JADX INFO: renamed from: c */
        private AbstractC4512d f12338c;

        /* JADX INFO: renamed from: d */
        private int f12339d;

        public a(AbstractC4512d abstractC4512d, int i) {
            this.f12338c = abstractC4512d;
            this.f12339d = i;
            if (!C4600h.this.f12329f) {
                m8811a();
            } else {
                C5185d.m14395a().m14406a(new Runnable() { // from class: com.anythink.core.common.h.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.this.m8811a();
                    }
                }, 2 == i ? C4600h.this.f12330g : C4600h.this.f12331h);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public synchronized void m8811a() {
            if (!this.f12337b) {
                this.f12337b = true;
                if (C4600h.this.f12327d != null) {
                    C4600h.this.f12327d.mo7618a(this.f12338c, this.f12339d);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final long m8808c() {
        if (this.f12329f) {
            return Math.max(this.f12331h, this.f12330g);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: a */
    public final void m8805a(d dVar) {
        this.f12326c = dVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m8804a(b bVar) {
        this.f12327d = bVar;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m8809d() {
        return this.f12328e;
    }

    /* JADX INFO: renamed from: a */
    private void m8796a(boolean z) {
        this.f12329f = z;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m8810e() {
        return this.f12329f;
    }
}
