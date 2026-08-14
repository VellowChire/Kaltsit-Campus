package com.kwad.components.core.p974c;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.components.core.request.model.C13951a;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.c.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C13586m implements InterfaceC13576c {
    @Override // com.kwad.components.core.p974c.InterfaceC13576c
    public final String getName() {
        return "StrategyLocalCacheFirst";
    }

    @Override // com.kwad.components.core.p974c.InterfaceC13576c
    /* JADX INFO: renamed from: d */
    public final void mo63005d(final C13951a c13951a) {
        GlobalThreadPools.m69221Od().submit(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.c.m.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() throws Throwable {
                AdResultData adResultDataM63054e = C13586m.m63054e(c13951a);
                if (adResultDataM63054e != null && !adResultDataM63054e.isAdResultDataEmpty()) {
                    C13951a.m64644a(c13951a, adResultDataM63054e, true);
                } else {
                    C13951a c13951a2 = c13951a;
                    C13588o.m63060a(c13951a2, new C13584k(c13951a2));
                }
            }
        });
    }

    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: e */
    public static AdResultData m63054e(C13951a c13951a) throws Throwable {
        C13574a c13574aM62994oI = C13574a.m62994oI();
        if (c13574aM62994oI == null) {
            return null;
        }
        int adNum = c13951a.getAdNum();
        List<C13582i> listM62995a = c13574aM62994oI.m62995a(String.valueOf(c13951a.getPosId()), System.currentTimeMillis() / 1000, C13578e.m63013A(c13951a.getPosId()).m63020oR());
        if (C14969e.m68193Ks()) {
            m63055l(listM62995a);
        }
        if (listM62995a == null || listM62995a.size() <= 0) {
            return null;
        }
        Collections.sort(listM62995a);
        return C13582i.m63040k(listM62995a.subList(0, Math.min(listM62995a.size(), adNum)));
    }

    /* JADX INFO: renamed from: l */
    private static void m63055l(List<C13582i> list) {
        if (list == null) {
            return;
        }
        Iterator<C13582i> it = list.iterator();
        while (it.hasNext()) {
            C13582i next = it.next();
            if (C13580g.m63030oV().m63031a(next)) {
                C14994c.m68247d("StrategyLocalCacheFirst", "filterByMemCached contain: " + next.m63047pc());
                it.remove();
            }
        }
    }
}
