package com.anythink.core.common.p164n.p179c;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5043i implements InterfaceC5057w {

    /* JADX INFO: renamed from: a */
    private final InterfaceC5057w f16600a;

    public AbstractC5043i(InterfaceC5057w interfaceC5057w) {
        if (interfaceC5057w == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f16600a = interfaceC5057w;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC5057w m13206b() {
        return this.f16600a;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
    /* JADX INFO: renamed from: a_ */
    public long mo11903a_(C5037c c5037c, long j) {
        return this.f16600a.mo11903a_(c5037c, j);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
    /* JADX INFO: renamed from: a */
    public final C5058x mo11902a() {
        return this.f16600a.mo11902a();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f16600a.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f16600a.toString() + ")";
    }
}
