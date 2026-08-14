package com.vivo.push.p1582b;

import com.vivo.push.AbstractC24057o;
import com.vivo.push.C23974a;

/* JADX INFO: renamed from: com.vivo.push.b.s */
/* JADX INFO: compiled from: OnReceiveCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public class C23995s extends AbstractC24057o {

    /* JADX INFO: renamed from: a */
    private String f75656a;

    /* JADX INFO: renamed from: b */
    private int f75657b;

    public C23995s(int i) {
        super(i);
        this.f75656a = null;
        this.f75657b = 0;
    }

    /* JADX INFO: renamed from: g */
    public final String m83428g() {
        return this.f75656a;
    }

    /* JADX INFO: renamed from: h */
    public final int m83429h() {
        return this.f75657b;
    }

    @Override // com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public void mo83397c(C23974a c23974a) {
        c23974a.m83370a("req_id", this.f75656a);
        c23974a.m83367a("status_msg_code", this.f75657b);
    }

    @Override // com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public void mo83398d(C23974a c23974a) {
        this.f75656a = c23974a.m83366a("req_id");
        this.f75657b = c23974a.m83374b("status_msg_code", this.f75657b);
    }

    @Override // com.vivo.push.AbstractC24057o
    public String toString() {
        return "OnReceiveCommand";
    }
}
