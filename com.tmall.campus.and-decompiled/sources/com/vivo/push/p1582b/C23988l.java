package com.vivo.push.p1582b;

import com.vivo.push.C23974a;

/* JADX INFO: renamed from: com.vivo.push.b.l */
/* JADX INFO: compiled from: OnDispatcherReceiveCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C23988l extends C23995s {

    /* JADX INFO: renamed from: a */
    private int f75642a;

    /* JADX INFO: renamed from: b */
    private int f75643b;

    public C23988l() {
        super(2016);
        this.f75642a = -1;
        this.f75643b = -1;
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public final void mo83397c(C23974a c23974a) {
        super.mo83397c(c23974a);
        c23974a.m83367a("key_dispatch_environment", this.f75642a);
        c23974a.m83367a("key_dispatch_area", this.f75643b);
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public final void mo83398d(C23974a c23974a) {
        super.mo83398d(c23974a);
        this.f75642a = c23974a.m83374b("key_dispatch_environment", 1);
        this.f75643b = c23974a.m83374b("key_dispatch_area", 1);
    }

    /* JADX INFO: renamed from: d */
    public final int m83412d() {
        return this.f75642a;
    }

    /* JADX INFO: renamed from: e */
    public final int m83413e() {
        return this.f75643b;
    }
}
