package com.vivo.push.p1582b;

import com.vivo.push.C23974a;

/* JADX INFO: renamed from: com.vivo.push.b.n */
/* JADX INFO: compiled from: OnLogReceiveCommand.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C23990n extends C23995s {

    /* JADX INFO: renamed from: a */
    private String f75645a;

    /* JADX INFO: renamed from: b */
    private int f75646b;

    /* JADX INFO: renamed from: c */
    private boolean f75647c;

    public C23990n() {
        super(7);
        this.f75646b = 0;
        this.f75647c = false;
    }

    /* JADX INFO: renamed from: d */
    public final String m83418d() {
        return this.f75645a;
    }

    /* JADX INFO: renamed from: b */
    public final void m83417b(String str) {
        this.f75645a = str;
    }

    /* JADX INFO: renamed from: e */
    public final int m83419e() {
        return this.f75646b;
    }

    /* JADX INFO: renamed from: a */
    public final void m83415a(int i) {
        this.f75646b = i;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m83420f() {
        return this.f75647c;
    }

    /* JADX INFO: renamed from: a */
    public final void m83416a(boolean z) {
        this.f75647c = z;
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: c */
    public final void mo83397c(C23974a c23974a) {
        super.mo83397c(c23974a);
        c23974a.m83370a("content", this.f75645a);
        c23974a.m83367a("log_level", this.f75646b);
        c23974a.m83372a("is_server_log", this.f75647c);
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    /* JADX INFO: renamed from: d */
    public final void mo83398d(C23974a c23974a) {
        super.mo83398d(c23974a);
        this.f75645a = c23974a.m83366a("content");
        this.f75646b = c23974a.m83374b("log_level", 0);
        this.f75647c = c23974a.m83380e("is_server_log");
    }

    @Override // com.vivo.push.p1582b.C23995s, com.vivo.push.AbstractC24057o
    public final String toString() {
        return "OnLogCommand";
    }
}
