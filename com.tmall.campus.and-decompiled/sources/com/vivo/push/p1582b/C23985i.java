package com.vivo.push.p1582b;

import com.ubixnow.ooooo.oO00OOOo;
import com.vivo.push.C23974a;

/* JADX INFO: renamed from: com.vivo.push.b.i */
/* JADX INFO: compiled from: OnAppReceiveCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C23985i extends C23995s {

    /* JADX INFO: renamed from: a */
    private String f75637a;

    /* JADX INFO: renamed from: b */
    private String f75638b;

    /* JADX INFO: renamed from: c */
    private String f75639c;

    public C23985i(int i) {
        super(i);
    }

    /* JADX INFO: renamed from: d */
    public final String m83408d() {
        return this.f75637a;
    }

    /* JADX INFO: renamed from: e */
    public final String m83409e() {
        return this.f75639c;
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public final void mo83397c(C23974a c23974a) {
        super.mo83397c(c23974a);
        c23974a.m83370a("app_id", this.f75637a);
        c23974a.m83370a(oO00OOOo.OooO0o, this.f75638b);
        c23974a.m83370a("client_token", this.f75639c);
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public final void mo83398d(C23974a c23974a) {
        super.mo83398d(c23974a);
        this.f75637a = c23974a.m83366a("app_id");
        this.f75638b = c23974a.m83366a(oO00OOOo.OooO0o);
        this.f75639c = c23974a.m83366a("client_token");
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    public final String toString() {
        return "OnBindCommand";
    }
}
