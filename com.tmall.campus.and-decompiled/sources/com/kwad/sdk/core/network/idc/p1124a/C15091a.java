package com.kwad.sdk.core.network.idc.p1124a;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.idc.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15091a {
    private final long aUr;
    private volatile boolean aUs = false;

    public C15091a(long j, boolean z) {
        this.aUr = j;
    }

    /* JADX INFO: renamed from: Ms */
    public final boolean m68654Ms() {
        return this.aUs;
    }

    /* JADX INFO: renamed from: bF */
    public final C15091a m68656bF(boolean z) {
        this.aUs = true;
        return this;
    }

    /* JADX INFO: renamed from: Mt */
    public final long m68655Mt() {
        return this.aUr;
    }
}
