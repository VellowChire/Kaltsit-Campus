package com.anythink.core.common.p164n.p179c;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C5044j extends C5058x {

    /* JADX INFO: renamed from: a */
    private C5058x f16601a;

    public C5044j(C5058x c5058x) {
        if (c5058x == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f16601a = c5058x;
    }

    /* JADX INFO: renamed from: a */
    public final C5058x m13208a() {
        return this.f16601a;
    }

    /* JADX INFO: renamed from: a */
    public final C5044j m13207a(C5058x c5058x) {
        if (c5058x == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f16601a = c5058x;
        return this;
    }

    @Override // com.anythink.core.common.p164n.p179c.C5058x
    /* JADX INFO: renamed from: a */
    public final C5058x mo13210a(long j, TimeUnit timeUnit) {
        return this.f16601a.mo13210a(j, timeUnit);
    }

    @Override // com.anythink.core.common.p164n.p179c.C5058x
    /* JADX INFO: renamed from: e_ */
    public final long mo13214e_() {
        return this.f16601a.mo13214e_();
    }

    @Override // com.anythink.core.common.p164n.p179c.C5058x
    /* JADX INFO: renamed from: b_ */
    public final boolean mo13211b_() {
        return this.f16601a.mo13211b_();
    }

    @Override // com.anythink.core.common.p164n.p179c.C5058x
    /* JADX INFO: renamed from: c_ */
    public final long mo13212c_() {
        return this.f16601a.mo13212c_();
    }

    @Override // com.anythink.core.common.p164n.p179c.C5058x
    /* JADX INFO: renamed from: a */
    public final C5058x mo13209a(long j) {
        return this.f16601a.mo13209a(j);
    }

    @Override // com.anythink.core.common.p164n.p179c.C5058x
    /* JADX INFO: renamed from: d_ */
    public final C5058x mo13213d_() {
        return this.f16601a.mo13213d_();
    }

    @Override // com.anythink.core.common.p164n.p179c.C5058x
    /* JADX INFO: renamed from: f */
    public final C5058x mo13215f() {
        return this.f16601a.mo13215f();
    }

    @Override // com.anythink.core.common.p164n.p179c.C5058x
    /* JADX INFO: renamed from: g */
    public final void mo13216g() throws InterruptedIOException {
        this.f16601a.mo13216g();
    }
}
