package com.anythink.core.common.p205w.p211b;

import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.w.b.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5235g implements InterfaceC5229a {

    /* JADX INFO: renamed from: a */
    private final List<InterfaceC5231c> f17940a;

    /* JADX INFO: renamed from: b */
    private final C5236h f17941b;

    /* JADX INFO: renamed from: c */
    private final int f17942c;

    /* JADX INFO: renamed from: d */
    private volatile boolean f17943d;

    public C5235g(List<InterfaceC5231c> list, C5236h c5236h, int i) {
        this.f17940a = list;
        this.f17941b = c5236h;
        this.f17942c = i;
    }

    @Override // com.anythink.core.common.p205w.p211b.InterfaceC5229a
    /* JADX INFO: renamed from: a */
    public final C5236h mo14811a() {
        return this.f17941b;
    }

    @Override // com.anythink.core.common.p205w.p211b.InterfaceC5229a
    /* JADX INFO: renamed from: a */
    public final void mo14812a(C5236h c5236h) {
        try {
            List<InterfaceC5231c> list = this.f17940a;
            if (list != null && this.f17942c >= list.size()) {
                m14816b(c5236h);
            } else {
                this.f17940a.get(this.f17942c).mo14813a(new C5235g(this.f17940a, c5236h, this.f17942c + 1));
            }
        } catch (Throwable unused) {
            m14816b(c5236h);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m14816b(C5236h c5236h) {
        if (this.f17943d || c5236h == null || c5236h.f17947d == null) {
            return;
        }
        this.f17943d = true;
        c5236h.f17947d.mo8466a();
    }
}
