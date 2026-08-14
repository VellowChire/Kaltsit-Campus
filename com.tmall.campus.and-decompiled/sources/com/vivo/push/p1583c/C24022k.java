package com.vivo.push.p1583c;

import com.vivo.push.AbstractC24057o;
import com.vivo.push.p1582b.C23988l;
import com.vivo.push.util.C24085w;

/* JADX INFO: renamed from: com.vivo.push.c.k */
/* JADX INFO: compiled from: OnDispatcherReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24022k extends AbstractC24036y {
    public C24022k(AbstractC24057o abstractC24057o) {
        super(abstractC24057o);
    }

    @Override // com.vivo.push.AbstractRunnableC24052l
    /* JADX INFO: renamed from: a */
    public final void mo83440a(AbstractC24057o abstractC24057o) {
        C23988l c23988l = (C23988l) abstractC24057o;
        int iM83412d = c23988l.m83412d();
        int iM83413e = c23988l.m83413e();
        C24085w.m83669b().m83593a("key_dispatch_environment", iM83412d);
        C24085w.m83669b().m83593a("key_dispatch_area", iM83413e);
    }
}
