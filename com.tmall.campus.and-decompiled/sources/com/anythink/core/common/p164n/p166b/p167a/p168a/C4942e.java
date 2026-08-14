package com.anythink.core.common.p164n.p166b.p167a.p168a;

import com.anythink.core.common.p164n.p179c.AbstractC5042h;
import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.InterfaceC5056v;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.a.e */
/* JADX INFO: loaded from: classes2.dex */
class C4942e extends AbstractC5042h {

    /* JADX INFO: renamed from: a */
    private boolean f15570a;

    /* JADX INFO: renamed from: b */
    public void mo11938b() {
    }

    public C4942e(InterfaceC5056v interfaceC5056v) {
        super(interfaceC5056v);
    }

    @Override // com.anythink.core.common.p164n.p179c.AbstractC5042h, com.anythink.core.common.p164n.p179c.InterfaceC5056v
    /* JADX INFO: renamed from: a */
    public final void mo11955a(C5037c c5037c, long j) throws EOFException {
        if (this.f15570a) {
            c5037c.mo13117i(j);
            return;
        }
        try {
            super.mo11955a(c5037c, j);
        } catch (IOException unused) {
            this.f15570a = true;
            mo11938b();
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.AbstractC5042h, com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Flushable
    public void flush() {
        if (this.f15570a) {
            return;
        }
        try {
            super.flush();
        } catch (IOException unused) {
            this.f15570a = true;
            mo11938b();
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.AbstractC5042h, com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f15570a) {
            return;
        }
        try {
            super.close();
        } catch (IOException unused) {
            this.f15570a = true;
            mo11938b();
        }
    }
}
