package com.p1574uc.webview.internal.setup.component;

import com.p1574uc.webview.base.C23693f;
import com.p1574uc.webview.base.task.AbstractCallableC23708c;
import com.p1574uc.webview.internal.setup.component.C23781k;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.j */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23780j implements C23781k.c {

    /* JADX INFO: renamed from: l */
    private static final Map<String, C23780j> f74457l = new HashMap();

    /* JADX INFO: renamed from: a */
    final String f74458a;

    /* JADX INFO: renamed from: c */
    private final String f74460c;

    /* JADX INFO: renamed from: d */
    private final String f74461d;

    /* JADX INFO: renamed from: e */
    private final Object f74462e;

    /* JADX INFO: renamed from: f */
    private final String f74463f;

    /* JADX INFO: renamed from: g */
    private final int f74464g;

    /* JADX INFO: renamed from: j */
    private int f74467j;

    /* JADX INFO: renamed from: k */
    private Runnable f74468k;

    /* JADX INFO: renamed from: b */
    private final Set<C23781k.c> f74459b = new HashSet();

    /* JADX INFO: renamed from: h */
    private int f74465h = 0;

    /* JADX INFO: renamed from: i */
    private int f74466i = -1;

    @Override // com.p1574uc.webview.internal.setup.component.C23781k.c
    /* JADX INFO: renamed from: b */
    public final boolean mo81947b() {
        return false;
    }

    private C23780j(C23786p c23786p, C23776f c23776f) {
        String str = "U4Pars:DL:" + c23786p.f74527a;
        this.f74458a = str;
        this.f74460c = c23786p.f74527a;
        this.f74461d = c23786p.f74532f;
        this.f74462e = c23776f.f74432a;
        this.f74463f = c23786p.f74533g;
        this.f74464g = C23773c.m81883a(c23786p.f74528b, c23776f.f74440i);
        C23778h.m81924a(str, "Prepare downloader for %s", c23776f);
    }

    /* JADX INFO: renamed from: a */
    public final void m81944a(C23781k.e eVar) {
        C23778h.m81924a(this.f74458a, "onGetBundleInfo(%s)", eVar);
        if (eVar != null) {
            mo81945a(C23781k.m81958b(this.f74463f));
        } else {
            mo81946b(2);
        }
    }

    @Override // com.p1574uc.webview.internal.setup.component.C23781k.c
    /* JADX INFO: renamed from: a */
    public final void mo81942a() {
        C23778h.m81922a(this.f74458a, "onBegin()");
        synchronized (this) {
            try {
                this.f74465h = 1;
                Iterator<C23781k.c> it = this.f74459b.iterator();
                while (it.hasNext()) {
                    it.next().mo81942a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.p1574uc.webview.internal.setup.component.C23781k.c
    /* JADX INFO: renamed from: a */
    public final void mo81943a(int i) {
        int i2 = this.f74466i;
        if (i == i2) {
            return;
        }
        this.f74466i = i;
        if (i / 25 != i2 / 25) {
            C23778h.m81924a(this.f74458a, "onProgress(%d)", Integer.valueOf(i));
        }
        synchronized (this) {
            try {
                Iterator<C23781k.c> it = this.f74459b.iterator();
                while (it.hasNext()) {
                    it.next().mo81943a(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m81940c() {
        this.f74459b.clear();
        C23783m.m81983a(this.f74458a, this.f74468k);
        this.f74468k = null;
    }

    @Override // com.p1574uc.webview.internal.setup.component.C23781k.c
    /* JADX INFO: renamed from: a */
    public final void mo81945a(C23781k.f fVar) {
        C23778h.m81924a(this.f74458a, "onFinish(%s)", fVar);
        if (this.f74465h == 2) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f74465h == 2) {
                    return;
                }
                this.f74465h = 2;
                Iterator<C23781k.c> it = this.f74459b.iterator();
                while (it.hasNext()) {
                    it.next().mo81945a(fVar);
                }
                m81940c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.p1574uc.webview.internal.setup.component.C23781k.c
    /* JADX INFO: renamed from: b */
    public final void mo81946b(int i) {
        C23778h.m81924a(this.f74458a, "onParsError(%d)", Integer.valueOf(i));
        synchronized (this) {
            try {
                this.f74465h = 3;
                this.f74467j = i;
                Iterator<C23781k.c> it = this.f74459b.iterator();
                while (it.hasNext()) {
                    it.next().mo81946b(i);
                }
                m81940c();
                this.f74465h = 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.p1574uc.webview.internal.setup.component.C23781k.c
    /* JADX INFO: renamed from: c */
    public final void mo81948c(int i) {
        C23778h.m81924a(this.f74458a, "onDownloaderError(%d)", Integer.valueOf(i));
        synchronized (this) {
            try {
                this.f74467j = i;
                this.f74465h = 4;
                Iterator<C23781k.c> it = this.f74459b.iterator();
                while (it.hasNext()) {
                    it.next().mo81948c(i);
                }
                m81940c();
                this.f74465h = 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m81941d() {
        if (this.f74465h != 0) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f74465h != 0) {
                    return;
                }
                this.f74465h = 1;
                if (this.f74468k == null) {
                    this.f74468k = new Runnable() { // from class: com.uc.webview.internal.setup.component.j.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractCallableC23708c.m81665a(C23780j.this.f74458a, new Runnable() { // from class: com.uc.webview.internal.setup.component.j.2.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C23780j.m81938b(C23780j.this);
                                }
                            });
                        }

                        public final String toString() {
                            return "下载 " + C23780j.this.f74461d;
                        }
                    };
                }
                C23783m.m81984a(this.f74458a, this.f74468k, this.f74464g);
                try {
                    a.m81949a(this, this.f74461d, this.f74462e);
                } catch (Exception e) {
                    C23778h.m81929c(this.f74460c, "DownloadBundle(%s) exception", this.f74461d, e);
                    mo81946b(1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.j$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: a */
        static final C26324a f74473a;

        /* JADX INFO: renamed from: b */
        static final C26324a f74474b;

        /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: U4Source */
        public static class C26324a {

            /* JADX INFO: renamed from: a */
            final Class<?> f74475a;

            /* JADX INFO: renamed from: b */
            final Method f74476b;

            public C26324a(Class<?> cls, Method method) {
                this.f74475a = cls;
                this.f74476b = method;
            }
        }

        static {
            String[] strArr = {"com.uc.pars.api.Pars$PackageListener", "com.uc.pars.api.Pars$ParsPackageCallback"};
            Class<?> clsM81952a = C23781k.m81952a("com.uc.pars.api.Pars$IPackageInfo");
            C26324a c26324a = null;
            C26324a c26324a2 = null;
            for (int i = 0; i < 2; i++) {
                Class<?> clsM81952a2 = C23781k.m81952a(strArr[i]);
                if (clsM81952a2 != null) {
                    if (c26324a == null && clsM81952a != null) {
                        try {
                            Method methodM81564a = C23693f.m81564a(C23781k.f74477a, "downloadBundle", (Class<?>[]) new Class[]{clsM81952a, Boolean.TYPE, clsM81952a2});
                            if (methodM81564a != null) {
                                C26324a c26324a3 = new C26324a(clsM81952a2, methodM81564a);
                                try {
                                    C23778h.m81924a("U4Pars", "downloadBundle2: %s", methodM81564a);
                                } catch (Throwable unused) {
                                }
                                c26324a = c26324a3;
                            }
                        } catch (Throwable unused2) {
                        }
                    }
                    if (c26324a2 == null) {
                        try {
                            Method methodM81564a2 = C23693f.m81564a(C23781k.f74477a, "downloadBundle", (Class<?>[]) new Class[]{String.class, clsM81952a2});
                            if (methodM81564a2 != null) {
                                C26324a c26324a4 = new C26324a(clsM81952a2, methodM81564a2);
                                try {
                                    C23778h.m81924a("U4Pars", "downloadBundle: %s", methodM81564a2);
                                } catch (Throwable unused3) {
                                }
                                c26324a2 = c26324a4;
                            }
                        } catch (Throwable unused4) {
                        }
                    }
                    if (c26324a != null && c26324a2 != null) {
                        break;
                    }
                }
            }
            f74473a = c26324a;
            f74474b = c26324a2;
        }

        /* JADX INFO: renamed from: a */
        public static boolean m81950a() {
            return f74474b == null;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m81949a(C23780j c23780j, String str, Object obj) throws Exception {
            C23782l c23782l = new C23782l(c23780j);
            C26324a c26324a = f74473a;
            if (c26324a == null || obj == null) {
                C23778h.m81924a(c23780j.f74458a, "download(%s)...", str);
                C26324a c26324a2 = f74474b;
                C23693f.m81561a((Object) null, c26324a2.f74476b, new Object[]{str, Proxy.newProxyInstance(c26324a2.f74475a.getClassLoader(), new Class[]{c26324a2.f74475a}, c23782l)});
                return;
            }
            C23778h.m81924a(c23780j.f74458a, "download(%s)...", obj);
            C23693f.m81561a((Object) null, c26324a.f74476b, new Object[]{obj, Boolean.FALSE, Proxy.newProxyInstance(c26324a.f74475a.getClassLoader(), new Class[]{c26324a.f74475a}, c23782l)});
        }
    }

    /* JADX INFO: renamed from: a */
    private static C23780j m81934a(C23786p c23786p, C23776f c23776f) {
        C23780j c23780j;
        Map<String, C23780j> map = f74457l;
        synchronized (map) {
            try {
                c23780j = map.get(c23786p.f74532f);
                if (c23780j == null) {
                    c23780j = new C23780j(c23786p, c23776f);
                    map.put(c23786p.f74532f, c23780j);
                } else {
                    C23778h.m81924a(c23780j.f74458a, "Use exists downloader for %s", c23776f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c23780j;
    }

    /* JADX INFO: renamed from: a */
    public static void m81937a(C23786p c23786p, C23776f c23776f, final C23781k.c cVar) {
        C23780j c23780jM81934a = m81934a(c23786p, c23776f);
        if (cVar == null) {
            c23780jM81934a.m81941d();
        } else {
            AbstractCallableC23708c.m81665a(c23780jM81934a.f74460c, new Runnable() { // from class: com.uc.webview.internal.setup.component.j.1
                @Override // java.lang.Runnable
                public final void run() {
                    C23780j.m81936a(C23780j.this, cVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m81936a(C23780j c23780j, C23781k.c cVar) {
        synchronized (c23780j) {
            try {
                if (c23780j.f74465h < 2) {
                    c23780j.f74459b.add(cVar);
                }
                int i = c23780j.f74465h;
                if (i == 3) {
                    cVar.mo81946b(c23780j.f74467j);
                } else if (i == 4) {
                    cVar.mo81948c(c23780j.f74467j);
                } else if (i == 2) {
                    cVar.mo81942a();
                    int i2 = c23780j.f74466i;
                    if (i2 >= 0) {
                        cVar.mo81943a(i2);
                    }
                    cVar.mo81945a(C23781k.m81958b(c23780j.f74463f));
                } else if (i == 1) {
                    cVar.mo81942a();
                    int i3 = c23780j.f74466i;
                    if (i3 >= 0) {
                        cVar.mo81943a(i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c23780j.m81941d();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m81938b(C23780j c23780j) {
        synchronized (c23780j) {
            try {
                if (c23780j.f74465h > 1) {
                    C23778h.m81922a(c23780j.f74458a, "Had done");
                    return;
                }
                C23778h.m81922a(c23780j.f74458a, "Download timeout");
                synchronized (c23780j) {
                    try {
                        Iterator<C23781k.c> it = c23780j.f74459b.iterator();
                        while (it.hasNext()) {
                            it.next().mo81947b();
                        }
                        C23778h.m81924a(c23780j.f74458a, "Download timeout, wantToRetry: %b", Boolean.FALSE);
                    } finally {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
