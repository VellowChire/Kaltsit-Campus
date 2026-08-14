package com.anythink.core.common.p164n.p179c;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.p */
/* JADX INFO: loaded from: classes2.dex */
final class C5050p implements InterfaceC5057w {

    /* JADX INFO: renamed from: a */
    private final InterfaceC5039e f16632a;

    /* JADX INFO: renamed from: b */
    private final C5037c f16633b;

    /* JADX INFO: renamed from: c */
    private C5053s f16634c;

    /* JADX INFO: renamed from: d */
    private int f16635d;

    /* JADX INFO: renamed from: e */
    private boolean f16636e;

    /* JADX INFO: renamed from: f */
    private long f16637f;

    public C5050p(InterfaceC5039e interfaceC5039e) {
        this.f16632a = interfaceC5039e;
        C5037c c5037cMo13094c = interfaceC5039e.mo13094c();
        this.f16633b = c5037cMo13094c;
        C5053s c5053s = c5037cMo13094c.f16579b;
        this.f16634c = c5053s;
        this.f16635d = c5053s != null ? c5053s.f16649d : -1;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
    /* JADX INFO: renamed from: a_ */
    public final long mo11903a_(C5037c c5037c, long j) {
        C5053s c5053s;
        C5053s c5053s2;
        if (this.f16636e) {
            throw new IllegalStateException("closed");
        }
        C5053s c5053s3 = this.f16634c;
        if (c5053s3 != null && (c5053s3 != (c5053s2 = this.f16633b.f16579b) || this.f16635d != c5053s2.f16649d)) {
            throw new IllegalStateException("Peek source is invalid because upstream source was used");
        }
        this.f16632a.mo13091b(this.f16637f + j);
        if (this.f16634c == null && (c5053s = this.f16633b.f16579b) != null) {
            this.f16634c = c5053s;
            this.f16635d = c5053s.f16649d;
        }
        long jMin = Math.min(j, this.f16633b.f16580c - this.f16637f);
        if (jMin <= 0) {
            return -1L;
        }
        this.f16633b.m13068a(c5037c, this.f16637f, jMin);
        this.f16637f += jMin;
        return jMin;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
    /* JADX INFO: renamed from: a */
    public final C5058x mo11902a() {
        return this.f16632a.mo11902a();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f16636e = true;
    }
}
