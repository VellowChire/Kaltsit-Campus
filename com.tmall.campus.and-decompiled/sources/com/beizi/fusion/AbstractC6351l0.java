package com.beizi.fusion;

import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.l0 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6351l0 {
    /* JADX INFO: renamed from: a */
    public static void m22630a(Context context) {
        C6013aq.m19573b().m24977a(context);
        C6522qf.m23982b().m24977a(context);
    }

    /* JADX INFO: renamed from: a */
    public static void m22631a(Context context, List list, List list2, List list3) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C6522qf.m23982b().m24978a(context, (String) it.next(), EnumC6579sh.TEMPORARY);
            }
        }
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                C6522qf.m23982b().m24978a(context, (String) it2.next(), EnumC6579sh.PERMANENT);
            }
        }
        if (list3 != null) {
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                C6013aq.m19573b().m24978a(context, (String) it3.next(), EnumC6579sh.TEMPORARY);
            }
        }
    }
}
