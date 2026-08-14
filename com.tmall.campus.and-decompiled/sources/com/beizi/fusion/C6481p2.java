package com.beizi.fusion;

import com.beizi.fusion.C6453o2;
import com.beizi.fusion.asnp.common.analyse2.base.model.biz.AnalyseSimpleLog;
import com.beizi.fusion.asnp.common.analyse2.base.model.init.AnalyseEventModel;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.p2 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6481p2 {

    /* JADX INFO: renamed from: a */
    private final LinkedList f25615a = new LinkedList();

    public C6481p2(String str, String str2, String str3, List list, C6453o2.c cVar) {
        Collections.reverse(list);
        Iterator it = list.iterator();
        C6453o2 c6453o2 = null;
        while (it.hasNext()) {
            AnalyseEventModel analyseEventModel = (AnalyseEventModel) it.next();
            C6453o2 c6453o22 = new C6453o2(str, str2, str3);
            c6453o22.m23464a(cVar);
            c6453o22.m23463a(analyseEventModel);
            if (c6453o2 != null) {
                c6453o22.m23466d(c6453o2);
            }
            this.f25615a.addFirst(c6453o22);
            c6453o2 = c6453o22;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23565a(AnalyseSimpleLog analyseSimpleLog) {
        LinkedList linkedList = this.f25615a;
        if (linkedList == null || linkedList.getFirst() == null) {
            return;
        }
        ((C6453o2) this.f25615a.getFirst()).m23465c(analyseSimpleLog);
    }
}
