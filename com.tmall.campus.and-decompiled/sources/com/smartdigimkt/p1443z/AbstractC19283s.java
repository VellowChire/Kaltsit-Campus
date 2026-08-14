package com.smartdigimkt.p1443z;

import android.text.TextUtils;
import com.smartdigimkt.p1297b3.C17534a0;
import com.smartdigimkt.p1318e3.C17795b;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.z.s */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19283s {

    /* JADX INFO: renamed from: a */
    public static final HashMap f71089a = new HashMap();

    /* JADX INFO: renamed from: b */
    public static final ConcurrentHashMap f71090b = new ConcurrentHashMap(3);

    /* JADX INFO: renamed from: c */
    public static final ConcurrentHashMap f71091c = new ConcurrentHashMap(3);

    /* JADX INFO: renamed from: a */
    public static String m78382a(int i, C18016a c18016a, AbstractC18074c abstractC18074c) {
        if (c18016a != null) {
            return c18016a.f66593f + "_" + abstractC18074c.f66765a + "_" + i;
        }
        return abstractC18074c.f66792x + "_" + abstractC18074c.f66765a + "_" + i;
    }

    /* JADX INFO: renamed from: b */
    public static void m78388b(int i, String str) {
        HashMap map = f71089a;
        Integer num = (Integer) map.get(str);
        if (num == null || num.intValue() < i) {
            map.put(str, Integer.valueOf(i));
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m78389b(AbstractC18074c abstractC18074c) {
        if (abstractC18074c != null && abstractC18074c.m77080d() == 3) {
            if (f71091c.containsKey(m78382a(3, (C18016a) null, abstractC18074c))) {
                return true;
            }
            AbstractC18075d abstractC18075d = abstractC18074c.f66791w;
            if (abstractC18075d != null && abstractC18075d.f66945y1 != 1) {
                return !TextUtils.isEmpty(m78390c(abstractC18074c));
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static String m78390c(AbstractC18074c abstractC18074c) {
        if (abstractC18074c == null) {
            return "";
        }
        C18479n c18479nM77464a = C18479n.m77464a();
        AbstractC18075d abstractC18075d = abstractC18074c.f66791w;
        String strM77472b = c18479nM77464a.m77472b(abstractC18075d != null ? abstractC18075d.f66936v1 : "");
        if (!TextUtils.isEmpty(strM77472b)) {
            return strM77472b;
        }
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        if (c19181aM78058a != null && !c19181aM78058a.f70662f) {
            String str = c19181aM78058a.f70654Y;
            if (!TextUtils.isEmpty(str)) {
                String strM77472b2 = C18479n.m77464a().m77472b(str);
                if (!TextUtils.isEmpty(strM77472b2)) {
                    return strM77472b2;
                }
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static boolean m78383a(int i, String str) {
        String strM78314b = AbstractC19245i.m78314b(str);
        C18479n c18479nM77464a = C18479n.m77464a();
        c18479nM77464a.getClass();
        if (TextUtils.isEmpty(strM78314b)) {
            return false;
        }
        return new File(c18479nM77464a.m77471b(i, strM78314b)).exists();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m78385a(AbstractC18074c abstractC18074c, int i, AbstractC18075d abstractC18075d) {
        boolean zM78384a;
        if (TextUtils.equals(String.valueOf(i), "1")) {
            if (!TextUtils.isEmpty(abstractC18074c.f66777i)) {
                boolean zM78387a = m78387a(abstractC18074c, abstractC18075d);
                if (abstractC18074c.m77080d() != 3) {
                    return zM78387a;
                }
                if (zM78387a) {
                    return abstractC18075d.f66948z1 == 1 || m78389b(abstractC18074c);
                }
                return false;
            }
            if (abstractC18075d.f66905l0 != 1 && abstractC18075d.f66908m0 <= 0) {
                return m78384a(abstractC18074c);
            }
            if (TextUtils.isEmpty(abstractC18074c.f66774f)) {
                return abstractC18074c.m77080d() == 2 && abstractC18075d.f66908m0 == 1;
            }
            return m78384a(abstractC18074c);
        }
        if (TextUtils.equals(String.valueOf(i), "3")) {
            if (abstractC18074c.f66782n == 1 && !TextUtils.isEmpty(abstractC18074c.f66777i)) {
                zM78384a = m78387a(abstractC18074c, abstractC18075d);
            } else {
                if (abstractC18074c.m77080d() == 2) {
                    return true;
                }
                zM78384a = m78384a(abstractC18074c);
            }
            if (abstractC18074c.m77080d() != 3) {
                return zM78384a;
            }
            if (zM78384a) {
                return abstractC18075d.f66948z1 == 1 || m78389b(abstractC18074c);
            }
            return false;
        }
        if (!TextUtils.equals(String.valueOf(i), "4") || abstractC18074c.m77080d() == 2) {
            return true;
        }
        boolean z = m78387a(abstractC18074c, abstractC18075d) || m78384a(abstractC18074c);
        if (abstractC18074c.m77080d() != 3) {
            return z;
        }
        if (z) {
            return abstractC18075d.f66948z1 == 1 || m78389b(abstractC18074c);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m78384a(AbstractC18074c abstractC18074c) {
        if (TextUtils.isEmpty(abstractC18074c.f66774f)) {
            return false;
        }
        String strM78314b = AbstractC19245i.m78314b(abstractC18074c.f66774f);
        C18479n c18479nM77464a = C18479n.m77464a();
        c18479nM77464a.getClass();
        if (TextUtils.isEmpty(strM78314b)) {
            return false;
        }
        return new File(c18479nM77464a.m77471b(1, strM78314b)).exists();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m78386a(AbstractC18074c abstractC18074c, C18016a c18016a) {
        if (abstractC18074c == null) {
            return false;
        }
        if (abstractC18074c.f66746H == -1) {
            C17795b c17795bM78226e = C19229g.m78213f().m78226e();
            if (c17795bM78226e != null && c17795bM78226e.m76780a()) {
                c17795bM78226e.fillDataFetchStatus(C19229g.m78213f().m78225d(), abstractC18074c, c18016a);
            } else {
                abstractC18074c.f66746H = 0;
            }
        }
        AbstractC18075d abstractC18075d = c18016a.f66605r;
        AbstractC18075d abstractC18075d2 = abstractC18074c.f66791w;
        if (abstractC18075d2 != null) {
            abstractC18075d = abstractC18075d2;
        }
        return m78385a(abstractC18074c, c18016a.f66589b, abstractC18075d);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m78387a(AbstractC18074c abstractC18074c, AbstractC18075d abstractC18075d) {
        boolean z;
        int i = abstractC18075d.f66852T;
        String str = abstractC18074c.f66777i;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (i == 0) {
            return true;
        }
        C17534a0 c17534a0M76505a = C17534a0.m76505a();
        synchronized (c17534a0M76505a) {
            z = c17534a0M76505a.m76506a(str) >= i;
        }
        if (z) {
            AbstractC19266b0.m78372a(abstractC18074c, abstractC18075d);
        }
        return z;
    }
}
