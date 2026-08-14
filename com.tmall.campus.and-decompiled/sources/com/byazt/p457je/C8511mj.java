package com.byazt.p457je;

import com.byazt.p551nt.C9244td;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.je.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 936, 120})
public class C8511mj {
    /* JADX INFO: renamed from: a */
    public static boolean m39002a(int i) {
        return i == 0;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m39004t(int i) {
        return i == -100;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m39009vf(int i) {
        return i >= -299 && i < -100;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m39010vf(int i, List<Integer> list) {
        if (C9244td.m43603vf(list) || i >= list.size() || list.get(i).intValue() <= 0) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (list.get(i2).intValue() > 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static int m39005vf(C9709a c9709a, C9711fo c9711fo) {
        if (c9709a == null || c9711fo == null) {
            return -999;
        }
        if (c9709a.m46601h() && c9711fo.m46677ab()) {
            return c9711fo.m46719td();
        }
        return c9711fo.m46732ww();
    }

    /* JADX INFO: renamed from: vf */
    public static int m39006vf(C9709a c9709a, AbstractC10288t abstractC10288t) {
        if (c9709a == null || abstractC10288t == null) {
            return -999;
        }
        if (c9709a.m46601h() && abstractC10288t.isNormalAd()) {
            return abstractC10288t.getShowSort();
        }
        return abstractC10288t.getLoadSort();
    }

    /* JADX INFO: renamed from: vf */
    public static Map<Integer, List<C9711fo>> m39008vf(List<C9711fo> list, boolean z) {
        int iM46732ww;
        HashMap map = new HashMap();
        if (C9244td.m43603vf(list)) {
            return map;
        }
        for (int i = 0; i < list.size(); i++) {
            C9711fo c9711fo = list.get(i);
            if (c9711fo != null) {
                if (z && c9711fo.m46677ab()) {
                    iM46732ww = c9711fo.m46719td();
                } else {
                    iM46732ww = c9711fo.m46732ww();
                }
                List arrayList = (List) map.get(Integer.valueOf(iM46732ww));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c9711fo);
                map.put(Integer.valueOf(iM46732ww), arrayList);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: vf */
    public static List<C9711fo> m39007vf(List<C9711fo> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (C9711fo c9711fo : list) {
            if (c9711fo != null && c9711fo.m46720tn() == 100) {
                arrayList.add(c9711fo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static List<C9711fo> m39001a(List<C9711fo> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (C9711fo c9711fo : list) {
            if (c9711fo != null && c9711fo.m46720tn() == 0) {
                arrayList.add(c9711fo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: t */
    public static List<C9711fo> m39003t(List<C9711fo> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (C9711fo c9711fo : list) {
            if (c9711fo != null && (c9711fo.m46720tn() == 1 || c9711fo.m46720tn() == 3)) {
                arrayList.add(c9711fo);
            }
        }
        return arrayList;
    }
}
