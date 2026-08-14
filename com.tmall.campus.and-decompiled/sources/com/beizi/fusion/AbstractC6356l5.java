package com.beizi.fusion;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.l5 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6356l5 {

    /* JADX INFO: renamed from: com.beizi.fusion.l5$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface a {
        /* JADX INFO: renamed from: a */
        Object mo19383a(Object obj);
    }

    /* JADX INFO: renamed from: a */
    public static Object m22695a(List list, Object obj, InterfaceC6545rb interfaceC6545rb) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (int i = 0; i < list.size(); i++) {
            Object obj2 = list.get(i);
            if (obj2 != null && interfaceC6545rb.fetch(obj2, obj)) {
                return obj2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static List m22697b(List list, Object obj, InterfaceC6545rb interfaceC6545rb) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null && interfaceC6545rb.fetch(next, obj)) {
                arrayList.add(next);
                it.remove();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static List m22696a(List list, a aVar) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(aVar.mo19383a(it.next()));
        }
        return arrayList;
    }
}
