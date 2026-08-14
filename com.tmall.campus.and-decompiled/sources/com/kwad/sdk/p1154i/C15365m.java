package com.kwad.sdk.p1154i;

import androidx.annotation.WorkerThread;
import com.kwad.sdk.p1154i.C15364l;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import com.kwai.adclient.kscommerciallogger.model.C15675c;
import com.kwai.adclient.kscommerciallogger.model.SubBusinessType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.kwad.sdk.i.m */
/* JADX INFO: loaded from: classes5.dex */
final class C15365m {
    private static final Map<String, C15363k> biR = new ConcurrentHashMap();
    private static long biS;

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static synchronized void m70050a(C15361i c15361i, boolean z) {
        try {
            Map<String, C15363k> map = biR;
            if (map.size() > 200) {
                C15362j.m70037an("LogRequestManger", "enqueueAction fail size limit");
            } else {
                C15363k c15363kM70051b = m70051b(c15361i, z);
                map.put(c15363kM70051b.actionId, c15363kM70051b);
            }
            m70049Sd();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Sd */
    public static void m70049Sd() {
        long jCurrentTimeMillis = System.currentTimeMillis() - biS;
        if (biR.size() <= 0 || jCurrentTimeMillis <= C15360h.m70001RQ().m70022RW()) {
            return;
        }
        biS = System.currentTimeMillis();
        final List<C15363k> actionList = getActionList();
        actionList.size();
        C15362j.m70034Sb();
        C15364l.m70044a(actionList, new C15364l.a() { // from class: com.kwad.sdk.i.m.1
            @Override // com.kwad.sdk.p1154i.C15364l.a
            public final void onSuccess() {
                C15362j.m70034Sb();
                C15365m.m70047H(actionList);
            }
        });
    }

    private static synchronized List<C15363k> getActionList() {
        ArrayList arrayList;
        Map<String, C15363k> map = biR;
        arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<String, C15363k>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static synchronized void m70047H(List<C15363k> list) {
        if (list != null) {
            Iterator<C15363k> it = list.iterator();
            while (it.hasNext()) {
                biR.remove(it.next().actionId);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static C15363k m70051b(C15361i c15361i, boolean z) {
        C15675c.a aVarM71619Yp;
        if (z) {
            aVarM71619Yp = C15675c.a.m71618Yo();
        } else {
            aVarM71619Yp = C15675c.a.m71619Yp();
        }
        C15675c c15675cM71629Yq = aVarM71619Yp.m71632c(BusinessType.OTHER).m71630b(SubBusinessType.OTHER).m71634iL("ad_sdk_local_log").m71633iK(c15361i.biK).m71628B(c15361i.toJson()).m71629Yq();
        return new C15363k(c15675cM71629Yq.m71612Yi(), c15675cM71629Yq.toString(), c15361i);
    }
}
