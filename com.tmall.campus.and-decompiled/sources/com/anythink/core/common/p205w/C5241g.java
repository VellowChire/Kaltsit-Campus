package com.anythink.core.common.p205w;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATRequestingInfo;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.C4550d;
import com.anythink.core.common.C4595g;
import com.anythink.core.common.C5213w;
import com.anythink.core.common.p114a.C4521a;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4604ac;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4625ax;
import com.anythink.core.common.p121h.C4628b;
import com.anythink.core.common.p121h.C4646br;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4657cb;
import com.anythink.core.common.p121h.C4659cd;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5197k;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.p109c.C4517f;
import com.anythink.core.p109c.p113d.C4515c;
import com.ubixnow.ooooo.o0O0o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.core.common.w.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5241g {

    /* JADX INFO: renamed from: a */
    public static final String f17995a = C4595g.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    final int f17996b;

    /* JADX INFO: renamed from: c */
    int f17997c;

    /* JADX INFO: renamed from: d */
    long f17998d;

    /* JADX INFO: renamed from: p */
    C4657cb f18010p;

    /* JADX INFO: renamed from: q */
    C4646br f18011q;

    /* JADX INFO: renamed from: r */
    C5243i f18012r;

    /* JADX INFO: renamed from: s */
    C4604ac f18013s;

    /* JADX INFO: renamed from: t */
    C4604ac f18014t;

    /* JADX INFO: renamed from: u */
    double f18015u;

    /* JADX INFO: renamed from: v */
    C4659cd f18016v;

    /* JADX INFO: renamed from: w */
    private List<C4652bx> f18017w;

    /* JADX INFO: renamed from: l */
    volatile int f18006l = 0;

    /* JADX INFO: renamed from: m */
    volatile int f18007m = 0;

    /* JADX INFO: renamed from: n */
    volatile int f18008n = 0;

    /* JADX INFO: renamed from: o */
    volatile int f18009o = 0;

    /* JADX INFO: renamed from: e */
    List<C4652bx> f17999e = Collections.synchronizedList(new ArrayList(5));

    /* JADX INFO: renamed from: f */
    List<C4652bx> f18000f = Collections.synchronizedList(new ArrayList(5));

    /* JADX INFO: renamed from: g */
    List<C4652bx> f18001g = Collections.synchronizedList(new ArrayList(2));

    /* JADX INFO: renamed from: h */
    List<C5240f> f18002h = Collections.synchronizedList(new ArrayList(2));

    /* JADX INFO: renamed from: k */
    List<C4652bx> f18005k = Collections.synchronizedList(new ArrayList(2));

    /* JADX INFO: renamed from: i */
    List<C4652bx> f18003i = Collections.synchronizedList(new ArrayList(2));

    /* JADX INFO: renamed from: j */
    List<C4652bx> f18004j = Collections.synchronizedList(new ArrayList(2));

    public C5241g(C5242h c5242h, C5244j c5244j) {
        this.f17997c = 1;
        this.f17999e.addAll(c5242h.f18022d);
        this.f18003i.addAll(c5242h.f18024f);
        this.f18004j.addAll(c5242h.f18025g);
        this.f18015u = c5242h.f18026h;
        this.f18005k.addAll(c5242h.f18034p);
        this.f18012r = c5242h.f18030l;
        this.f18013s = c5242h.f18032n;
        this.f18014t = c5242h.f18033o;
        C4659cd c4659cd = c5242h.f18021c;
        this.f18016v = c4659cd;
        this.f17996b = c4659cd.m9913g();
        this.f17997c = c5242h.f18021c.m9911e();
        this.f17998d = c5242h.f18021c.m9915i();
        List<C4652bx> list = c5242h.f18023e;
        if (list != null) {
            this.f18001g.addAll(list);
        }
        this.f18017w = Collections.synchronizedList(new ArrayList(3));
        this.f18010p = c5242h.f18029k;
        this.f18011q = c5242h.f18031m;
        m14872a(c5242h, c5244j);
    }

    /* JADX INFO: renamed from: a */
    private void m14872a(C5242h c5242h, C5244j c5244j) {
        for (C4652bx c4652bx : c5242h.f18022d) {
            if (c4652bx.m9827w()) {
                if (c5244j != null) {
                    c5244j.f18040d = true;
                }
                m14917e(c4652bx);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final C5243i m14894a() {
        return this.f18012r;
    }

    /* JADX INFO: renamed from: b */
    public final C4604ac m14904b() {
        return this.f18013s;
    }

    /* JADX INFO: renamed from: v */
    private List<C4652bx> m14887v() {
        return this.f17999e;
    }

    /* JADX INFO: renamed from: c */
    public final int m14911c() {
        return this.f17999e.size();
    }

    /* JADX INFO: renamed from: w */
    private C4652bx m14888w() {
        if (this.f17999e.size() > 0) {
            return this.f17999e.get(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    private List<C4652bx> m14889x() {
        return this.f18000f;
    }

    /* JADX INFO: renamed from: a */
    public final void m14901a(List<C4652bx> list) {
        this.f18000f.addAll(list);
    }

    /* JADX INFO: renamed from: a */
    public final void m14898a(C4652bx c4652bx) {
        this.f18000f.add(c4652bx);
    }

    /* JADX INFO: renamed from: d */
    public final int m14913d() {
        return this.f18000f.size();
    }

    /* JADX INFO: renamed from: b */
    public final void m14907b(C4652bx c4652bx) {
        this.f18000f.remove(c4652bx);
    }

    /* JADX INFO: renamed from: c */
    public final void m14912c(C4652bx c4652bx) {
        this.f18005k.remove(c4652bx);
    }

    /* JADX INFO: renamed from: b */
    public final void m14910b(List<C4652bx> list) {
        this.f18005k.addAll(list);
    }

    /* JADX INFO: renamed from: y */
    private List<C4652bx> m14890y() {
        return this.f18001g;
    }

    /* JADX INFO: renamed from: e */
    public final int m14915e() {
        return this.f18001g.size();
    }

    /* JADX INFO: renamed from: f */
    public final C4652bx m14918f() {
        return this.f18001g.remove(0);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m14920g() {
        return this.f18001g.size() == 0 && this.f17999e.size() == 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m14922h() {
        this.f18001g.clear();
    }

    /* JADX INFO: renamed from: a */
    public final void m14899a(C4652bx c4652bx, int i) {
        synchronized (this.f18002h) {
            try {
                Iterator<C5240f> it = this.f18002h.iterator();
                int i2 = 0;
                while (it.hasNext() && C5197k.m14479a(it.next().f17993a, c4652bx) < 0) {
                    i2++;
                }
                this.f18002h.add(i2, new C5240f(c4652bx, i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    private C4652bx m14891z() {
        C4652bx c4652bx;
        C5240f c5240f;
        synchronized (this.f18002h) {
            try {
                c4652bx = (this.f18002h.size() <= 0 || (c5240f = this.f18002h.get(0)) == null) ? null : c5240f.f17993a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4652bx;
    }

    /* JADX INFO: renamed from: A */
    private int m14858A() {
        return this.f18002h.size();
    }

    /* JADX INFO: renamed from: i */
    public final List<C5240f> m14924i() {
        return this.f18002h;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m14925j() {
        List<C4652bx> list = this.f18003i;
        if (list == null && this.f18004j == null) {
            return true;
        }
        return list.size() == 0 && this.f18004j.size() == 0;
    }

    /* JADX INFO: renamed from: k */
    public final List<C4652bx> m14926k() {
        ArrayList arrayList = new ArrayList(3);
        arrayList.addAll(this.f18003i);
        arrayList.addAll(this.f18004j);
        this.f18003i.clear();
        this.f18004j.clear();
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public final int m14927l() {
        return this.f18006l;
    }

    /* JADX INFO: renamed from: m */
    public final int m14928m() {
        return this.f18007m;
    }

    /* JADX INFO: renamed from: n */
    public final int m14929n() {
        return this.f18008n;
    }

    /* JADX INFO: renamed from: o */
    public final C4657cb m14930o() {
        return this.f18010p;
    }

    /* JADX INFO: renamed from: p */
    public final C4646br m14931p() {
        return this.f18011q;
    }

    /* JADX INFO: renamed from: q */
    public final C4604ac m14932q() {
        return this.f18014t;
    }

    /* JADX INFO: renamed from: B */
    private int m14859B() {
        return this.f18016v.m9912f();
    }

    /* JADX INFO: renamed from: r */
    public final List<C4652bx> m14933r() {
        List<C4652bx> arrayList;
        int i = this.f17997c;
        if (i == 1 || i == 3) {
            arrayList = new ArrayList<>();
            int iMin = Math.min(this.f18016v.m9912f(), this.f17999e.size());
            for (int i2 = 0; i2 < iMin; i2++) {
                arrayList.add(this.f17999e.get(i2));
            }
        } else {
            arrayList = i == 2 ? m14906b(1) : null;
        }
        if (arrayList != null && arrayList.size() > 0) {
            this.f17999e.removeAll(arrayList);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static String m14880c(List<C4652bx> list) {
        String str = "";
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) {
                str = str + SymbolExpUtil.SYMBOL_COMMA;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(list.get(i).m9795n());
            str = str + sb.toString();
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public final void m14897a(int i, int i2) {
        this.f18006l += i;
        if (i2 == 2) {
            this.f18008n += i;
        } else {
            this.f18007m += i;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m14896a(int i) {
        if (this.f17997c == 2 && i == 1) {
            this.f18009o--;
        }
    }

    /* JADX INFO: renamed from: b */
    public final List<C4652bx> m14906b(int i) {
        List<C4652bx> list;
        int iMin;
        if (i == 2) {
            list = this.f18001g;
        } else {
            list = this.f17999e;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() != 0) {
            int i2 = 0;
            C4652bx c4652bx = list.get(0);
            if (i == 2) {
                arrayList.add(c4652bx);
            } else {
                C4652bx c4652bxM14893a = m14893a(true);
                int i3 = this.f17997c;
                if (i3 == 1) {
                    int iMin2 = Math.min(this.f18016v.m9912f() - this.f18007m, list.size());
                    if (iMin2 > 0) {
                        while (i2 < iMin2) {
                            C4652bx c4652bx2 = list.get(i2);
                            if (C5197k.m14479a(c4652bx2, c4652bxM14893a) >= 0) {
                                break;
                            }
                            arrayList.add(c4652bx2);
                            i2++;
                        }
                    }
                } else if (i3 == 2) {
                    boolean z = C5197k.m14479a(c4652bx, c4652bxM14893a) < 0;
                    if (this.f18009o == 0 && z) {
                        double dM14603a = C5201o.m14603a(c4652bx);
                        int size = list.size();
                        while (i2 < size) {
                            C4652bx c4652bx3 = list.get(i2);
                            if (C5201o.m14603a(c4652bx3) == dM14603a) {
                                arrayList.add(c4652bx3);
                            }
                            i2++;
                        }
                        this.f18009o = arrayList.size();
                    }
                } else if (i3 == 3 && this.f18007m == 0 && (iMin = Math.min(this.f18016v.m9912f(), list.size())) > 0) {
                    while (i2 < iMin) {
                        C4652bx c4652bx4 = list.get(i2);
                        if (C5197k.m14479a(c4652bx4, c4652bxM14893a) >= 0) {
                            break;
                        }
                        arrayList.add(c4652bx4);
                        i2++;
                    }
                }
            }
            if (arrayList.size() > 0) {
                list.removeAll(arrayList);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final void m14914d(C4652bx c4652bx) {
        C5243i c5243i = this.f18012r;
        if (c5243i != null) {
            c5243i.m14942a(c4652bx);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m14917e(C4652bx c4652bx) {
        C4605ad c4605adM9612Y;
        if (c4652bx == null || !c4652bx.m9827w() || (c4605adM9612Y = c4652bx.m9612Y()) == null) {
            return;
        }
        c4605adM9612Y.m8856a(this.f18013s);
    }

    /* JADX INFO: renamed from: f */
    public final void m14919f(C4652bx c4652bx) {
        C4605ad c4605adM9614Z;
        if (c4652bx == null || !c4652bx.m9827w() || (c4605adM9614Z = c4652bx.m9614Z()) == null) {
            return;
        }
        c4605adM9614Z.m8856a(this.f18013s);
    }

    /* JADX INFO: renamed from: a */
    public static void m14870a(C4652bx c4652bx, C4672n c4672n) {
        C4605ad c4605adM9614Z;
        if (c4652bx == null || !c4652bx.m9827w() || (c4605adM9614Z = c4652bx.m9614Z()) == null) {
            return;
        }
        String errorMsg = c4605adM9614Z.getErrorMsg();
        if (TextUtils.isEmpty(errorMsg) || !errorMsg.contains(o0O0o.OooOOO0)) {
            return;
        }
        C4515c.m7690a(c4605adM9614Z, new C4625ax(5, c4652bx, c4672n), true, 31);
    }

    /* JADX INFO: renamed from: b */
    public static void m14878b(C4652bx c4652bx, C4672n c4672n) {
        C4605ad c4605adM9614Z;
        if (c4652bx != null) {
            try {
                if (!c4652bx.m9827w() || (c4605adM9614Z = c4652bx.m9614Z()) == null || c4672n == null) {
                    return;
                }
                if (c4652bx.m9566B() != -11) {
                    if (c4652bx.m9566B() == -13) {
                        C4625ax c4625ax = new C4625ax(9, c4652bx, c4672n, c4605adM9614Z.getSortPrice());
                        m14869a(c4625ax, c4652bx);
                        C4515c.m7690a(c4605adM9614Z, c4625ax, true, 33);
                        return;
                    }
                    return;
                }
                C4625ax c4625ax2 = new C4625ax(6, c4652bx, c4672n, c4605adM9614Z.getSortPrice());
                m14869a(c4625ax2, c4652bx);
                C4515c.m7690a(c4605adM9614Z, c4625ax2, true, 23);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14868a(C4605ad c4605ad, C4652bx c4652bx, C4672n c4672n) {
        C4625ax c4625ax = new C4625ax(6, c4652bx, c4672n, c4605ad.getSortPrice());
        m14869a(c4625ax, c4652bx);
        C4515c.m7690a(c4605ad, c4625ax, true, 23);
    }

    /* JADX INFO: renamed from: a */
    private static void m14869a(C4625ax c4625ax, C4652bx c4652bx) {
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

    /* JADX INFO: renamed from: b */
    private static void m14877b(C4605ad c4605ad, C4652bx c4652bx, C4672n c4672n) {
        C4625ax c4625ax = new C4625ax(9, c4652bx, c4672n, c4605ad.getSortPrice());
        m14869a(c4625ax, c4652bx);
        C4515c.m7690a(c4605ad, c4625ax, true, 33);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m14921g(C4652bx c4652bx) {
        C4604ac c4604ac = this.f18013s;
        boolean z = false;
        if (c4604ac != null && c4652bx != null) {
            C4652bx c4652bxM8829a = c4604ac.m8829a();
            if (c4652bxM8829a == null || C5197k.m14479a(c4652bx, c4652bxM8829a) < 0 || (C5197k.m14479a(c4652bx, c4652bxM8829a) == 0 && c4652bx.m9640aF() < c4652bxM8829a.m9640aF())) {
                z = true;
            }
            if (z) {
                this.f18013s.m8830a(c4652bx);
            }
            if (c4652bxM8829a != null) {
                if (z) {
                    this.f18013s.m8832b(c4652bxM8829a);
                } else {
                    C4652bx c4652bxM8831b = this.f18013s.m8831b();
                    if (c4652bxM8831b == null || C5197k.m14479a(c4652bx, c4652bxM8831b) < 0 || (C5197k.m14479a(c4652bx, c4652bxM8831b) == 0 && c4652bx.m9640aF() < c4652bxM8831b.m9640aF())) {
                        this.f18013s.m8832b(c4652bx);
                    }
                }
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: C */
    private double m14860C() {
        return m14879c(false);
    }

    /* JADX INFO: renamed from: c */
    private double m14879c(boolean z) {
        synchronized (this.f18017w) {
            try {
                int size = this.f18017w.size();
                if (size == 0) {
                    return 0.0d;
                }
                int i = this.f17996b - 1;
                int i2 = size - 1;
                if (z && i2 < i) {
                    return 0.0d;
                }
                return C5201o.m14603a(this.f18017w.get(Math.min(i, i2)));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: D */
    private C4652bx m14861D() {
        return m14893a(false);
    }

    /* JADX INFO: renamed from: a */
    public final C4652bx m14893a(boolean z) {
        synchronized (this.f18017w) {
            try {
                int size = this.f18017w.size();
                if (size == 0) {
                    return null;
                }
                int i = this.f17996b - 1;
                int i2 = size - 1;
                if (z && i2 < i) {
                    return null;
                }
                C4652bx c4652bx = this.f18017w.get(Math.min(i, i2));
                C5201o.m14603a(c4652bx);
                return c4652bx;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    private double m14862E() {
        return m14879c(true);
    }

    /* JADX INFO: renamed from: F */
    private C4652bx m14863F() {
        return m14893a(true);
    }

    /* JADX INFO: renamed from: h */
    public final void m14923h(C4652bx c4652bx) {
        synchronized (this.f18017w) {
            try {
                if (this.f18017w.size() == 0) {
                    this.f18017w.add(c4652bx);
                } else {
                    double dM14603a = C5201o.m14603a(c4652bx);
                    int i = 0;
                    while (true) {
                        if (i >= this.f18017w.size()) {
                            break;
                        }
                        if (dM14603a > C5201o.m14603a(this.f18017w.get(i))) {
                            this.f18017w.add(i, c4652bx);
                            break;
                        } else {
                            if (i == this.f18017w.size() - 1) {
                                this.f18017w.add(c4652bx);
                                break;
                            }
                            i++;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m14900a(C4672n c4672n) {
        ArrayList arrayList = new ArrayList(5);
        synchronized (this.f18017w) {
            m14874a(arrayList, this.f18017w);
        }
        synchronized (this.f18000f) {
            m14874a(arrayList, this.f18000f);
        }
        Iterator<C4652bx> it = arrayList.iterator();
        while (it.hasNext()) {
            m14871a(it.next(), c4672n, false, 21);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14871a(C4652bx c4652bx, C4672n c4672n, boolean z, int i) {
        C4605ad c4605adM9612Y = c4652bx.m9612Y();
        if (c4605adM9612Y != null) {
            C4515c.m7690a(c4605adM9612Y, new C4625ax(2, c4652bx, c4672n), z, i);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m14874a(List<C4652bx> list, List<C4652bx> list2) {
        int iM9635aA;
        int size = list2.size();
        int size2 = this.f18017w.size();
        for (int i = 0; i < size; i++) {
            C4652bx c4652bx = list2.get(i);
            if (c4652bx.m9827w() && (iM9635aA = c4652bx.m9635aA()) > 0 && iM9635aA <= size2 && C5197k.m14479a(c4652bx, this.f18017w.get(iM9635aA - 1)) > 0) {
                list.add(c4652bx);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private boolean m14885k(C4652bx c4652bx) {
        return m14902a(c4652bx, true);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m14902a(C4652bx c4652bx, boolean z) {
        double dM14603a;
        if (c4652bx.m9738bz()) {
            return true;
        }
        double dM14603a2 = C5201o.m14603a(c4652bx);
        double dM14879c = m14879c(true);
        synchronized (this.f18000f) {
            try {
                Iterator<C4652bx> it = this.f18000f.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        dM14603a = 0.0d;
                        break;
                    }
                    C4652bx next = it.next();
                    dM14603a = C5201o.m14603a(next);
                    if (z) {
                        if (next.m9827w() && dM14603a > C5201o.m14603a(c4652bx)) {
                            break;
                        }
                    } else if (dM14603a > C5201o.m14603a(c4652bx)) {
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dM14603a2 > Math.max(dM14879c, dM14603a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0025  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m14875a(C4652bx c4652bx, C5244j c5244j) {
        boolean z = c4652bx.m9681al() == 1;
        if (z) {
            int iM9830y = c4652bx.m9830y();
            if (iM9830y == 1 || iM9830y == 3) {
                if (c5244j.f18042f) {
                    return false;
                }
                c5244j.f18042f = true;
            } else if (iM9830y != 6) {
                if (iM9830y == 7) {
                }
            } else {
                if (c5244j.f18043g) {
                    return false;
                }
                c5244j.f18043g = true;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public static void m14867a(Context context, String str, String str2, C4652bx c4652bx, C4652bx c4652bx2) {
        C4657cb.a aVar;
        C4657cb.a aVar2 = null;
        if (c4652bx != null) {
            C4657cb.a aVar3 = new C4657cb.a(c4652bx, c4652bx.m9612Y());
            aVar = null;
            aVar2 = aVar3;
        } else {
            aVar = c4652bx2 != null ? new C4657cb.a(c4652bx2, c4652bx2.m9612Y()) : null;
        }
        C5213w.m14772a(context).m14777a(str, str2, aVar2, aVar);
    }

    /* JADX INFO: renamed from: a */
    public static void m14866a(Context context, String str) {
        C5213w.m14772a(context).m14776a(str);
    }

    /* JADX INFO: renamed from: a */
    public static void m14873a(String str) {
        C4550d.m8063a().m8069b(str);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m14908b(C4652bx c4652bx, int i) {
        List<C4652bx> list;
        try {
            if (i == 2) {
                list = this.f18001g;
            } else {
                list = this.f17999e;
            }
            synchronized (list) {
                C5201o.m14615a(list, c4652bx);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m14876a(String str, C4652bx c4652bx, C4672n c4672n) {
        boolean z = false;
        try {
            if (c4652bx.m9827w()) {
                C4605ad c4605adM9612Y = c4652bx.m9612Y();
                C4517f.m7755a().m7764a(str, c4605adM9612Y);
                if (c4652bx.m9690au()) {
                    C4521a.m7805a().m7815a(C4569s.m8182b().m8317g(), c4605adM9612Y.token);
                }
                if (c4605adM9612Y != null && c4605adM9612Y.m8858a()) {
                    z = true;
                }
                if (z && c4605adM9612Y != null) {
                    C4515c.m7690a(c4605adM9612Y, new C4625ax(1, c4652bx, c4672n), true, 25);
                }
            }
        } catch (Throwable unused) {
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    public final C4652bx m14905b(boolean z) {
        C4652bx c4652bxM8829a;
        if (!z || (c4652bxM8829a = this.f18013s.m8829a()) == null || !c4652bxM8829a.m9827w() || c4652bxM8829a.m9638aD() == 1) {
            return null;
        }
        synchronized (this.f18000f) {
            Iterator<C4652bx> it = this.f18000f.iterator();
            while (it.hasNext()) {
                if (C5197k.m14479a(it.next(), c4652bxM8829a) < 0) {
                    return null;
                }
            }
            synchronized (this.f18002h) {
                Iterator<C5240f> it2 = this.f18002h.iterator();
                while (it2.hasNext()) {
                    if (C5197k.m14479a(it2.next().f17993a, c4652bxM8829a) < 0) {
                        return null;
                    }
                }
                return c4652bxM8829a;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m14909b(C4672n c4672n) {
        C4652bx c4652bx;
        synchronized (this.f17999e) {
            try {
                for (C4652bx c4652bx2 : this.f17999e) {
                    if (c4652bx2 != null && c4652bx2.m9827w()) {
                        m14881c(c4652bx2, c4672n);
                    }
                }
                this.f17999e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f18002h) {
            try {
                for (C5240f c5240f : this.f18002h) {
                    if (c5240f != null && (c4652bx = c5240f.f17993a) != null && c4652bx.m9827w()) {
                        m14881c(c5240f.f17993a, c4672n);
                    }
                }
                this.f18002h.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f18001g) {
            this.f18001g.clear();
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m14881c(C4652bx c4652bx, C4672n c4672n) {
        if (c4652bx != null && c4652bx.m9827w() && c4652bx.m9608W() == 2) {
            m14871a(c4652bx, c4672n.m10210ag(), true, 22);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m14882d(C4652bx c4652bx, C4672n c4672n) {
        if (m14886l(c4652bx)) {
            C4672n c4672nM10210ag = c4672n.m10210ag();
            C4605ad c4605adM9612Y = c4652bx.m9612Y();
            if (c4605adM9612Y != null) {
                C4515c.m7690a(c4605adM9612Y, new C4625ax(5, c4652bx, c4672nM10210ag), true, 24);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m14883i(C4652bx c4652bx) {
        C4605ad c4605adM9612Y;
        if (!m14886l(c4652bx) || c4652bx.m9657aW() == 2 || (c4605adM9612Y = c4652bx.m9612Y()) == null) {
            return;
        }
        C4515c.m7691a(c4605adM9612Y, c4652bx, 3);
    }

    /* JADX INFO: renamed from: l */
    private static boolean m14886l(C4652bx c4652bx) {
        return c4652bx != null && c4652bx.m9716bd();
    }

    /* JADX INFO: renamed from: j */
    public static double m14884j(C4652bx c4652bx) {
        C4605ad c4605adM9612Y;
        double dM14603a = C5201o.m14603a(c4652bx);
        return (c4652bx.m9691av() && dM14603a == 10000.0d && (c4605adM9612Y = c4652bx.m9612Y()) != null) ? c4605adM9612Y.f12465o : dM14603a;
    }

    /* JADX INFO: renamed from: a */
    public final long m14892a(boolean z, long j) {
        if (this.f18001g.size() <= 0) {
            return -1L;
        }
        if (this.f17999e.size() == 0 && z) {
            return 0L;
        }
        return j;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m14934s() {
        return this.f17999e.size() == 0 && this.f18001g.size() == 0 && this.f18002h.size() == 0 && this.f18000f.size() == 0;
    }

    /* JADX INFO: renamed from: a */
    public static C4652bx m14865a(Map<String, C5239e> map) {
        C4652bx c4652bx;
        Iterator<Map.Entry<String, C5239e>> it = map.entrySet().iterator();
        C4652bx c4652bx2 = null;
        if (it != null) {
            while (it.hasNext()) {
                C5239e value = it.next().getValue();
                if (value != null && !value.f17965i && (c4652bx = value.f17959c) != null && (c4652bx2 == null || C5197k.m14479a(c4652bx, c4652bx2) < 0)) {
                    c4652bx2 = c4652bx;
                }
            }
        }
        return c4652bx2;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m14935t() {
        return this.f18007m < this.f18016v.m9912f();
    }

    /* JADX INFO: renamed from: e */
    public final ATRequestingInfo m14916e(C4652bx c4652bx, C4672n c4672n) {
        List listSynchronizedList;
        List listSynchronizedList2;
        synchronized (this.f18000f) {
            try {
                listSynchronizedList = null;
                for (C4652bx c4652bx2 : this.f18000f) {
                    if (C5197k.m14479a(c4652bx2, c4652bx) < 0) {
                        C4672n c4672nM10210ag = c4672n.m10210ag();
                        C5177ah.m14337a(c4672nM10210ag, c4652bx2, 0, false);
                        C4561k c4561kM8136a = C4561k.m8136a(c4672nM10210ag, (ATBaseAdAdapter) null, 2);
                        if (c4561kM8136a != null) {
                            if (listSynchronizedList == null) {
                                listSynchronizedList = Collections.synchronizedList(new ArrayList());
                            }
                            listSynchronizedList.add(c4561kM8136a);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (listSynchronizedList != null && listSynchronizedList.size() > 0) {
            Collections.sort(listSynchronizedList, new Comparator<ATAdInfo>() { // from class: com.anythink.core.common.w.g.1
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(ATAdInfo aTAdInfo, ATAdInfo aTAdInfo2) {
                    ATAdInfo aTAdInfo3 = aTAdInfo;
                    ATAdInfo aTAdInfo4 = aTAdInfo2;
                    if (aTAdInfo3.getEcpm() > aTAdInfo4.getEcpm()) {
                        return -1;
                    }
                    return aTAdInfo3.getEcpm() < aTAdInfo4.getEcpm() ? 1 : 0;
                }

                /* JADX INFO: renamed from: a */
                private static int m14937a(ATAdInfo aTAdInfo, ATAdInfo aTAdInfo2) {
                    if (aTAdInfo.getEcpm() > aTAdInfo2.getEcpm()) {
                        return -1;
                    }
                    return aTAdInfo.getEcpm() < aTAdInfo2.getEcpm() ? 1 : 0;
                }
            });
        }
        if (this.f18005k.size() > 0) {
            synchronized (this.f18005k) {
                try {
                    listSynchronizedList2 = null;
                    for (C4652bx c4652bx3 : this.f18005k) {
                        C4672n c4672nM10210ag2 = c4672n.m10210ag();
                        C5177ah.m14337a(c4672nM10210ag2, c4652bx3, 0, false);
                        C5177ah.m14334a(c4672nM10210ag2);
                        C4561k c4561kM8135a = C4561k.m8135a(c4672nM10210ag2, (ATBaseAdAdapter) null);
                        if (c4561kM8135a != null) {
                            if (listSynchronizedList2 == null) {
                                listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
                            }
                            listSynchronizedList2.add(c4561kM8135a);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            listSynchronizedList2 = null;
        }
        if (listSynchronizedList == null && listSynchronizedList2 == null) {
            return null;
        }
        return new C4628b(listSynchronizedList, listSynchronizedList2);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m14903a(boolean z, C4652bx c4652bx) {
        C4652bx c4652bx2;
        if (!z) {
            return false;
        }
        synchronized (this.f18000f) {
            try {
                c4652bx2 = null;
                for (C4652bx c4652bx3 : this.f18000f) {
                    if (C5197k.m14479a(c4652bx3, c4652bx2) < 0) {
                        c4652bx2 = c4652bx3;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C4652bx c4652bxM14936u = m14936u();
        if (C5197k.m14479a(c4652bx2, c4652bxM14936u) >= 0) {
            c4652bx2 = c4652bxM14936u;
        }
        return C5197k.m14479a(c4652bx, c4652bx2) <= 0;
    }

    /* JADX INFO: renamed from: G */
    private double m14864G() {
        return Math.max(C5201o.m14603a(m14888w()), C5201o.m14603a(m14891z()));
    }

    /* JADX INFO: renamed from: u */
    public final C4652bx m14936u() {
        C4652bx c4652bxM14888w = m14888w();
        C4652bx c4652bxM14891z = m14891z();
        return C5197k.m14479a(c4652bxM14888w, c4652bxM14891z) < 0 ? c4652bxM14888w : c4652bxM14891z;
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, Double> m14895a(List<C4652bx> list, C4652bx c4652bx) {
        HashMap map = new HashMap();
        double d = this.f18015u;
        double dM14603a = C5201o.m14603a(c4652bx);
        if (dM14603a > d) {
            d = dM14603a;
        }
        if (list != null) {
            for (C4652bx c4652bx2 : list) {
                double dM9695az = c4652bx2.m9695az();
                String strM9576G = c4652bx2.m9576G();
                if (dM9695az <= d) {
                    dM9695az = d;
                }
                map.put(strM9576G, Double.valueOf(dM9695az));
            }
        }
        return map;
    }
}
