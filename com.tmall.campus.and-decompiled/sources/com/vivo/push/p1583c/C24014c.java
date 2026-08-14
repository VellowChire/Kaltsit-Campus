package com.vivo.push.p1583c;

import com.vivo.push.AbstractC24057o;
import com.vivo.push.AbstractRunnableC24052l;
import com.vivo.push.cache.ClientConfigManagerImpl;
import com.vivo.push.util.C24077o;

/* JADX INFO: renamed from: com.vivo.push.c.c */
/* JADX INFO: compiled from: InitTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class C24014c extends AbstractRunnableC24052l {
    public C24014c(AbstractC24057o abstractC24057o) {
        super(abstractC24057o);
    }

    @Override // com.vivo.push.AbstractRunnableC24052l
    /* JADX INFO: renamed from: a */
    public final void mo83440a(AbstractC24057o abstractC24057o) {
        C24077o.m83637a(ClientConfigManagerImpl.getInstance(this.f75759a).isDebug());
    }
}
