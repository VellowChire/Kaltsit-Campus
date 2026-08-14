package com.xiaomi.push.service;

import android.util.Pair;
import com.xiaomi.push.C24168ae;
import com.xiaomi.push.C24360ho;
import com.xiaomi.push.C24362hq;
import com.xiaomi.push.C24375ic;
import com.xiaomi.push.C24376id;
import com.xiaomi.push.EnumC24357hl;
import com.xiaomi.push.EnumC24358hm;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.service.as */
/* JADX INFO: loaded from: classes8.dex */
public class C24458as {
    /* JADX INFO: renamed from: a */
    public static int m86111a(C24457ar c24457ar, EnumC24357hl enumC24357hl) {
        return c24457ar.f77934a.getInt(m86112a(enumC24357hl), C24459at.f77936a[enumC24357hl.ordinal()] != 1 ? 0 : 1);
    }

    /* JADX INFO: renamed from: a */
    public static String m86112a(EnumC24357hl enumC24357hl) {
        return "oc_version_" + enumC24357hl.m85187a();
    }

    /* JADX INFO: renamed from: a */
    public static List<Pair<Integer, Object>> m86113a(List<C24362hq> list, boolean z) {
        if (C24168ae.m84021a(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (C24362hq c24362hq : list) {
            int iM85209a = c24362hq.m85209a();
            EnumC24358hm enumC24358hmM85188a = EnumC24358hm.m85188a(c24362hq.m85217b());
            if (enumC24358hmM85188a != null) {
                if (z && c24362hq.f77200a) {
                    arrayList.add(new Pair(Integer.valueOf(iM85209a), null));
                } else {
                    int i = C24459at.f77937b[enumC24358hmM85188a.ordinal()];
                    arrayList.add(i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : new Pair(Integer.valueOf(iM85209a), Boolean.valueOf(c24362hq.m85229g())) : new Pair(Integer.valueOf(iM85209a), c24362hq.m85212a()) : new Pair(Integer.valueOf(iM85209a), Long.valueOf(c24362hq.m85211a())) : new Pair(Integer.valueOf(iM85209a), Integer.valueOf(c24362hq.m85220c())));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static void m86114a(C24457ar c24457ar, EnumC24357hl enumC24357hl, int i) {
        c24457ar.f77934a.edit().putInt(m86112a(enumC24357hl), i).commit();
    }

    /* JADX INFO: renamed from: a */
    public static void m86115a(C24457ar c24457ar, C24375ic c24375ic) {
        c24457ar.m86110b(m86113a(c24375ic.m85498a(), true));
        c24457ar.m86109b();
    }

    /* JADX INFO: renamed from: a */
    public static void m86116a(C24457ar c24457ar, C24376id c24376id) {
        for (C24360ho c24360ho : c24376id.m85503a()) {
            if (c24360ho.m85200a() > m86111a(c24457ar, c24360ho.m85202a())) {
                m86114a(c24457ar, c24360ho.m85202a(), c24360ho.m85200a());
                c24457ar.m86106a(m86113a(c24360ho.f77130a, false));
            }
        }
        c24457ar.m86109b();
    }
}
