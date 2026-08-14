package com.vivo.push.p1583c;

import com.vivo.push.AbstractC24057o;
import com.vivo.push.C24045e;
import com.vivo.push.C24053m;
import com.vivo.push.p1582b.C23996t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.vivo.push.c.z */
/* JADX INFO: compiled from: OnSetTagsReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class C24037z extends AbstractC24036y {
    public C24037z(AbstractC24057o abstractC24057o) {
        super(abstractC24057o);
    }

    @Override // com.vivo.push.AbstractRunnableC24052l
    /* JADX INFO: renamed from: a */
    public final void mo83440a(AbstractC24057o abstractC24057o) {
        C23996t c23996t = (C23996t) abstractC24057o;
        ArrayList<String> arrayListM83430d = c23996t.m83430d();
        List<String> listM83431e = c23996t.m83431e();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int iM83429h = c23996t.m83429h();
        String strM83428g = c23996t.m83428g();
        if (arrayListM83430d != null) {
            for (String str : arrayListM83430d) {
                if (str.startsWith("ali/")) {
                    arrayList2.add(str.replace("ali/", ""));
                } else if (str.startsWith("tag/")) {
                    arrayList.add(str.replace("tag/", ""));
                }
            }
        }
        if (listM83431e != null) {
            for (String str2 : listM83431e) {
                if (str2.startsWith("ali/")) {
                    arrayList4.add(str2.replace("ali/", ""));
                } else if (str2.startsWith("tag/")) {
                    arrayList3.add(str2.replace("tag/", ""));
                }
            }
        }
        if (arrayList.size() > 0 || arrayList3.size() > 0) {
            if (arrayList.size() > 0) {
                C24045e.m83498a().m83521a(arrayList);
            }
            C24045e.m83498a().m83517a(c23996t.m83428g(), arrayList3.size() > 0 ? 10000 : iM83429h);
            C24053m.m83548b(new RunnableC24005aa(this, iM83429h, arrayList, arrayList3, strM83428g));
        }
        if (arrayList2.size() > 0 || arrayList4.size() > 0) {
            if (arrayList2.size() > 0) {
                C24045e.m83498a().m83525b((String) arrayList2.get(0));
            }
            C24045e.m83498a().m83517a(c23996t.m83428g(), iM83429h);
            C24053m.m83548b(new RunnableC24006ab(this, iM83429h, arrayList2, arrayList4, strM83428g));
        }
    }
}
