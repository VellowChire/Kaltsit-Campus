package com.anythink.core.common.p164n.p179c;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5042h implements InterfaceC5056v {

    /* JADX INFO: renamed from: a */
    private final InterfaceC5056v f16599a;

    public AbstractC5042h(InterfaceC5056v interfaceC5056v) {
        if (interfaceC5056v == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f16599a = interfaceC5056v;
    }

    /* JADX INFO: renamed from: b */
    private InterfaceC5056v m13205b() {
        return this.f16599a;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
    /* JADX INFO: renamed from: a */
    public void mo11955a(C5037c c5037c, long j) {
        this.f16599a.mo11955a(c5037c, j);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Flushable
    public void flush() {
        this.f16599a.flush();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
    /* JADX INFO: renamed from: a */
    public final C5058x mo12194a() {
        return this.f16599a.mo12194a();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f16599a.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f16599a.toString() + ")";
    }
}
