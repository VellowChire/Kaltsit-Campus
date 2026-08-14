package com.vivo.push.p1582b;

import com.vivo.push.C23974a;

/* JADX INFO: renamed from: com.vivo.push.b.v */
/* JADX INFO: compiled from: OnVerifyReceiveCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC23998v extends C23995s {

    /* JADX INFO: renamed from: a */
    private String f75662a;

    /* JADX INFO: renamed from: b */
    private long f75663b;

    public AbstractC23998v(int i) {
        super(i);
    }

    /* JADX INFO: renamed from: f */
    public final long m83434f() {
        return this.f75663b;
    }

    /* JADX INFO: renamed from: i */
    public final String m83435i() {
        return this.f75662a;
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public void mo83397c(C23974a c23974a) {
        super.mo83397c(c23974a);
        c23974a.m83370a("OnVerifyCallBackCommand.EXTRA_SECURITY_CONTENT", this.f75662a);
        c23974a.m83368a("notify_id", this.f75663b);
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public void mo83398d(C23974a c23974a) {
        super.mo83398d(c23974a);
        this.f75662a = c23974a.m83366a("OnVerifyCallBackCommand.EXTRA_SECURITY_CONTENT");
        this.f75663b = c23974a.m83375b("notify_id", -1L);
    }
}
