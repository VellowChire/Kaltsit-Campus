package com.vivo.push.p1583c;

import com.vivo.push.AbstractC24057o;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24087y;

/* JADX INFO: renamed from: com.vivo.push.c.g */
/* JADX INFO: compiled from: OnClearCacheReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class C24018g extends AbstractC24036y {
    public C24018g(AbstractC24057o abstractC24057o) {
        super(abstractC24057o);
    }

    @Override // com.vivo.push.AbstractRunnableC24052l
    /* JADX INFO: renamed from: a */
    public final void mo83440a(AbstractC24057o abstractC24057o) {
        C24077o.m83645d("OnClearCacheTask", "delete push info " + this.f75759a.getPackageName());
        C24087y.m83675b(this.f75759a).m83676a();
    }
}
