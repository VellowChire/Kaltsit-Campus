package com.anythink.core.common.p121h;

/* JADX INFO: renamed from: com.anythink.core.common.h.br */
/* JADX INFO: loaded from: classes2.dex */
public final class C4646br {

    /* JADX INFO: renamed from: a */
    private String f12872a;

    /* JADX INFO: renamed from: b */
    private boolean f12873b;

    /* JADX INFO: renamed from: c */
    private Boolean f12874c;

    public C4646br(String str, boolean z) {
        this.f12872a = str;
        this.f12873b = z;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m9479a(boolean z) {
        this.f12874c = Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized String m9478a() {
        return this.f12872a;
    }

    /* JADX INFO: renamed from: b */
    private synchronized boolean m9476b() {
        return this.f12873b;
    }

    /* JADX INFO: renamed from: c */
    private synchronized Boolean m9477c() {
        return this.f12874c;
    }
}
