package com.byazt.p256af;

import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.etf.C7706dt;
import com.byazt.gpz.C8041t;
import com.byazt.nrl.C9214t;
import com.byazt.p271az.C7088k;
import com.byazt.p364fe.C7762a;
import com.byazt.p445ir.C8396dt;
import com.byazt.p445ir.C8400w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.C9742i;
import com.byazt.rfk.InterfaceC9740a;
import com.byazt.rzg.EnumC9866t;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.af.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 802, 63})
public class C6965a {

    /* JADX INFO: renamed from: vf */
    public static Map<String, SparseArray<Object>> f28139vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public static void m26591vf(final C7088k c7088k, final C7762a c7762a, final int i, String str) {
        if (c7088k == null || c7762a == null) {
            return;
        }
        C9214t c9214tM26590vf = m26590vf();
        c9214tM26590vf.m43460a(str, c7762a.m34116s());
        c9214tM26590vf.m46972vf(str, new C7706dt());
        if (C8400w.m38465vf().m38473vf(i)) {
            c9214tM26590vf.m46972vf(str, new C8396dt());
        }
        c9214tM26590vf.m46970vf(str, new AbstractC9741dt.vf() { // from class: com.byazt.af.a.1
            @Override // com.byazt.rfk.AbstractC9741dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                if (interfaceC9740a instanceof C8041t) {
                    C8041t c8041t = (C8041t) interfaceC9740a;
                    c8041t.f43822g = c7088k;
                    C7762a c7762a2 = c7762a;
                    if (c7762a2 != null) {
                        c8041t.f43823mj = i;
                        c8041t.f43825y = c7762a2.mo28810dt();
                    }
                }
            }
        });
        m26592vf(str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m26592vf(String str) {
        if (m26590vf() != null) {
            m26590vf().m43461vf(str, EnumC9866t.CREATED);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m26583a(String str) {
        C9214t c9214tM26590vf = m26590vf();
        if (c9214tM26590vf != null) {
            c9214tM26590vf.m43461vf(str, EnumC9866t.STARTED);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m26596vf(String str, final boolean z, final boolean z2) {
        C9214t c9214tM26590vf = m26590vf();
        if (c9214tM26590vf != null) {
            c9214tM26590vf.m46970vf(str, new AbstractC9741dt.vf() { // from class: com.byazt.af.a.2
                @Override // com.byazt.rfk.AbstractC9741dt.vf
                /* JADX INFO: renamed from: vf */
                public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                    if (interfaceC9740a instanceof C8041t) {
                        C8041t c8041t = (C8041t) interfaceC9740a;
                        c8041t.f34760dt = z;
                        c8041t.f34761i = z2 ? 1 : 0;
                    }
                }
            });
            c9214tM26590vf.m43461vf(str, EnumC9866t.SHOWED);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m26595vf(String str, final boolean z) {
        C9214t c9214tM26590vf = m26590vf();
        if (c9214tM26590vf != null) {
            c9214tM26590vf.m46970vf(str, new AbstractC9741dt.vf() { // from class: com.byazt.af.a.3
                @Override // com.byazt.rfk.AbstractC9741dt.vf
                /* JADX INFO: renamed from: vf */
                public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                    if (interfaceC9740a instanceof C8041t) {
                        ((C8041t) interfaceC9740a).f34760dt = z;
                    }
                }
            });
            c9214tM26590vf.m43461vf(str, EnumC9866t.SHOWED);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m26588t(String str) {
        C9214t c9214tM26590vf = m26590vf();
        if (c9214tM26590vf != null) {
            c9214tM26590vf.m43461vf(str, EnumC9866t.CLICKED);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m26593vf(String str, final int i) {
        C9214t c9214tM26590vf = m26590vf();
        if (c9214tM26590vf != null) {
            c9214tM26590vf.m46970vf(str, new AbstractC9741dt.vf() { // from class: com.byazt.af.a.4
                @Override // com.byazt.rfk.AbstractC9741dt.vf
                /* JADX INFO: renamed from: vf */
                public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                    if (interfaceC9740a instanceof C8041t) {
                        ((C8041t) interfaceC9740a).f34762t = i;
                    }
                }
            });
            c9214tM26590vf.m43461vf(str, EnumC9866t.VISIBLED);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m26584a(String str, final int i) {
        C9214t c9214tM26590vf = m26590vf();
        if (c9214tM26590vf != null) {
            c9214tM26590vf.m46970vf(str, new AbstractC9741dt.vf() { // from class: com.byazt.af.a.5
                @Override // com.byazt.rfk.AbstractC9741dt.vf
                /* JADX INFO: renamed from: vf */
                public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                    if (interfaceC9740a instanceof C8041t) {
                        ((C8041t) interfaceC9740a).f34762t = i;
                    }
                }
            });
            c9214tM26590vf.m43461vf(str, EnumC9866t.INVISIBLED);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m26589t(String str, final int i) {
        C9214t c9214tM26590vf = m26590vf();
        if (c9214tM26590vf != null) {
            c9214tM26590vf.m46970vf(str, new AbstractC9741dt.vf() { // from class: com.byazt.af.a.6
                @Override // com.byazt.rfk.AbstractC9741dt.vf
                /* JADX INFO: renamed from: vf */
                public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                    if (interfaceC9740a instanceof C8041t) {
                        ((C8041t) interfaceC9740a).f34759a = i;
                    }
                }
            });
            c9214tM26590vf.m43461vf(str, EnumC9866t.END);
        }
        if (i == 1 || i == 2) {
            C6966dt.m26599a(str, i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C9214t m26590vf() {
        return (C9214t) C9742i.m46974vf(1);
    }

    /* JADX INFO: renamed from: dt */
    public static Object m26585dt(String str, int i) {
        Object obj;
        synchronized (f28139vf) {
            m26587i(str);
            obj = f28139vf.get(str).get(i);
        }
        return obj;
    }

    /* JADX INFO: renamed from: vf */
    public static void m26594vf(String str, int i, Object obj) {
        synchronized (f28139vf) {
            m26587i(str);
            f28139vf.get(str).put(i, obj);
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m26587i(String str) {
        synchronized (f28139vf) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (f28139vf.get(str) == null) {
                    f28139vf.put(str, new SparseArray<>());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m26586dt(String str) {
        synchronized (f28139vf) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                f28139vf.remove(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
