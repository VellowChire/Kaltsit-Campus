package com.vivo.push.p1583c;

import com.vivo.push.AbstractC24057o;
import com.vivo.push.C24045e;
import com.vivo.push.C24053m;
import com.vivo.push.p1582b.C23985i;

/* JADX INFO: renamed from: com.vivo.push.c.ac */
/* JADX INFO: compiled from: OnUnBindAppReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class C24007ac extends AbstractC24036y {
    public C24007ac(AbstractC24057o abstractC24057o) {
        super(abstractC24057o);
    }

    @Override // com.vivo.push.AbstractRunnableC24052l
    /* JADX INFO: renamed from: a */
    public final void mo83440a(AbstractC24057o abstractC24057o) {
        C23985i c23985i = (C23985i) abstractC24057o;
        C24045e.m83498a().m83518a(c23985i.m83428g(), c23985i.m83429h(), new Object[0]);
        C24053m.m83548b(new RunnableC24008ad(this, c23985i));
    }
}
