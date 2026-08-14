package com.anythink.core.common;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.anythink.core.api.ATAdFilter;
import com.anythink.core.api.ATRequestingInfo;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.AdError;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.api.IATAdFilter;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.C4808j;
import com.anythink.core.common.p114a.C4523c;
import com.anythink.core.common.p117d.AbstractC4554d;
import com.anythink.core.common.p117d.C4553c;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4601a;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4613al;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4625ax;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4658cc;
import com.anythink.core.common.p121h.C4659cd;
import com.anythink.core.common.p121h.C4667i;
import com.anythink.core.common.p121h.C4671m;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p190t.C5129d;
import com.anythink.core.common.p190t.InterfaceRunnableC5127b;
import com.anythink.core.common.p191u.C5159e;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5170aa;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5178ai;
import com.anythink.core.common.p202v.C5190d;
import com.anythink.core.common.p202v.C5197k;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.p204b.C5182a;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.common.p205w.C5228b;
import com.anythink.core.common.p205w.C5238d;
import com.anythink.core.common.p205w.C5239e;
import com.anythink.core.common.p205w.C5240f;
import com.anythink.core.common.p205w.C5241g;
import com.anythink.core.common.p205w.C5242h;
import com.anythink.core.common.p205w.C5244j;
import com.anythink.core.common.p205w.InterfaceC5237c;
import com.anythink.core.common.p205w.p206a.C5215a;
import com.anythink.core.common.p205w.p206a.p207a.C5219d;
import com.anythink.core.common.p205w.p206a.p208b.InterfaceC5224d;
import com.anythink.core.p102a.C4441c;
import com.anythink.core.p109c.C4504b;
import com.anythink.core.p109c.p113d.C4515c;
import com.anythink.core.p212d.C5250b;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p217mg.api.MgComparedResult;
import com.anythink.core.p217mg.p218a.C5283a;
import com.anythink.core.p217mg.p218a.InterfaceC5284b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.g */
/* JADX INFO: loaded from: classes2.dex */
public class C4595g {

    /* JADX INFO: renamed from: B */
    boolean f12193B;

    /* JADX INFO: renamed from: H */
    protected InterfaceRunnableC5127b f12199H;

    /* JADX INFO: renamed from: J */
    C5241g f12201J;

    /* JADX INFO: renamed from: K */
    C4523c.a f12202K;

    /* JADX INFO: renamed from: N */
    C4652bx f12205N;

    /* JADX INFO: renamed from: O */
    double f12206O;

    /* JADX INFO: renamed from: Q */
    C4652bx f12208Q;

    /* JADX INFO: renamed from: U */
    private C4600h f12212U;

    /* JADX INFO: renamed from: V */
    private boolean f12213V;

    /* JADX INFO: renamed from: b */
    protected WeakReference<Context> f12215b;

    /* JADX INFO: renamed from: c */
    protected int f12216c;

    /* JADX INFO: renamed from: e */
    protected C4659cd f12218e;

    /* JADX INFO: renamed from: f */
    protected String f12219f;

    /* JADX INFO: renamed from: g */
    protected String f12220g;

    /* JADX INFO: renamed from: h */
    Map<String, Object> f12221h;

    /* JADX INFO: renamed from: i */
    C4672n f12222i;

    /* JADX INFO: renamed from: j */
    protected C4619ar f12223j;

    /* JADX INFO: renamed from: k */
    protected C4553c f12224k;

    /* JADX INFO: renamed from: p */
    boolean f12229p;

    /* JADX INFO: renamed from: q */
    boolean f12230q;

    /* JADX INFO: renamed from: t */
    String f12233t;

    /* JADX INFO: renamed from: v */
    long f12235v;

    /* JADX INFO: renamed from: w */
    int f12236w;

    /* JADX INFO: renamed from: x */
    int f12237x;

    /* JADX INFO: renamed from: S */
    private final String f12210S = getClass().getSimpleName();

    /* JADX INFO: renamed from: d */
    protected String f12217d = "";

    /* JADX INFO: renamed from: l */
    boolean f12225l = false;

    /* JADX INFO: renamed from: m */
    boolean f12226m = false;

    /* JADX INFO: renamed from: n */
    boolean f12227n = false;

    /* JADX INFO: renamed from: o */
    protected boolean f12228o = false;

    /* JADX INFO: renamed from: r */
    boolean f12231r = false;

    /* JADX INFO: renamed from: s */
    boolean f12232s = false;

    /* JADX INFO: renamed from: y */
    Object f12238y = new Object();

    /* JADX INFO: renamed from: z */
    C4652bx f12239z = null;

    /* JADX INFO: renamed from: A */
    boolean f12192A = false;

    /* JADX INFO: renamed from: C */
    C4652bx f12194C = null;

    /* JADX INFO: renamed from: D */
    C4652bx f12195D = null;

    /* JADX INFO: renamed from: G */
    protected InterfaceRunnableC5127b f12198G = null;

    /* JADX INFO: renamed from: M */
    protected InterfaceRunnableC5127b f12204M = new InterfaceRunnableC5127b() { // from class: com.anythink.core.common.g.1
        @Override // java.lang.Runnable
        public final void run() {
            C5185d.m14395a().m14412d(new Runnable() { // from class: com.anythink.core.common.g.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    C4595g.this.m8704a();
                }
            });
        }
    };

    /* JADX INFO: renamed from: P */
    boolean f12207P = false;

    /* JADX INFO: renamed from: R */
    boolean f12209R = false;

    /* JADX INFO: renamed from: a */
    protected Context f12214a = C4569s.m8182b().m8317g();

    /* JADX INFO: renamed from: u */
    AdError f12234u = ErrorCode.getErrorCode(ErrorCode.noADError, "", "");

    /* JADX INFO: renamed from: E */
    protected Map<String, C5239e> f12196E = new ConcurrentHashMap();

    /* JADX INFO: renamed from: F */
    List<C4652bx> f12197F = Collections.synchronizedList(new ArrayList(3));

    /* JADX INFO: renamed from: I */
    C5244j f12200I = new C5244j();

    /* JADX INFO: renamed from: L */
    List<ATBaseAdAdapter> f12203L = new ArrayList();

    /* JADX INFO: renamed from: T */
    private final C5283a f12211T = new C5283a();

    /* JADX INFO: renamed from: com.anythink.core.common.g$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final int f12262a = 1;

        /* JADX INFO: renamed from: b */
        public static final int f12263b = 2;

        /* JADX INFO: renamed from: c */
        public static final int f12264c = 3;

        /* JADX INFO: renamed from: d */
        public static final int f12265d = 4;

        /* JADX INFO: renamed from: e */
        public static final int f12266e = 5;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m8658a(int i) {
        return i == 3 || i == 5;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m8671b(int i) {
        return i == 3 || i == 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public synchronized void m8687j() {
        try {
            C4655c c4655cM8621C = m8621C();
            this.f12232s = true;
            if (!this.f12228o && c4655cM8621C != null) {
                C4652bx unitGroupInfo = c4655cM8621C.m9859e() != null ? c4655cM8621C.m9859e().getUnitGroupInfo() : null;
                m8643a(unitGroupInfo, C5201o.m14603a(unitGroupInfo), true);
                m8706a(9, unitGroupInfo);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m8704a() {
        ConcurrentHashMap concurrentHashMap;
        try {
            this.f12200I.m14947a();
            synchronized (this.f12196E) {
                concurrentHashMap = new ConcurrentHashMap(this.f12196E);
            }
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                C5239e c5239e = (C5239e) ((Map.Entry) it.next()).getValue();
                if (c5239e != null) {
                    c5239e.m14851b();
                }
            }
            if (!this.f12228o) {
                this.f12228o = true;
                m8702y();
            }
            m8689l();
        } catch (Throwable th) {
            throw th;
        }
    }

    public C4595g(Context context) {
        this.f12215b = new WeakReference<>(context);
    }

    /* JADX INFO: renamed from: a */
    private void m8657a(Map<String, Object> map) {
        this.f12221h = map;
    }

    /* JADX INFO: renamed from: a */
    private void m8646a(C4672n c4672n) {
        this.f12222i = c4672n;
    }

    /* JADX INFO: renamed from: a */
    public final void m8708a(C4553c c4553c) {
        this.f12224k = c4553c;
    }

    /* JADX INFO: renamed from: a */
    public final void m8709a(C4619ar c4619ar) {
        this.f12223j = c4619ar;
    }

    /* JADX INFO: renamed from: k */
    private synchronized void m8688k() {
        if (this.f12229p) {
            this.f12201J.m14909b(this.f12222i);
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m8656a(List<C4652bx> list, int i) {
        if (!this.f12200I.m14948b() && !this.f12200I.m14949c() && list != null && list.size() != 0) {
            this.f12201J.m14901a(list);
            Iterator<C4652bx> it = list.iterator();
            while (it.hasNext()) {
                m8668b(it.next(), i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:3:0x0001, B:5:0x0010, B:7:0x001a, B:16:0x0033, B:18:0x0041, B:19:0x0050, B:21:0x0057, B:23:0x005d, B:12:0x0023, B:14:0x002b), top: B:28:0x0001 }] */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m8689l() {
        try {
            C4652bx c4652bxM14893a = this.f12201J.m14893a(false);
            C4652bx c4652bxM8696s = m8696s();
            if (!this.f12226m || this.f12237x < this.f12218e.m9913g() || C5197k.m14479a(c4652bxM14893a, c4652bxM8696s) > 0) {
                if (this.f12200I.m14949c() || this.f12200I.m14948b()) {
                    this.f12229p = true;
                    m8688k();
                    if (this.f12201J.m14927l() == 0) {
                        C5241g.m14866a(this.f12214a, this.f12220g);
                        C5241g.m14873a(this.f12220g);
                        m8695r();
                    }
                }
            }
            m8694q();
            if (this.f12229p || m8703z()) {
                m8695r();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m8644a(C4652bx c4652bx, int i) {
        this.f12201J.m14908b(c4652bx, i);
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m8672c(int i) {
        int iM14929n;
        try {
            if (i == 2) {
                iM14929n = this.f12201J.m14929n();
            } else {
                iM14929n = this.f12201J.m14928m();
            }
            if (iM14929n == 0) {
                m8656a(this.f12201J.m14906b(i), i);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m8642a(C4652bx c4652bx) {
        this.f12201J.m14907b(c4652bx);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0112 A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:5:0x000b, B:6:0x000f, B:8:0x0015, B:12:0x0024, B:14:0x002a, B:15:0x002e, B:17:0x0034, B:19:0x003c, B:21:0x0044, B:23:0x0050, B:25:0x0058, B:27:0x0060, B:30:0x006d, B:32:0x0074, B:35:0x007c, B:39:0x008c, B:43:0x0096, B:51:0x00a6, B:52:0x00a9, B:47:0x009e, B:49:0x00a2, B:54:0x00ab, B:57:0x00bb, B:80:0x0123, B:81:0x0129, B:61:0x00cd, B:76:0x00ef, B:78:0x0112, B:79:0x0114, B:65:0x00d5, B:58:0x00c2, B:42:0x0092, B:38:0x0088, B:83:0x012b), top: B:90:0x000b }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8714a(List<C4652bx> list, List<C4652bx> list2, List<C4652bx> list3, List<C4652bx> list4) {
        boolean zM14902a;
        String str;
        String str2;
        String str3;
        synchronized (this.f12238y) {
            if (list2 != null) {
                try {
                    Iterator<C4652bx> it = list2.iterator();
                    while (it.hasNext()) {
                        m8667b(it.next());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (list4 != null && !list4.isEmpty()) {
                for (C4652bx c4652bx : list4) {
                    if (c4652bx != null) {
                        try {
                            if (c4652bx.m9795n() == 22) {
                                this.f12201J.m14919f(c4652bx);
                                C5241g.m14870a(c4652bx, this.f12222i);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if (c4652bx != null && (c4652bx.m9566B() == -11 || c4652bx.m9566B() == -13)) {
                        this.f12201J.m14919f(c4652bx);
                        C5241g.m14878b(c4652bx, this.f12222i);
                    }
                }
            }
            if (list3 != null) {
                this.f12197F.addAll(list3);
            }
            if (list != null && list.size() != 0) {
                this.f12200I.m14952f();
                C4600h c4600h = this.f12212U;
                boolean zM8810e = c4600h == null ? false : c4600h.m8810e();
                C4600h c4600h2 = this.f12212U;
                boolean zM8809d = c4600h2 == null ? false : c4600h2.m8809d();
                if (!this.f12226m && ((zM8809d && zM8810e) || !this.f12225l || this.f12213V)) {
                    m8655a(list);
                    return;
                }
                C4652bx c4652bx2 = list.get(0);
                boolean zM14875a = C5241g.m14875a(c4652bx2, this.f12200I);
                if (zM8810e && !zM8809d) {
                    zM14902a = this.f12201J.m14902a(c4652bx2, false);
                } else {
                    zM14902a = this.f12201J.m14902a(c4652bx2, true);
                }
                if (zM14875a || zM14902a) {
                    if (!this.f12228o) {
                        str = "1";
                    } else {
                        str = this.f12227n ? "2" : "3";
                    }
                    String str4 = str;
                    if (zM14875a) {
                        str3 = "1";
                    } else if (!zM14902a) {
                        str2 = "1";
                        C5160f.m14080a(this.f12222i, c4652bx2.m9795n(), c4652bx2.m9576G(), C5201o.m14603a(c4652bx2), C5201o.m14620b(c4652bx2), str4, str2, c4652bx2.m9703bB(), c4652bx2.m9704bC());
                        if (c4652bx2.m9691av()) {
                            this.f12205N = c4652bx2;
                        }
                        m8679d(c4652bx2);
                        list.remove(0);
                        this.f12201J.m14898a(c4652bx2);
                        m8668b(c4652bx2, 3);
                    } else {
                        str3 = "2";
                    }
                    str2 = str3;
                    C5160f.m14080a(this.f12222i, c4652bx2.m9795n(), c4652bx2.m9576G(), C5201o.m14603a(c4652bx2), C5201o.m14620b(c4652bx2), str4, str2, c4652bx2.m9703bB(), c4652bx2.m9704bC());
                    if (c4652bx2.m9691av()) {
                    }
                    m8679d(c4652bx2);
                    list.remove(0);
                    this.f12201J.m14898a(c4652bx2);
                    m8668b(c4652bx2, 3);
                }
                m8655a(list);
                m8623E();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m8655a(List<C4652bx> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        for (C4652bx c4652bx : list) {
            m8679d(c4652bx);
            m8644a(c4652bx, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m8667b(C4652bx c4652bx) {
        this.f12234u.putNetworkErrorMsg(c4652bx.m9576G(), c4652bx.m9795n(), c4652bx.m9799o(), ErrorCode.getErrorCode(ErrorCode.noADError, "", c4652bx.m9588M()));
        this.f12201J.m14912c(c4652bx);
    }

    /* JADX INFO: renamed from: c */
    private void m8675c(C4652bx c4652bx) {
        if (c4652bx != null) {
            try {
                if (c4652bx.m9795n() == 22) {
                    this.f12201J.m14919f(c4652bx);
                    C5241g.m14870a(c4652bx, this.f12222i);
                }
            } catch (Exception unused) {
                return;
            }
        }
        if (c4652bx != null) {
            if (c4652bx.m9566B() == -11 || c4652bx.m9566B() == -13) {
                this.f12201J.m14919f(c4652bx);
                C5241g.m14878b(c4652bx, this.f12222i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m8679d(C4652bx c4652bx) {
        this.f12201J.m14914d(c4652bx);
        C5241g.m14867a(this.f12214a, this.f12220g, this.f12219f, null, c4652bx);
        this.f12201J.m14917e(c4652bx);
        this.f12201J.m14912c(c4652bx);
        m8686g(c4652bx);
    }

    /* JADX INFO: renamed from: a */
    public final void m8711a(C5242h c5242h) {
        this.f12201J = new C5241g(c5242h, this.f12200I);
        this.f12226m = c5242h.f18027i;
        this.f12219f = c5242h.f18020b;
        this.f12220g = c5242h.f18019a;
        this.f12218e = c5242h.f18021c;
        this.f12216c = c5242h.f18028j;
        this.f12233t = C5241g.m14880c(c5242h.f18022d);
        this.f12213V = c5242h.f18035q;
    }

    /* JADX INFO: renamed from: a */
    public final void m8710a(C4600h c4600h) {
        this.f12212U = c4600h;
        this.f12235v = SystemClock.elapsedRealtime();
        C5129d.m13894a().mo13889a(this.f12204M, this.f12218e.m9914h(), false);
        if (this.f12218e.m9915i() >= 0) {
            this.f12198G = new AnonymousClass3();
            C5129d.m13894a().mo13889a(this.f12198G, this.f12218e.m9915i(), false);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8715b() {
        this.f12225l = true;
        long jM14892a = this.f12201J.m14892a(this.f12226m, this.f12218e.m9907a().m15609K());
        if (jM14892a > -1) {
            this.f12199H = new AnonymousClass4();
        }
        if (this.f12201J.m14920g() && this.f12226m) {
            m8698u();
        }
        m8656a(this.f12201J.m14933r(), 1);
        if (this.f12199H != null) {
            C5129d.m13894a().mo13889a(this.f12199H, jM14892a, false);
        }
        if (this.f12202K != null) {
            C4672n c4672nM10210ag = this.f12222i.m10210ag();
            C5177ah.m14337a(c4672nM10210ag, this.f12202K.m7831d(), 0, true);
            this.f12202K.m7828a(this.f12219f, c4672nM10210ag);
        }
    }

    /* JADX INFO: renamed from: m */
    private void m8690m() {
        if (this.f12202K != null) {
            C4672n c4672nM10210ag = this.f12222i.m10210ag();
            C5177ah.m14337a(c4672nM10210ag, this.f12202K.m7831d(), 0, true);
            this.f12202K.m7828a(this.f12219f, c4672nM10210ag);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.g$3, reason: invalid class name */
    public class AnonymousClass3 implements InterfaceRunnableC5127b {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C4595g.this.f12198G = null;
            C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.g.3.1
                @Override // java.lang.Runnable
                public final void run() {
                    C4595g.this.m8687j();
                }
            }, 2);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m8691n() {
        if (this.f12218e.m9915i() >= 0) {
            this.f12198G = new AnonymousClass3();
            C5129d.m13894a().mo13889a(this.f12198G, this.f12218e.m9915i(), false);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m8626a(long j) {
        if (this.f12199H != null) {
            C5129d.m13894a().mo13889a(this.f12199H, j, false);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.g$4, reason: invalid class name */
    public class AnonymousClass4 implements InterfaceRunnableC5127b {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C4595g.this.m8693p();
        }
    }

    /* JADX INFO: renamed from: o */
    private InterfaceRunnableC5127b m8692o() {
        return new AnonymousClass4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public synchronized void m8693p() {
        if (!this.f12228o && this.f12201J.m14915e() > 0) {
            this.f12199H = null;
            C4652bx c4652bxM14918f = this.f12201J.m14918f();
            this.f12201J.m14898a(c4652bxM14918f);
            m8668b(c4652bxM14918f, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m8668b(final C4652bx c4652bx, final int i) {
        final C5239e c5239e = new C5239e(c4652bx, i);
        final String strM14846a = c5239e.m14846a();
        this.f12196E.put(strM14846a, c5239e);
        this.f12201J.m14897a(1, i);
        C5182a.m14379a().m14381a(new Runnable() { // from class: com.anythink.core.common.g.5
            @Override // java.lang.Runnable
            public final void run() {
                String string;
                C5228b c5228b;
                synchronized (C4595g.this) {
                    try {
                        if (C4595g.this.f12200I.m14948b()) {
                            C4595g.this.f12196E.remove(strM14846a);
                            return;
                        }
                        if (C5178ai.m14349a(c4652bx) && TextUtils.isEmpty(C5125t.m13864a().m13869a(C4595g.this.f12220g, c4652bx.m9795n()))) {
                            C5125t.m13864a().m13870a(C4595g.this.f12220g, c4652bx.m9795n(), c4652bx.m9811r());
                        }
                        boolean zM8658a = C4595g.m8658a(i);
                        C4672n c4672nM10210ag = C4595g.this.f12222i.m10210ag();
                        if (zM8658a) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(c4652bx.m9795n());
                            string = sb.toString();
                        } else {
                            string = C4595g.this.f12233t;
                        }
                        c4672nM10210ag.m10332s(string);
                        C5177ah.m14337a(c4672nM10210ag, c4652bx, C4595g.this.f12236w, true);
                        c4672nM10210ag.m10319p(SystemClock.elapsedRealtime() - C4595g.this.f12235v);
                        if (C4595g.this.m8660a(c4672nM10210ag, c4652bx, i, strM14846a)) {
                            return;
                        }
                        boolean zM14876a = C5241g.m14876a(C4595g.this.f12220g, c4652bx, c4672nM10210ag);
                        C4595g.this.f12236w++;
                        if (zM14876a) {
                            C5228b c5228b2 = new C5228b();
                            c5228b2.f17931c = 6;
                            c5228b2.f17932d = ErrorCode.getErrorCode(ErrorCode.noADError, "", "Bid result has expired.");
                            c5228b2.f17933e = 0L;
                            c5228b2.f17934f = c4672nM10210ag;
                            c5228b2.f17935g = c4652bx;
                            C4595g.this.m8713a(strM14846a, c5228b2);
                            return;
                        }
                        ATAdFilter aTAdFilterM8344u = C4569s.m8182b().m8344u(C4595g.this.f12220g);
                        if (aTAdFilterM8344u != null) {
                            int iM14637e = C5201o.m14637e(c4652bx.m9783k());
                            AdError adErrorDoFilter = aTAdFilterM8344u.doFilter(new C4658cc(0, String.valueOf(c4652bx.m9795n()), String.valueOf(iM14637e), C5201o.m14603a(c4652bx), C5178ai.m14347a(c4652bx, (ATBaseAdAdapter) null), c4652bx));
                            if (adErrorDoFilter != null) {
                                c5228b = new C5228b();
                                c5228b.f17931c = 35;
                                String code = adErrorDoFilter.getCode();
                                code.hashCode();
                                switch (code) {
                                    case "2032":
                                        c5228b.f17931c = 36;
                                        break;
                                    case "2033":
                                        c5228b.f17931c = 37;
                                        break;
                                    case "2034":
                                        c5228b.f17931c = 38;
                                        break;
                                }
                                c4652bx.m9777i(adErrorDoFilter.getPlatformMSG());
                                c4652bx.m9784k(-13);
                                c4672nM10210ag.m10313o(c4652bx.m9707bF());
                                c4672nM10210ag.m10133D(c4652bx.m9708bG());
                                c5228b.f17932d = adErrorDoFilter;
                                c5228b.f17933e = 0L;
                                c5228b.f17934f = c4672nM10210ag;
                                C4652bx c4652bx2 = c4652bx;
                                c5228b.f17935g = c4652bx2;
                                if (c4652bx2.m9827w()) {
                                    C4595g.m8639a(c4652bx.m9612Y(), c4652bx, c4672nM10210ag);
                                }
                                C4595g.this.m8713a(strM14846a, c5228b);
                                return;
                            }
                        }
                        int iM9692aw = c4652bx.m9692aw();
                        if (iM9692aw <= 0) {
                            C4595g c4595g = C4595g.this;
                            if (c4595g.f12227n && c4595g.f12237x < c4595g.f12218e.m9913g()) {
                                c4672nM10210ag.f13469t = 5;
                            }
                        } else {
                            c4672nM10210ag.f13469t = iM9692aw;
                        }
                        C4595g.m8636a(C4595g.this, c5239e, c4672nM10210ag, c4652bx);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m8639a(C4605ad c4605ad, C4652bx c4652bx, C4672n c4672n) {
        if (c4605ad != null) {
            C4625ax c4625ax = new C4625ax(9, c4652bx, c4672n, c4605ad.getSortPrice());
            if (c4652bx != null) {
                int iM9706bE = c4652bx.m9706bE();
                if (iM9706bE == 1) {
                    c4625ax.m9144d(c4652bx.m9695az());
                } else if (iM9706bE == 2) {
                    c4625ax.m9139b(c4652bx.m9708bG());
                    c4625ax.m9144d(c4652bx.m9707bF());
                }
            }
            C4515c.m7690a(c4605ad, c4625ax, true, 37);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m8641a(C4625ax c4625ax, C4652bx c4652bx) {
        if (c4652bx != null) {
            int iM9706bE = c4652bx.m9706bE();
            if (iM9706bE == 1) {
                c4625ax.m9144d(c4652bx.m9695az());
            } else if (iM9706bE == 2) {
                c4625ax.m9139b(c4652bx.m9708bG());
                c4625ax.m9144d(c4652bx.m9707bF());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized boolean m8660a(C4672n c4672n, C4652bx c4652bx, int i, String str) {
        C4667i c4667iM13882c = C5125t.m13864a().m13882c(this.f12220g);
        if (c4667iM13882c == null || !c4667iM13882c.m10036a(c4652bx)) {
            return false;
        }
        C5170aa.m14275a(this.f12220g, c4672n, "Can't Load On Showing", c4652bx, -1, -1);
        C5160f.m14078a(c4672n, 7, ErrorCode.getErrorCode(ErrorCode.loadInShowingFilter, "", "Can't Load On Showing"));
        C5125t.m13864a().m13873a(this.f12220g, c4667iM13882c.m10035a(), this.f12219f);
        this.f12201J.m14899a(c4652bx, i);
        m8642a(c4652bx);
        this.f12201J.m14896a(i);
        this.f12196E.remove(str);
        this.f12201J.m14897a(-1, i);
        m8656a(this.f12201J.m14906b(i), i);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m8652a(C5239e c5239e, C4672n c4672n, C4652bx c4652bx) {
        C5238d c5238d = new C5238d();
        c5238d.f17948a = this.f12214a;
        c5238d.f17949b = this.f12215b;
        c5238d.f17950c = this.f12219f;
        c5238d.f17951d = this.f12220g;
        c5238d.f17952e = this.f12218e.m9907a();
        c5238d.f17953f = this.f12221h;
        c5238d.f17954g = this.f12236w;
        c5238d.f17955h = c4672n;
        c5238d.f17956i = this.f12201J.m14932q();
        c5239e.m14850a(c5238d);
        c5239e.m14849a(new AnonymousClass6(c4652bx));
        c5239e.m14848a(this.f12195D);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.g$6, reason: invalid class name */
    public class AnonymousClass6 implements InterfaceC5237c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4652bx f12253a;

        public AnonymousClass6(C4652bx c4652bx) {
            this.f12253a = c4652bx;
        }

        @Override // com.anythink.core.common.p205w.InterfaceC5237c
        /* JADX INFO: renamed from: a */
        public final void mo8724a(C4672n c4672n) {
            C5159e.m14054a(C4595g.this.f12214a);
            C5159e.m14055a(1, c4672n);
            C5170aa.m14274a(c4672n, C4559i.s.f11484a, C4559i.s.f11498o, "");
        }

        @Override // com.anythink.core.common.p205w.InterfaceC5237c
        /* JADX INFO: renamed from: a */
        public final void mo8725a(C4672n c4672n, ATBaseAdAdapter aTBaseAdAdapter) {
            C4595g.m8634a(C4595g.this, c4672n, aTBaseAdAdapter);
            if (this.f12253a.m9652aR() == 1) {
                C4595g.m8631a(C4595g.this, aTBaseAdAdapter);
            }
        }

        @Override // com.anythink.core.common.p205w.InterfaceC5237c
        /* JADX INFO: renamed from: a */
        public final void mo8723a(ATBaseAdAdapter aTBaseAdAdapter, String str) {
            C4595g.this.m8707a(aTBaseAdAdapter, str);
        }

        @Override // com.anythink.core.common.p205w.InterfaceC5237c
        /* JADX INFO: renamed from: a */
        public final void mo8726a(String str) {
            C4595g.this.m8653a(str);
            if (this.f12253a.m9652aR() == 1) {
                C4595g.this.m8622D();
            }
        }

        @Override // com.anythink.core.common.p205w.InterfaceC5237c
        /* JADX INFO: renamed from: a */
        public final void mo8727a(String str, ATBaseAdAdapter aTBaseAdAdapter, C4652bx c4652bx, C4655c c4655c) {
            C4595g.this.m8654a(str, aTBaseAdAdapter, c4655c.m9860f(), c4652bx);
        }

        @Override // com.anythink.core.common.p205w.InterfaceC5237c
        /* JADX INFO: renamed from: a */
        public final void mo8729a(String str, ATBaseAdAdapter aTBaseAdAdapter, BaseAd... baseAdArr) {
            IATAdFilter iATAdFilterM8336q = C4569s.m8182b().m8336q(C4595g.this.f12220g);
            BaseAd baseAd = (baseAdArr == null || baseAdArr.length <= 0) ? null : baseAdArr[0];
            if (iATAdFilterM8336q != null && iATAdFilterM8336q.isAdFilter(C4561k.m8131a(aTBaseAdAdapter, 3), baseAd)) {
                C5228b c5228b = new C5228b();
                c5228b.f17931c = 8;
                c5228b.f17933e = aTBaseAdAdapter.getTrackingInfo().m10200ab();
                c5228b.f17932d = ErrorCode.getErrorCode(ErrorCode.adSourceNotFilledError, "", "");
                c5228b.f17934f = aTBaseAdAdapter.getTrackingInfo();
                c5228b.f17935g = aTBaseAdAdapter.getUnitGroupInfo();
                C4595g.this.m8713a(str, c5228b);
            } else {
                C4595g.this.m8712a(str, aTBaseAdAdapter, baseAdArr != null ? Arrays.asList(baseAdArr) : null);
            }
            if (this.f12253a.m9652aR() == 1) {
                C4595g.m8664b(C4595g.this, aTBaseAdAdapter);
            }
        }

        @Override // com.anythink.core.common.p205w.InterfaceC5237c
        /* JADX INFO: renamed from: a */
        public final void mo8728a(String str, ATBaseAdAdapter aTBaseAdAdapter, C5228b c5228b) {
            C4595g.this.m8713a(str, c5228b);
            if (aTBaseAdAdapter == null || aTBaseAdAdapter.getUnitGroupInfo() == null) {
                return;
            }
            aTBaseAdAdapter.getUnitGroupInfo();
            if (this.f12253a.m9652aR() == 1) {
                C4595g.m8664b(C4595g.this, aTBaseAdAdapter);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m8649a(C4672n c4672n, ATBaseAdAdapter aTBaseAdAdapter) {
        C4553c c4553c = this.f12224k;
        if (c4553c != null) {
            c4553c.onAdSourceAttempt(c4672n);
        }
        if (aTBaseAdAdapter != null) {
            m8647a(c4672n, (AdError) null, C5215a.b.f17884a, aTBaseAdAdapter.getUnitGroupInfo());
        }
        if (aTBaseAdAdapter != null) {
            C5190d.m14431a().m14441a(c4672n, aTBaseAdAdapter.getUnitGroupInfo(), 3);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m8669b(C4672n c4672n, ATBaseAdAdapter aTBaseAdAdapter) {
        C4553c c4553c = this.f12224k;
        if (c4553c != null) {
            c4553c.onAdSourceLoadFilled(c4672n);
        }
        m8647a(c4672n, (AdError) null, C5215a.b.f17885b, aTBaseAdAdapter.getUnitGroupInfo());
        C5190d.m14431a().m14441a(c4672n, aTBaseAdAdapter.getUnitGroupInfo(), 4);
    }

    /* JADX INFO: renamed from: a */
    private void m8648a(C4672n c4672n, AdError adError, C4652bx c4652bx) {
        C4553c c4553c = this.f12224k;
        if (c4553c != null) {
            c4553c.onAdSourceLoadFail(c4672n, adError);
        }
        m8647a(c4672n, adError, C5215a.b.f17886c, c4652bx);
    }

    /* JADX INFO: renamed from: a */
    private void m8647a(C4672n c4672n, AdError adError, int i, C4652bx c4652bx) {
        String platformCode;
        String platformMSG;
        if (c4672n == null) {
            return;
        }
        if (c4672n.m10147K() && i == C5215a.b.f17884a) {
            return;
        }
        InterfaceC5224d interfaceC5224d = (InterfaceC5224d) C5219d.m14794a(c4672n.m9532aO(), InterfaceC5224d.class);
        if (interfaceC5224d != null) {
            if (adError == null) {
                platformCode = "";
                platformMSG = "";
            } else {
                platformCode = adError.getPlatformCode();
                platformMSG = adError.getPlatformMSG();
            }
            interfaceC5224d.mo14787a(C4613al.m9002a(c4672n, platformCode, platformMSG, i));
        }
        C4441c.m7356a();
        if (i == C5215a.b.f17884a) {
            C4441c.m7360a(this.f12214a, c4652bx, c4672n.m9532aO());
            return;
        }
        if (i == C5215a.b.f17886c) {
            C4441c.m7363b(this.f12214a, c4652bx, c4672n.m9532aO());
        } else if (i == C5215a.b.f17885b) {
            Context context = this.f12214a;
            c4672n.m9532aO();
            C4441c.m7362b(context, c4652bx);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m8654a(String str, ATBaseAdAdapter aTBaseAdAdapter, BaseAd baseAd, C4652bx c4652bx) {
        C5239e c5239eRemove = this.f12196E.remove(str);
        if (c5239eRemove == null) {
            return;
        }
        m8651a(c5239eRemove, aTBaseAdAdapter, c4652bx, aTBaseAdAdapter.getTrackingInfo(), true, baseAd);
        m8642a(c4652bx);
        m8697t();
        m8669b(aTBaseAdAdapter.getTrackingInfo(), aTBaseAdAdapter);
        c4652bx.m9576G();
        m8650a(c5239eRemove);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d8 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:5:0x0008, B:8:0x0013, B:12:0x0021, B:14:0x0031, B:16:0x0037, B:19:0x0044, B:21:0x0058, B:23:0x0062, B:24:0x0065, B:26:0x0079, B:28:0x008c, B:30:0x0091, B:32:0x0097, B:34:0x009d, B:36:0x00a5, B:40:0x00b3, B:42:0x00bb, B:45:0x00c7, B:46:0x00d2, B:48:0x00ef, B:47:0x00d8, B:27:0x0083), top: B:53:0x0008 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m8712a(String str, ATBaseAdAdapter aTBaseAdAdapter, List<? extends BaseAd> list) {
        BaseAd[] baseAdArr;
        MgComparedResult mgComparedResultM15814a;
        if (aTBaseAdAdapter != null) {
            try {
                aTBaseAdAdapter.getTrackingInfo().m10150M();
            } catch (Throwable th) {
                throw th;
            }
        }
        C5239e c5239eRemove = this.f12196E.remove(str);
        if (c5239eRemove == null) {
            return;
        }
        C4672n trackingInfo = aTBaseAdAdapter.getTrackingInfo();
        C4652bx unitGroupInfo = aTBaseAdAdapter.getUnitGroupInfo();
        m8642a(unitGroupInfo);
        m8697t();
        if (list == null || list.size() <= 0) {
            baseAdArr = null;
        } else {
            baseAdArr = new BaseAd[list.size()];
            list.toArray(baseAdArr);
        }
        m8651a(c5239eRemove, aTBaseAdAdapter, unitGroupInfo, trackingInfo, false, baseAdArr);
        if (unitGroupInfo.m9592O() != -1 && trackingInfo.m10198aa() > 0) {
            C5160f.m14075a(trackingInfo);
        }
        m8683e(unitGroupInfo);
        m8669b(aTBaseAdAdapter.getTrackingInfo(), aTBaseAdAdapter);
        if (C5201o.m14637e(unitGroupInfo.m9783k()) == 0) {
            this.f12222i.m10250c(SystemClock.elapsedRealtime());
        } else {
            this.f12222i.m10243b(SystemClock.elapsedRealtime());
        }
        C5283a c5283a = this.f12211T;
        if (c5283a == null || (mgComparedResultM15814a = c5283a.m15814a()) == null || !mgComparedResultM15814a.isMgWin()) {
            C4520a.m7776a().m7797a(this.f12220g, aTBaseAdAdapter, list, C5178ai.m14352c(unitGroupInfo), this.f12218e.m9922p());
        } else {
            double uSDEcpm = mgComparedResultM15814a.getMgAdInfo() != null ? mgComparedResultM15814a.getMgAdInfo().getUSDEcpm() : 0.0d;
            if (uSDEcpm > 0.0d && C5201o.m14603a(unitGroupInfo) < uSDEcpm) {
                C4605ad c4605adM9612Y = unitGroupInfo.m9612Y();
                if (unitGroupInfo.m9827w() && c4605adM9612Y != null) {
                    C4515c.m7690a(c4605adM9612Y, new C4625ax(2, unitGroupInfo, trackingInfo), true, 35);
                }
                C5160f.m14171b(trackingInfo, "1");
            }
        }
        C5159e.m14054a(this.f12214a);
        C5159e.m14055a(2, trackingInfo);
        C5170aa.m14274a(trackingInfo, C4559i.s.f11485b, C4559i.s.f11496m, "");
        m8650a(c5239eRemove);
    }

    /* JADX INFO: renamed from: e */
    private synchronized void m8683e(C4652bx c4652bx) {
        if (this.f12200I.m14948b()) {
            return;
        }
        if (this.f12222i.m10219ak()) {
            return;
        }
        C5241g.m14883i(c4652bx);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m8645a(C4652bx c4652bx, C4672n c4672n) {
        C5241g.m14882d(c4652bx, c4672n);
    }

    /* JADX INFO: renamed from: q */
    private synchronized void m8694q() {
        final C4605ad c4605adM9612Y;
        if (!this.f12200I.m14953g() && this.f12200I.m14951e()) {
            if (this.f12200I.m14948b()) {
                return;
            }
            if (this.f12222i.m10219ak()) {
                return;
            }
            final C4652bx c4652bxM14905b = this.f12201J.m14905b(this.f12226m);
            if (c4652bxM14905b != null && (c4605adM9612Y = c4652bxM14905b.m9612Y()) != null) {
                this.f12200I.m14954h();
                C5283a c5283a = this.f12211T;
                if (c5283a != null) {
                    MgComparedResult mgComparedResultM15814a = c5283a.m15814a();
                    if (mgComparedResultM15814a == null) {
                        this.f12211T.m15816a(new InterfaceC5284b() { // from class: com.anythink.core.common.g.7
                            @Override // com.anythink.core.p217mg.p218a.InterfaceC5284b
                            /* JADX INFO: renamed from: a */
                            public final void mo8730a(MgComparedResult mgComparedResult) {
                                C4595g.m8666b(c4605adM9612Y, c4652bxM14905b, mgComparedResult);
                            }
                        });
                        return;
                    } else {
                        m8666b(c4605adM9612Y, c4652bxM14905b, mgComparedResultM15814a);
                        return;
                    }
                }
                m8666b(c4605adM9612Y, c4652bxM14905b, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m8666b(C4605ad c4605ad, C4652bx c4652bx, MgComparedResult mgComparedResult) {
        int i;
        if (mgComparedResult == null) {
            i = 2;
        } else if (mgComparedResult.isMgWin()) {
            i = 0;
        } else if (mgComparedResult.isCompared()) {
            i = 34;
        }
        if (i > 0) {
            C4515c.m7691a(c4605ad, c4652bx, i);
        }
    }

    /* JADX INFO: renamed from: r */
    private synchronized void m8695r() {
        if (this.f12200I.m14951e()) {
            if (this.f12200I.m14948b()) {
                return;
            }
            this.f12201J.m14900a(this.f12222i.m10210ag());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m8651a(C5239e c5239e, ATBaseAdAdapter aTBaseAdAdapter, C4652bx c4652bx, C4672n c4672n, boolean z, BaseAd... baseAdArr) {
        Map<String, Object> internalNetworkInfoMap;
        BaseAd baseAd;
        try {
            if (c4672n.m10277h() == null || c4672n.m10277h().isEmpty()) {
                if (baseAdArr != null && baseAdArr.length > 0 && (baseAd = baseAdArr[0]) != null) {
                    internalNetworkInfoMap = baseAd.getNetworkInfoMap();
                } else {
                    internalNetworkInfoMap = aTBaseAdAdapter.getInternalNetworkInfoMap();
                }
                c4672n.m10193a(internalNetworkInfoMap);
            }
        } catch (Exception unused) {
        }
        c4672n.m10306m(C5178ai.m14347a(c4652bx, aTBaseAdAdapter));
        double dM14603a = c5239e.m14854e() != 2 ? C5201o.m14603a(c4652bx) : 0.0d;
        m8643a(c4652bx, dM14603a, z);
        C4515c.m7689a(aTBaseAdAdapter, c4652bx, c4672n, baseAdArr);
        this.f12201J.m14923h(c4652bx);
        double d = this.f12206O;
        if (d <= 0.0d) {
            c4672n.f13471v = 0;
        } else if (d < dM14603a) {
            c4672n.f13471v = 2;
        } else {
            c4672n.f13471v = 1;
        }
        C5241g.m14867a(this.f12214a, this.f12220g, this.f12219f, c4652bx, null);
    }

    /* JADX INFO: renamed from: a */
    private void m8650a(C5239e c5239e) {
        boolean zM14853d = c5239e.m14853d();
        if (zM14853d) {
            this.f12201J.m14897a(-1, c5239e.m14854e());
        }
        m8670b(c5239e);
        m8676c(c5239e);
        if (this.f12202K != null && this.f12201J.m14904b().m8829a() != this.f12202K.m7831d() && C5197k.m14479a(this.f12239z, this.f12202K.m7831d()) <= 0) {
            this.f12202K.m7830c();
        }
        if (!zM14853d) {
            m8689l();
            return;
        }
        this.f12201J.m14896a(c5239e.m14854e());
        m8656a(this.f12201J.m14906b(c5239e.m14854e()), c5239e.m14854e());
        m8689l();
    }

    /* JADX INFO: renamed from: b */
    private void m8670b(C5239e c5239e) {
        if (c5239e.m14852c() == null || !c5239e.m14852c().booleanValue() || c5239e.m14854e() == 2 || !c5239e.m14852c().booleanValue()) {
            return;
        }
        this.f12237x++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001e, code lost:
    
        if (r2.f12232s == false) goto L41;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m8676c(C5239e c5239e) {
        try {
            C4652bx c4652bxM8696s = m8696s();
            if (this.f12192A) {
                if (!this.f12226m) {
                    if (this.f12231r) {
                    }
                }
                if (C5197k.m14479a(this.f12239z, c4652bxM8696s) > 0) {
                }
                if (!this.f12228o) {
                    m8706a(-1, this.f12239z);
                } else {
                    m8680d(c5239e);
                }
                m8699v();
                return;
            }
            if (this.f12226m) {
                if (this.f12209R) {
                    return;
                }
                if (this.f12199H == null || !m8619A()) {
                    if (m8703z() && !this.f12228o) {
                        m8702y();
                    }
                } else {
                    C5129d.m13894a().mo13887a(this.f12199H);
                    this.f12199H.run();
                    this.f12199H = null;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    private synchronized void m8680d(C5239e c5239e) {
        C4652bx c4652bx;
        ATRequestingInfo aTRequestingInfoM14916e;
        if (this.f12207P) {
            C4619ar c4619ar = this.f12223j;
            if (c4619ar != null) {
                c4619ar.f12587f = null;
            }
            return;
        }
        C4619ar c4619ar2 = this.f12223j;
        if (c4619ar2 != null && c4619ar2.f12587f != null) {
            if (this.f12194C == null) {
                c4652bx = this.f12239z;
            } else if (c5239e == null || c5239e.m14855f() == null || c5239e.m14852c() == null) {
                z = false;
                c4652bx = null;
            } else {
                C4652bx c4652bxM14855f = c5239e.m14855f();
                z = C5197k.m14479a(c4652bxM14855f, this.f12194C) < 0 && c5239e.m14852c().booleanValue();
                c4652bx = c4652bxM14855f;
            }
            if (z) {
                this.f12194C = c4652bx;
                aTRequestingInfoM14916e = this.f12201J.m14916e(c4652bx, this.f12222i);
                if (aTRequestingInfoM14916e != null) {
                    this.f12223j.f12587f.onAdMultipleLoaded(aTRequestingInfoM14916e);
                }
            } else {
                aTRequestingInfoM14916e = null;
            }
            if (aTRequestingInfoM14916e == null && this.f12201J.m14903a(this.f12226m, this.f12194C)) {
                this.f12223j.f12587f.onAdMultipleLoaded(null);
                this.f12223j.f12587f = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public C4652bx m8696s() {
        C4652bx c4652bxM14865a;
        if (this.f12218e.m9916j() == 2) {
            synchronized (this.f12196E) {
                c4652bxM14865a = C5241g.m14865a(this.f12196E);
            }
        } else {
            c4652bxM14865a = null;
        }
        C4652bx c4652bxM14936u = this.f12201J.m14936u();
        return C5197k.m14479a(c4652bxM14865a, c4652bxM14936u) < 0 ? c4652bxM14865a : c4652bxM14936u;
    }

    /* JADX INFO: renamed from: t */
    private synchronized void m8697t() {
        this.f12201J.m14922h();
        if (this.f12199H != null) {
            C5129d.m13894a().mo13887a(this.f12199H);
            this.f12199H = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8706a(final int i, C4652bx c4652bx) {
        boolean z;
        m8697t();
        if (this.f12198G != null) {
            C5129d.m13894a().mo13887a(this.f12198G);
            this.f12198G = null;
        }
        C4523c.a aVar = this.f12202K;
        if (aVar != null && ((aVar.m7831d() == this.f12201J.m14904b().m8829a() || C5197k.m14479a(this.f12202K.m7831d(), this.f12239z) < 0) && this.f12202K.m7829b())) {
            m8643a(this.f12202K.m7831d(), C5201o.m14603a(this.f12202K.m7831d()), true);
            i = this.f12202K.m7831d().m9738bz() ? 13 : 11;
        }
        C4652bx c4652bx2 = this.f12239z;
        if (c4652bx2 != null && c4652bx2.m9738bz()) {
            i = 13;
        }
        if (i != 5 && i != 13) {
            switch (i) {
                case 9:
                case 10:
                case 11:
                    z = true;
                    break;
                default:
                    z = false;
                    break;
            }
        } else {
            z = true;
        }
        this.f12228o = true;
        this.f12227n = true;
        if (this.f12204M != null) {
            C5129d.m13894a().mo13887a(this.f12204M);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.f12235v;
        final C4672n c4672nM10210ag = this.f12222i.m10210ag();
        c4672nM10210ag.m10246b(true);
        c4672nM10210ag.m10331s(j);
        c4672nM10210ag.m10305m(jElapsedRealtime);
        if (this.f12193B) {
            c4672nM10210ag.m10242b(2);
        } else {
            c4672nM10210ag.m10242b(1);
        }
        if (z) {
            c4672nM10210ag.m10149L(i);
        }
        if (c4652bx != null) {
            c4672nM10210ag.m10188a(c4652bx);
        }
        C5241g.m14866a(this.f12214a, this.f12220g);
        C5241g.m14873a(this.f12220g);
        C5283a c5283a = this.f12211T;
        if (c5283a != null) {
            c5283a.m15816a(new InterfaceC5284b() { // from class: com.anythink.core.common.g.8
                @Override // com.anythink.core.p217mg.p218a.InterfaceC5284b
                /* JADX INFO: renamed from: a */
                public final void mo8730a(MgComparedResult mgComparedResult) {
                    int i2;
                    if (mgComparedResult != null) {
                        i2 = mgComparedResult.isCpTimeout() ? 3 : 2;
                    } else {
                        i2 = 0;
                    }
                    C5160f.m14170b(c4672nM10210ag, i2);
                    if (mgComparedResult != null && mgComparedResult.isMgWin()) {
                        C4520a.m7776a().m7804c(C4595g.this.f12220g);
                        C4595g.this.f12234u = ErrorCode.getErrorCode(ErrorCode.compareFailedError, "", "");
                        C4652bx c4652bxM8696s = C4595g.this.m8696s();
                        MgComparedResult mgComparedResultM15814a = C4595g.this.f12211T.m15814a();
                        if (C5201o.m14603a(c4652bxM8696s) <= ((mgComparedResultM15814a == null || mgComparedResultM15814a.getMgAdInfo() == null) ? 0.0d : mgComparedResultM15814a.getMgAdInfo().getUSDEcpm())) {
                            c4652bxM8696s = null;
                        }
                        C4595g.this.m8685f(c4652bxM8696s);
                        return;
                    }
                    C5159e.m14054a(C4595g.this.f12214a);
                    C5159e.m14055a(12, c4672nM10210ag);
                    C4595g.m8630a(C4595g.this, i);
                }
            });
            this.f12211T.m15815a(this.f12223j, this.f12208Q);
        } else {
            this.f12234u = ErrorCode.getErrorCode(ErrorCode.noADError, "", "The MgComparePriceHandler can not be null.");
            m8685f((C4652bx) null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0099  */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m8678d(int i) {
        C4659cd c4659cd;
        C5273l c5273lM9907a;
        m8698u();
        if (this.f12207P) {
            return;
        }
        C5170aa.m14277a("Mediation", "placementId:" + this.f12220g + ";result_callback:success;loadType:" + this.f12223j.f12584c + ";");
        C5131u.m13896a(this.f12214a).m13901a(this.f12220g, this.f12219f, true);
        C4619ar c4619ar = this.f12223j;
        if (c4619ar != null && c4619ar.f12586e != null) {
            try {
                c4659cd = this.f12218e;
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (c4659cd != null && (c5273lM9907a = c4659cd.m9907a()) != null) {
                try {
                    C5125t c5125tM13864a = C5125t.m13864a();
                    String str = this.f12220g;
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.f12218e.m9907a().m15668ao());
                    if (c5125tM13864a.m13867a(str, sb.toString()) != null) {
                        C4575f.m8401a(c5273lM9907a, this.f12222i);
                        C4575f.m8414b(c5273lM9907a, this.f12222i);
                    }
                    m8680d((C5239e) null);
                    C4619ar c4619ar2 = this.f12223j;
                    c4619ar2.f12586e.m11806a(this.f12193B ? 1 : 2, c4619ar2, this.f12218e, i);
                } catch (C4671m e) {
                    C4619ar c4619ar3 = this.f12223j;
                    c4619ar3.f12586e.m11807a(1, c4619ar3, this.f12218e, e.f13280a);
                }
                this.f12223j.f12586e = null;
            } else {
                m8680d((C5239e) null);
                C4619ar c4619ar22 = this.f12223j;
                c4619ar22.f12586e.m11806a(this.f12193B ? 1 : 2, c4619ar22, this.f12218e, i);
                this.f12223j.f12586e = null;
            }
        }
        C5250b.m15010a().m15015a(this.f12220g, this.f12219f, this.f12218e.m9907a().m15676aw(), this.f12223j, this.f12201J.m14904b().m8829a());
    }

    /* JADX INFO: renamed from: u */
    private synchronized boolean m8698u() {
        if (this.f12201J.m14925j()) {
            return false;
        }
        if (this.f12200I.m14949c()) {
            return false;
        }
        C4652bx c4652bx = this.f12239z;
        if (c4652bx != null && c4652bx.m9738bz()) {
            return false;
        }
        this.f12200I.m14952f();
        this.f12209R = true;
        List<C4652bx> listM14926k = this.f12201J.m14926k();
        this.f12201J.m14910b(listM14926k);
        m8625a(8, listM14926k, new C4808j.a() { // from class: com.anythink.core.common.g.9
            @Override // com.anythink.core.common.C4808j.a
            /* JADX INFO: renamed from: a */
            public final void mo8467a(String str) {
            }

            @Override // com.anythink.core.common.C4808j.a
            /* JADX INFO: renamed from: a */
            public final void mo8468a(String str, List<C4652bx> list, List<C4652bx> list2, boolean z) {
                for (C4652bx c4652bx2 : list) {
                    C4595g.this.m8679d(c4652bx2);
                    c4652bx2.m9577G(8);
                    C4595g.this.f12201J.m14898a(c4652bx2);
                    C4595g.this.m8668b(c4652bx2, 3);
                }
                if (list2 != null) {
                    Iterator<C4652bx> it = list2.iterator();
                    while (it.hasNext()) {
                        C4595g.this.m8667b(it.next());
                    }
                }
                C4595g c4595g = C4595g.this;
                c4595g.f12209R = false;
                c4595g.m8676c((C5239e) null);
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: v */
    private synchronized void m8699v() {
        if (this.f12226m) {
            if (this.f12200I.m14949c()) {
                return;
            }
            C4652bx c4652bx = this.f12239z;
            if (c4652bx == null || !c4652bx.m9738bz()) {
                List<C4652bx> list = this.f12197F;
                if (list != null && list.size() != 0) {
                    if (this.f12230q) {
                        return;
                    }
                    this.f12230q = true;
                    m8625a(7, this.f12197F, new C4808j.a() { // from class: com.anythink.core.common.g.10
                        @Override // com.anythink.core.common.C4808j.a
                        /* JADX INFO: renamed from: a */
                        public final void mo8467a(String str) {
                        }

                        @Override // com.anythink.core.common.C4808j.a
                        /* JADX INFO: renamed from: a */
                        public final void mo8468a(String str, List<C4652bx> list2, List<C4652bx> list3, boolean z) {
                            if (C4595g.this.f12200I.m14949c()) {
                                for (C4652bx c4652bx2 : list2) {
                                    C4595g.this.f12201J.m14917e(c4652bx2);
                                    C5241g.m14881c(c4652bx2, C4595g.this.f12222i);
                                }
                                return;
                            }
                            C4595g c4595g = C4595g.this;
                            if (c4595g.f12237x < c4595g.f12218e.m9913g()) {
                                C4595g.this.m8714a(list2, (List<C4652bx>) null, (List<C4652bx>) null, list3);
                                C4595g.this.m8689l();
                                return;
                            }
                            C4652bx c4652bxM14893a = C4595g.this.f12201J.m14893a(false);
                            int size = list2.size();
                            ArrayList<C4652bx> arrayList = new ArrayList(size);
                            ArrayList arrayList2 = new ArrayList(size);
                            for (int i = 0; i < size; i++) {
                                C4652bx c4652bx3 = list2.get(i);
                                C4595g.this.f12201J.m14917e(c4652bx3);
                                if (C5197k.m14479a(c4652bx3, c4652bxM14893a) < 0) {
                                    arrayList.add(c4652bx3);
                                } else {
                                    arrayList2.add(c4652bx3);
                                }
                            }
                            for (C4652bx c4652bx4 : arrayList) {
                                C4595g.this.m8679d(c4652bx4);
                                c4652bx4.m9577G(7);
                                C4595g.this.f12201J.m14898a(c4652bx4);
                                C4595g.this.m8668b(c4652bx4, 5);
                            }
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                C5241g.m14881c((C4652bx) it.next(), C4595g.this.f12222i);
                            }
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m8625a(int i, List<C4652bx> list, final C4808j.a aVar) {
        boolean z = this.f12205N != null || C5178ai.m14350a(this.f12197F);
        C4601a c4601a = new C4601a();
        c4601a.f12355b = this.f12214a;
        c4601a.f12356c = this.f12223j;
        c4601a.f12357d = this.f12219f;
        c4601a.f12358e = this.f12220g;
        c4601a.f12359f = this.f12218e.m9907a().m15668ao();
        c4601a.f12360g = this.f12218e.m9917k();
        c4601a.f12361h = this.f12218e.m9918l();
        C4685i.m10824a();
        c4601a.f12365l = C4685i.m10826a(this.f12218e.m9907a(), z);
        C4685i.m10824a();
        c4601a.f12368o = C4685i.m10825a(this.f12218e.m9907a());
        C4685i.m10824a();
        c4601a.f12369p = C4685i.m10831b(this.f12218e.m9907a());
        c4601a.f12363j = list;
        c4601a.f12367n = this.f12218e;
        c4601a.f12372s = this.f12222i;
        c4601a.f12370q = this.f12221h;
        c4601a.f12375v = this.f12201J.m14930o();
        c4601a.f12376w = this.f12201J.m14931p();
        c4601a.f12377x = this.f12201J.m14932q();
        c4601a.f12366m = z;
        c4601a.f12373t = i;
        c4601a.f12374u = this.f12201J.m14895a(list, this.f12208Q);
        c4601a.f12378y = this.f12201J.m14894a();
        C4504b c4504b = new C4504b(c4601a);
        c4504b.mo7614a(ATSDK.isNetworkLogDebug());
        c4504b.mo7613a(new C4808j.a() { // from class: com.anythink.core.common.g.2
            @Override // com.anythink.core.common.C4808j.a
            /* JADX INFO: renamed from: a */
            public final void mo8468a(String str, List<C4652bx> list2, List<C4652bx> list3, boolean z2) {
                C4808j.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo8468a(str, list2, list3, z2);
                }
            }

            @Override // com.anythink.core.common.C4808j.a
            /* JADX INFO: renamed from: a */
            public final void mo8467a(String str) {
                C4808j.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo8467a(str);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m8713a(String str, C5228b c5228b) {
        try {
            C4672n c4672n = c5228b.f17934f;
            C4652bx c4652bx = c5228b.f17935g;
            AdError adError = c5228b.f17932d;
            long j = c5228b.f17933e;
            int i = c5228b.f17936h;
            String strM10150M = c4672n.m10150M();
            C5239e c5239eRemove = this.f12196E.remove(str);
            if (c5239eRemove == null) {
                return;
            }
            m8642a(c4652bx);
            this.f12234u.putNetworkErrorMsg(strM10150M, c4672n.m10173Y(), c4672n.m9529aL(), adError);
            if (i == 0) {
                C5160f.m14079a(c4672n, c5228b.f17931c, adError, j);
            } else {
                StringBuilder sb = new StringBuilder("requestId=");
                sb.append(this.f12219f);
                sb.append(", networkFirmId=");
                sb.append(c4672n.m10173Y());
                sb.append(", adSourceId=");
                sb.append(c4672n.m10150M());
                sb.append(", format=");
                sb.append(c4672n.m9534aQ());
                C4605ad c4605adM9612Y = c4652bx.m9612Y();
                if (c4605adM9612Y != null) {
                    sb.append(", hasShow=");
                    sb.append(c4605adM9612Y.m8874o());
                    sb.append(", bidId=");
                    sb.append(c4605adM9612Y.token);
                    sb.append(", tpBidId=");
                    sb.append(c4605adM9612Y.f12457g);
                }
                C5160f.m14180b("unexpected request failed", sb.toString(), C4569s.m8182b().m8338r());
            }
            if (j > 0) {
                C4553c c4553c = this.f12224k;
                if (c4553c != null) {
                    c4553c.onAdSourceLoadFail(c4672n, adError);
                }
                m8647a(c4672n, adError, C5215a.b.f17886c, c4652bx);
            }
            C5170aa.m14274a(c4672n, C4559i.s.f11485b, C4559i.s.f11497n, adError.printStackTrace());
            m8645a(c4652bx, this.f12222i);
            m8650a(c5239eRemove);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: w */
    private boolean m8700w() {
        if (this.f12199H == null || !m8619A()) {
            return false;
        }
        C5129d.m13894a().mo13887a(this.f12199H);
        this.f12199H.run();
        this.f12199H = null;
        return true;
    }

    /* JADX INFO: renamed from: x */
    private void m8701x() {
        m8685f((C4652bx) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m8685f(C4652bx c4652bx) {
        this.f12228o = true;
        this.f12227n = false;
        if (this.f12204M != null) {
            C5129d.m13894a().mo13887a(this.f12204M);
        }
        C5160f.m14082a(this.f12222i.m10210ag(), this.f12234u, c4652bx);
        if (!this.f12207P) {
            m8627a(this.f12234u);
        }
        m8719f();
    }

    /* JADX INFO: renamed from: y */
    private void m8702y() {
        C4655c c4655cM8621C = m8621C();
        if (c4655cM8621C != null) {
            C4652bx unitGroupInfo = c4655cM8621C.m9859e() != null ? c4655cM8621C.m9859e().getUnitGroupInfo() : null;
            m8643a(unitGroupInfo, C5201o.m14603a(unitGroupInfo), true);
            m8706a(9, unitGroupInfo);
            return;
        }
        m8685f((C4652bx) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m8653a(String str) {
        if (this.f12200I.m14948b()) {
            return;
        }
        m8650a(this.f12196E.get(str));
    }

    /* JADX INFO: renamed from: z */
    private synchronized boolean m8703z() {
        return this.f12201J.m14934s();
    }

    /* JADX INFO: renamed from: A */
    private synchronized boolean m8619A() {
        if (this.f12201J.m14911c() == 0) {
            if (this.f12201J.m14913d() == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private void m8661b(long j) {
        C5129d.m13894a().mo13889a(this.f12204M, j, false);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m8716c() {
        if (this.f12228o) {
            return true;
        }
        return this.f12226m && this.f12201J.m14911c() == 0 && this.f12201J.m14927l() == 0;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m8705a(double d, C4652bx c4652bx) {
        try {
            m8622D();
            if (!this.f12200I.m14953g() && c4652bx != null && c4652bx.m9827w()) {
                this.f12200I.m14954h();
            }
            if (d > this.f12206O) {
                this.f12206O = d;
            }
            int iM15668ao = this.f12218e.m9907a().m15668ao();
            if (iM15668ao == 0 || iM15668ao == 2) {
                return;
            }
            this.f12200I.m14950d();
            C5125t c5125tM13864a = C5125t.m13864a();
            String str = this.f12220g;
            StringBuilder sb = new StringBuilder();
            sb.append(this.f12218e.m9907a().m15668ao());
            C4575f c4575fM13867a = c5125tM13864a.m13867a(str, sb.toString());
            if (c4575fM13867a != null) {
                c4575fM13867a.m8443a(this.f12219f);
            } else {
                C5160f.m14180b("AdManage is null--notifyimpression", "Id:" + this.f12220g + "--format:" + this.f12218e.m9907a().m15668ao(), C4569s.m8182b().m8338r());
            }
            if (!this.f12228o) {
                m8706a(10, c4652bx);
            }
            m8689l();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m8717d() {
        this.f12231r = true;
        m8676c((C5239e) null);
    }

    /* JADX INFO: renamed from: e */
    public final void m8718e() {
        synchronized (this.f12238y) {
            this.f12226m = true;
            this.f12231r = true;
            m8676c((C5239e) null);
            m8689l();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m8719f() {
        this.f12207P = true;
        C5125t c5125tM13864a = C5125t.m13864a();
        String str = this.f12220g;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f12218e.m9907a().m15668ao());
        C4575f c4575fM13867a = c5125tM13864a.m13867a(str, sb.toString());
        if (c4575fM13867a != null) {
            c4575fM13867a.m8443a(this.f12219f);
            return;
        }
        C5160f.m14180b("AdManage is null--notifycancel", "Id:" + this.f12220g + "--format:" + this.f12218e.m9907a().m15668ao(), C4569s.m8182b().m8338r());
    }

    /* JADX INFO: renamed from: B */
    private void m8620B() {
        if (this.f12204M != null) {
            C5129d.m13894a().mo13887a(this.f12204M);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8707a(ATBaseAdAdapter aTBaseAdAdapter, String str) {
        if (aTBaseAdAdapter != null) {
            str.hashCode();
            switch (str) {
                case "0":
                    aTBaseAdAdapter.setRequestNum(aTBaseAdAdapter.getUnitGroupInfo().m9572E());
                    break;
                case "4":
                    aTBaseAdAdapter.setFetchAdTimeout(this.f12223j.f12589h);
                    break;
                case "50":
                    C4553c c4553c = this.f12223j.f12585d;
                    if (c4553c instanceof AbstractC4554d) {
                        ((AbstractC4554d) c4553c).onPrepareAdapterLoad(aTBaseAdAdapter);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0092  */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m8682e(int i) {
        C4659cd c4659cd;
        C5273l c5273lM9907a;
        C5170aa.m14277a("Mediation", "placementId:" + this.f12220g + ";result_callback:success;loadType:" + this.f12223j.f12584c + ";");
        C5131u.m13896a(this.f12214a).m13901a(this.f12220g, this.f12219f, true);
        C4619ar c4619ar = this.f12223j;
        if (c4619ar != null && c4619ar.f12586e != null) {
            try {
                c4659cd = this.f12218e;
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (c4659cd != null && (c5273lM9907a = c4659cd.m9907a()) != null) {
                try {
                    C5125t c5125tM13864a = C5125t.m13864a();
                    String str = this.f12220g;
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.f12218e.m9907a().m15668ao());
                    if (c5125tM13864a.m13867a(str, sb.toString()) != null) {
                        C4575f.m8401a(c5273lM9907a, this.f12222i);
                        C4575f.m8414b(c5273lM9907a, this.f12222i);
                    }
                    m8680d((C5239e) null);
                    C4619ar c4619ar2 = this.f12223j;
                    c4619ar2.f12586e.m11806a(this.f12193B ? 1 : 2, c4619ar2, this.f12218e, i);
                } catch (C4671m e) {
                    C4619ar c4619ar3 = this.f12223j;
                    c4619ar3.f12586e.m11807a(1, c4619ar3, this.f12218e, e.f13280a);
                }
                this.f12223j.f12586e = null;
            } else {
                m8680d((C5239e) null);
                C4619ar c4619ar22 = this.f12223j;
                c4619ar22.f12586e.m11806a(this.f12193B ? 1 : 2, c4619ar22, this.f12218e, i);
                this.f12223j.f12586e = null;
            }
        }
        C5250b.m15010a().m15015a(this.f12220g, this.f12219f, this.f12218e.m9907a().m15676aw(), this.f12223j, this.f12201J.m14904b().m8829a());
    }

    /* JADX INFO: renamed from: a */
    private void m8627a(AdError adError) {
        C4922n c4922n;
        C5170aa.m14277a("Mediation", "placementId:" + this.f12220g + ";result_callback:fail;loadType:" + this.f12223j.f12584c + ";");
        C5131u.m13896a(this.f12214a).m13901a(this.f12220g, this.f12219f, false);
        C4619ar c4619ar = this.f12223j;
        if (c4619ar == null || (c4922n = c4619ar.f12586e) == null) {
            return;
        }
        c4922n.m11807a(2, c4619ar, this.f12218e, adError);
        this.f12223j.f12586e = null;
    }

    /* JADX INFO: renamed from: g */
    public final void m8720g() {
        List<C5240f> listM14924i = this.f12201J.m14924i();
        synchronized (listM14924i) {
            try {
                if (listM14924i.size() > 0) {
                    C4652bx c4652bxM14856a = listM14924i.remove(0).m14856a();
                    if (!this.f12228o || this.f12237x < this.f12218e.m9913g() || C5197k.m14479a(c4652bxM14856a, this.f12239z) < 0) {
                        this.f12201J.m14898a(c4652bxM14856a);
                        m8668b(c4652bxM14856a, 4);
                    }
                }
                if (listM14924i.size() > 0) {
                    for (C5240f c5240f : listM14924i) {
                        C4652bx c4652bxM14856a2 = c5240f.m14856a();
                        if (!this.f12228o || this.f12237x < this.f12218e.m9913g() || C5197k.m14479a(c4652bxM14856a2, this.f12239z) < 0) {
                            int iM14857b = c5240f.m14857b();
                            if (iM14857b == 1) {
                                m8644a(c4652bxM14856a2, 1);
                                m8672c(iM14857b);
                            } else if (iM14857b == 2) {
                                m8644a(c4652bxM14856a2, 2);
                                m8672c(iM14857b);
                            } else if (iM14857b == 3) {
                                this.f12201J.m14898a(c4652bxM14856a2);
                                m8668b(c4652bxM14856a2, 3);
                            }
                        }
                    }
                }
                listM14924i.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        m8689l();
    }

    /* JADX INFO: renamed from: g */
    private void m8686g(C4652bx c4652bx) {
        if (c4652bx != null && C5241g.m14884j(c4652bx) > C5201o.m14603a(this.f12208Q)) {
            this.f12208Q = c4652bx;
        }
    }

    /* JADX INFO: renamed from: C */
    private C4655c m8621C() {
        C4523c.a aVar;
        C4655c c4655cM7793a = C4520a.m7776a().m7793a(this.f12214a, this.f12220g);
        return (c4655cM7793a == null && (aVar = this.f12202K) != null) ? aVar.m7827a() : c4655cM7793a;
    }

    /* JADX INFO: renamed from: h */
    public final C4523c.a m8721h() {
        return this.f12202K;
    }

    /* JADX INFO: renamed from: a */
    private void m8643a(C4652bx c4652bx, double d, boolean z) {
        if (c4652bx == null) {
            return;
        }
        this.f12192A = true;
        m8686g(c4652bx);
        if (d == 0.0d) {
            if (this.f12239z == null && (!z || !this.f12193B)) {
                this.f12193B = !z;
            }
        } else if (C5197k.m14479a(c4652bx, this.f12239z) < 0) {
            this.f12239z = c4652bx;
            if (!z || !this.f12193B) {
                this.f12193B = !z;
            }
        }
        C4652bx c4652bx2 = this.f12195D;
        if (c4652bx2 == null || C5197k.m14479a(c4652bx2, c4652bx) < 0) {
            this.f12195D = c4652bx;
        }
        boolean zM14921g = this.f12201J.m14921g(c4652bx);
        if (this.f12228o && this.f12227n && zM14921g) {
            C5250b.m15010a().m15015a(this.f12220g, this.f12219f, this.f12218e.m9907a().m15676aw(), this.f12223j, this.f12201J.m14904b().m8829a());
        }
    }

    /* JADX INFO: renamed from: i */
    public final C5273l m8722i() {
        return this.f12218e.m9907a();
    }

    /* JADX INFO: renamed from: a */
    private void m8628a(ATBaseAdAdapter aTBaseAdAdapter) {
        if (aTBaseAdAdapter == null) {
            return;
        }
        synchronized (this.f12203L) {
            this.f12203L.add(aTBaseAdAdapter);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m8662b(ATBaseAdAdapter aTBaseAdAdapter) {
        if (aTBaseAdAdapter == null) {
            return;
        }
        synchronized (this.f12203L) {
            this.f12203L.remove(aTBaseAdAdapter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public void m8622D() {
        if (this.f12203L.size() == 0) {
            return;
        }
        synchronized (this.f12203L) {
            try {
                Iterator<ATBaseAdAdapter> it = this.f12203L.iterator();
                while (it.hasNext()) {
                    it.next().destory();
                }
                this.f12203L.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    private synchronized void m8623E() {
        if (this.f12201J.m14935t()) {
            List<C4652bx> listM14906b = this.f12201J.m14906b(1);
            if (listM14906b.size() > 0) {
                m8656a(listM14906b, 1);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private String m8624a(C4672n c4672n, C4652bx c4652bx) {
        StringBuilder sb = new StringBuilder("requestId=");
        sb.append(this.f12219f);
        sb.append(", networkFirmId=");
        sb.append(c4672n.m10173Y());
        sb.append(", adSourceId=");
        sb.append(c4672n.m10150M());
        sb.append(", format=");
        sb.append(c4672n.m9534aQ());
        C4605ad c4605adM9612Y = c4652bx.m9612Y();
        if (c4605adM9612Y != null) {
            sb.append(", hasShow=");
            sb.append(c4605adM9612Y.m8874o());
            sb.append(", bidId=");
            sb.append(c4605adM9612Y.token);
            sb.append(", tpBidId=");
            sb.append(c4605adM9612Y.f12457g);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8636a(C4595g c4595g, C5239e c5239e, C4672n c4672n, C4652bx c4652bx) {
        C5238d c5238d = new C5238d();
        c5238d.f17948a = c4595g.f12214a;
        c5238d.f17949b = c4595g.f12215b;
        c5238d.f17950c = c4595g.f12219f;
        c5238d.f17951d = c4595g.f12220g;
        c5238d.f17952e = c4595g.f12218e.m9907a();
        c5238d.f17953f = c4595g.f12221h;
        c5238d.f17954g = c4595g.f12236w;
        c5238d.f17955h = c4672n;
        c5238d.f17956i = c4595g.f12201J.m14932q();
        c5239e.m14850a(c5238d);
        c5239e.m14849a(c4595g.new AnonymousClass6(c4652bx));
        c5239e.m14848a(c4595g.f12195D);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8634a(C4595g c4595g, C4672n c4672n, ATBaseAdAdapter aTBaseAdAdapter) {
        C4553c c4553c = c4595g.f12224k;
        if (c4553c != null) {
            c4553c.onAdSourceAttempt(c4672n);
        }
        if (aTBaseAdAdapter != null) {
            c4595g.m8647a(c4672n, (AdError) null, C5215a.b.f17884a, aTBaseAdAdapter.getUnitGroupInfo());
        }
        if (aTBaseAdAdapter != null) {
            C5190d.m14431a().m14441a(c4672n, aTBaseAdAdapter.getUnitGroupInfo(), 3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8631a(C4595g c4595g, ATBaseAdAdapter aTBaseAdAdapter) {
        if (aTBaseAdAdapter != null) {
            synchronized (c4595g.f12203L) {
                c4595g.f12203L.add(aTBaseAdAdapter);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m8664b(C4595g c4595g, ATBaseAdAdapter aTBaseAdAdapter) {
        if (aTBaseAdAdapter != null) {
            synchronized (c4595g.f12203L) {
                c4595g.f12203L.remove(aTBaseAdAdapter);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0099  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m8630a(C4595g c4595g, int i) {
        C4659cd c4659cd;
        C5273l c5273lM9907a;
        c4595g.m8698u();
        if (c4595g.f12207P) {
            return;
        }
        C5170aa.m14277a("Mediation", "placementId:" + c4595g.f12220g + ";result_callback:success;loadType:" + c4595g.f12223j.f12584c + ";");
        C5131u.m13896a(c4595g.f12214a).m13901a(c4595g.f12220g, c4595g.f12219f, true);
        C4619ar c4619ar = c4595g.f12223j;
        if (c4619ar != null && c4619ar.f12586e != null) {
            try {
                c4659cd = c4595g.f12218e;
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (c4659cd != null && (c5273lM9907a = c4659cd.m9907a()) != null) {
                try {
                    C5125t c5125tM13864a = C5125t.m13864a();
                    String str = c4595g.f12220g;
                    StringBuilder sb = new StringBuilder();
                    sb.append(c4595g.f12218e.m9907a().m15668ao());
                    if (c5125tM13864a.m13867a(str, sb.toString()) != null) {
                        C4575f.m8401a(c5273lM9907a, c4595g.f12222i);
                        C4575f.m8414b(c5273lM9907a, c4595g.f12222i);
                    }
                    c4595g.m8680d((C5239e) null);
                    C4619ar c4619ar2 = c4595g.f12223j;
                    c4619ar2.f12586e.m11806a(c4595g.f12193B ? 1 : 2, c4619ar2, c4595g.f12218e, i);
                } catch (C4671m e) {
                    C4619ar c4619ar3 = c4595g.f12223j;
                    c4619ar3.f12586e.m11807a(1, c4619ar3, c4595g.f12218e, e.f13280a);
                }
                c4595g.f12223j.f12586e = null;
            } else {
                c4595g.m8680d((C5239e) null);
                C4619ar c4619ar22 = c4595g.f12223j;
                c4619ar22.f12586e.m11806a(c4595g.f12193B ? 1 : 2, c4619ar22, c4595g.f12218e, i);
                c4595g.f12223j.f12586e = null;
            }
        }
        C5250b.m15010a().m15015a(c4595g.f12220g, c4595g.f12219f, c4595g.f12218e.m9907a().m15676aw(), c4595g.f12223j, c4595g.f12201J.m14904b().m8829a());
    }
}
