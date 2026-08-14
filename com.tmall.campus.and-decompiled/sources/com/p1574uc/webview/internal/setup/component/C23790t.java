package com.p1574uc.webview.internal.setup.component;

import android.os.Handler;
import android.os.Looper;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.cyclone.BSError;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.base.task.AbstractCallableC23708c;
import com.p1574uc.webview.export.extension.ICoreVersion;
import com.p1574uc.webview.export.extension.U4Engine;
import com.p1574uc.webview.internal.setup.C23811o;
import com.p1574uc.webview.internal.setup.C23813q;
import com.p1574uc.webview.internal.setup.component.C23773c;
import com.p1574uc.webview.internal.setup.component.C23774d;
import com.p1574uc.webview.internal.setup.component.C23781k;
import com.p1574uc.webview.internal.setup.component.C23794x;
import com.p1574uc.webview.internal.setup.component.InterfaceC23777g;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.t */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class C23790t {

    /* JADX INFO: renamed from: a */
    private static final AtomicBoolean f74546a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    private static C23790t f74547b;

    /* JADX INFO: renamed from: c */
    private static U4Engine.UpgradingObserver f74548c;

    /* JADX INFO: renamed from: d */
    private static Looper f74549d;

    /* JADX INFO: renamed from: j */
    private static ICoreVersion f74550j;

    /* JADX INFO: renamed from: k */
    private static final C23788r f74551k;

    /* JADX INFO: renamed from: l */
    private static C23772b f74552l;

    /* JADX INFO: renamed from: e */
    private final int f74553e;

    /* JADX INFO: renamed from: f */
    private final int f74554f;

    /* JADX INFO: renamed from: g */
    private final String f74555g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC23777g.a f74556h;

    /* JADX INFO: renamed from: i */
    private C23794x f74557i;

    static {
        int iM81987a = C23784n.m81987a(0);
        f74551k = new C23792v(m82024d(iM81987a), iM81987a, C23773c.m81888d());
    }

    private C23790t(int i, int i2) {
        String strM82024d = m82024d(i);
        this.f74555g = strM82024d;
        this.f74553e = i;
        this.f74554f = i2;
        this.f74556h = new a(strM82024d);
    }

    /* JADX INFO: renamed from: d */
    private static String m82024d(int i) {
        return i == 110 ? "U4Patch" : "U4Patch1";
    }

    /* JADX INFO: renamed from: a */
    public static void m82019a(U4Engine.UpgradingObserver upgradingObserver) {
        f74548c = upgradingObserver;
        Looper looperMyLooper = Looper.myLooper();
        f74549d = looperMyLooper;
        if (looperMyLooper == null) {
            f74549d = Looper.getMainLooper();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m82017a(final int i) {
        ICoreVersion iCoreVersion;
        synchronized (C23790t.class) {
            try {
                if (f74548c != null && (iCoreVersion = f74550j) != null && (iCoreVersion.getCoreFeature() & i) != 0) {
                    C23778h.m81927b("U4Patch", "expectCoreFeature(%s) had patched", Integer.toBinaryString(i));
                    new Handler(f74549d).post(new Runnable() { // from class: com.uc.webview.internal.setup.component.t.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C23790t.f74548c.onSuccess(C23790t.f74550j);
                        }
                    });
                    return;
                }
                int iM81987a = C23784n.m81987a(i);
                C23788r c23788r = f74551k;
                if (iM81987a != c23788r.f74541b) {
                    c23788r.f74540a = m82024d(iM81987a);
                    c23788r.f74541b = iM81987a;
                }
                c23788r.mo82008a(-101, new C23774d.j(new C23773c.e(), i, C23792v.m82032a()));
                AbstractCallableC23708c.m81667a("U4Patch", new Runnable() { // from class: com.uc.webview.internal.setup.component.t.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C23790t.m82021b(i);
                    }
                }, null, 0L);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m82018a(int i, boolean z) {
        if (f74552l != null) {
            return;
        }
        synchronized (C23790t.class) {
            try {
                if (f74552l == null) {
                    C23772b c23772b = new C23772b(z);
                    f74552l = c23772b;
                    c23772b.m81870a(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.t$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a extends InterfaceC23777g.c {

        /* JADX INFO: renamed from: c */
        private boolean f74559c;

        public a(String str) {
            super(str);
        }

        @Override // com.p1574uc.webview.internal.setup.component.InterfaceC23777g.c, com.p1574uc.webview.internal.setup.component.InterfaceC23777g.a
        /* JADX INFO: renamed from: a */
        public final void mo81871a(int i, C23774d.h hVar) {
            int i2;
            super.mo81871a(i, hVar);
            C23790t.f74551k.mo82008a(i, hVar);
            if (i != -455) {
                if (i != -162) {
                    if (i == -143) {
                        C23773c.m81889e();
                        return;
                    } else if (i != -140) {
                        return;
                    }
                }
                m82027a(C23811o.m82213b().m82224g().coreVersion(), i);
                C23773c.m81889e();
                return;
            }
            if (hVar instanceof C23774d.b) {
                C23774d.b bVar = (C23774d.b) hVar;
                if (bVar.f74414a || this.f74559c || !bVar.f74415b || (i2 = bVar.f74416c / C23781k.f74479c) <= 0) {
                    return;
                }
                this.f74559c = true;
                C23778h.m81924a(this.f74444a, ".\n. 升级信息未就绪，发起 Base 下载（checkUpgrade 阶段 %d）\n.", Integer.valueOf(i2));
                C23790t.m82018a(-148, false);
            }
        }

        /* JADX INFO: renamed from: a */
        private void m82027a(final ICoreVersion iCoreVersion, int i) {
            synchronized (C23790t.class) {
                ICoreVersion unused = C23790t.f74550j = iCoreVersion;
            }
            C23790t.m82023c(i);
            if (C23790t.f74548c == null) {
                return;
            }
            new Handler(C23790t.f74549d).post(new Runnable() { // from class: com.uc.webview.internal.setup.component.t.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    C23790t.f74548c.onSuccess(iCoreVersion);
                }
            });
        }

        @Override // com.p1574uc.webview.internal.setup.component.InterfaceC23777g.c, com.p1574uc.webview.internal.setup.component.InterfaceC23777g.a
        /* JADX INFO: renamed from: a */
        public final void mo81917a(ICoreVersion iCoreVersion) {
            m82027a(iCoreVersion, BSError.BSDIFF_PATCH_FILE_INVALID_CHECKSUM);
        }

        @Override // com.p1574uc.webview.internal.setup.component.InterfaceC23777g.c, com.p1574uc.webview.internal.setup.component.InterfaceC23777g.a
        /* JADX INFO: renamed from: a */
        public final void mo81916a(final int i, final int i2, final int i3) {
            C23790t.m82023c(i);
            if (C23790t.f74548c == null) {
                return;
            }
            new Handler(C23790t.f74549d).post(new Runnable() { // from class: com.uc.webview.internal.setup.component.t.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    U4Engine.UpgradingObserver upgradingObserver = C23790t.f74548c;
                    int i4 = i;
                    upgradingObserver.onFailed(i4, String.format("{e1: %d, e2: %d, e3: %d}", Integer.valueOf(i4), Integer.valueOf(i2), Integer.valueOf(i3)));
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m82021b(int i) {
        C23793w[] c23793wArr;
        C23774d.h gVar;
        if (C23781k.m81960b()) {
            return;
        }
        synchronized (C23790t.class) {
            try {
                int i2 = C23813q.a.f74802a;
                int i3 = i == 0 ? i2 : i;
                if (i3 != i2) {
                    C23813q.a.m82240a(i3);
                }
                int iM81987a = C23784n.m81987a(i3);
                byte b = 0;
                boolean z = i == 0;
                C23773c.f74400d = z;
                C23790t c23790t = f74547b;
                C23793w c23793wM82033a = null;
                if (c23790t != null) {
                    if (c23790t.f74553e == iM81987a) {
                        if (!z) {
                            C23794x c23794x = c23790t.f74557i;
                            synchronized (c23794x) {
                                c23794x.f74583g = false;
                                Runnable runnable = c23794x.f74586j;
                                if (runnable != null) {
                                    AbstractCallableC23708c.m81666a(c23794x.f74577a, runnable, new C23789s(c23794x.f74579c));
                                }
                            }
                        }
                        return;
                    }
                    C23794x c23794x2 = c23790t.f74557i;
                    if (!c23794x2.f74578b) {
                        c23794x2.f74578b = true;
                        InterfaceC23777g.a aVar = c23794x2.f74579c;
                        Collection<C23784n> collectionM82053a = c23794x2.m82053a();
                        if (collectionM82053a.isEmpty()) {
                            gVar = new C23774d.d("", "");
                        } else {
                            gVar = new C23774d.g(collectionM82053a);
                        }
                        aVar.mo81871a(-8, gVar);
                        for (C23793w c23793w : c23794x2.f74580d) {
                            if (!c23793w.f74573f) {
                                c23793w.f74573f = true;
                            }
                        }
                    }
                    f74547b = null;
                }
                C23790t c23790t2 = new C23790t(iM81987a, i);
                C23773c.g gVar2 = new C23773c.g();
                C23774d.k kVar = new C23774d.k(gVar2, c23790t2.f74554f);
                if (gVar2.f74410f || gVar2.f74411g) {
                    c23790t2.f74556h.mo81871a(-9999, kVar);
                    C23773c.m81889e();
                } else if (gVar2.f74409e == 1) {
                    c23790t2.f74556h.mo81871a(BSError.BSDIFF_PATCH_FILE_INVALID_VER, kVar);
                    C23773c.m81889e();
                    m82018a(BSError.BSDIFF_PATCH_FILE_INVALID_VER, true);
                } else {
                    String absolutePath = PathUtils.m81615h(EnvInfo.getContext()).getAbsolutePath();
                    InterfaceC23791u interfaceC23791u = C23813q.c.f74804a;
                    int iM81990b = C23784n.m81990b(c23790t2.f74553e);
                    String str = c23790t2.f74555g + ":B";
                    String str2 = C23773c.f74399c;
                    C23793w c23793wM82033a2 = C23793w.m82033a(str, iM81990b, str2, absolutePath, c23790t2.f74556h);
                    if (C23773c.f74397a) {
                        if (interfaceC23791u.mo82029a() != null) {
                            c23793wM82033a = C23793w.m82033a(c23790t2.f74555g + ":L", C23784n.m81992c(c23790t2.f74553e), str2, absolutePath, c23790t2.f74556h);
                        } else {
                            c23790t2.f74556h.mo81871a(-265, kVar);
                        }
                    }
                    if (c23793wM82033a != null) {
                        c23793wArr = new C23793w[]{c23793wM82033a2, c23793wM82033a};
                    } else {
                        c23793wArr = new C23793w[]{c23793wM82033a2};
                    }
                    C23794x c23794x3 = new C23794x(c23790t2.f74555g, c23790t2.f74556h, c23793wArr, interfaceC23791u, kVar);
                    c23790t2.f74557i = c23794x3;
                    if (!c23794x3.f74578b && !c23794x3.f74587k.getAndSet(true)) {
                        c23794x3.f74582f = System.currentTimeMillis();
                        c23794x3.f74579c.mo81871a(BSError.BSDIFF_PATCH_FILE_INVALID, c23794x3.f74581e);
                        C23781k.a.m81964a(C23773c.m81885a()).m81973a(c23794x3.f74577a, new C23794x.a(c23794x3, b));
                    }
                    f74547b = c23790t2;
                }
                U4Engine.UpgradingObserver upgradingObserver = f74548c;
                if (upgradingObserver != null) {
                    upgradingObserver.onStart();
                }
            } catch (Throwable th) {
                throw th;
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m82023c(int i) {
        synchronized (C23790t.class) {
            f74547b = null;
        }
        m82018a(i, false);
    }
}
