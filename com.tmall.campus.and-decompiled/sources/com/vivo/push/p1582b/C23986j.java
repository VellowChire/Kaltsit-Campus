package com.vivo.push.p1582b;

import com.vivo.push.C23974a;

/* JADX INFO: renamed from: com.vivo.push.b.j */
/* JADX INFO: compiled from: OnChangePushStatusReceiveCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C23986j extends C23995s {

    /* JADX INFO: renamed from: a */
    private int f75640a;

    /* JADX INFO: renamed from: b */
    private int f75641b;

    public C23986j() {
        super(12);
        this.f75640a = -1;
        this.f75641b = -1;
    }

    /* JADX INFO: renamed from: d */
    public final int m83410d() {
        return this.f75640a;
    }

    /* JADX INFO: renamed from: e */
    public final int m83411e() {
        return this.f75641b;
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public final void mo83397c(C23974a c23974a) {
        super.mo83397c(c23974a);
        c23974a.m83367a("OnChangePushStatus.EXTRA_REQ_SERVICE_STATUS", this.f75640a);
        c23974a.m83367a("OnChangePushStatus.EXTRA_REQ_RECEIVER_STATUS", this.f75641b);
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public final void mo83398d(C23974a c23974a) {
        super.mo83398d(c23974a);
        this.f75640a = c23974a.m83374b("OnChangePushStatus.EXTRA_REQ_SERVICE_STATUS", this.f75640a);
        this.f75641b = c23974a.m83374b("OnChangePushStatus.EXTRA_REQ_RECEIVER_STATUS", this.f75641b);
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    public final String toString() {
        return "OnChangePushStatusCommand";
    }
}
