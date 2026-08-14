package com.meizu.cloud.pushsdk.p1186c.p1193g;

import java.io.IOException;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.g.f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16613f implements InterfaceC16619l {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16619l f61839a;

    public AbstractC16613f(InterfaceC16619l interfaceC16619l) {
        if (interfaceC16619l == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f61839a = interfaceC16619l;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16619l
    /* JADX INFO: renamed from: a */
    public void mo72698a(C16609b c16609b, long j) throws IOException {
        this.f61839a.mo72698a(c16609b, j);
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16619l, java.io.Closeable, java.lang.AutoCloseable, com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16620m
    public void close() throws IOException {
        this.f61839a.close();
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16619l, java.io.Flushable
    public void flush() throws IOException {
        this.f61839a.flush();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f61839a.toString() + ")";
    }
}
