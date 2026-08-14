package com.amap.api.col.p0933l;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.jk */
/* JADX INFO: compiled from: WifiCollector.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4057jk {

    /* JADX INFO: renamed from: b */
    public C4088ko f7532b;

    /* JADX INFO: renamed from: a */
    public List<C4089kp> f7531a = new ArrayList();

    /* JADX INFO: renamed from: c */
    public ArrayList<C4089kp> f7533c = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public final List<C4089kp> m5186a(C4088ko c4088ko, List<C4089kp> list, boolean z, long j, long j2) {
        if (!m5190b(c4088ko, list, z, j, j2)) {
            return null;
        }
        m5189b(this.f7533c, list);
        this.f7531a.clear();
        this.f7531a.addAll(list);
        this.f7532b = c4088ko;
        return this.f7533c;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5190b(C4088ko c4088ko, List<C4089kp> list, boolean z, long j, long j2) {
        if (!z || !m5184a(c4088ko, j, j2) || list == null || list.size() <= 0) {
            return false;
        }
        if (this.f7532b == null) {
            return true;
        }
        boolean zM5187a = m5187a(c4088ko);
        return !zM5187a ? true ^ m5185a(list, this.f7531a) : zM5187a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5184a(C4088ko c4088ko, long j, long j2) {
        return j > 0 && j2 - j < ((long) ((c4088ko.f7621g > 10.0f ? 1 : (c4088ko.f7621g == 10.0f ? 0 : -1)) >= 0 ? 2000 : 3500));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5187a(C4088ko c4088ko) {
        float f = c4088ko.f7621g;
        float f2 = 10.0f;
        if (f > 10.0f) {
            f2 = 200.0f;
        } else if (f > 2.0f) {
            f2 = 50.0f;
        }
        return c4088ko.m5374a(this.f7532b) > ((double) f2);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5185a(List<C4089kp> list, List<C4089kp> list2) {
        if (list != null && list2 != null) {
            int size = list.size();
            int size2 = list2.size();
            int i = size + size2;
            if (size <= size2) {
                list2 = list;
                list = list2;
            }
            HashMap map = new HashMap(list.size());
            Iterator<C4089kp> it = list.iterator();
            while (it.hasNext()) {
                map.put(Long.valueOf(it.next().f7627a), 1);
            }
            Iterator<C4089kp> it2 = list2.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                if (((Integer) map.get(Long.valueOf(it2.next().f7627a))) != null) {
                    i2++;
                }
            }
            if (((double) i2) * 2.0d >= ((double) i) * 0.5d) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m5189b(List<C4089kp> list, List<C4089kp> list2) {
        list.clear();
        if (list2 != null) {
            List<C4089kp> listM5188b = m5188b(m5183a(list2));
            int size = listM5188b.size();
            if (size > 40) {
                size = 40;
            }
            for (int i = 0; i < size; i++) {
                list.add(listM5188b.get(i));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static List<C4089kp> m5183a(List<C4089kp> list) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            C4089kp c4089kp = list.get(i);
            map.put(Integer.valueOf(c4089kp.f7629c), c4089kp);
        }
        arrayList.addAll(map.values());
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final List<C4089kp> m5188b(List<C4089kp> list) {
        Collections.sort(list, new Comparator<C4089kp>() { // from class: com.amap.api.col.3l.jk.1
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(C4089kp c4089kp, C4089kp c4089kp2) {
                return m5191a(c4089kp, c4089kp2);
            }

            /* JADX INFO: renamed from: a */
            public static int m5191a(C4089kp c4089kp, C4089kp c4089kp2) {
                return c4089kp2.f7629c - c4089kp.f7629c;
            }
        });
        return list;
    }
}
