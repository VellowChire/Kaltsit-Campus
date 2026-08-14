package com.smartdigimkt.p1419v;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.inner.p124b.C4691b;
import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1361l3.C18191b;
import com.smartdigimkt.p1365m1.AbstractC18225s;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.p1392q3.C18503h;
import com.smartdigimkt.p1411t3.C18969g;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1443z.AbstractC19283s;
import com.smartdigimkt.p1443z.C19263a;
import com.smartdigimkt.p1443z.C19273i;
import com.smartdigimkt.p1443z.C19277m;
import com.smartdigimkt.p1443z.C19281q;
import com.smartdigimkt.p1443z.InterfaceC19280p;
import com.smartdigimkt.p1443z.RunnableC19272h;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: renamed from: com.smartdigimkt.v.b0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C19050b0 {

    /* JADX INFO: renamed from: a */
    public static volatile C19050b0 f70248a;

    /* JADX INFO: renamed from: a */
    public static C19050b0 m77962a() {
        if (f70248a == null) {
            synchronized (C19050b0.class) {
                try {
                    if (f70248a == null) {
                        f70248a = new C19050b0();
                    }
                } finally {
                }
            }
        }
        return f70248a;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a6  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m77964a(String str, boolean z, AbstractC18074c abstractC18074c, C18016a c18016a, InterfaceC19280p interfaceC19280p) {
        boolean z2;
        String str2;
        int iMin;
        ArrayList<String> arrayList;
        C19281q c19281q = new C19281q(str, z, abstractC18074c, c18016a);
        if (c19281q.f71082i == null) {
            c19281q.m78378a(new C17633f("-9999", C4691b.f13815C));
            return;
        }
        c19281q.f71076c = abstractC18074c.f66765a;
        c19281q.f71078e = interfaceC19280p;
        C18969g.m77886a().f70062a.mo77882a(c19281q.f71083j, c19281q.f71075b);
        int iM77080d = abstractC18074c.m77080d();
        int i = c18016a.f66589b;
        if (iM77080d == 1) {
            boolean z3 = c18016a.f66607t && String.valueOf(i).equals("0") && !(((abstractC18074c instanceof C18073b) && !TextUtils.isEmpty(((C18073b) abstractC18074c).f66736u0)) || c18016a.f66608u || TextUtils.isEmpty(abstractC18074c.f66774f));
            c19281q.f71086m = z3;
            int i2 = z3 ? 2 : 1;
            if (abstractC18074c.m77082g() && String.valueOf(c18016a.f66589b).equals("0") && ((!(abstractC18074c instanceof C18073b) || TextUtils.isEmpty(((C18073b) abstractC18074c).f66736u0)) && !c18016a.f66608u)) {
                AbstractC19283s.m78387a(abstractC18074c, c19281q.f71080g);
                z2 = true;
            } else {
                z2 = false;
            }
            c19281q.f71087n = z2;
            if (z2) {
                i2++;
            }
            if ((i == 1 || i == 3 || i == 4) && iM77080d == 3) {
                if (!c19281q.m78379a()) {
                    i2++;
                }
                int i3 = i2;
                AbstractC18075d abstractC18075d = abstractC18074c.f66791w;
                if (abstractC18075d != null) {
                    str2 = abstractC18075d.f66936v1;
                } else {
                    str2 = "";
                }
                if (TextUtils.isEmpty(str2)) {
                    c19281q.m78377a(5);
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    AbstractC18075d abstractC18075d2 = c19281q.f71080g;
                    boolean z4 = abstractC18075d2.f66948z1 == 1;
                    long j = abstractC18075d2.f66809E1;
                    Context contextM78225d = C19229g.m78213f().m78225d();
                    if (C18503h.f68365d == null) {
                        synchronized (C18503h.class) {
                            try {
                                if (C18503h.f68365d == null) {
                                    C18503h.f68365d = new C18503h(contextM78225d);
                                }
                            } finally {
                            }
                        }
                    }
                    C18503h.f68365d.m77497a(str2, new C19277m(c19281q, j, jCurrentTimeMillis, z4));
                }
                i2 = i3;
            }
            c19281q.f71082i.f71047b.set(i2);
            c19281q.m78381c();
        } else if (iM77080d == 2) {
            c19281q.f71084k = false;
            if (c19281q.f71080g != null) {
                boolean z5 = i == 1 || i == 3;
                c19281q.f71082i.f71047b.set(1);
                if (z5) {
                    c19281q.f71082i.f71047b.set(2);
                    c19281q.m78381c();
                }
                if (c19281q.f71084k) {
                    return;
                }
                boolean z6 = c19281q.f71080g.f66872a0;
                String strM77289a = AbstractC18225s.m77289a(abstractC18074c, c18016a);
                if (TextUtils.isEmpty(strM77289a)) {
                    c19281q.m78378a(new C17633f(C4691b.f13824L, C4691b.f13830R));
                } else if (!z6) {
                    c19281q.m78377a(2);
                } else {
                    C19202e.m78157a().m78162a(new RunnableC19272h(c19281q, AbstractC19283s.m78382a(2, c18016a, abstractC18074c), strM77289a));
                }
            }
        } else if (iM77080d == 3) {
        }
        if (c18016a.f66605r != null) {
            Context contextM78225d2 = C19229g.m78213f().m78225d();
            try {
                iMin = Math.min(contextM78225d2.getResources().getDisplayMetrics().widthPixels, contextM78225d2.getResources().getDisplayMetrics().heightPixels) / 2;
            } catch (Throwable unused) {
                iMin = 0;
            }
            if (String.valueOf(c19281q.f71081h.f66589b).equals("1") && !c19281q.f71079f.m77082g() && c19281q.f71081h.f66605r.f66905l0 != 1) {
                C19181a c19181aM78058a = C19111d.m78055c().m78058a();
                int i4 = c19281q.f71081h.f66605r.f66908m0;
                if (i4 == 2) {
                    arrayList = c19181aM78058a.f70658c0;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                } else if (i4 == 3) {
                    arrayList = c19181aM78058a.f70659d0;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                } else if (i4 != 5) {
                    arrayList = null;
                } else {
                    arrayList = c19181aM78058a.f70661e0;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                }
                if (arrayList != null && arrayList.size() > 0) {
                    for (String str3 : arrayList) {
                        if (!TextUtils.isEmpty(str3) && !AbstractC19283s.m78383a(3, str3)) {
                            C18478m.m77456a(contextM78225d2).m77460a(new C18480o(3, str3), iMin, iMin, (InterfaceC18477l) null);
                        }
                    }
                }
            }
            AbstractC18075d abstractC18075d3 = c19281q.f71081h.f66605r;
            if (abstractC18075d3.f66825K == 1 && !TextUtils.isEmpty(abstractC18075d3.f66935v0)) {
                C18478m.m77456a(contextM78225d2).m77460a(new C18480o(3, c19281q.f71081h.f66605r.f66935v0), iMin, iMin, (InterfaceC18477l) null);
            }
            AbstractC18075d abstractC18075d4 = c19281q.f71081h.f66605r;
            if (abstractC18075d4.f66835N0 == 4 && !TextUtils.isEmpty(abstractC18075d4.f66868Y0)) {
                C18479n c18479nM77464a = C18479n.m77464a();
                String strM78314b = AbstractC19245i.m78314b(c19281q.f71081h.f66605r.f66868Y0);
                c18479nM77464a.getClass();
                if (TextUtils.isEmpty(strM78314b) || !new File(c18479nM77464a.m77471b(3, strM78314b)).exists()) {
                    new C19263a(c19281q.f71081h.f66605r.f66868Y0).m77576b();
                }
            }
        }
        AbstractC18074c abstractC18074c2 = c19281q.f71079f;
        AbstractC18075d abstractC18075d5 = c19281q.f71080g;
        boolean z7 = c19281q.f71081h.f66608u;
        abstractC18074c2.getClass();
        HashSet hashSet = new HashSet();
        if (abstractC18075d5.f66920q0 == 1) {
            C18444d.m77410a().m77412a(hashSet, C4522b.d.f10995i);
        }
        if (abstractC18075d5.f66871a == 1) {
            if (abstractC18075d5.f66835N0 == 3) {
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10987a);
            }
            if (abstractC18075d5.f66835N0 == 2) {
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10995i);
            }
            if (abstractC18075d5.f66835N0 == 4) {
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f11002p);
            }
            if (abstractC18075d5.f66920q0 == 1) {
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10992f);
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10993g);
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10994h);
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10997k);
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10998l);
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10999m);
            }
            if (TextUtils.isEmpty(abstractC18074c2.f66777i) && abstractC18075d5.f66908m0 == 2) {
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10995i);
            }
            if (abstractC18075d5.f66846R == 1) {
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10995i);
            }
            if (abstractC18075d5.f66897i1 == 3) {
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10997k);
            }
            if (abstractC18075d5.f66897i1 == 2) {
                if (AbstractC19247k.m78330a()) {
                    C18444d.m77410a().m77412a(hashSet, C4522b.d.f11001o);
                } else {
                    C18444d.m77410a().m77412a(hashSet, C4522b.d.f11000n);
                }
            }
        }
        if (abstractC18075d5.f66871a == 3) {
            if (abstractC18075d5.f66835N0 == 3) {
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10987a);
            }
            if (abstractC18075d5.f66835N0 == 2) {
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10995i);
            }
            if (abstractC18075d5.f66835N0 == 4) {
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f11002p);
            }
            if (abstractC18075d5.f66909m1 == 2) {
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10988b);
            }
            if (abstractC18075d5.f66917p0 == 1) {
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10989c);
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10990d);
            }
            if (abstractC18075d5.f66846R == 1) {
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10995i);
            }
        }
        if (abstractC18075d5.f66871a == 4) {
            if (abstractC18075d5.f66909m1 == 2) {
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10988b);
            }
            if (abstractC18075d5.f66909m1 == 3) {
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f11003q);
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f11005s);
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f11004r);
            }
            if (abstractC18075d5.f66808E0 > 0) {
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10991e);
            }
            if (abstractC18075d5.f66846R == 1) {
                C18444d.m77410a().m77412a(hashSet, C4522b.d.f10995i);
            }
            boolean z8 = (abstractC18074c2.mo76847e() == 1 && (abstractC18075d5 instanceof C18191b) && 2 != ((C18191b) abstractC18075d5).f67609Y1) ? false : true;
            if ((abstractC18074c2.mo76847e() == 2 || abstractC18074c2.mo76847e() == 4) && (abstractC18074c2 instanceof AbstractC18079h) ? 1 != ((AbstractC18079h) abstractC18074c2).f67002g0 : !z8) {
                if (abstractC18075d5.f66912n1 == 2) {
                    C18444d.m77410a().m77412a(hashSet, C4522b.d.f10996j);
                }
            }
        }
        ArrayList<String> arrayList2 = new ArrayList(hashSet);
        if (arrayList2.isEmpty()) {
            return;
        }
        for (String str4 : arrayList2) {
            if (!TextUtils.isEmpty(str4)) {
                AbstractC19283s.m78383a(3, str4);
                if (!AbstractC19283s.m78383a(3, str4)) {
                    AbstractC19048a0.m77961a().m77460a(new C18480o(3, str4), -1, -1, new C19273i());
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m77963a(int i, String str) {
        return C18479n.m77464a().m77471b(i, AbstractC19245i.m78314b(str));
    }
}
