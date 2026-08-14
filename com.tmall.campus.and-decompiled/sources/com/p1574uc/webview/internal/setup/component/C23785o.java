package com.p1574uc.webview.internal.setup.component;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.p1574uc.webview.base.cyclone.BSError;
import com.p1574uc.webview.base.task.AbstractCallableC23708c;
import com.p1574uc.webview.internal.setup.component.C23774d;
import com.p1574uc.webview.internal.setup.component.C23781k;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.o */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23785o {

    /* JADX INFO: renamed from: a */
    final c f74513a;

    /* JADX INFO: renamed from: b */
    final Set<C23784n> f74514b;

    /* JADX INFO: renamed from: c */
    private final String f74515c;

    /* JADX INFO: renamed from: d */
    private final Set<C23784n> f74516d = new HashSet();

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.o$c */
    /* JADX INFO: compiled from: U4Source */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo81874a(int i, C23774d.h hVar);

        /* JADX INFO: renamed from: a */
        void mo81875a(Set<C23784n> set);

        /* JADX INFO: renamed from: a */
        void mo81876a(boolean z, Set<C23784n> set);
    }

    public C23785o(String str, Set<C23784n> set, c cVar) {
        this.f74515c = str;
        this.f74513a = cVar;
        this.f74514b = set;
    }

    /* JADX INFO: renamed from: a */
    public final void m82007a() {
        for (C23784n c23784n : this.f74514b) {
            if (!c23784n.f74510b) {
                if (!c23784n.m82003e()) {
                    this.f74516d.add(c23784n);
                } else {
                    this.f74513a.mo81874a(c23784n.f74509a.f74528b == 99 ? -127 : -126, new C23774d.f(c23784n));
                }
            }
        }
        if (this.f74516d.isEmpty()) {
            m82005a(true);
            return;
        }
        this.f74513a.mo81875a(this.f74516d);
        for (C23784n c23784n2 : new HashSet(this.f74516d)) {
            C23781k.m81954a(c23784n2.f74509a, c23784n2.f74512d, new b(this, c23784n2));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m82005a(final boolean z) {
        AbstractCallableC23708c.m81666a(this.f74515c, new Runnable() { // from class: com.uc.webview.internal.setup.component.o.1
            @Override // java.lang.Runnable
            public final void run() {
                C23785o c23785o = C23785o.this;
                c23785o.f74513a.mo81876a(z, c23785o.f74514b);
            }
        }, null);
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.o$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: a */
        final int f74522a;

        /* JADX INFO: renamed from: b */
        final C23785o f74523b;

        /* JADX INFO: renamed from: c */
        final C23784n f74524c;

        /* JADX INFO: renamed from: d */
        final C23774d.a f74525d;

        public a(C23785o c23785o, C23784n c23784n, int i) {
            this.f74523b = c23785o;
            this.f74524c = c23784n;
            C23774d.a aVar = new C23774d.a(c23784n);
            this.f74525d = aVar;
            this.f74522a = i;
            c23785o.f74513a.mo81874a(i == 0 ? -108 : C3734a.f5361g, aVar);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.o$b */
    /* JADX INFO: compiled from: U4Source */
    public static class b extends a implements C23781k.c {

        /* JADX INFO: renamed from: e */
        boolean f74526e;

        @Override // com.p1574uc.webview.internal.setup.component.C23781k.c
        /* JADX INFO: renamed from: a */
        public final void mo81942a() {
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23781k.c
        /* JADX INFO: renamed from: a */
        public final void mo81943a(int i) {
        }

        public b(C23785o c23785o, C23784n c23784n) {
            this(c23785o, c23784n, 0);
        }

        public b(C23785o c23785o, C23784n c23784n, int i) {
            super(c23785o, c23784n, i);
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23781k.c
        /* JADX INFO: renamed from: a */
        public final void mo81945a(C23781k.f fVar) {
            synchronized (this) {
                try {
                    if (this.f74526e) {
                        return;
                    }
                    this.f74526e = true;
                    this.f74525d.mo81899a();
                    int iM82006a = this.f74523b.m82006a(fVar, this);
                    if (iM82006a != -9) {
                        C23785o.m82004a(this.f74523b, -405, iM82006a, this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23781k.c
        /* JADX INFO: renamed from: b */
        public final void mo81946b(int i) {
            synchronized (this) {
                try {
                    if (this.f74526e) {
                        return;
                    }
                    this.f74526e = true;
                    this.f74525d.mo81899a();
                    C23785o.m82004a(this.f74523b, -404, i, this);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23781k.c
        /* JADX INFO: renamed from: c */
        public final void mo81948c(int i) {
            synchronized (this) {
                try {
                    if (this.f74526e) {
                        return;
                    }
                    this.f74526e = true;
                    this.f74525d.mo81899a();
                    C23785o.m82004a(this.f74523b, -405, i, this);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.p1574uc.webview.internal.setup.component.C23781k.c
        /* JADX INFO: renamed from: b */
        public final boolean mo81947b() {
            C23774d.f fVar = new C23774d.f(this.f74524c);
            C23795y.m82064b();
            fVar.m82010b();
            this.f74523b.f74513a.mo81874a(-119, fVar);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m82006a(C23781k.f fVar, a aVar) {
        synchronized (this.f74516d) {
            try {
                if (!this.f74516d.contains(aVar.f74524c)) {
                    return -9;
                }
                int iM81998a = aVar.f74524c.m81998a(fVar);
                aVar.f74525d.mo81899a();
                if (iM81998a == -401 || iM81998a == -251) {
                    this.f74513a.mo81874a(iM81998a, aVar.f74525d);
                } else if (iM81998a == -9) {
                    this.f74513a.mo81874a(aVar.f74522a == 0 ? BSError.BSDIFF_OOM : BSError.BSDIFF_PATCH_FAILED, aVar.f74525d);
                    this.f74516d.remove(aVar.f74524c);
                    if (this.f74516d.isEmpty()) {
                        m82005a(false);
                    }
                }
                return iM81998a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m82004a(C23785o c23785o, int i, int i2, final a aVar) {
        synchronized (c23785o.f74516d) {
            try {
                if (c23785o.f74516d.contains(aVar.f74524c)) {
                    final int i3 = aVar.f74522a + 1;
                    c23785o.f74513a.mo81874a(i, new C23774d.e(aVar.f74524c, i2));
                    if (i3 > 2) {
                        C23774d.a aVar2 = aVar.f74525d;
                        C23795y.m82064b();
                        aVar2.m82010b();
                        c23785o.f74513a.mo81874a(-406, aVar.f74525d);
                        return;
                    }
                    AbstractCallableC23708c.m81667a(c23785o.f74515c, new Runnable() { // from class: com.uc.webview.internal.setup.component.o.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            C23784n c23784n = aVar.f74524c;
                            C23781k.m81954a(c23784n.f74509a, c23784n.f74512d, new b(C23785o.this, c23784n, i3));
                        }
                    }, null, C3774b.f5560a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
